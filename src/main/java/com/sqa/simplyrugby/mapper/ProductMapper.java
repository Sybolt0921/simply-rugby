package com.sqa.simplyrugby.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqa.simplyrugby.entity.Product;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ProductMapper extends BaseMapper<Product> {
}

//package com.sqa.simplyrugby.mapper;
//
//import com.baomidou.mybatisplus.core.mapper.BaseMapper;
//import com.sqa.simplyrugby.entity.Product;
//import com.sqa.simplyrugby.entity.User;
//import org.apache.ibatis.annotations.Mapper;
//import org.apache.ibatis.annotations.Param;
//import org.apache.ibatis.annotations.Select;
//
///**
// * @Mapper是mybatis提供的注解，没有它，项目无法正常使用这个接口类做数据库操作
// * BaseMapper是mybatis给我们提供的直接操作数据库的基本方法
// * BaseMapper尖括号中的类就是我们要操作的实体类的名字，
// * 没有它无法将查询结果自动转化为实体类对象
// * 切记一点，Mapper这个类一定是interface因为它是一个接口类
// * 举例：BaseMapper中给我们提供的方法，比如插入方法insert（实体类的名字）
// * insert方法返回的是int类型的数据，0或者1，代表执行insert数据库操作的时候
// * 的影响行数，如果1说明插入数据成功，0说明插入数据失败
// */
//
//@Mapper
//public interface ProductMapper extends BaseMapper<Product> {
//    @Select("select * from product where id = #{id}")
//    Product getProductDetailById(@Param("id") Long id);
//
//
//}
//
