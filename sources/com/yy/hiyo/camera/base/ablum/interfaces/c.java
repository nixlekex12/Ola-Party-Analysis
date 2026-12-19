package com.yy.hiyo.camera.base.ablum.interfaces;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import com.yy.hiyo.camera.base.ablum.models.Medium;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Dao
public interface c {
    @Query
    void a(@NotNull String r1);

    @Query
    void b(@NotNull String r1, @NotNull String r2, @NotNull String r3, @NotNull String r4);

    @Query
    @NotNull
    List<Medium> c();

    @Query
    boolean d(@NotNull String r1);

    @Insert
    void e(@NotNull Medium r1);

    @Query
    @NotNull
    List<Medium> f(@NotNull String r1);

    @Delete
    void g(@NotNull Medium... r1);

    @Query
    @NotNull
    List<String> h();

    @Query
    @NotNull
    List<Medium> i();

    @Query
    void j(@NotNull String r1, boolean r2);

    @Query
    void k(@NotNull String r1, long r2, @NotNull String r4);

    @Query
    void l(@NotNull String r1, long r2);
}
