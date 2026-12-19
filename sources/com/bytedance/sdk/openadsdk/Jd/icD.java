package com.bytedance.sdk.openadsdk.Jd;

import android.text.TextUtils;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.GeckoHubImp;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.openadsdk.Wyp.vG;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.qh;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class icD {
    private static final String[] pvs = null;

    private static class pvs {
        private static final icD pvs = null;

        static {
            pvs = new icD(null);
        }

        static /* synthetic */ icD pvs() {
            return pvs;
        }
    }

    static {
        pvs = new String[]{"gecko-pangle-sg.byteoversea.com"};
    }

    private icD() {
        GeckoHubImp.inst(mnm.pvs());     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        Ju.pvs("GeckoHub", "GeckoHubImp init error", th);
    }

    /* synthetic */ icD(AnonymousClass1 r1) {
        this();
    }

    private static String Jd() {
        String[] r0 = mnm.Jd().neB();
        if (r0 != null) goto L5;
        r0 = pvs;
    L5:
        String r1 = r0[new SecureRandom().nextInt(r0.length)];
        if (TextUtils.isEmpty(r1) == false) goto L9;
        SecureRandom r2 = new SecureRandom();
        String[] r3 = pvs;
        return r3[r2.nextInt(r3.length)];
    L9:
        return r1;
    }

    private static void icD(Map<String, cR> r2, JSONObject r3, String r4) {
        JSONObject r0 = new JSONObject();     // Catch: Throwable -> L11
        if (r3 != null) goto L5;
        r0.put("success", false);     // Catch: Throwable -> L11
        r0.put(RemoteMessageConst.MessageBody.MSG, r4);     // Catch: Throwable -> L11
        r0.put("code", 1);     // Catch: Throwable -> L11
        r3 = r0;
    L5:
        Iterator<cR> r5 = r2.values().iterator();     // Catch: Throwable -> L11
    L6:
        if (r5.hasNext() == false) goto L10;
        vG.pvs(r5.next(), r3);     // Catch: Throwable -> L11
        goto L6
    L10:
        return;
    L11:
        th = move-exception;
        Ju.pvs("GeckoHub", "upLoadStateEvent error", th);
    }

    public static icD pvs() {
        return pvs.pvs();
    }

    static /* synthetic */ void pvs(Map r0, JSONObject r1, String r2) {
        icD(r0, r1, r2);
    }

    public static void vG() {
        GeckoHubImp.setThreadPoolExecutorCallback(new AnonymousClass2());     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Ju.pvs("GeckoHub", "setThreadPoolExecutor error", th);
    }

    public ILoader icD() {
        return GeckoHubImp.inst(mnm.pvs()).getGeckoResLoader();
    L4:
        th = move-exception;
        Ju.pvs("GeckoHub", "getGeckoResLoader error", th);
        return null;
    }

    public int pvs(ILoader r2, String r3) {
        return GeckoHubImp.inst(mnm.pvs()).getResCount(r2, r3);
    L4:
        th = move-exception;
        Ju.pvs("GeckoHub", "getResCount error", th);
        return 0;
    }

    public WebResourceResponseModel pvs(ILoader r2, String r3, String r4) {
        if (r2 == null) goto L11;
        return GeckoHubImp.inst(mnm.pvs()).findResAndMsg(r2, r3, r4);
    L5:
        th = move-exception;
        Ju.pvs("GeckoHub", "findRes error", th);
        return null;
    L11:
        return null;
    }

    public void pvs(ILoader r3) {
        if (r3 == null) goto L10;
        GeckoHubImp.inst(mnm.pvs()).releaseGeckoResLoader(r3);     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        Ju.pvs("GeckoHub", "releaseGeckoResLoader error", th);
        return;
    }

    public void pvs(final Map<String, cR> r6) {
        String r0 = qh.pvs(mnm.pvs());     // Catch: Throwable -> L11
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return;
    L5:
        Iterator<cR> r1 = r6.values().iterator();     // Catch: Throwable -> L11
    L7:
        if (r1.hasNext() == false) goto L9;
        vG.icD(r1.next());     // Catch: Throwable -> L11
        goto L7
    L9:
        GeckoHubImp.setRandomHost(Jd());     // Catch: Throwable -> L11
        GeckoHubImp.inst(mnm.pvs()).preload(r0, new AnonymousClass1(this, r6), r6.keySet(), new com.bytedance.sdk.openadsdk.Jd.pvs());     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        icD(r6, null, th.toString());
        Ju.pvs("GeckoHub", "releaseGeckoResLoader error", th);
    }
}
