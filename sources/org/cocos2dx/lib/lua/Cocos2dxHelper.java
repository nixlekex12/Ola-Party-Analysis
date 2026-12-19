package org.cocos2dx.lib.lua;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.AssetManager;
import android.os.Vibrator;
import android.preference.PreferenceManager;
import java.io.UnsupportedEncodingException;
import java.util.LinkedHashSet;
import java.util.Set;
import org.cocos2dx.lib.ICocos2dxLauncherCallback;
import org.cocos2dx.lib.Log;
import org.cocos2dx.lib.common.YYRtExecutor;
import org.cocos2dx.lib.lua.common.LuaLauncherManager;

/* JADX INFO: loaded from: classes12.dex */
public class Cocos2dxHelper {
    private static Set<PreferenceManager.OnActivityResultListener> onActivityResultListeners;
    private static Activity sActivity;
    private static boolean sInited;
    private static int sInstanceIndex;
    private static SharedPreferences sPreferences;
    private static Vibrator sVibrateService;

    static {
        onActivityResultListeners = new LinkedHashSet();
        sVibrateService = null;
        sInited = false;
        sInstanceIndex = 0;
    }

    public Cocos2dxHelper() {
    }

    public static /* synthetic */ void a(String r0, int r1) {
        lambda$notifyWebSocketOnOpen$1(r0, r1);
    }

    public static /* synthetic */ void b(byte[] r0, int r1) {
        lambda$notifyWebSocketOnBinaryMessage$3(r0, r1);
    }

    public static /* synthetic */ void c(byte[] r0) {
        lambda$setEditTextDialogResult$0(r0);
    }

    public static void clear() {
        Log.i("Cocos2dxHelper", "clear-start, lua-instance: " + sInstanceIndex);
        AudioHelper.cleanAudio();
        AndroidHelper.clear();
        Cocos2dxAccelerometerHelper.cleanAccelerometer();
        sPreferences = null;
        sActivity = null;
        sVibrateService = null;
        sInited = false;
        Log.i("Cocos2dxHelper", "clear-end, lua-instance: " + sInstanceIndex);
    }

    public static byte[] conversionEncoding(byte[] r1, String r2, String r3) {
        return new String(r1, r2).getBytes(r3);
    L4:
        e = move-exception;
        Log.e("Cocos2dxHelper", "conversionEncoding failed ,exception is " + e);
        return null;
    }

    public static /* synthetic */ void d(String r0, int r1) {
        lambda$notifyWebSocketOnError$4(r0, r1);
    }

    public static void deleteValueForKey(String r1) {
        SharedPreferences r0 = getSharedPreferences();
        if (r0 == null) goto L6;
        SharedPreferences.Editor r2 = r0.edit();
        r2.remove(r1);
        r2.apply();
        return;
    }

    private static void dumpQueueEvent() {
    }

    public static /* synthetic */ void e(String r0, int r1) {
        lambda$notifyWebSocketOnStringMessage$2(r0, r1);
    }

    public static /* synthetic */ void f(String r0, int r1) {
        lambda$notifyWebSocketOnClose$5(r0, r1);
    }

    public static Activity getActivity() {
        return sActivity;
    }

    public static boolean getBoolForKey(String r3, boolean r4) {
        SharedPreferences r0 = getSharedPreferences();
        if (r0 != null) goto L26;
    L25:
        return r4;
    L26:
        return r0.getBoolean(r3, r4);
    L6:
        e = move-exception;
        e.printStackTrace();
        Object r5 = r0.getAll().get(r3);
        if ((r5 instanceof String) == false) goto L12;
        return Boolean.parseBoolean(r5.toString());
    L12:
        if ((r5 instanceof Integer) == false) goto L19;
        if (((Integer) r5).intValue() != 0) goto L28;
        return false;
    L28:
        return true;
    L19:
        if ((r5 instanceof Float) == false) goto L25;
        if (((Float) r5).floatValue() != 0.0f) goto L29;
        return false;
    L29:
        return true;
    }

    public static Context getContext() {
        return sActivity;
    }

    public static double getDoubleForKey(String r0, double r1) {
        return getFloatForKey(r0, (float) r1);
    }

    public static float getFloatForKey(String r3, float r4) {
        SharedPreferences r0 = sActivity.getSharedPreferences("Cocos2dxPrefsFile", 0);
        return r0.getFloat(r3, r4);
    L5:
        e = move-exception;
        e.printStackTrace();
        Object r5 = r0.getAll().get(r3);
        if ((r5 instanceof String) == false) goto L11;
        return Float.parseFloat(r5.toString());
    L11:
        if ((r5 instanceof Integer) == false) goto L15;
        return ((Integer) r5).floatValue();
    L15:
        if ((r5 instanceof Boolean) == true) goto L17;
    L20:
        return r4;
    L17:
        if (((Boolean) r5).booleanValue() == false) goto L20;
        return 1.0f;
    }

    public static int getInstanceIndex() {
        return sInstanceIndex;
    }

    public static int getIntegerForKey(String r2, int r3) {
        SharedPreferences r0 = getSharedPreferences();
        if (r0 != null) goto L22;
    L21:
        return r3;
    L22:
        return r0.getInt(r2, r3);
    L6:
        e = move-exception;
        e.printStackTrace();
        Object r4 = r0.getAll().get(r2);
        if ((r4 instanceof String) == false) goto L12;
        return Integer.parseInt(r4.toString());
    L12:
        if ((r4 instanceof Float) == false) goto L16;
        return ((Float) r4).intValue();
    L16:
        if ((r4 instanceof Boolean) == false) goto L21;
        if (((Boolean) r4).booleanValue() == false) goto L21;
        return 1;
    }

    private static ICocos2dxLauncherCallback getLauncherCallback() {
        LuaLauncherEvnContext r0 = LuaLauncherManager.getInstance().getLauncherEvnContext();
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.getLauncherCallback();
    }

    private static SharedPreferences getSharedPreferences() {
        if (sPreferences != null) goto L8;
        Activity r0 = sActivity;
        if (r0 == null) goto L8;
        sPreferences = r0.getSharedPreferences("Cocos2dxPrefsFile", 0);
    L8:
        return sPreferences;
    }

    public static String getStringForKey(String r1, String r2) {
        SharedPreferences r0 = getSharedPreferences();
        if (r0 != null) goto L10;
        return r2;
    L10:
        return r0.getString(r1, r2);
    L6:
        e = move-exception;
        e.printStackTrace();
        return r0.getAll().get(r1).toString();
    }

    public static void init(Activity r3, boolean r4) {
        sActivity = r3;
        sInstanceIndex++;
        Log.i("Cocos2dxHelper", "init: activity: " + r3 + ", lua-instance: " + sInstanceIndex);
        if (sInited == true) goto L6;
        AndroidHelper.init(r3);
        AudioHelper.init(r3, r4);
        sVibrateService = (Vibrator) r3.getSystemService("vibrator");
        nativeSetContext(r3, AndroidHelper.getAssetManager());
        sInited = true;
        return;
    }

    public static boolean isEngineActive() {
        LuaLauncherEvnContext r0 = LuaLauncherManager.getInstance().getLauncherEvnContext();
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.isLauncherCanWorkNormal();
    }

    private static /* synthetic */ void lambda$notifyWebSocketOnBinaryMessage$3(byte[] r0, int r1) {
        nativeNotifyWebSocketOnBinaryMessage(r0, r1);
    }

    private static /* synthetic */ void lambda$notifyWebSocketOnClose$5(String r0, int r1) {
        nativeNotifyWebSocketOnClose(r0, r1);
    }

    private static /* synthetic */ void lambda$notifyWebSocketOnError$4(String r0, int r1) {
        nativeNotifyWebSocketOnError(r0, r1);
    }

    private static /* synthetic */ void lambda$notifyWebSocketOnOpen$1(String r0, int r1) {
        nativeNotifyWebSocketOnOpen(r0, r1);
    }

    private static /* synthetic */ void lambda$notifyWebSocketOnStringMessage$2(String r0, int r1) {
        nativeNotifyWebSocketOnStringMessage(r0, r1);
    }

    private static /* synthetic */ void lambda$setEditTextDialogResult$0(byte[] r0) {
        nativeSetEditTextDialogResult(r0);
    }

    public static native String nativeAddTextureByBytes(String r0, byte[] r1);

    public static native String nativeGetLZ4FileOffsetAndLength(String r0, int[] r1);

    public static native void nativeNotifyWebSocketOnBinaryMessage(byte[] r0, int r1);

    public static native void nativeNotifyWebSocketOnClose(String r0, int r1);

    public static native void nativeNotifyWebSocketOnError(String r0, int r1);

    public static native void nativeNotifyWebSocketOnOpen(String r0, int r1);

    public static native void nativeNotifyWebSocketOnStringMessage(String r0, int r1);

    public static native void nativeSetAudioDeviceInfo(boolean r0, int r1, int r2);

    public static native void nativeSetContext(Context r0, AssetManager r1);

    public static native void nativeSetEditTextDialogResult(byte[] r0);

    public static native boolean nativeUnzipLZ4File(String r0, String r1);

    public static void notifyWebSocketOnBinaryMessage(final byte[] r1, final int r2) {
        runOnGLThreadInEndQueue(new u(r1, r2));
    }

    public static void notifyWebSocketOnClose(final String r1, final int r2) {
        runOnGLThreadInEndQueue(new v(r1, r2));
    }

    public static void notifyWebSocketOnError(final String r1, final int r2) {
        runOnGLThreadInEndQueue(new x(r1, r2));
    }

    public static void notifyWebSocketOnOpen(final String r1, final int r2) {
        runOnGLThreadInEndQueue(new w(r1, r2));
    }

    public static void notifyWebSocketOnStringMessage(final String r1, final int r2) {
        runOnGLThreadInEndQueue(new y(r1, r2));
    }

    public static void onPause() {
        Cocos2dxAccelerometerHelper.onEnterBackground();
    }

    public static void onResume() {
        Cocos2dxAccelerometerHelper.onEnterForeground();
    }

    private static void onWebSocketRequestCloseJNI(int r1) {
        ICocos2dxLauncherCallback r0 = getLauncherCallback();
        if (r0 == null) goto L5;
        r0.onWebSocketRequestClose(r1);
        return;
    L5:
        Log.e("Cocos2dxHelper", "onWebSocketRequestCloseJNI, ICocos2dxLauncherCallback is null!");
    }

    private static void onWebSocketRequestOpenJNI(String r1, String r2, int r3) {
        ICocos2dxLauncherCallback r0 = getLauncherCallback();
        if (r0 == null) goto L5;
        r0.onWebSocketRequestOpen(r1, r2, r3);
        return;
    L5:
        Log.e("Cocos2dxHelper", "onWebSocketRequestOpenJNI, ICocos2dxLauncherCallback is null!");
    }

    private static void onWebSocketRequestSendBinaryJNI(byte[] r1, int r2) {
        ICocos2dxLauncherCallback r0 = getLauncherCallback();
        if (r0 == null) goto L5;
        r0.onWebSocketRequestSendBinary(r1, r2);
        return;
    L5:
        Log.e("Cocos2dxHelper", "onWebSocketRequestSendBinaryJNI, ICocos2dxLauncherCallback is null!");
    }

    private static void onWebSocketRequestSendStringJNI(String r1, int r2) {
        ICocos2dxLauncherCallback r0 = getLauncherCallback();
        if (r0 == null) goto L5;
        r0.onWebSocketRequestSendString(r1, r2);
        return;
    L5:
        Log.e("Cocos2dxHelper", "onWebSocketRequestSendStringJNI, ICocos2dxLauncherCallback is null!");
    }

    public static void runOnGLThread(Runnable r1) {
        if (r1 != null) goto L5;
        Log.w("Cocos2dxHelper", "runOnGLThread, runnable is null");
        return;
    L5:
        LuaLauncherEvnContext r0 = LuaLauncherManager.getInstance().getLauncherEvnContext();
        if (r0 == null) goto L9;
        r0.postToEventQueue(r1);
        return;
    }

    public static void runOnGLThreadInEndQueue(Runnable r1) {
        if (r1 != null) goto L5;
        Log.w("Cocos2dxHelper", "runOnGLThreadInEndQueue, runnable is null");
        return;
    L5:
        LuaLauncherEvnContext r0 = LuaLauncherManager.getInstance().getLauncherEvnContext();
        if (r0 == null) goto L9;
        r0.postToEndQueue(r1);
        return;
    }

    public static void runOnUiThread(Runnable r1) {
        if (r1 != null) goto L5;
        Log.w("Cocos2dxHelper", "runOnUiThread, r is null");
        return;
    L5:
        YYRtExecutor.runInMainThread(r1);
    }

    public static void setActivity(Activity r0) {
        sActivity = r0;
    }

    public static void setBoolForKey(String r1, boolean r2) {
        SharedPreferences r0 = getSharedPreferences();
        if (r0 == null) goto L6;
        SharedPreferences.Editor r3 = r0.edit();
        r3.putBoolean(r1, r2);
        r3.apply();
        return;
    }

    public static void setDoubleForKey(String r1, double r2) {
        SharedPreferences r0 = getSharedPreferences();
        if (r0 == null) goto L6;
        SharedPreferences.Editor r3 = r0.edit();
        r3.putFloat(r1, (float) r2);
        r3.apply();
        return;
    }

    public static void setEditTextDialogResult(String r1) {
        final byte[] r2 = r1.getBytes("UTF-8");     // Catch: UnsupportedEncodingException -> L4
        runOnGLThread(new t(r2));     // Catch: UnsupportedEncodingException -> L4
        return;
    }

    public static void setFloatForKey(String r1, float r2) {
        SharedPreferences r0 = getSharedPreferences();
        if (r0 == null) goto L6;
        SharedPreferences.Editor r3 = r0.edit();
        r3.putFloat(r1, r2);
        r3.apply();
        return;
    }

    public static void setIntegerForKey(String r1, int r2) {
        SharedPreferences r0 = getSharedPreferences();
        if (r0 == null) goto L6;
        SharedPreferences.Editor r3 = r0.edit();
        r3.putInt(r1, r2);
        r3.apply();
        return;
    }

    public static void setKeepScreenOn(boolean r1) {
        Log.e("Cocos2dxHelper", "setKeepScreenOn was removed!");
    }

    public static void setStringForKey(String r1, String r2) {
        SharedPreferences r0 = getSharedPreferences();
        if (r0 == null) goto L6;
        SharedPreferences.Editor r3 = r0.edit();
        r3.putString(r1, r2);
        r3.apply();
        return;
    }

    private static void showDialog(String r0, String r1) {
        Log.e("Cocos2dxHelper", "showDialog was removed!");
    }

    public static void vibrate(float r3) {
        sVibrateService.vibrate((long) (r3 * 1000.0f));
    }
}
