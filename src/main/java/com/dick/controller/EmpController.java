package com.dick.controller;

import com.dick.pojo.Emp;
import com.dick.pojo.EmpQueryParam;
import com.dick.pojo.PageResult;
import com.dick.pojo.Result;
import com.dick.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@Slf4j//记录日志
@RestController//返回对象转化成JSON
@RequestMapping("/emps")
public class EmpController {
    @Autowired
    private EmpService empService;
    @GetMapping
    public Result page(EmpQueryParam empQueryParam) {
        log.info("分页查询: {}",empQueryParam);
        PageResult<Emp> pageResult = empService.page(empQueryParam);//给前端返回这一页的Emp字段的JSON格式
        return Result.success(pageResult);
    }
    @PostMapping
    public Result save(@RequestBody Emp emp) {
        log.info("新增员工: {}",emp);
        empService.save(emp);
        return Result.success();
    }
    @DeleteMapping
//    Controller: 接收数据，返回给前端
//    public Result delete(Integer[] ids) {
//        log.info("删除员工: {}", Arrays.toString(ids));
//        return Result.success();
//    }
    public Result delete(@RequestParam List<Integer> ids) {
        log.info("删除员工: {}",ids);
        empService.delete(ids);
        return Result.success();
    }
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id){
        log.info("根据ID查询员工信息: {}",id);
        Emp emp = empService.getInfo(id);
        return Result.success(emp);
    }
    @PutMapping
    public Result update(@RequestBody Emp emp) {
        log.info("修改员工: {}",emp);
        empService.update(emp);
        return Result.success();
    }
}
