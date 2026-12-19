package com.yy.hiyo.mixmodule.feedback.reportbug;

import android.text.TextUtils;
import com.hiyo.grace.g;
import com.hiyo.grace.r1;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.SimpleNetStringRespCallback;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.appbase.service.y;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w1;
import com.yy.hiyo.mixmodule.feedback.request.uploadUtil.FeedbackUploader;
import com.yy.hiyo.mixmodule.feedback.request.uploadUtil.UploadRequestInfo;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class ReportBug {

    @NotNull
    public static final ReportBug a = null;

    public static final class a extends SimpleNetStringRespCallback {
        final /* synthetic */ File a;
        final /* synthetic */ FeedbackUploader.i b;
        final /* synthetic */ com.yy.hiyo.mixmodule.feedback.reportbug.b c;

        a(File r1, FeedbackUploader.i r2, com.yy.hiyo.mixmodule.feedback.reportbug.b r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            super("getBugJsonPostCallback");
        }

        @Override // com.yy.appbase.http.SimpleNetStringRespCallback, com.yy.appbase.http.INetRespCallback
        public boolean needToken() {
            return false;
        }

        @Override // com.yy.appbase.http.SimpleNetStringRespCallback, com.yy.appbase.http.INetRespCallback
        public void onError(@NotNull g<?> r3, @NotNull Exception r4, int r5) {
            Intrinsics.checkNotNullParameter(r3, "call");
            Intrinsics.checkNotNullParameter(r4, "e");
            super.onError(r3, r4, r5);
            m.d("FTReportBug", "onError: " + r4, new Object[0]);
            File r6 = this.a;
            if (r6 != null) goto L5;
        L7:
            ReportBug.c(ReportBug.a, this.b, 3, r4.toString(), r4);
            return;
        L5:
            if (r6.exists() == false) goto L7;
            w1.C(this.a);
            goto L7
        }

        @Override // com.yy.appbase.http.SimpleNetStringRespCallback, com.yy.appbase.http.INetRespCallback
        public void onResponse(@NotNull String r7, @NotNull BaseResponseBean<String> r8, int r9) {
            Intrinsics.checkNotNullParameter(r7, "response");
            Intrinsics.checkNotNullParameter(r8, "res");
            super.onResponse(r7, r8, r9);
            com.yy.hiyo.mixmodule.feedback.reportbug.a r10 = new com.yy.hiyo.mixmodule.feedback.reportbug.a(this.c);
            String r11 = ((com.google.gson.m) com.yy.base.utils.json.a.j(r8.data, com.google.gson.m.class)).p("key").g();
            StringBuilder r12 = new StringBuilder("http://project.sysop.duowan.com/rest/api/latest/issue/");
            String r0 = r12.toString();
            Intrinsics.checkNotNullExpressionValue(r0, "urlBuilder.toString()");
            if (h.y(r0, "/", false, 2, null) == true) goto L5;
            r12.append("/");
        L5:
            r12.append(r11);
            r12.append("/");
            r12.append("attachments");
            String r13 = r12.toString();
            Intrinsics.checkNotNullExpressionValue(r13, "urlBuilder.toString()");
            HashMap r14 = new HashMap(2);
            String r15 = r10.e();
            Intrinsics.checkNotNullExpressionValue(r15, "bugJson.authString");
            r14.put("Authorization", r15);
            r14.put("X-Atlassian-Token", "nocheck");
            if (TextUtils.isEmpty(this.c.g) == false) goto L8;
            ReportBug.g(ReportBug.a, this.a, r13, r14);
        L8:
            ReportBug r16 = ReportBug.a;
            ReportBug.f(r16, this.c, r13, r14);
            ReportBug.d(r16, this.b);
        }
    }

    public static final class b implements com.yy.appbase.service.oos.b {
        final /* synthetic */ Function1<String, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super String, Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(@NotNull UploadObjectRequest r2, int r3, @NotNull Exception r4) {
            Intrinsics.checkNotNullParameter(r2, "request");
            Intrinsics.checkNotNullParameter(r4, "exception");
            m.c("FTReportBug", "upload failure: " + r3, r4, new Object[0]);
            this.a.invoke(null);
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(@NotNull UploadObjectRequest r2) {
            Intrinsics.checkNotNullParameter(r2, "request");
            this.a.invoke(r2.mUrl);
        }
    }

    public static final class c implements com.hiyo.grace.h<String> {
        c() {
        }

        @Override // com.hiyo.grace.h
        public void onFailure(@Nullable g<String> r2, @Nullable Throwable r3) {
            m.d("FTReportBug", "uploadImageToBugAffix onError: " + r3, new Object[0]);
        }

        @Override // com.hiyo.grace.h
        public void onResponse(@Nullable g<String> r2, @Nullable r1<String> r3) {
            m.l("FTReportBug", "uploadImageToBugAffix onResponse: " + r3, new Object[0]);
        }
    }

    public static final class d implements com.hiyo.grace.h<String> {
        final /* synthetic */ File a;

        d(File r1) {
            this.a = r1;
        }

        @Override // com.hiyo.grace.h
        public void onFailure(@Nullable g<String> r2, @Nullable Throwable r3) {
            m.d("FTReportBug", "uploadLogFileToBugAffix onError: " + r3, new Object[0]);
            w1.C(this.a);
        }

        @Override // com.hiyo.grace.h
        public void onResponse(@Nullable g<String> r2, @Nullable r1<String> r3) {
            m.l("FTReportBug", "uploadLogFileToBugAffix onResponse: " + r3, new Object[0]);
            w1.C(this.a);
        }
    }

    static {
        a = new ReportBug();
    }

    private ReportBug() {
    }

    public static /* synthetic */ void a(FeedbackUploader.i r0) {
        l(r0);
    }

    public static /* synthetic */ void b(FeedbackUploader.i r0, int r1, String r2) {
        j(r0, r1, r2);
    }

    public static final /* synthetic */ void c(ReportBug r0, FeedbackUploader.i r1, int r2, String r3, Throwable r4) {
        r0.i(r1, r2, r3, r4);
    }

    public static final /* synthetic */ void d(ReportBug r0, FeedbackUploader.i r1) {
        r0.k(r1);
    }

    public static final /* synthetic */ void e(ReportBug r0, UploadRequestInfo r1, File r2, String r3, FeedbackUploader.i r4) {
        r0.n(r1, r2, r3, r4);
    }

    public static final /* synthetic */ void f(ReportBug r0, com.yy.hiyo.mixmodule.feedback.reportbug.b r1, String r2, Map r3) {
        r0.p(r1, r2, r3);
    }

    public static final /* synthetic */ void g(ReportBug r0, File r1, String r2, Map r3) {
        r0.q(r1, r2, r3);
    }

    private final SimpleNetStringRespCallback h(com.yy.hiyo.mixmodule.feedback.reportbug.b r2, File r3, FeedbackUploader.i r4) {
        return new a(r3, r4, r2);
    }

    private final void i(final FeedbackUploader.i r1, final int r2, final String r3, Throwable r4) {
        u.W(new com.yy.hiyo.mixmodule.feedback.reportbug.c(r1, r2, r3));
    }

    private static final void j(FeedbackUploader.i r1, int r2, String r3) {
        Intrinsics.checkNotNullParameter(r3, "$desc");
        if (r1 == null) goto L6;
        r1.onError(r2, r3);
        return;
    }

    private final void k(final FeedbackUploader.i r2) {
        u.W(new com.yy.hiyo.mixmodule.feedback.reportbug.d(r2));
    }

    private static final void l(FeedbackUploader.i r0) {
        if (r0 == null) goto L5;
        r0.success();
        return;
    }

    private final void n(UploadRequestInfo r10, File r11, String r12, FeedbackUploader.i r13) {
        String r2 = null;
        String r3 = r10.mFeedbackMsg;     // Catch: Exception -> L8
        if (r3 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue(r3, "requestInfo.mFeedbackMsg");     // Catch: Exception -> L8
        r2 = h.J(r3, "\n", ";", false, 4, null);     // Catch: Exception -> L8
    L6:
        com.yy.hiyo.mixmodule.feedback.reportbug.b r4 = new com.yy.hiyo.mixmodule.feedback.reportbug.b(r2, "", r10.mImagePath);     // Catch: Exception -> L8
        r4.g = r12;     // Catch: Exception -> L8
        r4.c = r10.mContactInfo;     // Catch: Exception -> L8
        com.yy.hiyo.mixmodule.feedback.reportbug.a r14 = new com.yy.hiyo.mixmodule.feedback.reportbug.a(r4);     // Catch: Exception -> L8
        r14.b(r10.bugAssignTo);     // Catch: Exception -> L8
        r14.l(r10.bugModuleName);     // Catch: Exception -> L8
        String r15 = r14.d();     // Catch: Exception -> L8
        m.l("FTReportBug", r15, new Object[0]);     // Catch: Exception -> L8
        m.l("FTReportBug", r14.e(), new Object[0]);     // Catch: Exception -> L8
        HashMap r5 = new HashMap();     // Catch: Exception -> L8
        String r16 = r14.e();     // Catch: Exception -> L8
        Intrinsics.checkNotNullExpressionValue(r16, "bugJson.authString");     // Catch: Exception -> L8
        r5.put("Authorization", r16);     // Catch: Exception -> L8
        r5.put("X-Atlassian-Token", "nocheck");     // Catch: Exception -> L8
        HttpUtil.postJson().url("http://project.sysop.duowan.com/rest/api/2/issue/").json(r15).header(r5).execute(h(r4, r11, r13));     // Catch: Exception -> L8
        m.l("FTReportBug", "collectLogBySize() : Logs packing task finished", new Object[0]);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        i(r13, 4, e.toString(), e);
    }

    private final void o(File r4, Function1<? super String, Unit> r5) {
        if (r4 != null) goto L5;
        r5.invoke(null);
        return;
    L5:
        String r0 = "fb/yyhagoand_" + System.currentTimeMillis() + ".zip";
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L11;
        y r2 = (y) r1.U(y.class);
        if (r2 == null) goto L12;
        r2.bf(r0, r4.getAbsolutePath(), new b(r5));
        return;
    L12:
        return;
    }

    private final void p(com.yy.hiyo.mixmodule.feedback.reportbug.b r3, String r4, Map<String, String> r5) {
        if (TextUtils.isEmpty(r3.d) == true) goto L6;
        File r0 = new File(r3.d);
        c r6 = new c();
        HttpUtil.postFile().url(r4).header(r5).file(r0, "file").execute(r6);
        return;
    }

    private final void q(File r3, String r4, Map<String, String> r5) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (w1.j0(r3.getAbsolutePath()) == false) goto L8;
        d r0 = new d(r3);
        HttpUtil.postFile().url(r4).header(r5).file(r3, "file").execute(r0);
        return;
    }

    public final void m(@Nullable final File r2, @NotNull final UploadRequestInfo r3, @NotNull final FeedbackUploader.i r4) {
        Intrinsics.checkNotNullParameter(r3, "requestInfo");
        Intrinsics.checkNotNullParameter(r4, "callBack");
        o(r2, new ReportBug$requestAndUploadLog$1(r3, r2, r4));
    }
}
