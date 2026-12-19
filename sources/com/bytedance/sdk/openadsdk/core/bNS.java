package com.bytedance.sdk.openadsdk.core;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.cRf;
import com.bytedance.sdk.openadsdk.utils.jlb;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class bNS {
    private com.bytedance.sdk.openadsdk.core.icD.pvs IP;
    private final PAGNativeAd Jd;
    private com.bytedance.sdk.openadsdk.core.icD.icD Ju;
    private final com.bytedance.sdk.openadsdk.icD.yiw Mxy;
    private List<View> NB;
    private final com.bytedance.sdk.openadsdk.apiImpl.feed.pvs Wyp;
    private com.com.bytedance.overseas.sdk.pvs.vG icD;
    private final AtomicBoolean kj;
    private final com.bytedance.sdk.openadsdk.core.model.cR pvs;
    private com.bykv.vk.openvk.component.video.api.Jd.vG qh;
    private final String sUS;
    private long so;
    private final Context vG;
    private com.bytedance.sdk.openadsdk.apiImpl.feed.sUS yiw;

    private static class pvs implements View.OnLayoutChangeListener {
        private final ViewGroup icD;
        private final com.bytedance.sdk.openadsdk.icD.yiw pvs;

        public pvs(com.bytedance.sdk.openadsdk.icD.yiw r1, ViewGroup r2) {
            this.pvs = r1;
            this.icD = r2;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
            this.pvs.pvs(System.currentTimeMillis(), Gp.pvs(this.icD));
        }
    }

    public bNS(Context r3, PAGNativeAd r4, com.bytedance.sdk.openadsdk.core.model.cR r5, String r6, com.bytedance.sdk.openadsdk.apiImpl.feed.pvs r7) {
        this.NB = new ArrayList();
        this.Mxy = new com.bytedance.sdk.openadsdk.icD.yiw();
        this.kj = new AtomicBoolean(false);
        this.Jd = r4;
        this.pvs = r5;
        this.vG = r3;
        this.sUS = r6;
        this.Wyp = r7;
        if (r5.jhZ() != 4) goto L6;
        this.icD = com.com.bytedance.overseas.sdk.pvs.Jd.pvs(r3, r5, r6);
        return;
    }

    private EmptyView Jd(ViewGroup r4) {
        int r0 = 0;
    L4:
        if (r0 >= r4.getChildCount()) goto L10;
        View r1 = r4.getChildAt(r0);
        if ((r1 instanceof EmptyView) == true) goto L8;
        r0 = r0 + 1;
        goto L4
    L8:
        return (EmptyView) r1;
    L10:
        return null;
    }

    static /* synthetic */ void Jd(bNS r0) {
        r0.icD();
    }

    private EmptyView icD(@NonNull ViewGroup r3, List<View> r4, List<View> r5, @Nullable List<View> r6, com.bytedance.sdk.openadsdk.apiImpl.feed.sUS r7) {
        this.yiw = r7;
        r3.addOnLayoutChangeListener(new pvs(this.Mxy, r3));
        this.NB = r4;
        EmptyView r8 = Jd(r3);
        if (r8 != null) goto L5;
        r8 = new EmptyView(this.vG, r3);
        r3.addView(r8);
    L5:
        r8.pvs();
        r8.setRefClickViews(r5);
        if (r4 == null) goto L15;
        Iterator<View> r9 = this.NB.iterator();
    L9:
        if (r9.hasNext() == false) goto L13;
        View r10 = r9.next();
        if (r10 == null) goto L9;
        r10.setTag(520093762, Boolean.TRUE);
        goto L9
    L13:
        if (r6 == null) goto L15;
        r6.addAll(r4);
    L15:
        r8.setRefCreativeViews(r6);
        return r8;
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.core.model.cR icD(bNS r0) {
        return r0.pvs;
    }

    private void icD() {
        if (this.so <= 0) goto L6;
        com.bytedance.sdk.openadsdk.icD.vG.pvs(String.valueOf(SystemClock.elapsedRealtime() - this.so), this.pvs, this.sUS, this.Mxy);
        this.so = 0;
        return;
    }

    private void icD(ViewGroup r4) {
        this.Mxy.pvs(System.currentTimeMillis(), Gp.pvs(r4));
    }

    private void icD(ViewGroup r5, View r6) {
        if (this.kj.get() == false) goto L5;
        return;
    L5:
        this.kj.set(true);
        if ((this.Jd instanceof com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.icD) == false) goto L11;
        NativeExpressView r0 = this.Wyp.icD();
        if (r0 == null) goto L10;
        r0.so();
    L10:
        ((com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.icD) this.Jd).pvs(true);
    L11:
        this.Mxy.pvs(System.currentTimeMillis(), Gp.pvs(r5));
        this.so = SystemClock.elapsedRealtime();
        vG(r5);
        com.bytedance.sdk.openadsdk.apiImpl.feed.sUS r7 = this.yiw;
        if (r7 == null) goto L15;
        r7.pvs(this.Jd);
    L15:
        if (this.pvs.tCd() == false) goto L18;
        jlb.pvs(this.pvs, r6);
    L18:
        if (this.pvs.ig() == null) goto L21;
        this.pvs.ig().pvs().pvs(0);
        return;
    }

    private void icD(com.bytedance.sdk.openadsdk.core.icD.icD r3, com.bytedance.sdk.openadsdk.core.icD.pvs r4) {
        com.bytedance.sdk.openadsdk.apiImpl.feed.pvs r0 = this.Wyp;
        if (r0 != null) goto L5;
    L12:
        com.bytedance.sdk.openadsdk.apiImpl.feed.pvs r1 = this.Wyp;
        if (r1 != null) goto L15;
    L17:
        com.bytedance.sdk.openadsdk.apiImpl.feed.pvs r2 = this.Wyp;
        if (r2 == null) goto L21;
        r2.pvs(r4);
        this.Wyp.pvs(r3);
        return;
    L21:
        return;
    L15:
        if (r1.pvs() == null) goto L17;
        this.Wyp.pvs().setOnClickListener(r4);
        this.Wyp.pvs().setOnTouchListener(r4);
        goto L17
    L5:
        if (r0.icD() == null) goto L12;
        NativeExpressView r5 = this.Wyp.icD();
        if ((r3 instanceof com.bytedance.sdk.openadsdk.core.nativeexpress.yiw) == true) goto L9;
    L11:
        r5.setJsbLandingPageOpenListener(new AnonymousClass3(this));
        goto L12
    L9:
        if ((r4 instanceof com.bytedance.sdk.openadsdk.core.nativeexpress.sUS) == false) goto L11;
        r5.setClickListener((com.bytedance.sdk.openadsdk.core.nativeexpress.yiw) r3);
        r5.setClickCreativeListener((com.bytedance.sdk.openadsdk.core.nativeexpress.sUS) r4);
        goto L11
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.apiImpl.feed.sUS pvs(bNS r0) {
        return r0.yiw;
    }

    private void pvs(final ViewGroup r5) {
        cRf.pvs(r5, true, 5, new AnonymousClass6(this, r5), null);
    }

    private void pvs(@NonNull ViewGroup r8, @Nullable View r9) {
        HashMap r0 = new HashMap();
        r0.put("click_scence", 1);
        if (r8 == null) goto L5;
        Context r1 = com.bytedance.sdk.component.utils.icD.pvs(r8);
    L6:
        if (r1 != null) goto L9;
        r1 = this.vG;
    L9:
        if (this.pvs.OT() != 2) goto L11;
        com.bytedance.sdk.openadsdk.core.model.cR r4 = this.pvs;
        String r5 = this.sUS;
        com.bytedance.sdk.openadsdk.core.icD.icD r2 = new com.bytedance.sdk.openadsdk.core.nativeexpress.yiw(r1, r4, r5, jlb.pvs(r5));
    L12:
        this.Ju = r2;
        this.Ju.pvs(r8);
        this.Ju.pvs(this.qh);
        this.Ju.icD(r9);
        this.Ju.pvs(this.icD);
        this.Ju.pvs(this.Jd);
        this.Ju.pvs(r0);
        this.Ju.pvs(new AnonymousClass1(this));
        if (this.pvs.OT() != 2) goto L15;
        Context r3 = this.vG;
        com.bytedance.sdk.openadsdk.core.model.cR r6 = this.pvs;
        String r7 = this.sUS;
        com.bytedance.sdk.openadsdk.core.icD.pvs r10 = new com.bytedance.sdk.openadsdk.core.nativeexpress.sUS(r3, r6, r7, jlb.pvs(r7));
    L16:
        this.IP = r10;
        this.IP.pvs(r8);
        this.IP.pvs(this.qh);
        this.IP.icD(r9);
        this.IP.pvs(this.icD);
        this.IP.pvs(this.Jd);
        this.IP.pvs(r0);
        this.IP.pvs(new AnonymousClass2(this));
        return;
    L15:
        Context r11 = this.vG;
        com.bytedance.sdk.openadsdk.core.model.cR r12 = this.pvs;
        String r13 = this.sUS;
        r10 = new com.bytedance.sdk.openadsdk.core.icD.pvs(r11, r12, r13, jlb.pvs(r13));
        goto L16
    L11:
        com.bytedance.sdk.openadsdk.core.model.cR r14 = this.pvs;
        String r15 = this.sUS;
        r2 = new com.bytedance.sdk.openadsdk.core.icD.icD(r1, r14, r15, jlb.pvs(r15));
        goto L12
    L5:
        r1 = null;
        goto L6
    }

    private void pvs(@NonNull ViewGroup r3, EmptyView r4, List<View> r5, @Nullable List<View> r6) {
        com.bytedance.sdk.openadsdk.core.icD.icD r0 = this.Ju;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.IP == null) goto L10;
        r4.pvs(r5, r0);
        r4.pvs(r6, this.IP);
        pvs(this.Ju, this.IP);
        pvs(r4, r3);
        return;
    }

    private void pvs(@NonNull ViewGroup r3, List<View> r4, @Nullable List<View> r5) {
        com.bytedance.sdk.openadsdk.core.icD.icD r0 = this.Ju;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.IP == null) goto L10;
        pvs(r4, r0);
        pvs(r5, this.IP);
        pvs(this.Ju, this.IP);
        pvs(r3);
        return;
    }

    private void pvs(@NonNull ViewGroup r3, List<View> r4, List<View> r5, @Nullable List<View> r6, com.bytedance.sdk.openadsdk.apiImpl.feed.sUS r7) {
        this.yiw = r7;
        r3.addOnLayoutChangeListener(new pvs(this.Mxy, r3));
        this.NB = r4;
        pvs(r5, null);
        if (r4 == null) goto L12;
        Iterator<View> r8 = this.NB.iterator();
    L6:
        if (r8.hasNext() == false) goto L10;
        View r9 = r8.next();
        if (r9 == null) goto L6;
        r9.setTag(520093762, Boolean.TRUE);
        goto L6
    L10:
        if (r6 == null) goto L12;
        r6.addAll(r4);
    L12:
        pvs(r6, null);
    }

    private void pvs(EmptyView r2, final ViewGroup r3) {
        r2.setCallback(new AnonymousClass5(this, r3));
    }

    static /* synthetic */ void pvs(bNS r0, ViewGroup r1) {
        r0.icD(r1);
    }

    static /* synthetic */ void pvs(bNS r0, ViewGroup r1, View r2) {
        r0.icD(r1, r2);
    }

    static /* synthetic */ void pvs(bNS r0, boolean r1, ViewGroup r2) {
        r0.pvs(r1, r2);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void pvs(com.bytedance.sdk.openadsdk.core.icD.icD r3, com.bytedance.sdk.openadsdk.core.icD.pvs r4) {
        if (this.pvs.OT() != 2) goto L6;
        icD(r3, r4);
        return;
    L6:
        pvs(r4);
    }

    private void pvs(com.bytedance.sdk.openadsdk.core.icD.pvs r3) {
        if (com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().Jd(String.valueOf(this.pvs.yTz())) == false) goto L13;
        com.bytedance.sdk.openadsdk.apiImpl.feed.pvs r0 = this.Wyp;
        if (r0 != null) goto L7;
    L9:
        com.bytedance.sdk.openadsdk.apiImpl.feed.pvs r1 = this.Wyp;
        if (r1 == null) goto L22;
        r1.pvs(r3);
        return;
    L22:
        return;
    L7:
        if (r0.pvs() == null) goto L9;
        this.Wyp.pvs().setOnClickListener(r3);
        this.Wyp.pvs().setOnTouchListener(r3);
        goto L9
    L13:
        com.bytedance.sdk.openadsdk.apiImpl.feed.pvs r4 = this.Wyp;
        if (r4 != null) goto L16;
    L18:
        com.bytedance.sdk.openadsdk.apiImpl.feed.pvs r5 = this.Wyp;
        if (r5 == null) goto L23;
        r5.pvs(null);
        return;
    L23:
        return;
    L16:
        if (r4.pvs() == null) goto L18;
        PAGMediaView r6 = this.Wyp.pvs();
        com.bytedance.sdk.openadsdk.core.icD.vG r2 = new AnonymousClass4(this);
        r6.setOnClickListener(r2);
        r6.setOnTouchListener(r2);
        goto L18
    }

    private void pvs(List<View> r2, com.bytedance.sdk.openadsdk.core.icD.vG r3) {
        if (com.bytedance.sdk.component.utils.qh.icD(r2) == false) goto L10;
        Iterator<View> r4 = r2.iterator();
    L6:
        if (r4.hasNext() == false) goto L16;
        View r0 = r4.next();
        if (r0 == null) goto L6;
        r0.setOnClickListener(r3);
        r0.setOnTouchListener(r3);
        goto L6
    L16:
        return;
    }

    private void pvs(boolean r7, ViewGroup r8) {
        if (r7 == true) goto L4;
    L8:
        if (r7 == false) goto L10;
    L13:
        this.Mxy.pvs(System.currentTimeMillis(), Gp.pvs(r8));
        this.so = SystemClock.elapsedRealtime();
        return;
    L10:
        if (this.so <= 0) goto L13;
        String r9 = String.valueOf(SystemClock.elapsedRealtime() - this.so);
        this.Mxy.pvs(System.currentTimeMillis(), Gp.pvs(r8));
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r9, this.pvs, this.sUS, this.Mxy);
        this.so = 0;
        return;
    L4:
        if (this.pvs.fl() == false) goto L8;
        if (this.pvs.wS() == true) goto L8;
        this.pvs.yiw(true);
        com.bytedance.sdk.openadsdk.core.model.cR r0 = this.pvs;
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r0, this.sUS, r0.AMP());
        goto L8
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.apiImpl.feed.pvs vG(bNS r0) {
        return r0.Wyp;
    }

    private void vG(ViewGroup r11) {
        JSONObject r0 = new JSONObject();     // Catch: JSONException -> L30
        if (this.NB == null) goto L14;
        JSONArray r1 = new JSONArray();     // Catch: JSONException -> L30
        Iterator<View> r5 = this.NB.iterator();     // Catch: JSONException -> L30
    L7:
        if (r5.hasNext() == false) goto L13;
        View r6 = r5.next();     // Catch: JSONException -> L30
        if (r6 == null) goto L7;
        JSONObject r7 = new JSONObject();     // Catch: JSONException -> L30
        r7.put("width", r6.getWidth());     // Catch: Throwable -> L33
        r7.put("height", r6.getHeight());     // Catch: Throwable -> L33
        r7.put("alpha", r6.getAlpha());     // Catch: Throwable -> L33
    L12:
        r1.put(r7);     // Catch: JSONException -> L30
        goto L7
    L13:
        r0.put("image_view", r1.toString());     // Catch: JSONException -> L30
    L14:
        if (r11 == null) goto L18;
        JSONObject r2 = new JSONObject();     // Catch: JSONException -> L30
        r2.put("width", r11.getWidth());     // Catch: Throwable -> L34
        r2.put("height", r11.getHeight());     // Catch: Throwable -> L34
        r2.put("alpha", r11.getAlpha());     // Catch: Throwable -> L34
    L17:
        r0.put("root_view", r2.toString());     // Catch: JSONException -> L30
    L18:
        PAGMediaView r12 = this.Wyp.so();     // Catch: JSONException -> L30
        if (r12 == null) goto L23;
        JSONObject r3 = new JSONObject();     // Catch: JSONException -> L30
        r3.put("width", Pj.vG(this.vG, r12.getWidth()) * 1.0f);     // Catch: Throwable -> L35
        r3.put("height", Pj.vG(this.vG, r12.getHeight()) * 1.0f);     // Catch: Throwable -> L35
    L22:
        r0.put("media_view", r3.toString());     // Catch: JSONException -> L30
    L23:
        NativeExpressView r13 = this.Wyp.icD();     // Catch: JSONException -> L30
        if (r13 == null) goto L28;
        com.bytedance.sdk.openadsdk.core.model.cR r4 = this.pvs;     // Catch: JSONException -> L30
        if (r4 == null) goto L28;
        r0.put("dynamic_show_type", r4.dyT());     // Catch: JSONException -> L30
        r13.pvs(r0, this.pvs);     // Catch: JSONException -> L30
    L28:
        com.bytedance.sdk.openadsdk.icD.vG.pvs(this.pvs, this.sUS, r0);     // Catch: JSONException -> L30
        return;
    L30:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("InteractionManager", "onShowFun json error", e);
    }

    public com.bytedance.sdk.openadsdk.icD.yiw pvs() {
        return this.Mxy;
    }

    public void pvs(View r1, int r2) {
        com.bytedance.sdk.openadsdk.apiImpl.feed.sUS r3 = this.yiw;
        if (r3 == null) goto L6;
        r3.onAdClicked();
        return;
    }

    public void pvs(@NonNull ViewGroup r7, List<View> r8, List<View> r9, @Nullable List<View> r10, @Nullable View r11, com.bytedance.sdk.openadsdk.apiImpl.feed.sUS r12) {
        pvs(r7, r8, r9, r10, r12);
        pvs(r7, r11);
        pvs(r7, r9, r10);
    }

    public void pvs(com.bykv.vk.openvk.component.video.api.Jd.vG r2) {
        this.qh = r2;
        com.bytedance.sdk.openadsdk.core.icD.icD r0 = this.Ju;
        if (r0 == null) goto L5;
        r0.pvs(r2);
    L5:
        com.bytedance.sdk.openadsdk.core.icD.pvs r1 = this.IP;
        if (r1 == null) goto L9;
        r1.pvs(r2);
        return;
    }
}
