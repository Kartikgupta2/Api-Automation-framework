package tests;

import config.Config;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.JsonUtils;
import utils.RequestUtils;

public class PostsApiTest {

    private RequestUtils requestUtils;
    private static final String TEST_DATA_PATH = "src/test/resources/testdata/";

    @BeforeClass
    public void setup() {
        requestUtils = new RequestUtils(Config.BASE_URL);
        System.out.println("=== API Automation Framework Started ===");
        System.out.println("Base URL: " + Config.BASE_URL);
    }

    // ── GET All Posts ─────────────────────────────────────
    @Test(priority = 1, description = "GET all posts - verify status 200 and list is not empty")
    public void testGetAllPosts() {
        Response response = requestUtils.get(Config.POSTS_ENDPOINT);

        System.out.println("[GET ALL] Status: " + response.getStatusCode());
        Assert.assertEquals(response.getStatusCode(), Config.STATUS_OK, "Status code mismatch");
        Assert.assertTrue(response.jsonPath().getList("$").size() > 0, "Posts list should not be empty");
        System.out.println("[GET ALL] Total posts fetched: " + response.jsonPath().getList("$").size());
    }

    // ── GET Post by ID ────────────────────────────────────
    @Test(priority = 2, description = "GET post by ID - verify correct post is returned")
    public void testGetPostById() {
        int postId = 1;
        Response response = requestUtils.getById(Config.POSTS_ENDPOINT, postId);

        System.out.println("[GET BY ID] Status: " + response.getStatusCode());
        Assert.assertEquals(response.getStatusCode(), Config.STATUS_OK);
        Assert.assertEquals(response.jsonPath().getInt("id"), postId, "Post ID mismatch");
        System.out.println("[GET BY ID] Post title: " + response.jsonPath().getString("title"));
    }

    // ── POST Create a new Post ────────────────────────────
    @Test(priority = 3, description = "POST create new post using JSON test data")
    public void testCreatePost() {
        String body = JsonUtils.readJson(TEST_DATA_PATH + "create_post.json").toString();
        Response response = requestUtils.post(Config.POSTS_ENDPOINT, body);

        System.out.println("[POST] Status: " + response.getStatusCode());
        Assert.assertEquals(response.getStatusCode(), Config.STATUS_CREATED);
        Assert.assertNotNull(response.jsonPath().getString("id"), "Created post should have an ID");
        System.out.println("[POST] Created Post ID: " + response.jsonPath().getString("id"));
    }

    // ── PUT Update a Post ─────────────────────────────────
    @Test(priority = 4, description = "PUT update existing post using JSON test data")
    public void testUpdatePost() {
        int postId = 1;
        String body = JsonUtils.readJson(TEST_DATA_PATH + "update_post.json").toString();
        Response response = requestUtils.put(Config.POSTS_ENDPOINT, postId, body);

        System.out.println("[PUT] Status: " + response.getStatusCode());
        Assert.assertEquals(response.getStatusCode(), Config.STATUS_OK);
        Assert.assertEquals(
            response.jsonPath().getString("title"),
            JsonUtils.getField(TEST_DATA_PATH + "update_post.json", "title"),
            "Updated title mismatch"
        );
        System.out.println("[PUT] Updated title: " + response.jsonPath().getString("title"));
    }

    // ── DELETE a Post ─────────────────────────────────────
    @Test(priority = 5, description = "DELETE a post by ID - verify status 200")
    public void testDeletePost() {
        int postId = 1;
        Response response = requestUtils.delete(Config.POSTS_ENDPOINT, postId);

        System.out.println("[DELETE] Status: " + response.getStatusCode());
        Assert.assertEquals(response.getStatusCode(), Config.STATUS_OK);
        System.out.println("[DELETE] Post " + postId + " deleted successfully");
    }

    // ── Negative Test: Invalid ID ─────────────────────────
    @Test(priority = 6, description = "GET with invalid ID - verify 404 response")
    public void testGetInvalidPost() {
        int invalidId = 99999;
        Response response = requestUtils.getById(Config.POSTS_ENDPOINT, invalidId);

        System.out.println("[NEGATIVE] Status: " + response.getStatusCode());
        Assert.assertEquals(response.getStatusCode(), Config.STATUS_NOT_FOUND);
        System.out.println("[NEGATIVE] 404 verified for invalid post ID: " + invalidId);
    }
}
