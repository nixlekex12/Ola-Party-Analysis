package com.appsflyer.internal;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.google.android.gms.common.ConnectionResult;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.lang.ref.WeakReference;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import org.json.JSONObject;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public final class AFc1nSDK {

    @VisibleForTesting
    private static String AFInAppEventParameterName = null;

    @VisibleForTesting
    private static String AFInAppEventType = null;
    private static int afDebugLog = 1;
    private static int afErrorLog;
    private static long afInfoLog;
    public static String valueOf;
    private final AFc1qSDK AFKeystoreWrapper;
    private final AFc1cSDK AFLogger;
    private final AppsFlyerProperties afRDLog;
    private final AFb1dSDK values;

    static {
        AFInAppEventParameterName();
        AFInAppEventType = "https://%smonitorsdk.%s/remote-debug?app_id=";
        valueOf = "https://%sgcdsdk.%s/install_data/v5.0/";
        AFInAppEventParameterName = "https://%sonelink.%s/shortlink-sdk/v2";
        int r0 = afDebugLog + 57;
        afErrorLog = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
    }

    public AFc1nSDK(AFc1qSDK r1, AFb1dSDK r2, AppsFlyerProperties r3, AFc1cSDK r4) {
        this.AFKeystoreWrapper = r1;
        this.values = r2;
        this.afRDLog = r3;
        this.AFLogger = r4;
    }

    private <T> AFc1rSDK<T> AFInAppEventParameterName(AFb1zSDK r3, AFc1dSDK<T> r4) {
        int r0 = afDebugLog + 41;
        afErrorLog = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        AFc1rSDK<T> r5 = values(r3, r4, values());
        int r6 = afErrorLog + 85;
        afDebugLog = r6 % TJ.FLAG_FORCESSE3;
        int r7 = r6 % 2;
        return r5;
    }

    private static String AFInAppEventParameterName(String r2, String r3, String... r4) {
        ArrayList r0 = new ArrayList(Arrays.asList(r4));
        r0.add(1, "v2");
        String r5 = AFb1wSDK.values((String[]) r0.toArray(new String[0]));
        StringBuilder r1 = new StringBuilder();
        r1.append(r2);
        r1.append(r3);
        r1.append("v2");
        String r6 = AFb1wSDK.AFInAppEventType(r5, r1.toString());
        int r7 = afDebugLog + 53;
        afErrorLog = r7 % TJ.FLAG_FORCESSE3;
        int r8 = r7 % 2;
        return r6;
    }

    static void AFInAppEventParameterName() {
        afInfoLog = 2099369931031732758L;
    }

    @VisibleForTesting
    private Map<String, Object> AFKeystoreWrapper() {
        HashMap r0 = new HashMap();
        r0.put("build_number", "6.11.2");
        r0.put("counter", Integer.valueOf(this.values.values.AFKeystoreWrapper("appsFlyerCount", 0)));
        r0.put("model", Build.MODEL);
        int r1 = 44840 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1));
        Object[] r4 = new Object[1];
        valueOf("扴쵃㰹漍\udeee", r1, r4);
        r0.put(((String) r4[0]).intern(), Build.BRAND);
        r0.put("sdk", Integer.toString(Build.VERSION.SDK_INT));
        Context r2 = this.values.AFKeystoreWrapper.valueOf;
        r0.put("app_version_name", AFa1cSDK.values(r2, r2.getPackageName()));
        r0.put(HiAnalyticsConstant.BI_KEY_APP_ID, this.values.AFKeystoreWrapper.valueOf.getPackageName());
        r0.put("platformextension", new AFa1aSDK().AFInAppEventType());
        int r3 = afErrorLog + 43;
        afDebugLog = r3 % TJ.FLAG_FORCESSE3;
        int r5 = r3 % 2;
        return r0;
    }

    private static void valueOf(String r7, int r8, Object[] r9) {
        if (r7 == null) goto L4;
        Object r10 = r7.toCharArray();
    L4:
        char[] r11 = (char[]) r10;
        Object r0 = AFg1qSDK.AFKeystoreWrapper;
        monitor-enter(r0);
        AFg1qSDK.AFInAppEventParameterName = r8;     // Catch: Throwable -> L14
        char[] r12 = new char[r11.length];     // Catch: Throwable -> L14
        AFg1qSDK.values = 0;     // Catch: Throwable -> L14
    L7:
        int r2 = AFg1qSDK.values;     // Catch: Throwable -> L14
        if (r2 >= r11.length) goto L10;
        r12[r2] = (char) (((long) (r11[r2] ^ (AFg1qSDK.AFInAppEventParameterName * r2))) ^ afInfoLog);     // Catch: Throwable -> L14
        AFg1qSDK.values++;     // Catch: Throwable -> L14
        goto L7
    L10:
        String r13 = new String(r12);     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
        r9[0] = r13;
        return;
    L14:
        th = move-exception;
        throw th;
    }

    private <T> AFc1rSDK<T> values(AFb1zSDK r3, AFc1dSDK<T> r4, boolean r5) {
        r3.AFInAppEventType = r5;
        AFc1qSDK r6 = this.AFKeystoreWrapper;
        AFc1rSDK<T> r0 = new AFc1rSDK(r3, r6.values, r6.valueOf, r4);
        int r7 = afErrorLog + 91;
        afDebugLog = r7 % TJ.FLAG_FORCESSE3;
        int r8 = r7 % 2;
        return r0;
    }

    private boolean values() {
        int r0 = afErrorLog + 31;
        afDebugLog = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) != 0) goto L5;
        char r1 = '=';
    L7:
        if (r1 == '=') goto L15;
        if (this.afRDLog.getBoolean("http_cache", true) == true) goto L11;
        char r2 = 23;
    L12:
        if (r2 != '1') goto L16;
    L18:
        int r3 = afErrorLog + 75;
        afDebugLog = r3 % TJ.FLAG_FORCESSE3;
        int r4 = r3 % 2;
        return false;
    L16:
        int r5 = afDebugLog + 93;
        afErrorLog = r5 % TJ.FLAG_FORCESSE3;
        int r6 = r5 % 2;
        return true;
    L11:
        r2 = '1';
        goto L12
    L15:
        if (this.afRDLog.getBoolean("http_cache", false) == true) goto L18;
    L5:
        r1 = 'Q';
        goto L7
    }

    public final AFc1rSDK<String> AFInAppEventType(AFe1cSDK r8) {
        byte[] r2 = r8.AFInAppEventParameterName();
        AFc1rSDK<String> r9 = AFInAppEventParameterName(new AFb1zSDK(r8.afErrorLog, r2, "POST", Collections.emptyMap(), true), new AFc1jSDK());
        int r0 = afErrorLog + 99;
        afDebugLog = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        return r9;
    }

    public final AFc1rSDK<String> AFInAppEventType(@NonNull String r8) {
        AFb1zSDK r6 = new AFb1zSDK(r8, null, "GET", Collections.emptyMap(), false);
        r6.afDebugLog = HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
        boolean r9 = false;
        r6.AFKeystoreWrapper = false;
        AFc1rSDK<String> r0 = AFInAppEventParameterName(r6, new AFc1jSDK());
        int r1 = afErrorLog + 17;
        afDebugLog = r1 % TJ.FLAG_FORCESSE3;
        if ((r1 % 2) == 0) goto L6;
        r9 = true;
    L6:
        if (r9 != true) goto L12;
        return r0;
    L12:
        throw null;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    @NonNull
    public final AFc1rSDK<AFf1zSDK> AFInAppEventType(boolean r8, boolean r9, @NonNull String r10, int r11) {
        int r12 = afErrorLog + 19;
        afDebugLog = r12 % TJ.FLAG_FORCESSE3;
        if ((r12 % 2) != 0) goto L14;
        AFc1cSDK r13 = this.AFLogger;
        Intrinsics.checkNotNullParameter(r10, "");
        int r3 = 37 / 0;     // Catch: Throwable -> L12
        if (r8 == false) goto L9;
        char r14 = '%';
    L10:
        if (r14 != '%') goto L18;
    L16:
        String r15 = AFc1cSDK.AFInAppEventParameterName;
        int r4 = afDebugLog + 59;
    L17:
        afErrorLog = r4 % TJ.FLAG_FORCESSE3;
        int r5 = r4 % 2;
        if (r9 == false) goto L21;
        String r16 = "stg";
    L22:
        d0 r6 = d0.a;
        Object[] r7 = new Object[4];
        if (AFc1cSDK.AFKeystoreWrapper() == false) goto L25;
        char r17 = '?';
    L26:
        if (r17 == '?') goto L28;
        String r18 = "";
    L31:
        r7[0] = r18;
        r7[1] = r16;
        r7[2] = r13.AFInAppEventParameterName();
        r7[3] = r10;
        String r19 = String.format(r15, Arrays.copyOf(r7, 4));
        Intrinsics.checkNotNullExpressionValue(r19, "");
        AFb1zSDK r20 = new AFb1zSDK(r19, "GET");
        r20.afDebugLog = ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED;
        return AFInAppEventParameterName(r20, new AFc1eSDK());
    L28:
        int r21 = afDebugLog + 17;
        afErrorLog = r21 % TJ.FLAG_FORCESSE3;
        if ((r21 % 2) != 0) goto L33;
        r18 = (String) r13.AFInAppEventType.getValue();
        goto L31
    L33:
        String r22 = (String) r13.AFInAppEventType.getValue();
        throw null;     // Catch: Throwable -> L35
    L35:
        th = move-exception;
        throw th;
    L25:
        r17 = '>';
        goto L26
    L21:
        int r23 = afDebugLog + 125;
        afErrorLog = r23 % TJ.FLAG_FORCESSE3;
        int r24 = r23 % 2;
        r16 = "";
    L18:
        r15 = AFc1cSDK.valueOf;
        r4 = afDebugLog + 49;
        goto L17
    L9:
        r14 = '8';
    L12:
        th = move-exception;
        throw th;
    L14:
        r13 = this.AFLogger;
        Intrinsics.checkNotNullParameter(r10, "");
        if (r8 == false) goto L18;
        goto L16
    }

    @NonNull
    public final AFc1rSDK<String> AFKeystoreWrapper(Map<String, Object> r14, String r15) {
        StringBuilder r1 = new StringBuilder();
        r1.append(String.format("https://%sars.%s/api/v2/android/validate_subscription?app_id=", new Object[]{AppsFlyerLib.getInstance().getHostPrefix(), AFa1dSDK.AFInAppEventType().getHostName()}));
        r1.append(this.values.AFKeystoreWrapper.valueOf.getPackageName());
        AFc1rSDK<String> r16 = AFInAppEventParameterName(new AFb1zSDK(r1.toString(), (byte[]) ((Class) AFa1vSDK.AFInAppEventType(TextUtils.lastIndexOf("", '0', 0) + 38, 74 - TextUtils.indexOf("", "", 0), (char) Color.alpha(0))).getMethod("valueOf", new Class[]{Map.class, String.class}).invoke(null, new Object[]{r14, r15}), "POST", Collections.emptyMap(), true), new AFc1jSDK());
        int r17 = afErrorLog + 27;
        afDebugLog = r17 % TJ.FLAG_FORCESSE3;
        if ((r17 % 2) != 0) goto L7;
        char r18 = 3;
    L8:
        if (r18 != 'E') goto L22;
        return r16;
    L22:
        int r19 = 17 / 0;     // Catch: Throwable -> L12
        return r16;
    L12:
        th = move-exception;
        throw th;
    L7:
        r18 = 'E';
    L15:
        th = move-exception;
        Throwable r110 = th.getCause();
        if (r110 == null) goto L19;
        throw r110;
    L19:
        throw th;
    }

    public final AFc1rSDK<String> valueOf(AFa1qSDK r10, String r11, AFc1ySDK r12) {
        Object[] r1 = {r10, r11, r12};     // Catch: Throwable -> L15
        boolean r13 = true;
        AFc1rSDK<String> r14 = AFInAppEventParameterName(new AFb1zSDK(r10.afErrorLog, (byte[]) ((Class) AFa1vSDK.AFInAppEventType(Color.blue(0) + 37, 74 - (ViewConfiguration.getTapTimeout() >> 16), (char) KeyEvent.getDeadChar(0, 0))).getMethod("AFInAppEventType", new Class[]{AFa1qSDK.class, String.class, AFc1ySDK.class}).invoke(null, r1), "POST", Collections.emptyMap(), r10.values()), new AFc1jSDK());
        int r0 = afErrorLog + 97;
        afDebugLog = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) == 0) goto L8;
        r13 = false;
    L8:
        if (r13 == true) goto L22;
        return r14;
    L22:
        int r15 = 26 / 0;     // Catch: Throwable -> L12
        return r14;
    L12:
        th = move-exception;
        throw th;
    L15:
        th = move-exception;
        Throwable r16 = th.getCause();
        if (r16 == null) goto L19;
        throw r16;
    L19:
        throw th;
    }

    public final AFc1rSDK<String> valueOf(@NonNull String r16, @NonNull Map<String, String> r17, @Nullable String r18, @NonNull UUID r19, @NonNull String r20) {
        String r1 = r19.toString();
        HashMap r2 = new HashMap();
        r2.put(RemoteMessageConst.TTL, "-1");
        r2.put("uuid", r1);
        r2.put(RemoteMessageConst.DATA, r17);
        r2.put("meta", AFKeystoreWrapper());
        boolean r3 = true;
        if (r18 == null) goto L5;
        boolean r5 = false;
    L7:
        if (r5 == true) goto L9;
        r2.put("brand_domain", r18);
        int r0 = afErrorLog + 11;
        afDebugLog = r0 % TJ.FLAG_FORCESSE3;
        int r4 = r0 % 2;
    L9:
        String r6 = AFa1tSDK.AFInAppEventParameterName(r2).toString();
        HashMap r11 = new HashMap();
        Object[] r7 = new Object[1];
        valueOf("扗芃ꏝ삜\ue1b3ێ⟊䓒旺諨\uab1a젂", (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 57588, r7);
        r11.put(((String) r7[0]).intern(), AFInAppEventParameterName(r20, r1, new String[]{"POST", r6}));
        StringBuilder r8 = new StringBuilder();
        r8.append(String.format(AFInAppEventParameterName, new Object[]{AppsFlyerLib.getInstance().getHostPrefix(), AFa1dSDK.AFInAppEventType().getHostName()}));
        r8.append("/");
        r8.append(r16);
        AFc1rSDK<String> r9 = values(new AFb1zSDK(r8.toString(), r6.getBytes(Charset.defaultCharset()), "POST", r11, false), new AFc1jSDK(), true);
        int r10 = afErrorLog + 53;
        afDebugLog = r10 % TJ.FLAG_FORCESSE3;
        if ((r10 % 2) != 0) goto L12;
        r3 = false;
    L12:
        if (r3 == false) goto L20;
        return r9;
    L20:
        int r12 = 16 / 0;     // Catch: Throwable -> L17
        return r9;
    L17:
        th = move-exception;
        throw th;
    L5:
        r5 = true;
        goto L7
    }

    public final AFc1rSDK<Map<String, Object>> values(String r4, String r5) {
        AFc1rSDK<Map<String, Object>> r6 = AFInAppEventParameterName(AFc1kSDK.AFKeystoreWrapper(this.values.AFKeystoreWrapper.valueOf.getPackageName(), AFb1xSDK.values(new WeakReference(this.values.AFKeystoreWrapper.valueOf)), r4, r5), new AFc1iSDK());
        int r7 = afDebugLog + 103;
        afErrorLog = r7 % TJ.FLAG_FORCESSE3;
        if ((r7 % 2) == 0) goto L5;
        char r8 = 15;
    L6:
        if (r8 != '_') goto L13;
        return r6;
    L13:
        int r9 = 75 / 0;     // Catch: Throwable -> L10
        return r6;
    L10:
        th = move-exception;
        throw th;
    L5:
        r8 = '_';
        goto L6
    }

    public final AFc1rSDK<Map<String, String>> values(@NonNull String r18, @NonNull String r19, @NonNull UUID r20, @NonNull String r21) {
        String r2 = r20.toString();
        StringBuilder r4 = new StringBuilder();
        r4.append(String.format(AFInAppEventParameterName, new Object[]{AppsFlyerLib.getInstance().getHostPrefix(), AFa1dSDK.AFInAppEventType().getHostName()}));
        r4.append("/");
        r4.append(r18);
        r4.append("?id=");
        r4.append(r19);
        String r5 = r4.toString();
        Map<String, Object> r6 = AFKeystoreWrapper();
        String r7 = String.valueOf(r6.get("build_number"));
        HashMap r8 = new HashMap();
        r8.put("Af-UUID", r20.toString());
        r8.put("Af-Meta-Sdk-Ver", r7);
        r8.put("Af-Meta-Counter", String.valueOf(r6.get("counter")));
        r8.put("Af-Meta-Model", String.valueOf(r6.get("model")));
        r8.put("Af-Meta-Platform", String.valueOf(r6.get("platformextension")));
        r8.put("Af-Meta-System-Version", String.valueOf(r6.get("sdk")));
        Object[] r11 = new Object[1];
        valueOf("扗芃ꏝ삜\ue1b3ێ⟊䓒旺諨\uab1a젂", 57586 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)), r11);
        r8.put(((String) r11[0]).intern(), AFInAppEventParameterName(r21, r2, new String[]{"GET", r2, r18, r19, r7}));
        AFc1rSDK<Map<String, String>> r0 = AFInAppEventParameterName(new AFb1zSDK(r5, null, "GET", r8, false), new AFc1gSDK());
        int r3 = afErrorLog + 7;
        afDebugLog = r3 % TJ.FLAG_FORCESSE3;
        int r9 = r3 % 2;
        return r0;
    }

    @NonNull
    public final AFc1rSDK<String> values(Map<String, Object> r13) {
        StringBuilder r0 = new StringBuilder();
        r0.append(String.format(AFInAppEventType, new Object[]{AppsFlyerLib.getInstance().getHostPrefix(), AFa1dSDK.AFInAppEventType().getHostName()}));
        r0.append(this.values.AFKeystoreWrapper.valueOf.getPackageName());
        AFc1rSDK<String> r14 = AFInAppEventParameterName(new AFb1zSDK(r0.toString(), new JSONObject(r13).toString().getBytes(Charset.defaultCharset()), "POST", Collections.emptyMap(), false), new AFc1jSDK());
        int r1 = afErrorLog + 1;
        afDebugLog = r1 % TJ.FLAG_FORCESSE3;
        int r2 = r1 % 2;
        return r14;
    }

    @NonNull
    public final AFc1rSDK<String> values(Map<String, Object> r13, String r14) {
        StringBuilder r0 = new StringBuilder();
        r0.append(String.format("https://%sviap.%s/api/v1/android/validate_purchase?app_id=", new Object[]{AppsFlyerLib.getInstance().getHostPrefix(), AFa1dSDK.AFInAppEventType().getHostName()}));
        r0.append(this.values.AFKeystoreWrapper.valueOf.getPackageName());
        AFc1rSDK<String> r15 = AFInAppEventParameterName(new AFb1zSDK(r0.toString(), (byte[]) ((Class) AFa1vSDK.AFInAppEventType(37 - ((Process.getThreadPriority(0) + 20) >> 6), 74 - (KeyEvent.getMaxKeyCode() >> 16), (char) (ViewConfiguration.getLongPressTimeout() >> 16))).getMethod("valueOf", new Class[]{Map.class, String.class}).invoke(null, new Object[]{r13, r14}), "POST", Collections.emptyMap(), true), new AFc1jSDK());
        int r1 = afDebugLog + 77;
        afErrorLog = r1 % TJ.FLAG_FORCESSE3;
        if ((r1 % 2) == 0) goto L7;
        char r2 = 'A';
    L8:
        if (r2 == 'A') goto L18;
        return r15;
    L18:
        throw null;     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L7:
        r2 = 4;
    L13:
        th = move-exception;
        Throwable r16 = th.getCause();
        if (r16 == null) goto L17;
        throw r16;
    L17:
        throw th;
    }
}
