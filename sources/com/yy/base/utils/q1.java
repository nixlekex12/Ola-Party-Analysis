package com.yy.base.utils;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.AppOpsManager;
import android.app.NotificationManager;
import android.content.Context;
import android.hardware.SensorManager;
import android.location.LocationManager;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.wifi.WifiManager;
import android.os.PowerManager;
import android.os.Vibrator;
import android.telephony.TelephonyManager;
import android.text.ClipboardManager;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.view.inputmethod.InputMethodManager;
import com.huawei.hms.push.constant.RemoteMessageConst;

/* JADX INFO: loaded from: classes5.dex */
public class q1 {
    private static final boolean a = false;
    private static a b;

    public interface a {
        void a(String r1);
    }

    static {
        a = com.yy.base.a.b;
    }

    public static AccessibilityManager a(Context r1) {
        return (AccessibilityManager) n(r1, "accessibility");
    }

    public static ActivityManager b(Context r1) {
        return (ActivityManager) n(r1, "activity");
    }

    public static AlarmManager c(Context r1) {
        return (AlarmManager) n(r1, "alarm");
    }

    public static AppOpsManager d(Context r1) {
        return (AppOpsManager) n(r1, "appops");
    }

    public static AudioManager e(Context r1) {
        return (AudioManager) n(r1, "audio");
    }

    public static ClipboardManager f(Context r1) {
        return (ClipboardManager) n(r1, "clipboard");
    }

    public static android.content.ClipboardManager g(Context r1) {
        return (android.content.ClipboardManager) n(r1, "clipboard");
    }

    public static ConnectivityManager h(Context r1) {
        return (ConnectivityManager) n(r1, "connectivity");
    }

    public static InputMethodManager i(Context r1) {
        return (InputMethodManager) n(r1, "input_method");
    }

    public static LocationManager j(Context r1) {
        return (LocationManager) n(r1, "location");
    }

    public static NotificationManager k(Context r1) {
        return (NotificationManager) n(r1, RemoteMessageConst.NOTIFICATION);
    }

    public static PowerManager l(Context r1) {
        return (PowerManager) n(r1, "power");
    }

    public static SensorManager m(Context r1) {
        return (SensorManager) n(r1, "sensor");
    }

    private static Object n(Context r3, String r4) {
        a r0 = b;
        if (r0 == null) goto L6;
        r0.a(r4);
    L6:
        if (a == false) goto L9;
        com.yy.base.a.l("IPCMonitor", "isMainThread:%s %s", new Object[]{Boolean.valueOf(com.yy.base.f.o()), r4});
    L9:
        return r3.getSystemService(r4);
    }

    public static TelephonyManager o(Context r1) {
        return (TelephonyManager) n(r1, "phone");
    }

    public static Vibrator p(Context r1) {
        return (Vibrator) n(r1, "vibrator");
    }

    public static WifiManager q(Context r1) {
        return (WifiManager) n(r1, "wifi");
    }

    public static WindowManager r(Context r1) {
        return (WindowManager) n(r1, "window");
    }

    public static void s(a r0) {
        b = r0;
    }
}
