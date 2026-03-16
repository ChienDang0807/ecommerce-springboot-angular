package vn.chiendt.ecom.order.domain.user.vo;

import vn.chiendt.ecom.shared.error.domain.Assert;

public record AuthorityName(String name) {

  public AuthorityName {
    Assert.field("name", name).notNull();
  }
}
