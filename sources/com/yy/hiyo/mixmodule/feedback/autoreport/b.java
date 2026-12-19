package com.yy.hiyo.mixmodule.feedback.autoreport;

import android.text.TextUtils;
import com.google.gson.k;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.mixmodule.feedback.FeedbackProxyManager;
import com.yy.hiyo.mixmodule.feedback.request.uploadUtil.AutoUploadRequestInfo;
import com.yy.hiyo.mixmodule.feedback.request.uploadUtil.FeedbackUploader;
import com.yy.hiyo.proto.r;
import common.Header;
import ikxd.informAgainst.FeedbackDoneReq;
import ikxd.informAgainst.InformAgainst;
import ikxd.informAgainst.Uri;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes8.dex */
public class b {
    private static final Pattern a = null;

    class a implements FeedbackUploader.i {
        final /* synthetic */ AutoUploadRequestInfo a;

        a(AutoUploadRequestInfo r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.mixmodule.feedback.request.uploadUtil.FeedbackUploader.i
        public void onError(int r20, String r21) {
            m.l("AutoReport", "insertIfNewUserNotExist log file error errorCode = " + r20 + " des = " + r21, new Object[0]);
            if (g.f == false) goto L5;
            ToastUtils.q(g.b, "feedback notify upload log error!", 1);
        L5:
            AutoUploadRequestInfo r4 = this.a;
            int r5 = r4.mAutoUploadRetryTimes;
            if (r5 > 0) goto L8;
            return;
        L8:
            if (r4.mUploadRequestType == 1) goto L10;
            int r17 = 1;
        L11:
            AutoUploadRequestInfo r6 = new AutoUploadRequestInfo(r4.mUploadStartTime, r4.mFeedbackMsg, r4.mContactInfo, r4.mImagePath, r4.mLogStartTime, r4.mLogEndTime, r4.mUploadSizeMB, r17, r5 - 1);
            m.l("AutoReport", "retry upload again", new Object[0]);
            b.c(r6);
            return;
        L10:
            r17 = 2;
            goto L11
        }

        @Override // com.yy.hiyo.mixmodule.feedback.request.uploadUtil.FeedbackUploader.i
        public void success() {
            m.l("AutoReport", "start insertIfNewUserNotExist log file sucess", new Object[0]);
            if (g.f == false) goto L5;
            ToastUtils.q(g.b, "feedback notify upload log sucess!", 1);
        L5:
            b.b();
        }
    }

    static {
        a = Pattern.compile("\\$\\$(\\{[\\w\\W]*?\\})\\$\\$");
    }

    public static /* synthetic */ void a(String r0, long r1, long r3) {
        e(r0, r1, r3);
    }

    static /* synthetic */ void b() {
        f();
    }

    static /* synthetic */ void c(AutoUploadRequestInfo r0) {
        g(r0);
    }

    public static void d(final String r9, final long r10, final long r12) {
        if (g.f == false) goto L5;
        ToastUtils.q(g.b, "feedback notify start upload log!", 1);
    L5:
        u.q(new com.yy.hiyo.mixmodule.feedback.autoreport.a(r9, r10, r12));
    }

    private static /* synthetic */ void e(String r15, long r16, long r18) {
        int r1 = 0;
        m.l("AutoReport", "start insertIfNewUserNotExist log file title = " + r15, new Object[0]);
        String r2 = com.yy.base.utils.m.l(Long.valueOf(System.currentTimeMillis()), com.yy.base.utils.xml.a.a("yyyy-MM-dd HH:mm:ss"));
        float r5 = (float) FeedbackProxyManager.d().e();
        int r6 = 2;
        if (TextUtils.isEmpty(r15) == false) goto L49;
        float r10 = r5;
        int r11 = 0;
        int r12 = 2;
    L45:
        g(new AutoUploadRequestInfo(r2, r15, null, null, r16, r18, r10, r11, r12));
        return;
    L49:
        Matcher r0 = a.matcher(r15);     // Catch: Exception -> L41
        if (r0.find() == false) goto L40;
        com.google.gson.m r3 = (com.google.gson.m) com.yy.base.utils.json.a.j(r0.group(1), com.google.gson.m.class);     // Catch: Exception -> L41
        if (r3 == null) goto L40;
        Iterator<Map.Entry<String, k>> r4 = r3.entrySet().iterator();     // Catch: Exception -> L41
        int r8 = 0;
        int r9 = 2;
    L47:
        if (r4.hasNext() == false) goto L37;
        Map.Entry<String, k> r13 = r4.next();     // Catch: Exception -> L38
        String r14 = r13.getKey();     // Catch: Exception -> L38
        byte r17 = -1;
        int r19 = r14.hashCode();     // Catch: Exception -> L38
        if (r19 == (-912527633)) goto L27;
        if (r19 == 3530753) goto L24;
        if (r19 == 1057434847) goto L21;
    L29:
        if (r17 != 0) goto L30;
        r5 = r13.getValue().b();     // Catch: Exception -> L38
        goto L47
    L30:
        if (r17 != 1) goto L31;
        r9 = r13.getValue().c();     // Catch: Exception -> L38
        goto L47
    L31:
        if (r17 != 2) goto L47;
        r8 = r13.getValue().c();     // Catch: Exception -> L38
        goto L47
    L21:
        if (r14.equals("upload_method") == false) goto L29;
        r17 = 2;
        goto L29
    L24:
        if (r14.equals("size") == false) goto L29;
        r17 = 0;
        goto L29
    L27:
        if (r14.equals("retry_times") == false) goto L29;
        r17 = 1;
        goto L29
    L37:
        r1 = r8;
        r6 = r9;
    L38:
        e = e;
        r6 = r9;
    L43:
        m.w("AutoReport", "something is wrong", new Object[]{e});
        r10 = r5;
        r12 = r6;
        r11 = r8;
    L40:
        r11 = r1;
        r10 = r5;
        r12 = r6;
    L41:
        e = e;
        r8 = 0;
        goto L43
    }

    private static void f() {
        FeedbackDoneReq r0 = new FeedbackDoneReq.Builder().build();
        Header r1 = r.o().l("ikxd_inform_against_d");
        InformAgainst r2 = new InformAgainst.Builder().header(r1).feedback_done_req(r0).uri(Uri.kUriFeedbackDoneReq).build();
        r.o().G(r2, null);
    }

    private static void g(AutoUploadRequestInfo r3) {
        m.l("AutoReport", r3.toString(), new Object[0]);
        FeedbackProxyManager.d().f(r3, new a(r3));
    }
}
