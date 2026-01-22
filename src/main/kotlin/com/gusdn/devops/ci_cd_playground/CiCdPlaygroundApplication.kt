package com.gusdn.devops.ci_cd_playground

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class CiCdPlaygroundApplication

fun main(args: Array<String>) {
	runApplication<CiCdPlaygroundApplication>(*args)
}
