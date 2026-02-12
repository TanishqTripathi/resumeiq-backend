package com.resumeiq.auth.entity;

import com.resumeiq.common.entity.BaseEntity;
import com.resumeiq.user.entity.User;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "user_auth_providers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserAuthProvider extends BaseEntity {

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "user_id", nullable = false)
  private User user;

  @Column(nullable = false)
  private String provider; // GOOGLE, GITHUB

  @Column(nullable = false)
  private String providerUserId;
}
