package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.bytedance.sdk.openadsdk.utils.CvL;
import java.io.File;
import java.io.FileWriter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class vG {
    private static final ConcurrentHashMap<String, icD> pvs = null;

    static {
        pvs = new ConcurrentHashMap();
    }

    private static icD icD(String r2) {
        return new icD(r2, 1);
    }

    @NonNull
    private static File icD() {
        return new File(com.bytedance.sdk.openadsdk.core.mnm.pvs().getFilesDir(), "tt_ads_conf");
    }

    @NonNull
    private static HashMap<String, icD> icD(JSONArray r4) {
        HashMap<String, icD> r0 = new HashMap();
        int r1 = 0;
    L11:
        if (r1 >= r4.length()) goto L9;
        icD r2 = pvs(r4.getJSONObject(r1));     // Catch: Exception -> L10
        if (r2 == null) goto L8;
        r0.put(r2.pvs, r2);     // Catch: Exception -> L10
    L8:
        r1 = r1 + 1;
    L9:
        return r0;
    }

    @NonNull
    public static icD pvs(String r1) {
        icD r0 = pvs.get(r1);
        if (r0 == null) goto L5;
        return r0;
    L5:
        return icD(r1);
    }

    private static icD pvs(JSONObject r1) {
        if (r1 != null) goto L6;
        return null;
    L6:
        return new icD(r1);
    }

    public static void pvs() {
        File r0 = icD();
        if (r0.exists() == false) goto L6;
        r0.delete();
        return;
    }

    @WorkerThread
    public static void pvs(JSONArray r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        File r0 = icD();
        File r1 = new File(r0.getParent(), r0.getName() + ".tmp");
        FileWriter r2 = null;
    L18:
        th = th;
    L39:
        if (r1.exists() == false) goto L41;
        r1.delete();
    L41:
        com.bytedance.sdk.openadsdk.utils.Wyp.pvs(r2);
        throw th;
    L20:
        e = e;
    L21:
        Log.e("SdkSettings.AdSlot", "saveAdSlotToLocal: ", e);     // Catch: Throwable -> L18
        if (r1.exists() == false) goto L25;
        r1.delete();
    L25:
        com.bytedance.sdk.openadsdk.utils.Wyp.pvs(r2);
    L26:
        HashMap<String, icD> r6 = icD(r5);
        if (r6.isEmpty() == true) goto L37;
        Iterator<Map.Entry<String, icD>> r7 = r6.entrySet().iterator();
    L30:
        if (r7.hasNext() == false) goto L55;
        Map.Entry<String, icD> r3 = r7.next();
        String r4 = r3.getKey();
        icD r8 = r3.getValue();
        if (r8.cRf == true) goto L33;
        pvs.put(r4, r8);
        goto L30
    L33:
        icD r9 = pvs.get(r4);
        if (r9 == null) goto L30;
        r9.SE = r8.jhZ;
        goto L30
    L55:
        return;
    L37:
        return;
    L6:
        if (r1.exists() == false) goto L8;
        r1.delete();     // Catch: Throwable -> L18 Exception -> L20
    L8:
        FileWriter r10 = new FileWriter(r1);     // Catch: Throwable -> L18 Exception -> L20
        r10.write(r5.toString());     // Catch: Throwable -> L14 Exception -> L16
        r1.renameTo(r0);     // Catch: Throwable -> L14 Exception -> L16
        CvL.pvs("tt_sdk_settings", com.bytedance.sdk.openadsdk.core.mnm.pvs()).pvs("ad_slot_conf");     // Catch: Throwable -> L14 Exception -> L16
    L11:
        if (r1.exists() == false) goto L13;
        r1.delete();
    L13:
        com.bytedance.sdk.openadsdk.utils.Wyp.pvs(r10);
    L16:
        e = e;
        r2 = r10;
    L14:
        th = th;
        r2 = r10;
        goto L39
    }

    @WorkerThread
    public static void pvs(boolean r4) {
        File r0 = icD();
        if (r0.exists() == false) goto L5;
        HashMap<String, icD> r1 = icD(new JSONArray(new String(com.bytedance.sdk.component.utils.sUS.Jd(r0))));     // Catch: Exception -> L29
        if (r1.isEmpty() == true) goto L27;
        Iterator<Map.Entry<String, icD>> r2 = r1.entrySet().iterator();     // Catch: Exception -> L29
    L17:
        if (r2.hasNext() == false) goto L47;
        Map.Entry<String, icD> r3 = r2.next();     // Catch: Exception -> L29
        String r5 = r3.getKey();     // Catch: Exception -> L29
        icD r6 = r3.getValue();     // Catch: Exception -> L29
        if (r6.cRf == false) goto L25;
        if (r4 == true) goto L25;
        icD r7 = pvs.get(r5);     // Catch: Exception -> L29
        if (r7 == null) goto L17;
        r7.SE = r6.jhZ;     // Catch: Exception -> L29
    L25:
        pvs.put(r5, r6);     // Catch: Exception -> L29
        goto L17
    L47:
        return;
    L27:
        return;
    L46:
        return;
    L5:
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L7;
        String r8 = com.bytedance.sdk.openadsdk.multipro.Jd.pvs.icD("tt_sdk_settings", "ad_slot_conf", null);
    L9:
        if (TextUtils.isEmpty(r8) == true) goto L43;
        HashMap<String, icD> r9 = icD(new JSONArray(r8));     // Catch: Exception -> L28
        if (r9.isEmpty() == true) goto L44;
        ConcurrentHashMap<String, icD> r10 = pvs;     // Catch: Exception -> L28
        r10.clear();     // Catch: Exception -> L28
        r10.putAll(r9);     // Catch: Exception -> L28
        return;
    L44:
        return;
    L45:
        return;
    L43:
        return;
    L7:
        r8 = CvL.pvs("tt_sdk_settings", com.bytedance.sdk.openadsdk.core.mnm.pvs()).pvs("ad_slot_conf", null);
        goto L9
    }
}
