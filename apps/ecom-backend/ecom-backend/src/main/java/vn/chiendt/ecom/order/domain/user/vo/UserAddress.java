package vn.chiendt.ecom.order.domain.user.vo;

import org.jilt.Builder;
import vn.chiendt.ecom.shared.error.domain.Assert;

@Builder
public record UserAddress(String street, String city, String zipCode, String country) {

  public UserAddress {
    Assert.field("street", street).notNull();
    Assert.field("city", city).notNull();
    Assert.field("zipCode", zipCode).notNull();
    Assert.field("country", country).notNull();
  }
}
