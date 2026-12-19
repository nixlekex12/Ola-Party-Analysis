package com.appsflyer.internal;

import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public final class AFb1vSDK implements AFb1ySDK {
    private static int AFLogger = 0;
    private static int afErrorLog = 1;
    private static int afRDLog = 98;
    private boolean AFInAppEventParameterName;
    private int AFInAppEventType;

    @NonNull
    private final Map<String, Object> AFKeystoreWrapper;
    private boolean afDebugLog;
    private String afInfoLog;
    private List<String> valueOf;
    private boolean values;

    static {
    }

    public AFb1vSDK() {
        this.valueOf = new ArrayList();
        this.values = true;
        this.AFKeystoreWrapper = new HashMap();
        this.afInfoLog = "-1";
        this.afDebugLog = true ^ AppsFlyerProperties.getInstance().getBoolean("disableProxy", false);
        this.AFInAppEventType = 0;
        this.AFInAppEventParameterName = false;
    }

    private static void AFKeystoreWrapper(int r6, boolean r7, String r8, int r9, int r10, Object[] r11) {
        if (r8 == null) goto L4;
        Object r12 = r8.toCharArray();
    L4:
        char[] r13 = (char[]) r12;
        Object r0 = AFg1lSDK.values;
        monitor-enter(r0);
        char[] r1 = new char[r9];     // Catch: Throwable -> L22
        AFg1lSDK.AFInAppEventParameterName = 0;     // Catch: Throwable -> L22
    L7:
        int r3 = AFg1lSDK.AFInAppEventParameterName;     // Catch: Throwable -> L22
        if (r3 >= r9) goto L10;
        AFg1lSDK.AFKeystoreWrapper = r13[r3];     // Catch: Throwable -> L22
        r1[AFg1lSDK.AFInAppEventParameterName] = (char) (AFg1lSDK.AFKeystoreWrapper + r6);     // Catch: Throwable -> L22
        int r4 = AFg1lSDK.AFInAppEventParameterName;     // Catch: Throwable -> L22
        r1[r4] = (char) (r1[r4] - afRDLog);     // Catch: Throwable -> L22
        AFg1lSDK.AFInAppEventParameterName = r4 + 1;     // Catch: Throwable -> L22
        goto L7
    L10:
        if (r10 <= 0) goto L12;
        AFg1lSDK.valueOf = r10;     // Catch: Throwable -> L22
        char[] r14 = new char[r9];     // Catch: Throwable -> L22
        System.arraycopy(r1, 0, r14, 0, r9);     // Catch: Throwable -> L22
        int r15 = AFg1lSDK.valueOf;     // Catch: Throwable -> L22
        System.arraycopy(r14, 0, r1, r9 - r15, r15);     // Catch: Throwable -> L22
        int r16 = AFg1lSDK.valueOf;     // Catch: Throwable -> L22
        System.arraycopy(r14, r16, r1, 0, r9 - r16);     // Catch: Throwable -> L22
    L12:
        if (r7 == false) goto L18;
        char[] r17 = new char[r9];     // Catch: Throwable -> L22
        AFg1lSDK.AFInAppEventParameterName = 0;     // Catch: Throwable -> L22
    L14:
        int r18 = AFg1lSDK.AFInAppEventParameterName;     // Catch: Throwable -> L22
        if (r18 >= r9) goto L17;
        r17[r18] = r1[(r9 - r18) - 1];     // Catch: Throwable -> L22
        AFg1lSDK.AFInAppEventParameterName = r18 + 1;     // Catch: Throwable -> L22
        goto L14
    L17:
        r1 = r17;
    L18:
        String r19 = new String(r1);     // Catch: Throwable -> L22
        monitor-exit(r0);     // Catch: Throwable -> L22
        r11[0] = r19;
        return;
    L22:
        th = move-exception;
        throw th;
    }

    @NonNull
    private synchronized Map<String, Object> AFLogger() {
        monitor-enter(this);
        int r0 = AFLogger + 111;     // Catch: Throwable -> L16
        afErrorLog = r0 % TJ.FLAG_FORCESSE3;     // Catch: Throwable -> L16
        if ((r0 % 2) != 0) goto L6;
        char r1 = 'F';
    L7:
        if (r1 != 'X') goto L11;
        this.AFKeystoreWrapper.put(RemoteMessageConst.DATA, this.valueOf);     // Catch: Throwable -> L16
        afDebugLog();     // Catch: Throwable -> L16
        Map<String, Object> r2 = this.AFKeystoreWrapper;     // Catch: Throwable -> L16
        monitor-exit(this);
        return r2;
    L11:
        this.AFKeystoreWrapper.put(RemoteMessageConst.DATA, this.valueOf);     // Catch: Throwable -> L16
        afDebugLog();     // Catch: Throwable -> L16
        throw null;     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;     // Catch: Throwable -> L16
    L6:
        r1 = 'X';
    L16:
        th = move-exception;
        throw th;
    }

    private synchronized void afDebugLog() {
        monitor-enter(this);
        this.valueOf = new ArrayList();     // Catch: Throwable -> L14
        boolean r0 = false;
        this.AFInAppEventType = 0;     // Catch: Throwable -> L14
        int r1 = afErrorLog + 29;     // Catch: Throwable -> L14
        AFLogger = r1 % TJ.FLAG_FORCESSE3;     // Catch: Throwable -> L14
        if ((r1 % 2) == 0) goto L7;
        r0 = true;
    L7:
        if (r0 == true) goto L18;
        monitor-exit(this);
        return;
    L18:
        throw null;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    private boolean afRDLog() {
        if (this.afDebugLog == false) goto L5;
        char r0 = '3';
    L7:
        if (r0 != '@') goto L9;
    L27:
        return false;
    L9:
        if (this.values == true) goto L25;
        int r1 = afErrorLog + 17;
        AFLogger = r1 % TJ.FLAG_FORCESSE3;
        if ((r1 % 2) == 0) goto L13;
        boolean r2 = false;
    L14:
        if (r2 == false) goto L28;
        if (this.AFInAppEventParameterName == false) goto L18;
        boolean r3 = false;
    L19:
        if (r3 == false) goto L25;
    L18:
        r3 = true;
        goto L19
    L28:
        throw null;     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        throw th;
    L13:
        r2 = true;
    L25:
        int r4 = AFLogger + 117;
        afErrorLog = r4 % TJ.FLAG_FORCESSE3;
        int r5 = r4 % 2;
        return true;
    L5:
        r0 = '@';
        goto L7
    }

    @VisibleForTesting
    private Map<String, Object> valueOf(String r3, PackageManager r4, AFb1bSDK r5) {
        int r0 = afErrorLog + 31;
        AFLogger = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        values(r3, r4, r5.onInstallConversionDataLoadedNative());
        Map<String, Object> r6 = AFLogger();
        int r7 = AFLogger + 83;
        afErrorLog = r7 % TJ.FLAG_FORCESSE3;
        int r8 = r7 % 2;
        return r6;
    }

    private synchronized void valueOf(String r11, String r12, String r13) {
        monitor-enter(this);
        Map<String, Object> r0 = this.AFKeystoreWrapper;     // Catch: Throwable -> L43
        Object[] r9 = new Object[1];     // Catch: Throwable -> L43
        AFKeystoreWrapper(201 - View.MeasureSpec.getSize(0), true, "�\u0007\ufffa\u000b\ufffb", TextUtils.getOffsetBefore("", 0) + 5, TextUtils.lastIndexOf("", '0') + 6, r9);     // Catch: Throwable -> L43
        r0.put(((String) r9[0]).intern(), Build.BRAND);     // Catch: Throwable -> L43
        this.AFKeystoreWrapper.put("model", Build.MODEL);     // Catch: Throwable -> L43
        this.AFKeystoreWrapper.put("platform", "Android");     // Catch: Throwable -> L43
        this.AFKeystoreWrapper.put("platform_version", Build.VERSION.RELEASE);     // Catch: Throwable -> L43
        if (r11 != null) goto L7;
    L18:
        if (r12 == null) goto L20;
        boolean r14 = false;
    L21:
        if (r14 == true) goto L30;
        if (r12.length() <= 0) goto L30;
        int r15 = afErrorLog + 81;     // Catch: Throwable -> L16
        AFLogger = r15 % TJ.FLAG_FORCESSE3;     // Catch: Throwable -> L16
        int r16 = r15 % 2;     // Catch: Throwable -> L16
        this.AFKeystoreWrapper.put("imei", r12);     // Catch: Throwable -> L43
        int r17 = afErrorLog + 117;     // Catch: Throwable -> L16
        AFLogger = r17 % TJ.FLAG_FORCESSE3;     // Catch: Throwable -> L16
        if ((r17 % 2) != 0) goto L30;
    L30:
        if (r13 == null) goto L32;
        char r18 = ')';
    L33:
        if (r18 == 'F') goto L41;
        int r19 = AFLogger + 101;     // Catch: Throwable -> L16
        afErrorLog = r19 % TJ.FLAG_FORCESSE3;     // Catch: Throwable -> L16
        int r110 = r19 % 2;     // Catch: Throwable -> L16
        if (r13.length() <= 0) goto L41;
        this.AFKeystoreWrapper.put("android_id", r13);     // Catch: Throwable -> L43
    L16:
        th = move-exception;
        throw th;
    L41:
        monitor-exit(this);
        return;
    L32:
        r18 = 'F';
        goto L33
    L20:
        r14 = true;
        goto L21
    L7:
        if (r11.length() <= 0) goto L9;
        char r3 = 'V';
    L10:
        if (r3 != 'V') goto L18;
        int r4 = AFLogger + 7;     // Catch: Throwable -> L16
        afErrorLog = r4 % TJ.FLAG_FORCESSE3;     // Catch: Throwable -> L16
        int r5 = r4 % 2;     // Catch: Throwable -> L16
        this.AFKeystoreWrapper.put("advertiserId", r11);     // Catch: Throwable -> L43
        int r111 = afErrorLog + 103;     // Catch: Throwable -> L16
        AFLogger = r111 % TJ.FLAG_FORCESSE3;     // Catch: Throwable -> L16
        int r112 = r111 % 2;     // Catch: Throwable -> L16
        goto L18
    L9:
        r3 = 2;
    }

    private synchronized void valueOf(String r3, String r4, String r5, String r6) {
        monitor-enter(this);
        this.AFKeystoreWrapper.put(HianalyticsBaseData.SDK_VERSION, r3);     // Catch: Throwable -> L44
        if (r4 == null) goto L7;
        char r0 = 'H';
    L8:
        if (r0 == 29) goto L17;
        int r7 = afErrorLog + 119;     // Catch: Throwable -> L14
        AFLogger = r7 % TJ.FLAG_FORCESSE3;     // Catch: Throwable -> L14
        int r8 = r7 % 2;     // Catch: Throwable -> L14
        if (r4.length() <= 0) goto L17;
        int r9 = AFLogger + 77;     // Catch: Throwable -> L14
        afErrorLog = r9 % TJ.FLAG_FORCESSE3;     // Catch: Throwable -> L14
        int r10 = r9 % 2;     // Catch: Throwable -> L14
        this.AFKeystoreWrapper.put("devkey", r4);     // Catch: Throwable -> L44
    L14:
        th = move-exception;
        throw th;
    L17:
        if (r5 == null) goto L19;
        char r11 = ')';
    L20:
        if (r11 == '#') goto L26;
        if (r5.length() <= 0) goto L26;
        this.AFKeystoreWrapper.put("originalAppsFlyerId", r5);     // Catch: Throwable -> L44
        int r12 = afErrorLog + 63;     // Catch: Throwable -> L14
        AFLogger = r12 % TJ.FLAG_FORCESSE3;     // Catch: Throwable -> L14
        int r13 = r12 % 2;     // Catch: Throwable -> L14
    L26:
        if (r6 == null) goto L28;
        char r14 = 24;
    L29:
        if (r14 != 'R') goto L32;
    L42:
        monitor-exit(this);
        return;
    L32:
        if (r6.length() <= 0) goto L34;
        char r15 = 28;
    L35:
        if (r15 != 28) goto L42;
        int r16 = afErrorLog + 27;     // Catch: Throwable -> L14
        AFLogger = r16 % TJ.FLAG_FORCESSE3;     // Catch: Throwable -> L14
        int r17 = r16 % 2;     // Catch: Throwable -> L14
        this.AFKeystoreWrapper.put("uid", r6);     // Catch: Throwable -> L44
    L34:
        r15 = 'A';
        goto L35
    L28:
        r14 = 'R';
        goto L29
    L19:
        r11 = '#';
        goto L20
    L7:
        r0 = 29;
    }

    private synchronized void valueOf(String r4, String r5, String... r6) {
        monitor-enter(this);
    L32:
        th = move-exception;
        throw th;
    L4:
        if (afRDLog() == false) goto L6;
        char r0 = 'A';
    L7:
        if (r0 == '%') goto L30;
        int r1 = afErrorLog + 35;     // Catch: Throwable -> L32
        AFLogger = r1 % TJ.FLAG_FORCESSE3;     // Catch: Throwable -> L32
        int r2 = r1 % 2;     // Catch: Throwable -> L32
        if (this.AFInAppEventType >= 98304) goto L30;
        long r3 = System.currentTimeMillis();     // Catch: Throwable -> L28
        String r7 = TextUtils.join(", ", r6);     // Catch: Throwable -> L28
        if (r4 == null) goto L15;
        StringBuilder r8 = new StringBuilder();     // Catch: Throwable -> L28
        r8.append(r3);     // Catch: Throwable -> L28
        r8.append(" ");     // Catch: Throwable -> L28
        r8.append(Thread.currentThread().getId());     // Catch: Throwable -> L28
        r8.append(" _/AppsFlyer_6.11.2 [");     // Catch: Throwable -> L28
        r8.append(r4);     // Catch: Throwable -> L28
        r8.append("] ");     // Catch: Throwable -> L28
        r8.append(r5);     // Catch: Throwable -> L28
        r8.append(" ");     // Catch: Throwable -> L28
        r8.append(r7);     // Catch: Throwable -> L28
        String r9 = r8.toString();     // Catch: Throwable -> L28
    L16:
        this.valueOf.add(r9);     // Catch: Throwable -> L28
        boolean r10 = true;
        this.AFInAppEventType += r9.length() << 1;     // Catch: Throwable -> L28
        int r11 = afErrorLog + 45;     // Catch: Throwable -> L32
        AFLogger = r11 % TJ.FLAG_FORCESSE3;     // Catch: Throwable -> L32
        if ((r11 % 2) != 0) goto L21;
        r10 = false;
    L21:
        if (r10 == true) goto L35;
        monitor-exit(this);
        return;
    L35:
        throw null;     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        throw th;     // Catch: Throwable -> L32
    L15:
        StringBuilder r12 = new StringBuilder();     // Catch: Throwable -> L28
        r12.append(r3);     // Catch: Throwable -> L28
        r12.append(" ");     // Catch: Throwable -> L28
        r12.append(Thread.currentThread().getId());     // Catch: Throwable -> L28
        r12.append(" ");     // Catch: Throwable -> L28
        r12.append(r5);     // Catch: Throwable -> L28
        r12.append("/AppsFlyer_6.11.2 ");     // Catch: Throwable -> L28
        r12.append(r7);     // Catch: Throwable -> L28
        r9 = r12.toString();     // Catch: Throwable -> L28
    L29:
        return;
    L30:
        monitor-exit(this);
        return;
    L6:
        r0 = '%';
        goto L7
    }

    private static String[] valueOf(String r5, StackTraceElement[] r6) {
        int r0 = afErrorLog + 119;
        int r1 = r0 % TJ.FLAG_FORCESSE3;
        AFLogger = r1;
        int r3 = 1;
        if ((r0 % 2) == 0) goto L5;
        boolean r2 = false;
    L6:
        if (r2 != true) goto L33;
        if (r6 != null) goto L26;
    L18:
        int r7 = r1 + 15;
        afErrorLog = r7 % TJ.FLAG_FORCESSE3;
        int r8 = r7 % 2;
        String[] r9 = {r5};
        int r4 = r1 + 93;
        afErrorLog = r4 % TJ.FLAG_FORCESSE3;
        if ((r4 % 2) == 0) goto L31;
        return r9;
    L31:
        int r10 = 81 / 0;     // Catch: Throwable -> L23
        return r9;
    L23:
        th = move-exception;
        throw th;
    L26:
        String[] r11 = new String[r6.length + 1];
        r11[0] = r5;
    L28:
        if (r3 >= r6.length) goto L30;
        r11[r3] = r6[r3].toString();
        r3 = r3 + 1;
        goto L28
    L30:
        return r11;
    L33:
        int r12 = 8 / 0;     // Catch: Throwable -> L15
        if (r6 != null) goto L12;
        char r13 = '`';
    L13:
        if (r13 == '@') goto L26;
    L12:
        r13 = '@';
    L15:
        th = move-exception;
        throw th;
    L5:
        r2 = true;
        goto L6
    }

    private synchronized void values(String r7, PackageManager r8, AFe1pSDK r9) {
        monitor-enter(this);
        int r0 = afErrorLog + 83;     // Catch: Throwable -> L25
        AFLogger = r0 % TJ.FLAG_FORCESSE3;     // Catch: Throwable -> L25
        int r1 = r0 % 2;     // Catch: Throwable -> L25
        AppsFlyerProperties r2 = AppsFlyerProperties.getInstance();     // Catch: Throwable -> L25
        String r3 = r2.getString("remote_debug_static_data");     // Catch: Throwable -> L25
        this.AFKeystoreWrapper.clear();     // Catch: Throwable -> L25
        if (r3 != null) goto L30;
        AFa1dSDK r4 = AFa1dSDK.AFInAppEventType();     // Catch: Throwable -> L25
        valueOf(r2.getString("advertiserId"), r9.valueOf, r4.afDebugLog);     // Catch: Throwable -> L25
        StringBuilder r10 = new StringBuilder("6.11.2.");     // Catch: Throwable -> L25
        r10.append(AFa1dSDK.values);     // Catch: Throwable -> L25
        valueOf(r10.toString(), r4.AFInAppEventParameterName().onInstallConversionDataLoadedNative().AFInAppEventParameterName, r2.getString("KSAppsFlyerId"), r2.getString("uid"));     // Catch: Throwable -> L25
        int r11 = r8.getPackageInfo(r7, 0).versionCode;     // Catch: Throwable -> L28
        String r12 = r2.getString("channel");     // Catch: Throwable -> L28
        String r5 = r2.getString("preInstallName");     // Catch: Throwable -> L28
        values(r7, String.valueOf(r11), r12, r5);     // Catch: Throwable -> L28
        int r13 = AFLogger + 57;     // Catch: Throwable -> L25
        afErrorLog = r13 % TJ.FLAG_FORCESSE3;     // Catch: Throwable -> L25
        int r14 = r13 % 2;     // Catch: Throwable -> L25
    L11:
        r2.set("remote_debug_static_data", new JSONObject(this.AFKeystoreWrapper).toString());     // Catch: Throwable -> L25
    L12:
        this.AFKeystoreWrapper.put("launch_counter", this.afInfoLog);     // Catch: Throwable -> L25
        int r15 = AFLogger + 55;     // Catch: Throwable -> L25
        afErrorLog = r15 % TJ.FLAG_FORCESSE3;     // Catch: Throwable -> L25
        if ((r15 % 2) != 0) goto L15;
        char r16 = 0;
    L16:
        if (r16 == 0) goto L32;
        monitor-exit(this);
        return;
    L32:
        int r17 = 88 / 0;     // Catch: Throwable -> L23
        monitor-exit(this);
        return;
    L23:
        th = move-exception;
        throw th;     // Catch: Throwable -> L25
    L15:
        r16 = 25;
        goto L16
    L30:
        this.AFKeystoreWrapper.putAll(AFa1tSDK.AFInAppEventParameterName(new JSONObject(r3)));     // Catch: Throwable -> L29
    L25:
        th = move-exception;
        throw th;
    }

    private synchronized void values(String r6, String r7, String r8, String r9) {
        monitor-enter(this);
        boolean r0 = true;
        if (r6 != null) goto L70;
    L22:
        if (r7 != null) goto L25;
        r0 = false;
    L25:
        if (r0 == false) goto L40;
        int r10 = AFLogger + 57;     // Catch: Throwable -> L20
        afErrorLog = r10 % TJ.FLAG_FORCESSE3;     // Catch: Throwable -> L20
        if ((r10 % 2) != 0) goto L30;
        char r11 = 'H';
    L31:
        if (r11 == 29) goto L33;
        r7.length();     // Catch: Throwable -> L68
        throw null;     // Catch: Throwable -> L68
    L33:
        if (r7.length() <= 0) goto L40;
        this.AFKeystoreWrapper.put("app_version", r7);     // Catch: Throwable -> L68
        int r12 = AFLogger + 47;     // Catch: Throwable -> L20
        afErrorLog = r12 % TJ.FLAG_FORCESSE3;     // Catch: Throwable -> L20
        int r13 = r12 % 2;     // Catch: Throwable -> L20
        goto L40
    L30:
        r11 = 29;
    L40:
        if (r8 == null) goto L42;
        char r14 = 28;
    L43:
        if (r14 == 28) goto L46;
    L49:
        if (r9 == null) goto L51;
        char r15 = 16;
    L52:
        if (r15 == '1') goto L66;
        int r16 = AFLogger + 109;     // Catch: Throwable -> L20
        afErrorLog = r16 % TJ.FLAG_FORCESSE3;     // Catch: Throwable -> L20
        int r17 = r16 % 2;     // Catch: Throwable -> L20
        if (r9.length() <= 0) goto L58;
        char r18 = '$';
    L59:
        if (r18 != '$') goto L66;
        int r19 = afErrorLog + 97;     // Catch: Throwable -> L20
        AFLogger = r19 % TJ.FLAG_FORCESSE3;     // Catch: Throwable -> L20
        int r20 = r19 % 2;     // Catch: Throwable -> L20
        this.AFKeystoreWrapper.put("preInstall", r9);     // Catch: Throwable -> L68
    L20:
        th = move-exception;
        throw th;
    L58:
        r18 = ',';
    L66:
        monitor-exit(this);
        return;
    L51:
        r15 = '1';
        goto L52
    L46:
        if (r8.length() <= 0) goto L49;
        this.AFKeystoreWrapper.put("channel", r8);     // Catch: Throwable -> L68
        goto L49
    L42:
        r14 = '2';
        goto L43
    L70:
        char r3 = 15;
        int r2 = afErrorLog + 15;     // Catch: Throwable -> L20
        AFLogger = r2 % TJ.FLAG_FORCESSE3;     // Catch: Throwable -> L20
        if ((r2 % 2) == 0) goto L14;
        int r4 = 50 / 0;     // Catch: Throwable -> L68
        if (r6.length() > 0) goto L11;
        r3 = 'A';
    L11:
        if (r3 == 'A') goto L22;
    L15:
        this.AFKeystoreWrapper.put(HiAnalyticsConstant.BI_KEY_APP_ID, r6);     // Catch: Throwable -> L68
        int r21 = afErrorLog + 73;     // Catch: Throwable -> L20
        AFLogger = r21 % TJ.FLAG_FORCESSE3;     // Catch: Throwable -> L20
        if ((r21 % 2) == 0) goto L22;
        goto L22
    L14:
        if (r6.length() <= 0) goto L22;
    }

    @Override // com.appsflyer.internal.AFb1ySDK
    public final void AFInAppEventParameterName() {
        int r0 = afErrorLog;
        int r1 = r0 + 107;
        AFLogger = r1 % TJ.FLAG_FORCESSE3;
        if ((r1 % 2) == 0) goto L5;
        boolean r2 = false;
    L6:
        if (r2 == false) goto L8;
        this.afDebugLog = false;
    L9:
        int r3 = r0 + 125;
        AFLogger = r3 % TJ.FLAG_FORCESSE3;
        int r4 = r3 % 2;
        return;
    L8:
        this.afDebugLog = true;
        goto L9
    L5:
        r2 = true;
        goto L6
    }

    @Override // com.appsflyer.internal.AFb1ySDK
    public final void AFInAppEventParameterName(String r2, PackageManager r3, AFb1bSDK r4) {
        AFd1dSDK r5 = new AFd1dSDK(valueOf(r2, r3, r4), r4);     // Catch: Throwable -> L5
        AFd1xSDK r6 = r4.afWarnLog();     // Catch: Throwable -> L5
        r6.AFInAppEventParameterName.execute(new AFd1xSDK.AnonymousClass2(r6, r5));     // Catch: Throwable -> L5
        int r7 = AFLogger + 91;
        afErrorLog = r7 % TJ.FLAG_FORCESSE3;
        int r8 = r7 % 2;
        return;
    L5:
        th = move-exception;
        AFLogger.afErrorLogForExcManagerOnly("could not send proxy data", th);
    }

    @Override // com.appsflyer.internal.AFb1ySDK
    public final void AFInAppEventParameterName(String r4, String r5) {
        int r0 = afErrorLog + 15;
        AFLogger = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        valueOf(null, r4, new String[]{r5});
        int r6 = AFLogger + 61;
        afErrorLog = r6 % TJ.FLAG_FORCESSE3;
        int r7 = r6 % 2;
    }

    @Override // com.appsflyer.internal.AFb1ySDK
    public final void AFInAppEventParameterName(String r3, String... r4) {
        int r0 = afErrorLog + 9;
        AFLogger = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        valueOf("public_api_call", r3, r4);
        int r5 = afErrorLog + 17;
        AFLogger = r5 % TJ.FLAG_FORCESSE3;
        if ((r5 % 2) == 0) goto L5;
        boolean r6 = true;
    L6:
        if (r6 == true) goto L12;
        return;
    L12:
        throw null;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    L5:
        r6 = false;
        goto L6
    }

    @Override // com.appsflyer.internal.AFb1ySDK
    public final void AFInAppEventParameterName(Throwable r6) {
        int r0 = afErrorLog + 91;
        AFLogger = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        Throwable r2 = r6.getCause();
        String r3 = r6.getClass().getSimpleName();
        if (r2 != null) goto L5;
        boolean r4 = false;
    L6:
        if (r4 == false) goto L8;
        String r5 = r2.getMessage();
    L10:
        if (r2 != null) goto L12;
        char r7 = 25;
    L13:
        if (r7 == ' ') goto L15;
        StackTraceElement[] r8 = r6.getStackTrace();
    L16:
        valueOf("exception", r3, valueOf(r5, r8));
        return;
    L15:
        r8 = r2.getStackTrace();
        int r9 = AFLogger + 85;
        afErrorLog = r9 % TJ.FLAG_FORCESSE3;
        int r10 = r9 % 2;
        goto L16
    L12:
        r7 = ' ';
        goto L13
    L8:
        r5 = r6.getMessage();
        goto L10
    L5:
        r4 = true;
        goto L6
    }

    @Override // com.appsflyer.internal.AFb1ySDK
    public final synchronized void AFInAppEventType() {
        monitor-enter(this);
        int r0 = afErrorLog + 65;     // Catch: Throwable -> L15
        AFLogger = r0 % TJ.FLAG_FORCESSE3;     // Catch: Throwable -> L15
        int r1 = r0 % 2;     // Catch: Throwable -> L15
        this.values = false;     // Catch: Throwable -> L15
        afDebugLog();     // Catch: Throwable -> L15
        int r2 = AFLogger + 97;     // Catch: Throwable -> L15
        afErrorLog = r2 % TJ.FLAG_FORCESSE3;     // Catch: Throwable -> L15
        if ((r2 % 2) != 0) goto L7;
        char r3 = 'T';
    L8:
        if (r3 != '(') goto L18;
        monitor-exit(this);
        return;
    L18:
        throw null;     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;     // Catch: Throwable -> L15
    L7:
        r3 = '(';
    L15:
        th = move-exception;
        throw th;
    }

    @Override // com.appsflyer.internal.AFb1ySDK
    public final void AFInAppEventType(String r6, int r7, String r8) {
        int r0 = afErrorLog + 57;
        AFLogger = r0 % TJ.FLAG_FORCESSE3;
        boolean r2 = false;
        if ((r0 % 2) == 0) goto L5;
        boolean r1 = true;
    L7:
        if (r1 == false) goto L9;
        String[] r3 = new String[2];
        r3[1] = String.valueOf(r7);
        r3[1] = r8;
        valueOf("server_response", r6, r3);
    L10:
        int r9 = afErrorLog + 17;
        AFLogger = r9 % TJ.FLAG_FORCESSE3;
        if ((r9 % 2) != 0) goto L14;
        r2 = true;
    L14:
        if (r2 != true) goto L20;
        return;
    L20:
        throw null;     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    L9:
        valueOf("server_response", r6, new String[]{String.valueOf(r7), r8});
        goto L10
    L5:
        r1 = false;
        goto L7
    }

    @Override // com.appsflyer.internal.AFb1ySDK
    public final void AFInAppEventType(String r3, String r4) {
        int r0 = afErrorLog + 111;
        AFLogger = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        valueOf("server_request", r3, new String[]{r4});
        int r5 = afErrorLog + 17;
        AFLogger = r5 % TJ.FLAG_FORCESSE3;
        if ((r5 % 2) == 0) goto L5;
        char r6 = 'A';
    L6:
        if (r6 != 20) goto L12;
        return;
    L12:
        throw null;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    L5:
        r6 = 20;
        goto L6
    }

    @Override // com.appsflyer.internal.AFb1ySDK
    public final synchronized void AFKeystoreWrapper() {
        monitor-enter(this);
        valueOf("r_debugging_off", new SimpleDateFormat("yyyy-MM-dd HH:mm:ssZ", Locale.ENGLISH).format(Long.valueOf(System.currentTimeMillis())), new String[0]);     // Catch: Throwable -> L16
        this.AFInAppEventParameterName = false;     // Catch: Throwable -> L16
        this.values = false;     // Catch: Throwable -> L16
        int r0 = AFLogger + 9;     // Catch: Throwable -> L16
        afErrorLog = r0 % TJ.FLAG_FORCESSE3;     // Catch: Throwable -> L16
        if ((r0 % 2) != 0) goto L6;
        boolean r1 = false;
    L7:
        if (r1 == false) goto L19;
        monitor-exit(this);
        return;
    L19:
        int r2 = 32 / 0;     // Catch: Throwable -> L14
        monitor-exit(this);
        return;
    L14:
        th = move-exception;
        throw th;     // Catch: Throwable -> L16
    L6:
        r1 = true;
    L16:
        th = move-exception;
        throw th;
    }

    @Override // com.appsflyer.internal.AFb1ySDK
    public final boolean afErrorLog() {
        int r0 = AFLogger;
        int r1 = r0 + 89;
        afErrorLog = r1 % TJ.FLAG_FORCESSE3;
        if ((r1 % 2) != 0) goto L5;
        char r2 = '\'';
    L6:
        if (r2 != 'c') goto L13;
        boolean r3 = this.AFInAppEventParameterName;
        int r4 = r0 + 47;
        afErrorLog = r4 % TJ.FLAG_FORCESSE3;
        int r5 = r4 % 2;
        return r3;
    L13:
        throw null;     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L5:
        r2 = 'c';
        goto L6
    }

    @Override // com.appsflyer.internal.AFb1ySDK
    public final synchronized void valueOf() {
        monitor-enter(this);
        int r0 = AFLogger + 97;     // Catch: Throwable -> L6
        afErrorLog = r0 % TJ.FLAG_FORCESSE3;     // Catch: Throwable -> L6
        int r1 = r0 % 2;     // Catch: Throwable -> L6
        this.AFKeystoreWrapper.clear();     // Catch: Throwable -> L6
        this.valueOf.clear();     // Catch: Throwable -> L6
        this.AFInAppEventType = 0;     // Catch: Throwable -> L6
        int r2 = afErrorLog + 65;     // Catch: Throwable -> L6
        AFLogger = r2 % TJ.FLAG_FORCESSE3;     // Catch: Throwable -> L6
        int r3 = r2 % 2;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.appsflyer.internal.AFb1ySDK
    public final synchronized void values() {
        monitor-enter(this);
        this.AFInAppEventParameterName = true;     // Catch: Throwable -> L17
        valueOf("r_debugging_on", new SimpleDateFormat("yyyy-MM-dd HH:mm:ssZ", Locale.ENGLISH).format(Long.valueOf(System.currentTimeMillis())), new String[0]);     // Catch: Throwable -> L17
        int r1 = AFLogger + 5;     // Catch: Throwable -> L17
        afErrorLog = r1 % TJ.FLAG_FORCESSE3;     // Catch: Throwable -> L17
        if ((r1 % 2) != 0) goto L7;
        boolean r2 = true;
    L8:
        if (r2 == true) goto L20;
        monitor-exit(this);
        return;
    L20:
        int r0 = 20 / 0;     // Catch: Throwable -> L15
        monitor-exit(this);
        return;
    L15:
        th = move-exception;
        throw th;     // Catch: Throwable -> L17
    L7:
        r2 = false;
    L17:
        th = move-exception;
        throw th;
    }

    @Override // com.appsflyer.internal.AFb1ySDK
    public final synchronized void values(String r4) {
        monitor-enter(this);
        int r0 = AFLogger;     // Catch: Throwable -> L16
        int r1 = r0 + 65;     // Catch: Throwable -> L16
        afErrorLog = r1 % TJ.FLAG_FORCESSE3;     // Catch: Throwable -> L16
        if ((r1 % 2) != 0) goto L6;
        boolean r2 = true;
    L7:
        if (r2 == true) goto L11;
        this.afInfoLog = r4;     // Catch: Throwable -> L16
        int r3 = r0 + 35;     // Catch: Throwable -> L16
        afErrorLog = r3 % TJ.FLAG_FORCESSE3;     // Catch: Throwable -> L16
        int r5 = r3 % 2;     // Catch: Throwable -> L16
        monitor-exit(this);
        return;
    L11:
        this.afInfoLog = r4;     // Catch: Throwable -> L16
        throw null;     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;     // Catch: Throwable -> L16
    L6:
        r2 = false;
    L16:
        th = move-exception;
        throw th;
    }
}
