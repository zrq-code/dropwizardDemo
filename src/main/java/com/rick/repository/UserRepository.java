package com.rick.repository;

import com.rick.constant.ResponseCode;
import com.rick.entity.User;
import com.rick.exception.BizException;
import io.dropwizard.hibernate.AbstractDAO;
import org.hibernate.SessionFactory;

import javax.inject.Inject;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import java.util.List;
import java.util.Optional;

public class UserRepository extends AbstractDAO<User> {

    @Inject
    public UserRepository(SessionFactory sessionFactory) {
        super(sessionFactory);
    }

    // 根据 ID 查询
    public Optional<User> findById(Long id) {
        return Optional.ofNullable(get(id));
    }

    // 保存/更新用户
    public User save(User user) {
        return persist(user);
    }

    // 删除用户
    public void delete(Long id) {
        currentSession().remove(findById(id).orElseThrow(() -> new BizException(ResponseCode.USER_NOT_FOUND)));
    }

    public User update(User user) {
        return (User) currentSession().merge(user);
    }

    // 条件查询（用户名）
    public Optional<User> findByUsername(String username) {
        CriteriaBuilder cb = currentSession().getCriteriaBuilder();
        CriteriaQuery<User> cq = cb.createQuery(User.class);
        Root<User> root = cq.from(User.class);

        cq.select(root).where(cb.equal(root.get("username"), username));

        return currentSession()
                .createQuery(cq)
                .uniqueResultOptional();
    }

    // 分页查询
    public List<User> findAll(int page, int size) {
        // 1. 获取 Criteria 构建器和查询对象
        CriteriaBuilder cb = currentSession().getCriteriaBuilder();
        CriteriaQuery<User> cq = cb.createQuery(User.class);
        Root<User> root = cq.from(User.class);

        // 2. 构建查询：SELECT u FROM User u ORDER BY u.createTime DESC
        cq.select(root)
                .orderBy(cb.desc(root.get("createTime"))); // 按 createTime 降序

        // 3. 执行分页查询
        return currentSession()
                .createQuery(cq)
                .setFirstResult((page - 1) * size) // 起始偏移量（从0开始）
                .setMaxResults(size)               // 每页大小
                .getResultList();
    }
}
