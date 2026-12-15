package org.learning.designpatterns.creational;

public class AbstractFactoryDemo {

    public static void main(String[] args) {
        DatabaseFactory databaseFactory = new MySqlFactory();
        //databaseFactory = new MongoDbFactory();
        //databaseFactory = new MariaDbFactory();

        DatabaseConnection connection = databaseFactory.createConnection();
        QueryExecutor queryExecutor = databaseFactory.executeQuery();

        connection.connect();
        queryExecutor.execute("SELECT * FROM employees");
    }

}

// Abstract Products
interface DatabaseConnection {
    void connect();
}

interface QueryExecutor {
    void execute(String query);
}

// Abstract Factory
interface DatabaseFactory {
    DatabaseConnection createConnection();
    QueryExecutor executeQuery();
}

// Real Products MySql & MongoDB
class MySqlConnection implements DatabaseConnection {
    @Override
    public void connect() {
        System.out.println("Connected to MySql Database");
    }
}

class MySqlQueryExecutor implements QueryExecutor {
    @Override
    public void execute(String query) {
        System.out.println(" Executing Mysql Query -> " + query);
    }
}

class MongoDbConnection implements DatabaseConnection {
    @Override
    public void connect() {
        System.out.println("Connected to Mongo Database");
    }
}

class MongoDBQueryExecutor implements QueryExecutor {
    @Override
    public void execute(String query) {
        System.out.println(" Executing Mongo Query -> " + query);
    }
}

// Concrete Factories
class MySqlFactory implements DatabaseFactory {

    @Override
    public DatabaseConnection createConnection() {
        return new MySqlConnection();
    }

    @Override
    public QueryExecutor executeQuery() {
        return new MySqlQueryExecutor();
    }
}

class MongoDbFactory implements DatabaseFactory {

    @Override
    public DatabaseConnection createConnection() {
        return new MongoDbConnection();
    }

    @Override
    public QueryExecutor executeQuery() {
        return new MongoDBQueryExecutor();
    }
}

// future extension
class MariDBConnection implements DatabaseConnection {

    @Override
    public void connect() {
        System.out.println("Connected to Maria Database");
    }

}

class MariaQueryExecutor implements QueryExecutor {

    @Override
    public void execute(String query) {
        System.out.println(" Executing Maria Query -> " + query);
    }

}

class MariaDbFactory implements DatabaseFactory {

    @Override
    public DatabaseConnection createConnection() {
        return new MariDBConnection();
    }

    @Override
    public QueryExecutor executeQuery() {
        return new MariaQueryExecutor();
    }
}