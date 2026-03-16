package vn.chiendt.ecom.order.domain.user.vo;

import vn.chiendt.ecom.shared.error.domain.Assert;

public record UserImageUrl(String value) {

  public UserImageUrl {
    Assert.field("value", value).maxLength(1000);
  }
}
