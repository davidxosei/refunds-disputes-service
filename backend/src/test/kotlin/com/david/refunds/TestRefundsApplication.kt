package com.david.refunds

import org.springframework.boot.fromApplication
import org.springframework.boot.with


fun main(args: Array<String>) {
	fromApplication<RefundsApplication>().with(TestcontainersConfiguration::class).run(*args)
}
