package vn.chiendt.ecom.order.domain.user.vo;

import vn.chiendt.ecom.shared.error.domain.Assert;

public record UserAddressToUpdate(UserPublicId userPublicId, UserAddress userAddress) {

  public UserAddressToUpdate {
    Assert.notNull("value", userPublicId);
    Assert.notNull("value", userAddress);
  }
}
