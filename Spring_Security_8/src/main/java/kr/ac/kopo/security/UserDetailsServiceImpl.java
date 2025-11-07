package kr.ac.kopo.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import kr.ac.kopo.bookshop.dao.MemberDao;
import kr.ac.kopo.bookshop.model.Member;


public class UserDetailsServiceImpl implements UserDetailsService {
	@Autowired
	MemberDao dao;
	
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		return dao.item(username);
	}

}
