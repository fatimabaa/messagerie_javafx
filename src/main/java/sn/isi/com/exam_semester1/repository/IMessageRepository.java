package sn.isi.com.exam_semester1.repository;

import sn.isi.com.exam_semester1.entity.Message;
import sn.isi.com.exam_semester1.entity.User;



public interface IMessageRepository {
    public void insert(Message message);
    public void update(Message message);
    public void delete(int id);

}
