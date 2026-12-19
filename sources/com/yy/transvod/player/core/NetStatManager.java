package com.yy.transvod.player.core;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.os.Looper;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.yy.base.taskexecutor.hook.a;
import com.yy.transvod.player.log.TLog;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes10.dex */
public class NetStatManager {
    private static final String TAG = "NetStatManager";
    private static ConnectivityManager connectivityManager = null;
    private static int currIsp = 0;
    private static String currOp = "";
    private static int currSimState;
    private static int currWifiState;
    private static final Handler gMainHandler = null;
    private static NetworkInfo info;
    private static NetworkInfo sNetworkInfo;
    private Context mContext;
    private ExecutorService mExecutorSvc;
    private BroadcastReceiver mNetReceiver;
    private AtomicBoolean mRegistered;
    private TransVodManager mTransVodManager;

    class ISPType {
        final /* synthetic */ NetStatManager this$0;

        ISPType(NetStatManager r1) {
            this.this$0 = r1;
        }
    }

    public class NetworkType {
        final /* synthetic */ NetStatManager this$0;

        public NetworkType(NetStatManager r1) {
            this.this$0 = r1;
        }
    }

    static {
        gMainHandler = new Handler(Looper.getMainLooper());
        sNetworkInfo = null;
    }

    public NetStatManager(Context r3, TransVodManager r4) {
        this.mRegistered = new AtomicBoolean(false);
        this.mNetReceiver = new AnonymousClass1(this);
        this.mContext = r3;
        this.mTransVodManager = r4;
    }

    static /* synthetic */ AtomicBoolean access$000(NetStatManager r0) {
        return r0.mRegistered;
    }

    static /* synthetic */ Context access$100(NetStatManager r0) {
        return r0.mContext;
    }

    static /* synthetic */ TransVodManager access$200(NetStatManager r0) {
        return r0.mTransVodManager;
    }

    static /* synthetic */ ExecutorService access$300(NetStatManager r0) {
        return r0.mExecutorSvc;
    }

    static /* synthetic */ ExecutorService access$302(NetStatManager r0, ExecutorService r1) {
        r0.mExecutorSvc = r1;
        return r1;
    }

    public static void doUpdateNetInfo(Context r3, TransVodManager r4) {
        TLog.info("[tinyvideo]", "[netrecv] doUpdateNetInfo");
        if (r3 != null) goto L5;
        return;
    L5:
        TLog.info("[tinyvideo]", "[netrecv] doUpdateNetInfo, getActiveNetworkInfo begin");
        connectivityManager = (ConnectivityManager) r3.getSystemService("connectivity");
        sNetworkInfo = getActiveNetworkInfoFromService(r3);
        TLog.info("[tinyvideo]", "[netrecv] doUpdateNetInfo, getActiveNetworkInfo end");
        NetworkInfo r1 = sNetworkInfo;
        if (r1 != null) goto L8;
    L17:
        TLog.info("[tinyvideo]", "[netrecv] current network No usable network!!");
        r4.notifyNetChange(2);
        return;
    L8:
        if (r1.isAvailable() == false) goto L17;
        int r2 = sNetworkInfo.getType();
        if (r2 != 0) goto L14;
        byte r5 = getSubNetType(r3);
        r4.notifyNetChange(r5);
        String r6 = "[netrecv] current network: " + sNetworkInfo.getTypeName() + ", mobileNetType:" + r5;
    L12:
        TLog.info("[tinyvideo]", r6);
        return;
    L14:
        if (r2 != 1) goto L16;
        r4.notifyNetChange(0);
        r6 = "[netrecv] current network: " + sNetworkInfo.getTypeName();
        goto L12
    L16:
        TLog.info(TAG, "[netrecv] current network: " + sNetworkInfo.getTypeName());
    }

    private static NetworkInfo getActiveNetworkInfo(Context r2) {
        NetworkInfo r0 = sNetworkInfo;
        if (r0 != null) goto L6;
    L4:
        sNetworkInfo = getActiveNetworkInfoFromService(r2);
        return sNetworkInfo;
    L6:
        if (r0.isAvailable() == false) goto L4;
        if (r0.isConnectedOrConnecting() == false) goto L4;
        return r0;
    }

    private static NetworkInfo getActiveNetworkInfoFromService(Context r1) {
        return ((ConnectivityManager) r1.getSystemService("connectivity")).getActiveNetworkInfo();
    L4:
        return null;
    }

    public static int getISPType(Context r6) {
        WifiManager r2 = (WifiManager) r6.getSystemService("wifi");     // Catch: Exception -> L43
        if (r2 == null) goto L11;
        int r3 = r2.getWifiState();     // Catch: Exception -> L43
        if (r3 != 3) goto L11;
        if (currWifiState == r3) goto L10;
        TLog.info("[tinyvideo]", "[netrecv] NetStatManager::getISPType: wifiState:" + r3);     // Catch: Exception -> L43
        currWifiState = r3;     // Catch: Exception -> L43
    L10:
        return 0;
    L11:
        TelephonyManager r7 = (TelephonyManager) r6.getSystemService("phone");     // Catch: Exception -> L43
        String r4 = r7.getSimOperator();     // Catch: Exception -> L43
        int r8 = r7.getSimState();     // Catch: Exception -> L43
        if (r8 == 5) goto L14;
    L34:
        int r5 = 0;
    L36:
        if (currSimState == r8) goto L38;
    L41:
        TLog.info("[tinyvideo]", "[netrecv] NetStatManager::getISPType: state:" + r8 + ", op:" + r4 + ", isp:" + r5);     // Catch: Exception -> L43
        currSimState = r8;     // Catch: Exception -> L43
        currOp = r4;     // Catch: Exception -> L43
        currIsp = r5;     // Catch: Exception -> L43
    L47:
        return r5;
    L38:
        if (TextUtils.equals(currOp, r4) == true) goto L41;
        if (currIsp == r5) goto L47;
    L14:
        if (r4.equals("46000") == false) goto L16;
    L33:
        r5 = 32;
        goto L36
    L16:
        if (r4.equals("46002") == true) goto L33;
        if (r4.equals("46007") == true) goto L33;
        if (r4.equals("46020") == true) goto L33;
        if (r4.equals("46001") == false) goto L25;
    L32:
        r5 = 2;
        goto L36
    L25:
        if (r4.equals("46006") == true) goto L32;
        if (r4.equals("46003") == false) goto L30;
    L31:
        r5 = 1;
        goto L36
    L30:
        if (r4.equals("46005") == false) goto L34;
    L43:
        e = move-exception;
        TLog.info("[tinyvideo]", "NetStatManager::getISPType: Exception:" + e.getMessage());
        return 0;
    }

    public static byte getNetType(Context r1) {
        NetworkInfo r2 = ((ConnectivityManager) r1.getSystemService("connectivity")).getActiveNetworkInfo();
        if (r2 != null) goto L5;
        return 2;
    L5:
        if (r2.isAvailable() == false) goto L18;
        int r3 = r2.getType();
        if (r3 == 0) goto L17;
        if (r3 != 1) goto L12;
        return 0;
    L12:
        return 127;
    L17:
        return 1;
    L18:
        return 2;
    }

    private static byte getSubNetType(Context r6) {
        NetworkInfo r7 = getActiveNetworkInfo(r6);
        if (r7 == null) goto L41;
        int r3 = r7.getType();
        if (r3 != 1) goto L7;
    L40:
        return 0;
    L7:
        if (r3 == 6) goto L40;
        if (r3 != 0) goto L41;
        int r8 = r7.getSubtype();
        if (r8 == 7) goto L39;
        if (r8 == 3) goto L39;
        if (r8 == 14) goto L39;
        if (r8 == 5) goto L39;
        if (r8 == 6) goto L39;
        if (r8 == 12) goto L39;
        if (r8 == 8) goto L39;
        if (r8 == 10) goto L39;
        if (r8 == 15) goto L39;
        if (r8 == 9) goto L39;
        if (r8 == 1) goto L38;
        if (r8 == 4) goto L38;
        if (r8 == 2) goto L38;
        if (r8 == 11) goto L38;
        if (r8 != 13) goto L41;
        return 5;
    L38:
        return 3;
    L39:
        return 4;
    L41:
        return 127;
    }

    public static int getTelephoneNetType(Context r1) {
        NetworkInfo r2 = getActiveNetworkInfo(r1);
        if (r2 != null) goto L6;
        return 0;
    L6:
        switch(r2.getSubtype()) {
            case 1: goto L36;
            case 2: goto L34;
            case 3: goto L32;
            case 4: goto L30;
            case 5: goto L28;
            case 6: goto L26;
            case 7: goto L24;
            case 8: goto L22;
            case 9: goto L20;
            case 10: goto L18;
            case 11: goto L16;
            case 12: goto L14;
            case 13: goto L12;
            case 14: goto L10;
            case 15: goto L8;
            default: goto L7;
        };
    L7:
        return 0;
    L8:
        return 15;
    L10:
        return 14;
    L12:
        return 13;
    L14:
        return 12;
    L16:
        return 11;
    L18:
        return 10;
    L20:
        return 9;
    L22:
        return 8;
    L24:
        return 7;
    L26:
        return 6;
    L28:
        return 5;
    L30:
        return 4;
    L32:
        return 3;
    L34:
        return 2;
    L36:
        return 1;
    }

    public static String getWiFiSsid(Context r2) {
        WifiManager r3 = (WifiManager) r2.getSystemService("wifi");     // Catch: Exception -> L8
        if (r3 != null) goto L5;
        return null;
    L5:
        if (r3.getConnectionInfo() == null) goto L15;
        return r3.getConnectionInfo().getSSID();
    L15:
        return null;
    L8:
        e = move-exception;
        TLog.info("[tinyvideo]", "[netrecv] getWiFiSsid exception, message=" + e.toString());
        return null;
    }

    private static boolean isFastMobileNetwork(Context r2) {
        NetworkInfo r3 = getActiveNetworkInfo(r2);
        if (r3 != null) goto L6;
        return false;
    L6:
        switch(r3.getSubtype()) {
            case 3: goto L8;
            case 4: goto L7;
            case 5: goto L8;
            case 6: goto L8;
            case 7: goto L7;
            case 8: goto L8;
            case 9: goto L8;
            case 10: goto L8;
            case 11: goto L7;
            case 12: goto L8;
            case 13: goto L8;
            case 14: goto L8;
            case 15: goto L8;
            default: goto L7;
        };
    L7:
        return false;
    L8:
        return true;
    }

    public static Boolean isForeGround(Context r4) {
        Iterator<ActivityManager.RunningAppProcessInfo> r0 = ((ActivityManager) r4.getSystemService("activity")).getRunningAppProcesses().iterator();
    L4:
        if (r0.hasNext() == false) goto L14;
        ActivityManager.RunningAppProcessInfo r1 = r0.next();
        if (r1.processName.equals(r4.getPackageName()) == false) goto L4;
        if (r1.importance != 100) goto L10;
        boolean r5 = true;
    L12:
        return Boolean.valueOf(r5);
    L10:
        r5 = false;
        goto L12
    L14:
        return Boolean.FALSE;
    }

    public void deInit() {
        TLog.info("[tinyvideo]", "[netrecv] NetStatManager deInit ");
        if (this.mContext == null) goto L14;
        AtomicBoolean r0 = this.mRegistered;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (this.mRegistered.get() == false) goto L9;
        this.mRegistered.set(false);     // Catch: Throwable -> L11
        this.mContext.unregisterReceiver(this.mNetReceiver);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
        gMainHandler.post(new AnonymousClass3(this));
        return;
    }

    public void init() {
        TLog.info("[tinyvideo]", "[netrecv] NetStatManager.setup");
        if (this.mContext == null) goto L14;
        AtomicBoolean r0 = this.mRegistered;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (this.mRegistered.get() == true) goto L9;
        IntentFilter r1 = new IntentFilter();     // Catch: Throwable -> L11
        r1.addAction("android.net.conn.CONNECTIVITY_CHANGE");     // Catch: Throwable -> L11
        this.mContext.registerReceiver(this.mNetReceiver, r1);     // Catch: Throwable -> L11
        this.mExecutorSvc = a.h("\u200bcom.yy.transvod.player.core.NetStatManager", "com.yy.transvod.player.core.NetStatManager#init");     // Catch: Throwable -> L11
        this.mRegistered.set(true);     // Catch: Throwable -> L11
        TLog.info("[tinyvideo]", "[netrecv] NetStatManager.setup done");     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    }

    public void updateNetInfo() {
        TLog.info("[tinyvideo]", "[netrecv]  updateNetInfo");
        ExecutorService r0 = this.mExecutorSvc;
        if (r0 == null) goto L6;
        r0.submit(new AnonymousClass2(this));
        return;
    }
}
