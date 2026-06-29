package com.timepass.demo;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
//@Profile("dev")
@ConditionalOnProperty(name = "db.type", havingValue = "mysql")
public class MySqlDb implements DB {
    public void saveToDb(String name){
        System.out.println("Saving User to db: "+name);
    }

    @Override
    public void save(String name) {
        System.out.println("Saving User to MySQL db: "+name);
    }
}
