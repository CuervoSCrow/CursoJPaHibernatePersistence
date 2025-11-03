package org.example.video_1.config;

import com.zaxxer.hikari.HikariDataSource;
import jakarta.persistence.SharedCacheMode;
import jakarta.persistence.ValidationMode;
import jakarta.persistence.spi.ClassTransformer;
import jakarta.persistence.spi.PersistenceUnitInfo;
import jakarta.persistence.spi.PersistenceUnitTransactionType;

import javax.sql.DataSource;
import java.net.URL;
import java.util.List;
import java.util.Properties;

public class PersistenceUnitInfoImpl implements PersistenceUnitInfo {
//    Metodo para extraer las variables de entorno de forma segura
    private String getRequiredEnv(String key){
        String value = System.getenv(key);
        if((value==null)||value.trim().isEmpty()){
            throw new IllegalStateException("Variable de entorno requerida no encontrada "+key);
        }
        return value;
    }
    private String getEnvWithDefault(String key, String defaultValue){
        String value = System.getenv(key);
        return value != null ?value:defaultValue;
    }

    @Override
    public String getPersistenceUnitName() {
        return "lab-persistence-unit";
    }

    @Override
    public String getPersistenceProviderClassName() {
        return "org.hibernate.jpa.HibernatePersistenceProvider";
    }

    @Override
    public String getScopeAnnotationName() {
        return "";
    }

    @Override
    public List<String> getQualifierAnnotationNames() {
        return List.of();
    }

    @SuppressWarnings("removal")
    @Override
    public PersistenceUnitTransactionType getTransactionType() {
        return PersistenceUnitTransactionType.RESOURCE_LOCAL;
    }

    @Override
    public DataSource getJtaDataSource() {
        System.out.println("Configurando DataSource con variables de entorno....");
        try{
//            Obtener Variables de ENtorno Requeridas
            String mysqlUser = getRequiredEnv("MYSQL_USER");
            String mysqlPass = getRequiredEnv("MYSQL_PASS");

//            Obtener Variables opcionales con valores por defecto
            String mysqlHost = getEnvWithDefault("MYSQL_HOST","localhost");
            String mysqlPort = getEnvWithDefault("MYSQL_PORT","3306");
            String mysqlBD = getEnvWithDefault("MYSQL_BD","persistencia");

//            Construir el jdbc URL
            String jdbcUrl = String.format(
                    "jdbc:mysql://%s:%s/%s?useSSl=false&serverTimezone=UTC"+
                    "&allowPublicKeyRetrieval=true",mysqlHost,mysqlPort,mysqlBD
            );

            HikariDataSource ds = new HikariDataSource();
            ds.setJdbcUrl(jdbcUrl);
            ds.setUsername(mysqlUser);
            ds.setPassword(mysqlPass);

//            Configuracion Adicional de Hikari para mejorar el rendimiento
            ds.setMaximumPoolSize(10);
            ds.setMinimumIdle(2);
            ds.setConnectionTimeout(30000);
            ds.setIdleTimeout(600000);
            ds.setMaxLifetime(1800000);

            System.out.println("DataSource COnfigurado exitosamente");
            System.out.println("Host: "+mysqlHost+" : "+mysqlPort);
            System.out.println("Base de Datos: "+mysqlBD);
            System.out.println("Usuario: "+mysqlUser);

            return ds;
        }catch(IllegalStateException e){
            System.err.println(e.getMessage());
            throw new RuntimeException("No se pudo configurar el DataSource. Verifica las "+
                    "variables de entorno."+e);
        }
    }

    @Override
    public DataSource getNonJtaDataSource() {
        return null;
    }

    @Override
    public List<String> getMappingFileNames() {
        return List.of();
    }

    @Override
    public List<URL> getJarFileUrls() {
        return List.of();
    }

    @Override
    public URL getPersistenceUnitRootUrl() {
        return null;
    }

    @Override
    public List<String> getManagedClassNames() {
        return List.of(
                "org.example.video_1.model.Empleado"
        );
    }

    @Override
    public boolean excludeUnlistedClasses() {
        return false;
    }

    @Override
    public SharedCacheMode getSharedCacheMode() {
        return null;
    }

    @Override
    public ValidationMode getValidationMode() {
        return null;
    }

    @Override
    public Properties getProperties(){
        Properties props = new Properties();
//        Configuracion importante que falta
        props.put("hibernate.hbm2ddl.auto","update");
        props.put("hibernate.show_sql","true");
        props.put("hibernate.format_sql","true");
//        props.put("hibernate.transaction.jta.plataform",
//                "org.hibernate.engine.transaction.jta.platform.internal.NoJtaPlataform");
        props.put("hibernate.dialect","org.hibernate.dialect.MySQLDialect");
//        props.put("hibernate.connection.provider_class",
//                "com.zaxxer.hikari.hibernate.HikariConnectionProvider");
        return props;
    }

    @Override
    public String getPersistenceXMLSchemaVersion() {
        return "";
    }

    @Override
    public ClassLoader getClassLoader() {
        return null;
    }

    @Override
    public void addTransformer(ClassTransformer transformer) {

    }

    @Override
    public ClassLoader getNewTempClassLoader() {
        return null;
    }
}
