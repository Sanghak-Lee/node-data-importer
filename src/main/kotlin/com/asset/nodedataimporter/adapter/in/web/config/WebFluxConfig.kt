package com.asset.nodedataimporter.adapter.`in`.web.config

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.http.codec.EncoderHttpMessageWriter
import org.springframework.http.codec.HttpMessageWriter
import org.springframework.http.codec.ServerCodecConfigurer
import org.springframework.http.codec.json.Jackson2JsonEncoder
import org.springframework.web.cors.CorsConfiguration
import org.springframework.web.cors.reactive.CorsWebFilter
import org.springframework.web.reactive.HandlerAdapter
import org.springframework.web.reactive.HandlerMapping
import org.springframework.web.reactive.config.CorsRegistry
import org.springframework.web.reactive.config.EnableWebFlux
import org.springframework.web.reactive.config.ViewResolverRegistry
import org.springframework.web.reactive.config.WebFluxConfigurer
import org.springframework.web.reactive.function.server.RouterFunction
import org.springframework.web.reactive.function.server.ServerRequest
import org.springframework.web.reactive.function.server.ServerResponse
import org.springframework.web.reactive.function.server.router
import org.springframework.web.server.ServerWebExchange
import reactor.core.publisher.Mono
import java.util.function.Consumer


@EnableWebFlux
@Configuration
class WebFluxConfig : WebFluxConfigurer {
    /**
     * A 모듈 라우터
     */
    @Bean
    fun routerFunctionA(): RouterFunction<ServerResponse> = router {
        "/api/a".nest {
            GET("/hello", ::helloHandlerA)
        }
    }

    /**
     * B 모듈 라우터
     */
    @Bean
    fun routerFunctionB(): RouterFunction<ServerResponse> = router {
        "/api/b".nest {
            GET("/world", ::helloHandlerB)
        }
    }

//    /**
//     * HttpMessageWriter 커스터마이징 (예: 응답 로깅)
//     */
//    override fun configureHttpMessageCodecs(configurer: ServerCodecConfigurer) {
//        val originalWriters = configurer.writers.toList() // 불변 리스트
//
//        originalWriters.forEach { writer ->
//            if (writer is EncoderHttpMessageWriter<*> && writer.encoder is Jackson2JsonEncoder) {
//                configurer.customCodecs().register(HttpMessageWriterDecorator(writer))
//            }
//        }
//    }
//    /**
//     * WebFlux에서는 addCorsMappings()보단 CorsWebFilter 추천
//     * 다만 여전히 사용 가능하긴 함 (Static Resource 처리용)
//     */
//    override fun addCorsMappings(registry: CorsRegistry) {
//        registry
//            .addMapping("/**")
//            .allowedOrigins("http://localhost:8080")
//            .allowedMethods("*")
//            .allowedHeaders("*")
//            .allowCredentials(true)
//    }
//
//    /**
//     * View Resolver (예: Thymeleaf, Mustache)
//     */
//    override fun configureViewResolvers(registry: ViewResolverRegistry) {
//        // 예시: mustache template 사용 시
//        registry.mustache().prefix("classpath:/templates/").suffix(".mustache")
//    }

    // --- 예시 핸들러 함수들 ---
    fun helloHandlerA(request: ServerRequest): Mono<ServerResponse> {
        return ServerResponse.ok().bodyValue(mapOf("message" to "Hello from A"))
    }

    fun helloHandlerB(request: ServerRequest): Mono<ServerResponse> {
        return ServerResponse.ok().bodyValue(mapOf("message" to "Hello from B"))
    }
}


