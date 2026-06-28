package utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import models.TestData;

import java.io.File;

public class JsonUtils {
    private static final ObjectMapper mapper = new ObjectMapper();

    public static <T> T readJson(
            String filePath,
            Class<T> clazz) {
                try {
                    return mapper.readValue(new File(filePath),clazz);
                }
                catch (Exception e) {
                    throw new RuntimeException("Can not read json file:" + filePath, e);
                }
    }


//    public static TestData getTestData() {
//        try {
//            ObjectMapper mapper = new ObjectMapper();
//            return mapper.readValue(new File("src/test/resources/testdata/users.json"), TestData.class);
//        }
//        catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//    }
}
