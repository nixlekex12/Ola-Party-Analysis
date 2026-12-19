package com.yy.hiyo.camera.base.ablum.interfaces;

import androidx.room.Dao;
import androidx.room.Query;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Dao
public interface a {
    @Query
    void a(@NotNull String r1);

    @Query
    void b(@NotNull String r1, @NotNull String r2, int r3, long r4, long r6, long r8, int r10);

    @Query
    @NotNull
    List<com.yy.hiyo.camera.base.ablum.models.a> getAll();
}
