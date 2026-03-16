package vn.chiendt.ecom.order.domain.user.vo;

import vn.chiendt.ecom.shared.error.domain.Assert;

public record UserFirstname(String value) {

  public UserFirstname {
    Assert.field("value", value).maxLength(255);
  }
}
