# Part C — DVWA Penetration Testing (SQL Injection, High)

Full write-up of a SQL Injection attack against **DVWA at Security Level High**, using both
UNION-based and purely blind boolean extraction, with offline hash cracking.

- **[WALKTHROUGH.md](WALKTHROUGH.md)** — the complete deliverable:
  - 8 stages (access mapping → confirm → column count → fingerprint → schema enumeration →
    blind extraction → full UNION dump → cracking)
  - every query in order with a one-line explanation (query log table)
  - full username + password-hash dump
  - cracked plaintext for all accounts
  - written answers to all six questions

> ⚠️ Performed **inside a local DVWA lab only** (`localhost` / `127.0.0.1`). Never run against
> any external or live system.

## How to reproduce (local lab)

1. Start DVWA locally (XAMPP/Docker), log in (`admin` / `password`), run **Create/Reset Database**.
2. **DVWA Security → High**.
3. Open **SQL Injection**, click **“Click here to change your ID”**, and enter each payload from
   the walkthrough into the pop-up ID field; read the result on the main page.
4. For Stage 8, paste the extracted hashes into <https://crackstation.net>.

### Suggested screenshots to capture for submission
- View Source of the High page (Stage 1)
- The true vs false boolean responses (Stage 2)
- `ORDER BY 3` failing (Stage 3)
- The version/database output (Stage 4)
- The `information_schema` table/column lists (Stage 5)
- The final UNION dump of usernames + hashes (Stage 7)
- CrackStation showing the cracked passwords (Stage 8)
