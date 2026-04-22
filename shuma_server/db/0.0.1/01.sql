
-- 创建账号
CREATE USER 'hx_local_user'@'localhost' IDENTIFIED BY 'DxhShuMa123!';
GRANT SELECT, INSERT, UPDATE, DELETE ON db_shuma.* TO 'hx_local_user'@'localhost';
FLUSH PRIVILEGES;

CREATE USER 'hx_remote_user'@'%' IDENTIFIED BY 'DxhShuMa123!';
GRANT SELECT, INSERT, UPDATE, DELETE ON db_shuma.* TO 'hx_remote_user'@'%';
FLUSH PRIVILEGES;

-- 创建数据库
CREATE DATABASE `db_shuma` CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE db_shuma;

-- 创建测试表
DROP TABLE IF EXISTS `HX_TEST`;
CREATE TABLE `HX_TEST`
(
   `ID`                 varchar(18)  NOT NULL,
   `NAME`               varchar(255)  NOT NULL COMMENT '名称',
   `COMMENTS`           varchar(255)  DEFAULT NULL COMMENT '备注',
   `MODIFICATION_NUM`   int NOT NULL DEFAULT '0' COMMENT '修改记录号',
   `CREATED_BY`         varchar(18) NOT NULL DEFAULT 'ADMIN0000000000001' COMMENT '创建人',
   `CREATED`            datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
   `LAST_UPD_BY`        varchar(18)  NOT NULL DEFAULT 'ADMIN0000000000001' COMMENT '修改人',
   `LAST_UPD`           datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
   PRIMARY KEY (`ID`) USING BTREE,
   UNIQUE KEY `NAME` (`NAME`) USING BTREE
) ENGINE=InnoDB
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;
    COMMENT='测试表';