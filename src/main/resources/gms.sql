USE gms;
CREATE TABLE `user` (
                        `id` INT NOT NULL AUTO_INCREMENT COMMENT '用户id',
                        `username` VARCHAR(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '用户名',
                        `password` VARCHAR(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '用户密码(使用加密方式)',
                        `role` VARCHAR(10) DEFAULT 'user' COMMENT '用户角色默认普通用户',
                        `create_time` DATETIME DEFAULT NULL COMMENT '创建时间',
                        `status` INT DEFAULT '1' COMMENT '角色状态（默认启用）',
                        `update_time` DATETIME DEFAULT NULL COMMENT '用户更新资料时间',
                        PRIMARY KEY (`id`)
) ENGINE=INNODB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE waste_category (
                                category_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '分类ID',
                                category_name VARCHAR(50) NOT NULL COMMENT '分类名称（如：可回收物、有害垃圾）',
                                description TEXT COMMENT '分类描述与指导信息',
                                create_time DATETIME DEFAULT CURRENT_TIMESTAMP
);
CREATE TABLE waste_info (
                            waste_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '垃圾ID',
                            waste_name VARCHAR(100) NOT NULL COMMENT '垃圾名称',
                            category_id INT NOT NULL COMMENT '所属分类ID',
                            disposal_guide TEXT COMMENT '投放指导信息',
                            image_url VARCHAR(255) COMMENT '垃圾图片URL（可选）',
                            FOREIGN KEY (category_id) REFERENCES waste_category(category_id)
);
CREATE TABLE `disposal_record` (
                                   `record_id` INT NOT NULL AUTO_INCREMENT COMMENT '投放记录ID',
                                   `user_id` INT NOT NULL COMMENT '用户ID，关联user表',
                                   `waste_name` VARCHAR(100) NOT NULL COMMENT '投放的垃圾名称',
                                   `user_classify_id` INT DEFAULT NULL COMMENT '用户选择的分类ID（关联waste_category表）',
                                   `actual_classify_id` INT DEFAULT NULL COMMENT '系统识别的正确分类ID（关联waste_category表）',
                                   `is_correct` TINYINT(1) DEFAULT '0' COMMENT '投放是否正确（1-正确，0-错误）',
                                   `error_msg` VARCHAR(255) DEFAULT NULL COMMENT '分类错误时的提示信息或指导',
                                   `process_status` VARCHAR(20) DEFAULT '待处理' COMMENT '垃圾处理进度：待处理/运输中/已处理/已归档',
                                   `disposal_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '投放时间',
                                   `feedback_time` DATETIME DEFAULT NULL COMMENT '管理员反馈或处理完成时间',
                                   PRIMARY KEY (`record_id`),
                                   KEY `idx_user_id` (`user_id`) USING BTREE,
                                   KEY `idx_disposal_time` (`disposal_time`) USING BTREE,
                                   CONSTRAINT `fk_record_user` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`) ON DELETE CASCADE
) ENGINE=INNODB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='垃圾投放记录表';
CREATE TABLE `feedback` (
                            `feedback_id` INT NOT NULL AUTO_INCREMENT COMMENT '反馈ID',
                            `user_id` INT NOT NULL COMMENT '发送建议的用户ID，关联user表',
                            `title` VARCHAR(100) DEFAULT NULL COMMENT '建议标题（可选，方便管理员快速浏览）',
                            `content` TEXT NOT NULL COMMENT '建议的具体内容',
                            `reply_content` TEXT DEFAULT NULL COMMENT '管理员的回复/反馈内容',
                            `status` VARCHAR(20) DEFAULT '待处理' COMMENT '反馈状态跟踪：待处理/处理中/已完成/已关闭',
                            `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '建议发送时间',
                            `reply_time` DATETIME DEFAULT NULL COMMENT '管理员回复时间',
                            `admin_id` INT DEFAULT NULL COMMENT '处理该反馈的管理员ID（也关联user表，role为admin的用户）',
                            PRIMARY KEY (`feedback_id`),
                            KEY `idx_feedback_user` (`user_id`) USING BTREE,
                            KEY `idx_feedback_status` (`status`) USING BTREE,
                            KEY `idx_feedback_time` (`create_time`) USING BTREE,
                            CONSTRAINT `fk_feedback_user` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`) ON DELETE CASCADE
) ENGINE=INNODB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='建议反馈表';
INSERT INTO waste_category (category_name, description, create_time) VALUES
                                                                         ('可回收物', '可回收物是指适宜回收利用和资源化利用的废弃物，主要包括废纸、废塑料、废金属、废玻璃、废织物等。投放要求：清洁干燥，避免污染，轻投轻放。', NOW()),
                                                                         ('有害垃圾', '有害垃圾是指对人体健康或自然环境造成直接或潜在危害的废弃物。主要包括废电池、废荧光灯管、废温度计、废药品及其包装物、废油漆溶剂及其包装物等。投放要求：投放时请注意轻放；易破损的请连带包装或包裹后轻放；如易挥发，请密封后投放。', NOW()),
                                                                         ('厨余垃圾', '厨余垃圾是指易腐烂的、含有机质的生活垃圾，包括家庭厨余垃圾、餐厨垃圾和其他厨余垃圾等。主要包括菜叶、剩饭、果皮、蛋壳、茶渣、骨头等。投放要求：纯流质的食物垃圾，如牛奶等，应直接倒进下水口；有包装物的湿垃圾应将包装物去除后分类投放，包装物请投放到对应的可回收物或干垃圾容器。', NOW()),
                                                                         ('其他垃圾', '其他垃圾是指除可回收物、有害垃圾、厨余垃圾以外的其他生活废弃物。主要包括受污染与无法再生的纸张、受污染或其他不可回收的玻璃、塑料袋与其他受污染的塑料制品、破旧陶瓷品、妇女卫生用品、一次性餐具、烟头等。投放要求：尽量沥干水分，难以辨识类别的生活垃圾投入其他垃圾容器内。', NOW());


