package com.bytedance.sdk.openadsdk.core.act;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.browser.customtabs.c;
import androidx.browser.customtabs.d;
import androidx.browser.customtabs.m;
import androidx.browser.customtabs.o;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.openadsdk.core.model.Wyp;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.so;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.jlb;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class AdActAction {
    private long IP;
    private String Jd;
    private boolean Ju;
    private boolean Mxy;
    private String NB;
    private boolean Wyp;
    private Long bNS;
    private c cR;
    private Context icD;
    private boolean kj;
    private BindCustomTabsServiceCallback mnm;
    public o pvs;
    private boolean qh;
    private d sUS;
    private ActServiceConnection so;
    private icD vA;
    private cR vG;
    private m yiw;

    public interface BindCustomTabsServiceCallback {
        void onBindFail(int r1, String r2);

        void onBindSuccess(m r1);
    }

    public class PAGCustomTabsCallback extends c {
        final /* synthetic */ AdActAction this$0;

        public PAGCustomTabsCallback(AdActAction r1) {
            this.this$0 = r1;
        }

        @Override // androidx.browser.customtabs.c
        public void onNavigationEvent(int r13, @Nullable Bundle r14) {
            if (r13 != 1) goto L5;
            AdActAction.pvs(this.this$0, Long.valueOf(SystemClock.elapsedRealtime()));
            if (AdActAction.sUS(this.this$0) == false) goto L43;
            return;
        L43:
            if (AdActAction.pvs(this.this$0) == null) goto L60;
            JSONObject r15 = new JSONObject();
            r15.putOpt("render_type", "h5");     // Catch: Throwable -> L28
            r15.putOpt("render_type_2", 0);     // Catch: Throwable -> L28
            AdActAction.pvs(this.this$0, "load_start", r15, 0);     // Catch: Throwable -> L28
            AdActAction.icD(this.this$0, true);     // Catch: Throwable -> L28
            return;
        L60:
            return;
        L5:
            if (r13 == 2) goto L32;
            if (r13 == 3) goto L23;
            if (r13 != 6) goto L61;
            AdActAction.Wyp(this.this$0);
            if (AdActAction.qh(this.this$0) == false) goto L14;
            return;
        L14:
            if (AdActAction.pvs(this.this$0) != null) goto L16;
            return;
        L16:
            if (AdActAction.Mxy(this.this$0) == false) goto L18;
            return;
        L18:
            if (AdActAction.yiw(this.this$0) == false) goto L20;
            return;
        L20:
            if (AdActAction.so(this.this$0) == null) goto L52;
            com.bytedance.sdk.openadsdk.icD.vG.pvs(AdActAction.pvs(this.this$0), jlb.pvs(AdActAction.pvs(this.this$0)), SystemClock.elapsedRealtime() - AdActAction.so(this.this$0).longValue(), 0, 1);
            return;
        L52:
            return;
        L61:
            return;
        L23:
            if (AdActAction.Mxy(this.this$0) == false) goto L25;
            return;
        L25:
            if (AdActAction.pvs(this.this$0) == null) goto L55;
            JSONObject r16 = new JSONObject();     // Catch: Throwable -> L28
            r16.putOpt("render_type", "h5");     // Catch: Throwable -> L28
            r16.putOpt("render_type_2", 0);     // Catch: Throwable -> L28
            r16.put(RemoteMessageConst.Notification.URL, AdActAction.vG(this.this$0));     // Catch: Throwable -> L28
            r16.put("preload_h5_type", AdActAction.pvs(this.this$0).CL());     // Catch: Throwable -> L28
            AdActAction.pvs(this.this$0, "load_fail", r16, 0);     // Catch: Throwable -> L28
            AdActAction.Jd(this.this$0, true);     // Catch: Throwable -> L28
            return;
        L55:
            return;
        L32:
            if (AdActAction.yiw(this.this$0) == false) goto L34;
            return;
        L34:
            if (AdActAction.so(this.this$0) != null) goto L36;
            return;
        L36:
            if (AdActAction.pvs(this.this$0) == null) goto L58;
            long r0 = AdActAction.so(this.this$0).longValue() - SystemClock.elapsedRealtime();
            JSONObject r17 = new JSONObject();
            r17.put("first_page", true);     // Catch: Throwable -> L28
            r17.putOpt("render_type", "h5");     // Catch: Throwable -> L28
            r17.putOpt("render_type_2", 0);     // Catch: Throwable -> L28
            r17.put(RemoteMessageConst.Notification.URL, AdActAction.vG(this.this$0));     // Catch: Throwable -> L28
            r17.put("preload_h5_type", AdActAction.pvs(this.this$0).CL());     // Catch: Throwable -> L28
            AdActAction.pvs(this.this$0, "load_finish", r17, r0);     // Catch: Throwable -> L28
            AdActAction.vG(this.this$0, true);     // Catch: Throwable -> L28
            return;
        L58:
            return;
        L28:
            th = move-exception;
            Ju.pvs("AdActAction", th.getMessage());
        }
    }

    public class PAGEngagementSignalsCallback implements o {
        final /* synthetic */ AdActAction this$0;

        public PAGEngagementSignalsCallback(AdActAction r1) {
            this.this$0 = r1;
        }

        @Override // androidx.browser.customtabs.o
        public void onGreatestScrollPercentageIncreased(int r1, @NonNull Bundle r2) {
        }

        @Override // androidx.browser.customtabs.o
        public void onSessionEnded(boolean r1, @NonNull Bundle r2) {
        }

        @Override // androidx.browser.customtabs.o
        public void onVerticalScrollEvent(boolean r8, @NonNull Bundle r9) {
            AdActAction.pvs(this.this$0, System.currentTimeMillis());
            if (AdActAction.pvs(this.this$0) != null) goto L5;
            return;
        L5:
            if (AdActAction.icD(this.this$0) == true) goto L22;
            JSONObject r3 = new JSONObject();     // Catch: Throwable -> L8
            r3.put(RemoteMessageConst.Notification.URL, AdActAction.vG(this.this$0));     // Catch: Throwable -> L8
            r3.put("down_time", AdActAction.Jd(this.this$0));     // Catch: Throwable -> L8
            long r10 = System.currentTimeMillis();     // Catch: Throwable -> L8
            r3.put("up_time", r10);     // Catch: Throwable -> L8
            com.bytedance.sdk.openadsdk.icD.vG.icD(AdActAction.pvs(this.this$0), jlb.pvs(AdActAction.pvs(this.this$0)), "in_web_click", r3, r10 - AdActAction.Jd(this.this$0));     // Catch: Throwable -> L8
        L11:
            if (TextUtils.isEmpty(cR.pvs(AdActAction.NB(this.this$0), AdActAction.pvs(this.this$0))) == true) goto L17;
            long r0 = System.currentTimeMillis();
            Wyp.pvs r11 = new Wyp.pvs().icD(AdActAction.Jd(this.this$0)).pvs(r0);
            if (so.icD().pvs() == false) goto L15;
            int r1 = 1;
        L16:
            Wyp r2 = r11.icD(r1).vG(Pj.yiw(AdActAction.NB(this.this$0))).pvs(Pj.NB(AdActAction.NB(this.this$0))).icD(Pj.sUS(AdActAction.NB(this.this$0))).pvs();
            HashMap r5 = new HashMap();
            com.bytedance.sdk.openadsdk.icD.vG.pvs("click", AdActAction.pvs(this.this$0), r2, jlb.pvs(AdActAction.pvs(this.this$0)), true, r5, 2);
            goto L17
        L15:
            r1 = 2;
        L17:
            AdActAction.pvs(this.this$0, true);
            return;
        L8:
            th = move-exception;
            Ju.pvs("AdActAction", th.getMessage());
            goto L11
        }
    }

    public AdActAction(Context r2, cR r3, String r4, String r5) {
        this.vA = new AnonymousClass1(this);
        this.pvs = new PAGEngagementSignalsCallback(this);
        this.cR = new PAGCustomTabsCallback(this);
        this.icD = r2;
        this.vG = r3;
        this.Jd = r4;
        this.NB = r5;
    }

    static /* synthetic */ long Jd(AdActAction r2) {
        return r2.IP;
    }

    static /* synthetic */ boolean Jd(AdActAction r0, boolean r1) {
        r0.qh = r1;
        return r1;
    }

    static /* synthetic */ boolean Mxy(AdActAction r0) {
        return r0.qh;
    }

    static /* synthetic */ Context NB(AdActAction r0) {
        return r0.icD;
    }

    static /* synthetic */ void Wyp(AdActAction r0) {
        r0.pvs();
    }

    static /* synthetic */ d icD(AdActAction r0, d r1) {
        r0.sUS = r1;
        return r1;
    }

    static /* synthetic */ boolean icD(AdActAction r0) {
        return r0.Mxy;
    }

    static /* synthetic */ boolean icD(AdActAction r0, boolean r1) {
        r0.kj = r1;
        return r1;
    }

    static /* synthetic */ long pvs(AdActAction r0, long r1) {
        r0.IP = r1;
        return r1;
    }

    static /* synthetic */ m pvs(AdActAction r0, m r1) {
        r0.yiw = r1;
        return r1;
    }

    private com.bytedance.sdk.openadsdk.Wyp.pvs.icD pvs(int r3) {
        com.bytedance.sdk.openadsdk.Wyp.pvs.icD r0 = new com.bytedance.sdk.openadsdk.Wyp.pvs.icD();
        r0.pvs(this.Jd);
        r0.pvs(this.vG);
        r0.icD(jlb.pvs(this.vG));
        r0.pvs(r3);
        r0.pvs(false);
        r0.icD(8);
        return r0;
    }

    static /* synthetic */ ActServiceConnection pvs(AdActAction r0, ActServiceConnection r1) {
        r0.so = r1;
        return r1;
    }

    static /* synthetic */ cR pvs(AdActAction r0) {
        return r0.vG;
    }

    static /* synthetic */ Long pvs(AdActAction r0, Long r1) {
        r0.bNS = r1;
        return r1;
    }

    private void pvs() {
        ActServiceConnection r0 = this.so;     // Catch: Throwable -> L7
        if (r0 != null) goto L5;
        return;
    L5:
        this.icD.unbindService(r0);     // Catch: Throwable -> L7
        this.sUS = null;     // Catch: Throwable -> L7
        this.yiw = null;     // Catch: Throwable -> L7
        this.so = null;     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        Ju.pvs("AdActAction", th.getMessage());
    }

    private void pvs(d r5) {
        this.sUS = r5;
        this.yiw = r5.f(this.cR);
        com.bytedance.sdk.openadsdk.Wyp.pvs.icD r6 = pvs(9);
        m r0 = this.yiw;     // Catch: Throwable -> L14
        Bundle r1 = Bundle.EMPTY;     // Catch: Throwable -> L14
        if (r0.h(r1) == false) goto L9;
        boolean r2 = this.yiw.m(this.pvs, r1);     // Catch: Throwable -> L14
        r6.vG(1);     // Catch: Throwable -> L14
        pvs.pvs(1);     // Catch: Throwable -> L14
        if (r2 == false) goto L8;
        r6.Jd(1);     // Catch: Throwable -> L14
        pvs.icD(1);     // Catch: Throwable -> L14
    L10:
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r6);     // Catch: Throwable -> L14
        BindCustomTabsServiceCallback r7 = this.mnm;     // Catch: Throwable -> L14
        if (r7 == null) goto L21;
        r7.onBindSuccess(this.yiw);     // Catch: Throwable -> L14
        return;
    L21:
        return;
    L8:
        pvs.icD(0);     // Catch: Throwable -> L14
        goto L10
    L9:
        r6.vG(0);     // Catch: Throwable -> L14
        pvs.pvs(0);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        BindCustomTabsServiceCallback r3 = this.mnm;
        if (r3 == null) goto L22;
        r3.onBindFail(11, th.getMessage());
        return;
    }

    static /* synthetic */ void pvs(AdActAction r0, d r1) {
        r0.pvs(r1);
    }

    static /* synthetic */ void pvs(AdActAction r0, String r1, JSONObject r2, long r3) {
        r0.pvs(r1, r2, r3);
    }

    private void pvs(String r8, final JSONObject r9, final long r10) {
        if (this.vG != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r8) == true) goto L10;
        long r1 = System.currentTimeMillis();
        cR r3 = this.vG;
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r1, r3, jlb.pvs(r3), r8, new AnonymousClass2(this, r9, r10));
        return;
    }

    static /* synthetic */ boolean pvs(AdActAction r0, boolean r1) {
        r0.Mxy = r1;
        return r1;
    }

    static /* synthetic */ boolean qh(AdActAction r0) {
        return r0.Ju;
    }

    static /* synthetic */ boolean sUS(AdActAction r0) {
        return r0.kj;
    }

    static /* synthetic */ Long so(AdActAction r0) {
        return r0.bNS;
    }

    static /* synthetic */ String vG(AdActAction r0) {
        return r0.NB;
    }

    static /* synthetic */ boolean vG(AdActAction r0, boolean r1) {
        r0.Wyp = r1;
        return r1;
    }

    static /* synthetic */ boolean yiw(AdActAction r0) {
        return r0.Wyp;
    }

    public void pvs(BindCustomTabsServiceCallback r3) {
        this.mnm = r3;
        if (this.icD != null) goto L5;
        return;
    L5:
        if (this.vG != null) goto L18;
        return;
    L18:
        com.bytedance.sdk.openadsdk.icD.vG.pvs(pvs(8));     // Catch: Throwable -> L13
        String r4 = pvs.pvs(this.icD);     // Catch: Throwable -> L13
        if (r4 != null) goto L11;
        return;
    L11:
        ActServiceConnection r0 = new ActServiceConnection(this.vA);     // Catch: Throwable -> L13
        this.so = r0;     // Catch: Throwable -> L13
        d.a(this.icD, r4, r0);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        String r5 = th.getMessage();
        Ju.pvs("AdActAction", r5);
        BindCustomTabsServiceCallback r1 = this.mnm;
        if (r1 == null) goto L21;
        r1.onBindFail(10, r5);
        return;
    }
}
