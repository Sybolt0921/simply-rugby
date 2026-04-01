package com.sqa.simplyrugby.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqa.simplyrugby.entity.Product;
import com.sqa.simplyrugby.mapper.ProductMapper;
import com.sqa.simplyrugby.service.ProductService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class ProductServiceImpl extends ServiceImpl<ProductMapper, Product> implements ProductService {

    @Override
    public Integer addProduct(Product product) {
        if (product == null) {
            return 1;
        }
        return this.save(product) ? 0 : 1;
    }

    @Override
    public Integer updateProduct(Product product) {
        if (product == null || product.getId() == null) {
            return 1;
        }
        return this.updateById(product) ? 0 : 1;
    }

    @Override
    public Integer deleteProduct(Long id) {
        if (id == null) {
            return 1;
        }
        return this.removeById(id) ? 0 : 1;
    }

    @Override
    public Product getProductById(Long id) {
        if (id == null) {
            return null;
        }
        return this.getById(id);
    }

    @Override
    public List<Product> getProducts(String keyWords) {
        LambdaQueryWrapper<Product> wrapper = new LambdaQueryWrapper<>();

        if (StringUtils.hasText(keyWords)) {
            wrapper.like(Product::getPName, keyWords)
                    .or()
                    .like(Product::getIntro, keyWords);
        }

        wrapper.orderByDesc(Product::getId);
        return this.list(wrapper);
    }

    @Override
    public Product getProductDetailById(Long id) {
        return this.getById(id);
    }

    @Override
    public IPage<Product> getProductsPage(Integer pageNum, Integer pageSize, String keyWords) {
        int current = (pageNum == null || pageNum < 1) ? 1 : pageNum;
        int size = (pageSize == null || pageSize < 1) ? 10 : pageSize;

        Page<Product> page = new Page<>(current, size);
        LambdaQueryWrapper<Product> wrapper = new LambdaQueryWrapper<>();

        if (StringUtils.hasText(keyWords)) {
            wrapper.like(Product::getPName, keyWords)
                    .or()
                    .like(Product::getIntro, keyWords);
        }

        wrapper.orderByDesc(Product::getId);
        return this.page(page, wrapper);
    }
}

//package com.sqa.simplyrugby.service.impl;
//
//import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
//import com.baomidou.mybatisplus.core.metadata.IPage;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
//import com.sqa.simplyrugby.common.BaseContext;
//import com.sqa.simplyrugby.entity.Product;
//import com.sqa.simplyrugby.entity.Role;
//import com.sqa.simplyrugby.mapper.ProductMapper;
//import com.sqa.simplyrugby.mapper.RoleMapper;
//import com.sqa.simplyrugby.service.ProductService;
//import com.sqa.simplyrugby.service.RoleService;
//import jakarta.annotation.Resource;
//import org.apache.ibatis.annotations.Mapper;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
///**
// * @Service这个注解很重要，因为我们要在自己写的Controller中去用
// * 如果不写@Service的话，我们在Controller中的@Autowired会报错
// * extends的继承的是mybatis给我们提供的ServiceImpl实现类
// * ServiceImpl尖括号中的第一个类型是Mapper中定义的，第二个类型就是实体类
// * implements就是要实现哪一个接口，写完implements以后这个类就会直接报错（哪里红了，点哪里）
// */
//@Service
//public class ProductServiceImpl extends ServiceImpl<ProductMapper, Product> implements ProductService {
//
////    private final ProductMapper productMapper;
////
////    public ProductServiceImpl(ProductMapper productMapper) {
////        this.productMapper = productMapper;
////    }
//
//    /**
//     * addProduct是添加商品的实现方法，返回类型是Integer,参数是product
//     * 参数是谁调用谁传递的，所以这里不需要过多关心这里面的数据是哪里来的，详情尖controller注释
//     * @param product
//     * @return
//     */
//
//
//
//    @Resource
//    private ProductMapper productMapper;
//
//    @Resource
//    private RoleMapper roleMapper;
//
//    @Override
//    public Integer addProduct(Product product) {
//        /**
//         * (this.)代表的是本类的意思，可以写也可以不写，不写就变成是
//         * boolean flag = save(product);
//         * this.save(product),这个save方法是extends里的ServiceImpl提供的
//         * 在Mapper中另外一种是Inster(product)方法这个是BaseMapper提供的
//         * 所以这里也可以写成
//         * this.baseMapper.insert(product)，但是返回类型就是int类型，代表影响行数的意思
//         * 我们用this.save是因为返回类型是boolean类型（true/false）这样就不需要我们自己去判断影响行数是1还是0了
//         * 执行this.save以后返回一个boolean的类型的值给flag这个变量，用这个变量来判断插入数据是否成功
//         * return 0代表插入成功，return 1代表插入失败
//         */
//        Long userId = BaseContext.getUserIdTheadLocal();
//        product.setCreateUser(userId);
//        boolean flag = this.save(product);
//        if (flag) {
//            return 0;
//        }
//        return 1;
//    }
//
//    /**
//     * updateProduct是修改商品的实现方法，返回类型是Integer,参数是product
//     * 这里的参数product与上面的添加商品一样，详见controller
//     * @param product
//     * @return
//     */
//
//    @Override
//    public Integer updateProduct(Product product) {
//
//        /**
//         * this.updateByid一样，也是在调用ServiImpl中提供的修改方法
//         * flag为ture代表修改成功，flag为false代表修改失败
//         * return 0 代表修改成功，return 1代表修改失败
//         */
//        boolean flag = this.updateById(product);
//        return 0;
//    }
//
//    /**
//     * deleteProduct是删除商品的实现方法，返回类型是Integer，参数是long id
//     * 为什么是id，因为id在数据库中是主键，主键是唯一的，不会删除数据
//     * 一定要注意是Long是大写的L
//     */
//    @Override
//    public Integer deleteProduct(Long id) {
//
//        /**
//         * this.removeById类似上面this.save也是在调用ServiceImpl中提供的删除方法
//         * flag为true代表删除成功，flag为flase代表删除失败
//         * return 0 代表删除成功，return 1代表删除失败
//         * @param id
//         * @return
//         */
//        boolean flag = this.removeById(id);
//        if ( flag){
//            return 0;
//        }
//        return 1;
//    }
//
//    /**
//     * getProduct是根据id获取某一个商品详情的方法，返回值是Product类型的对象
//     * 参数是id，这里的id也是主键，因为主键可以确定数据是唯一的
//     * @param id
//     * @return
//     */
//    @Override
//    public Product getProductById(Long id) {
//
//        /**
//         * this.getByid这个方法也是SerbiceImpl中给我们提供的方法
//         * getByid就是根据id获取一个product对象出来
//         * 这里直接写return this.getbyid（id）是因为 this.getbyid(id)返回的就是一个product类型的对象
//         */
//        return this.getById(id);
//    }
//
//    /**
//     * getProducts是查询商品列表的方法实现，参数是keyWords，返回类型是List<Product>
//     * 参数keyWords的作用类似淘宝搜索框里的查询关键字，
//     *我们可以传递这个关键字在数据库中模糊搜索(sql中的like '%%')
//     *返回类型List<Product>，是一个包含多个Product对象的List集合，List是链表结构
//     * 一般从数据库中查询出来多行数据，我们都会用List来返回
//     */
//
//    @Override
//    public List<Product> getProducts(String keyWords) {
//        //Querywrapper这个是在做查询条件，固定写法，唯一不同的是要注意尖括号中的类型
//        QueryWrapper<Product> queryWrapper = new QueryWrapper<>();
//        //if判断是在判断参数keyWords是否为null和是否为""(双引号直接拼在一起表示空字符串）
//        if (keyWords != null && !keyWords.isEmpty()){
//
//            /**
//             * 下面这一行执行后，转换到sql就是
//             * p_name like '%keyWords%' or intro like '%keyWords%'
//             * 注意：like括号内的第一个字符串，数据字段是什么这里就是什么这个以数据库字段名为准
//             * 除了like，还有跟like同样的使用方法的条件语句,比如：
//             * lt(price,10):where price < 10
//             * le(price,10):where price <=10
//             * gt(price,10):where price > 10
//             * ge(price,10):where price >=10
//             * lt(<),le(<=),gt(<),ge(>=)
//             * between（这个比较特殊，有三个参数，第一个参数字段名，第二和第三个参数是数值）
//             * between(price,1,10):where price between 1 and 10
//             * 另外我们除了or()以外还有and(默认情况下是and)
//             */
//            queryWrapper
//                    .like("p_name",keyWords)
//                    .or()
//                    .like("intro",keyWords);
//        }
//        //this.list也是ServiceImpl中提供的方法，返回类型就是List集合
//        //queryWrapper如果没有进入if去拼接条件，为空的情况下，this.list就是从数据库查出全部商品记录
//        return this.list(queryWrapper);
//    }
//
//
//    /**
//     * getProduct是根据id获取某一个商品详情的方法，返回值是Product类型的对象
//     * 参数是id，这里的id也是主键，因为主键可以确定数据是唯一的
//     * @param id
//     * @return
//     */
//    @Override
//    public Product getProductId(Long id) {
//
//        return null;
//    }
//
//    @Override
//    public List<Product> getProduct(String keyWords) {
//        return List.of();
//    }
//
//    @Override
//    public Product getProductDetailById(Long id) {
//        return productMapper.getProductDetailById(id);
//    }
//
//    @Override
//    public IPage<Product> getProductsPage(Integer pageNum, Integer pageSize, String keyWords) {
//        Page<Product> page = new Page<>(pageNum, pageSize);
//        QueryWrapper<Product> queryWrapper = new QueryWrapper<>();
//        if (keyWords != null && !keyWords.isEmpty()) {
//            queryWrapper
//                    .like("p_name", keyWords)
//                    .or()
//                    .like("intro", keyWords);
//        }
//        long userId = BaseContext.getUserIdTheadLocal();
//        if (roleMapper.isAdmin(userId) == 0){
//            queryWrapper.eq("create_user",userId);
//
//            }
//        return this.page(page, queryWrapper);
//    }
//
//}
//
