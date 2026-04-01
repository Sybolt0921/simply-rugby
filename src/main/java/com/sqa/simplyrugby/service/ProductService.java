package com.sqa.simplyrugby.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqa.simplyrugby.entity.Product;

import java.util.List;

public interface ProductService extends IService<Product> {

    Integer addProduct(Product product);

    Integer updateProduct(Product product);

    Integer deleteProduct(Long id);

    Product getProductById(Long id);

    List<Product> getProducts(String keyWords);

    Product getProductDetailById(Long id);

    IPage<Product> getProductsPage(Integer pageNum, Integer pageSize, String keyWords);
}//package com.sqa.simplyrugby.service;
//
//import com.baomidou.mybatisplus.core.metadata.IPage;
//import com.baomidou.mybatisplus.extension.service.IService;
//import com.sqa.simplyrugby.entity.Product;
//
//import java.util.List;
//
///**
// * 这是必须要做的业务逻辑层的接口类，注意不是class是interface
// * extends后面的Iservice是继承了mybatis的IService接口类，其中尖括号里
// * 对应的就是你要操作的实体类（entity包下)的类型
// * 这个接口中要写的方法的声明，比如：
// * Integer addProduct(Product product);
// * 上一行：Integer是返回类型，addproduct是方法名字，括号里是叫做参数
// * 一般情况下对应的就是要完成哪些数据库的操作，增，删，改，查（查详情，差列表）
// * 这个Service接口跟ServiceImpl一定是强关联的，这里面了任何东西，对应到ServiceImpl中也要一并修改
// */
//
//public interface ProductService extends IService<Product> {
//
//    //这里添加产品的方法，返回类型是Integer（也就是整型，也就是不带小数的数字,可以有0可以为空）
//    Integer addProduct(Product product);
//
//    //这里修改产品的方法，返回类型是Integer（也就是整型，也就是不带小数的数字,可以有0可以为空）
//    Integer updateProduct(Product product);
//
//    //这里删除产品的方法，返回类型是Integer（也就是整型，也就是不带小数的数字,可以有0可以为空）
//    Integer deleteProduct(Long id);
//
//    //这里查询产品的方法，返回类型是Product（mybatis自动帮我们把数据放到product中）
//    Product getProductById(Long id);
//
//    /**
//     * 这里查询产品的方法，返回类型是List<Product>
//     * （mybatis自动把数据放到List的每一个Product中）
//     */
//    List<Product>getProducts(String keybords);
//
//    Product getProductId(Long id);
//
//    List<Product> getProduct(String keyWords);
//
//    Product getProductDetailById(Long id);
//
//    IPage<Product> getProductsPage(Integer pageNum, Integer pageSize, String keyWords);
//}
