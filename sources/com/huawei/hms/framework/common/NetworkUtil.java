package com.huawei.hms.framework.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.UserManager;
import android.telephony.CellSignalStrengthCdma;
import android.telephony.CellSignalStrengthLte;
import android.telephony.CellSignalStrengthNr;
import android.telephony.CellSignalStrengthTdscdma;
import android.telephony.CellSignalStrengthWcdma;
import android.telephony.HwTelephonyManager;
import android.telephony.ServiceState;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.applovin.impl.sdk.m1;
import com.huawei.android.os.BuildEx;
import com.huawei.android.telephony.ServiceStateEx;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.URI;
import java.net.UnknownHostException;
import java.security.AccessController;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class NetworkUtil {
    private static final int INVALID_RSSI = -127;
    private static final String STR_NSA = "5G_NSA";
    private static final String STR_SA = "5G_SA";
    private static final String TAG = "NetworkUtil";
    private static final int TYPE_WIFI_P2P = 13;
    public static final int UNAVAILABLE = Integer.MAX_VALUE;

    public static final class NetType {
        public static final int TYPE_2G = 2;
        public static final int TYPE_3G = 3;
        public static final int TYPE_4G = 4;
        public static final int TYPE_4G_NSA = 7;
        public static final int TYPE_5G = 5;
        public static final int TYPE_5G_SA = 8;
        public static final int TYPE_MOBILE = 6;
        public static final int TYPE_NO_NETWORK = -1;
        public static final int TYPE_UNKNOWN = 0;
        public static final int TYPE_WIFI = 1;

        public NetType() {
        }
    }

    public static final class SignalType {
        public static final String LTE_CQI = "lteCqi";
        public static final String LTE_DBM = "lteDbm";
        public static final String LTE_RSRP = "lteRsrp";
        public static final String LTE_RSRQ = "lteRsrq";
        public static final String LTE_RSSI = "lteRssi";
        public static final String LTE_RSSNR = "lteRssnr";
        public static final String NR_CSIRSRP = "nrCSIRsrp";
        public static final String NR_CSIRSRQ = "nrCSIRsrq";
        public static final String NR_CSISINR = "nrCSISinr";
        public static final String NR_DBM = "nrDbm";
        public static final String NR_SSRSRP = "nrSSRsrp";
        public static final String NR_SSRSRQ = "nrSSRsrq";
        public static final String NR_SSSINR = "nrSSSinr";

        public SignalType() {
        }
    }

    static {
    }

    public NetworkUtil() {
    }

    public static String getDnsServerIps(Context r0) {
        return Arrays.toString(getDnsServerIpsFromConnectionManager(r0));
    }

    @SuppressLint({"MissingPermission"})
    private static String[] getDnsServerIpsFromConnectionManager(Context r10) {
        LinkedList r1 = new LinkedList();
        if (r10 == null) goto L31;
        ConnectivityManager r11 = (ConnectivityManager) ContextCompat.getSystemService(r10, "connectivity");
        if (r11 == null) goto L31;
        NetworkInfo r3 = r11.getActiveNetworkInfo();     // Catch: RuntimeException -> L25 SecurityException -> L27
        if (r3 == null) goto L31;
        Network[] r4 = r11.getAllNetworks();     // Catch: RuntimeException -> L25 SecurityException -> L27
        int r5 = r4.length;     // Catch: RuntimeException -> L25 SecurityException -> L27
        int r6 = 0;
    L9:
        if (r6 >= r5) goto L31;
        Network r7 = r4[r6];     // Catch: RuntimeException -> L25 SecurityException -> L27
        if (r7 == null) goto L24;
        NetworkInfo r8 = r11.getNetworkInfo(r7);     // Catch: RuntimeException -> L25 SecurityException -> L27
        if (r8 == null) goto L24;
        if (r8.getType() != r3.getType()) goto L24;
        LinkProperties r9 = r11.getLinkProperties(r7);     // Catch: RuntimeException -> L25 SecurityException -> L27
        if (r9 == null) goto L24;
        Iterator<InetAddress> r12 = r9.getDnsServers().iterator();     // Catch: RuntimeException -> L25 SecurityException -> L27
    L21:
        if (r12.hasNext() == false) goto L24;
        r1.add(r12.next().getHostAddress());     // Catch: RuntimeException -> L25 SecurityException -> L27
    L24:
        r6 = r6 + 1;
    L27:
        e = e;
        String r13 = TAG;
        StringBuilder r14 = new StringBuilder();
    L29:
        r14.append("getActiveNetworkInfo failed, exception:");
        r14.append(e.getClass().getSimpleName());
        Logger.i(r13, r14.toString());
    L25:
        e = e;
        r13 = TAG;
        r14 = new StringBuilder();
    L31:
        if (r1.isEmpty() == false) goto L34;
        return new String[0];
    L34:
        return (String[]) r1.toArray(new String[r1.size()]);
    }

    public static String getHost(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L11;
        return "";
    L11:
        return new URI(r2).getHost();
    L8:
        e = move-exception;
        Logger.w(TAG, e.getClass().getSimpleName());
        return "";
    }

    @SuppressLint({"MissingPermission", "NewApi"})
    private static int getHwNetworkType(Context r3) {
        if (ReflectionUtils.checkCompatible(EmuiUtil.BUILDEX_VERSION) == true) goto L5;
        return 0;
    L5:
        if (r3 == null) goto L21;
        TelephonyManager r4 = (TelephonyManager) ContextCompat.getSystemService(r3, "phone");
        if (r4 == null) goto L22;
    L14:
        String r5 = TAG;
        String r0 = "NoClassDefFoundError occur in method getHwNetworkType.";
    L17:
        Logger.w(r5, r0);
        return 0;
    L15:
        r5 = TAG;
        r0 = "NoSuchMethodError occur in method getHwNetworkType.";
    L16:
        r5 = TAG;
        r0 = "requires permission maybe missing.";
        goto L17
    L9:
        if (BuildEx.VERSION.EMUI_SDK_INT < 21) goto L23;
        ServiceState r6 = a.a(r4);     // Catch: NoClassDefFoundError -> L14 NoSuchMethodError -> L15 SecurityException -> L16
        if (r6 == null) goto L24;
    L25:
        return ServiceStateEx.getConfigRadioTechnology(r6);
    L24:
        return 0;
    L23:
        return 0;
    L22:
        return 0;
    L21:
        return 0;
    }

    public static int getInfoWithReflect(SignalStrength r3, String r4) {
    L9:
        String r5 = TAG;
        StringBuilder r0 = new StringBuilder();
        r0.append(r4);
        String r6 = " : cannot access";
    L11:
        r0.append(r6);
        Logger.i(r5, r0.toString());
        return Integer.MAX_VALUE;
    L10:
        r5 = TAG;
        r0 = new StringBuilder();
        r0.append(r4);
        r6 = " : function not found";
    L8:
        r5 = TAG;
        r0 = new StringBuilder();
        r0.append(r4);
        r6 = " : InvocationTargetException";
    L6:
        th = move-exception;
        Logger.i(TAG, r4 + " : throwable:" + th.getClass());
        return Integer.MAX_VALUE;
    L3:
        if (Build.VERSION.SDK_INT > 28) goto L16;
        final Method r1 = SignalStrength.class.getDeclaredMethod(r4, new Class[0]);     // Catch: Throwable -> L6 InvocationTargetException -> L8 IllegalAccessException -> L9 NoSuchMethodException -> L10
        AccessController.doPrivileged(new AnonymousClass1(r1));     // Catch: Throwable -> L6 InvocationTargetException -> L8 IllegalAccessException -> L9 NoSuchMethodException -> L10
        return ((Integer) r1.invoke(r3, new Object[0])).intValue();
    L16:
        return Integer.MAX_VALUE;
    }

    public static int getLteCqi(Context r4) {
        SignalStrength r5 = getSignalStrength(r4);
        if (r5 != null) goto L16;
        return Integer.MAX_VALUE;
    L16:
    L13:
        th = move-exception;
        Logger.i(TAG, "getLteCqi: throwable:" + th.getClass());
    L15:
        return Integer.MAX_VALUE;
    L6:
        if (Build.VERSION.SDK_INT <= 28) goto L12;
        List r6 = j.a(r5, CellSignalStrengthLte.class);     // Catch: Throwable -> L13
        if (r6.size() <= 0) goto L15;
        return l.a((CellSignalStrengthLte) r6.get(0));
    L12:
        return getInfoWithReflect(r5, "getLteCqi");
    }

    public static int getLteRsrp(Context r4) {
        SignalStrength r5 = getSignalStrength(r4);
        if (r5 != null) goto L16;
        return Integer.MAX_VALUE;
    L16:
    L13:
        th = move-exception;
        Logger.i(TAG, "getLteRsrp: throwable:" + th.getClass());
    L15:
        return Integer.MAX_VALUE;
    L6:
        if (Build.VERSION.SDK_INT <= 28) goto L12;
        List r6 = j.a(r5, CellSignalStrengthLte.class);     // Catch: Throwable -> L13
        if (r6.size() <= 0) goto L15;
        return i.a((CellSignalStrengthLte) r6.get(0));
    L12:
        return getInfoWithReflect(r5, "getLteRsrp");
    }

    public static int getLteRsrq(Context r4) {
        SignalStrength r5 = getSignalStrength(r4);
        if (r5 != null) goto L16;
        return Integer.MAX_VALUE;
    L16:
    L13:
        th = move-exception;
        Logger.i(TAG, "getLteRsrq: throwable:" + th.getClass());
    L15:
        return Integer.MAX_VALUE;
    L6:
        if (Build.VERSION.SDK_INT <= 28) goto L12;
        List r6 = j.a(r5, CellSignalStrengthLte.class);     // Catch: Throwable -> L13
        if (r6.size() <= 0) goto L15;
        return k.a((CellSignalStrengthLte) r6.get(0));
    L12:
        return getInfoWithReflect(r5, "getLteRsrq");
    }

    public static int getLteRssi(Context r4) {
        SignalStrength r5 = getSignalStrength(r4);
        if (r5 != null) goto L14;
        return Integer.MAX_VALUE;
    L14:
    L11:
        th = move-exception;
        Logger.i(TAG, "getLteRssi: throwable:" + th.getClass());
    L13:
        return Integer.MAX_VALUE;
    L6:
        if (Build.VERSION.SDK_INT <= 28) goto L13;
        List r6 = j.a(r5, CellSignalStrengthLte.class);     // Catch: Throwable -> L11
        if (r6.size() <= 0) goto L13;
        return n.a((CellSignalStrengthLte) r6.get(0));
    }

    public static int getLteRssnr(Context r4) {
        SignalStrength r5 = getSignalStrength(r4);
        if (r5 != null) goto L16;
        return Integer.MAX_VALUE;
    L16:
    L13:
        th = move-exception;
        Logger.i(TAG, "getLteRssnr: throwable:" + th.getClass());
    L15:
        return Integer.MAX_VALUE;
    L6:
        if (Build.VERSION.SDK_INT <= 28) goto L12;
        List r6 = j.a(r5, CellSignalStrengthLte.class);     // Catch: Throwable -> L13
        if (r6.size() <= 0) goto L15;
        return p.a((CellSignalStrengthLte) r6.get(0));
    L12:
        return getInfoWithReflect(r5, "getLteRssnr");
    }

    public static Map<String, Integer> getLteSignalInfo(Context r8) {
        HashMap r0 = new HashMap();
        SignalStrength r9 = getSignalStrength(r8);
        if (r9 != null) goto L17;
        return r0;
    L17:
    L13:
        th = move-exception;
        Logger.i(TAG, "getLteRssi: throwable:" + th.getClass());
    L15:
        return r0;
    L7:
        if (Build.VERSION.SDK_INT <= 28) goto L11;
        List r10 = j.a(r9, CellSignalStrengthLte.class);     // Catch: Throwable -> L13
        if (r10.size() <= 0) goto L16;
        r0.put(SignalType.LTE_DBM, Integer.valueOf(((CellSignalStrengthLte) r10.get(0)).getDbm()));     // Catch: Throwable -> L13
        r0.put(SignalType.LTE_RSRP, Integer.valueOf(i.a((CellSignalStrengthLte) r10.get(0))));     // Catch: Throwable -> L13
        r0.put(SignalType.LTE_RSRQ, Integer.valueOf(k.a((CellSignalStrengthLte) r10.get(0))));     // Catch: Throwable -> L13
        r0.put(SignalType.LTE_RSSNR, Integer.valueOf(p.a((CellSignalStrengthLte) r10.get(0))));     // Catch: Throwable -> L13
        r0.put(SignalType.LTE_CQI, Integer.valueOf(l.a((CellSignalStrengthLte) r10.get(0))));     // Catch: Throwable -> L13
        r0.put(SignalType.LTE_RSSI, Integer.valueOf(n.a((CellSignalStrengthLte) r10.get(0))));     // Catch: Throwable -> L13
    L16:
        goto L15
    L11:
        r0.put(SignalType.LTE_DBM, Integer.valueOf(getInfoWithReflect(r9, "getDbm")));     // Catch: Throwable -> L13
        r0.put(SignalType.LTE_RSRP, Integer.valueOf(getInfoWithReflect(r9, "getLteRsrp")));     // Catch: Throwable -> L13
        r0.put(SignalType.LTE_RSRQ, Integer.valueOf(getInfoWithReflect(r9, "getLteRsrq")));     // Catch: Throwable -> L13
        r0.put(SignalType.LTE_RSSNR, Integer.valueOf(getInfoWithReflect(r9, "getLteRssnr")));     // Catch: Throwable -> L13
        r0.put(SignalType.LTE_CQI, Integer.valueOf(getInfoWithReflect(r9, "getLteCqi")));     // Catch: Throwable -> L13
        goto L16
    }

    public static String getMNC(Context r3) {
        if (r3 != null) goto L6;
        return "unknown";
    L6:
        if (isSimReady(r3) == true) goto L8;
        return "unknown";
    L8:
        TelephonyManager r1 = null;
        Object r4 = ContextCompat.getSystemService(r3, "phone");
        if ((r4 instanceof TelephonyManager) == false) goto L11;
        r1 = (TelephonyManager) r4;
    L11:
        if (r1 != null) goto L14;
        Logger.e(TAG, "getSubscriptionOperatorType: other error!");
        return "unknown";
    L14:
        String r5 = r1.getNetworkOperator();
        if ("46001".equals(r5) == false) goto L17;
    L40:
        return "China_Unicom";
    L17:
        if ("46006".equals(r5) == true) goto L40;
        if ("46009".equals(r5) == true) goto L40;
        if ("46000".equals(r5) == false) goto L24;
    L39:
        return "China_Mobile";
    L24:
        if ("46002".equals(r5) == true) goto L39;
        if ("46004".equals(r5) == true) goto L39;
        if ("46007".equals(r5) == true) goto L39;
        if ("46003".equals(r5) == false) goto L33;
    L38:
        return "China_Telecom";
    L33:
        if ("46005".equals(r5) == true) goto L38;
        if ("46011".equals(r5) == true) goto L38;
        return "other";
    }

    public static int getMobileRsrp(Context r4) {
        SignalStrength r0 = getSignalStrength(r4);
        if (r0 != null) goto L14;
        return Integer.MAX_VALUE;
    L14:
    L11:
        th = move-exception;
        Logger.i(TAG, "getDbm: throwable:" + th.getClass());
        return Integer.MAX_VALUE;
    L6:
        if (Build.VERSION.SDK_INT <= 28) goto L10;
        return getMobileSingalStrengthUpPPlatfrom(r4);
    L10:
        return getInfoWithReflect(r0, "getDbm");
    }

    private static int getMobileSingalStrengthUpPPlatfrom(Context r4) {
        int r1 = Integer.MAX_VALUE;
        if (Build.VERSION.SDK_INT > 28) goto L5;
        return Integer.MAX_VALUE;
    L5:
        SignalStrength r0 = getSignalStrength(r4);
        if (r0 != null) goto L8;
        return Integer.MAX_VALUE;
    L8:
        int r5 = getNetworkType(r4);
        if (r5 != 3) goto L11;
        List r6 = j.a(r0, CellSignalStrengthCdma.class);     // Catch: Throwable -> L32
        if (r6.size() <= 0) goto L25;
        int r7 = ((CellSignalStrengthCdma) r6.get(0)).getDbm();     // Catch: Throwable -> L32
    L24:
        r1 = r7;
        return r1;
    L25:
        List r8 = j.a(r0, CellSignalStrengthTdscdma.class);     // Catch: Throwable -> L32
        if (r8.size() <= 0) goto L28;
        r7 = d.a((CellSignalStrengthTdscdma) r8.get(0));     // Catch: Throwable -> L32
        goto L24
    L28:
        List r9 = j.a(r0, CellSignalStrengthWcdma.class);     // Catch: Throwable -> L32
        if (r9.size() <= 0) goto L40;
        r7 = ((CellSignalStrengthWcdma) r9.get(0)).getDbm();     // Catch: Throwable -> L32
        goto L24
    L40:
        return Integer.MAX_VALUE;
    L11:
        if (r5 != 4) goto L13;
        List r10 = j.a(r0, CellSignalStrengthLte.class);     // Catch: Throwable -> L32
        if (r10.size() <= 0) goto L38;
        r7 = ((CellSignalStrengthLte) r10.get(0)).getDbm();     // Catch: Throwable -> L32
        goto L24
    L38:
        return Integer.MAX_VALUE;
    L13:
        if (r5 != 5) goto L41;
        List r11 = j.a(r0, CellSignalStrengthNr.class);     // Catch: Throwable -> L32
        if (r11.size() <= 0) goto L37;
        r7 = e.a((CellSignalStrengthNr) r11.get(0));     // Catch: Throwable -> L32
        goto L24
    L37:
        return Integer.MAX_VALUE;
    L41:
        return Integer.MAX_VALUE;
    L32:
        th = move-exception;
        Logger.i(TAG, "getMobileSingalStrength: throwable:" + th.getClass());
        return r1;
    }

    public static String getNetWorkNSAorSA() {
        HwTelephonyManager r0 = HwTelephonyManager.getDefault();     // Catch: Throwable -> L7
        int r1 = r0.getDefault4GSlotId();     // Catch: Throwable -> L7
        String r2 = TAG;     // Catch: Throwable -> L7
        Logger.v(r2, "phoneId " + r1);     // Catch: Throwable -> L7
        boolean r3 = r0.isNsaState(r1);     // Catch: Throwable -> L7
        Logger.v(r2, "isNsa " + r3);     // Catch: Throwable -> L7
        if (r3 == true) goto L11;
        return STR_SA;
    L11:
        return STR_NSA;
    L7:
        Logger.v(TAG, "isNsaState error");
        return null;
    }

    @SuppressLint({"MissingPermission"})
    public static NetworkInfo getNetworkInfo(Context r4) {
        if (ContextCompat.checkSelfPermission(r4, "android.permission.ACCESS_NETWORK_STATE") == false) goto L13;
        ConnectivityManager r5 = (ConnectivityManager) ContextCompat.getSystemService(r4, "connectivity");
        if (r5 == null) goto L14;
        return r5.getActiveNetworkInfo();
    L8:
        e = move-exception;
        Logger.i(TAG, "getActiveNetworkInfo failed, exception:" + e.getClass().getSimpleName() + e.getMessage());
        return null;
    L14:
        return null;
    L13:
        return null;
    }

    @SuppressLint({"MissingPermission"})
    public static NetworkInfo.DetailedState getNetworkStatus(Context r4) {
        NetworkInfo.DetailedState r0 = NetworkInfo.DetailedState.IDLE;
        if (r4 == null) goto L17;
        Object r1 = ContextCompat.getSystemService(r4, "connectivity");
        if ((r1 instanceof ConnectivityManager) == true) goto L19;
        Logger.i(TAG, "getNetworkStatus ConnectivityManager is null!");
        goto L17
    L19:
    L14:
        e = move-exception;
        Logger.i(TAG, "getNetworkStatus exception" + e.getClass().getSimpleName() + e.getMessage());
        goto L17
    L7:
        if (ContextCompat.checkSelfPermission(r4, "android.permission.ACCESS_NETWORK_STATE") == true) goto L9;
        return r0;
    L9:
        NetworkInfo r5 = ((ConnectivityManager) r1).getActiveNetworkInfo();     // Catch: RuntimeException -> L14
        if (r5 == null) goto L12;
        r0 = r5.getDetailedState();     // Catch: RuntimeException -> L14
    L18:
        goto L17
    L12:
        Logger.i(TAG, "getNetworkStatus networkIsConnected netInfo is null!");     // Catch: RuntimeException -> L14
    L17:
        return r0;
    }

    public static int getNetworkType(Context r1) {
        if (r1 != null) goto L6;
        return 0;
    L6:
        return getNetworkType(getNetworkInfo(r1), r1);
    }

    public static int getNetworkType(NetworkInfo r1) {
        return getNetworkType(r1, null);
    }

    public static int getNetworkType(NetworkInfo r5, Context r6) {
        if (r5 != null) goto L5;
    L34:
        return -1;
    L5:
        if (r5.isConnected() == false) goto L34;
        int r2 = r5.getType();
        if (1 != r2) goto L9;
        return 1;
    L9:
        if (13 == r2) goto L41;
        if (r2 != 0) goto L33;
        int r7 = getHwNetworkType(r6);
        Logger.v(TAG, "getHwNetworkType return is: " + r7);
        if (r7 != 0) goto L16;
        r7 = r5.getSubtype();
    L16:
        if (r7 == 20) goto L22;
        switch(r7) {
            case 1: goto L21;
            case 2: goto L21;
            case 3: goto L20;
            case 4: goto L21;
            case 5: goto L20;
            case 6: goto L20;
            case 7: goto L21;
            case 8: goto L20;
            case 9: goto L20;
            case 10: goto L20;
            case 11: goto L21;
            case 12: goto L20;
            case 13: goto L19;
            case 14: goto L20;
            case 15: goto L20;
            default: goto L18;
        };
    L18:
        int r8 = 0;
    L23:
        if (r8 != 0) goto L39;
        if (Build.VERSION.SDK_INT < 25) goto L39;
        if (r7 != 16) goto L29;
        return 2;
    L29:
        if (r7 != 17) goto L33;
        return 3;
    L39:
        return r8;
    L19:
        r8 = 4;
        goto L23
    L20:
        r8 = 3;
        goto L23
    L21:
        r8 = 2;
        goto L23
    L22:
        r8 = 5;
    L33:
        return 0;
    L41:
        return 1;
    }

    public static int getNrCsiRsrp(Context r4) {
    L12:
        th = move-exception;
        Logger.i(TAG, "getNrCsiRsrp: throwable:" + th.getClass());
    L14:
        return Integer.MAX_VALUE;
    L4:
        if (Build.VERSION.SDK_INT <= 28) goto L14;
        SignalStrength r5 = getSignalStrength(r4);     // Catch: Throwable -> L12
        if (r5 != null) goto L8;
        return Integer.MAX_VALUE;
    L8:
        List r6 = j.a(r5, CellSignalStrengthNr.class);     // Catch: Throwable -> L12
        if (r6.size() <= 0) goto L14;
        return g.a((CellSignalStrengthNr) r6.get(0));
    }

    public static int getNrCsiRsrq(Context r4) {
    L12:
        th = move-exception;
        Logger.i(TAG, "getNrCsiRsrq: throwable:" + th.getClass());
    L14:
        return Integer.MAX_VALUE;
    L4:
        if (Build.VERSION.SDK_INT <= 28) goto L14;
        SignalStrength r5 = getSignalStrength(r4);     // Catch: Throwable -> L12
        if (r5 != null) goto L8;
        return Integer.MAX_VALUE;
    L8:
        List r6 = j.a(r5, CellSignalStrengthNr.class);     // Catch: Throwable -> L12
        if (r6.size() <= 0) goto L14;
        return o.a((CellSignalStrengthNr) r6.get(0));
    }

    public static int getNrCsiSinr(Context r4) {
    L12:
        th = move-exception;
        Logger.i(TAG, "getNrCsiSinr: throwable:" + th.getClass());
    L14:
        return Integer.MAX_VALUE;
    L4:
        if (Build.VERSION.SDK_INT <= 28) goto L14;
        SignalStrength r5 = getSignalStrength(r4);     // Catch: Throwable -> L12
        if (r5 != null) goto L8;
        return Integer.MAX_VALUE;
    L8:
        List r6 = j.a(r5, CellSignalStrengthNr.class);     // Catch: Throwable -> L12
        if (r6.size() <= 0) goto L14;
        return f.a((CellSignalStrengthNr) r6.get(0));
    }

    public static Map<String, Integer> getNrSignalInfo(Context r4) {
        HashMap r0 = new HashMap();
        SignalStrength r5 = getSignalStrength(r4);
        if (r5 != null) goto L14;
        return r0;
    L14:
    L11:
        th = move-exception;
        Logger.i(TAG, "getLteRssi: throwable:" + th.getClass());
    L13:
        return r0;
    L6:
        if (Build.VERSION.SDK_INT <= 28) goto L13;
        List r6 = j.a(r5, CellSignalStrengthNr.class);     // Catch: Throwable -> L11
        if (r6.size() <= 0) goto L13;
        r0.put(SignalType.NR_DBM, Integer.valueOf(e.a((CellSignalStrengthNr) r6.get(0))));     // Catch: Throwable -> L11
        r0.put(SignalType.NR_CSIRSRP, Integer.valueOf(g.a((CellSignalStrengthNr) r6.get(0))));     // Catch: Throwable -> L11
        r0.put(SignalType.NR_CSIRSRQ, Integer.valueOf(o.a((CellSignalStrengthNr) r6.get(0))));     // Catch: Throwable -> L11
        r0.put(SignalType.NR_CSISINR, Integer.valueOf(f.a((CellSignalStrengthNr) r6.get(0))));     // Catch: Throwable -> L11
        r0.put(SignalType.NR_SSRSRP, Integer.valueOf(h.a((CellSignalStrengthNr) r6.get(0))));     // Catch: Throwable -> L11
        r0.put(SignalType.NR_SSRSRQ, Integer.valueOf(m.a((CellSignalStrengthNr) r6.get(0))));     // Catch: Throwable -> L11
        r0.put(SignalType.NR_SSSINR, Integer.valueOf(c.a((CellSignalStrengthNr) r6.get(0))));     // Catch: Throwable -> L11
        goto L13
    }

    public static int getNrSsRsrp(Context r4) {
    L12:
        th = move-exception;
        Logger.i(TAG, "getNrSsRsrp: throwable:" + th.getClass());
    L14:
        return Integer.MAX_VALUE;
    L4:
        if (Build.VERSION.SDK_INT <= 28) goto L14;
        SignalStrength r5 = getSignalStrength(r4);     // Catch: Throwable -> L12
        if (r5 != null) goto L8;
        return Integer.MAX_VALUE;
    L8:
        List r6 = j.a(r5, CellSignalStrengthNr.class);     // Catch: Throwable -> L12
        if (r6.size() <= 0) goto L14;
        return h.a((CellSignalStrengthNr) r6.get(0));
    }

    public static int getNrSsRsrq(Context r4) {
    L12:
        th = move-exception;
        Logger.i(TAG, "getNrSsRsrq: throwable:" + th.getClass());
    L14:
        return Integer.MAX_VALUE;
    L4:
        if (Build.VERSION.SDK_INT <= 28) goto L14;
        SignalStrength r5 = getSignalStrength(r4);     // Catch: Throwable -> L12
        if (r5 != null) goto L8;
        return Integer.MAX_VALUE;
    L8:
        List r6 = j.a(r5, CellSignalStrengthNr.class);     // Catch: Throwable -> L12
        if (r6.size() <= 0) goto L14;
        return m.a((CellSignalStrengthNr) r6.get(0));
    }

    public static int getNrSsSinr(Context r4) {
    L12:
        th = move-exception;
        Logger.i(TAG, "getNrSsSinr: throwable:" + th.getClass());
    L14:
        return Integer.MAX_VALUE;
    L4:
        if (Build.VERSION.SDK_INT <= 28) goto L14;
        SignalStrength r5 = getSignalStrength(r4);     // Catch: Throwable -> L12
        if (r5 != null) goto L8;
        return Integer.MAX_VALUE;
    L8:
        List r6 = j.a(r5, CellSignalStrengthNr.class);     // Catch: Throwable -> L12
        if (r6.size() <= 0) goto L14;
        return c.a((CellSignalStrengthNr) r6.get(0));
    }

    public static int getPrimaryNetworkType(Context r1) {
        return groupNetworkType(getNetworkType(getNetworkInfo(r1), r1));
    }

    public static int getPrimaryNetworkType(NetworkInfo r0) {
        return groupNetworkType(getNetworkType(r0));
    }

    private static SignalStrength getSignalStrength(Context r2) {
        if (r2 != null) goto L4;
        return null;
    L4:
        if (Build.VERSION.SDK_INT < 28) goto L11;
        Object r3 = ContextCompat.getSystemService(r2, "phone");
        if ((r3 instanceof TelephonyManager) == true) goto L8;
        return null;
    L8:
        return b.a(r.a((TelephonyManager) r3, q.a()));
    L11:
        return null;
    }

    public static String getWifiGatewayIp(Context r4) {
        if (r4 == null) goto L16;
        Object r5 = ContextCompat.getSystemService(r4.getApplicationContext(), "wifi");
        if ((r5 instanceof WifiManager) == true) goto L14;
        return " ";
    L14:
        int r6 = ((WifiManager) r5).getDhcpInfo().gateway;     // Catch: UnknownHostException -> L9 Throwable -> L11
        return InetAddress.getByAddress(new byte[]{(byte) (r6 & 255), (byte) ((r6 >> 8) & 255), (byte) ((r6 >> 16) & 255), (byte) ((r6 >> 24) & 255)}).getHostAddress();
    L11:
        e = move-exception;
        Logger.i(TAG, "getWifiGatewayIp error!" + e.getClass().getSimpleName() + e.getMessage());
        return " ";
    L16:
        return " ";
    }

    public static int getWifiRssi(Context r4) {
        if (r4 == null) goto L18;
        Object r5 = ContextCompat.getSystemService(r4.getApplicationContext(), "wifi");
        if ((r5 instanceof WifiManager) == true) goto L16;
        return INVALID_RSSI;
    L16:
        WifiInfo r6 = ((WifiManager) r5).getConnectionInfo();     // Catch: RuntimeException -> L13
        if (r6 != null) goto L10;
        return INVALID_RSSI;
    L10:
        if (r6.getBSSID() == null) goto L21;
        return r6.getRssi();
    L21:
        return INVALID_RSSI;
    L13:
        e = move-exception;
        Logger.i(TAG, "getWifiRssiLevel did not has permission!" + e.getClass().getSimpleName() + e.getMessage());
        return INVALID_RSSI;
    L18:
        return INVALID_RSSI;
    }

    public static int getWifiRssiLevel(Context r1) {
        return WifiManager.calculateSignalLevel(getWifiRssi(r1), 5);
    }

    private static int groupNetworkType(int r2) {
        if (r2 == (-1)) goto L15;
        if (r2 != 1) goto L6;
        return 1;
    L6:
        if (r2 != 2) goto L8;
    L14:
        return 6;
    L8:
        if (r2 == 3) goto L14;
        if (r2 == 4) goto L14;
        if (r2 == 5) goto L14;
        return 0;
    L15:
        return -1;
    }

    public static boolean isChangeToConnected(NetworkInfo r0, NetworkInfo r1) {
        if (r0 == null) goto L6;
        if (r0.isConnected() == false) goto L6;
        return false;
    L6:
        if (r1.isConnected() == false) goto L11;
        Logger.v(TAG, "Find network state changed to connected");
        return true;
    L11:
        return false;
    }

    public static boolean isConnectTypeChange(NetworkInfo r1, NetworkInfo r2) {
        if (r1 != null) goto L4;
        return false;
    L4:
        if (r1.isConnected() == true) goto L6;
        return false;
    L6:
        if (r2.isConnected() == true) goto L8;
        return false;
    L8:
        if (getPrimaryNetworkType(r1) == getPrimaryNetworkType(r2)) goto L15;
        Logger.v(TAG, "Find activity network changed");
        return true;
    L15:
        return false;
    }

    @Deprecated
    public static boolean isForeground(Context r0) {
        return ActivityUtil.isForeground(r0);
    }

    public static boolean isNetworkAvailable(Context r2) {
        if (ContextCompat.checkSelfPermission(r2, "android.permission.ACCESS_NETWORK_STATE") == false) goto L11;
        NetworkInfo r3 = getNetworkInfo(r2);
        if (r3 != null) goto L7;
    L9:
        return false;
    L7:
        if (r3.isConnected() == false) goto L9;
        return true;
    L11:
        return true;
    }

    public static boolean isSimReady(Context r1) {
        Object r2 = ContextCompat.getSystemService(r1, "phone");
        if ((r2 instanceof TelephonyManager) == false) goto L5;
        TelephonyManager r3 = (TelephonyManager) r2;
    L6:
        if (r3 != null) goto L8;
    L10:
        return false;
    L8:
        if (r3.getSimState() != 5) goto L10;
        return true;
    L5:
        r3 = null;
        goto L6
    }

    public static boolean isUserUnlocked(Context r2) {
        if (Build.VERSION.SDK_INT < 24) goto L14;
        UserManager r3 = (UserManager) ContextCompat.getSystemService(r2, "user");
        if (r3 == null) goto L15;
        return androidx.core.os.p.a(r3);
    L8:
        e = move-exception;
        Logger.e(TAG, "dealType rethrowFromSystemServer:", e);
        return true;
    L15:
        return true;
    L14:
        return true;
    }

    public static int netWork(Context r3) {
        int r4 = getNetworkType(r3);
        Logger.v(TAG, "newWorkType " + r4);
        if (r4 != 4) goto L9;
        if (TextUtils.equals(STR_NSA, getNetWorkNSAorSA()) == false) goto L14;
        return 7;
    L14:
        return r4;
    L9:
        if (r4 == 5) goto L11;
        return r4;
    L11:
        if (TextUtils.equals(STR_SA, getNetWorkNSAorSA()) == false) goto L16;
        return 8;
    L16:
        return r4;
    }

    @Deprecated
    public static NetworkInfo.DetailedState networkStatus(Context r0) {
        return getNetworkStatus(r0);
    }

    @SuppressLint({"MissingPermission"})
    public static int readDataSaverMode(Context r3) {
        int r0 = 0;
        if (r3 != null) goto L5;
    L18:
        return r0;
    L5:
        if (Build.VERSION.SDK_INT < 24) goto L18;
        if (ContextCompat.checkSelfPermission(r3, "android.permission.ACCESS_NETWORK_STATE") == false) goto L18;
        Object r4 = ContextCompat.getSystemService(r3, "connectivity");
        if ((r4 instanceof ConnectivityManager) == false) goto L18;
        ConnectivityManager r5 = (ConnectivityManager) r4;
    L16:
        e = move-exception;
        Logger.e(TAG, "SystemServer error:", e);
        goto L18
    L12:
        if (r5.isActiveNetworkMetered() == false) goto L14;
        r0 = m1.a(r5);     // Catch: RuntimeException -> L16
    L19:
        goto L18
    L14:
        Logger.v(TAG, "ConnectType is not Mobile Network!");     // Catch: RuntimeException -> L16
        goto L19
    }
}
