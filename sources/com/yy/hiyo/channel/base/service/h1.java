package com.yy.hiyo.channel.base.service;

import com.yy.hiyo.channel.base.bean.LocalSeatPatternBean;
import com.yy.hiyo.channel.base.bean.SeatData;
import com.yy.hiyo.channel.base.bean.w1;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface h1 {

    public static final class a {
        public static boolean a(@NotNull h1 r0, int r1) {
            if (r1 == 1) goto L7;
            return false;
        L7:
            return true;
        }

        public static boolean b(@NotNull h1 r2) {
            return r2.Fa(com.yy.appbase.account.b.n());
        }

        public static boolean c(@NotNull h1 r2) {
            return com.yy.hiyo.channel.base.e0.b(r2.H(com.yy.appbase.account.b.n()));
        }
    }

    @NotNull
    List<com.yy.hiyo.channel.base.bean.m1> Af();

    void B4(int r1, @Nullable com.yy.base.callback.a<Boolean> r2);

    @NotNull
    List<com.yy.hiyo.channel.base.bean.m1> E();

    int Eb(long r1);

    @NotNull
    List<Long> Ee();

    void F2(boolean r1, int r2, @Nullable z0 r3);

    void F7(@NotNull d r1);

    boolean Fa(long r1);

    long H(long r1);

    boolean I2();

    boolean M4(long r1);

    void N2(int r1, @Nullable com.yy.base.callback.a<Boolean> r2);

    void Q6(@NotNull j1 r1);

    boolean Qe();

    void Sb(int r1);

    boolean T9();

    void U1(@NotNull List<? extends com.yy.hiyo.channel.base.bean.m1> r1);

    boolean W8();

    boolean X1(long r1);

    void Yb(@Nullable com.yy.base.callback.a<Boolean> r1);

    @NotNull
    List<LocalSeatPatternBean> Z0();

    void Z1(int r1, long r2, @Nullable z0 r4);

    @NotNull
    List<Long> d6();

    boolean dc();

    boolean ea();

    boolean eg();

    void f2(long r1, @Nullable z0 r3);

    @NotNull
    SeatData g6();

    boolean mg(int r1);

    void o2(@Nullable j1 r1);

    void pg(boolean r1);

    void q5(@NotNull String r1, boolean r2, @Nullable com.yy.base.callback.a<Integer> r3);

    int qf();

    @NotNull
    List<com.yy.hiyo.channel.base.bean.m1> rb();

    void tc(int r1, @Nullable com.yy.base.callback.a<Boolean> r2);

    void te();

    boolean u(int r1);

    boolean w5(long r1);

    void w6();

    void z(@Nullable List<? extends com.yy.hiyo.channel.base.bean.m1> r1, boolean r2);

    void zc(int r1, @Nullable com.yy.base.callback.a<w1> r2);
}
