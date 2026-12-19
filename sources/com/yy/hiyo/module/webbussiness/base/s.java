package com.yy.hiyo.module.webbussiness.base;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.webservice.StatParams;
import com.yy.webservice.WebEnvSettings;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;

/* JADX INFO: loaded from: classes8.dex */
class s implements JsEvent {

    class a implements Runnable {
        final /* synthetic */ BaseJsParam a;
        final /* synthetic */ s b;

        a(s r1, BaseJsParam r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.logger.m.l("GetLoadStatsJsEvent", "param:%s!", new Object[]{this.a.toString()});
        }
    }

    s() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0, types: [com.yy.webservice.event.IJsEventCallback] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r17, @NonNull String r18, @Nullable IJsEventCallback r19) {
        if (r19 != 0) goto L5;
        return;
    L5:
        WebEnvSettings r1 = r17.getWebEnvSettings();
        String r4 = "";
        boolean r5 = false;
        ?? r6 = -1;
        if (r1 == null) goto L20;
        String r2 = r1.url;
        if (r2 == null) goto L15;
        int r3 = r2.indexOf("?");
        if (r3 <= 0) goto L12;
        r2 = r2.substring(0, r3);
    L12:
        int r7 = r2.indexOf("#");
        if (r7 <= 0) goto L16;
        r2 = r2.substring(0, r7);
    L16:
        StatParams r8 = r1.statParams;
        boolean r9 = r8.localZipCacheHit;
        int r10 = r8.configHit;
        long r11 = r8.configLoadedTime;
        int r12 = r8.resCacheHitWhenStartLoad;
        long r13 = r8.resDownloadedTimeAfterStartLoad;
        if (r12 != 0) goto L19;
        ?? r14 = r8.resPatchDownloadTypeAfterStartLoad;
        r6 = r9;
    L21:
        BaseJsParam.DataBuilder r15 = BaseJsParam.builder().put("startTime", Long.valueOf(r17.getWebViewBeginTime())).put("reuseWeb", Boolean.valueOf(r17.isUseCacheWeb()));
        if (r1 != null) goto L24;
    L26:
        BaseJsParam.DataBuilder r16 = r15.put("preRender", Boolean.valueOf(r5)).put("uri", r2).put("hdid", com.yy.yylite.commonbase.hiido.l.a());
        if (r1 == null) goto L29;
        String r20 = r1.statParams.reqid;
    L30:
        BaseJsParam.DataBuilder r21 = r16.put("reqid", r20).put("cacheHit", Integer.valueOf(r6)).put("configHit", Integer.valueOf(r10)).put("configLoadedTime", Long.valueOf(r11)).put("resCacheHit", Integer.valueOf(r12)).put("resDownloadedTime", Long.valueOf(r13));
        if (r1 == null) goto L33;
        r4 = r1.statParams.localZipMd5;
    L33:
        BaseJsParam r22 = r21.put("zipMd5", r4).put("patchDownloadType", Integer.valueOf(r14)).put("appRunTime", Long.valueOf(SystemClock.uptimeMillis() - com.yy.base.g.k)).build();
        r19.callJs(r22);
        if (com.yy.base.env.l.E() == false) goto L37;
        com.yy.base.taskexecutor.u.q(new a(this, r22));
        return;
    L37:
        return;
    L29:
        r20 = "";
        goto L30
    L24:
        if (r1.renderMode != 1) goto L26;
        r5 = true;
        goto L26
    L19:
        r6 = r9;
        r14 = -1;
        goto L21
    L15:
        r2 = "";
        goto L16
    L20:
        r11 = -1;
        r13 = -1;
        r2 = "";
        r14 = -1;
        r10 = -1;
        r12 = -1;
        goto L21
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.c.F;
    }
}
