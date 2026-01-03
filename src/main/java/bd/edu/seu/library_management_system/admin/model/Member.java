package bd.edu.seu.library_management_system.admin.model;

import bd.edu.seu.library_management_system.user.model.BorrowedBook;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
public class Member{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String email;
    private String mobileNumber;
    private String address;
    private String photo;

    @OneToMany(mappedBy = "member")
    private List<BorrowedBook> borrows;


    public Member() {
    }

    public Member(int id, String name, String email, String mobileNumber, String address) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.mobileNumber = mobileNumber;
        this.address = address;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    @Transient
    public String getPhotoPath() {
        if (this.id == 0 || this.photo == null || this.photo.trim().isEmpty()) {
            return "/Images/pic3.jpg";
        }
        return "/member-photos/" + this.id + "/" + this.photo;
    }

    public List<BorrowedBook> getBorrows() {
        return borrows;
    }

    public void setBorrows(List<BorrowedBook> borrows) {
        this.borrows = borrows;
    }
}
