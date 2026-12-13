# Public repository publication
Status: BLOCKED. No repository matching mobile-quality-engineering-masterclass was accessible through the connected GitHub integration. Create a public repository under the connected account at https://github.com/new and grant the integration access. Do not upload the copyrighted source PDF, credentials, personal paths, raw account data or unapproved device captures. Before pushing, inspect the staged files and verify the repository visibility.

Alternative manual publication from extracted package (requires Git and authenticated GitHub CLI):
```sh
git init -b main
git add .
git diff --cached --stat
git commit -m "Add mobile quality engineering teaching production kit"
gh auth login
gh repo create mobile-quality-engineering-masterclass --public --source=. --remote=origin --push
```
Run only after reviewing the contents and choosing the correct account. If the repository already exists, do not run create; use its verified remote and integrate without overwriting existing history. Do not publish videos until QC passes. The source repository may contain clearly labeled unverified drafts.
