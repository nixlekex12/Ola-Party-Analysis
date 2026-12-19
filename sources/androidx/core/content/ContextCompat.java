package androidx.core.content;

import android.accounts.AccountManager;
import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.AppOpsManager;
import android.app.DownloadManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.app.SearchManager;
import android.app.UiModeManager;
import android.app.WallpaperManager;
import android.app.admin.DevicePolicyManager;
import android.app.job.JobScheduler;
import android.app.usage.UsageStatsManager;
import android.appwidget.AppWidgetManager;
import android.bluetooth.BluetoothManager;
import android.content.BroadcastReceiver;
import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.RestrictionsManager;
import android.content.pm.LauncherApps;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.hardware.ConsumerIrManager;
import android.hardware.SensorManager;
import android.hardware.camera2.CameraManager;
import android.hardware.display.DisplayManager;
import android.hardware.input.InputManager;
import android.hardware.usb.UsbManager;
import android.location.LocationManager;
import android.media.AudioManager;
import android.media.MediaRouter;
import android.media.projection.MediaProjectionManager;
import android.media.session.MediaSessionManager;
import android.media.tv.TvInputManager;
import android.net.ConnectivityManager;
import android.net.nsd.NsdManager;
import android.net.wifi.WifiManager;
import android.net.wifi.p2p.WifiP2pManager;
import android.nfc.NfcManager;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.os.DropBoxManager;
import android.os.Handler;
import android.os.PowerManager;
import android.os.Process;
import android.os.UserManager;
import android.os.Vibrator;
import android.os.storage.StorageManager;
import android.print.PrintManager;
import android.telecom.TelecomManager;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.CaptioningManager;
import android.view.inputmethod.InputMethodManager;
import android.view.textservice.TextServicesManager;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DoNotInline;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.OptIn;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.j0;
import androidx.core.app.u0;
import androidx.core.os.BuildCompat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.File;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public class ContextCompat {
    private static final Object sLock = null;
    private static final Object sSync = null;
    private static TypedValue sTempValue;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface RegisterReceiverFlags {
    }

    @RequiresApi
    static class a {
        @DoNotInline
        static void a(Context r0, Intent[] r1, Bundle r2) {
            r0.startActivities(r1, r2);
        }

        @DoNotInline
        static void b(Context r0, Intent r1, Bundle r2) {
            r0.startActivity(r1, r2);
        }
    }

    @RequiresApi
    static class b {
        @DoNotInline
        static File[] a(Context r0) {
            return r0.getExternalCacheDirs();
        }

        @DoNotInline
        static File[] b(Context r0, String r1) {
            return r0.getExternalFilesDirs(r1);
        }

        @DoNotInline
        static File[] c(Context r0) {
            return r0.getObbDirs();
        }
    }

    @RequiresApi
    static class c {
        @DoNotInline
        static File a(Context r0) {
            return r0.getCodeCacheDir();
        }

        @DoNotInline
        static Drawable b(Context r0, int r1) {
            return r0.getDrawable(r1);
        }

        @DoNotInline
        static File c(Context r0) {
            return r0.getNoBackupFilesDir();
        }
    }

    @RequiresApi
    static class d {
        @DoNotInline
        static int a(Context r0, int r1) {
            return androidx.core.content.c.a(r0, r1);
        }

        @DoNotInline
        static <T> T b(Context r0, Class<T> r1) {
            return (T) j0.a(r0, r1);
        }

        @DoNotInline
        static String c(Context r0, Class<?> r1) {
            return androidx.core.content.b.a(r0, r1);
        }
    }

    @RequiresApi
    static class e {
        @DoNotInline
        static Context a(Context r0) {
            return androidx.core.content.e.a(r0);
        }

        @DoNotInline
        static File b(Context r0) {
            return androidx.core.content.f.a(r0);
        }

        @DoNotInline
        static boolean c(Context r0) {
            return androidx.core.content.d.a(r0);
        }
    }

    @RequiresApi
    static class f {
        @DoNotInline
        static Intent a(Context r6, @Nullable BroadcastReceiver r7, IntentFilter r8, String r9, Handler r10, int r11) {
            if ((r11 & 4) == 0) goto L8;
            if (r9 != null) goto L8;
            return r6.registerReceiver(r7, r8, ContextCompat.obtainAndCheckReceiverPermission(r6), r10);
        L8:
            return androidx.core.content.g.a(r6, r7, r8, r9, r10, r11 & 1);
        }

        @DoNotInline
        static ComponentName b(Context r0, Intent r1) {
            return androidx.core.content.h.a(r0, r1);
        }
    }

    @RequiresApi
    static class g {
        @DoNotInline
        static Executor a(Context r0) {
            return androidx.core.content.i.a(r0);
        }
    }

    @RequiresApi
    static class h {
        @DoNotInline
        static String a(Context r0) {
            return androidx.core.content.j.a(r0);
        }
    }

    @RequiresApi
    static class i {
        @DoNotInline
        static Intent a(Context r0, @Nullable BroadcastReceiver r1, IntentFilter r2, String r3, Handler r4, int r5) {
            return androidx.core.content.g.a(r0, r1, r2, r3, r4, r5);
        }
    }

    private static final class j {
        static final HashMap<Class<?>, String> a = null;

        static {
            HashMap<Class<?>, String> r0 = new HashMap();
            a = r0;
            if (Build.VERSION.SDK_INT < 22) goto L5;
            r0.put(SubscriptionManager.class, "telephony_subscription_service");
            r0.put(UsageStatsManager.class, "usagestats");
        L5:
            r0.put(AppWidgetManager.class, "appwidget");
            r0.put(BatteryManager.class, "batterymanager");
            r0.put(CameraManager.class, "camera");
            r0.put(JobScheduler.class, "jobscheduler");
            r0.put(LauncherApps.class, "launcherapps");
            r0.put(MediaProjectionManager.class, "media_projection");
            r0.put(MediaSessionManager.class, "media_session");
            r0.put(RestrictionsManager.class, "restrictions");
            r0.put(TelecomManager.class, "telecom");
            r0.put(TvInputManager.class, "tv_input");
            r0.put(AppOpsManager.class, "appops");
            r0.put(CaptioningManager.class, "captioning");
            r0.put(ConsumerIrManager.class, "consumer_ir");
            r0.put(PrintManager.class, "print");
            r0.put(BluetoothManager.class, "bluetooth");
            r0.put(DisplayManager.class, "display");
            r0.put(UserManager.class, "user");
            r0.put(InputManager.class, "input");
            r0.put(MediaRouter.class, "media_router");
            r0.put(NsdManager.class, "servicediscovery");
            r0.put(AccessibilityManager.class, "accessibility");
            r0.put(AccountManager.class, "account");
            r0.put(ActivityManager.class, "activity");
            r0.put(AlarmManager.class, "alarm");
            r0.put(AudioManager.class, "audio");
            r0.put(ClipboardManager.class, "clipboard");
            r0.put(ConnectivityManager.class, "connectivity");
            r0.put(DevicePolicyManager.class, "device_policy");
            r0.put(DownloadManager.class, "download");
            r0.put(DropBoxManager.class, "dropbox");
            r0.put(InputMethodManager.class, "input_method");
            r0.put(KeyguardManager.class, "keyguard");
            r0.put(LayoutInflater.class, "layout_inflater");
            r0.put(LocationManager.class, "location");
            r0.put(NfcManager.class, "nfc");
            r0.put(NotificationManager.class, RemoteMessageConst.NOTIFICATION);
            r0.put(PowerManager.class, "power");
            r0.put(SearchManager.class, "search");
            r0.put(SensorManager.class, "sensor");
            r0.put(StorageManager.class, "storage");
            r0.put(TelephonyManager.class, "phone");
            r0.put(TextServicesManager.class, "textservices");
            r0.put(UiModeManager.class, "uimode");
            r0.put(UsbManager.class, "usb");
            r0.put(Vibrator.class, "vibrator");
            r0.put(WallpaperManager.class, "wallpaper");
            r0.put(WifiP2pManager.class, "wifip2p");
            r0.put(WifiManager.class, "wifi");
            r0.put(WindowManager.class, "window");
        }
    }

    static {
        sLock = new Object();
        sSync = new Object();
    }

    protected ContextCompat() {
    }

    @OptIn
    public static int checkSelfPermission(@NonNull Context r2, @NonNull String r3) {
        androidx.core.util.c.d(r3, "permission must be non-null");
        if (BuildCompat.d() == true) goto L12;
        if (TextUtils.equals("android.permission.POST_NOTIFICATIONS", r3) == false) goto L12;
        if (u0.d(r2).a() == false) goto L9;
        return 0;
    L9:
        return -1;
    L12:
        return r2.checkPermission(r3, Process.myPid(), Process.myUid());
    }

    @Nullable
    public static Context createDeviceProtectedStorageContext(@NonNull Context r2) {
        if (Build.VERSION.SDK_INT >= 24) goto L5;
        return null;
    L5:
        return e.a(r2);
    }

    private static File createFilesDir(File r4) {
        Object r0 = sSync;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (r4.exists() == false) goto L7;
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return r4;
    L7:
        if (r4.mkdirs() == false) goto L10;
        monitor-exit(r0);     // Catch: Throwable -> L13
        return r4;
    L10:
        Log.w("ContextCompat", "Unable to create files subdir " + r4.getPath());     // Catch: Throwable -> L13
        goto L11
    }

    @Nullable
    public static String getAttributionTag(@NonNull Context r2) {
        if (Build.VERSION.SDK_INT >= 30) goto L5;
        return null;
    L5:
        return h.a(r2);
    }

    @NonNull
    public static File getCodeCacheDir(@NonNull Context r0) {
        return c.a(r0);
    }

    @ColorInt
    public static int getColor(@NonNull Context r2, @ColorRes int r3) {
        if (Build.VERSION.SDK_INT < 23) goto L7;
        return d.a(r2, r3);
    L7:
        return r2.getResources().getColor(r3);
    }

    @Nullable
    public static ColorStateList getColorStateList(@NonNull Context r1, @ColorRes int r2) {
        return androidx.core.content.res.g.d(r1.getResources(), r2, r1.getTheme());
    }

    @Nullable
    public static File getDataDir(@NonNull Context r2) {
        if (Build.VERSION.SDK_INT >= 24) goto L5;
        String r3 = r2.getApplicationInfo().dataDir;
        if (r3 != null) goto L11;
        return null;
    L11:
        return new File(r3);
    L5:
        return e.b(r2);
    }

    @Nullable
    public static Drawable getDrawable(@NonNull Context r0, @DrawableRes int r1) {
        return c.b(r0, r1);
    }

    @NonNull
    public static File[] getExternalCacheDirs(@NonNull Context r0) {
        return b.a(r0);
    }

    @NonNull
    public static File[] getExternalFilesDirs(@NonNull Context r0, @Nullable String r1) {
        return b.b(r0, r1);
    }

    @NonNull
    public static Executor getMainExecutor(@NonNull Context r2) {
        if (Build.VERSION.SDK_INT < 28) goto L7;
        return g.a(r2);
    L7:
        return androidx.core.os.c.a(new Handler(r2.getMainLooper()));
    }

    @Nullable
    public static File getNoBackupFilesDir(@NonNull Context r0) {
        return c.c(r0);
    }

    @NonNull
    public static File[] getObbDirs(@NonNull Context r0) {
        return b.c(r0);
    }

    @Nullable
    public static <T> T getSystemService(@NonNull Context r2, @NonNull Class<T> r3) {
        if (Build.VERSION.SDK_INT >= 23) goto L5;
        String r4 = getSystemServiceName(r2, r3);
        if (r4 != null) goto L11;
        return null;
    L11:
        return (T) r2.getSystemService(r4);
    L5:
        return (T) d.b(r2, r3);
    }

    @Nullable
    public static String getSystemServiceName(@NonNull Context r2, @NonNull Class<?> r3) {
        if (Build.VERSION.SDK_INT < 23) goto L7;
        return d.c(r2, r3);
    L7:
        return j.a.get(r3);
    }

    public static boolean isDeviceProtectedStorage(@NonNull Context r2) {
        if (Build.VERSION.SDK_INT >= 24) goto L5;
        return false;
    L5:
        return e.c(r2);
    }

    static String obtainAndCheckReceiverPermission(Context r3) {
        String r0 = r3.getPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
        if (PermissionChecker.c(r3, r0) != 0) goto L6;
        return r0;
    L6:
        throw new RuntimeException("Permission " + r0 + " is required by your application to receive broadcasts, please add it to your manifest");
    }

    @Nullable
    public static Intent registerReceiver(@NonNull Context r6, @Nullable BroadcastReceiver r7, @NonNull IntentFilter r8, int r9) {
        return registerReceiver(r6, r7, r8, null, null, r9);
    }

    @Nullable
    @OptIn
    public static Intent registerReceiver(@NonNull Context r6, @Nullable BroadcastReceiver r7, @NonNull IntentFilter r8, @Nullable String r9, @Nullable Handler r10, int r11) {
        int r0 = r11 & 1;
        if (r0 != 0) goto L5;
    L9:
        if (r0 == 0) goto L11;
        r11 = r11 | 2;
    L11:
        int r5 = r11;
        int r12 = r5 & 2;
        if (r12 == 0) goto L14;
    L18:
        if (r12 == 0) goto L25;
        if ((r5 & 4) == 0) goto L25;
        throw new IllegalArgumentException("Cannot specify both RECEIVER_EXPORTED and RECEIVER_NOT_EXPORTED");
    L25:
        if (BuildCompat.d() == false) goto L29;
        return i.a(r6, r7, r8, r9, r10, r5);
    L29:
        if (Build.VERSION.SDK_INT < 26) goto L33;
        return f.a(r6, r7, r8, r9, r10, r5);
    L33:
        if ((r5 & 4) == 0) goto L38;
        if (r9 != null) goto L38;
        return r6.registerReceiver(r7, r8, obtainAndCheckReceiverPermission(r6), r10);
    L38:
        return r6.registerReceiver(r7, r8, r9, r10);
    L14:
        if ((r5 & 4) != 0) goto L18;
        throw new IllegalArgumentException("One of either RECEIVER_EXPORTED or RECEIVER_NOT_EXPORTED is required");
    L5:
        if ((r11 & 4) == 0) goto L9;
        throw new IllegalArgumentException("Cannot specify both RECEIVER_VISIBLE_TO_INSTANT_APPS and RECEIVER_NOT_EXPORTED");
    }

    public static boolean startActivities(@NonNull Context r1, @NonNull Intent[] r2) {
        return startActivities(r1, r2, null);
    }

    public static boolean startActivities(@NonNull Context r0, @NonNull Intent[] r1, @Nullable Bundle r2) {
        a.a(r0, r1, r2);
        return true;
    }

    public static void startActivity(@NonNull Context r0, @NonNull Intent r1, @Nullable Bundle r2) {
        a.b(r0, r1, r2);
    }

    public static void startForegroundService(@NonNull Context r2, @NonNull Intent r3) {
        if (Build.VERSION.SDK_INT < 26) goto L5;
        f.b(r2, r3);
        return;
    L5:
        r2.startService(r3);
    }
}
