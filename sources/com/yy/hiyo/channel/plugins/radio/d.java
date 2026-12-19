package com.yy.hiyo.channel.plugins.radio;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.hiyo.channel.base.bean.c1;
import com.yy.hiyo.proto.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.GetVideoShowConfigReq;
import net.ihago.channel.srv.mgr.GetVideoShowConfigRes;
import net.ihago.channel.srv.mgr.ReportKTVStatusReq;
import net.ihago.channel.srv.mgr.ReportKTVStatusRes;
import net.ihago.channel.srv.mgr.ReportVideoStatusReq;
import net.ihago.channel.srv.mgr.ReportVideoStatusRes;
import net.ihago.channel.srv.paidshow.ConfigInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    @Nullable
    private com.yy.hiyo.channel.cbase.module.radio.b a;

    @SourceDebugExtension
    public static final class a extends com.yy.hiyo.proto.callback.d<GetVideoShowConfigRes> {
        final /* synthetic */ d d;
        final /* synthetic */ com.yy.appbase.callback.b<com.yy.hiyo.channel.cbase.module.radio.b> f;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.radio.d$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC1630a implements Runnable {
            final /* synthetic */ com.yy.appbase.callback.b a;
            final /* synthetic */ int b;
            final /* synthetic */ String c;

            public RunnableC1630a(com.yy.appbase.callback.b r1, int r2, String r3) {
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

        @SourceDebugExtension
        public static final class b implements Runnable {
            final /* synthetic */ com.yy.appbase.callback.b a;

            public b(com.yy.appbase.callback.b r1) {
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

        a(d r1, com.yy.appbase.callback.b<com.yy.hiyo.channel.cbase.module.radio.b> r2) {
            this.d = r1;
            this.f = r2;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, @Nullable String r5, int r6) {
            com.yy.base.logger.m.d("RadioModel", "getRadioConfig error code:" + r6, new Object[0]);
            com.yy.base.taskexecutor.u.X(new RunnableC1630a(this.f, r6, r5), 0);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            com.yy.base.logger.m.d("RadioModel", "getRadioConfig timeout", new Object[0]);
            com.yy.base.taskexecutor.u.X(new b(this.f), 0);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetVideoShowConfigRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetVideoShowConfigRes r11, long r12, @Nullable String r14) {
            Intrinsics.checkNotNullParameter(r11, CrashHianalyticsData.MESSAGE);
            super.l(r11, r12, r14);
            com.yy.base.logger.m.l("RadioModel", "getRadioConfig code:" + r12 + ", msg: " + r14, new Object[0]);
            d r13 = this.d;
            Boolean r1 = r11.video_sing_button;
            Intrinsics.checkNotNullExpressionValue(r1, "message.video_sing_button");
            boolean r2 = r1.booleanValue();
            Boolean r3 = r11.video_permission;
            Intrinsics.checkNotNullExpressionValue(r3, "message.video_permission");
            boolean r4 = r3.booleanValue();
            Boolean r5 = r11.video_sing_mode;
            Intrinsics.checkNotNullExpressionValue(r5, "message.video_sing_mode");
            boolean r6 = r5.booleanValue();
            Boolean r7 = r11.lyric_panel_close_button;
            Intrinsics.checkNotNullExpressionValue(r7, "message.lyric_panel_close_button");
            boolean r8 = r7.booleanValue();
            Boolean r9 = r11.lyric_panel_min_button;
            Intrinsics.checkNotNullExpressionValue(r9, "message.lyric_panel_min_button");
            boolean r10 = r9.booleanValue();
            Boolean r15 = r11.enable_ktv;
            Intrinsics.checkNotNullExpressionValue(r15, "message.enable_ktv");
            boolean r16 = r15.booleanValue();
            Boolean r17 = r11.pk_entry;
            Intrinsics.checkNotNullExpressionValue(r17, "message.pk_entry");
            boolean r18 = r17.booleanValue();
            Boolean r19 = r11.screencap_whitelist;
            Intrinsics.checkNotNullExpressionValue(r19, "message.screencap_whitelist");
            d.b(r13, new com.yy.hiyo.channel.cbase.module.radio.b(r2, r4, r6, r8, r10, r16, r18, r19.booleanValue()));
            com.yy.base.logger.m.l("RadioModel", "getRadioConfig bean: " + d.a(this.d), new Object[0]);
            com.yy.appbase.callback.b<com.yy.hiyo.channel.cbase.module.radio.b> r110 = this.f;
            if (r110 == null) goto L6;
            r110.O1(d.a(this.d), new Object[0]);
            return;
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.d<ReportKTVStatusRes> {
        b() {
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @Nullable String r3, int r4) {
            com.yy.base.logger.m.d("RadioModel", "switchKtv error code:" + r4, new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.logger.m.d("RadioModel", "switchKtv timeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(ReportKTVStatusRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull ReportKTVStatusRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.l(r2, r3, r5);
            com.yy.base.logger.m.l("RadioModel", "switchKtv code:" + r3, new Object[0]);
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.d<ReportVideoStatusRes> {
        c() {
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @Nullable String r3, int r4) {
            com.yy.base.logger.m.d("RadioModel", "switchVideo error code:" + r4, new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.logger.m.d("RadioModel", "switchVideo timeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(ReportVideoStatusRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull ReportVideoStatusRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.l(r2, r3, r5);
            com.yy.base.logger.m.l("RadioModel", "switchVideo code:" + r3, new Object[0]);
        }
    }

    public d() {
        c(null);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.cbase.module.radio.b a(d r0) {
        return r0.a;
    }

    public static final /* synthetic */ void b(d r0, com.yy.hiyo.channel.cbase.module.radio.b r1) {
        r0.a = r1;
    }

    public final void c(@Nullable com.yy.appbase.callback.b<com.yy.hiyo.channel.cbase.module.radio.b> r5) {
        com.yy.base.logger.m.l("RadioModel", "getRadioConfig", new Object[0]);
        com.yy.hiyo.channel.cbase.module.radio.b r1 = this.a;
        if (r1 == null) goto L7;
        if (r5 == null) goto L9;
        r5.O1(r1, new Object[0]);
        return;
    L9:
        return;
    L7:
        GetVideoShowConfigReq r0 = new GetVideoShowConfigReq.Builder().build();
        r.o().M(r0, new a(this, r5));
    }

    public final void d(@NotNull String r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.base.logger.m.l("RadioModel", "switchKtv isOpen:" + r5 + ", cid:" + r4, new Object[0]);
        r.o().M(new ReportKTVStatusReq.Builder().cid(r4).is_open(Boolean.valueOf(r5)).build(), new b());
    }

    public final void e(@NotNull String r4, boolean r5, @Nullable c1 r6) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.base.logger.m.l("RadioModel", "switchVideo videoMode:" + r5 + ", cid:" + r4, new Object[0]);
        ReportVideoStatusReq.Builder r7 = new ReportVideoStatusReq.Builder().cid(r4).is_open(Boolean.valueOf(r5)).is_paid_show(Boolean.FALSE);
        if (r6 == null) goto L5;
        r7.paid_show_conf(new ConfigInfo.Builder().ticket(Long.valueOf(r6.c())).viewer(Long.valueOf(r6.b())).disable_ticket_remind(Boolean.valueOf(!r6.a())).build()).is_paid_show(Boolean.TRUE);
    L5:
        r.o().M(r7.build(), new c());
    }
}
