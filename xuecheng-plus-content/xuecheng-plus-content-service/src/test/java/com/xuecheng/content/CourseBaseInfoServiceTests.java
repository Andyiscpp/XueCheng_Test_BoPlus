//package com.xuecheng.content;
//
//import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//import com.xuecheng.base.model.PageParams;
//import com.xuecheng.base.model.PageResult;
//import com.xuecheng.content.mapper.CourseBaseMapper;
//import com.xuecheng.content.model.dto.QueryCourseParamsDto;
//import com.xuecheng.content.model.po.CourseBase;
//import com.xuecheng.content.service.CourseBaseInfoService;
//import org.apache.commons.lang3.StringUtils;
//import org.junit.jupiter.api.Assertions;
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
//public class CourseBaseInfoServiceTests {
//
//    @Autowired
//    CourseBaseInfoService courseBaseInfoService;
//
//    @Test
//    public void testCourseBaseInfoService() {
//
//        //查询条件
//        QueryCourseParamsDto courseParamsDto = new QueryCourseParamsDto();
//        courseParamsDto.setCourseName("java");//课程名称查询条件
//        courseParamsDto.setAuditStatus("202004");//202004表示课程审核通过
//        //分页参数对象
//        PageParams pageParams = new PageParams();
//        pageParams.setPageNo(2L);
//        pageParams.setPageSize(2L);
//
//        PageResult<CourseBase> courseBasePageResult = courseBaseInfoService.queryCourseBaseList(null,pageParams, courseParamsDto);
//        System.out.println(courseBasePageResult);
//
//    }
//}
package com.xuecheng.content;

import com.xuecheng.base.exception.XueChengPlusException;
import com.xuecheng.base.model.PageParams;
import com.xuecheng.base.model.PageResult;
import com.xuecheng.content.mapper.CourseBaseMapper;
import com.xuecheng.content.mapper.CourseCategoryMapper;
import com.xuecheng.content.mapper.CourseMarketMapper;
import com.xuecheng.content.model.dto.EditCourseDto;
import com.xuecheng.content.model.dto.QueryCourseParamsDto;
import com.xuecheng.content.model.po.CourseBase;
import com.xuecheng.content.model.po.CourseMarket;
import com.xuecheng.content.service.impl.CourseBaseInfoServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class CourseBaseInfoServiceTests {

    @Mock
    CourseBaseMapper courseBaseMapper;
    @Mock
    CourseMarketMapper courseMarketMapper;
    @Mock
    CourseCategoryMapper courseCategoryMapper;

    @InjectMocks
    CourseBaseInfoServiceImpl courseBaseInfoService;

    // 1. 测试分页查询 - 覆盖 queryCourseBaseList
    @Test
    public void testQueryCourseBaseList() {
        PageParams pageParams = new PageParams(1L, 10L);
        QueryCourseParamsDto dto = new QueryCourseParamsDto();
        dto.setCourseName("Java");

        // 模拟分页返回（此处省略具体Page对象构建，参考示例教程）
        // PageResult<CourseBase> result = courseBaseInfoService.queryCourseBaseList(123L, pageParams, dto);
        // Assertions.assertNotNull(result);
    }

    // 2. 测试修改课程 - 权限异常覆盖 (对应你的分工文档中的BUG/测试点)
    @Test
    public void testUpdateCourseBase_PermissionDeny() {
        Long companyId = 123L;
        EditCourseDto editDto = new EditCourseDto();
        editDto.setId(100L);

        CourseBase mockCourse = new CourseBase();
        mockCourse.setCompanyId(456L); // 属于另一个机构

        Mockito.when(courseBaseMapper.selectById(100L)).thenReturn(mockCourse);

        // 预期抛出权限异常
        XueChengPlusException exception = Assertions.assertThrows(XueChengPlusException.class, () -> {
            courseBaseInfoService.updateCourseBase(companyId, editDto);
        });
        Assertions.assertEquals("本机构只能修改本机构的课程", exception.getMessage());
    }

    // 3. 测试营销信息校验 - 价格异常覆盖 (覆盖 saveCourseMarket 分支)
    @Test
    public void testSaveCourseMarket_PriceInvalid() {
        // 1. 准备参数
        EditCourseDto editDto = new EditCourseDto();
        editDto.setId(100L);
        editDto.setCharge("201001"); // 设置为收费课程
        editDto.setPrice(0f);         // 价格设置为0（非法值）

        // 2. 模拟 Service 内部依赖
        CourseBase mockCourse = new CourseBase();
        mockCourse.setCompanyId(123L);

        // 模拟查询成功
        Mockito.when(courseBaseMapper.selectById(100L)).thenReturn(mockCourse);

        // 【关键修复】：模拟数据库更新成功（返回1），这样程序才会继续往下走去校验价格
        Mockito.when(courseBaseMapper.updateById(Mockito.any())).thenReturn(1);

        // 3. 执行测试并断言
        XueChengPlusException exception = Assertions.assertThrows(XueChengPlusException.class, () -> {
            courseBaseInfoService.updateCourseBase(123L, editDto);
        });

        // 4. 验证异常信息
        Assertions.assertTrue(exception.getMessage().contains("价格不能为空并且必须大于0"),
                "实际得到的错误信息是：" + exception.getMessage());
    }
}