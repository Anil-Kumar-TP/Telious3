package com.telious3.Anil.service;

import com.telious3.Anil.entities.Member;

import java.util.List;

public interface MemberService {

    List<Member> getAllMembers();

    Member getMemberById(Long id);
}
