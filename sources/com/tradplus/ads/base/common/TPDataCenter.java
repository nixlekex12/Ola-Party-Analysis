package com.tradplus.ads.base.common;

import android.content.Context;
import android.graphics.Point;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.tradplus.ads.base.TradPlus;
import com.tradplus.ads.base.util.OaidUtil;
import com.tradplus.ads.base.util.PrivacyDataInfo;
import com.tradplus.ads.common.Preconditions;
import com.tradplus.ads.common.util.DeviceUtils;
import com.tradplus.ads.common.util.Dips;
import com.tradplus.ads.common.util.LogUtil;
import com.yy.base.taskexecutor.hook.f;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class TPDataCenter {
    private static volatile TPDataCenter sInstance;
    private final ConnectivityManager mConnectivityManager;
    private final Context mContext;
    private HashMap<String, Boolean> privacyDeviceParam;

    public interface OnTPAdIdListener {
        void onResult(String r1, boolean r2);
    }

    public interface OnTPNetworkTypeListener {
        void onResult(int r1);
    }

    public static final enum TPNetworkType extends Enum<TPNetworkType> {
        private static final /* synthetic */ TPNetworkType[] $VALUES = null;
        public static final TPNetworkType ETHERNET = null;
        public static final TPNetworkType MOBILE = null;
        public static final TPNetworkType UNKNOWN = null;
        public static final TPNetworkType WIFI = null;
        private final int mId;

        private static /* synthetic */ TPNetworkType[] $values() {
            return new TPNetworkType[]{UNKNOWN, ETHERNET, WIFI, MOBILE};
        }

        static {
            UNKNOWN = new TPNetworkType(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0, 0);
            ETHERNET = new TPNetworkType("ETHERNET", 1, 1);
            WIFI = new TPNetworkType("WIFI", 2, 2);
            MOBILE = new TPNetworkType("MOBILE", 3, 3);
            $VALUES = $values();
        }

        private TPNetworkType(String r1, int r2, int r3) {
            super(r1, r2);
            this.mId = r3;
        }

        static /* synthetic */ TPNetworkType access$000(int r0) {
            return fromAndroidNetworkType(r0);
        }

        private static TPNetworkType fromAndroidNetworkType(int r1) {
            if (r1 == 9) goto L22;
            if (r1 == 0) goto L20;
            if (r1 == 1) goto L18;
            if (r1 == 2) goto L20;
            if (r1 == 3) goto L20;
            if (r1 == 4) goto L20;
            if (r1 == 5) goto L20;
            return UNKNOWN;
        L18:
            return WIFI;
        L20:
            return MOBILE;
        L22:
            return ETHERNET;
        }

        public static TPNetworkType valueOf(String r1) {
            return (TPNetworkType) Enum.valueOf(TPNetworkType.class, r1);
        }

        public static TPNetworkType[] values() {
            return (TPNetworkType[]) $VALUES.clone();
        }

        public int getId() {
            return this.mId;
        }

        @Override // java.lang.Enum
        public String toString() {
            return Integer.toString(this.mId);
        }
    }

    public TPDataCenter(Context r2) {
        this.privacyDeviceParam = new HashMap();
        this.privacyDeviceParam = PrivacyDataInfo.getInstance().getPrivacyDeviceParam();
        Context r3 = r2.getApplicationContext();
        this.mContext = r3;
        this.mConnectivityManager = (ConnectivityManager) r3.getSystemService("connectivity");
    }

    static /* synthetic */ ConnectivityManager access$100(TPDataCenter r0) {
        return r0.mConnectivityManager;
    }

    static /* synthetic */ Context access$200(TPDataCenter r0) {
        return r0.mContext;
    }

    public static void clearForTesting() {
        sInstance = null;
    }

    public static TPDataCenter getInstance() {
        TPDataCenter r0 = sInstance;
        if (r0 == null) goto L5;
    L12:
        return r0;
    L5:
        monitor-enter(TPDataCenter.class);
        r0 = sInstance;     // Catch: Throwable -> L9
        monitor-exit(TPDataCenter.class);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    public static TPDataCenter getInstance(Context r2) {
        TPDataCenter r0 = sInstance;
        if (r0 == null) goto L5;
    L14:
        return r0;
    L5:
        monitor-enter(TPDataCenter.class);
        r0 = sInstance;     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new TPDataCenter(r2);     // Catch: Throwable -> L11
        sInstance = r0;     // Catch: Throwable -> L11
    L9:
        monitor-exit(TPDataCenter.class);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    @Deprecated
    public static void setInstance(TPDataCenter r1) {
        monitor-enter(TPDataCenter.class);
        sInstance = r1;     // Catch: Throwable -> L7
        monitor-exit(TPDataCenter.class);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public TPNetworkType getActiveNetworkType() {
        int r1 = -1;
        if (this.privacyDeviceParam.containsKey("network_type") == true) goto L5;
        NetworkInfo r0 = this.mConnectivityManager.getActiveNetworkInfo();
        if (r0 == null) goto L10;
        r1 = r0.getType();
    L10:
        return TPNetworkType.access$000(r1);
    L5:
        return TPNetworkType.access$000(-1);
    }

    public void getAdertisingId(final Context r3, final OnTPAdIdListener r4) {
        if (this.privacyDeviceParam.containsKey("gaid") == false) goto L5;
        return;
    L5:
        f.h(new f(new AnonymousClass2(this, r3, r4), "\u200bcom.tradplus.ads.base.common.TPDataCenter", "com.tradplus.ads.base.common.TPDataCenter#getAdertisingId"), "\u200bcom.tradplus.ads.base.common.TPDataCenter").start();
    }

    public void getAdertisingIdM(final Context r3, final OnTPAdIdListener r4) {
        if (this.privacyDeviceParam.containsKey("gaid") == false) goto L5;
        return;
    L5:
        f.h(new f(new AnonymousClass3(this, r3, r4), "\u200bcom.tradplus.ads.base.common.TPDataCenter", "com.tradplus.ads.base.common.TPDataCenter#getAdertisingIdM"), "\u200bcom.tradplus.ads.base.common.TPDataCenter").start();
    }

    public void getAdvertisingInfo(Context r3, OnTPAdIdListener r4) {
        if (this.privacyDeviceParam.containsKey("gaid") == false) goto L6;
        return;
    L6:
        if (TradPlus.isEUTraffic(r3) == true) goto L8;
    L12:
        getAdertisingId(r3, r4);
        return;
    L8:
        if (TradPlus.getGDPRDataCollection(r3) == 0) goto L12;
        if (r4 == null) goto L14;
        r4.onResult("", false);
        return;
    }

    public String getAppPackageNameFromContext(Context r3) {
        if (this.privacyDeviceParam.containsKey("package_name") == false) goto L11;
        return "";
    L11:
        String r0 = r3.getPackageName();     // Catch: Throwable -> L8
        return r3.getPackageManager().getPackageInfo(r0, 0).packageName;
    L8:
        th = move-exception;
        th.printStackTrace();
        LogUtil.show("Failed to retrieve PackageInfo#versionName.");
        return null;
    }

    public String getAppVersionFromContext(Context r3) {
        if (this.privacyDeviceParam.containsKey("app_vn") == false) goto L11;
        return "";
    L11:
        String r0 = r3.getPackageName();     // Catch: Throwable -> L8
        return r3.getPackageManager().getPackageInfo(r0, 0).versionName;
    L8:
        th = move-exception;
        th.printStackTrace();
        LogUtil.show("Failed to retrieve PackageInfo#versionName.");
        return null;
    }

    public float getDensity() {
        if (this.privacyDeviceParam.containsKey("screen_density") == false) goto L7;
        return 0.0f;
    L7:
        return this.mContext.getResources().getDisplayMetrics().density;
    }

    public Point getDeviceDimensions() {
        if (Preconditions.NoThrow.checkNotNull(this.mContext) == false) goto L7;
        return DeviceUtils.getDeviceDimensions(this.mContext);
    L7:
        return new Point(0, 0);
    }

    public Locale getDeviceLocale() {
        return this.mContext.getResources().getConfiguration().locale;
    }

    public int getDeviceScreenHeightDip() {
        if (this.privacyDeviceParam.containsKey("screen_density") == false) goto L7;
        return 0;
    L7:
        return Dips.screenHeightAsIntDips(this.mContext);
    }

    public int getDeviceScreenWidthDip() {
        if (this.privacyDeviceParam.containsKey("screen_density") == false) goto L7;
        return 0;
    L7:
        return Dips.screenWidthAsIntDips(this.mContext);
    }

    public String getDeviceType(Context r2) {
        if ((r2.getResources().getConfiguration().screenLayout & 15) < 3) goto L5;
        boolean r3 = true;
    L6:
        if (r3 == false) goto L9;
        return "2";
    L9:
        return "1";
    L5:
        r3 = false;
        goto L6
    }

    public int getDpi() {
        if (this.privacyDeviceParam.containsKey("screen") == false) goto L7;
        return 0;
    L7:
        return this.mContext.getResources().getDisplayMetrics().densityDpi;
    }

    public String getInstallTime(Context r7) {
        if (this.privacyDeviceParam.containsKey("app_install_time") == false) goto L10;
        return "";
    L10:
        return (r7.getPackageManager().getPackageInfo(r7.getPackageName(), 0).firstInstallTime / 1000) + "";
    L7:
        th = move-exception;
        th.printStackTrace();
        return "";
    }

    public String getLanguageCode(Context r3) {
        if (this.privacyDeviceParam.containsKey("language") == false) goto L6;
        return "";
    L6:
        String r0 = Locale.getDefault().getLanguage();
        Locale r4 = r3.getResources().getConfiguration().locale;
        if (r4 != null) goto L9;
        return r0;
    L9:
        if (r4.getLanguage().trim().isEmpty() == false) goto L11;
        return r0;
    L11:
        return r4.getLanguage().trim();
    }

    public String getNetworkOperator() {
        return "";
    }

    public void getNetworkType(final OnTPNetworkTypeListener r4) {
        if (this.privacyDeviceParam.containsKey("network_type") == false) goto L5;
        return;
    L5:
        f.h(new f(new AnonymousClass4(this, r4), "\u200bcom.tradplus.ads.base.common.TPDataCenter", "com.tradplus.ads.base.common.TPDataCenter#getNetworkType"), "\u200bcom.tradplus.ads.base.common.TPDataCenter").start();
    }

    public void getOaid(Context r3, final OnTPAdIdListener r4) {
        if (this.privacyDeviceParam.containsKey("device_oaid") == false) goto L5;
        return;
    L5:
        OaidUtil.initOaidServerAndGetOaid(r3, new AnonymousClass1(this, r4));
    }

    public int getOrientationInt(Context r3) {
        if (this.privacyDeviceParam.containsKey("orient") == false) goto L7;
        return 1;
    L7:
        return r3.getResources().getConfiguration().orientation;
    }

    public String getOrientationString() {
        if (this.privacyDeviceParam.containsKey("orient") == false) goto L6;
        return "";
    L6:
        int r0 = this.mContext.getResources().getConfiguration().orientation;
        if (r0 != 1) goto L10;
        return "p";
    L10:
        if (r0 != 2) goto L13;
        return "l";
    L13:
        if (r0 != 3) goto L15;
        return "s";
    L15:
        return "u";
    }

    public int getScreenHeight(Context r3) {
        if (this.privacyDeviceParam.containsKey("screen") == false) goto L6;
        return 0;
    L6:
        DisplayMetrics r0 = new DisplayMetrics();
        ((WindowManager) r3.getApplicationContext().getSystemService("window")).getDefaultDisplay().getMetrics(r0);
        return r0.heightPixels;
    }

    public int getScreenWidth(Context r3) {
        if (this.privacyDeviceParam.containsKey("screen") == false) goto L6;
        return 0;
    L6:
        DisplayMetrics r0 = new DisplayMetrics();
        ((WindowManager) r3.getApplicationContext().getSystemService("window")).getDefaultDisplay().getMetrics(r0);
        return r0.widthPixels;
    }

    public String getTotalRam() {
        if (this.privacyDeviceParam.containsKey("ram") == false) goto L5;
        return "";
    L5:
        String r2 = null;
        int r3 = 0;
        BufferedReader r0 = new BufferedReader(new FileReader("/proc/meminfo"), 4096);     // Catch: Throwable -> L8
        r2 = r0.readLine().split("\\s+")[1];     // Catch: Throwable -> L8
        r0.close();     // Catch: Throwable -> L8
    L10:
        if (r2 == null) goto L13;
        r3 = (int) Math.ceil(new Float(Float.valueOf(r2).floatValue() / 1048576.0f).doubleValue());
    L13:
        return r3 + "";
    L8:
        th = move-exception;
        th.printStackTrace();
        goto L10
    }
}
