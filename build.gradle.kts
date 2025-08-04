val kotlin_version: String by project
val logback_version: String by project
val exposed_version: String by project
val hikariCpVersion: String by project
val koin_version: String by project
val ktor_version: String by project
val coroutines_version: String by project

repositories {
//	maven("https://nexus.bithumb.com/repository/maven-group/")
//	maven("https://nexus.bithumb.com/repository/maven-releases/")
//	maven("https://nexus.bithumb.com/repository/maven-snapshots/")
	mavenCentral()
}

plugins {
	kotlin("jvm") version "2.0.20"
	kotlin("plugin.spring") version "1.9.25"
	kotlin("plugin.serialization") version "2.0.20"
//	application
}

kotlin {
	jvmToolchain(21)
}

group = "com.builder"
version = "1.0.0"

//application {
//	mainClass = "io.ktor.server.netty.EngineMain"
//	val isDevelopment: Boolean = project.ext.has("development")
//	applicationDefaultJvmArgs = listOf("-Dio.ktor.development=$isDevelopment")
//}

val kotlinVersion: String by project
val coroutinesVersion: String by project
val springBootVersion: String by project
val jacksonModuleKotlinVersion: String by project
val reactorKotlinExtensionsVersion: String by project
val reactorTestVersion: String by project
val r2dbcMySqlVersion: String by project
val junitPlatformLauncherVersion: String by project
val lombokVersion: String by project

dependencies {
	// Spring WebFlux
	implementation("org.springframework.boot:spring-boot-starter-webflux:$springBootVersion")

	// Jackson Kotlin Module
	implementation("com.fasterxml.jackson.module:jackson-module-kotlin:$jacksonModuleKotlinVersion")

	// Reactor Kotlin Extensions
	implementation("io.projectreactor.kotlin:reactor-kotlin-extensions:$reactorKotlinExtensionsVersion")

	// Kotlin reflection
	implementation("org.jetbrains.kotlin:kotlin-reflect:$kotlinVersion")

	// kotlinx-coroutines-reactor
	implementation("org.jetbrains.kotlinx:kotlinx-coroutines-reactor:$coroutinesVersion")

	// Spring Data R2DBC
	implementation("org.springframework.boot:spring-boot-starter-data-r2dbc:$springBootVersion")

	// R2DBC MySQL
	implementation("dev.miku:r2dbc-mysql:$r2dbcMySqlVersion")

	// Spring Data Redis Reactive
	implementation("org.springframework.boot:spring-boot-starter-data-redis-reactive:$springBootVersion")

	// Lombok
	compileOnly("org.projectlombok:lombok:$lombokVersion")
	annotationProcessor("org.projectlombok:lombok:$lombokVersion")
	testCompileOnly("org.projectlombok:lombok:$lombokVersion")
	testAnnotationProcessor("org.projectlombok:lombok:$lombokVersion")

	// Spring Boot Test
	testImplementation("org.springframework.boot:spring-boot-starter-test:$springBootVersion")

	// Reactor test utilities
	testImplementation("io.projectreactor:reactor-test:$reactorTestVersion")

	// JUnit Platform Launcher
	testRuntimeOnly("org.junit.platform:junit-platform-launcher:$junitPlatformLauncherVersion")
}

