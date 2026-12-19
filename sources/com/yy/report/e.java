package com.yy.report;

import android.os.Message;
import com.hiyo.grace.g;
import com.hiyo.grace.v1;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetOriginRespStringCallback;
import com.yy.appbase.http.f;
import com.yy.base.logger.m;
import com.yy.framework.core.d0;
import com.yy.framework.core.v;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.report.base.j;
import com.yy.hiyo.report.base.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.inform.srv.mgr.ReportReq;
import net.ihago.inform.srv.mgr.ReportRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class e implements com.yy.hiyo.report.base.d {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.d<ReportRes> {
        final /* synthetic */ com.yy.hiyo.report.base.b d;

        b(com.yy.hiyo.report.base.b r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            com.yy.hiyo.report.base.b r4 = this.d;
            if (r4 == null) goto L7;
            r4.a(r2, r3);
            return false;
        L7:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r3) {
            com.yy.hiyo.report.base.b r4 = this.d;
            if (r4 == null) goto L7;
            r4.a("interface time out", 504);
            return false;
        L7:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(ReportRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull ReportRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.l(r3, r4, r6);
            if (r.u(r4) == false) goto L10;
            com.yy.hiyo.report.base.b r5 = this.d;
            if (r5 == null) goto L14;
            j r7 = new j();
            if (r3.tips == null) goto L9;
            k r8 = new k();
            String r0 = r3.tips.title;
            Intrinsics.checkNotNullExpressionValue(r0, "message.tips.title");
            r8.h(r0);
            String r1 = r3.tips.content;
            Intrinsics.checkNotNullExpressionValue(r1, "message.tips.content");
            r8.e(r1);
            String r2 = r3.tips.rules_url;
            Intrinsics.checkNotNullExpressionValue(r2, "message.tips.rules_url");
            r8.g(r2);
            String r9 = r3.tips.rules_txt;
            Intrinsics.checkNotNullExpressionValue(r9, "message.tips.rules_txt");
            r8.f(r9);
            r7.d(r8);
        L9:
            r5.b(r7);
            return;
        L14:
            return;
        L10:
            com.yy.hiyo.report.base.b r10 = this.d;
            if (r10 == null) goto L16;
            r10.a("interface fail", 500);
            return;
        }
    }

    public static final class c implements INetOriginRespStringCallback {
        final /* synthetic */ com.yy.hiyo.report.base.c a;

        c(com.yy.hiyo.report.base.c r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(@Nullable g<?> r2, @Nullable Exception r3, int r4) {
            m.l("ReportServiceImpl", "send report request error = " + r3, new Object[0]);
            com.yy.hiyo.report.base.c r5 = this.a;
            if (r5 == null) goto L6;
            r5.a(1, r3);
            return;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(@NotNull String r1, @Nullable BaseResponseBean<String> r2, int r3) {
            Intrinsics.checkNotNullParameter(r1, "response");
            com.yy.hiyo.report.base.c r4 = this.a;
            if (r4 == null) goto L6;
            r4.onSuccess(r1);
            return;
        }
    }

    static {
        a = new a(null);
    }

    public e() {
    }

    @Override // com.yy.hiyo.report.base.d
    public void SB(long r3, int r5) {
        Message r0 = Message.obtain();
        r0.what = d0.e;
        r0.obj = Long.valueOf(r3);
        r0.arg1 = r5;
        v.r().v(r0);
    }

    @Override // com.yy.hiyo.report.base.d
    public void U6(@NotNull ReportReq.Builder r3, @Nullable com.yy.hiyo.report.base.b r4) {
        Intrinsics.checkNotNullParameter(r3, "reqBuilder");
        r.o().M(r3.build(), new b(r4));
    }

    @Override // com.yy.hiyo.report.base.d
    public void fz(long r3, int r5) {
        Message r0 = Message.obtain();
        r0.what = d0.d;
        r0.obj = Long.valueOf(r3);
        r0.arg1 = r5;
        v.r().v(r0);
    }

    @Override // com.yy.hiyo.report.base.d
    public void hO(@NotNull String r5, @Nullable com.yy.hiyo.report.base.c r6) {
        Intrinsics.checkNotNullParameter(r5, "paramJson");
        String r0 = UriProvider.s0() + "/inform_against/submit";
        m.l("ReportServiceImpl", "send report request, json:%s,url:%s", new Object[]{r5, r0});
        HttpUtil.postString().url(r0).content(r5).execute(new c(r6));
    }
}
