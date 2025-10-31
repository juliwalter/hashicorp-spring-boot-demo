#!/bin/sh
export VAULT_ADDR='http://127.0.0.1:8200'
export VAULT_TOKEN='root-token'

# Start Vault in dev mode in the background
vault server -dev -dev-root-token-id=root-token &

# Wait for Vault to be ready
until vault status >/dev/null 2>&1; do
  sleep 1
done

# Enable KV v2 and write secrets
vault secrets enable -version=2 kv || true
vault kv put kv/myapp credentialsService1.username="username1" credentialsService1.password="password1" credentialsService2.username="username2" credentialsService2.password="password2"

# Wait forever to keep container alive
wait
