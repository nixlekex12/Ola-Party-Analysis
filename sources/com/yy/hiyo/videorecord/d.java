package com.yy.hiyo.videorecord;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface d {

    public interface a {
        void O0(@Nullable Bitmap r1, boolean r2);

        void Z();

        void e();

        void g();

        ViewGroup getBBSParent();

        void v();
    }

    public interface b {
        void a(long r1);
    }

    public interface c {
        void a(long r1);
    }

    /* JADX INFO: renamed from: com.yy.hiyo.videorecord.d$d, reason: collision with other inner class name */
    public interface InterfaceC2432d {
        void m(boolean r1);

        void p(boolean r1);
    }

    void a();

    int b();

    int c();

    void f(IPlayerStateUpdateListener r1);

    void h(b r1);

    void i(int r1);

    void j(int r1);

    void k(boolean r1);

    void l(int r1, boolean r2);

    void m(int r1, int r2);

    void n(int r1);

    void o(long r1);

    void p(int r1);

    void pause();

    boolean q();

    void r(float r1, float r2, float r3, float r4);

    void resume();

    void s();

    void t(c r1);

    void u(InterfaceC2432d r1);

    void w(boolean r1);

    void x();
}
