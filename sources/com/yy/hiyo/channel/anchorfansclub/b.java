package com.yy.hiyo.channel.anchorfansclub;

import com.yy.hiyo.channel.base.bean.fansgroup.FansBadgeBean;
import com.yy.hiyo.channel.base.bean.fansgroup.c;
import com.yy.hiyo.channel.base.bean.fansgroup.d;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.ihago.money.api.fans_club.LvConfigRsp;
import net.ihago.money.api.fans_club.UCenterRsp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface b extends com.hgrouter.service.b {
    void Ak();

    void C6(long r1, @NotNull Function1<? super Long, Unit> r3);

    @Nullable
    d Do(int r1);

    void Gn(long r1, @NotNull Function1<? super c, Unit> r3);

    void I5(@NotNull String r1, int r2, boolean r3);

    void PJ(@NotNull Function1<? super List<FansBadgeBean>, Unit> r1);

    void Vj(long r1, @NotNull FansBadgeBean.Type r3, @NotNull Function1<? super Boolean, Unit> r4);

    void Vs();

    void Zf(@Nullable com.yy.appbase.callback.b<UCenterRsp> r1);

    void Zm(boolean r1);

    @NotNull
    FansClubServiceData a();

    void bk(@NotNull Function1<? super LvConfigRsp.JoinCondition, Unit> r1);

    void eH(long r1, @NotNull Function1<? super com.yy.hiyo.channel.base.bean.fansgroup.a, Unit> r3);

    void ip(long r1, @NotNull Function1<? super FansBadgeBean, Unit> r3);

    void is(@NotNull Function1<? super Boolean, Unit> r1);

    boolean ko();

    void mt(long r1);

    void no();

    @Nullable
    com.yy.hiyo.channel.base.bean.fansgroup.b so(int r1);

    void yq(long r1);

    boolean ys();
}
