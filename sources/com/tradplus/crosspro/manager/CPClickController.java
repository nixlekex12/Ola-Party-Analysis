package com.tradplus.crosspro.manager;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Toast;
import com.tradplus.ads.base.TradPlus;
import com.tradplus.ads.base.common.TPDataManager;
import com.tradplus.ads.base.network.response.CPAdResponse;
import com.tradplus.ads.common.task.TPTaskManager;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.ads.pushcenter.event.EventSendMessageUtil;
import java.net.HttpURLConnection;
import java.net.URL;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
public class CPClickController {
    private final int APK_TYPE;
    private final int ASYNC_MODE;
    private final int BROWSER_TYPE;
    private final int MARKET_TYPE;
    private final int MAX_JUMP_COUNT;
    private final int SYNC_MODE;
    private final String TAG;
    private String adSourceId;
    CPAdResponse cpAdResponse;
    private String mCampaignId;
    Context mContext;
    boolean mIsCancel;
    boolean mIsClicking;

    public interface ClickStatusCallback {
        void clickEnd();

        void clickStart();

        void downloadApp(String r1);
    }

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ ClickStatusCallback b;
        final /* synthetic */ CPClickController c;

        a(CPClickController r1, String r2, ClickStatusCallback r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            Log.i("CPClick", "run: deepLinkUrl ： " + this.c.cpAdResponse.getDeeplink_url());
            StringBuilder r0 = new StringBuilder();
            r0.append("run: deepLinkUrl ： ");
            CPClickController r3 = this.c;
            r0.append(r3.isApkInstalled(r3.mContext, r3.cpAdResponse.getAd_pkg_name()));
            Log.i("CPClick", r0.toString());
            Log.i("CPClick", "run: deepLinkUrl ： " + this.c.cpAdResponse.getAd_pkg_name());
            if (TextUtils.isEmpty(this.c.cpAdResponse.getDeeplink_url()) == true) goto L16;
            CPClickController r1 = this.c;
            if (r1.isApkInstalled(r1.mContext, r1.cpAdResponse.getAd_pkg_name()) == false) goto L16;
            String r2 = this.c.cpAdResponse.getDeeplink_url();
            String r4 = this.a;
            if (r4 != null) goto L9;
            r4 = "";
        L9:
            String r5 = r2.replaceAll("\\{req_id\\}", r4);
            Log.i("CPClick", "run: deepLinkUrl ： " + r5);
            CPClickController r6 = this.c;
            if (CPClickController.access$000(r6, r6.mContext, r5) == false) goto L15;
            Log.i("CPClick", "run: openDeepLink ：");
            this.c.mIsClicking = false;
            EventSendMessageUtil r7 = EventSendMessageUtil.getInstance();
            CPClickController r8 = this.c;
            r7.sendDeepLinkAd(r8.mContext, CPClickController.access$100(r8), this.c.cpAdResponse.getAd_id(), "1", CPClickController.access$200(this.c));
            EventSendMessageUtil r9 = EventSendMessageUtil.getInstance();
            CPClickController r10 = this.c;
            r9.sendClickAdEnd(r10.mContext, CPClickController.access$100(r10), this.c.cpAdResponse.getAd_id(), "1", CPClickController.access$200(this.c));
            ClickStatusCallback r11 = this.b;
            if (r11 == null) goto L18;
            r11.clickEnd();
            return;
        L18:
            return;
        L15:
            EventSendMessageUtil r12 = EventSendMessageUtil.getInstance();
            CPClickController r13 = this.c;
            r12.sendDeepLinkAd(r13.mContext, CPClickController.access$100(r13), this.c.cpAdResponse.getAd_id(), "2", CPClickController.access$200(this.c));
            Log.i("CPClick", "run: openDeepLink else ：");
        L16:
            CPClickController.access$300(this.c, this.a, this.b);
        }
    }

    class b implements Runnable {
        final /* synthetic */ CPClickController a;

        b(CPClickController r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(this.a.mContext, "Detect that the App Market is not installed and cannot be opened through the App Market.", 1).show();
        }
    }

    public CPClickController(Context r3, CPAdResponse r4, String r5) {
        this.TAG = getClass().getSimpleName();
        this.MAX_JUMP_COUNT = 10;
        this.MARKET_TYPE = 1;
        this.BROWSER_TYPE = 2;
        this.APK_TYPE = 3;
        this.SYNC_MODE = 0;
        this.ASYNC_MODE = 1;
        this.cpAdResponse = r4;
        this.mCampaignId = r4.getCampaign_id();
        this.mContext = r3.getApplicationContext();
        this.adSourceId = r5;
    }

    static /* synthetic */ boolean access$000(CPClickController r0, Context r1, String r2) {
        return r0.openDeepLink(r1, r2);
    }

    static /* synthetic */ String access$100(CPClickController r0) {
        return r0.mCampaignId;
    }

    static /* synthetic */ String access$200(CPClickController r0) {
        return r0.adSourceId;
    }

    static /* synthetic */ void access$300(CPClickController r0, String r1, ClickStatusCallback r2) {
        r0.openClickUrl(r1, r2);
    }

    private String convertToMarketUrl(String r3) {
    L6:
        TPDataManager.getInstance().isDebugMode();
        return null;
    L3:
        if (isGooglePlayUrl(r3) == false) goto L11;
        return "market://" + r3.substring(r3.indexOf("details?"));
    L11:
        return null;
    }

    private void downloadApkOrOpenBrowser(String r8, ClickStatusCallback r9) {
        Log.i(this.TAG, "downloadApkOrOpenBrowser: " + TradPlus.invoker().getChinaHandler());
        if (TradPlus.invoker().getChinaHandler() != null) goto L5;
    L11:
        openBrowserUrl(r8);
        return;
    L5:
        if (TextUtils.isEmpty(r8) == true) goto L11;
        if (r8.endsWith(".apk") == false) goto L11;
        if (r9 == null) goto L13;
        EventSendMessageUtil.getInstance().sendClickAdEnd(this.mContext, this.mCampaignId, this.cpAdResponse.getAd_id(), "1", this.adSourceId);
        r9.downloadApp(r8);
        return;
    }

    private void handleClickResult(String r3, ClickStatusCallback r4) {
        if (this.mIsCancel == false) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r3) == false) goto L8;
        r3 = this.cpAdResponse.getPreview_url();
    L8:
        int r0 = this.cpAdResponse.getClick_type();
        if (r0 == 1) goto L18;
        if (r0 != 2) goto L13;
    L16:
        openBrowserUrl(r3);
    L27:
        this.mIsClicking = false;
        if (r4 == null) goto L31;
        r4.clickEnd();
        return;
    L31:
        return;
    L13:
        if (r0 != 3) goto L16;
        downloadApkOrOpenBrowser(r3, r4);
        goto L27
    L18:
        if (r3.startsWith("http") == false) goto L20;
        String r1 = convertToMarketUrl(r3);
        if (TextUtils.isEmpty(r1) == true) goto L16;
        if (openMarketApp(r1) == true) goto L27;
    L20:
        if (openMarketApp(r3) == true) goto L27;
        goto L27
    }

    private String handleUrl302Result(String r7) {
        boolean r0 = false;
        int r1 = 0;
    L4:
        if (r1 >= 10) goto L23;
        HttpURLConnection r2 = (HttpURLConnection) new URL(r7).openConnection();     // Catch: Exception -> L24
        r2.setRequestMethod("GET");     // Catch: Exception -> L24
        r2.setInstanceFollowRedirects(false);     // Catch: Exception -> L24
        r2.setConnectTimeout(30000);     // Catch: Exception -> L24
        r2.connect();     // Catch: Exception -> L24
        int r4 = r2.getResponseCode();     // Catch: Exception -> L24
        if (r4 != 302) goto L16;
        r7 = r2.getHeaderField("Location");     // Catch: Exception -> L24
        if (isGooglePlayUrl(r7) == true) goto L15;
        if (r7.endsWith(".apk") == true) goto L15;
        if (r7.startsWith("http") == false) goto L15;
        r2.disconnect();     // Catch: Exception -> L24
        r1 = r1 + 1;     // Catch: Exception -> L24
    L15:
        r0 = true;
    L16:
        r2.disconnect();     // Catch: Exception -> L24
        if (r0 == false) goto L19;
    L22:
        return r7;
    L19:
        if (r4 == 200) goto L22;
        return "";
    L23:
        return "";
    }

    private boolean isGooglePlayUrl(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L6;
        return false;
    L6:
        Uri r5 = Uri.parse(r4);     // Catch: Throwable -> L17
        if (r5 != null) goto L9;
        return false;
    L9:
        if (r5.getHost() != null) goto L12;
        return false;
    L12:
        if (r5.getHost().equals("play.google.com") == true) goto L15;
        if (r5.getHost().equals("market.android.com") == true) goto L15;
        return false;
    L15:
        return true;
    L23:
        return false;
    }

    private void openBrowserUrl(String r8) {
        Intent r0 = new Intent("android.intent.action.VIEW", Uri.parse(r8));     // Catch: Throwable -> L4 Exception -> L6
        r0.addFlags(268468224);     // Catch: Throwable -> L4 Exception -> L6
        this.mContext.startActivity(r0);     // Catch: Throwable -> L4 Exception -> L6
        EventSendMessageUtil.getInstance().sendClickAdEnd(this.mContext, this.mCampaignId, this.cpAdResponse.getAd_id(), "1", this.adSourceId);
        return;
    L6:
        e = move-exception;
        EventSendMessageUtil.getInstance().sendClickAdEnd(this.mContext, this.mCampaignId, this.cpAdResponse.getAd_id(), "32", this.adSourceId);     // Catch: Throwable -> L4
        e.printStackTrace();     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        throw th;
    }

    private void openClickUrl(String r5, ClickStatusCallback r6) {
        if (this.cpAdResponse.getClick_url() == null) goto L5;
        String r0 = this.cpAdResponse.getClick_url();
    L6:
        if (r5 != null) goto L8;
        r5 = "";
    L8:
        String r7 = r0.replaceAll("\\{req_id\\}", r5);
        Log.i(this.TAG, "openClickUrl: " + this.cpAdResponse.getClick_type());
        Log.i(this.TAG, "openClickUrl: " + this.cpAdResponse.getClick_url());
        boolean r1 = true;
        if (this.cpAdResponse.getClick_type() == 1) goto L15;
        if (this.cpAdResponse.getClick_type() == 3) goto L15;
        handleClickResult(r7, r6);
        return;
    L15:
        if (r7.endsWith(".apk") == false) goto L19;
        handleClickResult(r7, r6);
        return;
    L19:
        if (r7.startsWith("http") == true) goto L23;
        handleClickResult(this.cpAdResponse.getClick_url(), r6);
        return;
    L23:
        if (this.cpAdResponse.getClick_mode() != 1) goto L25;
        handleClickResult(this.cpAdResponse.getPreview_url(), r6);
        r1 = false;
    L25:
        String r8 = handleUrl302Result(r7);
        if (r1 == true) goto L28;
        return;
    L28:
        if (TextUtils.isEmpty(r8) == true) goto L32;
        handleClickResult(r8, r6);
        return;
    L32:
        return;
    L5:
        r0 = "";
        goto L6
    }

    private boolean openDeepLink(Context r4, String r5) {
    L7:
        th = move-exception;
        LogUtil.ownShow(th.getMessage());
        return false;
    L4:
        if (TextUtils.isEmpty(r5) == true) goto L12;
        Uri r6 = Uri.parse(r5);     // Catch: Throwable -> L7
        Intent r1 = new Intent("android.intent.action.VIEW", r6);     // Catch: Throwable -> L7
        r1.setData(r6);     // Catch: Throwable -> L7
        r1.setFlags(268435456);     // Catch: Throwable -> L7
        r4.startActivity(r1);     // Catch: Throwable -> L7
        return true;
    L12:
        return false;
    }

    private boolean openMarketApp(String r8) {
        Intent r0 = new Intent("android.intent.action.VIEW", Uri.parse(r8));     // Catch: Throwable -> L5
        r0.setData(Uri.parse(r8));     // Catch: Throwable -> L5
        r0.addFlags(268435456);     // Catch: Throwable -> L5
        this.mContext.startActivity(r0);     // Catch: Throwable -> L5
        EventSendMessageUtil.getInstance().sendClickAdEnd(this.mContext, this.mCampaignId, this.cpAdResponse.getAd_id(), "1", this.adSourceId);     // Catch: Throwable -> L5
        return true;
    L5:
        TradPlus.invoker().runOnMainThread(new b(this));
        return false;
    }

    public void cancelClick() {
        this.mIsCancel = true;
    }

    public boolean isApkInstalled(Context r3, String r4) {
        if (r3 != null) goto L5;
    L10:
        return false;
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L10;
        r3.getPackageManager().getApplicationInfo(r4, Segment.SIZE);     // Catch: PackageManager.NameNotFoundException -> L11
        return true;
    }

    public void startClick(String r3, ClickStatusCallback r4) {
        if (this.mIsClicking == false) goto L5;
        return;
    L5:
        if (r4 == null) goto L7;
        r4.clickStart();
    L7:
        this.mIsClicking = true;
        this.mIsCancel = false;
        TPTaskManager.getInstance().run_proxy(new a(this, r3, r4));
    }
}
