package com.example.batchkafka.reader;

import com.example.batchkafka.model.Employee;
import org.springframework.batch.item.database.JdbcPagingItemReader;
import org.springframework.batch.item.database.Order;
import org.springframework.batch.item.database.support.MySqlPagingQueryProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.BeanPropertyRowMapper;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.Map;

@Configuration
public class DbEmployeeReader {

    @Bean
    public JdbcPagingItemReader<Employee> dbReader(DataSource dataSource) {

        JdbcPagingItemReader<Employee> reader =
                new JdbcPagingItemReader<>();

        reader.setDataSource(dataSource);
        reader.setPageSize(3);
        reader.setRowMapper(new BeanPropertyRowMapper<>(Employee.class));

        MySqlPagingQueryProvider queryProvider =
                new MySqlPagingQueryProvider();

        queryProvider.setSelectClause("employee_id, first_name, last_name, email");
        queryProvider.setFromClause("from employee");

        Map<String, Order> sortKeys = new HashMap<>();
        sortKeys.put("employee_id", Order.ASCENDING);

        queryProvider.setSortKeys(sortKeys);

        reader.setQueryProvider(queryProvider);

        return reader;
    }

}