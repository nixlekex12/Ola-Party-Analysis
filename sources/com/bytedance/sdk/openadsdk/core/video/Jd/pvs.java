package com.bytedance.sdk.openadsdk.core.video.Jd;

import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bykv.vk.openvk.component.video.api.vG.vG;
import com.bytedance.sdk.component.icD.pvs.yiw;
import com.bytedance.sdk.component.so.so;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.icD.Jd.icD.Mxy;
import com.bytedance.sdk.openadsdk.icD.Jd.icD.Wyp;
import com.bytedance.sdk.openadsdk.icD.Jd.icD.kj;
import com.bytedance.sdk.openadsdk.icD.Jd.icD.qh;
import com.bytedance.sdk.openadsdk.utils.ae;
import com.bytedance.sdk.openadsdk.utils.jlb;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class pvs {
    public static final com.bykv.vk.openvk.component.video.api.NB.pvs pvs = null;

    static {
        pvs = new com.bykv.vk.openvk.component.video.pvs.pvs.icD.pvs();
    }

    private static void icD(vG r4, cR r5, AdSlot r6) {
        if (pvs(r4) == true) goto L6;
        return;
    L6:
        if (r4.Wyp() == false) goto L8;
        long r0 = r4.Mxy();
    L9:
        com.bytedance.sdk.openadsdk.Wyp.vG.pvs("load_video_start", new com.bytedance.sdk.openadsdk.icD.Jd.icD.pvs(r5, jlb.vG(r6.getDurationSlotType()), com.bytedance.sdk.openadsdk.icD.Jd.pvs.pvs.pvs(r5, null, -1, r4), new qh(r4.Ju(), r0)));
        return;
    L8:
        r0 = r4.vG();
        goto L9
    }

    private static void icD(vG r4, cR r5, AdSlot r6, long r7) {
        if (pvs(r4) == true) goto L5;
        return;
    L5:
        String r8 = jlb.vG(r6.getDurationSlotType());
        JSONObject r0 = com.bytedance.sdk.openadsdk.icD.Jd.pvs.pvs.pvs(r5, null, -1, r4);
        kj r1 = new kj();
        r1.pvs(r4.Ju());
        r1.pvs(r4.vG());
        r1.icD(r7);
        if (r4.zM() != 1) goto L8;
        long r9 = 1;
    L9:
        r1.vG(r9);
        com.bytedance.sdk.openadsdk.Wyp.vG.pvs("load_video_success", new com.bytedance.sdk.openadsdk.icD.Jd.icD.pvs(r5, r8, r0, r1));
        return;
    L8:
        r9 = 0;
        goto L9
    }

    private static void icD(vG r4, cR r5, AdSlot r6, long r7, int r9, String r10) {
        if (pvs(r4) == true) goto L5;
        return;
    L5:
        String r8 = jlb.vG(r6.getDurationSlotType());
        JSONObject r0 = com.bytedance.sdk.openadsdk.icD.Jd.pvs.pvs.pvs(r5, null, -1, r4);
        Wyp r1 = new Wyp();
        r1.pvs(r4.Ju());
        r1.pvs(r4.vG());
        r1.icD(r7);
        r1.pvs(r9);
        if (TextUtils.isEmpty(r10) == false) goto L8;
        r10 = "";
    L8:
        r1.icD(r10);
        r1.vG("");
        com.bytedance.sdk.openadsdk.icD.Jd.pvs.pvs.pvs(new com.bytedance.sdk.openadsdk.icD.Jd.icD.pvs(r5, r8, r0, r1));
    }

    public static void pvs(final vG r12, final com.bykv.vk.openvk.component.video.api.NB.pvs.InterfaceC0181pvs r13) {
        if (r12.vG() > 0) goto L7;
        if (r12.Wyp() == true) goto L7;
    L40:
        if (r13 == null) goto L43;
        r13.pvs(r12, 100);
        return;
    L43:
        return;
    L7:
        if (r12.bNS() == (-2)) goto L40;
        boolean r1 = true;
        if (r12.bNS() == 1) goto L40;
        r12.Jd(6000);
        r12.NB(6000);
        r12.sUS(6000);
        if (r12.NB("material_meta") != null) goto L14;
    L16:
        boolean r2 = false;
    L18:
        if (r12.NB("ad_slot") != null) goto L20;
    L22:
        r1 = false;
    L23:
        cR r3 = null;
        if (r2 == false) goto L27;
        if (r1 == false) goto L27;
        r3 = (cR) r12.NB("material_meta");
        AdSlot r0 = (AdSlot) r12.NB("ad_slot");
        icD(r12, r3, r0);
    L28:
        final long r4 = SystemClock.elapsedRealtime();
        final cR r6 = r3;
        final AdSlot r7 = r0;
        final com.bykv.vk.openvk.component.video.api.NB.pvs.InterfaceC0181pvs r11 = new AnonymousClass1(r13, r6, r7, r4, r12);
        if (pvs(r12.Ju()) == true) goto L34;
        if (r13 == null) goto L32;
        r13.pvs(r12, 404, "unexpected url: " + r12.Ju());
    L32:
        icD(r12, r3, r0, SystemClock.elapsedRealtime() - r4, -1, "video url is invalid");
        return;
    L34:
        final String r5 = "VideoPreload";
        so r14 = new AnonymousClass2(r5, r12, r11);
        if (ae.NB() == false) goto L38;
        ae.icD(r14);
        return;
    L38:
        r14.run();
        return;
    L27:
        r0 = null;
        goto L28
    L20:
        if ((r12.NB("ad_slot") instanceof AdSlot) == false) goto L22;
    L14:
        if ((r12.NB("material_meta") instanceof cR) == false) goto L16;
        r2 = true;
        goto L18
    }

    static /* synthetic */ void pvs(vG r0, cR r1, AdSlot r2) {
        vG(r0, r1, r2);
    }

    static /* synthetic */ void pvs(vG r0, cR r1, AdSlot r2, long r3) {
        icD(r0, r1, r2, r3);
    }

    static /* synthetic */ void pvs(vG r0, cR r1, AdSlot r2, long r3, int r5, String r6) {
        icD(r0, r1, r2, r3, r5, r6);
    }

    private static boolean pvs(vG r2) {
        if (Build.VERSION.SDK_INT < 23) goto L5;
        return true;
    L5:
        if (r2.bNS() != 0) goto L11;
        return false;
    L11:
        return true;
    }

    public static boolean pvs(String r8) {
        if (TextUtils.isEmpty(r8) == false) goto L6;
        return false;
    L6:
        if (r8.regionMatches(true, 0, "ws:", 0, 3) == false) goto L10;
        StringBuilder r0 = new StringBuilder("http:");
        int r2 = 3;
    L8:
        r0.append(r8.substring(r2));
        r8 = r0.toString();
    L13:
        if (yiw.vG(r8) == null) goto L16;
        return true;
    L16:
        return false;
    L10:
        if (r8.regionMatches(true, 0, "wss:", 0, 4) == false) goto L13;
        r0 = new StringBuilder("https:");
        r2 = 4;
        goto L8
    }

    private static void vG(vG r5, cR r6, AdSlot r7) {
        if (pvs(r5) == true) goto L5;
        return;
    L5:
        com.bytedance.sdk.openadsdk.icD.Jd.pvs.pvs.icD(new com.bytedance.sdk.openadsdk.icD.Jd.icD.pvs(r6, jlb.vG(r7.getDurationSlotType()), com.bytedance.sdk.openadsdk.icD.Jd.pvs.pvs.pvs(r6, null, -1, r5), new Mxy(r5.Ju(), r5.vG())));
    }
}
