# Git setup — account 2025759

Use this repo only with **Aksa's GitHub account** (`2025759`).

## One-time (in this folder only)

```powershell
cd "c:\Users\Lenovo\Desktop\Facul\AksaCADevFunAlgoCons"
git config user.name "Aksa Duarte Ramos"
git config user.email "YOUR_AKSA_GITHUB_EMAIL"
```

Replace the email with the address linked to https://github.com/2025759

## Push and pick the right account

1. Remote: `https://github.com/2025759/BankSystemCA2.git`
2. Run: `git push -u origin main`
3. When **Git Credential Manager** or the browser opens, sign in as **2025759**, not your personal account.
4. If the wrong account was saved: Windows **Credential Manager** → Windows Credentials → remove `git:https://github.com` entries → push again.

## NetBeans

File → Open Project → this folder. Run `CA_2.Main`.
