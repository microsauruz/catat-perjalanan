#!/usr/bin/env bash
# Membuat kunci tanda tangan APK di laptopmu, DI LUAR folder repo.
# Jalankan sekali di Git Bash: bash scripts/buat-kunci.sh
set -euo pipefail
umask 077

TUJUAN="${1:-$HOME/kunci-apk-catat-perjalanan}"
if [ -e "$TUJUAN/kunci-apk.p12" ]; then
  echo "Kunci sudah ada di $TUJUAN. Tidak ada yang diubah."
  echo "Kunci baru tidak bisa dipakai untuk memperbarui aplikasi yang sudah terpasang."
  exit 1
fi
command -v openssl >/dev/null || { echo "openssl tidak ditemukan. Jalankan lewat Git Bash."; exit 1; }

mkdir -p "$TUJUAN"
cd "$TUJUAN"
if git rev-parse --is-inside-work-tree >/dev/null 2>&1; then
  echo "Folder $TUJUAN ada di dalam repo git. Pilih folder lain."
  exit 1
fi
trap 'rm -f sementara.key sementara.crt sementara.cnf' EXIT

printf '[req]\ndistinguished_name=dn\nprompt=no\n[dn]\nCN=Catat Perjalanan\n' > sementara.cnf
openssl rand -hex 24 | tr -d '\r\n' > KEYSTORE_PASSWORD.txt
openssl req -x509 -newkey rsa:3072 -sha256 -days 14600 -nodes \
  -config sementara.cnf -keyout sementara.key -out sementara.crt 2>/dev/null
openssl pkcs12 -export -name apk -inkey sementara.key -in sementara.crt \
  -out kunci-apk.p12 -passout file:KEYSTORE_PASSWORD.txt
openssl base64 -A -in kunci-apk.p12 -out KEYSTORE_BASE64.txt

cat <<PESAN

Kunci selesai dibuat di: $TUJUAN

Buka repo di GitHub > Settings > Secrets and variables > Actions,
lalu buat dua "New repository secret":

  KEYSTORE_BASE64     salin dengan:  clip < "$TUJUAN/KEYSTORE_BASE64.txt"
  KEYSTORE_PASSWORD   salin dengan:  clip < "$TUJUAN/KEYSTORE_PASSWORD.txt"

Simpan salinan folder itu di tempat aman, misalnya password manager.
Kalau hilang, aplikasi yang sudah terpasang tidak bisa diperbarui lagi.
Jangan kirim isinya ke siapa pun, termasuk lewat chat.
PESAN
