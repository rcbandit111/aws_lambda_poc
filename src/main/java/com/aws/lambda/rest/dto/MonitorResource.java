package com.aws.lambda.rest.dto;

public class MonitorResource {
  private final String status;

  public MonitorResource(String status) {
    this.status = status;
  }

  public String getStatus() {
    return status;
  }
}
