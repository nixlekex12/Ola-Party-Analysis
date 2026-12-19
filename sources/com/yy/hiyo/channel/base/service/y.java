package com.yy.hiyo.channel.base.service;

import androidx.annotation.Nullable;
import biz.UserInfo;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.FamilyGateInfo;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface y {

    public interface a {
        void a(long r1, String r3);

        void onError();
    }

    public interface b {
        void Hc(String r1, long r2);

        void aa(String r1, String r2);

        void e4(String r1, List<UserInfo> r2);

        void g5(String r1, ChannelDetailInfo r2);

        void g9(String r1, com.yy.hiyo.channel.base.bean.p r2, List<Integer> r3, List<Integer> r4, @Nullable ThemeItemBean r5);
    }

    public interface c {
        void a(String r1, int r2, String r3, Exception r4);

        void b(String r1, ChannelDetailInfo r2);
    }

    public interface d {
        void a(String r1, int r2, String r3, Exception r4);

        void b(String r1, ChannelInfo r2);
    }

    public interface e {
        void a(String r1, int r2, String r3, Exception r4);

        void onSuccess(String r1, String r2);
    }

    public interface f {
        void a(String r1, int r2, String r3, Exception r4);

        void b(String r1, com.yy.hiyo.channel.base.bean.p r2, @Nullable List<Integer> r3, @Nullable List<Integer> r4, @Nullable ThemeItemBean r5);
    }

    public interface g {
        void a(NotifyDataDefine.SetJoinMode r1);
    }

    public interface h {
        void a(String r1, int r2, String r3, Exception r4);

        void onSuccess(String r1);
    }

    public interface i {
        void a(String r1, int r2, String r3, Exception r4);

        void b(String r1, int r2, int r3);

        void f(String r1);
    }

    public interface j {
        void onError(int r1, String r2);

        void onSuccess();
    }

    public interface k {
        void a(String r1, int r2, String r3, Exception r4);

        void b(com.yy.hiyo.channel.base.service.j r1);
    }

    public interface l {
        void a(String r1, int r2, String r3, Exception r4);

        void b(com.yy.hiyo.channel.base.service.j r1);

        void c();

        void d();

        void e();

        void f(String r1);
    }

    public interface m {
        void a(String r1, int r2, String r3, Exception r4);

        void b(com.yy.hiyo.channel.base.service.j r1);

        void c(String r1);

        void d();

        void e();
    }

    public interface n {
        void onError(int r1, String r2);

        void onSuccess();
    }

    @Nullable
    com.yy.hiyo.channel.base.bean.o A0();

    void Bg(com.yy.hiyo.channel.base.bean.n r1, c r2);

    void C0(c r1, boolean r2);

    void D0(g r1);

    void D2(String r1, Object r2);

    void D5(String r1, h r2);

    @Nullable
    Object Df();

    void E0(int r1, String r2, int r3, l r4);

    String F0();

    <T> T G0(String r1, T r2);

    void H5(e r1);

    void L0(String r1, m r2);

    void M0(Object r1);

    void N1(g r1);

    boolean Nd();

    void O0(String r1, @Nullable com.yy.base.callback.a<Boolean> r2);

    void T3(boolean r1);

    void Te(boolean r1);

    void U3(b r1);

    @Deprecated
    ChannelDetailInfo U5(c r1);

    void V0(int r1, l r2);

    void V5(int r1, int r2, @NotNull l r3);

    void Vf(d r1);

    void Xc(int r1, l r2);

    void Y3(String r1, boolean r2, l r3);

    @Nullable
    ChannelDetailInfo a1();

    void b8(int r1, int r2, boolean r3, @Nullable i r4);

    void bb(String r1, j r2);

    void c5(b r1);

    <T> T d2(String r1, T r2);

    void df(ArrayList<String> r1, l r2);

    void ec(String r1, l r2);

    void ed(j r1);

    void f(FamilyGateInfo r1, k r2);

    void fb(c r1);

    void g9(boolean r1);

    void h1(int r1, l r2);

    void h8(int r1, l r2);

    void k2(boolean r1, l r2);

    void k4(String r1, l r2);

    void k8(boolean r1, l r2);

    void lf(int r1, l r2);

    void o8(boolean r1, com.yy.appbase.callback.b<Boolean> r2);

    void od(String r1, h r2);

    void q8(f r1);

    void qa(d r1);

    void s2(int r1, int r2, int r3, @NotNull l r4);

    void t7(boolean r1, n r2);

    void ta(a r1);

    void v3(@Nullable com.yy.base.callback.a<Boolean> r1);

    void xa(String r1, Object r2);

    boolean z0();

    void zb(c r1);
}
