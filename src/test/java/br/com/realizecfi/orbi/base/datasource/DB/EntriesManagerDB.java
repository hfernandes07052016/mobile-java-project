package br.com.realizecfi.orbi.base.datasource.DB;

import br.com.realizecfi.orbi.base.util.PropertiesUtil;

import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class EntriesManagerDB extends ConnectionSQLServerDB {
    String queryFindToken = "select top 1 token from confirmation_token\n"
            + "where key_value = '%s' ORDER BY time_request_token DESC";

    private PropertiesUtil propertiesUtil;

    public EntriesManagerDB() throws IOException {
        propertiesUtil = new PropertiesUtil();
        connectionString = propertiesUtil.getPropertyByName("orbi.db.pix.entries.manager.service.server");
    }

    public Integer getToken(String keyValue) {
        Integer token = null;
        try {
            openSqlServerConnection();
            String formattedQuery = String.format(queryFindToken, keyValue);
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(formattedQuery);

            rs.next();
            token = rs.getInt("token");
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeSqlServerConnection();
        }

        return token;
    }
}
