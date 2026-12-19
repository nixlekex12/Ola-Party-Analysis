package com.yy.hiyo.tools.revenue.point;

import android.annotation.SuppressLint;
import com.huawei.hms.android.HwBuildEx;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.proto.r;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.matchpoint.ENotifyType;
import net.ihago.money.api.matchpoint.ERainType;
import net.ihago.money.api.matchpoint.Notify;
import net.ihago.money.api.matchpoint.RainNotify;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
final class PkPointNotify {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final Function1<PkLuckBag, Unit> c;

    @NotNull
    private final Function2<PkPointStatus, String, Unit> d;
    private boolean e;

    @NotNull
    private final j f;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ PkPointNotify a;

        public a(PkPointNotify r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ToastUtils.q(g.b, "Test 模拟 反超赛点福袋", 1);
            PkPointNotify.c(this.a).invoke(PkOvertake.INSTANCE, "https://o-id.ihago.net/ikxd/357a3146d4d09cd2998c66a90bac50d5/lihe3.png");
            PkPointNotify.b(this.a).invoke(new PkLuckBagSurpass(HwBuildEx.VersionCodes.CUR_DEVELOPMENT, new PkLuckBagVipUser("123", "https://p.ssl.qhimg.com/dmfd/400_300_/t0136a0e4de2ab9e89f.jpg", "test")));
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ PkPointNotify a;

        public b(PkPointNotify r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ToastUtils.q(g.b, "Test 模拟 保卫赛点福袋", 1);
            PkPointNotify.c(this.a).invoke(PkDefend.INSTANCE, "https://o-id.ihago.net/ikxd/357a3146d4d09cd2998c66a90bac50d5/lihe3.png");
            PkPointNotify.b(this.a).invoke(new PkLuckBagDefend(HwBuildEx.VersionCodes.CUR_DEVELOPMENT, new PkLuckBagVipUser("123", "https://p.ssl.qhimg.com/dmfd/400_300_/t0136a0e4de2ab9e89f.jpg", "test")));
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ PkPointNotify a;

        public c(PkPointNotify r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ToastUtils.q(g.b, "Test 模拟 战利品", 1);
            PkPointNotify.c(this.a).invoke(PkDefendEnd.INSTANCE, "https://o-id.ihago.net/ikxd/357a3146d4d09cd2998c66a90bac50d5/lihe3.png");
            PkPointNotify.b(this.a).invoke(new PkLuckBagSpoil(HwBuildEx.VersionCodes.CUR_DEVELOPMENT, new PkLuckBagVipUser("123", "https://p.ssl.qhimg.com/dmfd/400_300_/t0136a0e4de2ab9e89f.jpg", "test"), ERainType.RAIN_SPOIL.getValue()));
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ PkPointNotify a;
        final /* synthetic */ Notify b;

        public d(PkPointNotify r1, Notify r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Function1 r0 = PkPointNotify.b(this.a);
            PkLuckBag.a r1 = PkLuckBag.Companion;
            RainNotify r2 = this.b.rain_notify;
            Intrinsics.checkNotNullExpressionValue(r2, "rain_notify");
            r0.invoke(r1.a(r2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PkPointNotify(@NotNull String r2, @NotNull String r3, @NotNull Function1<? super PkLuckBag, Unit> r4, @NotNull Function2<? super PkPointStatus, ? super String, Unit> r5) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        Intrinsics.checkNotNullParameter(r3, "pkId");
        Intrinsics.checkNotNullParameter(r4, "luckBagListener");
        Intrinsics.checkNotNullParameter(r5, "statusListener");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.f = k.b(new PkPointNotify$service$2(this));
    }

    public static final /* synthetic */ String a(PkPointNotify r0) {
        return r0.a;
    }

    public static final /* synthetic */ Function1 b(PkPointNotify r0) {
        return r0.c;
    }

    public static final /* synthetic */ Function2 c(PkPointNotify r0) {
        return r0.d;
    }

    public static final /* synthetic */ boolean d(PkPointNotify r0) {
        return r0.e;
    }

    public static final /* synthetic */ void e(PkPointNotify r0, Notify r1) {
        r0.i(r1);
    }

    private final PkPointNotify$service$2.a f() {
        return (PkPointNotify$service$2.a) this.f.getValue();
    }

    @SuppressLint({"NoChineseForFile"})
    private final void g() {
        u.X(new a(this), 5000);
        u.X(new b(this), 25000);
        u.X(new c(this), 45000);
    }

    private final void i(Notify r8) {
        m.l("PkPoint.Model", "PkPointNotify onNotify " + r8 + ", pkId " + this.b + ", notify_type " + r8.notify_type + ", rain_type " + r8.rain_notify.rain_type + ", status " + r8.match_point_status + ", iconUrl " + r8.packet_icon_url, new Object[0]);
        Integer r0 = r8.notify_type;
        int r3 = ENotifyType.NOTIFY_RAIN.getValue();
        if (r0 != null) goto L6;
    L16:
        Integer r1 = r8.notify_type;
        int r2 = ENotifyType.NOTIFY_POINT_STATUS.getValue();
        if (r1 != null) goto L20;
        return;
    L20:
        if (r1.intValue() != r2) goto L26;
        Function2<PkPointStatus, String, Unit> r4 = this.d;
        PkPointStatus.a r5 = PkPointStatus.Companion;
        Integer r6 = r8.match_point_status;
        Intrinsics.checkNotNullExpressionValue(r6, "match_point_status");
        PkPointStatus r7 = r5.a(r6.intValue());
        String r9 = r8.packet_icon_url;
        Intrinsics.checkNotNullExpressionValue(r9, "packet_icon_url");
        r4.invoke(r7, r9);
        return;
    L26:
        return;
    L6:
        if (r0.intValue() != r3) goto L16;
        m.l("PkPoint.Model", "PkPointNotify onNotify rain, cid " + this.a + ", pkId " + this.b + ",rain_notify.room_id " + r8.rain_notify.room_id + ", rain_notify.pk_id " + r8.rain_notify.pk_id, new Object[0]);
        if (Intrinsics.c(r8.rain_notify.pk_id, this.b) == true) goto L10;
    L13:
        m.d("PkPoint.Model", "PkPointNotify onNotify pk id 或 cid 不匹配", new Object[0]);
        if (com.yy.base.utils.g.e() == false) goto L24;
        ToastUtils.q(g.b, "后台赛点福袋 pk id 或 cid 与客户端的不匹配", 1);
        return;
    L24:
        return;
    L10:
        if (Intrinsics.c(r8.rain_notify.room_id, this.a) == false) goto L13;
        Function2<PkPointStatus, String, Unit> r10 = this.d;
        PkPointStatus.a r11 = PkPointStatus.Companion;
        Integer r12 = r8.match_point_status;
        Intrinsics.checkNotNullExpressionValue(r12, "match_point_status");
        PkPointStatus r13 = r11.a(r12.intValue());
        String r14 = r8.packet_icon_url;
        Intrinsics.checkNotNullExpressionValue(r14, "packet_icon_url");
        r10.invoke(r13, r14);
        u.X(new d(this, r8), 100);
    }

    public final void h() {
        m.l("PkPoint.Model", "PkPointNotify onDestroy", new Object[0]);
        this.e = true;
        r.o().S(f());
    }

    public final void j() {
        m.l("PkPoint.Model", "PkPointNotify start PkPointNotify", new Object[0]);
        r.o().B(f());
        if (PkPointModule.i.a() == false) goto L6;
        g();
        return;
    }
}
