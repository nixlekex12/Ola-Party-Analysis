package com.bytedance.sdk.openadsdk.icD.pvs;

/* JADX INFO: loaded from: classes2.dex */
public class pvs {
    public static final icD Jd = null;
    public static final icD NB = null;
    public static final icD icD = null;
    public static final icD pvs = null;
    public static final icD sUS = null;
    public static final icD vG = null;

    static {
        pvs = new icD(0);
        icD = new icD(1);
        vG = new icD(2);
        Jd = new icD(0);
        NB = new icD(1);
        sUS = new icD(2);
    }

    public static void icD() {
        com.bytedance.sdk.openadsdk.Wyp.vG.icD("net_upload_monitor", com.bytedance.sdk.openadsdk.multipro.Jd.pvs.icD("tt_sdk_event_net_ad", "tt_sdk_event_net_ad", ""));     // Catch: Throwable -> L5
        com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs("tt_sdk_event_net_ad");     // Catch: Throwable -> L5
        com.bytedance.sdk.openadsdk.Wyp.vG.icD("net_upload_monitor", com.bytedance.sdk.openadsdk.multipro.Jd.pvs.icD("tt_sdk_event_net_state", "tt_sdk_event_net_state", ""));     // Catch: Throwable -> L5
        com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs("tt_sdk_event_net_state");     // Catch: Throwable -> L5
        com.bytedance.sdk.openadsdk.Wyp.vG.icD("net_upload_monitor", com.bytedance.sdk.openadsdk.multipro.Jd.pvs.icD("tt_sdk_event_net_trail", "tt_sdk_event_net_trail", ""));     // Catch: Throwable -> L5
        com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs("tt_sdk_event_net_trail");     // Catch: Throwable -> L5
        com.bytedance.sdk.openadsdk.Wyp.vG.icD("db_upload_monitor", com.bytedance.sdk.openadsdk.multipro.Jd.pvs.icD("tt_sdk_event_db_ad", "tt_sdk_event_db_ad", ""));     // Catch: Throwable -> L5
        com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs("tt_sdk_event_db_ad");     // Catch: Throwable -> L5
        com.bytedance.sdk.openadsdk.Wyp.vG.icD("db_upload_monitor", com.bytedance.sdk.openadsdk.multipro.Jd.pvs.icD("tt_sdk_event_db_state", "tt_sdk_event_db_state", ""));     // Catch: Throwable -> L5
        com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs("tt_sdk_event_db_state");     // Catch: Throwable -> L5
        com.bytedance.sdk.openadsdk.Wyp.vG.icD("db_upload_monitor", com.bytedance.sdk.openadsdk.multipro.Jd.pvs.icD("tt_sdk_event_db_trail", "tt_sdk_event_db_trail", ""));     // Catch: Throwable -> L5
        com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs("tt_sdk_event_db_trail");     // Catch: Throwable -> L5
        return;
    }

    public static void pvs() {
        icD r6 = pvs;     // Catch: Throwable -> L22
        if (r6.yiw.get() == false) goto L6;
        com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs("tt_sdk_event_net_ad", "tt_sdk_event_net_ad", r6.pvs().toString());     // Catch: Throwable -> L22
    L6:
        icD r5 = icD;     // Catch: Throwable -> L22
        if (r5.yiw.get() == false) goto L9;
        com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs("tt_sdk_event_net_state", "tt_sdk_event_net_state", r5.pvs().toString());     // Catch: Throwable -> L22
    L9:
        icD r4 = vG;     // Catch: Throwable -> L22
        if (r4.yiw.get() == false) goto L12;
        com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs("tt_sdk_event_net_trail", "tt_sdk_event_net_trail", r4.pvs().toString());     // Catch: Throwable -> L22
    L12:
        icD r3 = Jd;     // Catch: Throwable -> L22
        if (r3.yiw.get() == false) goto L15;
        com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs("tt_sdk_event_db_ad", "tt_sdk_event_db_ad", r3.icD().toString());     // Catch: Throwable -> L22
    L15:
        icD r2 = NB;     // Catch: Throwable -> L22
        if (r2.yiw.get() == false) goto L18;
        com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs("tt_sdk_event_db_state", "tt_sdk_event_db_state", r2.icD().toString());     // Catch: Throwable -> L22
    L18:
        icD r1 = sUS;     // Catch: Throwable -> L22
        if (r1.yiw.get() == false) goto L25;
        com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs("tt_sdk_event_db_trail", "tt_sdk_event_db_trail", r1.icD().toString());     // Catch: Throwable -> L22
        return;
    L25:
        return;
    }

    public static void pvs(icD r2) {
        r2.yiw.getAndSet(true);     // Catch: Throwable -> L4
        r2.NB.incrementAndGet();     // Catch: Throwable -> L4
        return;
    }

    public static void pvs(icD r2, boolean r3) {
        r2.yiw.getAndSet(true);     // Catch: Throwable -> L8
        if (r3 == false) goto L6;
        r2.pvs.incrementAndGet();     // Catch: Throwable -> L8
        return;
    L6:
        r2.icD.incrementAndGet();     // Catch: Throwable -> L8
        return;
    }

    public static void pvs(icD r2, boolean r3, int r4, long r5) {
        r2.yiw.getAndSet(true);     // Catch: Throwable -> L12
        if (r3 == false) goto L6;
        r2.pvs.incrementAndGet();     // Catch: Throwable -> L12
        r2.vG.addAndGet(r5);     // Catch: Throwable -> L12
        return;
    L6:
        r2.icD.incrementAndGet();     // Catch: Throwable -> L12
        Integer r6 = r2.sUS.get(Integer.valueOf(r4));     // Catch: Throwable -> L12
        if (r6 == null) goto L10;
        r2.sUS.put(Integer.valueOf(r4), Integer.valueOf(r6.intValue() + 1));     // Catch: Throwable -> L12
        return;
    L10:
        r2.sUS.put(Integer.valueOf(r4), 1);     // Catch: Throwable -> L12
        return;
    }
}
