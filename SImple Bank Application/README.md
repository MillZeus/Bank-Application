## Structure

Account class (a blueprint for any account):

Fields: name, DOB, telephone, National ID, accountNumber, balance

Methods: getters, maybe display info

NewAccount class:

A class responsible for asking the user for input, creating an Account object, generating the account number, and adding it to the bank’s list.

ExistingAccount class:

A class with methods like deposit(accountNumber, amount), withdraw(accountNumber, amount), showBalance(accountNumber) — internally it finds the right Account from the list and updates/reads its fields.

Bank or BankSystem class (optional but neat):

Keeps a List<Account> of all accounts.

NewAccount adds to this list; ExistingAccount uses this list to find accounts.