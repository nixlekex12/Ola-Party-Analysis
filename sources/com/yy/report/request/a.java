package com.yy.report.request;

import com.hiyo.grace.g;
import com.hiyo.grace.v1;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.http.f;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.hiyo.report.base.ReportParamBean;
import com.yy.hiyo.report.base.ReportUuid;
import com.yy.hiyo.report.base.j;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class a {

    /* JADX INFO: renamed from: com.yy.report.request.a$a, reason: collision with other inner class name */
    class RunnableC2685a implements Runnable {
        final /* synthetic */ ReportParamBean a;
        final /* synthetic */ b b;

        /* JADX INFO: renamed from: com.yy.report.request.a$a$a, reason: collision with other inner class name */
        class C2686a implements INetRespCallback<j> {
            final /* synthetic */ RunnableC2685a a;

            C2686a(RunnableC2685a r1) {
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
            public void onError(g r1, Exception r2, int r3) {
                b r4 = this.a.b;
                if (r4 == null) goto L6;
                r4.a(1, r2);
                return;
            }

            @Override // com.yy.appbase.http.INetRespCallback
            public void onResponse(String r1, BaseResponseBean<j> r2, int r3) {
                b r4 = this.a.b;
                if (r4 == null) goto L8;
                if (r2 == null) goto L6;
                j r5 = r2.data;
            L7:
                r4.b(r5);
                goto L8
            L6:
                r5 = null;
            L8:
                if (r1 == null) goto L11;
                m.l("ReportRequestManager", "sendReportReq %s", new Object[]{r1});
                return;
            }
        }

        RunnableC2685a(ReportParamBean r1, b r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r0 = com.yy.base.utils.json.a.o(this.a);
            String r1 = UriProvider.s0() + "/inform_against/submit";
            if (com.yy.base.g.f == false) goto L5;
            m.l("ReportRequestManager", " url %s sendReportReq json : %s", new Object[]{r1, r0});
        L5:
            HttpUtil.httpReqPostString(r1, r0, null, new C2686a(this));
        }
    }

    public interface b {
        void a(int r1, Exception r2);

        void b(j r1);
    }

    public static void a(int r1, long r2, String r4, String r5, String r6, List<String> r7, List<String> r8, List<String> r9, String r10, String r11, List<String> r12, b r13) {
        ReportParamBean r0 = new ReportParamBean();
        r0.type = r1;
        r0.reportedUid = r2;
        r0.reportedUserName = r4;
        r0.reportedAvatarUrl = r5;
        r0.reportUserName = r6;
        r0.reportPictures = r7;
        r0.reportTexts = r8;
        r0.reportAudios = r9;
        r0.ip = r11;
        r0.mac = r10;
        if (r.f(r12) == true) goto L5;
        ReportUuid r3 = new ReportUuid();
        r3.setUuids((String[]) r12.toArray(new String[0]));
        r0.extId = com.yy.base.utils.json.a.o(r3);
    L5:
        r0.makeSign();
        u.q(new RunnableC2685a(r0, r13));
    }
}
