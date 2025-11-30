package com.dingzk.smartbi.generator;

import cn.hutool.core.lang.Dict;
import cn.hutool.setting.yaml.YamlUtil;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.codegen.Generator;
import com.mybatisflex.codegen.config.ColumnConfig;
import com.mybatisflex.codegen.config.GlobalConfig;
import com.mybatisflex.core.keygen.KeyGenerators;
import com.zaxxer.hikari.HikariDataSource;

import java.util.Map;

public class MyBatisFlexCodeGenerator {

    public static void main(String[] args) {
        Dict dict = YamlUtil.loadByPath("application-local.yml");
        Map<String, String> dbPropertiesMap = dict.getByPath("spring.datasource");

        //配置数据源
        HikariDataSource dataSource = new HikariDataSource();
        dataSource.setJdbcUrl(dbPropertiesMap.get("url"));
        dataSource.setUsername(dbPropertiesMap.get("username"));
        dataSource.setPassword(dbPropertiesMap.get("password"));

        //创建配置内容，两种风格都可以。
        GlobalConfig globalConfig = createGlobalConfig();

        //通过 datasource 和 globalConfig 创建代码生成器
        Generator generator = new Generator(dataSource, globalConfig);

        //生成代码
        generator.generate();
    }

    public static GlobalConfig createGlobalConfig() {
        final String[] tableNames = {"user"};

        //创建配置内容
        GlobalConfig globalConfig = new GlobalConfig();

        // 设置 Javadoc
        globalConfig.getJavadocConfig()
                .setAuthor("dingzk")
                .setSince("");

        //设置根包
        globalConfig.getPackageConfig()
                .setBasePackage("com.generator");

        //设置表前缀和只生成哪些表，setGenerateTable 未配置时，生成所有表
        globalConfig.getStrategyConfig()
                .setGenerateTable(tableNames);

        //设置生成 entity 并启用 Lombok
        globalConfig.enableEntity()
                .setWithLombok(true)
                .setOverwriteEnable(true)
                .setJdkVersion(21);

        //设置生成 mapper
        globalConfig.enableMapper()
                .setOverwriteEnable(true);

        // 设置生成 service
        globalConfig.enableService()
                .setOverwriteEnable(true);
        globalConfig.enableServiceImpl()
                .setOverwriteEnable(true);

        globalConfig.getEntityConfig()
                .setAlwaysGenColumnAnnotation(true)
                .setWithLombok(true);

        globalConfig.enableMapperXml();

        // 设置 id、deleted
        ColumnConfig idColumnConfig = new ColumnConfig();
        idColumnConfig.setPrimaryKey(true);
        idColumnConfig.setColumnName("id");
        idColumnConfig.setKeyType(KeyType.Generator);
        idColumnConfig.setKeyValue(KeyGenerators.snowFlakeId);
        ColumnConfig deletedColumnConfig = new ColumnConfig();
        deletedColumnConfig.setColumnName("deleted");
        deletedColumnConfig.setLogicDelete(true);
        globalConfig.getStrategyConfig()
                .setColumnConfig(idColumnConfig)
                .setColumnConfig(deletedColumnConfig);

        return globalConfig;
    }
}