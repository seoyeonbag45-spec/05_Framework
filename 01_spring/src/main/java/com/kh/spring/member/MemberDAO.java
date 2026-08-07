package com.kh.spring.member;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.kh.spring.util.DBUtil;

//DAO : 실제 DB에 접근하는 객체
@Repository  //@Component + DB 접근 계층임을 의미
public class MemberDAO {

	// 회원 목록 조회
	// member 테이블 전체 목록 조회 결과 반환 메소드
	public List<MemberDTO> findAll(){
		List<MemberDTO> list = new ArrayList<>();
		
		String sql = "SELECT ID, NAME, EMAIL, AGE FROM MEMBER ORDER BY ID";
		
		//JDBC 실행 순서
		// 드라이버 로드 (환경에 따라 생략 가능)
		// Connection 객체  -> DBUtil 에서 작성
		// PreparedStatement 객체 생성
		// 쿼리문 실행 후 결과 받기
		// --> 추출 및 처리 작업
		// 자원 반납 ( 생략 가능. try-with-resources 구문 사용)
		try(Connection conn = DBUtil.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
				ResultSet rset = pstmt.executeQuery();){
			
			//조회된 결과를 추출하여 리스트에 추가
			// 조회 결과 유무 확인 : next()
			while (rset.next()) {
				// 컬럼 기준으로 데이터 추출 : getXXX(컬럼명)
				/*
				//id 컬럼 추출
				rset.getInt("id");
				//name 컬럼 추출
				rset.getString("name");
				//email 컬럼 추출
				rset.getString("email");
				//age 컬럼 추출
				rset.getInt("age");
				*/
				MemberDTO m = new MemberDTO(
						rset.getInt("id"),
						rset.getString("name"),
						rset.getString("email"),
						rset.getInt("age")
						);
				list.add(m);
						
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
		
		return list;
	}
	
	// 회원 추가
	// => 전달된 회원 정보를 member 테이블에 추가하는 메소드
	public void insert(MemberDTO member) {
		// 전달된 회원 정보 (이름, 이메일, 나이)
		// --> 회원 번호 (시퀀스)
		String sql = "INSERT INTO MEMBER(ID,NAME,EMAIL,AGE) "
				+ "VALUES (SEQ_MEMBER_ID.NEXTVAL, ?, ?, ?)";
		
		//Connection 객체 생성, PrepareStatement 객체 생성
		try(Connection conn = DBUtil.getConnection();
			PreparedStatement pstmt = conn.prepareStatement(sql);
		){
			pstmt.setString(1, member.getName());
		    
			pstmt.setString(2,member.getEmail());
			
			pstmt.setInt(3, member.getAge());
			
			int result =pstmt.executeUpdate();
			if(result > 0) {
				System.out.println("회원 추가 성공");
			}else {
				System.out.println("회원 추가 실패");
			}
		
		
		}catch(SQLException e) {
			e.printStackTrace();
		}
		//물음표 채우기
		
	}
	// 회원 삭제
	// => 전달된 회원 번호 기준으로 member 테이블에서 삭제하는 메소드
	public void delete(int id) {
		//member 테이블에서 회원 번호가 전달된 값(id)과 일치하는 행 삭제
		String sql = "DELETE FROM MEMBER WHERE ID = ?";
		
		//쿼리 실행
		try(Connection conn = DBUtil.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
			){
			pstmt.setInt(1,id);
			int result = pstmt.executeUpdate();
			if(result > 0) {
				System.out.println("회원 삭제 성공 : " + id);
			}else {
				System.out.println("회원 삭제 실패 : "+id);
			}
		
			
			
		}catch(SQLException e) {
			e.printStackTrace();
			
		}
	}
	//회원 정보 수정
	//=> 전달된 회원 정보 중 회원번호를 기준으로 
	// 이름 이메일 나이 컬럼 값을 변경
	public void update(MemberDTO member) {
		String sql  = "UPDATE MEMBER SET NAME = ?, EMAIL = ?, AGE = ? WHERE ID = ?";
		
		try(Connection conn = DBUtil.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
	){
			pstmt.setString(1, member.getName());
			pstmt.setString(2, member.getEmail());
			pstmt.setInt(3, member.getAge());
			pstmt.setInt(4, member.getId());
			
			int result = pstmt.executeUpdate();
			if(result > 0) {
				System.out.println("수정 완료:" + member.getId());
				
			}else {
				System.out.println("수정 실패:" + member.getId());	
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
		}
//	회원 정보 조회
	//member 테이블에서 전달받은 회원 번호(id)에 해당하는
	// 회원 정보 조회한 결과 반환
	public MemberDTO findById(int id) {
		MemberDTO member = null;
		
		String sql ="SELECT ID, NAME, EMAIL, AGE FROM MEMBER WHERE ID = ?";
		
		try(Connection conn= DBUtil.getConnection();
	   PreparedStatement pstmt = conn.prepareStatement(sql);
	   ){
			pstmt.setInt(1,id);
			ResultSet rset = pstmt.executeQuery();
			
			
			if(rset.next()) {
			member = new MemberDTO(
					rset.getInt("id"),
					rset.getString("name"),
					rset.getString("email"),
					rset.getInt("age")
					);
			}
		
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return member;
	}
}
