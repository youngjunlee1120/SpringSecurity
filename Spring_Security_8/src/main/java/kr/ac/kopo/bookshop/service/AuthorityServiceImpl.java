package kr.ac.kopo.bookshop.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import kr.ac.kopo.bookshop.dao.AuthorityDao;
import kr.ac.kopo.bookshop.model.Authority;

@Service
public class AuthorityServiceImpl implements AuthorityService {
	@Autowired
	AuthorityDao dao;
	
	
	@Override
	public List<Authority> list() {
		return dao.list();
	}

	@Override
	public void add(Authority item) {
		dao.add(item);
	}

	@Override
	public Authority item(String authority) {
		
		return dao.item(authority);
	}

	@Override
	public void update(Authority item) {
		dao.update(item);
	}

	@Override
	public void delete(String authority) {
		dao.delete(authority);
	}

	@Override
	public List<Authority> list(String id) {
		return dao.list(id);
	}

	@Override
	public void add_member(Authority item) {
		dao.add_member(item);
		
	}

	@Override
	public void delete_member(Authority item) {
		dao.delete_member(item);
		
	}

}
