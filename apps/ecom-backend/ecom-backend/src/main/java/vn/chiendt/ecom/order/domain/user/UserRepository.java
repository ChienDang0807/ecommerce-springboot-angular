package vn.chiendt.ecom.order.domain.user;

import vn.chiendt.ecom.order.domain.user.aggregate.User;
import vn.chiendt.ecom.order.domain.user.vo.UserAddressToUpdate;
import vn.chiendt.ecom.order.domain.user.vo.UserEmail;
import vn.chiendt.ecom.order.domain.user.vo.UserPublicId;

import java.util.Optional;

public interface UserRepository {

  void save(User user);

  Optional<User> get(UserPublicId userPublicId);

  Optional<User> getOneByEmail(UserEmail userEmail);

  void updateAddress(UserPublicId userPublicId, UserAddressToUpdate userAddress);

}
