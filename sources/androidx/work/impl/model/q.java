package androidx.work.impl.model;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.work.WorkInfo;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Dao
@SuppressLint({"UnknownNullness"})
public interface q {
    @Query
    int a(WorkInfo.State r1, String... r2);

    @Insert
    void b(p r1);

    @Query
    List<String> c(@NonNull String r1);

    @Query
    void d(String r1);

    @Query
    WorkInfo.State e(String r1);

    @Query
    List<String> f(@NonNull String r1);

    @Query
    List<androidx.work.d> g(String r1);

    @Query
    List<p> h(int r1);

    @Query
    boolean i();

    @Query
    int j(String r1);

    @Query
    void k(String r1, long r2);

    @Query
    List<p> l(long r1);

    @Query
    List<p> m();

    @Query
    p n(String r1);

    @Query
    int o();

    @Query
    int p(@NonNull String r1, long r2);

    @Query
    List<p.b> q(String r1);

    @Query
    List<p> r(int r1);

    @Query
    void s(String r1, androidx.work.d r2);

    @Query
    List<p> t();

    @Query
    int u(String r1);
}
