package com.beans.lib_service_auth.feignclient;

import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(name = "lib-service-user", path = "/api/v1/users")
public class UserClient {


}
