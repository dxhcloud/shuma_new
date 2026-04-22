package com.cyuanli.techno;


import com.cyuanli.techno.service.HXService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class TechnoServerApplicationTests {
	@Autowired
	HXService hxService;

	@Test
	void test123() {
		hxService.queryHx();
		System.out.println("123456");
	}

}
