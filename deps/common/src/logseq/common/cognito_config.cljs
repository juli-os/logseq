(ns logseq.common.cognito-config
  "Shared Cognito configuration for frontend and CLI-safe consumers.

  Values are build-time overridable via shadow-cljs :closure-defines
  (see the :app build in shadow-cljs.edn; env vars LOGSEQ_OAUTH_DOMAIN,
  LOGSEQ_COGNITO_CLIENT_ID, LOGSEQ_CLI_COGNITO_CLIENT_ID and
  LOGSEQ_OAUTH_SCOPE), so self-hosted deployments can point the app at
  their own OIDC provider (e.g. Dex) without editing source.")

(goog-define COGNITO-CLIENT-ID
  "69cs1lgme7p8kbgld8n5kseii6")

(goog-define CLI-COGNITO-CLIENT-ID
  "69cs1lgme7p8kbgld8n5kseii6")

(goog-define OAUTH-DOMAIN
  "logseq-prod.auth.us-east-1.amazoncognito.com")

(goog-define OAUTH-SCOPE "email openid phone")
