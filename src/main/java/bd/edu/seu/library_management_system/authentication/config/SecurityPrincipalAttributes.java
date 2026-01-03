package bd.edu.seu.library_management_system.authentication.config;

import bd.edu.seu.library_management_system.admin.model.Member;
import bd.edu.seu.library_management_system.admin.repository.MemberRepository;
import bd.edu.seu.library_management_system.user.repository.BorrowedRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
@Component
public class SecurityPrincipalAttributes {
    private final MemberRepository memberRepository;
    private final BorrowedRepository borrowedRepository;

    public SecurityPrincipalAttributes(MemberRepository memberRepository, BorrowedRepository borrowedRepository) {
        this.memberRepository = memberRepository;
        this.borrowedRepository = borrowedRepository;
    }

    @ModelAttribute("currentMember")
    public Member addCurrentMember() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || auth.getName() == null || "anonymousUser".equals(auth.getName())) {
            return null;
        }
        return memberRepository.findByEmail(auth.getName());
    }

    @ModelAttribute("notificationCount")
    public Integer addNotificationCount() {
        try {
            return borrowedRepository.findOverdueBooks(java.time.LocalDate.now()).size();
        } catch (Exception e) {
            return 0;
        }
    }
}




