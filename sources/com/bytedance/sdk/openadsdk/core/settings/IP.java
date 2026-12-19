package com.bytedance.sdk.openadsdk.core.settings;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.ny;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.dyT;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.ZhG;
import com.bytedance.sdk.openadsdk.utils.jlb;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class IP extends com.bytedance.sdk.component.so.so {
    private final Ju icD;
    private final pvs pvs;
    private final Set<NB> vG;

    public interface pvs {
        void pvs(boolean r1);
    }

    public IP(pvs r2, Ju r3, NB... r4) {
        super("SetF");
        HashSet r0 = new HashSet();
        this.vG = r0;
        this.pvs = r2;
        this.icD = r3;
        r0.addAll(Arrays.asList(r4));
    }

    private JSONObject icD(JSONObject r1) {
        return com.bytedance.sdk.component.utils.pvs.pvs(r1);
    }

    static /* synthetic */ pvs pvs(IP r0) {
        return r0.pvs;
    }

    public static JSONObject pvs(int r9) {
        JSONObject r3 = new JSONObject();
        sUS r4 = com.bytedance.sdk.openadsdk.core.mnm.Jd();     // Catch: Exception -> L26
        r3.put("model", Build.MODEL);     // Catch: Exception -> L26
        r3.put("device_city", jlb.bNS());     // Catch: Exception -> L26
        if (r4.ae("gaid") == false) goto L6;
        r3.put("gaid", com.com.bytedance.overseas.sdk.icD.pvs.pvs().icD());     // Catch: Exception -> L26
    L6:
        r3.put("gdpr", com.bytedance.sdk.openadsdk.core.so.icD().so());     // Catch: Exception -> L26
        r3.put("coppa", com.bytedance.sdk.openadsdk.core.so.icD().yiw());     // Catch: Exception -> L26
        r3.put("ccpa", com.bytedance.sdk.openadsdk.core.so.icD().uc());     // Catch: Exception -> L26
        if (r4.ae("mcc") == false) goto L9;
        r3.put("mcc", ZhG.icD());     // Catch: Exception -> L26
    L9:
        Context r1 = com.bytedance.sdk.openadsdk.core.mnm.pvs();     // Catch: Exception -> L26
        r3.put("conn_type", jlb.yiw(r9));     // Catch: Exception -> L26
        int r5 = 1;
        r3.put("os", 1);     // Catch: Exception -> L26
        r3.put("oversea_version_type", 1);     // Catch: Exception -> L26
        r3.put("os_version", Build.VERSION.RELEASE);     // Catch: Exception -> L26
        r3.put("aos_api_level", Build.VERSION.SDK_INT);     // Catch: Exception -> L26
        r3.put(HianalyticsBaseData.SDK_VERSION, BuildConfig.VERSION_NAME);     // Catch: Exception -> L26
        r3.put("language", com.bytedance.sdk.openadsdk.core.qh.pvs());     // Catch: Exception -> L26
        r3.put("time_zone", jlb.cR());     // Catch: Exception -> L26
        r3.put("package_name", jlb.NB());     // Catch: Exception -> L26
        if (jlb.pvs() == true) goto L13;
        r5 = 2;
    L13:
        r3.put("position", r5);     // Catch: Exception -> L26
        r3.put("app_version", jlb.yiw());     // Catch: Exception -> L26
        r3.put("vendor", Build.MANUFACTURER);     // Catch: Exception -> L26
        r3.put("uuid", com.bytedance.sdk.openadsdk.core.qh.vG(r1));     // Catch: Exception -> L26
        String r10 = com.bytedance.sdk.openadsdk.core.so.icD().Jd();     // Catch: Exception -> L26
        if (r10 == null) goto L16;
        r3.put(HiAnalyticsConstant.BI_KEY_APP_ID, r10);     // Catch: Exception -> L26
    L16:
        long r6 = System.currentTimeMillis() / 1000;     // Catch: Exception -> L26
        r3.put("ts", r6);     // Catch: Exception -> L26
        String r7 = "";
        if (r10 == null) goto L19;
        r7 = r10.concat(String.valueOf(r6)).concat(BuildConfig.VERSION_NAME);     // Catch: Exception -> L26
    L19:
        r3.put("req_sign", com.bytedance.sdk.component.utils.NB.pvs(r7));     // Catch: Exception -> L26
        r3.put("tcstring", mnm.vG(r1));     // Catch: Exception -> L26
        r3.put("tcf_gdpr", mnm.icD(r1));     // Catch: Exception -> L26
        r3.put("lmt", DeviceUtils.vG());     // Catch: Exception -> L26
        r3.put("locale_language", DeviceUtils.Jd());     // Catch: Exception -> L26
        r3.put("channel", "main");     // Catch: Exception -> L26
        JSONObject r11 = r4.NB();     // Catch: Exception -> L26
        if (r11 == null) goto L22;
        r3.put("digest", r11);     // Catch: Exception -> L26
    L22:
        r3.put("data_time", r4.sUS());     // Catch: Exception -> L26
        r3.put("app_set_id_scope", Jd.icD());     // Catch: Exception -> L26
        r3.put("app_set_id", Jd.vG());     // Catch: Exception -> L26
        r3.put("installed_source", Jd.Jd());     // Catch: Exception -> L26
        if (r4.ae("gaid") == false) goto L25;
        r3.put("did", com.bytedance.sdk.openadsdk.core.qh.pvs(com.bytedance.sdk.openadsdk.core.mnm.pvs()));     // Catch: Exception -> L26
    L25:
        return r3;
    }

    static /* synthetic */ void pvs(IP r0, String r1, Map r2) {
        r0.pvs(r1, r2);
    }

    private void pvs(String r6, Map<String, String> r7) {
        int r0 = 1;
        if (TextUtils.isEmpty(r6) == true) goto L17;
        if (r7 == null) goto L17;
        HashMap r1 = new HashMap();     // Catch: Throwable -> L19
        Iterator<Map.Entry<String, String>> r8 = r7.entrySet().iterator();     // Catch: Throwable -> L19
    L8:
        if (r8.hasNext() == false) goto L12;
        Map.Entry<String, String> r2 = r8.next();     // Catch: Throwable -> L19
        String r3 = r2.getKey();     // Catch: Throwable -> L19
        if (r3 == null) goto L8;
        r1.put(r3.toLowerCase(Locale.US), r2.getValue());     // Catch: Throwable -> L19
        goto L8
    L12:
        int r9 = Integer.parseInt((String) r1.get("active-control"));     // Catch: Throwable -> L19
        long r4 = Long.parseLong((String) r1.get("ts"));     // Catch: Throwable -> L19
        String r5 = (String) r1.get("pst");     // Catch: Throwable -> L19
        String r10 = com.bykv.vk.openvk.component.video.api.sUS.icD.pvs(r6 + r9 + r4);     // Catch: Throwable -> L19
        if (r10 == null) goto L17;
        if (r10.equalsIgnoreCase(r5) == false) goto L17;
        r0 = r9;
    L17:
        kj.pvs(r0);
    }

    public static boolean pvs() {
        return BinderPoolService.pvs;
    }

    public boolean pvs(@NonNull JSONObject r3) {
        this.icD.pvs(r3);
        Iterator<NB> r0 = this.vG.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        NB r1 = r0.next();
        if (r1 == null) goto L4;
        r1.pvs(r3);
        goto L4
    L9:
        return this.icD.vG;
    }

    @Override // java.lang.Runnable
    public void run() {
        int r0 = ny.pvs(com.bytedance.sdk.openadsdk.core.mnm.pvs(), 0);
        if (r0 != 0) goto L6;
        this.pvs.pvs(false);
        return;
    L6:
        final com.bytedance.sdk.openadsdk.Wyp.pvs.NB r1 = new com.bytedance.sdk.openadsdk.Wyp.pvs.NB(1);
        JSONObject r2 = pvs(r0);
        com.bytedance.sdk.component.yiw.icD.Jd r3 = com.bytedance.sdk.openadsdk.qh.vG.pvs().icD().icD();
        String r4 = com.bytedance.sdk.openadsdk.NB.Jd.pvs(r3, jlb.Jd("/api/ad/union/sdk/settings/"));     // Catch: Exception -> L9
        r3.icD(r4);     // Catch: Exception -> L9
        r3.icD("User-Agent", jlb.vG());     // Catch: Exception -> L9
        r1.pvs(r4);     // Catch: Exception -> L9
    L10:
        String r5 = icD(r2).toString();
        if (com.bytedance.sdk.openadsdk.core.mnm.Jd().BSi() == true) goto L13;
    L15:
        r3.pvs(r5, com.bytedance.sdk.openadsdk.core.mnm.Jd().cR());
        r1.pvs(r3.vG()).pvs();
        r3.pvs(6);
        r3.pvs("setting");
        r3.pvs(new AnonymousClass1(this, r1));
        DeviceUtils.qh();
        return;
    L13:
        if (dyT.pvs().yiw() != 1) goto L15;
        jlb.pvs("Pangle_Debug_Mode", r5, com.bytedance.sdk.openadsdk.core.mnm.pvs());
        goto L15
    }
}
