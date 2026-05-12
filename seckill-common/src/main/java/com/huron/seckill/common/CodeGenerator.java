package com.huron.seckill.common;

import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.engine.FreemarkerTemplateEngine;

/**
 * MyBatis-Plus 最新版代码生成器
 * 直接运行 main 方法
 */
public class CodeGenerator {
    public static void main(String[] args) {
        // 1. 数据库配置（只需要改这里！！！）
        String url = "jdbc:mysql://localhost:3306/seckill?useUnicode=true&characterEncoding=utf8&serverTimezone=Asia/Shanghai";
        String username = "root";
        String password = "21021036";

        // 2. 项目包配置（改这里！！！）
        String projectPath = System.getProperty("user.dir") + "/seckill-common"; // 自动获取项目根目录
        String parentPackage = "com.huron.seckill.common"; // 你的主包名
        String moduleName = ""; // 模块名，没有就留空

        FastAutoGenerator.create(url, username, password)
                .globalConfig(builder -> {
                    builder.author("huron") // 设置作者
                            .outputDir(projectPath + "/src/main/java/"); // 输出目录
                })
                .packageConfig(builder -> {
                    builder.parent(parentPackage) // 设置父包名
                            .entity("domain") // 设置实体类包名
                            .mapper("mapper") // 设置 Mapper 接口包名
                            .service("service") // 设置 Service 接口包名
                            .serviceImpl("service.impl") // 设置 Service 实现类包名
                            .xml("mappers"); // 设置 Mapper XML 文件包名
                })
                .strategyConfig(builder -> {
                    builder.addInclude("t_goods", "t_goods_detail", "t_goods_img", "t_seckill_activity", "t_seckill_goods", "t_seckill_order", "t_user") // 设置需要生成的表名
                            .addTablePrefix("t_")
                            .entityBuilder()
                            .enableLombok()
                            .enableTableFieldAnnotation()
                            .serviceBuilder().disableService().disableServiceImpl()
                            .controllerBuilder().disable()
                            .enableRestStyle()
                            .mapperBuilder().disableMapperXml(); // 启用 REST 风格
                })
                .templateEngine(new FreemarkerTemplateEngine()) // 使用 Freemarker 模板引擎
                .execute(); // 执行生成
    }
}