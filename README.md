
```
xuecheng-plus-project
├─ api-test
│  ├─ http-client.env.json
│  ├─ xc-auth-api.http
│  ├─ xc-checkcode-api.http
│  ├─ xc-content-api.http
│  ├─ xc-media-api.http
│  └─ xc-search-api.http
├─ xuecheng-plus-auth
│  ├─ pom.xml
│  └─ src
│     └─ main
│        ├─ java
│        │  └─ com
│        │     └─ xuecheng
│        │        ├─ auth
│        │        │  ├─ config
│        │        │  │  ├─ AuthorizationServer.java
│        │        │  │  ├─ DaoAuthenticationProviderCustom.java
│        │        │  │  ├─ MybatisPlusConfig.java
│        │        │  │  ├─ TokenConfig.java
│        │        │  │  └─ WebSecurityConfig.java
│        │        │  └─ controller
│        │        │     ├─ LoginController.java
│        │        │     └─ WxLoginController.java
│        │        ├─ AuthApplication.java
│        │        └─ ucenter
│        │           ├─ feignclient
│        │           │  ├─ CheckCodeClient.java
│        │           │  └─ CheckCodeClientFactory.java
│        │           ├─ mapper
│        │           │  ├─ XcCompanyMapper.java
│        │           │  ├─ XcCompanyMapper.xml
│        │           │  ├─ XcCompanyUserMapper.java
│        │           │  ├─ XcCompanyUserMapper.xml
│        │           │  ├─ XcMenuMapper.java
│        │           │  ├─ XcMenuMapper.xml
│        │           │  ├─ XcPermissionMapper.java
│        │           │  ├─ XcPermissionMapper.xml
│        │           │  ├─ XcRoleMapper.java
│        │           │  ├─ XcRoleMapper.xml
│        │           │  ├─ XcTeacherMapper.java
│        │           │  ├─ XcTeacherMapper.xml
│        │           │  ├─ XcUserMapper.java
│        │           │  ├─ XcUserMapper.xml
│        │           │  ├─ XcUserRoleMapper.java
│        │           │  └─ XcUserRoleMapper.xml
│        │           ├─ model
│        │           │  ├─ dto
│        │           │  │  ├─ AuthParamsDto.java
│        │           │  │  └─ XcUserExt.java
│        │           │  └─ po
│        │           │     ├─ XcCompany.java
│        │           │     ├─ XcCompanyUser.java
│        │           │     ├─ XcMenu.java
│        │           │     ├─ XcPermission.java
│        │           │     ├─ XcRole.java
│        │           │     ├─ XcTeacher.java
│        │           │     ├─ XcUser.java
│        │           │     └─ XcUserRole.java
│        │           └─ service
│        │              ├─ AuthService.java
│        │              ├─ impl
│        │              │  ├─ PasswordAuthServiceImpl.java
│        │              │  ├─ UserServiceImpl.java
│        │              │  └─ WxAuthServiceImpl.java
│        │              └─ WxAuthService.java
│        └─ resources
│           ├─ bootstrap.yml
│           └─ log4j2-dev.xml
├─ xuecheng-plus-base
│  ├─ pom.xml
│  └─ src
│     └─ main
│        └─ java
│           └─ com
│              └─ xuecheng
│                 └─ base
│                    ├─ config
│                    │  └─ LocalDateTimeConfig.java
│                    ├─ exception
│                    │  ├─ CommonError.java
│                    │  ├─ GlobalExceptionHandler.java
│                    │  ├─ RestErrorResponse.java
│                    │  ├─ ValidationGroups.java
│                    │  └─ XueChengPlusException.java
│                    ├─ model
│                    │  ├─ PageParams.java
│                    │  ├─ PageResult.java
│                    │  └─ RestResponse.java
│                    └─ utils
│                       ├─ Base64Util.java
│                       ├─ CommonUtil.java
│                       ├─ DateUtil.java
│                       ├─ EncryptUtil.java
│                       ├─ FileUtil.java
│                       ├─ HttpUtil.java
│                       ├─ IDCardUtil.java
│                       ├─ IdWorkerUtils.java
│                       ├─ IPUtil.java
│                       ├─ JsonUtil.java
│                       ├─ MD5Util.java
│                       ├─ Mp4VideoUtil.java
│                       ├─ PasswordUtil.java
│                       ├─ PaymentUtil.java
│                       ├─ PhoneUtil.java
│                       ├─ QRCodeUtil.java
│                       ├─ RandomStringUtil.java
│                       ├─ RSAUtil.java
│                       ├─ StringUtil.java
│                       └─ VideoUtil.java
├─ xuecheng-plus-checkcode
│  ├─ pom.xml
│  └─ src
│     ├─ main
│     │  ├─ java
│     │  │  └─ com
│     │  │     └─ xuecheng
│     │  │        └─ checkcode
│     │  │           ├─ CheckcodeApplication.java
│     │  │           ├─ config
│     │  │           │  └─ KaptchaConfig.java
│     │  │           ├─ controller
│     │  │           │  └─ CheckCodeController.java
│     │  │           ├─ model
│     │  │           │  ├─ CheckCodeParamsDto.java
│     │  │           │  └─ CheckCodeResultDto.java
│     │  │           └─ service
│     │  │              ├─ AbstractCheckCodeService.java
│     │  │              ├─ CheckCodeService.java
│     │  │              └─ impl
│     │  │                 ├─ MemoryCheckCodeStore.java
│     │  │                 ├─ NumberLetterCheckCodeGenerator.java
│     │  │                 ├─ PicCheckCodeServiceImpl.java
│     │  │                 ├─ RedisCheckCodeStore.java
│     │  │                 └─ UUIDKeyGenerator.java
│     │  └─ resources
│     │     ├─ bootstrap.yml
│     │     └─ log4j2-dev.xml
│     └─ test
│        └─ java
│           └─ com
│              └─ xuecheng
│                 └─ checkcode
│                    └─ XuechengPlusCheckcodeApplicationTests.java
├─ xuecheng-plus-content
│  ├─ pom.xml
│  ├─ xuecheng-plus-content-api
│  │  ├─ pom.xml
│  │  └─ src
│  │     └─ main
│  │        ├─ java
│  │        │  └─ com
│  │        │     └─ xuecheng
│  │        │        ├─ content
│  │        │        │  ├─ api
│  │        │        │  │  ├─ CourseBaseInfoController.java
│  │        │        │  │  ├─ CourseCategoryController.java
│  │        │        │  │  ├─ CourseOpenController.java
│  │        │        │  │  ├─ CoursePublishController.java
│  │        │        │  │  ├─ FreemarkerController.java
│  │        │        │  │  ├─ SecurityUtil.java
│  │        │        │  │  └─ TeachplanController.java
│  │        │        │  └─ config
│  │        │        │     ├─ ResouceServerConfig.java
│  │        │        │     └─ TokenConfig.java
│  │        │        └─ ContentApplication.java
│  │        └─ resources
│  │           ├─ bootstrap.yml
│  │           ├─ log4j2-dev.xml
│  │           ├─ singleServerConfig.yaml
│  │           └─ templates
│  │              ├─ course_template.ftl
│  │              └─ test.ftl
│  ├─ xuecheng-plus-content-model
│  │  ├─ pom.xml
│  │  └─ src
│  │     └─ main
│  │        └─ java
│  │           └─ com
│  │              └─ xuecheng
│  │                 └─ content
│  │                    └─ model
│  │                       ├─ dto
│  │                       │  ├─ AddCourseDto.java
│  │                       │  ├─ BindTeachplanMediaDto.java
│  │                       │  ├─ CourseBaseInfoDto.java
│  │                       │  ├─ CourseCategoryTreeDto.java
│  │                       │  ├─ CoursePreviewDto.java
│  │                       │  ├─ EditCourseDto.java
│  │                       │  ├─ QueryCourseParamsDto.java
│  │                       │  ├─ SaveTeachplanDto.java
│  │                       │  └─ TeachplanDto.java
│  │                       └─ po
│  │                          ├─ CourseBase.java
│  │                          ├─ CourseCategory.java
│  │                          ├─ CourseMarket.java
│  │                          ├─ CoursePublish.java
│  │                          ├─ CoursePublishPre.java
│  │                          ├─ CourseTeacher.java
│  │                          ├─ Teachplan.java
│  │                          └─ TeachplanMedia.java
│  └─ xuecheng-plus-content-service
│     ├─ pom.xml
│     └─ src
│        ├─ main
│        │  └─ java
│        │     └─ com
│        │        └─ xuecheng
│        │           └─ content
│        │              ├─ config
│        │              │  ├─ MultipartSupportConfig.java
│        │              │  ├─ MybatisPlusConfig.java
│        │              │  └─ XxlJobConfig.java
│        │              ├─ feignclient
│        │              │  ├─ CourseIndex.java
│        │              │  ├─ MediaServiceClient.java
│        │              │  ├─ MediaServiceClientFallback.java
│        │              │  ├─ MediaServiceClientFallbackFactory.java
│        │              │  ├─ SearchServiceClient.java
│        │              │  └─ SearchServiceClientFallbackFactory.java
│        │              ├─ mapper
│        │              │  ├─ CourseBaseMapper.java
│        │              │  ├─ CourseBaseMapper.xml
│        │              │  ├─ CourseCategoryMapper.java
│        │              │  ├─ CourseCategoryMapper.xml
│        │              │  ├─ CourseMarketMapper.java
│        │              │  ├─ CourseMarketMapper.xml
│        │              │  ├─ CoursePublishMapper.java
│        │              │  ├─ CoursePublishMapper.xml
│        │              │  ├─ CoursePublishPreMapper.java
│        │              │  ├─ CoursePublishPreMapper.xml
│        │              │  ├─ CourseTeacherMapper.java
│        │              │  ├─ CourseTeacherMapper.xml
│        │              │  ├─ TeachplanMapper.java
│        │              │  ├─ TeachplanMapper.xml
│        │              │  ├─ TeachplanMediaMapper.java
│        │              │  └─ TeachplanMediaMapper.xml
│        │              └─ service
│        │                 ├─ CourseBaseInfoService.java
│        │                 ├─ CourseCategoryService.java
│        │                 ├─ CoursePublishService.java
│        │                 ├─ impl
│        │                 │  ├─ CourseBaseInfoServiceImpl.java
│        │                 │  ├─ CourseCategoryServiceImpl.java
│        │                 │  ├─ CoursePublishServiceImpl.java
│        │                 │  └─ TeachplanServiceImpl.java
│        │                 ├─ jobhandler
│        │                 │  └─ CoursePublishTask.java
│        │                 └─ TeachplanService.java
│        └─ test
│           ├─ java
│           │  └─ com
│           │     └─ xuecheng
│           │        ├─ content
│           │        │  ├─ CourseBaseInfoServiceTests.java
│           │        │  ├─ CourseBaseMapperTests.java
│           │        │  ├─ CourseCategoryMapperTests.java
│           │        │  ├─ CourseCategoryServiceTests.java
│           │        │  ├─ FeignUploadTest.java
│           │        │  ├─ FreemarkerTest.java
│           │        │  └─ TeachplanMapperTests.java
│           │        └─ ContentApplication.java
│           └─ resources
│              ├─ bootstrap.yml
│              ├─ log4j2-dev.xml
│              └─ templates
│                 ├─ course_template.ftl
│                 └─ test.ftl
├─ xuecheng-plus-gateway
│  ├─ pom.xml
│  └─ src
│     └─ main
│        ├─ java
│        │  └─ com
│        │     └─ xuecheng
│        │        ├─ gateway
│        │        │  └─ config
│        │        │     ├─ GatewayAuthFilter.java
│        │        │     ├─ RestErrorResponse.java
│        │        │     ├─ SecurityConfig.java
│        │        │     └─ TokenConfig.java
│        │        └─ GatewayApplication.java
│        └─ resources
│           ├─ bootstrap.yml
│           ├─ log4j2-dev.xml
│           └─ security-whitelist.properties
├─ xuecheng-plus-generator
│  ├─ pom.xml
│  └─ src
│     └─ main
│        ├─ java
│        │  └─ com
│        │     └─ xuecheng
│        │        ├─ content
│        │        │  ├─ controller
│        │        │  │  ├─ CourseBaseController.java
│        │        │  │  ├─ CourseCategoryController.java
│        │        │  │  ├─ CourseMarketController.java
│        │        │  │  ├─ CoursePublishController.java
│        │        │  │  ├─ CoursePublishPreController.java
│        │        │  │  ├─ CourseTeacherController.java
│        │        │  │  ├─ TeachplanController.java
│        │        │  │  └─ TeachplanMediaController.java
│        │        │  ├─ mapper
│        │        │  │  ├─ CourseBaseMapper.java
│        │        │  │  ├─ CourseBaseMapper.xml
│        │        │  │  ├─ CourseCategoryMapper.java
│        │        │  │  ├─ CourseCategoryMapper.xml
│        │        │  │  ├─ CourseMarketMapper.java
│        │        │  │  ├─ CourseMarketMapper.xml
│        │        │  │  ├─ CoursePublishMapper.java
│        │        │  │  ├─ CoursePublishMapper.xml
│        │        │  │  ├─ CoursePublishPreMapper.java
│        │        │  │  ├─ CoursePublishPreMapper.xml
│        │        │  │  ├─ CourseTeacherMapper.java
│        │        │  │  ├─ CourseTeacherMapper.xml
│        │        │  │  ├─ TeachplanMapper.java
│        │        │  │  ├─ TeachplanMapper.xml
│        │        │  │  ├─ TeachplanMediaMapper.java
│        │        │  │  └─ TeachplanMediaMapper.xml
│        │        │  ├─ model
│        │        │  │  └─ po
│        │        │  │     ├─ CourseBase.java
│        │        │  │     ├─ CourseCategory.java
│        │        │  │     ├─ CourseMarket.java
│        │        │  │     ├─ CoursePublish.java
│        │        │  │     ├─ CoursePublishPre.java
│        │        │  │     ├─ CourseTeacher.java
│        │        │  │     ├─ Teachplan.java
│        │        │  │     └─ TeachplanMedia.java
│        │        │  └─ service
│        │        │     ├─ CourseBaseService.java
│        │        │     ├─ CourseCategoryService.java
│        │        │     ├─ CourseMarketService.java
│        │        │     ├─ CoursePublishPreService.java
│        │        │     ├─ CoursePublishService.java
│        │        │     ├─ CourseTeacherService.java
│        │        │     ├─ impl
│        │        │     │  ├─ CourseBaseServiceImpl.java
│        │        │     │  ├─ CourseCategoryServiceImpl.java
│        │        │     │  ├─ CourseMarketServiceImpl.java
│        │        │     │  ├─ CoursePublishPreServiceImpl.java
│        │        │     │  ├─ CoursePublishServiceImpl.java
│        │        │     │  ├─ CourseTeacherServiceImpl.java
│        │        │     │  ├─ TeachplanMediaServiceImpl.java
│        │        │     │  └─ TeachplanServiceImpl.java
│        │        │     ├─ TeachplanMediaService.java
│        │        │     └─ TeachplanService.java
│        │        └─ generator
│        │           ├─ BankCodeGenerator.java
│        │           ├─ CommonCodeGenerator.java
│        │           ├─ ContentCodeGenerator.java
│        │           ├─ LearningCodeGenerator.java
│        │           ├─ MediaCodeGenerator.java
│        │           ├─ MessageCodeGenerator.java
│        │           ├─ OrderCodeGenerator.java
│        │           ├─ SystemCodeGenerator.java
│        │           └─ UcenterCodeGenerator.java
│        └─ resources
│           └─ templates
│              ├─ controller.java.ftl
│              ├─ default
│              │  ├─ controller.btl
│              │  ├─ controller.java.btl
│              │  ├─ controller.java.ftl
│              │  ├─ controller.java.vm
│              │  ├─ dao.btl
│              │  ├─ entity.btl
│              │  ├─ entity.java.btl
│              │  ├─ entity.java.ftl
│              │  ├─ entity.java.vm
│              │  ├─ entity.kt.btl
│              │  ├─ entity.kt.ftl
│              │  ├─ entity.kt.vm
│              │  ├─ mapper.java.btl
│              │  ├─ mapper.java.ftl
│              │  ├─ mapper.java.vm
│              │  ├─ mapper.xml.btl
│              │  ├─ mapper.xml.ftl
│              │  ├─ mapper.xml.vm
│              │  ├─ service.java.btl
│              │  ├─ service.java.ftl
│              │  ├─ service.java.vm
│              │  ├─ serviceImpl.btl
│              │  ├─ serviceImpl.java.btl
│              │  ├─ serviceImpl.java.ftl
│              │  └─ serviceImpl.java.vm
│              ├─ entity.java.ftl
│              ├─ mapper.java.ftl
│              └─ serviceImpl.java.ftl
├─ xuecheng-plus-learning
│  ├─ pom.xml
│  ├─ xuecheng-plus-learning-api
│  │  ├─ pom.xml
│  │  └─ src
│  │     └─ main
│  │        ├─ java
│  │        │  └─ com
│  │        │     └─ xuecheng
│  │        │        ├─ learning
│  │        │        │  ├─ api
│  │        │        │  │  ├─ MyCourseTablesController.java
│  │        │        │  │  └─ MyLearningController.java
│  │        │        │  ├─ config
│  │        │        │  │  ├─ ResouceServerConfig.java
│  │        │        │  │  └─ TokenConfig.java
│  │        │        │  └─ util
│  │        │        │     └─ SecurityUtil.java
│  │        │        └─ LearningApiApplication.java
│  │        └─ resources
│  │           ├─ bootstrap.yml
│  │           └─ log4j2-dev.xml
│  ├─ xuecheng-plus-learning-model
│  │  ├─ pom.xml
│  │  └─ src
│  │     └─ main
│  │        └─ java
│  │           └─ com
│  │              └─ xuecheng
│  │                 └─ learning
│  │                    └─ model
│  │                       ├─ dto
│  │                       │  ├─ MyCourseTableItemDto.java
│  │                       │  ├─ MyCourseTableParams.java
│  │                       │  ├─ XcChooseCourseDto.java
│  │                       │  └─ XcCourseTablesDto.java
│  │                       └─ po
│  │                          ├─ XcChooseCourse.java
│  │                          ├─ XcCourseTables.java
│  │                          └─ XcLearnRecord.java
│  └─ xuecheng-plus-learning-service
│     ├─ pom.xml
│     └─ src
│        ├─ main
│        │  └─ java
│        │     └─ com
│        │        └─ xuecheng
│        │           └─ learning
│        │              ├─ config
│        │              │  ├─ MybatisPlusConfig.java
│        │              │  └─ PayNotifyConfig.java
│        │              ├─ feignclient
│        │              │  ├─ ContentServiceClient.java
│        │              │  ├─ ContentServiceClientFallbackFactory.java
│        │              │  ├─ MediaServiceClient.java
│        │              │  └─ MediaServiceClientFallbackFactory.java
│        │              ├─ mapper
│        │              │  ├─ XcChooseCourseMapper.java
│        │              │  ├─ XcChooseCourseMapper.xml
│        │              │  ├─ XcCourseTablesMapper.java
│        │              │  └─ XcCourseTablesMapper.xml
│        │              └─ service
│        │                 ├─ impl
│        │                 │  ├─ LearningServiceImpl.java
│        │                 │  ├─ MyCourseTablesServiceImpl.java
│        │                 │  └─ ReceivePayNotifyService.java
│        │                 ├─ LearningService.java
│        │                 └─ MyCourseTablesService.java
│        └─ test
│           ├─ java
│           │  └─ com
│           │     └─ xuecheng
│           │        └─ learning
│           │           ├─ FeignClientTest.java
│           │           ├─ LearningApplication.java
│           │           └─ Test1.java
│           └─ resources
│              ├─ bootstrap.yml
│              └─ log4j2-dev.xml
├─ xuecheng-plus-media
│  ├─ pom.xml
│  ├─ xuecheng-plus-media-api
│  │  ├─ pom.xml
│  │  └─ src
│  │     └─ main
│  │        ├─ java
│  │        │  └─ com
│  │        │     └─ xuecheng
│  │        │        ├─ media
│  │        │        │  └─ api
│  │        │        │     ├─ BigFilesController.java
│  │        │        │     ├─ MediaFilesController.java
│  │        │        │     └─ MediaOpenController.java
│  │        │        └─ MediaApplication.java
│  │        └─ resources
│  │           ├─ bootstrap.yml
│  │           └─ log4j2-dev.xml
│  ├─ xuecheng-plus-media-model
│  │  ├─ pom.xml
│  │  └─ src
│  │     └─ main
│  │        └─ java
│  │           └─ com
│  │              └─ xuecheng
│  │                 └─ media
│  │                    └─ model
│  │                       ├─ dto
│  │                       │  ├─ QueryMediaParamsDto.java
│  │                       │  ├─ UploadFileParamsDto.java
│  │                       │  └─ UploadFileResultDto.java
│  │                       └─ po
│  │                          ├─ MediaFiles.java
│  │                          ├─ MediaProcess.java
│  │                          ├─ MediaProcessHistory.java
│  │                          ├─ MqMessage.java
│  │                          └─ MqMessageHistory.java
│  └─ xuecheng-plus-media-service
│     ├─ pom.xml
│     └─ src
│        ├─ main
│        │  ├─ java
│        │  │  └─ com
│        │  │     └─ xuecheng
│        │  │        └─ media
│        │  │           ├─ config
│        │  │           │  ├─ MinioConfig.java
│        │  │           │  ├─ MybatisPlusConfig.java
│        │  │           │  └─ XxlJobConfig.java
│        │  │           ├─ mapper
│        │  │           │  ├─ MediaFilesMapper.java
│        │  │           │  ├─ MediaFilesMapper.xml
│        │  │           │  ├─ MediaProcessHistoryMapper.java
│        │  │           │  ├─ MediaProcessHistoryMapper.xml
│        │  │           │  ├─ MediaProcessMapper.java
│        │  │           │  ├─ MediaProcessMapper.xml
│        │  │           │  ├─ MqMessageHistoryMapper.java
│        │  │           │  ├─ MqMessageHistoryMapper.xml
│        │  │           │  ├─ MqMessageMapper.java
│        │  │           │  └─ MqMessageMapper.xml
│        │  │           └─ service
│        │  │              ├─ impl
│        │  │              │  ├─ MediaFileProcessServiceImpl.java
│        │  │              │  └─ MediaFileServiceImpl.java
│        │  │              ├─ jobhandler
│        │  │              │  ├─ SampleXxlJob.java
│        │  │              │  └─ VideoTask.java
│        │  │              ├─ MediaFileProcessService.java
│        │  │              └─ MediaFileService.java
│        │  └─ resources
│        │     ├─ bootstrap.yml
│        │     └─ log4j2-dev.xml
│        └─ test
│           └─ java
│              └─ com
│                 └─ xuecheng
│                    └─ media
│                       ├─ BigFileTest.java
│                       └─ MinioTest.java
├─ xuecheng-plus-message-sdk
│  ├─ pom.xml
│  └─ src
│     ├─ main
│     │  └─ java
│     │     └─ com
│     │        └─ xuecheng
│     │           └─ messagesdk
│     │              ├─ config
│     │              │  └─ MybatisPlusConfig.java
│     │              ├─ mapper
│     │              │  ├─ MqMessageHistoryMapper.java
│     │              │  ├─ MqMessageHistoryMapper.xml
│     │              │  ├─ MqMessageMapper.java
│     │              │  └─ MqMessageMapper.xml
│     │              ├─ model
│     │              │  └─ po
│     │              │     ├─ MqMessage.java
│     │              │     └─ MqMessageHistory.java
│     │              └─ service
│     │                 ├─ impl
│     │                 │  ├─ MqMessageHistoryServiceImpl.java
│     │                 │  └─ MqMessageServiceImpl.java
│     │                 ├─ MessageProcessAbstract.java
│     │                 ├─ MqMessageHistoryService.java
│     │                 └─ MqMessageService.java
│     └─ test
│        ├─ java
│        │  └─ com
│        │     └─ xuecheng
│        │        └─ messagesdk
│        │           └─ MessagesdkApplication.java
│        └─ resources
│           ├─ bootstrap.yml
│           └─ log4j2-dev.xml
├─ xuecheng-plus-orders
│  ├─ pom.xml
│  ├─ xuecheng-plus-orders-api
│  │  ├─ pom.xml
│  │  └─ src
│  │     └─ main
│  │        ├─ java
│  │        │  └─ com
│  │        │     └─ xuecheng
│  │        │        ├─ orders
│  │        │        │  ├─ api
│  │        │        │  │  ├─ OrderController.java
│  │        │        │  │  └─ PayTestController.java
│  │        │        │  ├─ config
│  │        │        │  │  ├─ ResouceServerConfig.java
│  │        │        │  │  └─ TokenConfig.java
│  │        │        │  └─ util
│  │        │        │     └─ SecurityUtil.java
│  │        │        └─ OrdersApiApplication.java
│  │        └─ resources
│  │           ├─ bootstrap.yml
│  │           └─ log4j2-dev.xml
│  ├─ xuecheng-plus-orders-model
│  │  ├─ pom.xml
│  │  └─ src
│  │     └─ main
│  │        └─ java
│  │           └─ com
│  │              └─ xuecheng
│  │                 └─ orders
│  │                    └─ model
│  │                       ├─ dto
│  │                       │  ├─ AddOrderDto.java
│  │                       │  ├─ PayRecordDto.java
│  │                       │  └─ PayStatusDto.java
│  │                       └─ po
│  │                          ├─ XcOrders.java
│  │                          ├─ XcOrdersGoods.java
│  │                          └─ XcPayRecord.java
│  └─ xuecheng-plus-orders-service
│     ├─ pom.xml
│     └─ src
│        ├─ main
│        │  └─ java
│        │     └─ com
│        │        └─ xuecheng
│        │           └─ orders
│        │              ├─ config
│        │              │  ├─ AlipayConfig.java
│        │              │  ├─ MybatisPlusConfig.java
│        │              │  └─ PayNotifyConfig.java
│        │              ├─ mapper
│        │              │  ├─ XcOrdersGoodsMapper.java
│        │              │  ├─ XcOrdersGoodsMapper.xml
│        │              │  ├─ XcOrdersMapper.java
│        │              │  ├─ XcOrdersMapper.xml
│        │              │  ├─ XcPayRecordMapper.java
│        │              │  └─ XcPayRecordMapper.xml
│        │              └─ service
│        │                 ├─ impl
│        │                 │  └─ OrderServiceImpl.java
│        │                 └─ OrderService.java
│        └─ test
│           ├─ java
│           │  └─ com
│           │     └─ xuecheng
│           │        └─ orders
│           │           ├─ AliPayTest.java
│           │           ├─ OrdersApplication.java
│           │           └─ Test1.java
│           └─ resources
│              ├─ bootstrap.yml
│              └─ log4j2-dev.xml
├─ xuecheng-plus-parent
│  └─ pom.xml
├─ xuecheng-plus-search
│  ├─ pom.xml
│  └─ src
│     ├─ main
│     │  ├─ java
│     │  │  └─ com
│     │  │     └─ xuecheng
│     │  │        ├─ search
│     │  │        │  ├─ config
│     │  │        │  │  └─ ElasticsearchConfig.java
│     │  │        │  ├─ controller
│     │  │        │  │  ├─ CourseIndexController.java
│     │  │        │  │  └─ CourseSearchController.java
│     │  │        │  ├─ dto
│     │  │        │  │  ├─ SearchCourseParamDto.java
│     │  │        │  │  └─ SearchPageResultDto.java
│     │  │        │  ├─ po
│     │  │        │  │  └─ CourseIndex.java
│     │  │        │  └─ service
│     │  │        │     ├─ CourseSearchService.java
│     │  │        │     ├─ impl
│     │  │        │     │  ├─ CourseSearchServiceImpl.java
│     │  │        │     │  └─ IndexServiceImpl.java
│     │  │        │     └─ IndexService.java
│     │  │        └─ SearchApplication.java
│     │  └─ resources
│     │     ├─ bootstrap.yml
│     │     └─ log4j2-dev.xml
│     └─ test
│        └─ java
│           └─ com
│              └─ xuecheng
│                 └─ search
│                    ├─ CourseIndexSearchTest.java
│                    └─ SearchApplication.java
└─ xuecheng-plus-system
   ├─ pom.xml
   ├─ xuecheng-plus-system-api
   │  ├─ pom.xml
   │  └─ src
   │     └─ main
   │        ├─ java
   │        │  └─ com
   │        │     └─ xuecheng
   │        │        └─ system
   │        │           ├─ config
   │        │           │  ├─ GlobalCorsConfig.java
   │        │           │  └─ LocalDateTimeConfig.java
   │        │           ├─ controller
   │        │           │  └─ DictionaryController.java
   │        │           └─ SystemApplication.java
   │        └─ resources
   │           ├─ bootstrap.yml
   │           └─ log4j2-dev.xml
   ├─ xuecheng-plus-system-model
   │  ├─ pom.xml
   │  └─ src
   │     └─ main
   │        └─ java
   │           └─ com
   │              └─ xuecheng
   │                 └─ system
   │                    └─ model
   │                       └─ po
   │                          └─ Dictionary.java
   └─ xuecheng-plus-system-service
      ├─ pom.xml
      └─ src
         └─ main
            └─ java
               └─ com
                  └─ xuecheng
                     └─ system
                        ├─ config
                        │  └─ MybatisPlusConfig.java
                        ├─ mapper
                        │  ├─ DictionaryMapper.java
                        │  └─ DictionaryMapper.xml
                        └─ service
                           ├─ DictionaryService.java
                           └─ impl
                              └─ DictionaryServiceImpl.java

```