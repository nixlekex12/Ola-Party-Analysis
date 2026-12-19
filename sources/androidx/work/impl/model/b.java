package androidx.work.impl.model;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Dao
public interface b {
    @Insert
    void a(a r1);

    @Query
    List<String> b(String r1);

    @Query
    boolean c(String r1);

    @Query
    boolean d(String r1);
}
