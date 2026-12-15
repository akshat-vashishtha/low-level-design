package org.learning.designpatterns.structural;

import java.util.HashMap;
import java.util.Map;

public class ProxyDemo {
    public static void main(String[] args) {
        UserRepository repo = new ProxyUserRepository(new RealUserRepository());
        UserService service = new UserService(repo);

        service.printUser(1);
        service.printUser(1);
        service.printUser(2);
        service.printUser(1);
    }
}

interface UserRepository {
    String findNameById(int id);
}

class RealUserRepository implements UserRepository {
    @Override
    public String findNameById(int id) {
        System.out.println(" Real query for id=" + id);
        return "User-" + id;
    }
}

class ProxyUserRepository implements UserRepository {
    private final UserRepository real;
    private final Map<Integer, String> cache = new HashMap<>();

    ProxyUserRepository(UserRepository real) {
        this.real = real;
    }

    @Override
    public String findNameById(int id) {
        if (cache.containsKey(id)) {
            System.out.println("   [Proxy] hit for id=" + id);
            return cache.get(id);
        }
        String name = real.findNameById(id);
        cache.put(id, name);
        return name;
    }
}

class UserService {
    private final UserRepository repo;

    UserService(UserRepository repo) {
        this.repo = repo;
    }

    void printUser(int id) {
        System.out.println("Name: " + repo.findNameById(id));
    }
}