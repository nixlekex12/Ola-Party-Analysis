package com.bytedance.sdk.openadsdk.api.init;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutManager;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.widget.j0;
import androidx.core.content.pm.u;
import com.bytedance.adsdk.ugeno.icD.Jd;
import com.bytedance.sdk.component.icD;
import com.bytedance.sdk.component.so.NB;
import com.bytedance.sdk.component.so.sUS;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.component.yiw.vG.pvs;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.InitConfig;
import com.bytedance.sdk.openadsdk.api.factory.SDKTypeConfig;
import com.bytedance.sdk.openadsdk.core.Ju;
import com.bytedance.sdk.openadsdk.core.dyT;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.nativeexpress.Wyp;
import com.bytedance.sdk.openadsdk.core.settings.kj;
import com.bytedance.sdk.openadsdk.core.so;
import com.bytedance.sdk.openadsdk.multipro.vG;
import com.bytedance.sdk.openadsdk.utils.IP;
import com.bytedance.sdk.openadsdk.utils.ae;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
public class PAGSdk {
    private static long pvs;

    public interface PAGInitCallback {
        void fail(int r1, String r2);

        void success();
    }

    static {
        icD.pvs(new AnonymousClass1());     // Catch: Throwable -> L4
        final String r1 = "tt_init_memory_data";
        ae.pvs(new AnonymousClass2(r1));     // Catch: Throwable -> L4
        Ju.pvs(System.currentTimeMillis());     // Catch: Throwable -> L4
        Ju.icD();     // Catch: Throwable -> L4
        SSWebView.setWebViewProvider(new AnonymousClass3());     // Catch: Throwable -> L4
    L6:
        pvs = 0;
        return;
    L4:
        th = move-exception;
        Log.i("TTAD.PAGSdk", th.getMessage());
        goto L6
    }

    public PAGSdk() {
    }

    private static void Jd() {
        Ju.pvs(1);
        List<PAGInitCallback> r0 = PAGInitHelper.CALLBACK_LIST;     // Catch: Throwable -> L16
        monitor-enter(r0);     // Catch: Throwable -> L16
        Iterator<PAGInitCallback> r1 = r0.iterator();     // Catch: Throwable -> L13
    L7:
        if (r1.hasNext() == false) goto L11;
        PAGInitCallback r2 = r1.next();     // Catch: Throwable -> L13
        if (r2 == null) goto L7;
        r1.remove();     // Catch: Throwable -> L13
        r2.success();     // Catch: Throwable -> L13
        goto L7
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        throw th;     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.icD(th.getMessage());
    }

    private static void Jd(Context r1, InitConfig r2) {
        if (TextUtils.isEmpty(r2.getPackageName()) == true) goto L5;
        uc.pvs(r2.getPackageName());
        String r0 = r2.getPackageName();
    L6:
        Jd.pvs(r0);
        mnm.pvs(r1);
        if (r2.isSupportMultiProcess() == false) goto L9;
        com.bytedance.sdk.openadsdk.multipro.icD.pvs();
    L10:
        Wyp.pvs();
        com.bytedance.sdk.openadsdk.core.ugen.icD.pvs(r1);
        return;
    L9:
        com.bytedance.sdk.openadsdk.multipro.icD.icD();
        goto L10
    L5:
        r0 = null;
        uc.pvs(null);
        goto L6
    }

    private static void NB(Context r2, InitConfig r3) {
        if (kj.pvs() == true) goto L5;
        return;
    L5:
        sUS.vG(-1);
        NB.pvs(new AnonymousClass7());
        vG.pvs(r2);
        pvs.pvs(new AnonymousClass8());
        com.bytedance.sdk.openadsdk.Jd.icD.vG();
        Ju.icD.set(true);
        com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().pvs(new com.bytedance.sdk.openadsdk.sUS.pvs());     // Catch: Exception -> L8
    L10:
        vG(r3);
        vG(r2, r3);
        com.bykv.vk.openvk.component.video.api.vG.pvs(r2, null);
        com.bykv.vk.openvk.component.video.api.vG.pvs(2);
        com.bykv.vk.openvk.component.video.api.vG.pvs(r3.isSupportMultiProcess());
        com.bykv.vk.openvk.component.video.api.vG.pvs(com.bytedance.sdk.openadsdk.qh.vG.pvs().icD().NB());
        if (Build.VERSION.SDK_INT >= 23) goto L16;
        com.bykv.vk.openvk.component.video.pvs.pvs.pvs(r2);
        return;
    L16:
        return;
    L8:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.PAGSdk", e.getMessage());
        goto L10
    }

    public static void addPAGInitCallback(PAGInitCallback r1) {
        if (r1 != null) goto L5;
        return;
    L5:
        if (Ju.Jd() == 0) goto L7;
        return;
    L7:
        PAGInitHelper.CALLBACK_LIST.add(r1);
    }

    public static void closeMultiWebViewFileLock() {
        vG.pvs();
    }

    public static String getApplicationName(Context r2) {
        PackageManager r0 = r2.getApplicationContext().getPackageManager();     // Catch: PackageManager.NameNotFoundException -> L4
        return (String) r0.getApplicationLabel(r0.getApplicationInfo(r2.getPackageName(), TJ.FLAG_FORCESSE3));
    L4:
        return "";
    }

    public static String getBiddingToken() {
        if (com.bytedance.sdk.openadsdk.common.vG.pvs() == false) goto L7;
        return null;
    L7:
        if (mnm.pvs() != null) goto L10;
        return "";
    L10:
        if (dyT.pvs() != null) goto L12;
        return "";
    L12:
        return dyT.pvs().NB();
    }

    public static String getBiddingToken(Context r1) {
        if (com.bytedance.sdk.openadsdk.common.vG.pvs() == false) goto L6;
        return null;
    L6:
        mnm.pvs(r1);
        return getBiddingToken();
    }

    public static String getBiddingToken(Context r1, String r2) {
        if (com.bytedance.sdk.openadsdk.common.vG.pvs() == false) goto L6;
        return null;
    L6:
        mnm.pvs(r1);
        return getBiddingToken(r2);
    }

    public static String getBiddingToken(String r2) {
        if (com.bytedance.sdk.openadsdk.common.vG.pvs() == false) goto L7;
        return null;
    L7:
        if (mnm.pvs() != null) goto L10;
        return "";
    L10:
        if (dyT.pvs() != null) goto L12;
        return "";
    L12:
        return dyT.pvs().vG(r2);
    }

    public static void getBiddingToken(final BiddingTokenCallback r2) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (com.bytedance.sdk.openadsdk.common.vG.pvs() == false) goto L8;
        r2.onBiddingTokenCollected(null);
        return;
    L8:
        final String r1 = "getBiddingToken";
        ae.NB(new AnonymousClass12(r1, r2));
    }

    public static void getBiddingToken(final String r2, final BiddingTokenCallback r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (com.bytedance.sdk.openadsdk.common.vG.pvs() == false) goto L8;
        r3.onBiddingTokenCollected(null);
        return;
    L8:
        final String r1 = "getBiddingToken";
        ae.NB(new AnonymousClass13(r1, r3, r2));
    }

    public static String getSDKVersion() {
        if (dyT.pvs() != null) goto L5;
        return "";
    L5:
        return dyT.pvs().Jd();
    }

    static /* synthetic */ void icD() {
        vG();
    }

    private static void icD(int r3, String r4) {
        Ju.pvs(2);
        List<PAGInitCallback> r0 = PAGInitHelper.CALLBACK_LIST;     // Catch: Throwable -> L16
        monitor-enter(r0);     // Catch: Throwable -> L16
        Iterator<PAGInitCallback> r1 = r0.iterator();     // Catch: Throwable -> L13
    L7:
        if (r1.hasNext() == false) goto L11;
        PAGInitCallback r2 = r1.next();     // Catch: Throwable -> L13
        if (r2 == null) goto L7;
        r1.remove();     // Catch: Throwable -> L13
        r2.fail(r3, r4);     // Catch: Throwable -> L13
        goto L7
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        throw th;     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.icD(th.getMessage());
    }

    private static void icD(Context r11, InitConfig r12) {
    L8:
        th = move-exception;
        th.getMessage();
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.PAGSdk", th.getMessage());
        long r1 = SystemClock.elapsedRealtime() - pvs;
        icD(4000, th.getMessage());
        long r9 = r1;
    L10:
        long r7 = SystemClock.elapsedRealtime() - pvs;
        pvs(r11, isInitSuccess(), r12, r7, r9);
        return;
    L3:
        if (isInitSuccess() == false) goto L6;
        Jd();     // Catch: Throwable -> L8
        return;
    L6:
        NB(r11, r12);     // Catch: Throwable -> L8
        com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().OT();     // Catch: Throwable -> L8
        long r0 = SystemClock.elapsedRealtime() - pvs;     // Catch: Throwable -> L8
        Jd();     // Catch: Throwable -> L8
        sUS(r11, r12);     // Catch: Throwable -> L8
        r9 = r0;
        goto L10
    }

    private static void icD(final Context r3, final InitConfig r4, PAGInitCallback r5) {
        pvs = SystemClock.elapsedRealtime();
        mnm.pvs(r3);
        if (r5 == null) goto L18;
        List<PAGInitCallback> r1 = PAGInitHelper.CALLBACK_LIST;
        monitor-enter(r1);
    L14:
        th = move-exception;
        throw th;
    L7:
        if (r1.contains(r5) == true) goto L12;
        r1.add(r5);     // Catch: Throwable -> L14
        if (Ju.Jd() != 3) goto L12;
        monitor-exit(r1);     // Catch: Throwable -> L14
        return;
    L12:
        monitor-exit(r1);
    L18:
        if (com.bytedance.sdk.openadsdk.common.vG.pvs() == false) goto L22;
        icD(-1, "DisableSDK is called, interrupt initialization");
        return;
    L22:
        if (isInitSuccess() == false) goto L25;
        Jd();
        return;
    L25:
        Ju.pvs(3);
        if (r3 != null) goto L30;
        icD(4000, "Context is null, please check. ");
        return;
    L30:
        if ((r3 instanceof Application) == true) goto L34;
        Context r2 = r3.getApplicationContext();
        if (r2 == null) goto L34;
        r3 = r2;
    L34:
        if (r4 != null) goto L37;
        icD(4000, "PAGConfig is null, please check.");
        return;
    L37:
        Jd(r3, r4);
        ApmHelper.initApm(r3, r4);
        so.pvs(new AnonymousClass4());     // Catch: Throwable -> L56
        uc.pvs(mnm.pvs(), "tt_ad_logo_txt");     // Catch: Throwable -> L54
        if (uc.Jd(r3, "tt_ad_logo") != 0) goto L44;
        pvs(r4, r5);     // Catch: Throwable -> L54
        return;
    L44:
        if (isInitSuccess() == false) goto L48;
        if (r5 == null) goto L64;
        Jd();
        return;
    L64:
        return;
    L48:
        final com.bytedance.sdk.openadsdk.vG.pvs r6 = new com.bytedance.sdk.openadsdk.vG.pvs();
        SDKTypeConfig.setSdkTypeFactory(new AnonymousClass5(r6));
        if (r4.isSupportMultiProcess() == true) goto L52;
        icD(r3, r4);
        return;
    L52:
        com.bytedance.sdk.openadsdk.multipro.aidl.pvs.pvs().pvs(new AnonymousClass6(r3, r4));
        com.bytedance.sdk.openadsdk.multipro.aidl.pvs.pvs().vG();
        return;
    L54:
        pvs(r4, r5);
        return;
    L56:
        icD(4000, "Internal Error, setting exception. ");
    }

    private static boolean icD(InitConfig r0) {
        return ((PAGConfig) r0).getDebugLog();
    }

    public static void init(final Context r2, final PAGConfig r3, final PAGInitCallback r4) {
        Ju.icD().post(new AnonymousClass11(r2, r3, r4));
    }

    public static boolean isInitSuccess() {
        if (Ju.Jd() != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean onlyVerityPlayable(String r7, int r8, String r9, String r10, String r11) {
        if (dyT.pvs() != null) goto L5;
        return false;
    L5:
        return dyT.pvs().pvs(r7, r8, r9, r10, r11);
    }

    static /* synthetic */ void pvs() {
        Jd();
    }

    static /* synthetic */ void pvs(int r0, String r1) {
        icD(r0, r1);
    }

    static /* synthetic */ void pvs(Context r0, InitConfig r1) {
        icD(r0, r1);
    }

    static /* synthetic */ void pvs(Context r0, InitConfig r1, PAGInitCallback r2) {
        icD(r0, r1, r2);
    }

    private static void pvs(final Context r9, final boolean r10, final InitConfig r11, final long r12, final long r14) {
        com.bytedance.sdk.openadsdk.Wyp.vG.pvs();
        com.bytedance.sdk.openadsdk.Wyp.vG.pvs("pangle_sdk_init", false, new AnonymousClass10(r12, r14, r11, r9, r10));
    }

    private static void pvs(InitConfig r1, PAGInitCallback r2) {
        Ju.pvs(2);
        if (r2 != null) goto L5;
        return;
    L5:
        if ((r1 instanceof PAGConfig) == false) goto L8;
        icD(4000, "resources not found, if you use aab please call PAGConfig.setPackageName");
        return;
    L8:
        icD(4000, "resources not found, if you use aab please call TTAdConfig.setPackageName");
    }

    static /* synthetic */ boolean pvs(InitConfig r0) {
        return icD(r0);
    }

    private static void sUS(final Context r2, final InitConfig r3) {
        SystemClock.elapsedRealtime();
        final String r1 = "init_sync";
        ae.pvs(new AnonymousClass9(r1, r2, r3));
    }

    public static void setAabPackageName(String r1) {
        if (TextUtils.isEmpty(r1) == true) goto L6;
        uc.pvs(r1);
        Jd.pvs(r1);
        return;
    }

    public static void setAdRevenue(JSONObject r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        if (mnm.Jd().zM() == true) goto L6;
        return;
    L6:
        if (isInitSuccess() == false) goto L12;
        com.bytedance.sdk.openadsdk.Wyp.vG.pvs().pvs(r1);
        return;
    }

    private static void setSdkDisable(boolean r0) {
        com.bytedance.sdk.openadsdk.common.vG.pvs(r0);
    }

    private static void vG() {
        if (Build.VERSION.SDK_INT < 26) goto L13;
        Context r0 = mnm.pvs();     // Catch: Throwable -> L10
        if (r0 == null) goto L14;
        ShortcutManager r1 = (ShortcutManager) j0.a(r0, ShortcutManager.class);     // Catch: Throwable -> L10
        if (r1 == null) goto L15;
        so.icD().pvs(u.a(r1));     // Catch: Throwable -> L10
        return;
    L15:
        return;
    L14:
        return;
    L16:
        return;
    }

    private static void vG(Context r2, InitConfig r3) {
        Ju.pvs = true;
        int r4 = r3.getGdpr();
        dyT.pvs().pvs(r3.getAppId()).icD(r3.getCoppa()).vG(r4).Jd(r3.getCcpa()).sUS(r3.getAppIconId()).pvs(r3.getTitleBarTheme());
        so.ny();
        if ((r3 instanceof PAGConfig) == false) goto L11;
        dyT.pvs().NB(((PAGConfig) r3).getDebugLog() ? 1 : 0);
    L11:
        if (icD(r3) == false) goto L8;
        dyT.pvs().pvs();     // Catch: Throwable -> L10
        IP.pvs();     // Catch: Throwable -> L10
    L8:
        com.bytedance.sdk.component.utils.so.pvs();
    }

    private static void vG(InitConfig r2) {
        if (TextUtils.isEmpty(r2.getData()) == true) goto L5;
        so.icD().icD(r2.getData());
    L5:
        so.icD().vG(icD(r2));
    }
}
