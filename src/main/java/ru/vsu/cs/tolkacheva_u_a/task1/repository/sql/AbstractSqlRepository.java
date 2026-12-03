package ru.vsu.cs.tolkacheva_u_a.task1.repository.sql;

import ru.vsu.cs.tolkacheva_u_a.task1.database.DatabaseExecutor;
import ru.vsu.cs.tolkacheva_u_a.task1.entity.AbstractEntity;
import ru.vsu.cs.tolkacheva_u_a.task1.repository.Repository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public abstract class AbstractSqlRepository<E extends AbstractEntity>
        implements Repository<E> {

    private final String deleteSql;
    private final String findByIdSql;
    private final String findAllSql;
    private final String existsByIdSql;

    protected AbstractSqlRepository(
            String deleteSql,
            String findByIdSql,
            String findAllSql,
            String existsByIdSql
    ) {
        this.deleteSql = deleteSql;
        this.findByIdSql = findByIdSql;
        this.findAllSql = findAllSql;
        this.existsByIdSql = existsByIdSql;
    }

    protected abstract E mapRow(ResultSet resultSet)
            throws SQLException;

    @Override
    public void deleteById(UUID id) {
        DatabaseExecutor.execute(connection -> {
            try (PreparedStatement statement =
                         connection.prepareStatement(deleteSql)) {

                statement.setObject(1, id);
                statement.executeUpdate();

                return null;
            }
        });
    }

    @Override
    public Optional<E> findById(UUID id) {
        return DatabaseExecutor.execute(connection -> {
            try (PreparedStatement statement =
                         connection.prepareStatement(findByIdSql)) {

                statement.setObject(1, id);

                try (ResultSet resultSet = statement.executeQuery()) {
                    if (resultSet.next()) {
                        return Optional.of(mapRow(resultSet));
                    }

                    return Optional.empty();
                }
            }
        });
    }

    @Override
    public List<E> findAll() {
        return DatabaseExecutor.execute(connection -> {
            List<E> entities = new ArrayList<>();

            try (PreparedStatement statement =
                         connection.prepareStatement(findAllSql);
                 ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {
                    entities.add(mapRow(resultSet));
                }
            }

            return entities;
        });
    }

    @Override
    public boolean existsById(UUID id) {
        return DatabaseExecutor.execute(connection -> {
            try (PreparedStatement statement =
                         connection.prepareStatement(existsByIdSql)) {

                statement.setObject(1, id);

                try (ResultSet resultSet = statement.executeQuery()) {
                    return resultSet.next()
                            && resultSet.getBoolean(1);
                }
            }
        });
    }
}
