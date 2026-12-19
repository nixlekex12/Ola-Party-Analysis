package com.yy.hiyo.channel.base.service;

import com.yy.hiyo.channel.base.bean.TeamUpInfoBean;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.List;
import net.ihago.channel.srv.amongus.SeatReportType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface p1 {
    void A8(@NotNull String r1, @NotNull SeatReportType r2, long r3, int r5, @NotNull String r6, long r7, @Nullable com.yy.appbase.callback.b<Boolean> r9);

    @NotNull
    String G1();

    @NotNull
    String Mc(@NotNull String r1);

    boolean Pc();

    @NotNull
    String T2();

    @NotNull
    String Tb();

    boolean Wc();

    @NotNull
    o1 Wd();

    boolean X();

    boolean X8();

    @NotNull
    List<String> b1();

    void c1(@NotNull TeamUpInfoBean r1);

    boolean c4();

    @NotNull
    String d3();

    void gc(long r1);

    void j6(boolean r1);

    @Nullable
    GameInfo l();

    void m3();

    void nd();

    boolean u9();

    void x3();
}
