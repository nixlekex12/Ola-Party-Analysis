package androidx.work.impl.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

/* JADX INFO: loaded from: classes.dex */
@Dao
public interface e {
    @Insert
    void a(@NonNull d r1);

    @Nullable
    @Query
    Long b(@NonNull String r1);
}
