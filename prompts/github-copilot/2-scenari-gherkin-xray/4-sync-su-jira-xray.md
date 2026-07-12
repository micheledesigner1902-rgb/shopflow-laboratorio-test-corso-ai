# Import dei feature file nel progetto Jira (Xray Cloud)

````bash
curl -H "Authorization: Bearer $XRAY_TOKEN" \
  -F "file=@wishlist.feature" \
  "https://xray.cloud.getxray.app/api/v2/import/feature?projectKey=PROJ"
```