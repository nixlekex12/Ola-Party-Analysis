package com.bytedance.sdk.openadsdk.common;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.utils.kj;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Mxy {
    private final String Jd;
    private final Context NB;
    private final SSWebView icD;
    private final LinearLayout pvs;
    private ImageView sUS;
    private com.bytedance.sdk.openadsdk.core.widget.pvs.sUS.pvs so;
    private final cR vG;
    private ImageView yiw;

    public Mxy(Context r1, LinearLayout r2, SSWebView r3, cR r4, String r5) {
        this.NB = r1;
        this.pvs = r2;
        this.icD = r3;
        this.vG = r4;
        this.Jd = r5;
        vG();
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.core.widget.pvs.sUS.pvs icD(Mxy r0) {
        return r0.so;
    }

    static /* synthetic */ void icD(Mxy r0, String r1) {
        r0.icD(r1);
    }

    private void icD(String r9) {
        JSONObject r5 = new JSONObject();
        if (this.icD.getWebView() == null) goto L15;
        WebBackForwardList r0 = this.icD.getWebView().copyBackForwardList();     // Catch: Exception -> L17
        if (r0 == null) goto L15;
        String r1 = r0.getItemAtIndex(r0.getCurrentIndex()).getUrl();     // Catch: Exception -> L17
        if (TextUtils.isEmpty(r1) == false) goto L10;
        r1 = this.icD.getUrl();     // Catch: Exception -> L17
    L10:
        JSONObject r2 = new JSONObject();     // Catch: Exception -> L17
        r2.putOpt(RemoteMessageConst.Notification.URL, r1);     // Catch: Exception -> L17
        if (r0.getCurrentIndex() != 0) goto L13;
        int r3 = 1;
    L14:
        r2.putOpt("first_page", Integer.valueOf(r3));     // Catch: Exception -> L17
        r5.put("ad_extra_data", r2.toString());     // Catch: Exception -> L17
        goto L15
    L13:
        r3 = 0;
    L15:
        com.bytedance.sdk.openadsdk.icD.vG.pvs(System.currentTimeMillis(), this.vG, this.Jd, r9, r5, null, null);
    }

    static /* synthetic */ SSWebView pvs(Mxy r0) {
        return r0.icD;
    }

    static /* synthetic */ void pvs(Mxy r0, String r1) {
        r0.pvs(r1);
    }

    private void pvs(String r9) {
        JSONObject r5 = new JSONObject();
        if (this.icD.getWebView() == null) goto L21;
        WebBackForwardList r0 = this.icD.getWebView().copyBackForwardList();     // Catch: Exception -> L23
        if (r0 == null) goto L21;
        int r1 = r0.getCurrentIndex();     // Catch: Exception -> L23
        String r2 = r0.getItemAtIndex(r1).getUrl();     // Catch: Exception -> L23
        if (TextUtils.isEmpty(r2) == false) goto L10;
        r2 = this.icD.getUrl();     // Catch: Exception -> L23
    L10:
        String r3 = "";
        if (r9.equals("backward") == false) goto L13;
        r3 = r0.getItemAtIndex(r1 - 1).getUrl();     // Catch: Exception -> L23
    L13:
        int r6 = 1;
        if (r9.equals("forward") == false) goto L16;
        r3 = r0.getItemAtIndex(r1 + 1).getUrl();     // Catch: Exception -> L23
    L16:
        JSONObject r4 = new JSONObject();     // Catch: Exception -> L23
        r4.putOpt(RemoteMessageConst.Notification.URL, r2);     // Catch: Exception -> L23
        r4.putOpt("next_url", r3);     // Catch: Exception -> L23
        if (r0.getCurrentIndex() == 0) goto L20;
        r6 = 0;
    L20:
        r4.putOpt("first_page", Integer.valueOf(r6));     // Catch: Exception -> L23
        r5.put("ad_extra_data", r4.toString());     // Catch: Exception -> L23
    L21:
        com.bytedance.sdk.openadsdk.icD.vG.pvs(System.currentTimeMillis(), this.vG, this.Jd, r9, r5, null, null);
    }

    static /* synthetic */ Context vG(Mxy r0) {
        return r0.NB;
    }

    private void vG() {
        this.sUS = (ImageView) this.pvs.findViewById(kj.elv);
        this.yiw = (ImageView) this.pvs.findViewById(kj.tCd);
        ImageView r0 = (ImageView) this.pvs.findViewById(kj.Wby);
        ImageView r1 = (ImageView) this.pvs.findViewById(kj.MY);
        this.sUS.setOnClickListener(new AnonymousClass1(this));
        this.yiw.setOnClickListener(new AnonymousClass2(this));
        r0.setOnClickListener(new AnonymousClass3(this));
        r1.setOnClickListener(new AnonymousClass4(this));
        this.pvs.setOnClickListener(new AnonymousClass5(this));
        this.sUS.setClickable(false);
        this.yiw.setClickable(false);
        this.sUS.setColorFilter(Color.parseColor("#A8FFFFFF"), PorterDuff.Mode.ADD);
        this.yiw.setColorFilter(Color.parseColor("#A8FFFFFF"), PorterDuff.Mode.ADD);
    }

    public void icD() {
        if (this.pvs.getAlpha() != 1.0f) goto L6;
        ObjectAnimator.ofFloat(this.pvs, "alpha", new float[]{1.0f, 0.0f}).setDuration(300).start();
        return;
    }

    public void pvs() {
        if (this.pvs.getAlpha() != 0.0f) goto L6;
        ObjectAnimator.ofFloat(this.pvs, "alpha", new float[]{0.0f, 1.0f}).setDuration(300).start();
        return;
    }

    public void pvs(WebView r6, com.bytedance.sdk.openadsdk.core.widget.pvs.sUS.pvs r7) {
        this.so = r7;
        if (this.sUS == null) goto L11;
        if (r6.canGoBack() == false) goto L9;
        this.sUS.setClickable(true);     // Catch: Throwable -> L18
        this.sUS.clearColorFilter();     // Catch: Throwable -> L18
        goto L11
    L9:
        this.sUS.setClickable(false);     // Catch: Throwable -> L18
        this.sUS.setColorFilter(Color.parseColor("#A8FFFFFF"), PorterDuff.Mode.ADD);     // Catch: Throwable -> L18
    L11:
        if (this.yiw != null) goto L13;
        return;
    L13:
        if (r6.canGoForward() == false) goto L16;
        this.yiw.setClickable(true);     // Catch: Throwable -> L18
        this.yiw.clearColorFilter();     // Catch: Throwable -> L18
        return;
    L16:
        this.yiw.setClickable(false);     // Catch: Throwable -> L18
        this.yiw.setColorFilter(Color.parseColor("#A8FFFFFF"), PorterDuff.Mode.ADD);     // Catch: Throwable -> L18
        return;
    }
}
