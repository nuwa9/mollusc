package com.nuwa9.mollusc.service;

import com.nuwa9.mollusc.model.Address;
import com.nuwa9.mollusc.model.User;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.OffsetDateTime;
import java.util.UUID;

@SpringBootTest
@Transactional
public class UserServiceIntegrationTest {

  private static final OffsetDateTime CREATED_FIRST =
      OffsetDateTime.parse("2025-08-14T15:42:10+02:00");
  private static final OffsetDateTime CREATED_SECOND =
      OffsetDateTime.parse("2026-08-14T15:42:10+02:00");
  private static final OffsetDateTime CREATED_FROM =
      OffsetDateTime.parse("2024-08-14T15:42:10+02:00");
  private static final OffsetDateTime CREATED_TO = OffsetDateTime.now();

  private static final Address USER_ADDRESS = new Address
      .AddressBuilder()
      .streetLine1(UUID.randomUUID().toString().replace("-", ""))
      .streetLine2(UUID.randomUUID().toString().replace("-", ""))
      .city(UUID.randomUUID().toString().replace("-", ""))
      .stateProvince(UUID.randomUUID().toString().replace("-", ""))
      .postalCode("123456")
      .countryCode("US")
      .build();

  @Autowired
  private UserService userService;

  private User user;

  @BeforeEach
  void beforeEach() {
    user = new User();

    user.setAddress(USER_ADDRESS);
    user.setCreatedAt(CREATED_FIRST);
    user.setEmail(UUID.randomUUID().toString().replace("-", ""));
    user.setFirstName(UUID.randomUUID().toString().replace("-", ""));
    user.setLastName(UUID.randomUUID().toString().replace("-", ""));
    user.setPasswordHash(UUID.randomUUID().toString().replace("-", ""));
  }
}
