package com.tradplus.crosspro.manager;

import android.content.Context;
import android.util.Log;
import android.util.TypedValue;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.TradPlus;
import com.tradplus.ads.base.network.response.CPAdResponse;
import com.tradplus.ads.base.network.util.ImageLoader;
import com.tradplus.ads.base.network.util.ResourceEntry;
import com.tradplus.china.common.ApkDownloadManager;
import com.tradplus.china.common.download.ApkRequest;
import com.tradplus.china.common.resource.ApkResource;
import com.tradplus.crosspro.manager.resource.CPLoader;
import com.tradplus.crosspro.ui.ApkConfirmDialogActivity;

/* JADX INFO: loaded from: classes4.dex */
public class CPAdManager {
    private static CPAdManager sIntance;
    private Context mContext;

    class a implements Runnable {
        final /* synthetic */ CPAdResponse a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ CPAdManager f;

        a(CPAdManager r1, CPAdResponse r2, String r3, String r4, String r5) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (1 != this.a.getClick_confirm()) goto L5;
            ApkConfirmDialogActivity.start(CPAdManager.access$000(this.f), this.b, this.a, this.c, this.d);
            return;
        L5:
            this.f.realStartDownloadApp(this.d, this.a, this.c);
        }
    }

    private CPAdManager(Context r1) {
        this.mContext = r1.getApplicationContext();
    }

    static /* synthetic */ Context access$000(CPAdManager r0) {
        return r0.mContext;
    }

    public static CPAdManager getInstance(Context r1) {
        if (sIntance != null) goto L6;
        sIntance = new CPAdManager(r1);
    L6:
        return sIntance;
    }

    public CPAdResponse getCpAdConfig(String r1) {
        return CPAdConfigController.getCpAdResponse(r1);
    }

    public boolean isReady(String r2) {
        CPAdResponse r3 = getCpAdConfig(r2);
        if (this.mContext == null) goto L8;
        if (r3 != null) goto L7;
        return false;
    L7:
        return CPResourceManager.getInstance().isExist(r3);
    L8:
        return false;
    }

    public void load(String r7, CPLoader.CPLoaderListener r8, String r9) {
        CPResourceManager.getInstance().load(this.mContext, r7, getCpAdConfig(r7), r8, r9);
    }

    public void realStartDownloadApp(String r5, CPAdResponse r6, String r7) {
        Log.i("servicedownload", "realStartDownloadApp: ");
        if (ApkResource.isApkInstalled(GlobalTradPlus.getInstance().getContext(), r6.getAd_pkg_name()) == false) goto L5;
        ApkResource.openApp(GlobalTradPlus.getInstance().getContext(), r6.getAd_pkg_name());
        return;
    L5:
        ApkRequest r0 = new ApkRequest();
        r0.requestId = r5;
        r0.offerId = r6.getCampaign_id();
        r0.url = r7;
        r0.pkgName = r6.getAd_pkg_name();
        r0.title = r6.getAd_name();
        r0.setAdid(r6.getAd_id());
        r0.setPid(r6.getCampaign_id());
        r0.setAsuid(r5);
        int r8 = (int) TypedValue.applyDimension(1, 50.0f, GlobalTradPlus.getInstance().getContext().getResources().getDisplayMetrics());
        r0.icon = ImageLoader.getInstance(this.mContext).getBitmapFromDiskCache(new ResourceEntry(1, ""), r8, r8);
        long r9 = r6.getCreative_cache_time();
        ApkDownloadManager r10 = ApkDownloadManager.getInstance(GlobalTradPlus.getInstance().getContext());
        if (r9 > 0) goto L9;
        r9 = 86400000;
    L9:
        r10.setCPCacheTime(r9);
        ApkDownloadManager.getInstance(GlobalTradPlus.getInstance().getContext()).checkAndCleanApk();
        ApkDownloadManager.getInstance(GlobalTradPlus.getInstance().getContext()).handleClick(r0);
    }

    public void startDownloadApp(String r9, CPAdResponse r10, String r11, String r12) {
        Log.i("servicedownload", "startDownloadApp: ");
        TradPlus.invoker().runOnMainThread(new a(this, r10, r9, r11, r12));
    }
}
