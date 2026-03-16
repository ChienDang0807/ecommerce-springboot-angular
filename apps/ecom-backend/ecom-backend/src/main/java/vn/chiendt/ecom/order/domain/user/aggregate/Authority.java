package vn.chiendt.ecom.order.domain.user.aggregate;

import org.jilt.Builder;
import vn.chiendt.ecom.order.domain.user.vo.AuthorityName;
import vn.chiendt.ecom.shared.error.domain.Assert;

@Builder
public class Authority {

  private AuthorityName name;

  public Authority(AuthorityName authorityName) {
    Assert.notNull("name", authorityName);
    this.name = authorityName;
  }

  public AuthorityName getName() {
    return name;
  }
}
