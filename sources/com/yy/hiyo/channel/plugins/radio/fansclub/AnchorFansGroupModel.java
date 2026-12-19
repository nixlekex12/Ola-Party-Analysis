package com.yy.hiyo.channel.plugins.radio.fansclub;

import androidx.lifecycle.t;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.fansgroup.FansBadgeBean;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.fans_club.LvConfigRsp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class AnchorFansGroupModel {

    @NotNull
    public static final a h = null;

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final t<com.yy.hiyo.channel.base.bean.fansgroup.a> b;

    @NotNull
    private final t<FansBadgeBean> c;

    @NotNull
    private final t<List<FansBadgeBean>> d;

    @NotNull
    private final t<com.yy.hiyo.channel.base.bean.fansgroup.c> e;

    @NotNull
    private final t<LvConfigRsp.JoinCondition> f;

    @NotNull
    private final t<Boolean> g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        h = new a(null);
    }

    public AnchorFansGroupModel() {
        this.a = kotlin.k.a(LazyThreadSafetyMode.NONE, AnchorFansGroupModel$fansService$2.INSTANCE);
        this.b = new t();
        this.c = new t();
        this.d = new t();
        this.e = new t();
        this.f = new t();
        this.g = new t();
    }

    private final com.yy.hiyo.channel.anchorfansclub.b d() {
        return (com.yy.hiyo.channel.anchorfansclub.b) this.a.getValue();
    }

    @NotNull
    public final t<com.yy.hiyo.channel.base.bean.fansgroup.a> a() {
        return this.b;
    }

    @NotNull
    public final t<FansBadgeBean> b() {
        return this.c;
    }

    @NotNull
    public final t<com.yy.hiyo.channel.base.bean.fansgroup.c> c() {
        return this.e;
    }

    @NotNull
    public final t<Boolean> e() {
        return this.g;
    }

    @NotNull
    public final t<LvConfigRsp.JoinCondition> f() {
        return this.f;
    }

    @NotNull
    public final t<List<FansBadgeBean>> g() {
        return this.d;
    }

    public final void h() {
        d().Ak();
    }

    public final void i(long r3) {
        this.b.q(null);
        d().eH(r3, new AnchorFansGroupModel$requestAnchorFansClubInfo$1(this));
    }

    public final void j() {
        d().ip(com.yy.appbase.account.b.n(), new AnchorFansGroupModel$requestCurrentFansBadgeInfo$1(this));
    }

    public final void k(long r3) {
        d().Gn(r3, new AnchorFansGroupModel$requestFansInfo$1(this));
    }

    public final void l() {
        d().bk(new AnchorFansGroupModel$requestJoinCondition$1(this));
    }

    public final void m() {
        d().PJ(new AnchorFansGroupModel$requestMyFansBadgeList$1(this));
    }

    public final void n(long r6, int r8) {
        List<FansBadgeBean> r0 = this.d.f();
        if (r0 == null) goto L10;
        Iterator<T> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        FansBadgeBean r2 = (FansBadgeBean) r1.next();
        if (r2.a() != r6) goto L6;
        r2.f(r8);
        t<List<FansBadgeBean>> r3 = this.d;
        r3.q(r3.f());
    L10:
        FansBadgeBean r4 = this.c.f();
        boolean r5 = false;
        if (r4 != null) goto L13;
    L15:
        if (r5 == false) goto L27;
        FansBadgeBean r7 = this.c.f();
        if (r7 == null) goto L20;
        r7.f(r8);
    L20:
        t<FansBadgeBean> r9 = this.c;
        r9.q(r9.f());
        return;
    L27:
        return;
    L13:
        if (r4.a() != r6) goto L15;
        r5 = true;
        goto L15
    }

    public final void o(@Nullable final FansBadgeBean r6) {
        FansBadgeBean r0 = this.c.f();
        FansBadgeBean.Type r1 = null;
        if (r0 == null) goto L5;
        Long r2 = Long.valueOf(r0.a());
    L6:
        if (r6 == null) goto L8;
        Long r3 = Long.valueOf(r6.a());
    L10:
        if (Intrinsics.c(r2, r3) == false) goto L20;
        FansBadgeBean r4 = this.c.f();
        if (r4 == null) goto L14;
        FansBadgeBean.Type r5 = r4.d();
    L15:
        if (r6 == null) goto L17;
        r1 = r6.d();
    L17:
        if (r5 != r1) goto L20;
        m.l("FansClubGroupModel", "wearFansBadge repeat", new Object[0]);
        return;
    L14:
        r5 = null;
    L20:
        com.yy.hiyo.channel.anchorfansclub.b r7 = d();
        if (r6 == null) goto L23;
        long r8 = r6.a();
    L24:
        if (r6 == null) goto L27;
        FansBadgeBean.Type r9 = r6.d();
        if (r9 == null) goto L27;
    L28:
        r7.Vj(r8, r9, new AnchorFansGroupModel$wearFansBadge$1(this, r6));
        return;
    L27:
        r9 = FansBadgeBean.Type.OLD_BADGE;
        goto L28
    L23:
        r8 = 0;
        goto L24
    L8:
        r3 = null;
        goto L10
    L5:
        r2 = null;
        goto L6
    }
}
