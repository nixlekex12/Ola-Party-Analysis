package com.yy.appbase.kvomodule.module;

import android.util.Pair;
import android.view.View;
import androidx.lifecycle.t;
import com.yy.appbase.kvomodule.d;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface ImModule extends d {

    @Retention(RetentionPolicy.SOURCE)
    public @interface SessionUIType {
    }

    public interface a {
        void a();
    }

    void A(String r1);

    void C(com.yy.appbase.kvomodule.callback.a r1, boolean r2);

    int E();

    void F();

    void H(a r1);

    void J(boolean r1);

    boolean K();

    void L(Object r1, View r2, int r3, int r4);

    com.yy.appbase.kvomodule.module.a M(int r1);

    void Q(List<Object> r1);

    boolean R();

    void V(long r1);

    boolean Z();

    void a();

    t<List<?>> a0();

    void b();

    int b0();

    void d0(Object r1);

    List<Long> e0(int r1);

    t<List<?>> f0();

    void i0(List<String> r1);

    void k(String r1);

    Pair<Integer, Integer> l(String r1);

    void m(Object r1);

    void m0(a r1);

    void onHide();

    void onShow();

    void q0(Object r1);

    int t();

    void t0(Object r1, View r2, int r3, int r4);

    t<List<?>> u();

    void u0(boolean r1);

    void w(String r1);
}
