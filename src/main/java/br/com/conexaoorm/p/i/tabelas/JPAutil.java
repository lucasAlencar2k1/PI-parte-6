
package br.com.conexaoorm.p.i.tabelas;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.Map;

public class JPAutil {
    private static final String PERSISTENCE_UNIT = "MyStockSystem-PU";
    private static EntityManagerFactory fabrica;

    public static synchronized EntityManager getEntityManager() {
        if (fabrica == null || !fabrica.isOpen()) {
            String senha = System.getenv("MSS_DB_PASSWORD");

            fabrica = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT,
                    Map.of("jakarta.persistence.jdbc.password", senha == null ? "" : senha));
        }
        return fabrica.createEntityManager();
    }
}
