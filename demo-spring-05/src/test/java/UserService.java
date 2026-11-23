/**
 * @author lwy
 * @date 2026/11/17 17:00
 **/
public class UserService {
    private UserDao userDao;

    private String uId;


    public void sayHello() {
        System.out.println("Hello, World!");
    }

    public void queryUserName() {
        System.out.println(userDao.queryUserName("10001"));
    }
}
