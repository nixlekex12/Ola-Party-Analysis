package org.cocos2dx.lib.lua;

import android.content.Context;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.UnsupportedEncodingException;
import java.util.Map;
import java.util.Vector;
import org.cocos2dx.lib.ICocos2dxLauncherCallback;
import org.cocos2dx.lib.Log;
import org.cocos2dx.lib.NetworkUtils;
import org.cocos2dx.lib.lua.common.LuaLauncherManager;

/* JADX INFO: loaded from: classes12.dex */
public class NativeBridge {
    public NativeBridge() {
    }

    public static /* synthetic */ void a(LuaLauncherEvnContext r0, byte[] r1, String r2, String r3) {
        lambda$appGetImageDataCallback$1(r0, r1, r2, r3);
    }

    public static void appChannelStateChanged(String r2, long r3, String r5) {
        NativeBridgeHelper.callLuaFuncInEndQueue("appChannelStateChanged", new String[]{r2, String.valueOf(r3), r5});
    }

    public static void appDownloadFileCallback(String r2, String r3, String r4, boolean r5) {
        NativeBridgeHelper.callLuaFuncInEndQueue("appDownloadFileCallback", new String[]{r2, r3, r4, String.valueOf(r5)});
    }

    public static void appEnterBackground(String r2, long r3) {
        NativeBridgeHelper.callLuaFuncInDefaultQueue("appEnterBackground", new String[]{r2, String.valueOf(r3)});
    }

    public static void appEnterForeground(String r2, long r3) {
        NativeBridgeHelper.callLuaFuncInEndQueue("appEnterForeground", new String[]{r2, String.valueOf(r3)});
    }

    public static void appGameExit(String r2, long r3) {
        NativeBridgeHelper.callLuaFuncInEndQueue("appGameExit", new String[]{r2, String.valueOf(r3)});
    }

    public static void appGameReady(String r2, long r3) {
        NativeBridgeHelper.callLuaFuncInEndQueue("appGameReady", new String[]{r2, String.valueOf(r3)});
    }

    public static void appGetDeviceInfoCallback(String r2, long r3, String r5) {
        Log.d("NativeBridgeJava", "appGetDeviceInfoCallback:" + r2 + " seqId=" + r3 + " jsonData=" + r5);
        NativeBridgeHelper.callLuaFuncInEndQueue("appGetDeviceInfoCallback", new String[]{r2, String.valueOf(r3), r5});
    }

    public static void appGetGameInfoCallback(String r2, long r3, String r5) {
        NativeBridgeHelper.callLuaFuncInEndQueue("appGetGameInfoCallback", new String[]{r2, String.valueOf(r3), r5});
    }

    public static void appGetImageDataCallback(final String r2, final String r3, final byte[] r4) {
        Log.d("NativeBridgeJava", "appGetImageDataCallback: imageUrl=" + r3);
        final LuaLauncherEvnContext r0 = LuaLauncherManager.getInstance().getLauncherEvnContext();
        if (r0 == null) goto L6;
        r0.postToEndQueue(new z(r0, r4, r3, r2));
        return;
    }

    public static void appGetInfoFromAppCallback(String r2, long r3, String r5) {
        NativeBridgeHelper.callLuaFuncInEndQueue("appGetInfoFromAppCallback", new String[]{r2, String.valueOf(r3), r5});
    }

    public static void appGetUserInfoCallback(String r2, long r3, String r5) {
        NativeBridgeHelper.callLuaFuncInEndQueue("appGetUserInfoCallback", new String[]{r2, String.valueOf(r3), r5});
    }

    public static void appKeyBoardAdjustPan(String r2, long r3) {
        NativeBridgeHelper.callLuaFuncInDefaultQueue("appKeyBoardAdjustPan", new String[]{r2, String.valueOf(r3)});
    }

    public static void appLoadDataCallback(String r2, String r3, String r4, boolean r5) {
        NativeBridgeHelper.callLuaFuncInEndQueue("appLoadDataCallback", new String[]{r2, r3, r4, String.valueOf(r5)});
    }

    public static void appReceiveData(String r2, String r3, String r4) {
        NativeBridgeHelper.callLuaFuncInEndQueue("appReceiveData", new String[]{r2, r3, r4});
    }

    public static void appRegisteredEventCallback(String r2, long r3, int r5, String r6) {
        NativeBridgeHelper.callLuaFuncInEndQueue("appRegisteredEventCallback", new String[]{r2, String.valueOf(r3), String.valueOf(r5), r6});
    }

    public static void appSaveLocalDataCallback(String r2, String r3, boolean r4) {
        NativeBridgeHelper.callLuaFuncInEndQueue("appSaveLocalDataCallback", new String[]{r2, r3, String.valueOf(r4)});
    }

    public static void appSentEventToGame(String r2, long r3, int r5, String r6) {
        NativeBridgeHelper.callLuaFuncInEndQueue("appSentEventToGame", new String[]{r2, String.valueOf(r3), String.valueOf(r5), r6});
    }

    public static void appToGame(final String r8, Map<String, Object> r9, int r10) {
        StringBuilder r0 = new StringBuilder();
        r0.append("appToGame: type=");
        r0.append(r8);
        r0.append(" msgObj.size=");
        int r1 = 0;
        if (r9 == null) goto L5;
        int r2 = r9.size();
    L6:
        r0.append(r2);
        r0.append(" tag=");
        r0.append(r10);
        Log.d("NativeBridgeJava", r0.toString());
        final String[] r11 = null;
        if (r9 != null) goto L9;
    L30:
        nativeAppToGame(r8, null, null);
        return;
    L9:
        if (r9.size() == 0) goto L30;
        int r3 = r9.size();
        StringBuilder r4 = new StringBuilder();
        r4.append("");
        int r5 = r3 - 1;
        r4.append(r5);
        Object r6 = r9.get(r4.toString());
        if (NativeBridgeHelper.isByteArray(r6) == true) goto L14;
        String[] r7 = new String[r3];
        final byte[] r12 = null;
        r11 = r7;
    L19:
        if (r1 >= r11.length) goto L28;
        Object r13 = r9.get("" + r1);
        if (NativeBridgeHelper.isPrimitive(r13) == false) goto L22;
        r11[r1] = r13.toString();
        r1 = r1 + 1;
        goto L19
    L22:
        if (r13 == null) goto L24;
        String r14 = r13.getClass().getName();
    L25:
        Log.e("NativeBridgeJava", "appToGame: obj type not support: " + r1 + " = " + r14);
        return;
    L24:
        r14 = "null";
        goto L25
    L28:
        Cocos2dxHelper.runOnGLThreadInEndQueue(new AnonymousClass1(r8, r11, r12));
        return;
    L14:
        if (r3 <= 1) goto L16;
        r11 = new String[r5];
    L16:
        r12 = (byte[]) r6;
        goto L19
    L5:
        r2 = 0;
        goto L6
    }

    public static /* synthetic */ void b(LuaLauncherEvnContext r0, String r1, String r2, byte[] r3) {
        lambda$proxyReceive$0(r0, r1, r2, r3);
    }

    private static void didReceiveGameTransmitData(String r3, Vector<String> r4) {
        Log.d("NativeBridgeJava", "didReceiveGameTransmitData:" + r3);
        NativeBridgeHelper.callAppByStringKey("didReceiveGameTransmitData", 0, new String[]{"context", "args"}, new Object[]{r3, r4});
    }

    private static void didRegisterEvent(String r3, long r4, int r6) {
        Log.d("NativeBridgeJava", "didRegisterEvent:" + r3);
        NativeBridgeHelper.callAppByStringKey("didRegisterEvent", 0, new String[]{"context", "seqId", "event"}, new Object[]{r3, Long.valueOf(r4), Integer.valueOf(r6)});
    }

    private static void didUnRegisterEvent(String r3, long r4, int r6) {
        Log.d("NativeBridgeJava", "didUnRegisterEvent:" + r3);
        NativeBridgeHelper.callAppByStringKey("didUnRegisterEvent", 0, new String[]{"context", "seqId", "event"}, new Object[]{r3, Long.valueOf(r4), Integer.valueOf(r6)});
    }

    private static void gameDownloadFile(String r4, String r5, String r6, int r7) {
        Log.d("NativeBridgeJava", "gameDownloadFile:" + r4);
        NativeBridgeHelper.callAppByStringKey("gameDownloadFile", 0, new String[]{"context", "fileUrl", "localFilePath", RemoteMessageConst.Notification.PRIORITY}, new Object[]{r4, r5, r6, Integer.valueOf(r7)});
    }

    private static void gameLoadDataFromLocal(String r3, String r4) {
        Log.d("NativeBridgeJava", "gameLoadDataFromLocal:" + r3);
        NativeBridgeHelper.callAppByStringKey("gameLoadDataFromLocal", 0, new String[]{"context", "objKey"}, new Object[]{r3, r4});
    }

    private static void gameSaveDataToLocal(String r3, String r4, String r5) {
        Log.d("NativeBridgeJava", "gameSaveDataToLocal:" + r3);
        NativeBridgeHelper.callAppByStringKey("gameSaveDataToLocal", 0, new String[]{"context", "key", "jsonData"}, new Object[]{r3, r4, r5});
    }

    private static void gameSendData(String r3, byte[] r4, byte[] r5) {
        Log.d("NativeBridgeJava", "gameSendData:" + r3);
        NativeBridgeHelper.callAppByStringKey("gameSendData", 0, new String[]{"context", "header", "body"}, new Object[]{r3, r4, r5});
    }

    public static void gameToAppJNI(String r2, Vector<String> r3) {
        Log.d("NativeBridgeJava", "gameToAppJNI: funcName=" + r2 + " args=" + r3);
        NativeBridgeHelper.callApp(r2, 0, new Object[]{r3});
    }

    private static String getAppInfoByJsonString(String r3, String r4) {
        Log.d("NativeBridgeJava", "getImageData:" + r3 + " jsonString=" + r4);
        Object r5 = NativeBridgeHelper.callAppSyncByStringKey("getAppInfoByJsonString", 0, new String[]{"eventName", "jsonString"}, new Object[]{r3, r4});
        if (r5 != null) goto L5;
        return "";
    L5:
        if ((r5 instanceof String) == true) goto L7;
        return "";
    L7:
        return (String) r5;
    }

    private static void getDeviceInfoFromApp(String r3, long r4, Vector<String> r6) {
        Log.d("NativeBridgeJava", "getDeviceInfoFromApp:" + r3);
        NativeBridgeHelper.callAppByStringKey("getDeviceInfoFromApp", 0, new String[]{"context", "seqId", "args"}, new Object[]{r3, Long.valueOf(r4), r6});
    }

    private static void getGameInfoFromApp(String r3, long r4, Vector<String> r6) {
        Log.d("NativeBridgeJava", "getGameInfoFromApp:" + r3);
        NativeBridgeHelper.callAppByStringKey("getGameInfoFromApp", 0, new String[]{"context", "seqId", "args"}, new Object[]{r3, Long.valueOf(r4), r6});
    }

    private static void getImageData(String r4, String r5, int r6, int r7) {
        Log.d("NativeBridgeJava", "getImageData:" + r5);
        NativeBridgeHelper.callAppByStringKey("getImageData", 0, new String[]{"context", "fileUrl", "scaleWidth", "scaleHeight"}, new Object[]{r4, r5, Integer.valueOf(r6), Integer.valueOf(r7)});
    }

    private static void getInfoFromApp(String r3, long r4, Vector<String> r6) {
        Log.d("NativeBridgeJava", "getInfoFromApp:" + r3);
        NativeBridgeHelper.callAppByStringKey("getInfoFromApp", 0, new String[]{"context", "seqId", "args"}, new Object[]{r3, Long.valueOf(r4), r6});
    }

    public static int getNetworkType() {
        Context r0 = Cocos2dxHelper.getContext();
        if (r0 != null) goto L5;
        return 0;
    L5:
        return NetworkUtils.getNetworkType(r0);
    }

    private static void getUserInfoFromApp(String r3, long r4, Vector<String> r6) {
        Log.d("NativeBridgeJava", "getUserInfoFromApp:" + r3);
        NativeBridgeHelper.callAppByStringKey("getUserInfoFromApp", 0, new String[]{"context", "seqId", "args"}, new Object[]{r3, Long.valueOf(r4), r6});
    }

    public static void handleAppMessage(String r7, Map<String, Object> r8, int r9) {
        if (r7 != null) goto L7;
        String r10 = "handleAppMessage: type is null";
    L5:
        Log.e("NativeBridgeJava", r10);
        return;
    L7:
        if (r8 != null) goto L9;
        r10 = "handleAppMessage: msgObj is null";
        goto L5
    L9:
        String r1 = NativeBridgeHelper.parseString(r8.get("context"));
        long r2 = NativeBridgeHelper.parseLong(r8.get("seqId"));
        String r4 = NativeBridgeHelper.parseString(r8.get("jsonData"));
        if ("appGameReady".equals(r7) == false) goto L13;
        appGameReady(r1, r2);
        return;
    L13:
        if ("appGameExit".equals(r7) == false) goto L16;
        appGameExit(r1, r2);
        return;
    L16:
        if ("appSentEventToGame".equals(r7) == false) goto L19;
        appSentEventToGame(r1, r2, NativeBridgeHelper.parseInt(r8.get("event")), r4);
        return;
    L19:
        if ("appEnterForeground".equals(r7) == false) goto L22;
        appEnterForeground(r1, r2);
        return;
    L22:
        if ("appEnterBackground".equals(r7) == false) goto L25;
        appEnterBackground(r1, r2);
        return;
    L25:
        if ("appChannelStateChanged".equals(r7) == false) goto L28;
        appChannelStateChanged(r1, r2, String.valueOf(NativeBridgeHelper.parseInt(r8.get("state"))));
        return;
    L28:
        if ("appKeyBoardAdjustPan".equals(r7) == false) goto L31;
        appKeyBoardAdjustPan(r1, r2);
        return;
    L31:
        if ("appGetInfoFromAppCallback".equals(r7) == false) goto L34;
        appGetInfoFromAppCallback(r1, r2, r4);
        return;
    L34:
        if ("appGetUserInfoCallback".equals(r7) == false) goto L37;
        appGetUserInfoCallback(r1, r2, r4);
        return;
    L37:
        if ("appGetGameInfoCallback".equals(r7) == false) goto L40;
        appGetGameInfoCallback(r1, r2, r4);
        return;
    L40:
        if ("appGetDeviceInfoCallback".equals(r7) == false) goto L43;
        appGetDeviceInfoCallback(r1, r2, r4);
        return;
    L43:
        if ("appRegisteredEventCallback".equals(r7) == false) goto L46;
        appRegisteredEventCallback(r1, r2, NativeBridgeHelper.parseInt(r8.get("event")), r4);
        return;
    L46:
        if ("appReceiveData".equals(r7) == false) goto L49;
        appReceiveData(r1, NativeBridgeHelper.parseString(r8.get("header")), NativeBridgeHelper.parseString(r8.get("body")));
        return;
    L49:
        if ("appSaveLocalDataCallback".equals(r7) == false) goto L52;
        appSaveLocalDataCallback(r1, NativeBridgeHelper.parseString(r8.get("savedKey")), NativeBridgeHelper.parseBoolean(r8.get("success")));
        return;
    L52:
        if ("appLoadDataCallback".equals(r7) == false) goto L55;
        appLoadDataCallback(r1, NativeBridgeHelper.parseString(r8.get("loadedKey")), r4, NativeBridgeHelper.parseBoolean(r8.get("success")));
        return;
    L55:
        if ("appDownloadFileCallback".equals(r7) == false) goto L58;
        appDownloadFileCallback(r1, NativeBridgeHelper.parseString(r8.get("fileUrl")), NativeBridgeHelper.parseString(r8.get("localFilePath")), NativeBridgeHelper.parseBoolean(r8.get("success")));
        return;
    L58:
        if ("appGetImageDataCallback".equals(r7) == false) goto L61;
        appGetImageDataCallback(r1, NativeBridgeHelper.parseString(r8.get("imageUrl")), NativeBridgeHelper.parseBytes(r8.get("imageData")));
        return;
    L61:
        if ("appGetLocalEmojiCallBack".equals(r7) == false) goto L63;
        Log.w("NativeBridgeJava", "appGetLocalEmojiCallBack: not implemented");
        return;
    L63:
        appToGame(r7, r8, r9);
    }

    public static boolean isSupportNotch() {
        Context r0 = Cocos2dxHelper.getContext();
        if (r0 != null) goto L5;
        return false;
    L5:
        return AndroidHelper.hasNotch(r0);
    }

    private static /* synthetic */ void lambda$appGetImageDataCallback$1(LuaLauncherEvnContext r7, byte[] r8, String r9, String r10) {
        if (r7.matchLauncherState(new byte[]{6}) == true) goto L5;
        return;
    L5:
        if (r8 != null) goto L7;
        Log.d("NativeBridgeJava", "appGetImageDataCallback imageData is null: " + r9);
        nativeAppToGame("appGetImageDataCallback", new String[]{r10, r9, ""}, null);
        return;
    L7:
        String r11 = Cocos2dxHelper.nativeAddTextureByBytes(r9, r8);
        String[] r5 = new String[3];
        r5[0] = r10;
        r5[1] = r9;
        if ("1".equals(r11) == true) goto L11;
        r9 = "";
    L11:
        r5[2] = r9;
        nativeAppToGame("appGetImageDataCallback", r5, null);
    }

    private static /* synthetic */ void lambda$proxyReceive$0(LuaLauncherEvnContext r4, String r5, String r6, byte[] r7) {
        if (r4.matchLauncherState(new byte[]{6}) == false) goto L5;
        nativeAppToGame("appReceiveData", new String[]{r5, r6}, r7);
        return;
    L5:
        Log.d("NativeBridgeJava", "proxyReceive skip 2, isEngineActive false");
    }

    private static void logDebug(String r1) {
        Log.d("NativeBridgeJava", r1);
    }

    private static void logError(String r1) {
        Log.e("NativeBridgeJava", r1);
    }

    private static void logInfo(String r1) {
        Log.i("NativeBridgeJava", r1);
    }

    public static native int nativeAppToGame(String r0, String[] r1, byte[] r2);

    private static void onGameComeTo(String r4, long r5, int r7, Vector<String> r8) {
        Log.d("NativeBridgeJava", "onGameComeTo:" + r4 + "," + r5 + "," + r7);
        NativeBridgeHelper.callAppByStringKey("onGameComeTo", 0, new String[]{"context", "seqId", "stage", "args"}, new Object[]{r4, Long.valueOf(r5), Integer.valueOf(r7), r8});
    }

    public static void proxyReceive(final String r3, byte[] r4, final byte[] r5) {
        final String r0 = new String(r4, "UTF-8");     // Catch: UnsupportedEncodingException -> L4
    L7:
        if (r0 != null) goto L11;
        String r6 = "proxyReceive skip, header is null";
    L9:
        Log.d("NativeBridgeJava", r6);
        return;
    L11:
        final LuaLauncherEvnContext r1 = LuaLauncherManager.getInstance().getLauncherEvnContext();
        if (r1 != null) goto L14;
        return;
    L14:
        if (r1.isLauncherInInitOrDestroy() == false) goto L16;
        r6 = "proxyReceive skip, engine is not init or cleared";
        goto L9
    L16:
        r1.postToEndQueue(new a0(r1, r3, r0, r5));
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
        r0 = null;
        goto L7
    }

    private static void proxySend(String r3, String r4, byte[] r5) {
        Log.d("NativeBridgeJava", "proxySend:" + r3 + "," + r4);
        ICocos2dxLauncherCallback r0 = NativeBridgeHelper.getProxy();
        if (r0 != null) goto L7;
        String r6 = "proxySend skip, null proxy";
    L5:
        Log.d("NativeBridgeJava", r6);
        return;
    L7:
        LuaLauncherEvnContext r2 = LuaLauncherManager.getInstance().getLauncherEvnContext();
        if (r2 != null) goto L10;
        return;
    L10:
        if (r2.isLauncherInInitOrDestroy() == false) goto L15;
        r6 = "proxySend skip, engine is not init or cleared";
        goto L5
    L15:
        r0.onNotifyNetProxySendData(r3, r4.getBytes("UTF-8"), r5);     // Catch: Exception -> L14
        return;
    }

    private static void reportException(int r6, String r7, String r8, String r9, String r10) {
        ICocos2dxLauncherCallback r0 = NativeBridgeHelper.getProxy();
        if (r0 == null) goto L6;
        r0.onReportException(r6, r7, r8, r9, r10);
        return;
    }

    private static void sendGameEventToApp(String r4, long r5, int r7, Vector<String> r8) {
        Log.d("NativeBridgeJava", "sendGameEventToApp:" + r4 + "," + r5 + "," + r7);
        NativeBridgeHelper.callAppByStringKey("sendGameEventToApp", 0, new String[]{"context", "seqId", "event", "args"}, new Object[]{r4, Long.valueOf(r5), Integer.valueOf(r7), r8});
    }

    public static void sendHiddoEventToApp(String r2, String r3) {
        Log.d("NativeBridgeJava", "sendHiddoEventToApp:" + r2 + "," + r3);
        ICocos2dxLauncherCallback r0 = NativeBridgeHelper.getProxy();
        if (r0 != null) goto L6;
        Log.d("NativeBridgeJava", "sendHiddoEventToApp: null activity");
        return;
    L6:
        r0.onStatisticEvent(r2, r3);
    }

    private static void setCrashExtensionField(String r1) {
        ICocos2dxLauncherCallback r0 = NativeBridgeHelper.getProxy();
        if (r0 == null) goto L6;
        r0.onSetCrashExtensionField(r1);
        return;
    }
}
