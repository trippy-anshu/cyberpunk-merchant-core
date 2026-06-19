# 🌌 Cyberpunk Merchant Core (Algorithmic Volatility Engine)

An advanced, terminal-native backend market simulator built entirely using Object-Oriented Java principles. This system models a high-volatility financial layer for an illegal sci-fi black market, calculating random pricing shifts, running real-time transaction validations, and writing data payloads to a persistent local ledger.

---

## 🛠️ Tech Stack & Architecture
* **Core Runtime:** Java (OpenJDK 17)
* **Design Patterns:** Object-Oriented Programming (OOP), Data Stream Encapsulation, State Management
* **Environment:** Linux Shell Environment (Executed natively via Termux Mobile Architecture)
* **Persistence Layer:** Structured Flat-File JSON Engine

---

## 🚀 Advanced SDE Concepts Showcased
* **Market Volatility Algorithms:** Uses bounded statistical randomizing loops to generate relative asset price shifts ranging between `-25%` and `+35%` dynamically.
* **Complex Data Management:** Employs Java Collections (`List` interface) and Key-Value mapping structures (`HashMap`) to map multi-state cargo manifests securely in memory.
* **Persistent I/O Transaction Logging:** Avoids basic memory wipes by writing transactional ledger arrays into a flat-file database (`cyber_ledger.json`) utilizing Java Append-Stream Writers.

---

## 🎨 System Operational Flowchart

```text
         [Main Operational Core]
                    │
       ┌────────────┴────────────┐
       ▼                         ▼
[Market Broker]           [Cargo Manifest]
- Dynamic Price Loops     - HashMap Tracking
- Volatility Shift Matrix - Credit Balance Locks
       │                         │
       └────────────┬────────────┘
                    ▼
          [Transaction Log Layer]
                    │
                    ▼
       📄 Saved State: cyber_ledger.json
```

---

## 💾 Native Command-Line Setup

This backend runs natively with zero bloat frameworks or external heavy environment wrappers. Execute the pipeline within any standard POSIX terminal:

```bash
# Clone the core architecture
git clone https://github.com/trippy-anshu/cyberpunk-merchant-core.git

# Jump directly into the application space
cd cyberpunk-merchant-core

# Compile all interacting logical class dependencies
javac Item.java Cargo.java MarketBroker.java TransactionLog.java Main.java

# Initialize the black market simulator runtime
java Main

# Inspect the auto-generated persistent database logs
cat cyber_ledger.json
```

---

## 🛸 Sample Data Persistence Output (`cyber_ledger.json`)
```json
{"action": "BUY", "commodity": "Synthetic Brain Upgrade (AI-v4)", "quantity": 2, "cost": 1000.00},
{"action": "BUY", "commodity": "Thermal Plasma Edge Core", "quantity": 1, "cost": 824.50},
```

---

## 📈 Developer Log
Built from the ground up as a challenge to demonstrate raw back-end logic, algorithm execution, and resilience. This project shifts away from standard, boring textbook templates to show recruiters true resourcefulness—building complex enterprise-level OOP programs directly on a smartphone terminal. 
# cyberpunk-merchant-core
