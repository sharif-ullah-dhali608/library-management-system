package bd.edu.seu.library_management_system.admin.repository;

import bd.edu.seu.library_management_system.admin.model.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface MemberRepository extends JpaRepository<Member, Integer> {
    @Query("SELECT COUNT(m) FROM Member m")
    long countTotalMembers();

    Member findByEmail(String email);
}
