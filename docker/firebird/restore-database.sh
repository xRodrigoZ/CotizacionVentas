#!/usr/bin/env bash
set -Eeuo pipefail

: "${FIREBIRD_ROOT_PASSWORD:?FIREBIRD_ROOT_PASSWORD is required}"

backup="/backup/SAE90Empre01.fbk"
database="${FIREBIRD_DATA:-/var/lib/firebird/data}/SAE90Empre01.fdb"

if [[ -f "$database" ]]; then
    chown firebird:firebird "$database"
    chmod 660 "$database"
    echo "La base $database ya existe; se omite la restauracion."
    exit 0
fi

if [[ ! -r "$backup" ]]; then
    echo "No se puede leer el respaldo: $backup" >&2
    exit 1
fi

echo "Restaurando $backup en $database..."
if ! gbak -c -user SYSDBA -pas "$FIREBIRD_ROOT_PASSWORD" \
    -se firebird:service_mgr "$backup" "$database"; then
    rm -f "$database"
    echo "La restauracion fallo; se elimino el archivo incompleto $database." >&2
    exit 1
fi

chown firebird:firebird "$database"
chmod 660 "$database"
echo "Restauracion completada."
