package com.aws.lambda.rest;

import com.aws.lambda.rest.dto.MonitorResource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/be")
public class MonitorController {

    private static final Logger LOG = LoggerFactory.getLogger(MonitorController.class);

    @RequestMapping(method = {RequestMethod.GET, RequestMethod.POST}, path = "/monitor",
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<MonitorResource> monitor() {
        final MonitorResource monitorResource = new MonitorResource("READY");
        return new ResponseEntity<>(monitorResource, HttpStatus.OK);
    }

}
