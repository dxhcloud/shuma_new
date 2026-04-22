package com.cyuanli.techno.controller;

import com.cyuanli.techno.bean.ResponseBody;
import com.cyuanli.techno.component.ResultGenerator;
import com.cyuanli.techno.pojo.HX;
import com.cyuanli.techno.service.HXService;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class HXController {
    Logger logger = Logger.getLogger(HXController.class);

    @Autowired
    HXService hxService;
    @Autowired
    ResultGenerator resultGenerator;


    @RequestMapping
    public String home() {
        return "welcome, hahahaha";
    }


    @RequestMapping("/json")
    public ResponseBody test() {
        List<HX> hx = hxService.queryHx();
        logger.info(hx);
        return resultGenerator.getSuccessResult(hx);
    }
}
