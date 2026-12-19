package com.yy.hiyo.channel.base.service;

import android.content.Context;
import com.yy.hiyo.channel.base.bean.TeamUpCardItemList;
import com.yy.hiyo.channel.base.bean.TeamUpGameData;
import com.yy.hiyo.channel.base.bean.TeamUpGameInfoBean;
import com.yy.hiyo.channel.base.bean.TeamUpRank;
import com.yy.hiyo.channel.base.bean.TeamUpSeatConfig;
import com.yy.hiyo.channel.base.bean.TeamUpUserConfig;
import com.yy.hiyo.channel.base.bean.c2;
import com.yy.webservice.event.JsEvent;
import java.util.List;
import java.util.Map;
import net.ihago.room.srv.teamupmatch.GameInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface m1 extends com.hgrouter.service.b {

    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TeamUpUserConfig a(m1 r0, boolean r1, com.yy.appbase.callback.b r2, int r3, Object r4) {
            if (r4 != null) goto L12;
            if ((r3 & 1) == 0) goto L7;
            r1 = false;
        L7:
            if ((r3 & 2) == 0) goto L10;
            r2 = null;
        L10:
            return r0.XH(r1, r2);
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getUserConfig");
        }
    }

    void Bc(@NotNull String r1, @NotNull String r2, @Nullable String r3);

    boolean Br(@NotNull String r1);

    boolean Cr(@NotNull String r1);

    void Cy(@Nullable String r1);

    @NotNull
    List<c2> Dq(@NotNull TeamUpGameInfoBean r1);

    @NotNull
    JsEvent[] F(@NotNull com.yy.framework.core.m r1);

    void F9(@Nullable String r1, @Nullable com.yy.appbase.callback.b<Boolean> r2);

    void Fg(@Nullable String r1, @Nullable com.yy.appbase.callback.b<Boolean> r2);

    void Fm(@NotNull String r1, @NotNull String r2);

    void K9(@NotNull String r1, @NotNull String r2);

    void WD(@NotNull String r1, @NotNull String r2);

    void WI(@Nullable String r1, @Nullable com.yy.appbase.callback.b<Boolean> r2);

    @NotNull
    TeamUpUserConfig XH(boolean r1, @Nullable com.yy.appbase.callback.b<TeamUpUserConfig> r2);

    void Xf(@Nullable String r1, @Nullable String r2, @Nullable com.yy.appbase.callback.b<Boolean> r3);

    void Ye(@NotNull String r1, int r2, @Nullable String r3, @Nullable com.yy.appbase.callback.b<Boolean> r4);

    void ZM();

    @NotNull
    TeamUpGameData a();

    void bm(@NotNull TeamUpRank r1);

    void cb(@NotNull String r1);

    void gy();

    void hK();

    void ho(@NotNull String r1, @NotNull TeamUpCardItemList r2);

    void iH(@Nullable Context r1);

    boolean jA(@NotNull String r1);

    @NotNull
    TeamUpRank jD(long r1, @NotNull String r3);

    @NotNull
    ITeamUpGameProfileService jc();

    void nI(@NotNull GameInfo r1, @Nullable com.yy.appbase.callback.b<List<String>> r2);

    @NotNull
    TeamUpSeatConfig nb(@NotNull String r1);

    void o3(@NotNull TeamUpSeatConfig r1);

    void p6(@NotNull String r1, long r2, boolean r4);

    void pv(@NotNull String r1, @NotNull String r2);

    void qg(long r1, @Nullable com.yy.appbase.callback.b<Boolean> r3);

    @Nullable
    Boolean qz(@Nullable String r1);

    void tA(@NotNull Map<String, ? extends Object> r1);

    @NotNull
    TeamUpCardItemList wq(@NotNull String r1);

    void xJ();

    @Nullable
    String yM(@Nullable String r1);

    void yj(@NotNull String r1, @NotNull String r2, @Nullable String r3);
}
