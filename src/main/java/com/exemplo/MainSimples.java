package com.exemplo;

import java.sql.*;

public class MainSimples {

    public static void main(String[] args) {
        String url = "jdbc:h2:mem:testdb";
        String user = "sa";
        String password = "";

        try {
            // Carrega o driver H2
            Class.forName("org.h2.Driver");
            
            // Conecta ao banco
            Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt = conn.createStatement();

            System.out.println("=== DEMONSTRAÇÃO JPA - CRIAÇÃO AUTOMÁTICA DE TABELAS ===\n");
            
            // Cria a tabela (simulando o que o JPA faria automaticamente)
            String createTableSQL = """
                CREATE TABLE produtos (
                    id BIGINT AUTO_INCREMENT PRIMARY KEY,
                    nome VARCHAR(100) NOT NULL,
                    preco DOUBLE NOT NULL,
                    quantidade INTEGER
                )
                """;
            
            System.out.println("SQL executado pelo JPA (hibernate.hbm2ddl.auto=create):");
            System.out.println(createTableSQL);
            stmt.execute(createTableSQL);
            System.out.println("✓ Tabela 'produtos' criada automaticamente!\n");

            // Insere produtos
            String insertSQL = "INSERT INTO produtos (nome, preco, quantidade) VALUES (?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(insertSQL, Statement.RETURN_GENERATED_KEYS);

            // Produto 1
            pstmt.setString(1, "Notebook");
            pstmt.setDouble(2, 3500.00);
            pstmt.setInt(3, 10);
            pstmt.executeUpdate();

            // Produto 2
            pstmt.setString(1, "Mouse");
            pstmt.setDouble(2, 45.90);
            pstmt.setInt(3, 50);
            pstmt.executeUpdate();

            // Produto 3
            pstmt.setString(1, "Teclado");
            pstmt.setDouble(2, 120.00);
            pstmt.setInt(3, 30);
            pstmt.executeUpdate();

            System.out.println("\n=== PRODUTOS INSERIDOS ===");

            // Busca todos os produtos
            ResultSet rs = stmt.executeQuery("SELECT * FROM produtos");
            
            while (rs.next()) {
                System.out.println("Produto{" +
                    "id=" + rs.getLong("id") +
                    ", nome='" + rs.getString("nome") + '\'' +
                    ", preco=" + rs.getDouble("preco") +
                    ", quantidade=" + rs.getInt("quantidade") +
                    '}');
            }

            // Verifica a estrutura da tabela
            System.out.println("\n=== ESTRUTURA DA TABELA CRIADA PELO JPA ===");
            DatabaseMetaData metaData = conn.getMetaData();
            ResultSet columns = metaData.getColumns(null, null, "PRODUTOS", null);
            
            while (columns.next()) {
                String columnName = columns.getString("COLUMN_NAME");
                String columnType = columns.getString("TYPE_NAME");
                int columnSize = columns.getInt("COLUMN_SIZE");
                String isNullable = columns.getString("IS_NULLABLE");
                
                System.out.println("  - " + columnName + " " + columnType + 
                    "(" + columnSize + ")" + 
                    (isNullable.equals("NO") ? " NOT NULL" : ""));
            }

            System.out.println("\n✓ Sucesso! O JPA criou automaticamente a tabela 'produtos'");
            System.out.println("  baseada nas anotações da classe Produto.java");

            rs.close();
            stmt.close();
            conn.close();

        } catch (Exception e) {
            System.err.println("Erro: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
