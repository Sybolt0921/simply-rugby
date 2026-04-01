package com.sqa.simplyrugby.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqa.simplyrugby.common.Result;
import com.sqa.simplyrugby.entity.Product;
import com.sqa.simplyrugby.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping("/add")
    @ResponseBody
    public Result<Product> addProduct(Product product) {
        Integer status = productService.addProduct(product);
        if (status == 0) {
            return Result.success();
        }
        return Result.failed();
    }

    @PostMapping("/update")
    @ResponseBody
    public Result<Product> updateProduct(Product product) {
        Integer status = productService.updateProduct(product);
        if (status == 0) {
            return Result.success();
        }
        return Result.failed();
    }

    @PostMapping("/delete")
    @ResponseBody
    public Result<Product> deleteProduct(Long id) {
        Integer status = productService.deleteProduct(id);
        if (status == 0) {
            return Result.success();
        }
        return Result.failed();
    }

    @GetMapping("/getDetail")
    @ResponseBody
    public Result<Product> getProductById(Long id) {
        Product product = productService.getProductById(id);
        return Result.success(product);
    }

    @GetMapping("/getList")
    @ResponseBody
    public Result<List<Product>> getList(String keyWords) {
        List<Product> list = productService.getProducts(keyWords);
        return Result.success(list);
    }

    @GetMapping("/getProductDetailById")
    @ResponseBody
    public Result<Product> getProductDetailById(Long id) {
        Product product = productService.getProductDetailById(id);
        return Result.success(product);
    }

    @GetMapping("/page")
    @ResponseBody
    public Result<IPage<Product>> page(Integer pageNum, Integer pageSize, String keyWords) {
        IPage<Product> page = productService.getProductsPage(pageNum, pageSize, keyWords);
        return Result.success(page);
    }
}

//package com.sqa.simplyrugby.controller;
//
//
//import com.baomidou.mybatisplus.core.metadata.IPage;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//import com.sqa.simplyrugby.common.Result;
//import com.sqa.simplyrugby.entity.Product;
//import com.sqa.simplyrugby.service.ProductService;
//import jakarta.servlet.http.PushBuilder;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Controller;
//import org.springframework.stereotype.Service;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.ResponseBody;
//
//import java.util.List;
//
///**
// * 与前端交互的入口类，也就是前端（html文件）第一个访问到的位置就是这里
// * @Controller必须要加上，这是人springboot启动的时候能够扫描到这是一个控制器类
// * @ReguesMapping("/product")必须要加，这个括号里的字符串表达是路径
// * 访问到这个类中的路径就是http：//localhost:8000/product
// * localhost表示本机的域名，8000是在application.yml中server.port配置的producr就是@RequestMapping括号里的那个字符串
// */
//
//
//@Controller
//@RequestMapping("/product")
//public class ProductController {
//
//    /**
//     * 下面这两行，如果按照普通Java的写法就是：
//     * productService productService = new productServiceImpl()
//     * 因为有@Autowired，所以springboot自动帮我们补充了new ProductServiceImpl()
//     * 如果有紫色字体的ProductService报错，看productServiceImpl上是否有@Service注解
//     * 在class下直接这样定义好，我们就可以在当前类的下面的任何方法中去
//     * 调用productService中的方法了
//     */
//    @Autowired
//    private ProductService productService;
//
//
//    /**
//     * 这是添加商品的接口（这个接口不是interface的意思，是前端要访问到后端的接口的意思）
//     * @postMAPPing（"/add"）,这里面因为是Post所以这个是Post请求
//     * 括号中的/add,是我们访问到这个方法的最后一层路径，完整访到这个方法的路径：
//     * http：//localhost：8000/product/add
//     * 这个方法返回类型Result<product>,参数product类型
//     * 参数是前端传过来的，返回类型的result<product>详见result的注释说明
//     */
//
//    @PostMapping("/add")
//    @ResponseBody
//    public Result<Product>addProduct(Product product) {
//        //productService.addProduct(product),调用的是service里声明的方法
//        //具体实现看ProductService中一定有一个相同名字的方法
//    Integer status = productService.addProduct(product);
//    //productService.addproduct方法返回的是0或者是1,0表示成功，1表示失败
//        //0就是返回result.success(),success方法返回的就是result类型
//    if (status == 0){
//        return Result.success();
//    }
//    //1就返回result,failed(),failed方法返回的就是result类型
//        //关于result各种方法，见result类的注释
//    return Result.failed();
//    }
//
//    /**
//     * 这是修改商品的方法
//     * @PostMapping("/update)同上表示是一个Post请求
//     * 括号中/update是我们访问到这个方法的最后一层路径，完整访问到这个方法的路径：
//     * http://localhost:8000/product/update
//     * 这个方法返回类型result<product>,参数是product类型的
//     * 参数是前端传过来的，返回类型的result<product>详见result的注释说明
//     */
//
//    @PostMapping("/update")
//    @ResponseBody
//    public Result<Product>updateProduct(Product product) {
//        //productService.updateProduct(product),调用的是service里声明的方法
//        //具体实现看productServiceImpl中一定有一个相同名字的方法
//    Integer status = productService.updateProduct(product);
//    //productService》updateProduct方法返回的是0或者是1,0表示成功，1表示失败
//        //0就返回result，success（），success方法返回的就是result类型
//    if (status == 0){
//        return Result.success();
//    }
//    //1就返回result。failed（），failed方法返回的就是result类型
//        //关于result各种方法，见result类的注释
//    return Result.failed();
//    }
//
//    /**
//     * 这是删除商品的方法
//     * @PostMapping("/delete")同上表示是一个Post的请求
//     * 括号中/delete是我们访问到这个方法的最后一层路径，完整访问到这个方法的路径：
//     * http://localhost:8000/product/delete
//     * 这个方法返回类型Result<product>,参数是id
//     * 这个id就是返回数据库中的主键id
//     */
//    @PostMapping("/delete")
//    @ResponseBody
//    public Result<Product>deleteProduct(Long id) {
//        //productService。deleteProduct(id),调用的是service里声明的方法
//        //具体实现看productServiceImpl中一定有一个相同名字的方法
//    Integer status = productService.deleteProduct(id);
//    //productService。deleteProduct方法返回的是0或者是1,0表示成功，1表示失败
//        //0就返回Reselt。success（），success方法返回的就是result类型
//    if (status == 0){
//        return Result.success();
//    }
//    //1就返回result.failed（），failed方法返回的就是result类型
//        //关于result各种方法，见Result类的注释
//    return Result.failed();
//    }
//
//
//    /**
//     * 这是查询商品详情的方法
//     * @GetMapping("/getDetail")表示是一个Get请求
//     * 括号中/getDetail是我们访问到这个方法的最后一层路径，完整访问到这个方法的路径：
//     * http：//localhost：8000/product/getDetail
//     * 这个方法返回类型result<product>，参数是Long类型的id
//     * 参数是前端传过来的，返回类型的Result<product>详见result的注释说明
//     */
//    @GetMapping("/getDetail")
//    @ResponseBody
//    public Result<Product>getProductById(Long id) {
//        //productService.getProduct（id）,调用的是service里声明的方法
//        //具体实现看ProductServiceImpl中一定有一个相同名字的方法
//        Product product = productService.getProductById(id);
//        //productService.getProduct方法返回的是product类型的对象
//        //返回的Product类型的对象里的内容就是数据库查询出来的结果
//        //result.success(product)是成功带数据的返回形式，详见result注释
//        //success方法返回的就是result类型
//        return Result.success(product);
//    }
//
//    /**
//     * 这是查询商品列表方法
//     * @GetMapping("/getList")表示是一个Get请求
//     * 括号中/getlist是我们访问到这个方法的最后一层路径，完整访问到这个方法的路径：
//     * http：//localhost：8000/product/getList
//     * 这个方法返回类型result<List<Product>>,参数是String类型的keyWords
//     * 参数是前端传过来的，返回类型的Result<List<Product>>详见result的注释说明
//     * @param keyWords
//     * @return
//     */
//    @GetMapping("/getList")
//    @ResponseBody
//    public Result<List<Product>>getList(String keyWords) {
//        //productService.getProducts(keyWords),调用的是service里声明的方法
//        //具体实现看productServiceImpl中一定有一个相同的名字的方法
//        List<Product> list = productService.getProducts(keyWords);
//        //productService.getProducts方法返回的是List<product>类型的集合对象
//        //返回的list里的内容就是数据库查询出来的结果
//        //Result.success(list)是成功带数据的返回形式，详见result注释
//        //success方法返回的就是Result类型
//        return Result.success(list);
//    }
//
//    @GetMapping("/getProductDetailById")
//    @ResponseBody
//    public Result<Product> getProductDetailById(Long id) {
//        Product product = productService.getProductDetailById(id);
//        return Result.success(product);
//    }
//
//    @GetMapping("/page")
//    @ResponseBody
//    public Result<IPage<Product>> page( Integer pageNum, Integer pageSize,String keyWords) {
//        IPage<Product> page = productService.getProductsPage(pageNum,pageSize,keyWords);
//        return Result.success(page);
//    }
//
//
//
//
//
//
//}
