package org.cocos2dx.lib.lua;

import java.util.HashMap;
import java.util.Map;
import java.util.Vector;
import org.cocos2dx.lib.ICocos2dxLauncherCallback;
import org.cocos2dx.lib.Log;
import org.cocos2dx.lib.lua.common.LuaLauncherManager;

/* JADX INFO: loaded from: classes12.dex */
public class NativeBridgeHelper {
    public NativeBridgeHelper() {
    }

    public static /* synthetic */ void a(LuaLauncherEvnContext r0, String r1, String[] r2) {
        lambda$callLua$0(r0, r1, r2);
    }

    public static void callApp(String r0, int r1, Object... r2) {
        callAppByMapObj(r0, r1, createMapByParamsWithNumKey(r2));
    }

    public static void callAppByMapObj(String r1, int r2, Map<String, Object> r3) {
        ICocos2dxLauncherCallback r0 = getProxy();
        if (r0 != null) goto L6;
        Log.d("NativeBridgeHelper", "callAppByMapObj: funcName=" + r1 + " proxy is null");
        return;
    L6:
        r0.onReceiveMessage(r1, r3, r2);
    }

    public static Object callAppByMapObjSync(String r1, int r2, Map<String, Object> r3) {
        ICocos2dxLauncherCallback r0 = getProxy();
        if (r0 != null) goto L7;
        Log.d("NativeBridgeHelper", "callAppByMapObjSync: funcName=" + r1 + " proxy is null");
        return null;
    L7:
        return r0.onReceiveMessageSync(r1, r3, r2);
    }

    public static void callAppByStringKey(String r0, int r1, String[] r2, Object... r3) {
        callAppByMapObj(r0, r1, createMapByParamsWithStringKey(r2, r3));
    }

    public static Object callAppSync(String r0, int r1, Object... r2) {
        return callAppByMapObjSync(r0, r1, createMapByParamsWithNumKey(r2));
    }

    public static Object callAppSyncByStringKey(String r0, int r1, String[] r2, Object... r3) {
        return callAppByMapObjSync(r0, r1, createMapByParamsWithStringKey(r2, r3));
    }

    public static void callLua(final String r3, final String[] r4, boolean r5) {
        Log.d("NativeBridgeHelper", "callLua: funcName=" + r3 + " addToEndQueue=" + r5);
        final LuaLauncherEvnContext r0 = LuaLauncherManager.getInstance().getLauncherEvnContext();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isLauncherInInitOrDestroy() == false) goto L8;
        Log.d("NativeBridgeHelper", "callLua skip 1, engine is not active funcName=" + r3);
        return;
    L8:
        Runnable r1 = new b0(r0, r3, r4);
        if (r5 == false) goto L11;
        r0.postToEndQueue(r1);
        return;
    L11:
        r0.postToEventQueue(r1);
    }

    public static void callLuaFuncInDefaultQueue(String r1, String[] r2) {
        callLua(r1, r2, false);
    }

    public static void callLuaFuncInEndQueue(String r1, String[] r2) {
        callLua(r1, r2, true);
    }

    public static Map<String, Object> createMapByParamsWithNumKey(Object... r4) {
        if (r4 != null) goto L4;
        return null;
    L4:
        if (r4.length == 0) goto L14;
        HashMap r0 = new HashMap();
        int r1 = 0;
    L8:
        if (r1 >= r4.length) goto L10;
        r0.put("" + r1, r4[r1]);
        r1 = r1 + 1;
        goto L8
    L10:
        return r0;
    L14:
        return null;
    }

    public static Map<String, Object> createMapByParamsWithStringKey(String[] r4, Object... r5) {
        HashMap r0 = null;
        if (r5 != r4) goto L5;
    L19:
        return r0;
    L5:
        if (r4.length == 0) goto L19;
        if (r5 == null) goto L19;
        if (r5.length == 0) goto L19;
        if (r4.length == r5.length) goto L15;
        Log.w("NativeBridgeHelper", "createMapByParamsWithNameKey length not match");
        return null;
    L15:
        r0 = new HashMap();
        int r1 = 0;
    L17:
        if (r1 >= r5.length) goto L19;
        r0.put(r4[r1], r5[r1]);
        r1 = r1 + 1;
        goto L17
    }

    public static ICocos2dxLauncherCallback getProxy() {
        LuaLauncherEvnContext r0 = LuaLauncherManager.getInstance().getLauncherEvnContext();
        if (r0 == null) goto L7;
        ICocos2dxLauncherCallback r1 = r0.getLauncherCallback();
        if (r1 == null) goto L9;
        return r1;
    L9:
        return null;
    L7:
        return null;
    }

    public static boolean isByteArray(Object r0) {
        if (r0 != null) goto L6;
        return false;
    L6:
        return r0 instanceof byte[];
    }

    public static boolean isPrimitive(Object r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if (r3.getClass().isPrimitive() == false) goto L9;
        return true;
    L9:
        if ((r3 instanceof Integer) == false) goto L11;
    L26:
        return true;
    L11:
        if ((r3 instanceof Byte) == true) goto L26;
        if ((r3 instanceof Short) == true) goto L26;
        if ((r3 instanceof Long) == true) goto L26;
        if ((r3 instanceof Float) == true) goto L26;
        if ((r3 instanceof Double) == true) goto L26;
        if ((r3 instanceof String) == true) goto L26;
        if ((r3 instanceof Boolean) == true) goto L26;
        return false;
    }

    private static /* synthetic */ void lambda$callLua$0(LuaLauncherEvnContext r0, String r1, String[] r2) {
        if (r0.isLauncherInInitOrDestroy() == false) goto L6;
        Log.d("NativeBridgeHelper", "callLua skip 2, engine is not active funcName=" + r1);
        return;
    L6:
        NativeBridge.nativeAppToGame(r1, r2, null);
    }

    public static boolean parseBoolean(Object r1) {
        if (r1 != null) goto L4;
    L6:
        return false;
    L4:
        if ((r1 instanceof Boolean) == false) goto L6;
        return ((Boolean) r1).booleanValue();
    }

    public static byte[] parseBytes(Object r1) {
        if (r1 != null) goto L4;
    L6:
        return null;
    L4:
        if ((r1 instanceof byte[]) == false) goto L6;
        return (byte[]) r1;
    }

    public static int parseInt(Object r1) {
        if (r1 != null) goto L4;
    L6:
        return -1;
    L4:
        if ((r1 instanceof Integer) == false) goto L6;
        return ((Integer) r1).intValue();
    }

    public static long parseLong(Object r2) {
        if (r2 != null) goto L4;
    L6:
        return -1;
    L4:
        if ((r2 instanceof Long) == false) goto L6;
        return ((Long) r2).longValue();
    }

    public static String parseString(Object r1) {
        if (r1 != null) goto L4;
    L6:
        return null;
    L4:
        if ((r1 instanceof String) == false) goto L6;
        return (String) r1;
    }

    public static Vector<String> parseStringVector(Object r1) {
        if (r1 != null) goto L4;
    L6:
        return null;
    L4:
        if ((r1 instanceof Vector) == false) goto L6;
        return (Vector) r1;
    }
}
