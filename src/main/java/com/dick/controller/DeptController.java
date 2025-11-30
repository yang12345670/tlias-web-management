package com.dick.controller;

import com.dick.pojo.Dept;
import com.dick.pojo.Result;
import com.dick.service.DeptService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Slf4j
@RequestMapping("/depts")
@RestController//目的: 把数据封装成JSON格式
public class DeptController {
    @Autowired
    private DeptService deptService;
    @GetMapping//限制请求方式是get
    public Result list(){
        log.info("查询全部部门的数据");
        List<Dept> deptList = deptService.findAll();
        return Result.success(deptList);
    }
    //原始人方案
//    @DeleteMapping("/depts")
//    public Result delete(HttpServletRequest request){
//        //getParameter("xxx") = “从请求里拿名叫 xxx 的参数值”。parameter：参数
//        String idStr = request.getParameter("id");
//        int id = Integer.parseInt(idStr);
//        System.out.println("delete by id:"+id);
//        return Result.success();
//    }
//    正常人方案
//    @DeleteMapping("/depts")
//    public Result delete(@RequestParam("id") Integer deptId){
//        System.out.println("delete by id:"+deptId);
//        return Result.success();
//    }
//}
      @DeleteMapping
      //前端和服务器端的变量名一致就可以省略
      public Result delete(Integer id){
          log.info("delete by id: {}",id);
          deptService.deleteById(id);
          return Result.success();
      }
      @PostMapping
      //@RequestBody: transfer JSON into java class auto
    public Result add(@RequestBody Dept dept){
        log.info("新增部门: {}",dept);
        deptService.add(dept);
        return Result.success();
      }
//      @GetMapping("/depts/{id}")
//    public Result getInfo(@PathVariable("id") Integer deptId){
//        System.out.println("根据ID查询部门:"+ deptId);
//        return Result.success();
//      }
         @GetMapping("/{id}")
      public Result getInfo(@PathVariable Integer id){
          log.info("根据ID查询部门: {}",id);
          Dept dept = deptService.getById(id);
          return Result.success(dept);
        }
         @PutMapping
      public Result update(@RequestBody Dept dept){
        System.out.println("修改部门:"+dept);
        log.info("修改部门: {}",dept);
        deptService.update(dept);
        return Result.success();
        }
    }
//状态码400:客户端错误