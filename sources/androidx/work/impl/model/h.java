package androidx.work.impl.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Dao
public interface h {
    @Insert
    void a(@NonNull g r1);

    @Nullable
    @Query
    g b(@NonNull String r1);

    @NonNull
    @Query
    List<String> c();

    @Query
    void d(@NonNull String r1);
}
