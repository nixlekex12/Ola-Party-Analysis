package com.yy.hiyo.mixmodule.feedback.request.builder;

import com.hiyo.grace.Grace;
import com.hiyo.grace.h;
import com.hiyo.grace.r1;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.appbase.service.y;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.r;
import com.yy.base.utils.w1;
import com.yy.hiyo.mixmodule.feedback.request.uploadUtil.FeedbackInfoValue;
import com.yy.hiyo.mixmodule.feedback.request.uploadUtil.UploadRequestInfo;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements f {

    @Nullable
    private final Grace a;
    private final long b;

    @NotNull
    private final String c;

    public static final class a implements com.yy.appbase.service.oos.b {
        final /* synthetic */ g a;
        final /* synthetic */ d b;
        final /* synthetic */ String c;
        final /* synthetic */ UploadRequestInfo d;
        final /* synthetic */ Map<String, String> e;

        a(g r1, d r2, String r3, UploadRequestInfo r4, Map<String, String> r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }

        public static /* synthetic */ void e(g r0, d r1, String r2, UploadRequestInfo r3, UploadObjectRequest r4, Map r5) {
            h(r0, r1, r2, r3, r4, r5);
        }

        public static /* synthetic */ void f(g r0, d r1, String r2, UploadRequestInfo r3, Map r4) {
            g(r0, r1, r2, r3, r4);
        }

        private static final void g(g r7, d r8, String r9, UploadRequestInfo r10, Map r11) {
            Intrinsics.checkNotNullParameter(r7, "$callback");
            Intrinsics.checkNotNullParameter(r8, "this$0");
            Intrinsics.checkNotNullParameter(r9, "$url");
            Intrinsics.checkNotNullParameter(r10, "$info");
            Intrinsics.checkNotNullParameter(r11, "$header");
            r7.b(20000);
            d.e(r8, r9, 20000, d.c(r8, r10, null), r11, r7);
        }

        private static final void h(g r6, d r7, String r8, UploadRequestInfo r9, UploadObjectRequest r10, Map r11) {
            Intrinsics.checkNotNullParameter(r6, "$callback");
            Intrinsics.checkNotNullParameter(r7, "this$0");
            Intrinsics.checkNotNullParameter(r8, "$url");
            Intrinsics.checkNotNullParameter(r9, "$info");
            Intrinsics.checkNotNullParameter(r10, "$request");
            Intrinsics.checkNotNullParameter(r11, "$header");
            r6.b(0);
            d.e(r7, r8, 0, d.c(r7, r9, r10.mUrl), r11, r6);
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(@NotNull UploadObjectRequest r8, int r9, @NotNull Exception r10) {
            Intrinsics.checkNotNullParameter(r8, "request");
            Intrinsics.checkNotNullParameter(r10, "exception");
            m.c(d.d(this.b), "upload failure: " + r9, r10, new Object[0]);
            final g r2 = this.a;
            final d r3 = this.b;
            final String r4 = this.c;
            final UploadRequestInfo r5 = this.d;
            final Map<String, String> r6 = this.e;
            u.W(new com.yy.hiyo.mixmodule.feedback.request.builder.b(r2, r3, r4, r5, r6));
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(@NotNull final UploadObjectRequest r9) {
            Intrinsics.checkNotNullParameter(r9, "request");
            final g r2 = this.a;
            final d r3 = this.b;
            final String r4 = this.c;
            final UploadRequestInfo r5 = this.d;
            final Map<String, String> r7 = this.e;
            u.W(new c(r2, r3, r4, r5, r9, r7));
        }
    }

    public static final class b implements h<String> {
        final /* synthetic */ d a;
        final /* synthetic */ g b;
        final /* synthetic */ int c;

        b(d r1, g r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.hiyo.grace.h
        public void onFailure(@Nullable com.hiyo.grace.g<String> r3, @Nullable Throwable r4) {
            m.c(d.d(this.a), "onFailure", r4, new Object[0]);
            this.b.a(this.c + com.yy.base.utils.network.g.s(r4), r4);
        }

        @Override // com.hiyo.grace.h
        public void onResponse(@Nullable com.hiyo.grace.g<String> r3, @Nullable r1<String> r4) {
            String r5 = d.d(this.a);
            StringBuilder r0 = new StringBuilder();
            r0.append("onResponse: ");
            if (r4 == null) goto L5;
            String r6 = r4.c();
        L6:
            r0.append(r6);
            m.b(r5, r0.toString(), new Object[0]);
            this.b.a(this.c, null);
            return;
        L5:
            r6 = null;
            goto L6
        }
    }

    public d(@Nullable Grace r1, long r2) {
        this.a = r1;
        this.b = r2;
        this.c = "FeedbackUploadFileAli";
    }

    public static /* synthetic */ void b(g r0, d r1, String r2, UploadRequestInfo r3, Map r4) {
        f(r0, r1, r2, r3, r4);
    }

    public static final /* synthetic */ Map c(d r0, UploadRequestInfo r1, String r2) {
        return r0.g(r1, r2);
    }

    public static final /* synthetic */ String d(d r0) {
        return r0.c;
    }

    public static final /* synthetic */ void e(d r0, String r1, int r2, Map r3, Map r4, g r5) {
        r0.h(r1, r2, r3, r4, r5);
    }

    private static final void f(g r7, d r8, String r9, UploadRequestInfo r10, Map r11) {
        Intrinsics.checkNotNullParameter(r7, "$callback");
        Intrinsics.checkNotNullParameter(r8, "this$0");
        Intrinsics.checkNotNullParameter(r9, "$url");
        Intrinsics.checkNotNullParameter(r10, "$info");
        Intrinsics.checkNotNullParameter(r11, "$header");
        r7.b(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        r8.h(r9, HwBuildEx.VersionCodes.CUR_DEVELOPMENT, r8.g(r10, null), r11, r7);
    }

    private final Map<String, String> g(UploadRequestInfo r12, String r13) {
        LinkedHashMap r0 = new LinkedHashMap();
        LinkedHashMap r1 = new LinkedHashMap();
        if (r.e(r12.mImagePath) == true) goto L8;
        String r2 = r12.mImagePath;
        Intrinsics.checkNotNullExpressionValue(r2, "info.mImagePath");
        Locale r4 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(r4, "getDefault()");
        String r3 = r2.toLowerCase(r4);
        Intrinsics.checkNotNullExpressionValue(r3, "this as java.lang.String).toLowerCase(locale)");
        if (kotlin.text.h.P(r3, "http", false, 2, null) == false) goto L8;
        String r5 = r12.mImagePath;
        Intrinsics.checkNotNullExpressionValue(r5, "info.mImagePath");
        r1.put("image", r5);
    L8:
        if (r.e(r12.mVideoPath) == true) goto L10;
        String r6 = r12.mVideoPath;
        Intrinsics.checkNotNullExpressionValue(r6, "info.mVideoPath");
        r1.put("video", r6);
    L10:
        String r14 = new FeedbackInfoValue(r12.mFeedbackMsg, r12.mAppId, r12.mContactInfo, r13, r1.toString(), r12.uid).toString();
        Intrinsics.checkNotNullExpressionValue(r14, "FeedbackInfoValue(info.m…g(), info.uid).toString()");
        r0.put("nyy", FeedbackAes.a(r14));
        return r0;
    }

    private final void h(String r3, int r4, Map<String, String> r5, Map<String, String> r6, g r7) {
        HttpUtil.postFile().newGrace(this.a).url(r3).parts(r5).header(r6).connectTimeout(this.b).readTimeout(this.b).writeTimeout(this.b).execute(new b(this, r7, r4));
    }

    @Override // com.yy.hiyo.mixmodule.feedback.request.builder.f
    public void a(@NotNull final String r10, @Nullable File r11, @NotNull final UploadRequestInfo r12, @NotNull final g r13) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r12, "info");
        Intrinsics.checkNotNullParameter(r13, "callback");
        final Map r8 = j0.e(new Pair("country", SystemUtils.e()));
        if (r11 != null) goto L5;
    L12:
        u.W(new com.yy.hiyo.mixmodule.feedback.request.builder.a(r13, this, r10, r12, r8));
        return;
    L5:
        if (w1.j0(r11.getAbsolutePath()) == false) goto L12;
        String r0 = "fb/yyhagoand_" + System.currentTimeMillis() + ".zip";
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L14;
        y r2 = (y) r1.U(y.class);
        if (r2 == null) goto L15;
        r2.bf(r0, r11.getAbsolutePath(), new a(r13, this, r10, r12, r8));
        return;
    L15:
        return;
    }

    @Override // com.yy.hiyo.mixmodule.feedback.request.builder.f
    public int type() {
        return 1;
    }
}
