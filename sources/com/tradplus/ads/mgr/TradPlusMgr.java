package com.tradplus.ads.mgr;

import android.content.Context;
import androidx.webkit.internal.l;
import androidx.work.impl.utils.h;
import com.tradplus.ads.base.ATGDPRAuthCallback;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.TradPlus;
import com.tradplus.ads.base.common.TPDataManager;
import com.tradplus.ads.base.util.PrivacyDataInfo;
import com.tradplus.ads.open.TradPlusSdk;

/* JADX INFO: loaded from: classes4.dex */
public class TradPlusMgr {

    class a implements TradPlus.IGDPRListener {
        final /* synthetic */ TradPlusSdk.TPGDPRListener a;

        a(TradPlusSdk.TPGDPRListener r1) {
            this.a = r1;
        }

        @Override // com.tradplus.ads.base.TradPlus.IGDPRListener
        public void failed(String r2) {
            this.a.failed(r2);
        }

        @Override // com.tradplus.ads.base.TradPlus.IGDPRListener
        public void success(String r2) {
            this.a.success(r2);
        }
    }

    class b implements TradPlus.IPrivacyListener {
        final /* synthetic */ TradPlusSdk.TPPrivacyListener a;

        b(TradPlusSdk.TPPrivacyListener r1) {
            this.a = r1;
        }

        @Override // com.tradplus.ads.base.TradPlus.IPrivacyListener
        public void failed(String r2) {
            this.a.failed(r2);
        }

        @Override // com.tradplus.ads.base.TradPlus.IPrivacyListener
        public void success(String r2) {
            this.a.success(r2);
        }
    }

    class c implements TradPlus.OnTradPlusInitSuccessListener {
        final /* synthetic */ TradPlusSdk.TradPlusInitListener a;

        c(TradPlusSdk.TradPlusInitListener r1) {
            this.a = r1;
        }

        @Override // com.tradplus.ads.base.TradPlus.OnTradPlusInitSuccessListener
        public void onInitSuccess() {
            this.a.onInitSuccess();
        }
    }

    class d implements ATGDPRAuthCallback {
        final /* synthetic */ TradPlusSdk.TPGDPRAuthListener a;

        d(TradPlusSdk.TPGDPRAuthListener r1) {
            this.a = r1;
        }

        @Override // com.tradplus.ads.base.ATGDPRAuthCallback
        public void onAuthResult(int r2) {
            this.a.onAuthResult(r2);
        }
    }

    private TradPlusMgr() {
    }

    public static boolean getAuthUID(Context r1) {
        return TradPlus.invoker().getAuthUID(r1);
    }

    public static String getDevOaid(Context r0) {
        return TradPlus.getDevOaid(r0);
    }

    public static boolean getGDPRChild(Context r0) {
        return TradPlus.getGDPRChild(r0);
    }

    public static int getGDPRDataCollection(Context r0) {
        return TradPlus.getGDPRDataCollection(r0);
    }

    public static boolean getIsInit() {
        return TradPlus.getIsInit();
    }

    public static int getLGPDConsent(Context r0) {
        return TradPlus.getLGPDConsent(r0);
    }

    public static void initSdk(Context r2, String r3) {
        if (r2 == null) goto L16;
        if (r3 == null) goto L14;
        if (r3.length() <= 0) goto L14;
        if (PrivacyDataInfo.getInstance().getOSVersion() < 28) goto L19;
        String r0 = h.a();     // Catch: Throwable -> L17
        if (r2.getApplicationContext().getPackageName().equals(r0) == true) goto L19;
        l.a(r0);     // Catch: Throwable -> L17
    L19:
        GlobalTradPlus.getInstance().refreshContext(r2);     // Catch: Throwable -> L18
        GlobalTradPlus.getInstance().initTradPlusSdk(r2, r3);     // Catch: Throwable -> L18
        return;
    L23:
        return;
    L14:
        throw new NullPointerException("AppId cannot be null!");
    L16:
        throw new NullPointerException("Context cannot be null!");
    }

    public static int isCCPADoNotSell(Context r0) {
        return TradPlus.isCCPADoNotSell(r0);
    }

    public static int isCOPPAAgeRestrictedUser(Context r0) {
        return TradPlus.isCOPPAAgeRestrictedUser(r0);
    }

    public static boolean isCalifornia(Context r0) {
        return TradPlus.isCalifornia(r0);
    }

    public static boolean isDevAllowTracking() {
        return GlobalTradPlus.getInstance().isDevAllowTracking();
    }

    public static boolean isEUTraffic(Context r0) {
        return TradPlus.isEUTraffic(r0);
    }

    public static boolean isFirstShowGDPR(Context r0) {
        return TradPlus.isFirstShowGDPR(r0);
    }

    public static void setAuthUID(Context r0, boolean r1) {
        TradPlus.setAuthUID(r0, r1);
    }

    public static void setCCPADoNotSell(Context r0, boolean r1) {
        TradPlus.setCCPADoNotSell(r0, r1);
    }

    public static void setCOPPAIsAgeRestrictedUser(Context r0, boolean r1) {
        TradPlus.setCOPPAIsAgeRestrictedUser(r0, r1);
    }

    public static void setCalifornia(Context r0, boolean r1) {
        TradPlus.setCalifornia(r0, r1);
    }

    public static void setDebugMode(boolean r1) {
        TPDataManager.getInstance().setDebugMode(r1);
    }

    public static void setDevAllowTracking(boolean r1) {
        GlobalTradPlus.getInstance().setDevAllowTracking(r1);
    }

    public static void setDevOaid(Context r0, String r1) {
        TradPlus.setDevOaid(r0, r1);
    }

    public static void setEUTraffic(Context r0, boolean r1) {
        TradPlus.setEUTraffic(r0, r1);
    }

    public static void setGDPRChild(Context r0, boolean r1) {
        TradPlus.setGDPRChild(r0, r1);
    }

    public static void setGDPRDataCollection(Context r0, int r1) {
        TradPlus.setGDPRDataCollection(r0, r1);
    }

    public static void setGDPRListener(TradPlusSdk.TPGDPRListener r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        TradPlus.invoker().setmGDPRListener(new a(r2));
    }

    public static void setIsCNLanguageLog(boolean r0) {
        TradPlus.setIsCNLanguageLog(r0);
    }

    public static void setIsFirstShowGDPR(Context r0, boolean r1) {
        TradPlus.setIsFirstShowGDPR(r0, r1);
    }

    public static void setLGPDConsent(Context r0, int r1) {
        TradPlus.setLGPDConsent(r0, r1);
    }

    public static void setPrivacyListener(TradPlusSdk.TPPrivacyListener r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        TradPlus.invoker().setPrivacyListener(new b(r2));
    }

    public static void setTradPlusInitListener(TradPlusSdk.TradPlusInitListener r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        TradPlus.invoker().setOnTradPlusInitSuccessListener(new c(r2));
    }

    public static void showUploadDataNotifyDialog(Context r1, TradPlusSdk.TPGDPRAuthListener r2, String r3) {
        TradPlus.showUploadDataNotifyDialog(r1, new d(r2), r3);
    }
}
