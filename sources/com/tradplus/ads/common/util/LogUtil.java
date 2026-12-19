package com.tradplus.ads.common.util;

import android.util.Log;
import com.tradplus.ads.base.common.TPDataManager;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class LogUtil {
    public static final String LINE_SEPARATOR = null;
    private static LogUtil instance;

    static {
        LINE_SEPARATOR = System.getProperty("line.separator");
    }

    public LogUtil() {
    }

    public static LogUtil getInstance() {
        if (instance != null) goto L6;
        instance = new LogUtil();
    L6:
        return instance;
    }

    public static void ownShow(int r1) {
        if (TPDataManager.getInstance().isDebugMode() == false) goto L6;
        printJson(r1 + "", "");
        return;
    }

    public static void ownShow(int r1, String r2) {
        if (TPDataManager.getInstance().isDebugMode() == false) goto L6;
        printJson(r1 + "", r2);
        return;
    }

    public static void ownShow(String r1) {
        if (TPDataManager.getInstance().isDebugMode() == false) goto L6;
        printJson(r1, "tradplus");
        return;
    }

    public static void ownShow(String r1, String r2) {
        if (TPDataManager.getInstance().isDebugMode() == false) goto L6;
        printJson(r1, r2);
        return;
    }

    public static void printJson(String r4, String r5) {
        if (r4 == null) goto L20;
        if (r4.startsWith("{") == false) goto L8;
        r4 = new JSONObject(r4).toString(4);     // Catch: JSONException -> L15
    L16:
        goto L10
    L8:
        if (r4.startsWith("[") == false) goto L16;
        r4 = new JSONArray(r4).toString(4);     // Catch: JSONException -> L15
    L10:
        printLine("TradPlus", true);
        StringBuilder r1 = new StringBuilder();
        r1.append(r5);
        String r6 = LINE_SEPARATOR;
        r1.append(r6);
        r1.append(r4);
        String[] r7 = r1.toString().split(r6);
        int r8 = r7.length;
        int r2 = 0;
    L11:
        if (r2 >= r8) goto L13;
        String r3 = r7[r2];
        TPDataManager.getInstance().isDebugMode();
        r2 = r2 + 1;
        goto L11
    L13:
        printLine("TradPlus", false);
        return;
    }

    public static void printLine(String r0, boolean r1) {
        TPDataManager.getInstance().isDebugMode();
    }

    public static void show(int r1) {
        printJson(r1 + "", "");
    }

    public static void show(int r1, String r2) {
        printJson(r1 + "", r2);
    }

    public static void show(String r1) {
        printJson(r1, "tradplus");
    }

    public static void show(String r2, Object r3) {
        printJson(r2, "tradplus" + r3);
    }

    public static void show(String r0, String r1) {
        printJson(r0, r1);
    }

    public static void testShow(String r1) {
        if (TPDataManager.getInstance().isDebugMode() == true) goto L5;
        return;
    L5:
        if (TPDataManager.getInstance().checkTestMode() == false) goto L9;
        Log.i("VersionTest", r1);
        return;
    }
}
