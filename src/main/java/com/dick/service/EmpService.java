package com.dick.service;

import com.dick.pojo.Emp;
import com.dick.pojo.EmpQueryParam;
import com.dick.pojo.LoginInfo;
import com.dick.pojo.PageResult;

import java.util.List;

public interface EmpService {
    //PageResult<Emp> page(Integer page, Integer pageSize, String name, Integer gender, LocalDate begin, LocalDate end);
    PageResult<Emp> page(EmpQueryParam empQueryParam);

    void save(Emp emp);

    void delete(List<Integer> ids);

    Emp getInfo(Integer id);

    void update(Emp emp);

    LoginInfo login(Emp emp);
}
