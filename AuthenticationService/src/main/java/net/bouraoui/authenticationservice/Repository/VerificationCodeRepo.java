package net.bouraoui.authenticationservice.Repository;

import net.bouraoui.authenticationservice.Entities.VerificationCode;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VerificationCodeRepo extends JpaRepository<VerificationCode, Long> {
    VerificationCode findByEmail(String email);
}
