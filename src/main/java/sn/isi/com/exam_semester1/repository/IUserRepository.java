package sn.isi.com.exam_semester1.repository;

import sn.isi.com.exam_semester1.entity.User;

import java.util.List;

public interface IUserRepository {
    public User findByUsername(String username);
    public void insert(User user);
    public void update(User user);
    public void delete(int id);
    public List<User> findAll();
}
