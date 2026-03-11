DROP TABLE IF EXISTS accounts;
DROP TABLE IF EXISTS transactions;
CREATE TABLE accounts (
                          id SERIAL PRIMARY KEY,
                          customer_id INTEGER NOT NULL,
                          number VARCHAR(50) UNIQUE NOT NULL,
                          type VARCHAR(50) NOT NULL,
                          initial_balance DECIMAL(15, 2) NOT NULL DEFAULT 0.00,
                          status BOOLEAN DEFAULT TRUE,
                          created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                          updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE transactions (
                              id SERIAL PRIMARY KEY,
                              account_id INTEGER NOT NULL,
                              type VARCHAR(50) NOT NULL,
                              initial_balance DECIMAL(15, 2) NOT NULL,
                              amount DECIMAL(15, 2) NOT NULL,
                              balance DECIMAL(15, 2) NOT NULL,
                              created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                              updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);