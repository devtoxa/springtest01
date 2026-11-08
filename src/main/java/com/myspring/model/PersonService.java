package com.myspring.model;

import java.util.List;

public interface PersonService {
	//추가
	public void insert(Person person);
	//전체보기
	public List<Person> list();
	//상세보기
	public List<Person> list(String field, String word);
	//수정
	public void update(Person person);
	
	//삭제
	public void delete(String id);
	
	//개수
	public int countAll();
	
	//개수 검색
	public int count(String field, String word);
	public Person view(String id);
	
}
