package com.bytedance.sdk.openadsdk.component.reward.pvs;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.core.OT;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.zM;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class icD {
    private static final SparseArray<WeakReference<cR>> pvs = null;

    static {
        pvs = new SparseArray();
    }

    public static cR pvs(Intent r4, Bundle r5, com.bytedance.sdk.openadsdk.core.video.vG.icD r6) {
        cR r3 = null;
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L11;
        if (r4 != null) goto L27;
    L17:
        if (r5 != null) goto L29;
    L24:
        if (r3 == null) goto L26;
        r3.pvs(r3.vA(), 7);
    L26:
        return r3;
    L29:
        WeakReference<cR> r7 = pvs.get(r5.getInt("meta_tmp"));     // Catch: Throwable -> L22
        if (r7 == null) goto L24;
        r3 = r7.get();     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.RFDM", "", th);
        goto L24
    L27:
        String r8 = r4.getStringExtra("multi_process_ad_info");     // Catch: Exception -> L9
        if (r8 == null) goto L17;
        r3 = new zM(com.bytedance.sdk.openadsdk.core.model.pvs.icD(new JSONObject(r8)));     // Catch: Exception -> L9
    L9:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.RFDM", "", e);
        goto L17
    L11:
        com.bytedance.sdk.openadsdk.core.model.pvs r9 = OT.pvs().yiw();
        if (r9 == null) goto L14;
        r3 = new zM(r9);
    L14:
        if (r6 == null) goto L16;
        r6.pvs(r5);
    L16:
        OT.pvs().sUS();
        goto L17
    }

    public static void pvs(Intent r2, Activity r3, boolean r4, com.bytedance.sdk.openadsdk.core.model.pvs r5, String r6) {
        if (r3 != null) goto L19;
        r2.addFlags(268435456);
    L8:
        int r7 = 0;
    L9:
        r2.putExtra("orientation_angle", r7);
        r2.putExtra("video_is_cached", r4);
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L17;
        JSONObject r8 = r5.kj();
        if (r8 != null) goto L15;
        com.bytedance.sdk.component.utils.Ju.icD("toJsonObj return null");
        return;
    L15:
        r2.putExtra("multi_process_ad_info", r8.toString());
        r2.putExtra("multi_process_listener_key", r6);
        return;
    L17:
        OT.pvs().sUS();
        OT.pvs().pvs(r5);
        return;
    L19:
        r7 = r3.getWindowManager().getDefaultDisplay().getRotation();     // Catch: Exception -> L6
    L6:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.RFDM", "", e);
        goto L8
    }

    public static void pvs(Intent r3, pvs r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        boolean r2 = false;
        r4.ny.vG(r3.getBooleanExtra("video_is_cached", false));
        r4.sq = r3.getStringExtra("multi_process_listener_key");
        if (r3.getIntExtra("orientation_angle", 0) != 3) goto L7;
        r2 = true;
    L7:
        r4.qd = r2;
    }

    public static void pvs(Bundle r6, pvs r7) {
        if (r6 != null) goto L4;
        return;
    L4:
        r7.sq = r6.getString("multi_process_listener_key");
        r7.ny.vG(r6.getBoolean("video_is_cached", false));
        r7.ea = r6.getBoolean("is_mute");
        if (r6.getLong("video_current") <= 0) goto L7;
        r7.ny.pvs(r6.getLong("video_current", 0));
    L7:
        r7.pvs(r6.getBoolean("has_show_skip_btn"));
    }

    public static void pvs(pvs r0, Intent r1, Bundle r2) {
        pvs(r1, r0);
        pvs(r2, r0);
    }

    public static void pvs(pvs r4, Bundle r5) {
        if (r5 != null) goto L9;
        return;
    L9:
        cR r0 = r4.icD;     // Catch: Throwable -> L6
        pvs.append(r0.hashCode(), new WeakReference(r0));     // Catch: Throwable -> L6
        r5.putInt("meta_tmp", r0.hashCode());     // Catch: Throwable -> L6
        r5.putString("multi_process_listener_key", r4.sq);     // Catch: Throwable -> L6
        r5.putBoolean("video_is_cached", r4.ny.ZhG());     // Catch: Throwable -> L6
        r5.putLong("video_current", r4.ny.yiw());     // Catch: Throwable -> L6
        r5.putBoolean("is_mute", r4.ea);     // Catch: Throwable -> L6
        r5.putBoolean("has_show_skip_btn", r4.rW);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.RFDM", "onSaveInstanceState: ", th);
    }
}
