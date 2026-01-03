package bd.edu.seu.library_management_system.admin.controller;

import bd.edu.seu.library_management_system.admin.model.Member;
import bd.edu.seu.library_management_system.admin.service.MemberService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
        import org.springframework.web.servlet.mvc.support.RedirectAttributes; // Import for flash attributes

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/members")
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    // Display the "Add Member" form
    @GetMapping("/add")
    public String showAddMemberForm(Model model) {
        model.addAttribute("member", new Member());
        model.addAttribute("title", "Add New Member");
        return "admin/addMember";
    }

    // Display the "Edit Member" form
    @GetMapping("/edit/{id}")
    public String showEditMemberForm(@PathVariable int id, Model model) {
        Optional<Member> memberOptional = memberService.getMemberById(id);
        if (memberOptional.isPresent()) {
            Member member = memberOptional.get();
            model.addAttribute("member", member);
            model.addAttribute("title", "Edit Member");
            return "admin/addMember";
        } else {

            model.addAttribute("errorMessage", "Member not found ! Add New Member");
            return "redirect:/members/add";
        }
    }

    @PostMapping("/add")
    public String addMember(@ModelAttribute("member") Member member, RedirectAttributes redirectAttributes) {
        memberService.saveMember(member);
        redirectAttributes.addFlashAttribute("successMessage", "Member added successfully!");
        return "redirect:/members/list";
    }

    // Handle the submission of the "Edit Member" form
    @PostMapping("/edit/{id}")
    public String updateMember(@PathVariable int id, @ModelAttribute("member") Member member, RedirectAttributes redirectAttributes) {
        Optional<Member> existingMember = memberService.getMemberById(id);
        if (existingMember.isPresent()) {
            member.setId(id);
            memberService.updateMember(member);
            redirectAttributes.addFlashAttribute("successMessage", "Member updated successfully!");
            return "redirect:/members/list";
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "Member to update not found!");
            return "redirect:/members/add";
        }
    }

    // Display the list of all members
    @GetMapping("/list")
    public String getAllMembers(Model model) {
        List<Member> members = memberService.getAllMembers();
        model.addAttribute("title", "List of Members");  //set the title
        model.addAttribute("members", members);
        return "admin/memberList";  // Corrected template path
    }

    @GetMapping("/delete/{id}")
    public String deleteMember(@PathVariable int id, RedirectAttributes redirectAttributes) {
        Optional<Member> existingMember = memberService.getMemberById(id);
        if (existingMember.isPresent()) {
            memberService.deleteMember(id);
            redirectAttributes.addFlashAttribute("successMessage", "Member deleted successfully!");
        }
        else{
            redirectAttributes.addFlashAttribute("errorMessage", "Member to delete not found!");
        }

        return "redirect:/members/list";
    }
}

