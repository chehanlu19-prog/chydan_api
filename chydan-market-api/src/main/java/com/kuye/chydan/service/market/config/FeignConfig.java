package com.kuye.chydan.service.market.config;

import com.alibaba.fastjson.JSON;
import feign.RequestInterceptor;
import feign.RequestTemplate;
import feign.Retryer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.util.Enumeration;
import java.util.concurrent.TimeUnit;

/**
 * 只适用于营销中心feign
 */
@Configuration
@Slf4j
public class FeignConfig implements RequestInterceptor {

	@Bean
	public Retryer feignRetryer() {
		return new Retryer.Default(100, TimeUnit.SECONDS.toMillis(1), 5);
	}

	@Override
	public void apply(RequestTemplate requestTemplate) {
		RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();

		if (requestAttributes != null) {
			HttpServletRequest request = ((ServletRequestAttributes) requestAttributes).getRequest();
			if (request != null) {
				Enumeration<String> headerNames = request.getHeaderNames();
				log.info("从请求头拿到的数据为:{}", JSON.toJSON(headerNames));
				if (headerNames != null) {
					while (headerNames.hasMoreElements()) {
						String headerName = headerNames.nextElement();
						if (headerName.equals("chydanToken") || headerName.equals("chydanToken")) {
							String headerValue = request.getHeader(headerName);
							log.info("从请求头拿到的token为:{}",headerValue);
							requestTemplate.header("chydanToken", headerValue);
						}
					}
				}
			}
		}
	}

}



