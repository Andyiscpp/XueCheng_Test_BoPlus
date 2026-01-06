//package com.xuecheng.content;
//
//import com.xuecheng.base.model.PageParams;
//import com.xuecheng.base.model.PageResult;
//import com.xuecheng.content.model.dto.CourseCategoryTreeDto;
//import com.xuecheng.content.model.dto.QueryCourseParamsDto;
//import com.xuecheng.content.model.po.CourseBase;
//import com.xuecheng.content.service.CourseBaseInfoService;
//import com.xuecheng.content.service.CourseCategoryService;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//
//import java.util.List;
//
///**
// * @author Mr.M
// * @version 1.0
// * @description TODO
// * @date 2023/2/12 9:24
// */
//@SpringBootTest
//public class CourseCategoryServiceTests {
//
//    @Autowired
//    CourseCategoryService courseCategoryService;
//
//    @Test
//    public void testCourseCategoryService() {
//
//        List<CourseCategoryTreeDto> courseCategoryTreeDtos = courseCategoryService.queryTreeNodes("1");
//        System.out.println(courseCategoryTreeDtos);
//
//    }
//}
package com.xuecheng.content;

import com.xuecheng.content.mapper.CourseCategoryMapper;
import com.xuecheng.content.model.dto.CourseCategoryTreeDto;
import com.xuecheng.content.service.impl.CourseCategoryServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

@ExtendWith(MockitoExtension.class)
public class CourseCategoryServiceTests {

    @Mock
    CourseCategoryMapper courseCategoryMapper;

    @InjectMocks
    CourseCategoryServiceImpl courseCategoryService;

    @Test
    public void testQueryTreeNodes() {
        // 准备模拟数据：根节点1，子节点1-1
        List<CourseCategoryTreeDto> mockList = new ArrayList<>();
        CourseCategoryTreeDto root = new CourseCategoryTreeDto();
        root.setId("1"); root.setParentid("0");

        CourseCategoryTreeDto node1 = new CourseCategoryTreeDto();
        node1.setId("1-1"); node1.setParentid("1");

        mockList.add(root);
        mockList.add(node1);

        Mockito.when(courseCategoryMapper.selectTreeNodes("1")).thenReturn(mockList);

        List<CourseCategoryTreeDto> result = courseCategoryService.queryTreeNodes("1");

        Assertions.assertFalse(result.isEmpty());
        Assertions.assertEquals("1-1", result.get(0).getId());
    }
}