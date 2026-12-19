package androidx.work.impl.model;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Dao
public interface t {
    @Query
    List<String> a(String r1);

    @Insert
    void b(s r1);
}
