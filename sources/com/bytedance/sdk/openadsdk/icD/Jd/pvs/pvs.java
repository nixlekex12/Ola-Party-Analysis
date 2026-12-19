package com.bytedance.sdk.openadsdk.icD.Jd.pvs;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bykv.vk.openvk.component.video.api.vG.vG;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.icD.Jd.icD.IP;
import com.bytedance.sdk.openadsdk.icD.Jd.icD.Jd;
import com.bytedance.sdk.openadsdk.icD.Jd.icD.Mxy;
import com.bytedance.sdk.openadsdk.icD.Jd.icD.NB;
import com.bytedance.sdk.openadsdk.icD.Jd.icD.Wyp;
import com.bytedance.sdk.openadsdk.icD.Jd.icD.bNS;
import com.bytedance.sdk.openadsdk.icD.Jd.icD.icD;
import com.bytedance.sdk.openadsdk.icD.Jd.icD.sUS;
import com.bytedance.sdk.openadsdk.icD.Jd.icD.so;
import com.bytedance.sdk.openadsdk.icD.yiw;
import com.bytedance.sdk.openadsdk.utils.jlb;
import com.bytedance.sdk.openadsdk.utils.rCZ;
import java.io.File;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class pvs {
    private static final Map<com.bykv.vk.openvk.component.video.api.icD.pvs, bNS> pvs = null;

    static {
        pvs = Collections.synchronizedMap(new WeakHashMap());
    }

    private static String Jd(vG r2) {
        return new File(r2.icD(), r2.IP()).getAbsolutePath();
    }

    public static void Jd(com.bykv.vk.openvk.component.video.api.icD.pvs r9, bNS.pvs r10) {
        if (r9 == null) goto L20;
        if (r10 == null) goto L22;
        bNS r11 = pvs.get(r9);
        if (r11 != null) goto L8;
        return;
    L8:
        vG r0 = r11.Jd();
        cR r1 = r11.NB();
        if (r0 == null) goto L21;
        if (r1 == null) goto L23;
        long r2 = r10.pvs();
        long r4 = r10.vG();
        icD r6 = new icD();
        r6.pvs(r10.icD());
        r6.icD(r4);
        r6.pvs(r10.Jd());
        r6.icD(r10.NB());
        int r5 = r11.vG();
        JSONObject r12 = pvs(r1, r11.icD(), r5, r0);
        com.bytedance.sdk.openadsdk.icD.Jd.icD.pvs r7 = new com.bytedance.sdk.openadsdk.icD.Jd.icD.pvs(r1, jlb.pvs(r1), r12, r6);
        r7.pvs(r10.Wyp());
        JSONObject r13 = new JSONObject();     // Catch: JSONException -> L15
        r13.put("duration", r2);     // Catch: JSONException -> L15
        r13.put("percent", r10.sUS());     // Catch: JSONException -> L15
        pvs(r7, "endcard_skip", r13);     // Catch: JSONException -> L15
        return;
    L15:
        e = move-exception;
        Ju.pvs("TTAD.VideoEventManager", "", e);
        return;
    L23:
        return;
    L21:
        return;
    L22:
        return;
    }

    public static void NB(com.bykv.vk.openvk.component.video.api.icD.pvs r7, bNS.pvs r8) {
        if (r7 == null) goto L25;
        if (r8 != null) goto L6;
        return;
    L6:
        if (r8.Mxy() > 0) goto L8;
        return;
    L8:
        bNS r9 = pvs.get(r7);
        if (r9 != null) goto L11;
        return;
    L11:
        vG r0 = r9.Jd();
        cR r1 = r9.NB();
        if (r0 == null) goto L26;
        if (r1 == null) goto L28;
        long r2 = r8.vG();
        com.bytedance.sdk.openadsdk.icD.Jd.icD.Ju r4 = new com.bytedance.sdk.openadsdk.icD.Jd.icD.Ju();
        r4.pvs(r8.icD());
        r4.icD(r2);
        r4.pvs(r8.Mxy());
        int r3 = r9.vG();
        JSONObject r10 = pvs(r1, r9.icD(), r3, r0);
        int r5 = r0.Jd;
        if (r5 > 0) goto L23;
    L21:
        com.bytedance.sdk.openadsdk.icD.Jd.icD.pvs r6 = new com.bytedance.sdk.openadsdk.icD.Jd.icD.pvs(r1, jlb.pvs(r1), r10, r4);
        r6.pvs(r8.Wyp());
        pvs(r6, "play_buffer");
        return;
    L23:
        r10.put("play_time", r5);     // Catch: JSONException -> L19
    L19:
        e = move-exception;
        Ju.pvs("TTAD.VideoEventManager", "", e);
        goto L21
    L28:
        return;
    L26:
        return;
    }

    static /* synthetic */ String icD(vG r0) {
        return Jd(r0);
    }

    public static void icD(com.bykv.vk.openvk.component.video.api.icD.pvs r9, bNS.pvs r10) {
        if (r9 == null) goto L33;
        if (r10 == null) goto L36;
        bNS r11 = pvs.get(r9);
        if (r11 != null) goto L8;
        return;
    L8:
        vG r0 = r11.Jd();
        cR r1 = r11.NB();
        if (r0 == null) goto L34;
        if (r1 == null) goto L37;
        long r2 = r10.pvs();
        long r4 = r10.vG();
        if (r4 > 0) goto L15;
        return;
    L15:
        if (r2 <= 0) goto L38;
        NB r6 = new NB();
        r6.pvs(r10.icD());
        r6.icD(r4);
        int r5 = r11.vG();
        JSONObject r12 = pvs(r1, r11.icD(), r5, r0);
        int r3 = r0.Jd;
        if (r3 > 0) goto L31;
    L23:
        com.bytedance.sdk.openadsdk.icD.Jd.icD.pvs r7 = new com.bytedance.sdk.openadsdk.icD.Jd.icD.pvs(r1, jlb.pvs(r1), r12, r6);
        r7.pvs(r10.Wyp());
        JSONObject r13 = new JSONObject();     // Catch: JSONException -> L26
        r13.put("duration", r2);     // Catch: JSONException -> L26
        r13.put("percent", r10.sUS());     // Catch: JSONException -> L26
        pvs(r7, "feed_continue", r13);     // Catch: JSONException -> L26
        return;
    L26:
        e = move-exception;
        Ju.pvs("TTAD.VideoEventManager", "", e);
        return;
    L31:
        r12.put("play_time", r3);     // Catch: JSONException -> L21
    L21:
        e = move-exception;
        Ju.pvs("TTAD.VideoEventManager", "", e);
        goto L23
    L38:
        return;
    L37:
        return;
    L34:
        return;
    L36:
        return;
    }

    public static void icD(com.bykv.vk.openvk.component.video.api.icD.pvs r10, bNS.pvs r11, yiw r12) {
        if (r10 == null) goto L29;
        if (r11 == null) goto L31;
        NB(r10, r11);
        bNS r0 = pvs.get(r10);
        if (r0 != null) goto L8;
        return;
    L8:
        vG r1 = r0.Jd();
        cR r2 = r0.NB();
        if (r1 == null) goto L30;
        if (r2 == null) goto L32;
        long r3 = r11.pvs();
        long r5 = r11.vG();
        sUS r7 = new sUS();
        r7.icD(r11.icD());
        r7.pvs(r5);
        r7.pvs(r11.so());
        int r6 = r0.vG();
        JSONObject r4 = pvs(r2, r0.icD(), r6, r1);
        int r8 = r1.Jd;
        if (r8 > 0) goto L27;
    L18:
        com.bytedance.sdk.openadsdk.icD.Jd.icD.pvs r9 = new com.bytedance.sdk.openadsdk.icD.Jd.icD.pvs(r2, jlb.pvs(r2), r4, r7);
        r9.pvs(r11.Wyp());
        JSONObject r13 = new JSONObject();     // Catch: JSONException -> L21
        r13.put("duration", r3);     // Catch: JSONException -> L21
        r13.put("percent", r11.sUS());     // Catch: JSONException -> L21
        pvs(r9, "feed_over", r13, r12);     // Catch: JSONException -> L21
    L23:
        pvs.remove(r10);
        return;
    L21:
        e = move-exception;
        Ju.pvs("TTAD.VideoEventManager", "", e);
        goto L23
    L27:
        r4.put("play_time", r8);     // Catch: JSONException -> L16
    L16:
        e = move-exception;
        Ju.pvs("TTAD.VideoEventManager", "", e);
        goto L18
    L32:
        return;
    L30:
        return;
    L31:
        return;
    }

    public static void icD(com.bytedance.sdk.openadsdk.icD.Jd.icD.pvs<Mxy> r1) {
        com.bytedance.sdk.openadsdk.Wyp.vG.pvs("load_video_cancel", r1);
    }

    static /* synthetic */ long pvs(vG r2) {
        return vG(r2);
    }

    public static JSONObject pvs(cR r3, String r4, int r5, vG r6) {
        JSONObject r0 = new JSONObject();
    L18:
        e = move-exception;
        Ju.pvs("TTAD.VideoEventManager", "", e);
    L20:
        return r0;
    L4:
        if (TextUtils.isEmpty(r4) == true) goto L6;
        r0.put("session_id", r4);     // Catch: JSONException -> L18
    L6:
        if (r5 <= 0) goto L8;
        r0.put("play_type", String.valueOf(r5));     // Catch: JSONException -> L18
    L8:
        if (r3 == null) goto L20;
        com.bykv.vk.openvk.component.video.api.vG.icD r7 = r3.od();     // Catch: JSONException -> L18
        if (r7 == null) goto L16;
        r0.put("video_resolution", r7.Mxy());     // Catch: JSONException -> L18
        r0.put("video_size", Long.valueOf(r7.NB()));     // Catch: JSONException -> L18
        r0.put("video_url", r7.qh());     // Catch: JSONException -> L18
        r0.put("player_type", r6.bNS());     // Catch: JSONException -> L18
        if (r6.qh() == false) goto L14;
        int r8 = 1;
    L15:
        r0.put("video_encode_type", r8);     // Catch: JSONException -> L18
        goto L16
    L14:
        r8 = 0;
    L16:
        r0.put("dp_creative_type", r3.xyK());     // Catch: JSONException -> L18
        goto L20
    }

    public static void pvs(Context r6, com.bykv.vk.openvk.component.video.api.icD.pvs r7, bNS.pvs r8, yiw r9) {
        if (r6 == null) goto L26;
        if (r7 == null) goto L27;
        if (r8 == null) goto L29;
        bNS r10 = pvs.get(r7);
        if (r10 != null) goto L9;
        return;
    L9:
        vG r11 = r10.Jd();
        cR r0 = r10.NB();
        if (r11 == null) goto L28;
        if (r0 != null) goto L14;
        return;
    L14:
        if (r8.Wyp() == true) goto L16;
        pvs(r0, r11, r8);
    L16:
        so r1 = new so();
        r1.pvs(r8.qh() ? 1 : 0);
        r1.icD(CacheDirFactory.getICacheDir(r0.LHy()).icD(r11));
        r1.pvs(SystemClock.elapsedRealtime() - r10.pvs());
        int r2 = r10.vG();
        JSONObject r12 = pvs(r0, r10.icD(), r2, r11);
        int r13 = r11.Jd;
        if (r13 > 0) goto L24;
    L22:
        com.bytedance.sdk.openadsdk.icD.Jd.icD.pvs r3 = new com.bytedance.sdk.openadsdk.icD.Jd.icD.pvs(r0, jlb.pvs(r0), r12, r1);
        r3.pvs(r8.Wyp());
        pvs(r3, "feed_play", r9);
        return;
    L24:
        r12.put("play_time", r13);     // Catch: JSONException -> L20
    L20:
        e = move-exception;
        Ju.pvs("TTAD.VideoEventManager", "", e);
        goto L22
    L28:
        return;
    L29:
        return;
    L27:
        return;
    }

    public static void pvs(com.bykv.vk.openvk.component.video.api.icD.pvs r9, bNS.pvs r10) {
        if (r9 == null) goto L33;
        if (r10 == null) goto L36;
        bNS r11 = pvs.get(r9);
        if (r11 != null) goto L8;
        return;
    L8:
        vG r0 = r11.Jd();
        cR r1 = r11.NB();
        if (r0 == null) goto L34;
        if (r1 == null) goto L37;
        long r2 = r10.pvs();
        long r4 = r10.vG();
        if (r4 > 0) goto L15;
        return;
    L15:
        if (r2 <= 0) goto L38;
        com.bytedance.sdk.openadsdk.icD.Jd.icD.yiw r6 = new com.bytedance.sdk.openadsdk.icD.Jd.icD.yiw();
        r6.pvs(r10.icD());
        r6.icD(r4);
        int r5 = r11.vG();
        JSONObject r12 = pvs(r1, r11.icD(), r5, r0);
        int r3 = r0.Jd;
        if (r3 > 0) goto L31;
    L23:
        com.bytedance.sdk.openadsdk.icD.Jd.icD.pvs r7 = new com.bytedance.sdk.openadsdk.icD.Jd.icD.pvs(r1, jlb.pvs(r1), r12, r6);
        r7.pvs(r10.Wyp());
        JSONObject r13 = new JSONObject();     // Catch: JSONException -> L26
        r13.put("duration", r2);     // Catch: JSONException -> L26
        r13.put("percent", r10.sUS());     // Catch: JSONException -> L26
        pvs(r7, "feed_pause", r13);     // Catch: JSONException -> L26
        return;
    L26:
        e = move-exception;
        Ju.pvs("TTAD.VideoEventManager", "", e);
        return;
    L31:
        r12.put("play_time", r3);     // Catch: JSONException -> L21
    L21:
        e = move-exception;
        Ju.pvs("TTAD.VideoEventManager", "", e);
        goto L23
    L38:
        return;
    L37:
        return;
    L34:
        return;
    L36:
        return;
    }

    public static void pvs(com.bykv.vk.openvk.component.video.api.icD.pvs r9, bNS.pvs r10, yiw r11) {
        if (r9 == null) goto L28;
        if (r10 == null) goto L30;
        bNS r12 = pvs.get(r9);
        if (r12 != null) goto L8;
        return;
    L8:
        vG r0 = r12.Jd();
        cR r1 = r12.NB();
        if (r0 == null) goto L29;
        if (r1 == null) goto L31;
        long r2 = r10.pvs();
        long r4 = r10.vG();
        Jd r6 = new Jd();
        r6.icD(r10.icD());
        r6.pvs(r4);
        r6.pvs(r10.yiw());
        r6.icD(r10.so());
        int r5 = r12.vG();
        JSONObject r13 = pvs(r1, r12.icD(), r5, r0);
        int r3 = r0.Jd;
        if (r3 > 0) goto L26;
    L18:
        com.bytedance.sdk.openadsdk.icD.Jd.icD.pvs r7 = new com.bytedance.sdk.openadsdk.icD.Jd.icD.pvs(r1, jlb.pvs(r1), r13, r6);
        r7.pvs(r10.Wyp());
        JSONObject r14 = new JSONObject();     // Catch: JSONException -> L21
        r14.put("duration", r2);     // Catch: JSONException -> L21
        r14.put("percent", r10.sUS());     // Catch: JSONException -> L21
        pvs(r7, "feed_break", r14, r11);     // Catch: JSONException -> L21
        return;
    L21:
        e = move-exception;
        Ju.pvs("TTAD.VideoEventManager", "", e);
        return;
    L26:
        r13.put("play_time", r3);     // Catch: JSONException -> L16
    L16:
        e = move-exception;
        Ju.pvs("TTAD.VideoEventManager", "", e);
        goto L18
    L31:
        return;
    L29:
        return;
    L30:
        return;
    }

    public static void pvs(cR r11, com.bykv.vk.openvk.component.video.api.icD.pvs r12, vG r13) {
        if (r11 == null) goto L24;
        if (r12 == null) goto L25;
        if (r13 == null) goto L26;
        String r7 = rCZ.pvs();
        boolean r8 = true;
        if (CacheDirFactory.getICacheDir(r11.LHy()).pvs(r13) == false) goto L9;
        int r9 = 1;
    L10:
        bNS r10 = new bNS(SystemClock.elapsedRealtime(), r7, r9, r13, r11);
        pvs.put(r12, r10);
        JSONObject r14 = pvs(r11, r7, r9, r13);
        String r0 = jlb.pvs(r11);
        int r1 = r13.Jd;
        if (r1 > 0) goto L22;
    L16:
        com.bytedance.sdk.openadsdk.icD.Jd.icD.pvs r2 = new com.bytedance.sdk.openadsdk.icD.Jd.icD.pvs(r11, r0, r14, null);
        if (r13.bNS() == (-1)) goto L20;
        r8 = false;
    L20:
        r2.pvs(r8);
        pvs(r2, "play_start");
        return;
    L22:
        r14.put("play_time", r1);     // Catch: JSONException -> L14
    L14:
        e = move-exception;
        Ju.pvs("TTAD.VideoEventManager", "", e);
        goto L16
    L9:
        r9 = 2;
        goto L10
    L26:
        return;
    L25:
        return;
    }

    private static void pvs(final cR r1, final vG r2, final bNS.pvs r3) {
        com.bytedance.sdk.openadsdk.Wyp.vG.pvs();
        com.bytedance.sdk.openadsdk.Wyp.vG.pvs("pangle_video_play_state", false, new AnonymousClass2(r2, r3, r1));
    }

    public static void pvs(com.bytedance.sdk.openadsdk.icD.Jd.icD.pvs<Wyp> r1) {
        com.bytedance.sdk.openadsdk.Wyp.vG.pvs("load_video_error", r1);
    }

    private static void pvs(com.bytedance.sdk.openadsdk.icD.Jd.icD.pvs r1, String r2) {
        pvs(r1, r2, null, null);
    }

    private static void pvs(com.bytedance.sdk.openadsdk.icD.Jd.icD.pvs r1, String r2, yiw r3) {
        pvs(r1, r2, null, r3);
    }

    private static void pvs(com.bytedance.sdk.openadsdk.icD.Jd.icD.pvs r1, String r2, JSONObject r3) {
        pvs(r1, r2, r3, null);
    }

    private static void pvs(final com.bytedance.sdk.openadsdk.icD.Jd.icD.pvs r6, String r7, final JSONObject r8, final yiw r9) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r8 != null) goto L7;
        r8 = new JSONObject();
    L7:
        if (r6.NB() == true) goto L9;
    L16:
        final String r4 = r7;
        com.bytedance.sdk.openadsdk.icD.vG.pvs(System.currentTimeMillis(), r6.pvs(), r6.icD(), r4, new AnonymousClass1(r6, r4, r9, r8));
        return;
    L9:
        if (TextUtils.isEmpty(r6.icD()) == true) goto L16;
        String r0 = r6.icD();
        r0.hashCode();
        if (r0.equals("stream") == false) goto L13;
    L15:
        r7 = "customer_".concat(String.valueOf(r7));
        goto L16
    L13:
        if (r0.equals("embeded_ad") == true) goto L15;
        goto L15
    }

    private static long vG(vG r4) {
        if (r4 != null) goto L6;
        return 0;
    L6:
        if (r4.qh() == false) goto L8;
        com.bykv.vk.openvk.component.video.api.vG.icD r5 = r4.rCZ();
    L9:
        if (r5 != null) goto L11;
        return 0;
    L11:
        return Double.valueOf(r5.sUS() * 1000.0d).longValue();
    L8:
        r5 = r4.uc();
        goto L9
    }

    public static void vG(com.bykv.vk.openvk.component.video.api.icD.pvs r10, bNS.pvs r11) {
        if (r10 == null) goto L29;
        if (r11 == null) goto L31;
        bNS r0 = pvs.get(r10);
        if (r0 != null) goto L8;
        return;
    L8:
        vG r1 = r0.Jd();
        cR r2 = r0.NB();
        if (r1 == null) goto L30;
        if (r2 == null) goto L32;
        long r3 = r11.pvs();
        long r5 = r11.vG();
        IP r7 = new IP(r11.kj());
        r7.pvs(r11.icD());
        r7.icD(r5);
        int r6 = r0.vG();
        JSONObject r4 = pvs(r2, r0.icD(), r6, r1);
        int r8 = r1.Jd;
        if (r8 > 0) goto L25;
    L18:
        com.bytedance.sdk.openadsdk.icD.Jd.icD.pvs r9 = new com.bytedance.sdk.openadsdk.icD.Jd.icD.pvs(r2, jlb.pvs(r2), r4, r7);
        r9.pvs(r11.Wyp());
        JSONObject r12 = new JSONObject();     // Catch: JSONException -> L21
        r12.put("duration", r3);     // Catch: JSONException -> L21
        r12.put("percent", r11.sUS());     // Catch: JSONException -> L21
        pvs(r9, "play_error", r12);     // Catch: JSONException -> L21
    L23:
        pvs.remove(r10);
        return;
    L21:
        e = move-exception;
        Ju.pvs("TTAD.VideoEventManager", "", e);
        goto L23
    L25:
        r4.put("play_time", r8);     // Catch: JSONException -> L16
    L16:
        e = move-exception;
        Ju.pvs("TTAD.VideoEventManager", "", e);
        goto L18
    L32:
        return;
    L30:
        return;
    L31:
        return;
    }
}
