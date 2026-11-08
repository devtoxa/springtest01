package com.myspring.model;

import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PersonServiceImpl implements PersonService {

	@Autowired
	private PersonDAO dao;

	@Override
	public void insert(Person person) {
		dao.dao_insert("personInsert", person);
	}

	@Override
	public List<Person> list() {

		return dao.dao_list("personList");
	}

	@Override
	public List<Person> list(String field, String word) {
		// TODO Auto-generated method stub
		HashMap<String,String> hm = new HashMap<String,String>();
		hm.put("field", field);
		hm.put("word", word);
		return dao.dao_list("personSearch", hm);
	}

	@Override
	public void update(Person person) {
		dao.dao_update("personUpdate", person);

	}

	@Override
	public void delete(String id) {
		dao.dao_delete("personDelete", id);

	}

	@Override
	public int countAll() {
		// TODO Auto-generated method stub
		return dao.dao_countAll("personCount");
	}

	@Override
	public int count(String field, String word) {
		HashMap<String,String> hm = new HashMap<String,String>();
		hm.put("field", field);
		hm.put("word", word);
		return dao.dao_count("searchCount", hm);
	}

	@Override
	public Person view(String id) {
		return dao.dao_view("personView", id);
	}

}
