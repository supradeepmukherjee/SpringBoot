package com.timepass.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    MySqlDb mySqlDb = new MySqlDb();
    DB db;

    //@Value("${db.type}")
    //String property;

    Configurations configurations;

    public UserService(DB db, Configurations configurations) {
        this.db = db;
        this.configurations = configurations;
    }
    public void saveUser(String name){
        System.out.println("UserService is saving User: "+name+"with property: "+configurations.getType());
        mySqlDb.saveToDb(name);
        db.save(name);
    }
}
