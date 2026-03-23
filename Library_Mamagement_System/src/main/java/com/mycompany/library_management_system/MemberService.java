package com.mycompany.library_management_system;

import java.util.ArrayList;
import java.util.List;

public class MemberService {
    private List<Member> members;

    public MemberService() {
        this.members = new ArrayList<>();
    }

    public void registerMember(Member member) {
        members.add(member);
        System.out.println("Member registered successfully: " + member.getName());
    }

    public void updateMember(String memberId, String newName, String newContact, String newAddress, String newEmail) {
        Member member = findMemberById(memberId);
        if (member != null) {
            member.setName(newName);
            member.setContactNumber(newContact);
            member.setAddress(newAddress);
            member.setEmail(newEmail);
            System.out.println("Member details updated.");
        } else {
            System.out.println("Member not found.");
        }
    }

    public void deleteMember(String memberId) {
        Member member = findMemberById(memberId);
        if (member != null) {
            members.remove(member);
            System.out.println("Member removed successfully.");
        } else {
            System.out.println("Member not found.");
        }
    }

    public Member findMemberById(String memberId) {
        for (Member member : members) {
            if (member.getMemberId().equals(memberId)) {
                return member;
            }
        }
        return null;
    }

    public List<Member> searchMembers(String query) {
        List<Member> results = new ArrayList<>();
        for (Member member : members) {
            if (member.getName().contains(query) || member.getMemberId().equals(query)) {
                results.add(member);
            }
        }
        return results;
    }

    public List<Member> getAllMembers() {
        return members;
    }
}
