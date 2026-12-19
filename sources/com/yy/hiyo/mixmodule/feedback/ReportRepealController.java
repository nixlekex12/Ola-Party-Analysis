package com.yy.hiyo.mixmodule.feedback;

import android.content.Context;
import android.text.TextUtils;
import com.hiyo.grace.v1;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetOriginRespStringCallback;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.appbase.service.y;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.framework.core.ReportAppealBean;
import com.yy.hiyo.mixmodule.feedback.request.uploadUtil.FeedbackUploader;
import java.util.HashMap;

/* JADX INFO: loaded from: classes8.dex */
public class ReportRepealController extends com.yy.framework.core.l {

    @DontProguardClass
    private static class ReportResult {
        int code;

        private ReportResult() {
        }
    }

    class a implements com.yy.appbase.service.oos.b {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ FeedbackUploader.i c;
        final /* synthetic */ ReportRepealController d;

        a(ReportRepealController r1, String r2, String r3, FeedbackUploader.i r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(UploadObjectRequest r3, int r4, Exception r5) {
            com.yy.base.logger.m.l("ReportRepealController", "uploadReportImg onSelected upload img error!", new Object[0]);
            this.d.yO("", this.a, this.b, this.c);
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(UploadObjectRequest r5) {
            String r6 = r5.mUrl;
            com.yy.base.logger.m.l("ReportRepealController", "uploadReportImg onSelected %s", new Object[]{r6});
            this.d.yO(r6, this.a, this.b, this.c);
        }
    }

    class b implements INetOriginRespStringCallback {
        final /* synthetic */ FeedbackUploader.i a;
        final /* synthetic */ ReportRepealController b;

        b(ReportRepealController r1, FeedbackUploader.i r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return com.yy.appbase.http.f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(com.hiyo.grace.g r1, Exception r2, int r3) {
            if (r1 == null) goto L5;
            this.a.onError(-1, r2.getMessage());
            return;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r1, BaseResponseBean<String> r2, int r3) {
            FeedbackUploader.i r4 = this.a;
            if (r4 == null) goto L6;
            r4.success();
            return;
        }
    }

    class c implements INetRespCallback<ReportResult> {
        final /* synthetic */ ReportRepealController a;

        c(ReportRepealController r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public boolean needToken() {
            return false;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(com.hiyo.grace.g r2, Exception r3, int r4) {
            com.yy.base.logger.m.c("ReportRepealController", "sendUploadReq error:%s", r3, new Object[0]);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r3, BaseResponseBean<ReportResult> r4, int r5) {
            if (r4 != null) goto L4;
            return;
        L4:
            com.yy.base.logger.m.l("ReportRepealController", "sendUploadReq onResponse:%s", new Object[]{Integer.valueOf(r4.code)});
            if (r4.isSuccess() == false) goto L8;
            Context r6 = com.yy.base.g.b;
            int r7 = R.string.tips_appeal_success;
        L7:
            ToastUtils.m(r6, r7, 1);
            return;
        L8:
            int r8 = r4.code;
            if (r8 != 400) goto L12;
            r6 = com.yy.base.g.b;
            r7 = R.string.report_to_many_error;
            goto L7
        L12:
            if (r8 != 401) goto L15;
            r6 = com.yy.base.g.b;
            r7 = R.string.report_invalid_error;
            goto L7
        L15:
            if (r8 != 402) goto L18;
            r6 = com.yy.base.g.b;
            r7 = R.string.report_repeat_error;
            goto L7
        L18:
            if (r8 != 404) goto L21;
            r6 = com.yy.base.g.b;
            r7 = R.string.tips_hiido_baned;
            goto L7
        L21:
            if (r8 != 407) goto L24;
            r6 = com.yy.base.g.b;
            r7 = R.string.tips_room_name_containt_sensitive_word;
            goto L7
        L24:
            if (r8 != 410) goto L27;
            r6 = com.yy.base.g.b;
            r7 = R.string.tips_not_allowed_to_appeal;
            goto L7
        L27:
            if (r8 != 411) goto L30;
            r6 = com.yy.base.g.b;
            r7 = R.string.tips_banned_too_many_times;
            goto L7
        }
    }

    public ReportRepealController(com.yy.framework.core.m r1) {
        super(r1);
    }

    public static /* synthetic */ void tO(ReportRepealController r0, ReportAppealBean r1) {
        r0.wO(r1);
    }

    public static /* synthetic */ void uO(ReportRepealController r0, ReportAppealBean r1, FeedbackUploader.i r2) {
        r0.vO(r1, r2);
    }

    private /* synthetic */ void vO(ReportAppealBean r3, FeedbackUploader.i r4) {
        HttpUtil.httpReqPostString(UriProvider.s0() + "/inform_against/appeal", com.yy.base.utils.json.a.o(r3), null, new b(this, r4));
    }

    private /* synthetic */ void wO(ReportAppealBean r6) {
        String r0 = com.yy.base.utils.json.a.o(r6);
        String r1 = UriProvider.s0() + "/inform_against/appeal";
        String r7 = r6.getToken();
        HashMap r2 = new HashMap();
        if (TextUtils.isEmpty(r7) == true) goto L5;
        r2.put("Appeal-Token", r7);
    L5:
        com.yy.base.logger.m.l("ReportRepealController", "sendUploadReq start token %s", new Object[]{r7});
        HttpUtil.httpReqPostString(r1, r0, r2, new c(this));
    }

    public void xO(final ReportAppealBean r2) {
        u.q(new s(this, r2));
    }

    public void yO(String r8, String r9, String r10, final FeedbackUploader.i r11) {
        final ReportAppealBean r6 = new ReportAppealBean(r10, r9, r8, 0, "");
        u.q(new t(this, r6, r11));
    }

    public void zO(String r6, String r7, String r8, FeedbackUploader.i r9) {
        if (com.yy.base.utils.r.e(r6) == false) goto L6;
        com.yy.base.logger.m.l("ReportRepealController", "uploadReportImg imgPath null", new Object[0]);
        yO("", r7, r8, r9);
        return;
    L6:
        ((y) getServiceManager().U(y.class)).bf(p1.p("report_feedback_img/%d/%d/%s", new Object[]{Long.valueOf(com.yy.appbase.account.b.n()), Long.valueOf(System.currentTimeMillis()), com.yy.base.utils.s.h(r6)}), r6, new a(this, r7, r8, r9));
    }
}
