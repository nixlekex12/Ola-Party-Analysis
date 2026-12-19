package androidx.work.impl.model;

import androidx.annotation.NonNull;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Dao
public interface k {
    @Insert
    void a(j r1);

    @NonNull
    @Query
    List<String> b(@NonNull String r1);
}
