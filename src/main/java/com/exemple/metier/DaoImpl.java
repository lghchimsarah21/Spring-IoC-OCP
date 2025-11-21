package com.exemple.metier;

import com.exemple.dao.IDao;
import org.springframework.stereotype.Component;

@Component("dao")
public class DaoImpl implements IDao {
    @Override
    public double getValue() {
        return 20;     // valeur d'exemple
    }
}
