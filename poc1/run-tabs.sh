#!/bin/bash

echo "🚀 Opening single Terminal with multiple tabs..."

osascript <<'EOF'
tell application "Terminal"
    activate

    # TAB 1 — EUREKA
    do script "cd ~/spring-practice/poc1/eureka-server; printf '\e]1;EUREKA\a'; mvn spring-boot:run"
    delay 3

    # TAB 2 — GATEWAY
    tell application "System Events" to keystroke "t" using command down
    do script "cd ~/spring-practice/poc1/api-gateway; printf '\e]1;GATEWAY\a'; mvn spring-boot:run" in selected tab of the front window
    delay 3

    # TAB 3 — ORDER
    tell application "System Events" to keystroke "t" using command down
    do script "cd ~/spring-practice/poc1/order-service; printf '\e]1;ORDER\a'; mvn spring-boot:run" in selected tab of the front window
    delay 3

    # TAB 4 — PAYMENT
    tell application "System Events" to keystroke "t" using command down
    do script "cd ~/spring-practice/poc1/payment-service; printf '\e]1;PAYMENT\a'; mvn spring-boot:run" in selected tab of the front window
end tell
EOF

echo "✅ All services started in tabs."

