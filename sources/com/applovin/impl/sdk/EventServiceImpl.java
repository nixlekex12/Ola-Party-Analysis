package com.applovin.impl.sdk;

import android.content.Intent;
import android.text.TextUtils;
import com.applovin.impl.kn;
import com.applovin.impl.oj;
import com.applovin.impl.qi;
import com.applovin.impl.qj;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sm;
import com.applovin.impl.t7;
import com.applovin.impl.zp;
import com.applovin.sdk.AppLovinEventService;
import com.huawei.hms.adapter.internal.CommonCode;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class EventServiceImpl implements AppLovinEventService {
    public static final List<String> ALLOW_PRE_INIT_EVENT_TYPES = null;
    private final k a;
    private final Map b;
    private final AtomicBoolean c;

    static {
        ALLOW_PRE_INIT_EVENT_TYPES = Arrays.asList(new String[]{"landing", "paused", "resumed", "cf_start", "tos_ok", "gdpr_ok"});
    }

    public EventServiceImpl(k r3) {
        this.c = new AtomicBoolean();
        this.a = r3;
        if (((Boolean) r3.a(oj.S0)).booleanValue() == false) goto L5;
        this.b = JsonUtils.toStringObjectMap((String) r3.a(qj.C, "{}"));
        return;
    L5:
        this.b = new HashMap();
        r3.b(qj.C, "{}");
    }

    private String a() {
        return ((String) this.a.a(oj.N0)) + "4.0/pix";
    }

    private Map a(t7 r4, Map r5) {
        Map r6 = CollectionUtils.map(r5);
        boolean r0 = this.a.c(oj.Q0).contains(r4.c());
        if (r0 == false) goto L5;
        String r1 = r4.c();
    L6:
        r6.put("AppLovin-Event", r1);
        if (r0 == true) goto L9;
        r6.put("AppLovin-Sub-Event", r4.c());
    L9:
        return r6;
    L5:
        r1 = "postinstall";
        goto L6
    }

    private Map a(t7 r5, boolean r6) {
        boolean r0 = this.a.c(oj.Q0).contains(r5.c());
        if (this.a.y() == null) goto L5;
        Map r7 = this.a.y().a(null, r6, false);
    L6:
        if (r0 == false) goto L8;
        String r1 = r5.c();
    L9:
        r7.put("event", r1);
        r7.put("event_id", r5.b());
        r7.put("ts", Long.toString(r5.a()));
        if (r0 == true) goto L13;
        r7.put("sub_event", r5.c());
    L13:
        return zp.a(r7);
    L8:
        r1 = "postinstall";
        goto L9
    L5:
        r7 = this.a.x().a(null, r6, false);
        goto L6
    }

    public static /* synthetic */ void a(EventServiceImpl r0, t7 r1, Map r2, boolean r3) {
        r0.a(r1, r2, r3);
    }

    private /* synthetic */ void a(t7 r5, Map r6, boolean r7) {
        Map r0 = a(r5, false);
        Map r1 = r5.d();
        if (((Boolean) this.a.a(oj.B5)).booleanValue() == false) goto L5;
    L6:
        r1.putAll(r0);
        r0 = null;
    L7:
        com.applovin.impl.sdk.network.d r8 = com.applovin.impl.sdk.network.d.b().d(b()).a(a()).b(r0).c(r1).a(a(r5, r6)).c(((Boolean) this.a.a(oj.L5)).booleanValue()).a(((Boolean) this.a.a(oj.j5)).booleanValue()).d(r7).a(qi.a.a(((Integer) this.a.a(oj.t5)).intValue())).a();
        this.a.Z().e(r8);
        return;
    L5:
        if (((Boolean) this.a.a(oj.w5)).booleanValue() == false) goto L7;
        goto L6
    }

    private String b() {
        return ((String) this.a.a(oj.M0)) + "4.0/pix";
    }

    private void c() {
        if (((Boolean) this.a.a(oj.S0)).booleanValue() == false) goto L6;
        String r0 = CollectionUtils.toJsonString(this.b, "{}");
        this.a.b(qj.C, r0);
        return;
    }

    @Override // com.applovin.sdk.AppLovinEventService
    public Map<String, Object> getSuperProperties() {
        return CollectionUtils.map(this.b);
    }

    public void maybeTrackAppOpenEvent() {
        if (this.c.compareAndSet(false, true) == false) goto L6;
        this.a.C().trackEvent("landing");
        return;
    }

    @Override // com.applovin.sdk.AppLovinEventService
    public void setSuperProperty(Object r5, String r6) {
        if (TextUtils.isEmpty(r6) == false) goto L6;
        t.h("AppLovinEventService", "Super property key cannot be null or empty");
        return;
    L6:
        if (r5 != null) goto L9;
        this.b.remove(r6);
        c();
        return;
    L9:
        List r0 = this.a.c(oj.R0);
        if (zp.a(r5, r0, this.a) == true) goto L13;
        t.h("AppLovinEventService", "Failed to set super property '" + r5 + "' for key '" + r6 + "' - valid super property types include: " + r0);
        return;
    L13:
        this.b.put(r6, zp.a(r5, this.a));
        c();
    }

    public String toString() {
        return "EventService{}";
    }

    @Override // com.applovin.sdk.AppLovinEventService
    public void trackCheckout(String r2, Map<String, String> r3) {
        Map<String, String> r4 = CollectionUtils.map(r3);
        r4.put(CommonCode.MapKey.TRANSACTION_ID, r2);
        trackEvent("checkout", r4);
    }

    @Override // com.applovin.sdk.AppLovinEventService
    public void trackEvent(String r2) {
        trackEvent(r2, new HashMap());
    }

    @Override // com.applovin.sdk.AppLovinEventService
    public void trackEvent(String r2, Map<String, String> r3) {
        trackEvent(r2, r3, null);
    }

    public void trackEvent(String r7, Map<String, String> r8, final Map<String, String> r9) {
        this.a.L();
        if (t.a() == false) goto L5;
        this.a.L().a("AppLovinEventService", "Tracking event: \"" + r7 + "\" with parameters: " + r8);
    L5:
        final t7 r0 = new t7(r7, r8, this.b);
        final boolean r10 = ALLOW_PRE_INIT_EVENT_TYPES.contains(r7);
        this.a.l0().a(new kn(this.a, r10, "submitTrackEventPostback", new c0(this, r0, r9, r10)), sm.b.f);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        this.a.L();
        if (t.a() == false) goto L12;
        this.a.L().a("AppLovinEventService", "Unable to track event: " + r0, th);
    L12:
        this.a.B().a("AppLovinEventService", "trackEvent", th);
    }

    public void trackEventSynchronously(String r6) {
        this.a.L();
        if (t.a() == false) goto L5;
        this.a.L().a("AppLovinEventService", "Tracking event: \"" + r6 + "\" synchronously");
    L5:
        t7 r0 = new t7(r6, new HashMap(), this.b);
        Map r7 = a(r0, true);
        Map r1 = r0.d();
        if (((Boolean) this.a.a(oj.B5)).booleanValue() == false) goto L8;
    L9:
        r1.putAll(r7);
        r7 = null;
    L10:
        this.a.Z().e(com.applovin.impl.sdk.network.d.b().d(b()).a(a()).b(r7).c(r1).a(a(r0, null)).c(((Boolean) this.a.a(oj.L5)).booleanValue()).a(((Boolean) this.a.a(oj.j5)).booleanValue()).a());
        return;
    L8:
        if (((Boolean) this.a.a(oj.w5)).booleanValue() == false) goto L10;
        goto L9
    }

    @Override // com.applovin.sdk.AppLovinEventService
    public void trackInAppPurchase(Intent r4, Map<String, String> r5) {
        Map<String, String> r6 = CollectionUtils.map(r5);
        r6.put("receipt_data", r4.getStringExtra("INAPP_PURCHASE_DATA"));     // Catch: Throwable -> L5
        r6.put("receipt_data_signature", r4.getStringExtra("INAPP_DATA_SIGNATURE"));     // Catch: Throwable -> L5
    L7:
        trackEvent("iap", r6);
        return;
    L5:
        th = move-exception;
        t.c("AppLovinEventService", "Unable to track in app purchase - invalid purchase intent", th);
        this.a.B().a("AppLovinEventService", "trackIAP", th);
        goto L7
    }
}
