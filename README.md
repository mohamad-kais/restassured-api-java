# REST Assured API tests (Java)

API tests for the DummyJSON API (https://dummyjson.com), written in Java with REST Assured and JUnit 5.

Covers a catalog-style flow rather than the booking one from my other API repos:

- auth — login, login with a bad password (400), and `/auth/me` with a bearer token
- products — paginated list, single product, search, and a 404 for a missing id
- product writes — add / update / delete (DummyJSON simulates these and echoes the change back)
- carts — read a cart, add a cart

```bash
mvn test
mvn test -DbaseUri=https://your-api   # point somewhere else
```

`BaseTest` builds a shared request spec (base URI + JSON content type) in a `@BeforeAll`. The login helper handles both `accessToken` and the older `token` field name so it doesn't break if the API flips back. CI runs `mvn -B test` on each push.
