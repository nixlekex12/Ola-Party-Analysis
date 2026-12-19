package com.bytedance.sdk.openadsdk.Wyp;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.openadsdk.Wyp.pvs.Jd;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.utils.ae;
import com.bytedance.sdk.openadsdk.utils.jlb;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class vG {
    private static volatile vG pvs;

    private vG() {
    }

    public static void Jd() {
        pvs("disk_log", false, new AnonymousClass11());
    }

    public static void icD() {
        final String r1 = "showFailLog";
        ae.vG(new AnonymousClass6(r1));
    }

    public static void icD(final cR r2) {
        if (jlb.pvs(r2) != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r2.tQ()) == true) goto L10;
        pvs("download_gecko_start", false, new AnonymousClass18(r2));
        return;
    }

    public static void icD(String r1, String r2) {
    L9:
        th = move-exception;
        Ju.pvs("StatsLogManager", th.getMessage());
        return;
    L3:
        if (TextUtils.isEmpty(r1) == false) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r2) == true) goto L15;
        final Jd r3 = Jd.icD().pvs(r1).icD(r2);     // Catch: Throwable -> L9
        mnm.NB().pvs(new AnonymousClass13(r3), false);     // Catch: Throwable -> L9
        return;
    }

    public static long pvs(File r6) {
        if (r6.isFile() == true) goto L5;
        long r0 = 0;
        File[] r7 = r6.listFiles();
        int r2 = r7.length;
        int r3 = 0;
    L7:
        if (r3 >= r2) goto L9;
        r0 = r0 + pvs(r7[r3]);
        r3 = r3 + 1;
        goto L7
    L9:
        return r0;
    L5:
        return r6.length();
    }

    public static vG pvs() {
        if (pvs != null) goto L15;
        monitor-enter(vG.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (pvs != null) goto L9;
        pvs = new vG();     // Catch: Throwable -> L11
    L9:
        monitor-exit(vG.class);     // Catch: Throwable -> L11
    L15:
        return pvs;
    }

    public static void pvs(int r2, String r3) {
        pvs(r2, r3, 0, null);
    }

    public static void pvs(final int r1, final String r2, final int r3, final String r4) {
        pvs("ipv6_req", false, new AnonymousClass16(r1, r3, r4, r2));
    }

    public static void pvs(long r11, long r13, final String r15, final int r16) {
        if (r11 != 0) goto L5;
        return;
    L5:
        long r0 = SystemClock.elapsedRealtime();
        final long r3 = r0 - r11;
        final long r5 = r0 - r13;
        final long r7 = r13 - r11;
        pvs("ad_show_cost_time", false, new AnonymousClass14(r3, r5, r7, r15, r16));
    }

    public static void pvs(final cR r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        final long r0 = System.currentTimeMillis();
        pvs("bidding_receive", false, new AnonymousClass1(r0, r4));
    }

    public static void pvs(cR r1, final long r2) {
        if (r1 != null) goto L4;
        return;
    L4:
        pvs("bidding_load", false, new AnonymousClass12(r2));
    }

    public static void pvs(final cR r2, final JSONObject r3) {
        if (jlb.pvs(r2) != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r2.tQ()) == true) goto L10;
        pvs("download_gecko_end", false, new AnonymousClass19(r2, r3));
        return;
    }

    public static void pvs(final String r2, final com.bytedance.sdk.openadsdk.icD.Jd.icD.pvs r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        pvs(r2, false, new AnonymousClass17(r3, r2));
    }

    public static void pvs(String r7, boolean r8, icD r9) {
        int r0 = com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().icD(r7);
        if (TextUtils.isEmpty(r7) == true) goto L20;
        if (r0 == 0) goto L21;
        if (r9 == null) goto L23;
        boolean r1 = true;
        if (r0 != 100) goto L10;
        boolean r10 = true;
    L11:
        if (r10 == false) goto L13;
    L17:
        if (r10 == false) goto L22;
        mnm.NB().pvs(r9, r8);
        return;
    L22:
        return;
    L13:
        if (((int) ((Math.random() * 100.0d) + 1.0d)) <= r0) goto L16;
        r1 = false;
    L16:
        r10 = r1;
        goto L17
    L10:
        r10 = false;
        goto L11
    L23:
        return;
    L21:
        return;
    }

    public static void vG(final String r2) {
        pvs("request_monitor_daily", false, new AnonymousClass15(r2));
    }

    private boolean vG(Jd r1) {
        if (r1 != null) goto L5;
        return true;
    L5:
        return false;
    }

    public void icD(final Jd r3) {
        if (vG(r3) == false) goto L5;
        return;
    L5:
        r3.pvs("show_backup_endcard");
        mnm.NB().pvs(new AnonymousClass21(this, r3));
    }

    public void icD(final String r3) {
        pvs("close_playable_test_tool", false, new AnonymousClass3(this, r3));
    }

    public void pvs(final long r10, final long r12) {
        final long r6 = r12 - r10;
        pvs("general_label", false, new AnonymousClass5(this, r10, r12, r6));
    }

    public void pvs(final Jd r3) {
        if (vG(r3) == false) goto L5;
        return;
    L5:
        r3.pvs("express_ad_render");
        mnm.NB().pvs(new AnonymousClass20(this, r3));
    }

    public void pvs(final String r3) {
        pvs("click_playable_test_tool", false, new AnonymousClass2(this, r3));
    }

    public void pvs(final String r2, final int r3, final String r4) {
        pvs("use_playable_test_tool_error", false, new AnonymousClass4(this, r2, r3, r4));
    }

    public void pvs(final String r3, final String r4) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L10;
        pvs(r3, false, new AnonymousClass8(this, r3, r4));
        return;
    }

    public void pvs(final String r3, final JSONObject r4) {
        if (r3 == null) goto L7;
        if (r4 == null) goto L8;
        pvs(r3, false, new AnonymousClass7(this, r3, r4));
        return;
    L8:
        return;
    }

    public void pvs(final JSONObject r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        Object r0 = r3.opt("device_ad_mediation_platform");
        if ((r0 instanceof String) == true) goto L7;
        return;
    L7:
        if (TextUtils.isEmpty((String) r0) == true) goto L12;
        pvs("ad_revenue", true, new AnonymousClass10(this, r3));
        return;
    }

    public void vG() {
        pvs("blind_mode_status", true, new AnonymousClass9(this));
    }
}
