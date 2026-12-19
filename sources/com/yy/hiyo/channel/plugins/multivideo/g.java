package com.yy.hiyo.channel.plugins.multivideo;

import android.os.Build;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.hiyo.channel.base.service.z0;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.GetVideoShowConfigReq;
import net.ihago.channel.srv.mgr.GetVideoShowConfigRes;
import net.ihago.channel.srv.mgr.LockAllSeatReq;
import net.ihago.channel.srv.mgr.LockAllSeatRes;
import net.ihago.channel.srv.mgr.ReportKTVStatusReq;
import net.ihago.channel.srv.mgr.ReportKTVStatusRes;
import net.ihago.channel.srv.mgr.SetVideoReq;
import net.ihago.channel.srv.mgr.SetVideoRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class g {

    @NotNull
    public static final a c = null;

    @NotNull
    private static final List<String> d = null;

    @NotNull
    private static final List<String> e = null;

    @Nullable
    private final String a;

    @Nullable
    private y b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b extends com.yy.hiyo.proto.callback.d<GetVideoShowConfigRes> {
        final /* synthetic */ g d;
        final /* synthetic */ com.yy.appbase.callback.b<y> f;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ com.yy.appbase.callback.b a;
            final /* synthetic */ int b;
            final /* synthetic */ String c;

            public a(com.yy.appbase.callback.b r1, int r2, String r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.yy.appbase.callback.b r0 = this.a;
                if (r0 == null) goto L6;
                r0.W8(this.b, this.c, new Object[0]);
                return;
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.multivideo.g$b$b, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC1600b implements Runnable {
            final /* synthetic */ com.yy.appbase.callback.b a;

            public RunnableC1600b(com.yy.appbase.callback.b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.yy.appbase.callback.b r0 = this.a;
                if (r0 == null) goto L6;
                r0.W8(-1, "", new Object[0]);
                return;
            }
        }

        b(g r1, com.yy.appbase.callback.b<y> r2) {
            this.d = r1;
            this.f = r2;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, @Nullable String r5, int r6) {
            com.yy.base.logger.m.d("MultiVideoModel", "getRadioConfig error code:" + r6, new Object[0]);
            com.yy.base.taskexecutor.u.X(new a(this.f, r6, r5), 0);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            com.yy.base.logger.m.d("MultiVideoModel", "getRadioConfig timeout", new Object[0]);
            com.yy.base.taskexecutor.u.X(new RunnableC1600b(this.f), 0);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetVideoShowConfigRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetVideoShowConfigRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.l(r3, r4, r6);
            com.yy.base.logger.m.l("MultiVideoModel", "getMultivideoKtvConfig code:" + r4 + ", msg: " + r6, new Object[0]);
            g r5 = this.d;
            Boolean r7 = r3.enable_multivideo_ktv;
            Intrinsics.checkNotNullExpressionValue(r7, "message.enable_multivideo_ktv");
            g.b(r5, new y(r7.booleanValue()));
            StringBuilder r8 = new StringBuilder();
            r8.append("getMultivideoKtvConfig bean:");
            y r9 = g.a(this.d);
            if (r9 == null) goto L5;
            Boolean r10 = Boolean.valueOf(r9.e());
        L6:
            r8.append(r10);
            com.yy.base.logger.m.l("MultiVideoModel", r8.toString(), new Object[0]);
            com.yy.appbase.callback.b<y> r11 = this.f;
            if (r11 == null) goto L10;
            r11.O1(g.a(this.d), new Object[0]);
            return;
        L10:
            return;
        L5:
            r10 = null;
            goto L6
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.d<LockAllSeatRes> {
        c() {
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @Nullable String r3, int r4) {
            com.yy.base.logger.m.d("MultiVideoModel", "lockSeat error code: " + r4, new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.logger.m.d("MultiVideoModel", "lockSeat timeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(LockAllSeatRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull LockAllSeatRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.l(r2, r3, r5);
            com.yy.base.logger.m.l("MultiVideoModel", "lockSeat code: " + r3, new Object[0]);
        }
    }

    public static final class d extends com.yy.hiyo.proto.callback.d<SetVideoRes> {
        final /* synthetic */ z0 d;

        d(z0 r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, @Nullable String r4, int r5) {
            com.yy.base.logger.m.d("MultiVideoModel", "setVideo error code: " + r5 + ", msg: " + r4, new Object[0]);
            z0 r6 = this.d;
            if (r6 == null) goto L5;
            r6.R(r5);
        L5:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.logger.m.d("MultiVideoModel", "setVideo timeout", new Object[0]);
            z0 r0 = this.d;
            if (r0 == null) goto L5;
            r0.R(-1);
        L5:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(SetVideoRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull SetVideoRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.l(r2, r3, r5);
            com.yy.base.logger.m.l("MultiVideoModel", "setVideo code: " + r3, new Object[0]);
            z0 r4 = this.d;
            if (r4 == null) goto L6;
            r4.onSuccess();
            return;
        }
    }

    public static final class e extends com.yy.hiyo.proto.callback.d<ReportKTVStatusRes> {
        e() {
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @Nullable String r3, int r4) {
            com.yy.base.logger.m.d("MultiVideoModel", "switchKtv error code:" + r4, new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.logger.m.d("MultiVideoModel", "switchKtv timeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(ReportKTVStatusRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull ReportKTVStatusRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.l(r2, r3, r5);
            com.yy.base.logger.m.l("MultiVideoModel", "switchKtv code:" + r3, new Object[0]);
        }
    }

    static {
        c = new a(null);
        d = r.p(new String[]{"a1601", "redmi 6a", "cph1609", "vivo 1714", "vivo 1601", "vivo 1610", "sm-j610f", "redmi 5a", "redmi 4a", "sm-j415f", "sm-j250f", "vivo 1606", "vivo 1724", "sm-g532g", "sm-j400f", "a37f", "a37fw", "sm-j200g", "sm-j210f", "redmi 6", "vivo 1802", "vivo 1803", "vivo 1808", "vivo 1812", "vivo 1814", "vivo 1820", "vivo 1904", "vivo 1908", "OPPO CPH1923", "LAVA Z81"});
        e = r.p(new String[]{"MSM6150", "MSM8953", "MSM8940", "MSM8937", "EXYNOS9610", "EXYNOS7885", "EXYNOS7904", "EXYNOS7884", "EXYNOS7870", "EXYNOS7580", "MT6771", "MT6771T", "MT6768", "MT6763T", "MT6757", "MT6795", "MT6765", "MT6762", "SDM710", "SDM670", "SDM665", "SDM660", "SDM636", "SDM632", "SDM439", "SDM450", "APQ8084", "APQ8074AB", "MSM8956", "MSM8974AC", "MSM8974AB", "MSM8974AA", "MSM8976", "MSM8992", "MSM8994", "MSM8996", "MSM8998", "SDM625", "SDM626", "SDM630", "SDM632", "SDM636", "SDM660", "SDM665", "SDM670", "SDM675", "SDM710", "SDM712", "SDM730", "SDM730G", "SDM845", "SDM835", "SDM855", "SDM865", "SDMG765G", "KIRIN710", "KIRIN950", "KIRIN955", "KIRIN970", "KIRIN810", "KIRIN960", "KIRIN960S", "KIRIN980", "KIRIN990", "EXYNOS5430", "EXYNOS5433", "EXYNOS7420", "EXYNOS7885", "EXYNOS7904", "EXYNOS8890", "EXYNOS8895", "EXYNOS9609", "EXYNOS9610", "EXYNOS9611", "EXYNOS9810", "EXYNOS9820", "EXYNOS9825", "EXYNOS990", "MT6595", "MT6595M", "MT6757T", "MT6763T", "MT6763V", "MT6771T", "MT6771", "MT6779", "MT6785", "MT6797X", "MT6797", "MT6797T", "MT8173", "MT8173C", "MT8176", "MT8183", "SC9863A"});
    }

    public g(@Nullable String r1) {
        this.a = r1;
    }

    public static final /* synthetic */ y a(g r0) {
        return r0.b;
    }

    public static final /* synthetic */ void b(g r0, y r1) {
        r0.b = r1;
    }

    public final void c(@Nullable com.yy.appbase.callback.b<y> r5) {
        com.yy.base.logger.m.l("MultiVideoModel", "getMultivideoKtvConfig", new Object[0]);
        y r1 = this.b;
        if (r1 == null) goto L7;
        if (r5 == null) goto L9;
        r5.O1(r1, new Object[0]);
        return;
    L9:
        return;
    L7:
        GetVideoShowConfigReq r0 = new GetVideoShowConfigReq.Builder().build();
        com.yy.hiyo.proto.r.o().M(r0, new b(this, r5));
    }

    public final void d(boolean r4) {
        com.yy.base.logger.m.l("MultiVideoModel", "lockSeat lock: " + r4 + ", cid: " + this.a, new Object[0]);
        com.yy.hiyo.proto.r.o().N(this.a, new LockAllSeatReq.Builder().cid(this.a).lock(Boolean.valueOf(r4)).build(), new c());
    }

    public final boolean e() {
        List<String> r0 = d;
        String r1 = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(r1, "MODEL");
        String r2 = r1.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(r2, "this as java.lang.String).toLowerCase()");
        if (r0.contains(r2) == false) goto L7;
        com.yy.base.logger.m.l("MultiVideoModel", "matchLocalLowEndDevice 匹配到本地低端机型", new Object[0]);
        return true;
    L7:
        if (com.yy.base.utils.u.g() != null) goto L9;
    L18:
        return true;
    L9:
        if (e.contains(com.yy.base.utils.u.g()) == false) goto L11;
        return false;
    L11:
        String r3 = com.yy.base.utils.u.g();
        Intrinsics.checkNotNullExpressionValue(r3, "getCpuRealName()");
        if (kotlin.text.h.P(r3, "MT", false, 2, null) == true) goto L18;
        if (com.yy.base.utils.u.f() < 8) goto L18;
        if (com.yy.base.utils.u.p() < 1440000) goto L18;
        return false;
    }

    public final void f(int r4, long r5, boolean r7, boolean r8, @Nullable z0 r9) {
        com.yy.base.logger.m.l("MultiVideoModel", "setVideo turnOn: " + r7 + ", uid: " + r5 + ", index: " + r4 + ", mySelf: " + r8, new Object[0]);
        SetVideoReq.Builder r6 = new SetVideoReq.Builder().cid(this.a).seat(Integer.valueOf(r4)).uid(Long.valueOf(r5));
        int r10 = 2;
        if (r8 == false) goto L8;
        if (r7 == true) goto L7;
        r10 = 1;
    L7:
        r6.video_close(Integer.valueOf(r10));
    L12:
        com.yy.hiyo.proto.r.o().N(this.a, r6.build(), new d(r9));
        return;
    L8:
        if (r7 == true) goto L11;
        r10 = 1;
    L11:
        r6.video_ban(Integer.valueOf(r10));
        goto L12
    }

    public final void g(@NotNull String r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.base.logger.m.l("MultiVideoModel", "switchKtv isOpen:" + r5 + ", cid:" + r4, new Object[0]);
        com.yy.hiyo.proto.r.o().M(new ReportKTVStatusReq.Builder().cid(r4).is_open(Boolean.valueOf(r5)).build(), new e());
    }
}
