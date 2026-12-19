package androidx.work.impl.model;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

/* JADX INFO: loaded from: classes.dex */
@Dao
@RestrictTo
public interface n {
    @Query
    void d(@NonNull String r1);

    @Query
    void e();

    @Insert
    void f(@NonNull m r1);
}
