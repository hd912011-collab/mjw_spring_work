package org.mjw.sdemo1.mapper;

import org.apache.ibatis.annotations.Select;
import org.mjw.sdemo1.dto.BoardDTO;
import org.mjw.sdemo1.dto.MemberDTO;

import java.lang.reflect.Member;
import java.util.List;

public interface MemberMapper {
    //@Select("select * from tblmember")
    List<MemberDTO> memberList();
    MemberDTO getMember(int mno);
    int insertMember(MemberDTO memberDTO);
    int updateMember(MemberDTO memberDTO);
    int deleteMember(int mno);

}
