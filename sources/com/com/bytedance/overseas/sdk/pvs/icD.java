package com.com.bytedance.overseas.sdk.pvs;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.core.ae;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.icD.kj;
import com.bytedance.sdk.openadsdk.utils.jlb;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.api.entity.core.CommonCode;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class icD implements vG {
    protected static Boolean NB;
    protected boolean Jd;
    private boolean Mxy;
    protected cR icD;
    protected com.bytedance.sdk.openadsdk.core.model.vG pvs;
    protected final AtomicBoolean sUS;
    private final WeakReference<Context> so;
    protected String vG;
    protected int yiw;

    static {
    }

    public icD(Context r3, cR r4, String r5) {
        this.sUS = new AtomicBoolean(false);
        this.Mxy = false;
        this.so = new WeakReference(r3);
        this.icD = r4;
        this.pvs = r4.Ca();
        this.vG = r5;
        "====tag===".concat(String.valueOf(r5));
        if (mnm.pvs() != null) goto L6;
        mnm.pvs(r3);
        return;
    }

    public static void pvs(Context r2) {
        Intent r0 = new Intent("android.intent.action.VIEW");
        r0.setData(Uri.parse("market://details"));
        Iterator<ResolveInfo> r3 = r2.getPackageManager().queryIntentActivities(r0, 65536).iterator();     // Catch: Throwable -> L10
    L5:
        if (r3.hasNext() == false) goto L11;
        if (r3.next().activityInfo.packageName.equals("com.android.vending") == false) goto L5;
        NB = Boolean.TRUE;     // Catch: Throwable -> L10
        return;
    L11:
        NB = Boolean.FALSE;
        return;
    L10:
        NB = Boolean.FALSE;
        goto L11
    }

    private void pvs(Map<String, Object> r5) {
        cR r0 = this.icD;
        boolean r1 = false;
        if (r0 != null) goto L5;
    L13:
        cR r2 = this.icD;
        if (r2 != null) goto L16;
    L21:
        r5.put("can_query_install", 1);
        return;
    L16:
        if (r2.xyK() != 0) goto L21;
        if (this.yiw < 11) goto L20;
        r1 = true;
    L20:
        r5.put("dpl_probability_jump", Boolean.valueOf(r1));
        goto L21
    L5:
        if (r0.xyK() != 0) goto L13;
        cR r3 = this.icD;
        if (r3 != null) goto L9;
    L11:
        boolean r4 = false;
    L12:
        r5.put("auto_click", Boolean.valueOf(r4));
        goto L13
    L9:
        if (r3.Jd() == true) goto L11;
        r4 = true;
        goto L12
    }

    public static boolean pvs(Context r11, String r12, String r13, String r14, cR r15) {
        JSONObject r3 = new JSONObject();
        Boolean r4 = NB;     // Catch: JSONException -> L11
        if (r4 != null) goto L6;
    L8:
        String r5 = "webview";
    L9:
        r3.put("storeOpenType", r5);     // Catch: JSONException -> L11
    L14:
        if (TextUtils.isEmpty(r14) == true) goto L19;
        if (r14.contains("_landingpage") == false) goto L19;
        r14 = r14.replace("_landingpage", "");
    L19:
        if (TextUtils.isEmpty(r12) == true) goto L24;
        Intent r6 = new Intent("android.intent.action.VIEW", Uri.parse(r12));     // Catch: Throwable -> L22
        r6.setFlags(268435456);     // Catch: Throwable -> L22
        r11.startActivity(r6);     // Catch: Throwable -> L22
        com.bytedance.sdk.openadsdk.icD.vG.icD(r15, r14, "store_open", r3);     // Catch: Throwable -> L22
        r3.toString();     // Catch: Throwable -> L22
        return true;
    L24:
        if (r11 == null) goto L44;
        if (r13 == null) goto L44;
        if (TextUtils.isEmpty(r13) == true) goto L44;
        Intent r7 = new Intent("android.intent.action.VIEW");     // Catch: Throwable -> L42
        Uri r16 = Uri.parse("market://details?id=".concat(r13));     // Catch: Throwable -> L42
        r7.setData(r16);     // Catch: Throwable -> L42
        Iterator<ResolveInfo> r8 = r11.getPackageManager().queryIntentActivities(r7, 65536).iterator();     // Catch: Throwable -> L42
    L31:
        if (r8.hasNext() == false) goto L41;
        if (r8.next().activityInfo.packageName.equals("com.android.vending") == false) goto L31;
        if (r11.getPackageManager().getLaunchIntentForPackage("com.android.vending") == null) goto L31;
        Intent r9 = new Intent("android.intent.action.VIEW");     // Catch: Throwable -> L42
        r9.setData(r16);     // Catch: Throwable -> L42
        r9.setPackage("com.android.vending");     // Catch: Throwable -> L42
        if ((r11 instanceof Activity) == true) goto L39;
        r9.setFlags(268435456);     // Catch: Throwable -> L42
    L39:
        r11.startActivity(r9);     // Catch: Throwable -> L42
        r3.put("storeOpenType", "app");     // Catch: Throwable -> L42
        com.bytedance.sdk.openadsdk.icD.vG.icD(r15, r14, "store_open", r3);     // Catch: Throwable -> L42
        return true;
    L41:
        return false;
    L42:
        th = move-exception;
        ApmHelper.reportCustomError("gotoGooglePlayByPackageNameAndUrl error", "gotoGooglePlay", th);
    L44:
        return false;
    L6:
        if (r4.booleanValue() == false) goto L8;
        r5 = "app";
    L11:
        e = move-exception;
        Ju.pvs("GPDownLoader", "gotoGooglePlayByPackageNameAndUrl json error", e);
        goto L14
    }

    @Override // com.com.bytedance.overseas.sdk.pvs.vG
    public void Jd() {
        if (vG() != null) goto L6;
        return;
    L6:
        if (icD() == false) goto L11;
        this.sUS.set(true);
    L8:
        this.icD.vG(true);
        return;
    L11:
        if (pvs() == true) goto L8;
        if (NB() == true) goto L8;
        if (this.icD.Ca() == null) goto L19;
        return;
    L19:
        if (this.icD.CjQ() == null) goto L23;
        ae.pvs(vG(), this.icD.CjQ(), this.icD, jlb.pvs(this.vG), this.vG, true);
        this.icD.vG(true);
        return;
    }

    @Override // com.com.bytedance.overseas.sdk.pvs.vG
    public boolean NB() {
        this.sUS.set(true);
        if (this.pvs != null) goto L5;
        return false;
    L5:
        if (pvs(vG(), this.pvs.pvs(), this.pvs.vG()) == false) goto L9;
        return true;
    L9:
        return false;
    }

    public boolean icD() {
        com.bytedance.sdk.openadsdk.core.Jd.pvs(this.icD, this.vG, 1, null);
        if (this.icD.Zm() == null) goto L33;
        String r0 = this.icD.Zm().pvs();
        if (TextUtils.isEmpty(r0) == true) goto L27;
        Uri r1 = Uri.parse(r0);
        Intent r3 = new Intent("android.intent.action.VIEW");
        r3.setData(r1);
        jlb.icD r2 = jlb.icD(vG(), r3);
        if (r2.icD > 0) goto L9;
        JSONObject r4 = new JSONObject();
        r4.put(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, r3.toString());     // Catch: Exception -> L37
        r4.put("can_query_install", 1);     // Catch: Exception -> L37
    L26:
        com.bytedance.sdk.openadsdk.core.Jd.pvs(this.icD, this.vG, -3, r4);
    L29:
        if (this.Jd == true) goto L31;
    L32:
        this.Jd = true;
        Map<String, Object> r5 = new HashMap();
        pvs(r5);
        com.bytedance.sdk.openadsdk.icD.vG.pvs(this.icD, this.vG, "open_fallback_url", r5);
        return false;
    L31:
        if (this.sUS.get() == true) goto L32;
        return false;
    L9:
        if ((vG() instanceof Activity) == true) goto L40;
        r3.addFlags(268435456);
    L40:
        Map<String, Object> r6 = new HashMap();     // Catch: Throwable -> L20
        pvs(r6);     // Catch: Throwable -> L20
        ComponentName r7 = r3.resolveActivity(vG().getPackageManager());     // Catch: Throwable -> L20
        if (r7 == null) goto L15;
        r6.put("resolved_activity", r7.getPackageName() + "/" + r7.getClassName());     // Catch: Throwable -> L20
    L15:
        r6.put("matched_count", Integer.valueOf(r2.icD));     // Catch: Throwable -> L20
        r6.put(RemoteMessageConst.Notification.URL, r0);     // Catch: Throwable -> L20
        if (r2.pvs == null) goto L18;
        r6.put("target_component", r2.pvs.getPackageName() + "/" + r2.pvs.getClassName());     // Catch: Throwable -> L20
        r3.setComponent(r2.pvs);     // Catch: Throwable -> L20
    L18:
        com.bytedance.sdk.openadsdk.icD.vG.pvs(this.icD, this.vG, "open_url_app", r6);     // Catch: Throwable -> L20
        vG().startActivity(r3);     // Catch: Throwable -> L20
        kj.pvs().pvs(r6).pvs(this.icD, this.vG);     // Catch: Throwable -> L20
        com.bytedance.sdk.openadsdk.icD.vG.pvs("dp_start_act_success", this.icD, this.vG, r6);     // Catch: Throwable -> L20
        return true;
    L20:
        th = move-exception;
        JSONObject r8 = new JSONObject();
        r8.put("exception", th.getMessage());     // Catch: Exception -> L36
        r8.put(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, r3.toString());     // Catch: Exception -> L36
        r8.put("can_query_install", 1);     // Catch: Exception -> L36
    L23:
        com.bytedance.sdk.openadsdk.core.Jd.pvs(this.icD, this.vG, -4, r8);
        goto L29
    L27:
        cR r9 = this.icD;
        com.bytedance.sdk.openadsdk.core.Jd.pvs(r9, this.vG, -2, r9.Zm().Jd());
        goto L29
    L33:
        com.bytedance.sdk.openadsdk.core.Jd.pvs(this.icD, this.vG, -1, null);
        return false;
    }

    @Override // com.com.bytedance.overseas.sdk.pvs.vG
    public void pvs(int r1) {
        this.yiw = r1;
    }

    @Override // com.com.bytedance.overseas.sdk.pvs.vG
    public void pvs(boolean r1) {
        this.Mxy = r1;
    }

    @Override // com.com.bytedance.overseas.sdk.pvs.vG
    public boolean pvs() {
        if (this.pvs != null) goto L5;
        return false;
    L5:
        cR r0 = this.icD;
        if (r0 != null) goto L8;
    L10:
        String r1 = this.pvs.vG();
        if (TextUtils.isEmpty(r1) == false) goto L13;
    L22:
        return false;
    L13:
        if (jlb.icD(vG(), r1) == false) goto L22;
        Intent r2 = jlb.pvs(vG(), r1);
        if (r2 != null) goto L17;
        return false;
    L17:
        r2.putExtra("START_ONLY_FOR_ANDROID", true);
        vG().startActivity(r2);     // Catch: Throwable -> L20
        HashMap r3 = new HashMap();     // Catch: Throwable -> L20
        pvs(r3);     // Catch: Throwable -> L20
        com.bytedance.sdk.openadsdk.icD.vG.pvs(this.icD, this.vG, "click_open", r3);     // Catch: Throwable -> L20
        return true;
    L20:
        th = move-exception;
        Ju.pvs("GPDownLoader", th.getMessage());
        goto L22
    L8:
        if (r0.EFw() != 0) goto L10;
        return false;
    }

    public boolean pvs(Context r3, String r4, String r5) {
        return pvs(r3, r4, r5, this.vG, this.icD);
    }

    protected Context vG() {
        WeakReference<Context> r0 = this.so;
        if (r0 == null) goto L10;
        if (r0.get() == null) goto L10;
        return this.so.get();
    L10:
        return mnm.pvs();
    }
}
