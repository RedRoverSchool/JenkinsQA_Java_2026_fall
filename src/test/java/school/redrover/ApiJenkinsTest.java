package school.redrover;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Ignore;
import org.testng.annotations.Test;
import school.redrover.common.BaseTest;
import school.redrover.common.ProjectUtils;

import java.io.File;
import java.util.Map;

import static io.restassured.RestAssured.given;

@Ignore
public class ApiJenkinsTest extends BaseTest {

    record JenkinsAuth(String crumbField, String crumb, Map<String, String> cookies) {}

    @JsonIgnoreProperties(ignoreUnknown = true)
    record JobInfo(String name, String displayName, String fullName, String description) {}

    private static final String JOB_NAME = "apiFreestyle";

    private RequestSpecification getJenkinsSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(ProjectUtils.getUrl())
                .setAuth(RestAssured.preemptive().basic(ProjectUtils.getUserName(), ProjectUtils.getPassword()))
                .build();
    }

    private JenkinsAuth getJenkinsAuth() {
        Response response = given()
                .spec(getJenkinsSpec())
                .when()
                .get("/crumbIssuer/api/json");

        return new JenkinsAuth(response.jsonPath().getString("crumbRequestField"), response.jsonPath().getString("crumb"), response.getCookies());
    }

    @Test
    public void testCheckJenkinsIsRunning() {
        given()
                .spec(getJenkinsSpec())
        .when()
                .get("/api/json")
        .then()
                .statusCode(200)
                .body("mode", Matchers.equalTo("NORMAL"));
    }

    @Test
    public void testCreateJob() {
        JenkinsAuth jenkinsAuth = getJenkinsAuth();
        File configFile = new File("src/test/resources/api/job-config.xml");

        given()
                .spec(getJenkinsSpec())
                .cookies(jenkinsAuth.cookies())
                .header("Content-Type", "application/xml")
                .header(jenkinsAuth.crumbField(), jenkinsAuth.crumb())
                .body(configFile)
                .queryParam("name", JOB_NAME)
                .when()
                .post("/createItem")
                .then()
                .statusCode(200);
    }

    @Test(dependsOnMethods = "testCreateJob")
    public void testJobCreated() {
        given()
                .spec(getJenkinsSpec())
                .when()
                .get("/api/json")
                .then()
                .statusCode(200)
                .body("jobs.name", Matchers.hasItem(JOB_NAME));
    }

    @Test(dependsOnMethods = "testJobCreated")
    public void testJobInfoPOJO() {
        JobInfo job = given()
                .spec(getJenkinsSpec())
                .when()
                .get("/job/%s/api/json".formatted(JOB_NAME))
                .then()
                .statusCode(200)
                .extract().as(JobInfo.class);

        Assert.assertEquals(job.name(), JOB_NAME);
        Assert.assertEquals(job.description(), "");
    }

    @Test(dependsOnMethods = "testJobInfoPOJO")
        public void testJobSchemaValidation() {
        given()
                .spec(getJenkinsSpec())
                .when()
                .get("/job/%s/api/json".formatted(JOB_NAME))
                .then()
                .statusCode(200)
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("api/job-schema.json"));
    }

    @Test(dependsOnMethods = "testJobSchemaValidation")
    public void testJobDelete() {
        JenkinsAuth jenkinsAuth = getJenkinsAuth();

        given()
                .spec(getJenkinsSpec())
                .cookies(jenkinsAuth.cookies())
                .header("Content-Type", "application/xml")
                .header(jenkinsAuth.crumbField(), jenkinsAuth.crumb())
                .when()
                .post("/job/%s/doDelete".formatted(JOB_NAME))
                .then()
                .statusCode(302);

        given()
                .spec(getJenkinsSpec())
                .when()
                .get("/job/%s/api/json".formatted(JOB_NAME))
                .then()
                .statusCode(404);
    }
}
