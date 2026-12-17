package shb.wrd.finalprojshab.model.MyUserTable;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface MyUserQuery {
    // استخراج جميع المستعملين
    @Query("SELECT * FROM MyUser")
    LiveData<List<MyUser>> getAllUsers();

    // استخراج مستعمل حسب الرقم المميز keyid
    @Query("SELECT * FROM MyUser WHERE keyid = :userId LIMIT 1")
    LiveData<MyUser> getUserById(long userId);

    // استخراج مستعمل حسب مجموعة أرقام مميزة
    @Query("SELECT * FROM MyUser WHERE keyid IN (:userIds)")
    LiveData<List<MyUser>> loadAllByIds(long[] userIds);

    // هل المستعمل موجود حسب الايميل وكلمة السر
    @Query("SELECT * FROM MyUser WHERE email = :myEmail AND passw = :myPassw LIMIT 1")
    LiveData<MyUser> checkEmailPassw(String myEmail, String myPassw);

    // فحص هل الايميل موجود من قبل
    @Query("SELECT * FROM MyUser WHERE email = :myEmail LIMIT 1")
    LiveData<MyUser> checkEmail(String myEmail);

    // إضافة مستعمل أو مجموعة مستعملين
    @Insert
    void insertAll(MyUser... users);

    // إضافة مستعمل واحد
    @Insert
    void insert(MyUser myUser);

    // حذف مستعمل أو مجموعة مستعملين
    @Delete
    void delete(MyUser... users);

    // حذف حسب الرقم المميز id
    @Query("DELETE FROM MyUser WHERE keyid = :id")
    void deleteById(long id);

    // تعديل مستعمل أو قائمة مستعملين
    @Update
    void update(MyUser... values);
}
