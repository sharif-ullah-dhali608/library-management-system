package bd.edu.seu.library_management_system.admin.service;

import bd.edu.seu.library_management_system.admin.model.Book;
import bd.edu.seu.library_management_system.admin.model.Member;
import bd.edu.seu.library_management_system.admin.repository.MemberRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MemberService {
    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }
    public Optional<Member> getMemberById(int id) {
        return memberRepository.findById(id);
    }

    public Member saveMember(Member member) {
        return memberRepository.save(member);
    }

    public Member updateMember(Member member) {
        return memberRepository.save(member);
    }
    public void deleteMember(int id) {
        memberRepository.deleteById(id) ;
    }
    public long getTotalMemberCount() {
        return memberRepository.countTotalMembers();
    }
    public Member geByMemberId(int id) {
        return memberRepository.findById(id).orElse(null);
    }
}
