package com.yy.hiyo.linkmic.data.model;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.n;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiyo.linkmic.data.entity.c;
import com.yy.hiyo.linkmic.data.entity.d;
import com.yy.hiyo.linkmic.data.entity.e;
import com.yy.hiyo.linkmic.data.entity.g;
import com.yy.hiyo.linkmic.data.entity.h;
import com.yy.hiyo.linkmic.data.entity.i;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface a {
    void C(@NotNull com.yy.hiyo.linkmic.data.entity.a r1);

    @NotNull
    LiveData<Long> D();

    void b(@NotNull n r1);

    @NotNull
    LiveData<e> c();

    @NotNull
    LiveData<d> e();

    @NotNull
    LiveData<com.yy.hiyo.linkmic.data.entity.b> f();

    void i(@NotNull com.yy.hiyo.linkmic.data.entity.b r1);

    @NotNull
    List<Long> k();

    @NotNull
    LiveData<Long> l();

    void m(@NotNull UserInfoKS r1);

    void n(@NotNull d r1);

    void p(@NotNull h r1);

    void q(@NotNull c r1);

    @NotNull
    LiveData<Set<Long>> r();

    @NotNull
    LiveData<g> u();

    @NotNull
    LiveData<i> w();

    void x(long r1);

    @NotNull
    LiveData<i> y();

    @NotNull
    LiveData<com.yy.hiyo.linkmic.data.entity.a> z();
}
