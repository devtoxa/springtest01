package com.myspring.model;

import java.util.HashMap;
import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;



@Repository
public class PersonDAOImpl implements PersonDAO {
	@Autowired
	private SqlSession sqlMapper;
	@Override
	public void dao_insert(String mid, Person person) {
		sqlMapper.insert(mid,person);//person insert
	}

	@Override
	public List<Person> dao_list(String mid) {
		// TODO Auto-generated method stub
		return sqlMapper.selectList(mid);
	}

	@Override
	public List<Person> dao_list(String mid, HashMap<String, String> hm) {
		// TODO Auto-generated method stub
		return sqlMapper.selectList(mid, hm);
	}

	@Override
	public Person dao_view(String mid, String id) {
		return sqlMapper.selectOne(mid, id);
	}

	@Override
	public void dao_update(String mid, Person person) {
		sqlMapper.update(mid,person);
	}

	@Override
	public int dao_countAll(String mid) {
		return sqlMapper.selectOne(mid);
	}

	@Override
	public int dao_count(String mid, HashMap<String, String> hm) {
		return sqlMapper.selectOne(mid, hm);
	}

	@Override
	public void dao_delete(String mid, String id) {
		sqlMapper.delete(mid, id);
		
	}

	@Override
	public Person dao_update(String mid, String id) {
		// TODO Auto-generated method stub
		return null;
	}

}
