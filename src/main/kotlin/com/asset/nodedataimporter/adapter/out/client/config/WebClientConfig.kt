package com.asset.nodedataimporter.adapter.out.client.config

import io.netty.channel.ChannelOption

import io.netty.handler.codec.http.HttpHeaders
import io.netty.handler.timeout.ReadTimeoutHandler
import io.netty.handler.timeout.WriteTimeoutHandler
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.http.MediaType
import org.springframework.http.client.reactive.ReactorClientHttpConnector
import org.springframework.web.reactive.function.client.ExchangeFilterFunction
import org.springframework.web.reactive.function.client.ExchangeStrategies
import org.springframework.web.reactive.function.client.WebClient
import org.springframework.web.util.DefaultUriBuilderFactory
import org.springframework.web.util.UriComponentsBuilder
import reactor.core.publisher.Mono
import reactor.netty.http.client.HttpClient
import reactor.netty.resources.ConnectionProvider
import java.time.Duration
import java.util.concurrent.TimeUnit


@Configuration
class WebClientConfig {

    @Bean
    fun nodeWebClient(): WebClient {
        val httpClient = HttpClient.create()
            .tcpConfiguration {
                it.option(ChannelOption.CONNECT_TIMEOUT_MILLIS, 5000)
                it.doOnConnected { conn ->
                    conn.addHandlerLast(ReadTimeoutHandler(10, TimeUnit.SECONDS))
                    conn.addHandlerLast(WriteTimeoutHandler(10, TimeUnit.SECONDS))
                }
            }
        val exchangeStrategies = ExchangeStrategies.builder()
            .codecs { it.defaultCodecs().maxInMemorySize(16 * 1024 * 1024) }
            .build()

        val urlBuilderFactory = DefaultUriBuilderFactory("http://localhost:8080")

        return WebClient.builder()
            .uriBuilderFactory(urlBuilderFactory)
            .clientConnector(ReactorClientHttpConnector(httpClient))
            .exchangeStrategies(exchangeStrategies)
            .filter(logRequest())
            .filter(logResponse())
            .build()
    }

    @Bean
    fun appWebClient(): WebClient {
        val httpClient = HttpClient.create()
            .tcpConfiguration {
                it.option(ChannelOption.CONNECT_TIMEOUT_MILLIS, 5000)
                it.doOnConnected { conn ->
                    conn.addHandlerLast(ReadTimeoutHandler(10, TimeUnit.SECONDS))
                    conn.addHandlerLast(WriteTimeoutHandler(10, TimeUnit.SECONDS))
                }
            }
        val exchangeStrategies = ExchangeStrategies.builder()
            .codecs { it.defaultCodecs().maxInMemorySize(16 * 1024 * 1024) }
            .build()

        val urlBuilderFactory = DefaultUriBuilderFactory("http://localhost:8080")

        return WebClient.builder()
            .uriBuilderFactory(urlBuilderFactory)
            .clientConnector(ReactorClientHttpConnector(httpClient))
            .exchangeStrategies(exchangeStrategies)
            .filter(logRequest())
            .filter(logResponse())
            .build()


    }

    private fun logRequest(): ExchangeFilterFunction =
        ExchangeFilterFunction.ofRequestProcessor { request ->
            println("➡️ Request: ${request.method()} ${request.url()}")
            reactor.core.publisher.Mono.just(request)
        }

    private fun logResponse(): ExchangeFilterFunction =
        ExchangeFilterFunction.ofResponseProcessor { response ->
            println("⬅️ Response: ${response.statusCode()}")
            reactor.core.publisher.Mono.just(response)
        }
}