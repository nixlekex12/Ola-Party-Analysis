package com.bytedance.sdk.openadsdk.api.init;

import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.common.vG;
import com.bytedance.sdk.openadsdk.core.Ju;
import com.bytedance.sdk.openadsdk.core.act.pvs;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.qh;
import com.bytedance.sdk.openadsdk.core.so;
import com.bytedance.sdk.openadsdk.multipro.Jd.Jd;
import com.bytedance.sdk.openadsdk.qh.icD;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.dX;
import com.bytedance.sdk.openadsdk.utils.rCZ;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class PAGInitHelper {
    public static final List<PAGSdk.PAGInitCallback> CALLBACK_LIST = null;
    public static float animationScale;

    static {
        CALLBACK_LIST = new ArrayList();
        animationScale = 1.0f;
    }

    public PAGInitHelper() {
    }

    public static void initAPM() {
        if (vG.pvs() == false) goto L11;
        return;
    L11:
        String r0 = so.icD().Jd();     // Catch: Exception -> L10
        if (TextUtils.isEmpty(r0) == false) goto L8;
        return;
    L8:
        PAGConfig r1 = new PAGConfig.Builder().appId(r0).build();     // Catch: Exception -> L10
        ApmHelper.initApm(mnm.pvs(), r1);     // Catch: Exception -> L10
        return;
    }

    public static void initAnimationScale(Context r2) {
        float r3 = Settings.System.getFloat(r2.getContentResolver(), "animator_duration_scale", 1.0f);     // Catch: Throwable -> L7
        animationScale = r3;     // Catch: Throwable -> L7
        if (r3 > 0.0f) goto L11;
        animationScale = 1.0f;     // Catch: Throwable -> L7
        return;
    L11:
        return;
    L7:
        animationScale = 1.0f;
    }

    public static void initMemoryData() {
        mnm.Jd();
        Jd.pvs("ttopenadsdk", "a", 0);
        Jd.pvs("sp_global_file", "a", 0);
        Jd.pvs("sp_global_privacy", "a", 0);
        Jd.pvs("sp_global_app_id", "a", 0);
        Jd.pvs("sp_global_icon_id", "a", 0);
        Jd.pvs(icD.pvs, "a", 0);
        Jd.pvs("tpl_fetch_model", "a", 0);
        Jd.pvs("tt_sp", "a", 0);
        Jd.pvs("tt_sdk_event_net_ad", "a", 0);
        Jd.pvs("tt_sdk_event_net_state", "a", 0);
        Jd.pvs("tt_sdk_event_net_trail", "a", 0);
        Jd.pvs("tt_sdk_event_db_ad", "a", 0);
        Jd.pvs("tt_sdk_event_db_state", "a", 0);
        Jd.pvs("tt_sdk_event_db_trail", "a", 0);
    }

    public static void maybeAsyncInitTask(final Context r4) {
        pvs.pvs(r4);
        dX.pvs();
        Pj.pvs(r4);
        pvs(r4);
        mnm.NB();
        String r0 = qh.pvs(r4);
        com.bytedance.sdk.openadsdk.core.NB.vG.icD(r0);
        com.bytedance.sdk.openadsdk.icD.pvs.Jd.pvs(r0, true);
        com.bytedance.sdk.component.adexpress.pvs.icD.icD.pvs();
        com.bytedance.sdk.openadsdk.core.video.icD.pvs.pvs().icD();
        initAnimationScale(r4);
        Ju.icD().postDelayed(new AnonymousClass1(r4), 10000);
    }

    private static void pvs(Context r2) {
        com.bytedance.sdk.openadsdk.core.vG.pvs(r2).pvs("uuid", rCZ.pvs());
    }
}
