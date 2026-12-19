package com.bytedance.sdk.openadsdk.qh;

import android.content.Context;
import android.location.Address;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.qh;
import com.bytedance.sdk.openadsdk.utils.jlb;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class icD implements com.bytedance.sdk.component.yiw.vG.icD {
    public static String pvs = "sp_multi_ttadnet_config";
    private final Context icD;

    static {
    }

    public icD(Context r1) {
        this.icD = r1;
    }

    @Override // com.bytedance.sdk.component.yiw.vG.icD
    public int Jd() {
        return BuildConfig.VERSION_CODE;
    }

    @Override // com.bytedance.sdk.component.yiw.vG.icD
    public String NB() {
        return qh.pvs(this.icD);
    }

    @Override // com.bytedance.sdk.component.yiw.vG.icD
    public String icD() {
        return "pangle_sdk";
    }

    @Override // com.bytedance.sdk.component.yiw.vG.icD
    public int pvs() {
        return Integer.parseInt("1371");
    }

    @Override // com.bytedance.sdk.component.yiw.vG.icD
    public Address pvs(Context r1) {
        return null;
    }

    @Override // com.bytedance.sdk.component.yiw.vG.icD
    public String pvs(Context r1, String r2, String r3) {
        return com.bytedance.sdk.openadsdk.multipro.Jd.pvs.icD(pvs, r2, r3);
    }

    @Override // com.bytedance.sdk.component.yiw.vG.icD
    public void pvs(Context r3, Map<String, ?> r4) {
        if (r4 != null) goto L24;
        return;
    L24:
        Iterator<Map.Entry<String, ?>> r5 = r4.entrySet().iterator();     // Catch: Throwable -> L23
    L4:
        if (r5.hasNext() == false) goto L44;
        Map.Entry<String, ?> r6 = r5.next();     // Catch: Throwable -> L23
        Object r0 = r6.getValue();     // Catch: Throwable -> L23
        if ((r0 instanceof Integer) == true) goto L8;
        if ((r0 instanceof Long) == true) goto L11;
        if ((r0 instanceof Float) == true) goto L14;
        if ((r0 instanceof Boolean) == true) goto L17;
        if ((r0 instanceof String) == false) goto L4;
        com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs(pvs, r6.getKey(), (String) r0);     // Catch: Throwable -> L23
        goto L4
    L17:
        com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs(pvs, r6.getKey(), (Boolean) r0);     // Catch: Throwable -> L23
        goto L4
    L14:
        com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs(pvs, r6.getKey(), (Float) r0);     // Catch: Throwable -> L23
        goto L4
    L11:
        com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs(pvs, r6.getKey(), (Long) r0);     // Catch: Throwable -> L23
        goto L4
    L8:
        com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs(pvs, r6.getKey(), (Integer) r0);     // Catch: Throwable -> L23
        goto L4
    L44:
        return;
    }

    @Override // com.bytedance.sdk.component.yiw.vG.icD
    public String[] sUS() {
        String[] r4 = {"tnc16-useast1a.isnssdk.com", "tnc16-useast1a.byteoversea.com", "tnc16-alisg.isnssdk.com", "tnc16-alisg.byteoversea.com"};
        String r5 = mnm.Jd().OhP();
        if (TextUtils.isEmpty(r5) == false) goto L5;
        int r6 = jlb.mnm();
        if (r6 == 2) goto L15;
        if (r6 == 1) goto L15;
        return r4;
    L15:
        return new String[]{"tnc16-alisg.isnssdk.com", "tnc16-alisg.byteoversea.com", "tnc16-useast1a.isnssdk.com", "tnc16-useast1a.byteoversea.com"};
    L5:
        if ("SG".equals(r5) == true) goto L9;
        if ("CN".equals(r5) == true) goto L9;
        return r4;
    L9:
        return new String[]{"tnc16-alisg.isnssdk.com", "tnc16-alisg.byteoversea.com", "tnc16-useast1a.isnssdk.com", "tnc16-useast1a.byteoversea.com"};
    }

    @Override // com.bytedance.sdk.component.yiw.vG.icD
    public String vG() {
        return "android";
    }
}
