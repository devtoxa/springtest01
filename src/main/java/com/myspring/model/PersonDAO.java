package com.myspring.model;

import java.util.HashMap;
import java.util.List;

public interface PersonDAO {
	//추가
	public void dao_insert(String mid, Person person);
	//전체보기(검색아님)
	public List<Person> dao_list(String mid);
	//전체보기(검색)
	public List<Person> dao_list(String mid, HashMap<String, String> hm );
	//상세보기
	public Person dao_view(String mid, String id);
	//수정
	public Person dao_update(String mid, String id);
	//삭제
	public void dao_update(String mid, Person person);
	//개수(검색아님)
	public int dao_countAll(String mid);
	//개수(검색)
	public int dao_count(String mid, HashMap<String, String> hm );
	public void dao_delete(String string, String id);
}
