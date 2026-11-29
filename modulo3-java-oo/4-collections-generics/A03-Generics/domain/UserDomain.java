package domain;

import dao.UserDAO;

import java.util.Objects;

public class UserDomain implements GenericDomain<Integer> {
    private Integer id;
    private int age;
    private String name;

    public UserDomain() {
    }

    public UserDomain(Integer id, String name, int age) {
        this.id = id;
        this.age = age;
        this.name = name;
    }

    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    @Override
    public Integer getId() {
        return this.id;
    }
    @Override
    public void setId(Integer id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        UserDomain that = (UserDomain) o;
        return age == that.age && Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), age, name);
    }

    @Override
    public String toString() {
        return "UserDomain{" +
                "id=" + this.getId() +
                "age=" + age +
                ", name='" + name + '\'' +
                '}';
    }


}
