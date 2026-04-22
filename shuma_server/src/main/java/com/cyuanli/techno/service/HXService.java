package com.cyuanli.techno.service;


import com.cyuanli.techno.mapper.HXMapper;
import com.cyuanli.techno.pojo.HX;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HXService {
    @Autowired
    HXMapper hxMapper;

    public List<HX> queryHx() {
        List<HX> list =  hxMapper.selectHX();
        for (HX hx : list) {
            System.out.println(hx);
        }
        return list;
    }

}
