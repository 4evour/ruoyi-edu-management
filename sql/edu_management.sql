-- 教务管理基础业务表与菜单
-- 导入顺序：先导入 sql/ry_20260417.sql，再导入本文件。

drop table if exists edu_student;
drop table if exists edu_teacher;
drop table if exists edu_class;
drop table if exists edu_major;
drop table if exists edu_college;

-- 学院表
create table edu_college (
  college_id      bigint(20)      not null auto_increment    comment '学院ID',
  college_code    varchar(30)     not null                   comment '学院编号',
  college_name    varchar(100)    not null                   comment '学院名称',
  short_name      varchar(50)     default ''                 comment '学院简称',
  leader          varchar(50)     default ''                 comment '负责人',
  phone           varchar(20)     default ''                 comment '联系电话',
  address         varchar(200)    default ''                 comment '办公地址',
  status          char(1)         default '0'                comment '状态（0正常 1停用）',
  create_by       varchar(64)     default ''                 comment '创建者',
  create_time     datetime                                   comment '创建时间',
  update_by       varchar(64)     default ''                 comment '更新者',
  update_time     datetime                                   comment '更新时间',
  remark          varchar(500)    default null               comment '备注',
  primary key (college_id),
  unique key uk_edu_college_code (college_code)
) engine=innodb auto_increment=100 comment = '学院表';

-- 专业表
create table edu_major (
  major_id        bigint(20)      not null auto_increment    comment '专业ID',
  major_code      varchar(30)     not null                   comment '专业编号',
  major_name      varchar(100)    not null                   comment '专业名称',
  college_id      bigint(20)      not null                   comment '所属学院ID',
  manager         varchar(50)     default ''                 comment '负责人',
  education_level varchar(30)     default ''                 comment '培养层次',
  length_of_schooling int(2)      default null               comment '学制',
  status          char(1)         default '0'                comment '状态（0正常 1停用）',
  create_by       varchar(64)     default ''                 comment '创建者',
  create_time     datetime                                   comment '创建时间',
  update_by       varchar(64)     default ''                 comment '更新者',
  update_time     datetime                                   comment '更新时间',
  remark          varchar(500)    default null               comment '备注',
  primary key (major_id),
  unique key uk_edu_major_code (major_code),
  key idx_edu_major_college (college_id)
) engine=innodb auto_increment=100 comment = '专业表';

-- 班级表
create table edu_class (
  class_id        bigint(20)      not null auto_increment    comment '班级ID',
  class_code      varchar(30)     not null                   comment '班级编号',
  class_name      varchar(100)    not null                   comment '班级名称',
  college_id      bigint(20)      not null                   comment '所属学院ID',
  major_id        bigint(20)      not null                   comment '所属专业ID',
  grade           varchar(20)     default ''                 comment '年级',
  head_teacher_id bigint(20)      default null               comment '班主任ID',
  student_count   int(5)          default 0                  comment '学生人数',
  status          char(1)         default '0'                comment '状态（0正常 1停用）',
  create_by       varchar(64)     default ''                 comment '创建者',
  create_time     datetime                                   comment '创建时间',
  update_by       varchar(64)     default ''                 comment '更新者',
  update_time     datetime                                   comment '更新时间',
  remark          varchar(500)    default null               comment '备注',
  primary key (class_id),
  unique key uk_edu_class_code (class_code),
  key idx_edu_class_major (major_id),
  key idx_edu_class_college (college_id)
) engine=innodb auto_increment=100 comment = '班级表';

-- 教师表
create table edu_teacher (
  teacher_id      bigint(20)      not null auto_increment    comment '教师ID',
  teacher_code    varchar(30)     not null                   comment '教师工号',
  teacher_name    varchar(50)     not null                   comment '教师姓名',
  sex             char(1)         default '2'                comment '性别（0男 1女 2未知）',
  college_id      bigint(20)      not null                   comment '所属学院ID',
  title           varchar(50)     default ''                 comment '职称',
  phone           varchar(20)     default ''                 comment '联系电话',
  email           varchar(100)    default ''                 comment '电子邮箱',
  hire_date       date                                      comment '入职日期',
  is_head_teacher char(1)         default 'N'                comment '是否班主任（Y是 N否）',
  status          char(1)         default '0'                comment '状态（0在职 1离职 2停用）',
  create_by       varchar(64)     default ''                 comment '创建者',
  create_time     datetime                                   comment '创建时间',
  update_by       varchar(64)     default ''                 comment '更新者',
  update_time     datetime                                   comment '更新时间',
  remark          varchar(500)    default null               comment '备注',
  primary key (teacher_id),
  unique key uk_edu_teacher_code (teacher_code),
  key idx_edu_teacher_college (college_id)
) engine=innodb auto_increment=100 comment = '教师表';

-- 学生表
create table edu_student (
  student_id      bigint(20)      not null auto_increment    comment '学生ID',
  student_code    varchar(30)     not null                   comment '学号',
  student_name    varchar(50)     not null                   comment '学生姓名',
  sex             char(1)         default '2'                comment '性别（0男 1女 2未知）',
  college_id      bigint(20)      not null                   comment '所属学院ID',
  major_id        bigint(20)      not null                   comment '所属专业ID',
  class_id        bigint(20)      not null                   comment '所属班级ID',
  enrollment_year varchar(20)     default ''                 comment '入学年份',
  phone           varchar(20)     default ''                 comment '联系电话',
  address         varchar(200)    default ''                 comment '家庭地址',
  school_status   varchar(20)     default '在籍'             comment '学籍状态',
  status          char(1)         default '0'                comment '学生状态（0正常 1停用）',
  create_by       varchar(64)     default ''                 comment '创建者',
  create_time     datetime                                   comment '创建时间',
  update_by       varchar(64)     default ''                 comment '更新者',
  update_time     datetime                                   comment '更新时间',
  remark          varchar(500)    default null               comment '备注',
  primary key (student_id),
  unique key uk_edu_student_code (student_code),
  key idx_edu_student_college (college_id),
  key idx_edu_student_major (major_id),
  key idx_edu_student_class (class_id)
) engine=innodb auto_increment=100 comment = '学生表';

insert into edu_college values
(1, 'COL001', '人工智能与大数据学院', '智能学院', '孙鹏', '13800000001', '综合楼A区', '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(2, 'COL002', '软件与信息工程学院', '软件学院', '梁慧', '13800000002', '综合楼B区', '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(3, 'COL003', '数字媒体学院', '数媒学院', '黄敏', '13800000003', '综合楼C区', '0', 'admin', sysdate(), '', null, '系统初始化数据');

insert into edu_major values
(1, 'MAJ001', '计算机应用技术', 1, '刘芳', '专科', 3, '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(2, 'MAJ002', '大数据技术', 1, '赵敏', '专科', 3, '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(3, 'MAJ003', '人工智能技术应用', 1, '孙鹏', '专科', 3, '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(4, 'MAJ004', '软件技术', 2, '李明', '专科', 3, '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(5, 'MAJ005', '网络工程', 2, '周强', '本科', 4, '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(6, 'MAJ006', '数字媒体技术', 3, '王丽', '专科', 3, '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(7, 'MAJ007', '动漫制作技术', 3, '赵静', '专科', 3, '0', 'admin', sysdate(), '', null, '系统初始化数据');

insert into edu_class values
(1, 'CLS001', '计应2401班', 1, 1, '2024', 1, 5, '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(2, 'CLS002', '大数据2401班', 1, 2, '2024', 2, 4, '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(3, 'CLS003', '人工智能2401班', 1, 3, '2024', 3, 3, '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(4, 'CLS004', '软件2401班', 2, 4, '2024', 4, 4, '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(5, 'CLS005', '网络2401班', 2, 5, '2024', 5, 3, '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(6, 'CLS006', '数媒2401班', 3, 6, '2024', 6, 4, '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(7, 'CLS007', '动漫2401班', 3, 7, '2024', 7, 3, '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(8, 'CLS008', '计应2101班', 1, 1, '2021', 1, 3, '0', 'admin', sysdate(), '', null, '系统初始化数据');

insert into edu_teacher values
(1, 'T2024001', '孙鹏', '0', 1, '讲师', '13800000001', 'sunpeng@example.com', '2020-09-01', 'Y', '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(2, 'T2024002', '刘芳', '1', 1, '助教', '13800000004', 'liufang@example.com', '2023-09-01', 'Y', '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(3, 'T2024003', '赵敏', '1', 1, '讲师', '13800000005', 'zhaomin@example.com', '2022-09-01', 'Y', '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(4, 'T2024004', '李明', '0', 2, '副教授', '13800000006', 'liming@example.com', '2018-09-01', 'Y', '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(5, 'T2024005', '周强', '0', 2, '讲师', '13800000007', 'zhouqiang@example.com', '2021-09-01', 'Y', '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(6, 'T2024006', '王丽', '1', 3, '讲师', '13800000008', 'wangli@example.com', '2022-03-01', 'Y', '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(7, 'T2024007', '赵静', '1', 3, '助教', '13800000009', 'zhaojing@example.com', '2024-03-01', 'Y', '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(8, 'T2024008', '黄敏', '1', 3, '副教授', '13800000010', 'huangmin@example.com', '2017-09-01', 'N', '1', 'admin', sysdate(), '', null, '离职演示数据'),
(9, 'T2024009', '梁慧', '1', 2, '教授', '13800000011', 'lianghui@example.com', '2015-09-01', 'N', '0', 'admin', sysdate(), '', null, '系统初始化数据');

insert into edu_student values
(1, 'S20240101', '林小雨', '1', 1, 1, 1, '2024', '13900000001', '广西', '在籍', '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(2, 'S20240102', '周雅', '1', 1, 1, 1, '2024', '13900000002', '广西', '在籍', '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(3, 'S20240103', '陈思雨', '1', 1, 1, 1, '2024', '13900000003', '广西', '在籍', '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(4, 'S20240104', '林佳怡', '1', 1, 1, 1, '2024', '13900000004', '广西南宁', '在籍', '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(5, 'S20240105', '黄子轩', '0', 1, 1, 1, '2024', '13900000005', '广西柳州', '休学', '0', 'admin', sysdate(), '', null, '休学演示数据'),
(6, 'S20240201', '赵雨桐', '1', 1, 2, 2, '2024', '13900000006', '广西桂林', '在籍', '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(7, 'S20240202', '吴浩然', '0', 1, 2, 2, '2024', '13900000007', '广西玉林', '在籍', '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(8, 'S20240203', '梁思琪', '1', 1, 2, 2, '2024', '13900000008', '广西北海', '在籍', '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(9, 'S20240204', '何俊杰', '0', 1, 2, 2, '2024', '13900000009', '广西百色', '退学', '1', 'admin', sysdate(), '', null, '退学演示数据'),
(10, 'S20240301', '冯雅婷', '1', 1, 3, 3, '2024', '13900000010', '广西河池', '在籍', '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(11, 'S20240302', '邓宇航', '0', 1, 3, 3, '2024', '13900000011', '广西梧州', '在籍', '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(12, 'S20240303', '卢嘉欣', '1', 1, 3, 3, '2024', '13900000012', '广西钦州', '在籍', '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(13, 'S20240401', '李俊豪', '0', 2, 4, 4, '2024', '13900000013', '广东广州', '在籍', '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(14, 'S20240402', '周怡然', '1', 2, 4, 4, '2024', '13900000014', '广东深圳', '在籍', '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(15, 'S20240403', '郑凯文', '0', 2, 4, 4, '2024', '13900000015', '广东佛山', '在籍', '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(16, 'S20240404', '唐诗涵', '1', 2, 4, 4, '2024', '13900000016', '广东珠海', '休学', '0', 'admin', sysdate(), '', null, '休学演示数据'),
(17, 'S20240501', '罗嘉诚', '0', 2, 5, 5, '2024', '13900000017', '广东东莞', '在籍', '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(18, 'S20240502', '许梦瑶', '1', 2, 5, 5, '2024', '13900000018', '广东中山', '在籍', '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(19, 'S20240503', '马天宇', '0', 2, 5, 5, '2024', '13900000019', '广东惠州', '在籍', '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(20, 'S20240601', '郭欣怡', '1', 3, 6, 6, '2024', '13900000020', '湖南长沙', '在籍', '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(21, 'S20240602', '高梓豪', '0', 3, 6, 6, '2024', '13900000021', '湖南株洲', '在籍', '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(22, 'S20240603', '谢雨菲', '1', 3, 6, 6, '2024', '13900000022', '湖南湘潭', '在籍', '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(23, 'S20240604', '蒋泽宇', '0', 3, 6, 6, '2024', '13900000023', '湖南衡阳', '在籍', '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(24, 'S20240701', '宋可欣', '1', 3, 7, 7, '2024', '13900000024', '湖南岳阳', '在籍', '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(25, 'S20240702', '潘博文', '0', 3, 7, 7, '2024', '13900000025', '湖南常德', '在籍', '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(26, 'S20240703', '曹雨萱', '1', 3, 7, 7, '2024', '13900000026', '湖南益阳', '在籍', '0', 'admin', sysdate(), '', null, '系统初始化数据'),
(27, 'S20210101', '陆明轩', '0', 1, 1, 8, '2021', '13900000027', '广西贵港', '毕业', '0', 'admin', sysdate(), '', null, '毕业演示数据'),
(28, 'S20210102', '叶芷晴', '1', 1, 1, 8, '2021', '13900000028', '广西防城港', '毕业', '0', 'admin', sysdate(), '', null, '毕业演示数据'),
(29, 'S20210103', '程子墨', '0', 1, 1, 8, '2021', '13900000029', '广西崇左', '毕业', '0', 'admin', sysdate(), '', null, '毕业演示数据');

-- 清理若依原始示例内容，仅保留教务管理系统运行所需基础数据
delete from sys_role_menu;
delete from sys_menu;
delete from sys_user_role where role_id <> 1;
delete from sys_role where role_id <> 1;
delete from sys_user where user_name <> 'admin';
update sys_dept
   set parent_id = 0,
       ancestors = '0',
       dept_name = '人工智能与大数据学院',
       order_num = 1,
       leader = '孙鹏',
       phone = '13800000001',
       email = 'admin@example.com'
 where dept_id = 100;
delete from sys_dept where dept_id <> 100;
update sys_user
   set dept_id = 100,
       nick_name = '系统管理员',
       email = 'admin@example.com',
       phonenumber = '13800000000',
       remark = '教务管理系统管理员'
 where user_name = 'admin';
drop table if exists sys_notice_read;
drop table if exists sys_notice;
drop table if exists sys_job_log;
drop table if exists sys_job;
drop table if exists gen_table_column;
drop table if exists gen_table;

-- 教务管理菜单
insert into sys_menu values('3000', '教务管理', '0', '5', 'edu', null, '', '', 1, 0, 'M', '0', '0', '', 'education', 'admin', sysdate(), '', null, '教务管理目录');
insert into sys_menu values('3001', '学院管理', '3000', '1', 'college', 'edu/college/index', '', '', 1, 0, 'C', '0', '0', 'edu:college:list', 'school', 'admin', sysdate(), '', null, '学院管理菜单');
insert into sys_menu values('3002', '专业管理', '3000', '2', 'major', 'edu/major/index', '', '', 1, 0, 'C', '0', '0', 'edu:major:list', 'education', 'admin', sysdate(), '', null, '专业管理菜单');
insert into sys_menu values('3003', '班级管理', '3000', '3', 'class', 'edu/class/index', '', '', 1, 0, 'C', '0', '0', 'edu:class:list', 'tree-table', 'admin', sysdate(), '', null, '班级管理菜单');
insert into sys_menu values('3004', '教师管理', '3000', '4', 'teacher', 'edu/teacher/index', '', '', 1, 0, 'C', '0', '0', 'edu:teacher:list', 'peoples', 'admin', sysdate(), '', null, '教师管理菜单');
insert into sys_menu values('3005', '学生管理', '3000', '5', 'student', 'edu/student/index', '', '', 1, 0, 'C', '0', '0', 'edu:student:list', 'user', 'admin', sysdate(), '', null, '学生管理菜单');

insert into sys_menu values('3011', '学院查询', '3001', '1',  '#', '', '', '', 1, 0, 'F', '0', '0', 'edu:college:query',  '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('3012', '学院新增', '3001', '2',  '#', '', '', '', 1, 0, 'F', '0', '0', 'edu:college:add',    '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('3013', '学院修改', '3001', '3',  '#', '', '', '', 1, 0, 'F', '0', '0', 'edu:college:edit',   '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('3014', '学院删除', '3001', '4',  '#', '', '', '', 1, 0, 'F', '0', '0', 'edu:college:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('3015', '学院导出', '3001', '5',  '#', '', '', '', 1, 0, 'F', '0', '0', 'edu:college:export', '#', 'admin', sysdate(), '', null, '');

insert into sys_menu values('3021', '专业查询', '3002', '1',  '#', '', '', '', 1, 0, 'F', '0', '0', 'edu:major:query',  '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('3022', '专业新增', '3002', '2',  '#', '', '', '', 1, 0, 'F', '0', '0', 'edu:major:add',    '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('3023', '专业修改', '3002', '3',  '#', '', '', '', 1, 0, 'F', '0', '0', 'edu:major:edit',   '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('3024', '专业删除', '3002', '4',  '#', '', '', '', 1, 0, 'F', '0', '0', 'edu:major:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('3025', '专业导出', '3002', '5',  '#', '', '', '', 1, 0, 'F', '0', '0', 'edu:major:export', '#', 'admin', sysdate(), '', null, '');

insert into sys_menu values('3031', '班级查询', '3003', '1',  '#', '', '', '', 1, 0, 'F', '0', '0', 'edu:class:query',  '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('3032', '班级新增', '3003', '2',  '#', '', '', '', 1, 0, 'F', '0', '0', 'edu:class:add',    '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('3033', '班级修改', '3003', '3',  '#', '', '', '', 1, 0, 'F', '0', '0', 'edu:class:edit',   '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('3034', '班级删除', '3003', '4',  '#', '', '', '', 1, 0, 'F', '0', '0', 'edu:class:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('3035', '班级导出', '3003', '5',  '#', '', '', '', 1, 0, 'F', '0', '0', 'edu:class:export', '#', 'admin', sysdate(), '', null, '');

insert into sys_menu values('3041', '教师查询', '3004', '1',  '#', '', '', '', 1, 0, 'F', '0', '0', 'edu:teacher:query',  '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('3042', '教师新增', '3004', '2',  '#', '', '', '', 1, 0, 'F', '0', '0', 'edu:teacher:add',    '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('3043', '教师修改', '3004', '3',  '#', '', '', '', 1, 0, 'F', '0', '0', 'edu:teacher:edit',   '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('3044', '教师删除', '3004', '4',  '#', '', '', '', 1, 0, 'F', '0', '0', 'edu:teacher:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('3045', '教师导出', '3004', '5',  '#', '', '', '', 1, 0, 'F', '0', '0', 'edu:teacher:export', '#', 'admin', sysdate(), '', null, '');

insert into sys_menu values('3051', '学生查询', '3005', '1',  '#', '', '', '', 1, 0, 'F', '0', '0', 'edu:student:query',  '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('3052', '学生新增', '3005', '2',  '#', '', '', '', 1, 0, 'F', '0', '0', 'edu:student:add',    '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('3053', '学生修改', '3005', '3',  '#', '', '', '', 1, 0, 'F', '0', '0', 'edu:student:edit',   '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('3054', '学生删除', '3005', '4',  '#', '', '', '', 1, 0, 'F', '0', '0', 'edu:student:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('3055', '学生导出', '3005', '5',  '#', '', '', '', 1, 0, 'F', '0', '0', 'edu:student:export', '#', 'admin', sysdate(), '', null, '');
