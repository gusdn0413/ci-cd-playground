package com.gusdn.devops.ci_cd_playground

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class TestController {
       @GetMapping("/test")
    fun health() = "test success"
}