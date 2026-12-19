package com.tencent.tcr.sdk.plugin.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.NetworkInfo;
import android.opengl.EGLContext;
import android.os.Build;
import android.preference.PreferenceManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.annotation.RequiresApi;
import com.android.volley.RequestQueue;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.tencent.monet.api.IMonetNativeExternalLoader;
import com.tencent.monet.api.MonetSDK;
import com.tencent.tcr.sdk.api.TcrSession;
import com.tencent.tcr.sdk.api.TcrSessionConfig;
import com.tencent.tcr.sdk.api.view.TcrRenderView;
import java.util.Objects;
import org.twebrtc.EglBase;
import org.twebrtc.EglBase14;

/* JADX INFO: loaded from: classes4.dex */
public class TcrSdkPlugin {
    public static final /* synthetic */ int a = 0;
    private static RequestQueue sRequestQueue;
    private static EglBase sVideoDecoderEglBase;

    public class a implements IMonetNativeExternalLoader {
        public final /* synthetic */ String a;

        public a(String r1) {
            this.a = r1;
        }

        @Override // com.tencent.monet.api.IMonetNativeExternalLoader
        @SuppressLint({"UnsafeDynamicallyLoadedCode"})
        public boolean loadLib(String r2, String r3) {
            com.yy.hiyo.aab.aop.a.c(this.a + "/libmonet.so");     // Catch: Exception -> L5
            return true;
        L5:
            e = move-exception;
            com.tencent.component.utils.d.b("TcrSdkPlugin", "load libmonet.so failed," + e.getMessage());
            return false;
        }
    }

    static {
        sVideoDecoderEglBase = org.twebrtc.g.d(null, EglBase.CONFIG_RGBA);
    }

    public TcrSdkPlugin() {
    }

    private static void configReporterCommonParam() {
        Context r0 = com.tencent.tcr.sdk.hide.h.a;
        com.tencent.tcr.sdk.plugin.manager.g r1 = com.tencent.tcr.sdk.plugin.manager.g.e.a;
        r1.a.put("pkg_name", r0.getApplicationInfo().packageName);
        r1.a.put("device_id", com.tencent.tcr.sdk.hide.utils.b.a(r0));
        r1.a.put("memory", Long.valueOf(com.tencent.tcr.sdk.hide.utils.b.b(r0)));
        String r2 = ((TelephonyManager) r0.getSystemService("phone")).getSimOperator();
        boolean r3 = TextUtils.isEmpty(r2);
        String r5 = GrsBaseInfo.CountryCodeSource.UNKNOWN;
        if (r3 == true) goto L32;
        r2.getClass();
        byte r4 = -1;
        switch(r2.hashCode()) {
            case 49679470: goto L24;
            case 49679471: goto L20;
            case 49679472: goto L16;
            case 49679473: goto L12;
            case 49679474: goto L27;
            case 49679475: goto L27;
            case 49679476: goto L27;
            case 49679477: goto L8;
            default: goto L27;
        };
    L27:
        switch(r4) {
            case 0: goto L31;
            case 1: goto L30;
            case 2: goto L31;
            case 3: goto L29;
            case 4: goto L31;
            default: goto L32;
        };
    L29:
        String r6 = "CTC";
    L33:
        r1.a.put("network_operator", r6);
        r1.a.put("version", "3.17.0");
        r1.a.put("platform", com.tencent.tcr.sdk.plugin.constant.c.a);
        r1.a.put("build_time", "20231117_1057");
        r1.a.put("commit_hash", "ea2550f9f");
        r1.a.put("client_cpu_core", Long.valueOf(com.tencent.component.utils.a.d()));
        r1.a.put("brand", Build.BRAND);
        r1.a.put("model", Build.MODEL);
        NetworkInfo r7 = com.tencent.component.utils.e.a(r0);
        if (r7 != null) goto L36;
        r5 = "UNABLE";
    L49:
        r1.a.put("network_type", r5);
        String r8 = com.tencent.component.utils.h.a("ro.board.platform", Build.BOARD);
        if (TextUtils.isEmpty(r8) == true) goto L53;
        Objects.requireNonNull(r8);
        r1.a.put("client_cpu", r8);
        return;
    L53:
        return;
    L36:
        if (r7.getType() != 1) goto L39;
        r5 = "WIFI";
        goto L49
    L39:
        if (r7.getType() != 0) goto L49;
        int r9 = r7.getSubtype();
        if (r9 == 20) goto L47;
        switch(r9) {
            case 1: goto L46;
            case 2: goto L46;
            case 3: goto L45;
            case 4: goto L46;
            case 5: goto L45;
            case 6: goto L45;
            case 7: goto L46;
            case 8: goto L45;
            case 9: goto L45;
            case 10: goto L45;
            case 11: goto L46;
            case 12: goto L45;
            case 13: goto L44;
            case 14: goto L44;
            case 15: goto L45;
            default: goto L43;
        };
    L43:
        r5 = "MOBILE";
        goto L49
    L44:
        r5 = "4G";
        goto L49
    L45:
        r5 = "3G";
        goto L49
    L46:
        r5 = "2G";
        goto L49
    L47:
        r5 = "5G";
        goto L49
    L30:
        r6 = "CUCC";
        goto L33
    L31:
        r6 = "CMCC";
        goto L33
    L8:
        if (r2.equals("46007") == false) goto L27;
        r4 = 4;
        goto L27
    L12:
        if (r2.equals("46003") == false) goto L27;
        r4 = 3;
        goto L27
    L16:
        if (r2.equals("46002") == false) goto L27;
        r4 = 2;
        goto L27
    L20:
        if (r2.equals("46001") == false) goto L27;
        r4 = 1;
        goto L27
    L24:
        if (r2.equals("46000") == false) goto L27;
        r4 = 0;
    L32:
        r6 = GrsBaseInfo.CountryCodeSource.UNKNOWN;
        goto L33
    }

    public static TcrRenderView createTcrRenderView(Context r1, TcrSession r2, TcrRenderView.TcrRenderViewType r3) {
        return new i(r1, r3, r2);
    }

    public static TcrSession createTcrSession(TcrSessionConfig r1, String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        setMonetSOLoader(r2);
    L6:
        return new m(r1, r2);
    }

    @RequiresApi
    public static EGLContext getEGLContext() {
        EglBase14.Context r0 = (EglBase14.Context) getVideoDecoderEglBaseContext();
        if (r0 != null) goto L7;
        com.tencent.component.utils.d.l("TcrSdkPlugin", "getEGLContext() context=null");
        return null;
    L7:
        return r0.getRawContext();
    }

    public static RequestQueue getRequestQueue() {
        return sRequestQueue;
    }

    public static EglBase.Context getVideoDecoderEglBaseContext() {
        return sVideoDecoderEglBase.getEglBaseContext();
    }

    public static void init() {
        com.tencent.component.utils.d.a("TcrSdkPlugin", "init");
        Context r0 = com.tencent.tcr.sdk.hide.h.a;
        configReporterCommonParam();
        sRequestQueue = com.android.volley.toolbox.p.a(r0);
        com.tencent.tcr.sdk.plugin.manager.d r1 = com.tencent.tcr.sdk.plugin.manager.d.a.a;
        r1.a = PreferenceManager.getDefaultSharedPreferences(r0.getApplicationContext());
    }

    public static void setEGLContext(EGLContext r2) {
        com.tencent.component.utils.d.g("TcrSdkPlugin", "setEGLContext");
        sVideoDecoderEglBase = org.twebrtc.g.h(r2, EglBase.CONFIG_RGBA);
    }

    private static void setMonetSOLoader(String r2) {
        com.tencent.component.utils.d.a("TcrSdkPlugin", "load monet.so");
        MonetSDK.setExternalLibLoader(new a(r2));
    }
}
