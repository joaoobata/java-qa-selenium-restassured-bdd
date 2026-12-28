package br.com.joaoobata.qa.api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.*;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ServeRestApiTest {

    private static final String UNIQUE = UUID.randomUUID().toString().substring(0, 8);
    private static final String EMAIL = "qa.java." + UNIQUE + "@teste.com";
    private static final String PASSWORD = "JavaQaPassword@2026";

    private static String userId;
    private static String authToken;
    private static String productId;

    @BeforeAll
    static void setup() {
        RestAssured.baseURI = "https://serverest.dev";
    }

    @Test
    @Order(1)
    @DisplayName("POST /usuarios — deve cadastrar usuário administrador (201 Created)")
    void shouldCreateAdminUser() {
        Map<String, Object> payload = new HashMap<>();
        payload.put("nome", "João Obata Java QA");
        payload.put("email", EMAIL);
        payload.put("password", PASSWORD);
        payload.put("administrador", "true");

        userId = given()
                .contentType(ContentType.JSON)
                .body(payload)
            .when()
                .post("/usuarios")
            .then()
                .statusCode(201)
                .time(lessThan(3500L))
                .body("message", equalTo("Cadastro realizado com sucesso"))
                .body("_id", notNullValue())
                .extract()
                .path("_id");
    }

    @Test
    @Order(2)
    @DisplayName("POST /login — deve autenticar e retornar token Bearer JWT (200 OK)")
    void shouldAuthenticateAndReturnJwt() {
        Map<String, Object> credentials = Map.of(
                "email", EMAIL,
                "password", PASSWORD
        );

        authToken = given()
                .contentType(ContentType.JSON)
                .body(credentials)
            .when()
                .post("/login")
            .then()
                .statusCode(200)
                .body("message", equalTo("Login realizado com sucesso"))
                .body("authorization", startsWith("Bearer "))
                .extract()
                .path("authorization");
    }

    @Test
    @Order(3)
    @DisplayName("POST /produtos — deve bloquear criação sem token Authorization (401)")
    void shouldRejectProductCreationWithoutToken() {
        Map<String, Object> product = Map.of(
                "nome", "Produto Sem Token " + UNIQUE,
                "preco", 120,
                "descricao", "Teste negativo RestAssured",
                "quantidade", 3
        );

        given()
                .contentType(ContentType.JSON)
                .body(product)
            .when()
                .post("/produtos")
            .then()
                .statusCode(401)
                .body("message", containsString("Token de acesso ausente"));
    }

    @Test
    @Order(4)
    @DisplayName("CRUD /produtos — deve criar, consultar e excluir produto autenticado")
    void shouldExecuteProductCrudLifecycle() {
        Map<String, Object> product = Map.of(
                "nome", "Teclado RestAssured " + UNIQUE,
                "preco", 499,
                "descricao", "Criado via Java RestAssured + JUnit 5",
                "quantidade", 10
        );

        productId = given()
                .contentType(ContentType.JSON)
                .header("Authorization", authToken)
                .body(product)
            .when()
                .post("/produtos")
            .then()
                .statusCode(201)
                .body("_id", notNullValue())
                .extract()
                .path("_id");

        given()
            .when()
                .get("/produtos/{id}", productId)
            .then()
                .statusCode(200)
                .body("preco", equalTo(499))
                .body("quantidade", equalTo(10));

        given()
                .header("Authorization", authToken)
            .when()
                .delete("/produtos/{id}", productId)
            .then()
                .statusCode(200);
    }

    @AfterAll
    static void tearDown() {
        if (userId != null) {
            given()
                .when()
                    .delete("/usuarios/{id}", userId)
                .then()
                    .statusCode(anyOf(is(200), is(400)));
        }
    }
}
