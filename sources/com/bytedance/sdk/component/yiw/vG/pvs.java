package com.bytedance.sdk.component.yiw.vG;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.Address;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.cR;
import com.bytedance.sdk.component.utils.dyT;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.taskexecutor.hook.g;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class pvs implements dyT.pvs {
    private static vG Mxy;
    private static ThreadPoolExecutor Wyp;
    private static boolean so;
    private com.bytedance.sdk.component.yiw.pvs IP;
    private boolean Jd;
    private volatile boolean Ju;
    private boolean NB;
    private int bNS;
    private final boolean icD;
    private final Context kj;
    final dyT pvs;
    private AtomicBoolean qh;
    private long sUS;
    private volatile boolean vG;
    private long yiw;

    static {
    }

    public pvs(Context r3, int r4) {
        this.Jd = true;
        this.qh = new AtomicBoolean(false);
        this.Ju = false;
        this.pvs = com.bytedance.sdk.component.so.pvs.pvs.pvs().pvs(this, "tt-net");
        this.kj = r3;
        this.icD = cR.pvs(r3);
        this.bNS = r4;
    }

    private void Jd(boolean r7) {
        if (this.NB == false) goto L6;
        return;
    L6:
        if (this.Jd == false) goto L8;
        this.Jd = false;
        this.sUS = 0;
        this.yiw = 0;
    L8:
        if (r7 == false) goto L10;
        long r0 = 360000;
    L11:
        long r2 = System.currentTimeMillis();
        if ((r2 - this.sUS) > r0) goto L14;
        return;
    L14:
        if ((r2 - this.yiw) <= 120000) goto L16;
    L17:
        vG();
        return;
    L16:
        if (this.Ju == false) goto L17;
        return;
    L10:
        r0 = 43200000;
        goto L11
    }

    private com.bytedance.sdk.component.yiw.pvs Mxy() {
        if (this.IP != null) goto L6;
        com.bytedance.sdk.component.yiw.pvs.C0224pvs r0 = new com.bytedance.sdk.component.yiw.pvs.C0224pvs();
        TimeUnit r1 = TimeUnit.SECONDS;
        this.IP = r0.pvs(10, r1).icD(10, r1).vG(10, r1).pvs();
    L6:
        return this.IP;
    }

    static /* synthetic */ AtomicBoolean icD(pvs r0) {
        return r0.qh;
    }

    private void icD(int r2) {
        dyT r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.sendEmptyMessage(r2);
        return;
    }

    static /* synthetic */ void icD(pvs r0, int r1) {
        r0.icD(r1);
    }

    public static void icD(boolean r0) {
        so = r0;
    }

    static /* synthetic */ long pvs(pvs r0, long r1) {
        r0.yiw = r1;
        return r1;
    }

    static /* synthetic */ Context pvs(pvs r0) {
        return r0.kj;
    }

    private String pvs(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L7;
        return null;
    L7:
        return "https://" + r3 + "/get_domains/v4/";
    }

    private void pvs(final int r4) {
        String[] r0 = sUS();
        if (r0 != null) goto L5;
    L20:
        icD(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        return;
    L5:
        if (r0.length <= r4) goto L20;
        String r1 = r0[r4];
        if (TextUtils.isEmpty(r1) == false) goto L22;
        icD(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        return;
    L22:
        String r2 = pvs(r1);     // Catch: Throwable -> L17
        if (TextUtils.isEmpty(r2) == false) goto L15;
        icD(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);     // Catch: Throwable -> L17
        return;
    L15:
        com.bytedance.sdk.component.yiw.icD.icD r3 = Mxy().vG();     // Catch: Throwable -> L17
        r3.icD(r2);     // Catch: Throwable -> L17
        pvs(r3);     // Catch: Throwable -> L17
        r3.pvs(new AnonymousClass3(this, r4));     // Catch: Throwable -> L17
        return;
    L17:
        th = move-exception;
        th.toString();
    }

    private void pvs(com.bytedance.sdk.component.yiw.icD.icD r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        Address r0 = null;
        if (so.pvs().pvs(this.bNS).Jd() == null) goto L7;
        r0 = so.pvs().pvs(this.bNS).Jd().pvs(this.kj);
    L7:
        if (r0 == null) goto L16;
        if (r0.hasLatitude() == false) goto L16;
        if (r0.hasLongitude() == false) goto L16;
        StringBuilder r1 = new StringBuilder();
        r1.append(r0.getLatitude());
        r5.pvs("latitude", r1.toString());
        StringBuilder r2 = new StringBuilder();
        r2.append(r0.getLongitude());
        r5.pvs("longitude", r2.toString());
        String r3 = r0.getLocality();
        if (TextUtils.isEmpty(r3) == true) goto L16;
        r5.pvs("city", Uri.encode(r3));
    L16:
        if (this.vG == false) goto L25;
        r5.pvs("force", "1");
    L25:
        r5.pvs("abi", Build.SUPPORTED_ABIS[0]);     // Catch: Throwable -> L20
    L22:
        if (so.pvs().pvs(this.bNS).Jd() == null) goto L27;
        StringBuilder r4 = new StringBuilder();
        r4.append(so.pvs().pvs(this.bNS).Jd().pvs());
        r5.pvs("aid", r4.toString());
        r5.pvs("device_platform", so.pvs().pvs(this.bNS).Jd().vG());
        r5.pvs("channel", so.pvs().pvs(this.bNS).Jd().icD());
        StringBuilder r6 = new StringBuilder();
        r6.append(so.pvs().pvs(this.bNS).Jd().Jd());
        r5.pvs("version_code", r6.toString());
        r5.pvs("custom_info_1", so.pvs().pvs(this.bNS).Jd().NB());
        return;
    }

    static /* synthetic */ void pvs(pvs r0, int r1) {
        r0.pvs(r1);
    }

    public static void pvs(vG r0) {
        Mxy = r0;
    }

    static /* synthetic */ boolean pvs(pvs r0, Object r1) throws Exception {
        return r0.pvs(r1);
    }

    private boolean pvs(Object r5) throws Exception {
        if ((r5 instanceof String) == false) goto L11;
        String r6 = (String) r5;
        if (TextUtils.isEmpty(r6) == false) goto L7;
        return false;
    L7:
        JSONObject r0 = new JSONObject(r6);
        if ("success".equals(r0.getString(CrashHianalyticsData.MESSAGE)) == true) goto L14;
        return false;
    L14:
        if (r0 != null) goto L16;
        return false;
    L16:
        JSONObject r7 = r0.getJSONObject(RemoteMessageConst.DATA);
        monitor-enter(this);
        SharedPreferences.Editor r1 = this.kj.getSharedPreferences("ss_app_config", 0).edit();     // Catch: Throwable -> L25
        r1.putLong("last_refresh_time", System.currentTimeMillis());     // Catch: Throwable -> L25
        r1.apply();     // Catch: Throwable -> L25
        monitor-exit(this);     // Catch: Throwable -> L25
        if (so.pvs().pvs(this.bNS).so() == null) goto L30;
        so.pvs().pvs(this.bNS).so().pvs(r7);
        return true;
    L30:
        return true;
    L25:
        th = move-exception;
        throw th;
    L11:
        if ((r5 instanceof JSONObject) == false) goto L13;
        r0 = (JSONObject) r5;
        goto L14
    L13:
        r0 = null;
        goto L14
    }

    private boolean so() {
        String[] r0 = sUS();
        if (r0 != null) goto L5;
    L8:
        return false;
    L5:
        if (r0.length == 0) goto L8;
        pvs(0);
        goto L8
    }

    public static ExecutorService yiw() {
        vG r0 = Mxy;
        if (r0 == null) goto L5;
        ExecutorService r1 = r0.getThreadPool();
    L6:
        if (r1 == null) goto L9;
        return r1;
    L9:
        if (Wyp != null) goto L21;
        monitor-enter(pvs.class);
    L17:
        th = move-exception;
        throw th;
    L13:
        if (Wyp != null) goto L15;
        g r2 = new g(2, 2, 20, TimeUnit.SECONDS, new LinkedBlockingQueue(), "\u200bcom.bytedance.sdk.component.yiw.vG.pvs", "com.bytedance.sdk.component.yiw.vG.pvs#yiw");     // Catch: Throwable -> L17
        Wyp = r2;     // Catch: Throwable -> L17
        r2.allowCoreThreadTimeOut(true);     // Catch: Throwable -> L17
    L15:
        monitor-exit(pvs.class);     // Catch: Throwable -> L17
    L21:
        return Wyp;
    L5:
        r1 = null;
        goto L6
    }

    public synchronized void Jd() {
        monitor-enter(this);
    L19:
        th = move-exception;
        throw th;
    L4:
        if (this.Ju == false) goto L8;
        monitor-exit(this);
        return;
    L8:
        this.Ju = true;     // Catch: Throwable -> L19
        long r0 = this.kj.getSharedPreferences("ss_app_config", 0).getLong("last_refresh_time", 0);     // Catch: Throwable -> L19
        long r2 = System.currentTimeMillis();     // Catch: Throwable -> L19
        if (r0 <= r2) goto L11;
        r0 = r2;
    L11:
        this.sUS = r0;     // Catch: Throwable -> L19
        if (so.pvs().pvs(this.bNS).so() == null) goto L15;
        so.pvs().pvs(this.bNS).so().pvs();     // Catch: Exception -> L17 Throwable -> L19
    L15:
        monitor-exit(this);
        return;
    }

    public void NB() {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L12;
        return;
    L12:
        if (this.icD == false) goto L9;
        Jd();     // Catch: Throwable -> L11
        return;
    L9:
        icD();     // Catch: Throwable -> L11
        return;
    }

    synchronized void icD() {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if ((System.currentTimeMillis() - this.sUS) <= 3600000) goto L11;
        this.sUS = System.currentTimeMillis();     // Catch: Throwable -> L13
        if (so.pvs().pvs(this.bNS).so() == null) goto L9;
        so.pvs().pvs(this.bNS).so().icD();     // Catch: Exception -> L16 Throwable -> L13
    L9:
        monitor-exit(this);
        return;
    L11:
        monitor-exit(this);
    }

    public void pvs() {
        pvs(false);
    }

    @Override // com.bytedance.sdk.component.utils.dyT.pvs
    public void pvs(Message r5) {
        int r6 = r5.what;
        if (r6 != 101) goto L5;
        this.NB = false;
        this.sUS = System.currentTimeMillis();
        if (this.Jd == false) goto L15;
        pvs();
    L15:
        this.qh.set(false);
        return;
    L5:
        if (r6 != 102) goto L17;
        this.NB = false;
        if (this.Jd == false) goto L10;
        pvs();
    L10:
        this.qh.set(false);
        return;
    }

    public synchronized void pvs(boolean r5) {
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L4:
        if (this.icD == false) goto L10;
        Jd(r5);     // Catch: Throwable -> L16
        monitor-exit(this);
        return;
    L10:
        if (this.sUS <= 0) goto L20;
    L14:
        monitor-exit(this);
        return;
    L20:
        yiw().execute(new AnonymousClass1(this));     // Catch: Throwable -> L19
        monitor-exit(this);
    }

    public String[] sUS() {
        if (so.pvs().pvs(this.bNS).Jd() == null) goto L5;
        String[] r0 = so.pvs().pvs(this.bNS).Jd().sUS();
    L6:
        if (r0 == null) goto L10;
        if (r0.length <= 0) goto L10;
        return r0;
    L10:
        return new String[0];
    L5:
        r0 = null;
        goto L6
    }

    void vG(boolean r2) {
        Jd();
        this.NB = true;
        if (r2 == true) goto L10;
        this.pvs.sendEmptyMessage(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        return;
    L10:
        so();     // Catch: Exception -> L8
        return;
    L8:
        this.qh.set(false);
    }

    public boolean vG() {
        this.qh.get();
        yiw().execute(new AnonymousClass2(this));
        return true;
    }
}
