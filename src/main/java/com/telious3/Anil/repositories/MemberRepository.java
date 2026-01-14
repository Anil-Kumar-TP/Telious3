package com.telious3.Anil.repositories;

import com.telious3.Anil.entities.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member, Long> {

}
