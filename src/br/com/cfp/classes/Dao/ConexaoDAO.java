package br.com.cfp.classes.Dao;

import br.com.cfp.classes.clExceptions;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexaoDAO {

    private Connection conn = null;
    public Statement stm;
    public ResultSet rs;

    public static Connection getConnection() throws clExceptions {
        Connection conn = null;
        try {
            try {
                Class.forName("org.hsqldb.jdbc.JDBCDriver");
            } catch (ClassNotFoundException ignored) {
                Class.forName("org.hsqldb.jdbcDriver");
            }

            try {
                conn = DriverManager.getConnection(
                        "jdbc:hsqldb:hsql://localhost/CFPBD", "SA", "");
            } catch (SQLException serverError) {
                String diretorioBanco = System.getProperty("cfp.database.dir", "db");
                conn = DriverManager.getConnection(
                        "jdbc:hsqldb:file:" + diretorioBanco + "/CFPDAO", "SA", "");
            }

            inicializarBanco(conn);
            return conn;
        } catch (SQLException e) {
            throw new clExceptions("Problemas ao conectar no banco de dados \nERRO: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            throw new clExceptions("O driver do banco não foi encontrado \nErro: " + e.getMessage());
        }
    }

    private static void inicializarBanco(Connection conn) throws SQLException {
        DatabaseMetaData meta = conn.getMetaData();
        Statement statement = conn.createStatement();

        criarTabelaSeNecessario(meta, statement, "USUARIO",
                "CREATE TABLE USUARIO (CODIGO INT NOT NULL, NOME VARCHAR(20), "
                + "USUARIO VARCHAR(15), SENHA VARCHAR(15), PRIMARY KEY(CODIGO))");
        criarTabelaSeNecessario(meta, statement, "PESSOAS",
                "CREATE TABLE PESSOAS (CODIGO INT NOT NULL, NOME VARCHAR(200), "
                + "RG NUMERIC, GENERO VARCHAR(1), EMAIL VARCHAR(50), PROFISSAO VARCHAR(50), "
                + "TELEFONE VARCHAR(11), CPF VARCHAR(11), COD_USUARIO INT, PRIMARY KEY(CODIGO))");
        criarTabelaSeNecessario(meta, statement, "RENDA",
                "CREATE TABLE RENDA (CODIGO INT NOT NULL, NOME VARCHAR(50), RENDA DOUBLE, "
                + "PERIODOINICIAL VARCHAR(10), PERIODOFINAL VARCHAR(10), OBSERVACOES VARCHAR(50), "
                + "COD_USUARIO INT, PRIMARY KEY(CODIGO))");
        criarTabelaSeNecessario(meta, statement, "DIVIDAS",
                "CREATE TABLE DIVIDAS (CODIGO INT NOT NULL, DESCRICAO VARCHAR(200), VALOR DOUBLE, "
                + "DTINICIAL VARCHAR(10), DTFINAL VARCHAR(10), STATUS VARCHAR(1), COD_USUARIO INT, "
                + "PRIMARY KEY(CODIGO))");

        ResultSet usuario = statement.executeQuery(
                "SELECT CODIGO FROM USUARIO WHERE USUARIO='Admin'");
        if (!usuario.next()) {
            statement.executeUpdate(
                    "INSERT INTO USUARIO(CODIGO,NOME,USUARIO,SENHA) "
                    + "VALUES(1,'Admin','Admin','123')");
        }
        usuario.close();
        statement.close();
    }

    private static void criarTabelaSeNecessario(DatabaseMetaData meta,
                                                Statement statement,
                                                String tabela,
                                                String createSql) throws SQLException {
        ResultSet rs = meta.getTables(null, null, tabela, new String[]{"TABLE"});
        boolean existe = rs.next();
        rs.close();
        if (!existe) {
            statement.executeUpdate(createSql);
        }
    }

    public void executaSQL(String sql) throws clExceptions {
        try {
            conn = getConnection();
            stm = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,
                    ResultSet.CONCUR_READ_ONLY);
            rs = stm.executeQuery(sql);
        } catch (SQLException ex) {
            throw new clExceptions("erro de execução no comando sql para o banco de dados \n ERRO: " + ex.getMessage());
        }
    }
}
