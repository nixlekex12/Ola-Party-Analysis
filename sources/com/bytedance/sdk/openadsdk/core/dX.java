package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.jlb;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class dX implements ZhG {
    private static final Map<Integer, String> NB = null;
    String Jd;
    boolean icD;
    boolean pvs;
    private int sUS;
    String vG;

    static {
        final int r1 = 12;
        NB = new AnonymousClass1(r1);
    }

    public dX() {
        this.vG = "com.union_test.internationad";
        this.Jd = "8025677";
    }

    private JSONObject pvs(JSONObject r2, boolean r3) {
        if (r3 == false) goto L4;
        JSONObject r4 = PangleEncryptManager.encryptType4(r2, new zM(PangleEncryptConstant.CryptDataScene.BIDDING_TOKEN));
        uc.pvs(r4);
    L5:
        if (r4 == null) goto L8;
        return r4;
    L8:
        return new JSONObject();
    L4:
        r4 = com.bytedance.sdk.component.utils.pvs.pvs(r2);
        goto L5
    }

    @Override // com.bytedance.sdk.openadsdk.core.ZhG
    public ZhG Jd(int r2) {
        so.icD().sUS(r2);
        return this;
    }

    public dX Jd(String r2) {
        so.icD().pvs(r2);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ZhG
    public String Jd() {
        return BuildConfig.VERSION_NAME;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ZhG
    public ZhG NB(int r1) {
        this.sUS = r1;
        return this;
    }

    public dX NB(String r2) {
        so.icD().icD(r2);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ZhG
    public String NB() {
        return vG(null);
    }

    @Override // com.bytedance.sdk.openadsdk.core.ZhG
    public int icD() {
        return so.icD().yiw();
    }

    @Override // com.bytedance.sdk.openadsdk.core.ZhG
    public ZhG icD(int r2) {
        so.icD().icD(r2);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ZhG
    public /* synthetic */ ZhG icD(String r1) {
        return NB(r1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.ZhG
    public ZhG pvs() {
        com.bytedance.sdk.component.utils.Ju.pvs("PangleSDK-6109");
        com.bykv.vk.openvk.component.video.api.sUS.vG.pvs("PangleSDK-6109");
        com.bytedance.sdk.component.utils.Ju.icD();
        com.bytedance.sdk.component.yiw.pvs.pvs();
        com.bykv.vk.openvk.component.video.api.sUS.vG.pvs();
        com.bytedance.sdk.openadsdk.utils.zM.pvs();
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ZhG
    public ZhG pvs(int r2) {
        so.icD().NB(r2);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ZhG
    public /* synthetic */ ZhG pvs(String r1) {
        return Jd(r1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.ZhG
    public boolean pvs(String r11, int r12, String r13, String r14, String r15) {
        if (this.vG.equals(mnm.pvs().getPackageName()) == true) goto L5;
    L15:
        return false;
    L5:
        if (this.Jd.equals(so.icD().Jd()) == false) goto L15;
        if (TextUtils.isEmpty(r11) == false) goto L17;
        return false;
    L17:
        Method r0 = com.bytedance.sdk.component.utils.ZhG.pvs("com.bytedance.sdk.openadsdk.TTC3Proxy", "verityPlayable", new Class[]{String.class, Integer.TYPE, String.class, String.class, String.class});     // Catch: Throwable -> L16
        if (r0 == null) goto L14;
        r0.invoke(null, new Object[]{r11, Integer.valueOf(r12), r13, r14, r15});     // Catch: Throwable -> L16
    L14:
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ZhG
    public int sUS() {
        return so.icD().uc();
    }

    @Override // com.bytedance.sdk.openadsdk.core.ZhG
    public ZhG sUS(int r2) {
        so.icD().pvs(r2);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ZhG
    public int vG() {
        return so.icD().so();
    }

    @Override // com.bytedance.sdk.openadsdk.core.ZhG
    public ZhG vG(int r2) {
        so.icD().vG(r2);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ZhG
    public String vG(String r14) {
        jlb.Wyp("getBiddingToken");
        com.bytedance.sdk.openadsdk.core.NB.vG.pvs();
        JSONObject r2 = new JSONObject();     // Catch: Throwable -> L49
        boolean r5 = true;
        if (Ju.NB() == false) goto L6;
        int r4 = 1;
    L7:
        r2.put("is_init", r4);     // Catch: Throwable -> L49
        String r3 = mnm.Jd().Wyp();     // Catch: Throwable -> L49
        String r6 = mnm.Jd().rCZ();     // Catch: Throwable -> L49
        if (r3 == null) goto L11;
        if (r6 == null) goto L11;
        JSONObject r7 = new JSONObject();     // Catch: Throwable -> L49
        r7.put("version", r3);     // Catch: Throwable -> L49
        r7.put(RemoteMessageConst.MessageBody.PARAM, r6);     // Catch: Throwable -> L49
        r2.put("abtest", r7);     // Catch: Throwable -> L49
    L11:
        r2.put("ad_sdk_version", BuildConfig.VERSION_NAME);     // Catch: Throwable -> L49
        r2.put("package_name", jlb.NB());     // Catch: Throwable -> L49
        if (TextUtils.isEmpty(r14) == false) goto L14;
        AdSlot r15 = null;
    L15:
        r2.put("user_data", cR.pvs(r15));     // Catch: Throwable -> L49
        r2.put("ts", System.currentTimeMillis() / 1000);     // Catch: Throwable -> L49
        if (r2.toString().getBytes().length > 2680) goto L28;
        com.bytedance.sdk.openadsdk.core.settings.sUS r16 = mnm.Jd();     // Catch: Throwable -> L49
        if (r16.ae("gaid") == false) goto L20;
        r2.put("gaid", com.com.bytedance.overseas.sdk.icD.pvs.pvs().icD());     // Catch: Throwable -> L49
    L20:
        Context r1 = mnm.pvs();     // Catch: Throwable -> L49
        r2.put("apk-sign", com.bytedance.sdk.openadsdk.common.pvs.yiw());     // Catch: Throwable -> L49
        r2.put("app_set_id_scope", com.bytedance.sdk.openadsdk.core.settings.Jd.icD());     // Catch: Throwable -> L49
        r2.put("app_set_id", com.bytedance.sdk.openadsdk.core.settings.Jd.vG());     // Catch: Throwable -> L49
        r2.put("installed_source", com.bytedance.sdk.openadsdk.core.settings.Jd.Jd());     // Catch: Throwable -> L49
        r2.put("app_running_time", (System.currentTimeMillis() - Ju.pvs()) / 1000);     // Catch: Throwable -> L49
        if (com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().Mnp() == false) goto L23;
        int r8 = 1;
    L24:
        r2.put("rewardedfull_link", r8);     // Catch: Throwable -> L49
        r2.put("js_render_ver", com.bytedance.sdk.openadsdk.core.nativeexpress.Wyp.icD());     // Catch: Throwable -> L49
        r2.put("js_render_v3_ver", com.bytedance.sdk.openadsdk.core.nativeexpress.Wyp.vG());     // Catch: Throwable -> L49
        r2.put("vendor", Build.MANUFACTURER);     // Catch: Throwable -> L49
        r2.put("model", Build.MODEL);     // Catch: Throwable -> L49
        r2.put("user_agent_device", jlb.icD());     // Catch: Throwable -> L49
        r2.put("user_agent_webview", jlb.vG());     // Catch: Throwable -> L49
        r2.put("sys_compiling_time", qh.icD(r1));     // Catch: Throwable -> L49
        r2.put("screen_height", Pj.Jd(r1));     // Catch: Throwable -> L49
        r2.put("screen_width", Pj.vG(r1));     // Catch: Throwable -> L49
        r2.put("rom_version", com.bytedance.sdk.openadsdk.utils.ny.pvs());     // Catch: Throwable -> L49
        r2.put("carrier_name", com.bytedance.sdk.openadsdk.utils.ZhG.pvs());     // Catch: Throwable -> L49
        r2.put("os_version", Build.VERSION.RELEASE);     // Catch: Throwable -> L49
        r2.put("conn_type", jlb.kj(r1));     // Catch: Throwable -> L49
        if (r16.ae("boot") == false) goto L27;
        r2.put("boot", String.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime()));     // Catch: Throwable -> L49
    L27:
        com.bytedance.sdk.openadsdk.core.NB.vG.pvs(r2);     // Catch: Throwable -> L49
        int r17 = NB.size();     // Catch: Throwable -> L49
    L29:
        if (r17 <= 0) goto L34;
        if (r2.toString().getBytes().length <= 2680) goto L34;
        r2.remove(NB.get(Integer.valueOf(r17)));     // Catch: Throwable -> L49
        r17 = r17 - 1;     // Catch: Throwable -> L49
    L34:
        if (com.bytedance.sdk.openadsdk.core.settings.mnm.BiC() == true) goto L36;
    L38:
        r5 = false;
    L39:
        JSONObject r0 = pvs(r2, r5);     // Catch: Throwable -> L49
    L40:
        if (r17 <= 0) goto L45;
        if (r0.toString().getBytes().length <= 4096) goto L45;
        r2.remove(NB.get(Integer.valueOf(r17)));     // Catch: Throwable -> L49
        r0 = pvs(r2, r5);     // Catch: Throwable -> L49
        r17 = r17 - 1;     // Catch: Throwable -> L49
    L45:
        if (com.bytedance.sdk.component.utils.Ju.Jd() == false) goto L47;
        Objects.toString(r0);     // Catch: Throwable -> L49
        int r18 = r0.toString().getBytes().length;     // Catch: Throwable -> L49
    L47:
        Objects.toString(r0);     // Catch: Throwable -> L49
        return r0.toString();
    L36:
        if (com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().pvs(PangleEncryptConstant.CryptDataScene.BIDDING_TOKEN) == false) goto L38;
    L23:
        r8 = 0;
        goto L24
    L28:
        r17 = 2;
        goto L29
    L14:
        r15 = new AdSlot.Builder().setCodeId(r14).build();     // Catch: Throwable -> L49
        goto L15
    L6:
        r4 = 0;
    L49:
        return "";
    }

    @Override // com.bytedance.sdk.openadsdk.core.ZhG
    public int yiw() {
        return this.sUS;
    }
}
