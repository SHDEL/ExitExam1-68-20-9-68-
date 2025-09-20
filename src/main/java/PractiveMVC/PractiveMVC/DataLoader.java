package PractiveMVC.PractiveMVC;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import PractiveMVC.PractiveMVC.entity.Pledge;
import PractiveMVC.PractiveMVC.entity.Project;
import PractiveMVC.PractiveMVC.entity.User;

import java.io.File;
import java.util.List;

public class DataLoader {

    private static final ObjectMapper mapper = new ObjectMapper();

    public static List<Project> loadProjects() throws Exception {
        return mapper.readValue(
                new File("src/main/resources/data/projects.json"),
                new TypeReference<List<Project>>() {}
        );
    }

    public static List<User> loadUsers() throws Exception {
        return mapper.readValue(
                new File("src/main/resources/data/user.json"),
                new TypeReference<List<User>>() {}
        );
    }

    public static List<Pledge> loadPledges() throws Exception {
        return mapper.readValue(
                new File("src/main/resources/data/pledges.json"),
                new TypeReference<List<Pledge>>() {}
        );
    }
}
