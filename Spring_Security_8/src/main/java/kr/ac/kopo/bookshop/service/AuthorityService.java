package kr.ac.kopo.bookshop.service;

import java.util.List;

import kr.ac.kopo.bookshop.model.Authority;

public interface AuthorityService {
	List<Authority> list();
	
	void add(Authority item);

	Authority item(String authority);

	void update(Authority item);

	void delete(String authority);

	List<Authority> list(String id);

	void add_member(Authority item);

	void delete_member(Authority item);


}
