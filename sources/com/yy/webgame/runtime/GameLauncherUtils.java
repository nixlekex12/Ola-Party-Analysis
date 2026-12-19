package com.yy.webgame.runtime;

import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import java.util.HashMap;
import org.cocos2dx.lib.Log;

/* JADX INFO: loaded from: classes10.dex */
public class GameLauncherUtils {
    private static String sDeviceInfo;

    public GameLauncherUtils() {
    }

    public static void assertIfNotMainThread() {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L6;
        return;
    L6:
        throw new IllegalStateException("API is not invoked in main thread!");
    }

    public static HashMap<String, Object> createGameConf(String r5, String r6, String r7, String r8, String r9, boolean r10, boolean r11, int r12, String r13, boolean r14, boolean r15, boolean r16, boolean r17, boolean r18, boolean r19) {
        HashMap<String, Object> r1 = new HashMap();
        r1.put("engineType", r5);
        r1.put("gameName", r6);
        r1.put("gamePath", r7);
        r1.put("gameUrl", r8);
        r1.put("language", r9);
        r1.put("isInAssets", Boolean.valueOf(r10));
        if (r11 == false) goto L5;
        r1.put("pkgList", new String[]{r7});
    L5:
        r1.put("sharedWritableDir", r13);
        r1.put("logLevel", Integer.valueOf(r12));
        r1.put("fixLuaWebSocket", Boolean.valueOf(!r14));
        r1.put("horizontalScreen", Boolean.valueOf(r15));
        r1.put("transparentGLSurfaceView", Boolean.valueOf(r16));
        r1.put("useWebAudio", Boolean.valueOf(r17));
        r1.put("separateThread", Boolean.valueOf(r18));
        r1.put("enableThreadInspector", Boolean.valueOf(r19));
        return r1;
    }

    public static synchronized void printDeviceInfo() {
        monitor-enter(GameLauncherUtils.class);
    L19:
        th = move-exception;
        throw th;
    L5:
        if (sDeviceInfo != null) goto L14;
        StringBuilder r1 = new StringBuilder(1000);     // Catch: Exception -> L11 Throwable -> L19
        r1.append("BOARD=");     // Catch: Exception -> L11 Throwable -> L19
        r1.append(Build.BOARD);     // Catch: Exception -> L11 Throwable -> L19
        r1.append('\n');     // Catch: Exception -> L11 Throwable -> L19
        r1.append("BRAND=");     // Catch: Exception -> L11 Throwable -> L19
        r1.append(Build.BRAND);     // Catch: Exception -> L11 Throwable -> L19
        r1.append('\n');     // Catch: Exception -> L11 Throwable -> L19
        r1.append("CPU_ABI=");     // Catch: Exception -> L11 Throwable -> L19
        r1.append(Build.CPU_ABI);     // Catch: Exception -> L11 Throwable -> L19
        r1.append('\n');     // Catch: Exception -> L11 Throwable -> L19
        r1.append("DEVICE=");     // Catch: Exception -> L11 Throwable -> L19
        r1.append(Build.DEVICE);     // Catch: Exception -> L11 Throwable -> L19
        r1.append('\n');     // Catch: Exception -> L11 Throwable -> L19
        r1.append("DISPLAY=");     // Catch: Exception -> L11 Throwable -> L19
        r1.append(Build.DISPLAY);     // Catch: Exception -> L11 Throwable -> L19
        r1.append('\n');     // Catch: Exception -> L11 Throwable -> L19
        r1.append("FINGERPRINT=");     // Catch: Exception -> L11 Throwable -> L19
        r1.append(Build.FINGERPRINT);     // Catch: Exception -> L11 Throwable -> L19
        r1.append('\n');     // Catch: Exception -> L11 Throwable -> L19
        r1.append("HOST=");     // Catch: Exception -> L11 Throwable -> L19
        r1.append(Build.HOST);     // Catch: Exception -> L11 Throwable -> L19
        r1.append('\n');     // Catch: Exception -> L11 Throwable -> L19
        r1.append("ID=");     // Catch: Exception -> L11 Throwable -> L19
        r1.append(Build.ID);     // Catch: Exception -> L11 Throwable -> L19
        r1.append('\n');     // Catch: Exception -> L11 Throwable -> L19
        r1.append("MANUFACTURER=");     // Catch: Exception -> L11 Throwable -> L19
        r1.append(Build.MANUFACTURER);     // Catch: Exception -> L11 Throwable -> L19
        r1.append('\n');     // Catch: Exception -> L11 Throwable -> L19
        r1.append("MODEL=");     // Catch: Exception -> L11 Throwable -> L19
        r1.append(Build.MODEL);     // Catch: Exception -> L11 Throwable -> L19
        r1.append('\n');     // Catch: Exception -> L11 Throwable -> L19
        r1.append("PRODUCT=");     // Catch: Exception -> L11 Throwable -> L19
        r1.append(Build.PRODUCT);     // Catch: Exception -> L11 Throwable -> L19
        r1.append('\n');     // Catch: Exception -> L11 Throwable -> L19
        r1.append("TAGS=");     // Catch: Exception -> L11 Throwable -> L19
        r1.append(Build.TAGS);     // Catch: Exception -> L11 Throwable -> L19
        r1.append('\n');     // Catch: Exception -> L11 Throwable -> L19
        r1.append("TIME=");     // Catch: Exception -> L11 Throwable -> L19
        r1.append(Build.TIME);     // Catch: Exception -> L11 Throwable -> L19
        r1.append('\n');     // Catch: Exception -> L11 Throwable -> L19
        r1.append("TYPE=");     // Catch: Exception -> L11 Throwable -> L19
        r1.append(Build.TYPE);     // Catch: Exception -> L11 Throwable -> L19
        r1.append('\n');     // Catch: Exception -> L11 Throwable -> L19
        r1.append("USER=");     // Catch: Exception -> L11 Throwable -> L19
        r1.append(Build.USER);     // Catch: Exception -> L11 Throwable -> L19
        r1.append('\n');     // Catch: Exception -> L11 Throwable -> L19
        r1.append("VERSION.CODENAME=");     // Catch: Exception -> L11 Throwable -> L19
        r1.append(Build.VERSION.CODENAME);     // Catch: Exception -> L11 Throwable -> L19
        r1.append('\n');     // Catch: Exception -> L11 Throwable -> L19
        r1.append("VERSION.INCREMENTAL=");     // Catch: Exception -> L11 Throwable -> L19
        r1.append(Build.VERSION.INCREMENTAL);     // Catch: Exception -> L11 Throwable -> L19
        r1.append('\n');     // Catch: Exception -> L11 Throwable -> L19
        r1.append("VERSION.RELEASE=");     // Catch: Exception -> L11 Throwable -> L19
        r1.append(Build.VERSION.RELEASE);     // Catch: Exception -> L11 Throwable -> L19
        r1.append('\n');     // Catch: Exception -> L11 Throwable -> L19
        r1.append("VERSION.SDK_INT=");     // Catch: Exception -> L11 Throwable -> L19
        int r3 = Build.VERSION.SDK_INT;     // Catch: Exception -> L11 Throwable -> L19
        r1.append(r3);     // Catch: Exception -> L11 Throwable -> L19
        r1.append('\n');     // Catch: Exception -> L11 Throwable -> L19
        if (r3 < 23) goto L9;
        r1.append("VERSION.SECURITY_PATCH=");     // Catch: Exception -> L11 Throwable -> L19
        r1.append(Build.VERSION.SECURITY_PATCH);     // Catch: Exception -> L11 Throwable -> L19
        r1.append('\n');     // Catch: Exception -> L11 Throwable -> L19
    L9:
        sDeviceInfo = r1.toString();     // Catch: Exception -> L11 Throwable -> L19
    L11:
        e = move-exception;
        Log.e("GameLauncherUtils", "printDeviceInfo error", e);     // Catch: Throwable -> L19
    L14:
        if (TextUtils.isEmpty(sDeviceInfo) == true) goto L16;
        Log.i("GameLauncherUtils", sDeviceInfo);     // Catch: Throwable -> L19
    L17:
        monitor-exit(GameLauncherUtils.class);
        return;
    L16:
        Log.e("GameLauncherUtils", "device info is empty!");     // Catch: Throwable -> L19
        goto L17
    }
}
