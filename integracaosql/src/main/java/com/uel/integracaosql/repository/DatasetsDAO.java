package com.uel.integracaosql.repository;

import com.uel.integracaosql.model.Dataset;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

@SuppressWarnings("unused")

@Repository

public class DatasetsDAO{

    @Autowired

    private DataSource dataSource;

    public void inserir_dataset(Dataset dataset){

        String sql = "INSERT INTO datasets(id_creator,description,date_hour,source) VALUES(?,?,?,?)";

        try(Connection conn = dataSource.getConnection();
            PreparedStatement novo = conn.prepareStatement(sql)){

                novo.setInt(1,dataset.getId_creator());

                novo.setString(2, dataset.getDescription());

                novo.setObject(3, dataset.getDate_hour());


                novo.setString(4,dataset.getSource());

                novo.executeUpdate();

                } catch(SQLException message){

            System.out.println("ERROR!! Can't possible insert dataset");

            throw new RuntimeException(message);
        }

        }
    }

