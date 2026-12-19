package com.yy.mediaframework.utils;

import android.content.Context;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import okio.Segment;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class FileUtil {
    public FileUtil() {
    }

    public static HashMap<String, String> checkEffectConfig(String r10, String r11) {
        HashMap<String, String> r1 = new HashMap();
        if (r11 != null) goto L18;
    L17:
        return r1;
    L18:
        JSONObject r4 = new JSONObject(getFileFromSD(r11));     // Catch: JSONException -> L15
        JSONArray r2 = r4.getJSONArray("effectTypeList");     // Catch: JSONException -> L15
        if (r2.length() != 1) goto L10;
        String r12 = r10 + "/" + r4.getJSONArray("effectList").getString(0);     // Catch: JSONException -> L15
        String r3 = null;
    L13:
        r1.put("sticker", r12);     // Catch: JSONException -> L15
        r1.put("sticker_lut", r3);     // Catch: JSONException -> L15
        YMFLog.info(null, "[Util    ]", "stickEffect:" + r12 + " ,stickLutEffect:" + r3);     // Catch: JSONException -> L15
        goto L17
    L10:
        if (r2.length() != 2) goto L12;
        r3 = r10 + "/" + r4.getJSONArray("effectList").getString(0);     // Catch: JSONException -> L15
        r12 = r10 + "/" + r4.getJSONArray("effectList").getString(1);     // Catch: JSONException -> L15
        goto L13
    L12:
        r12 = null;
        r3 = null;
    L15:
        e = move-exception;
        YMFLog.error(null, "[Util    ]", "exception:" + e.toString() + " , jsonFile:" + r11);
        goto L17
    }

    public static boolean checkEffectResIsExit(String r16) {
        if (r16 == null) goto L60;
        String r4 = getFileFromSD(r16);
        String r5 = r16.substring(0, r16.lastIndexOf("/") + 1);
        JSONObject r8 = new JSONObject(r4);     // Catch: JSONException -> L57
        JSONArray r6 = r8.getJSONArray("filter_list");     // Catch: JSONException -> L57
        int r9 = 0;
    L7:
        if (r9 >= r6.length()) goto L76;
        String r10 = r8.getJSONArray("filter_list").optJSONObject(r9).optString("type");     // Catch: JSONException -> L57
        if (r10.equals("Face2dAnimationFilter") == false) goto L24;
        JSONArray r11 = r6.optJSONObject(r9).optJSONObject("ext_data").getJSONArray("animationArr");     // Catch: JSONException -> L57
        int r12 = 0;
    L13:
        if (r12 >= r11.length()) goto L56;
        JSONArray r14 = r11.optJSONObject(r12).getJSONArray("pngPathArr");     // Catch: JSONException -> L57
        int r15 = 0;
    L16:
        if (r15 >= r14.length()) goto L22;
        String r3 = r5 + r14.getString(r15);     // Catch: JSONException -> L57
        if (isFileExist(r3) == false) goto L19;
        r15 = r15 + 1;     // Catch: JSONException -> L57
        goto L16
    L19:
        YMFLog.error(null, "[Util    ]", "file loss, pngFileName:" + r3);     // Catch: JSONException -> L57
        return false;
    L22:
        r12 = r12 + 1;     // Catch: JSONException -> L57
    L56:
        r9 = r9 + 1;
        goto L7
    L24:
        if (r10.equals("LookUpTableFilter") == false) goto L30;
        String r7 = r6.optJSONObject(r9).optJSONObject("ext_data").optString("LUTPath");     // Catch: JSONException -> L57
        StringBuffer r13 = new StringBuffer(r5);     // Catch: JSONException -> L57
        r13.append(r7);     // Catch: JSONException -> L57
        String r17 = r13.toString();     // Catch: JSONException -> L57
        if (isFileExist(r17) == true) goto L56;
        YMFLog.error(null, "[Util    ]", "file loss, pngFileName:" + r17);     // Catch: JSONException -> L57
        return false;
    L30:
        if (r10.equals("Face3dPlaneAnimationFilter") == false) goto L40;
        JSONArray r18 = r6.optJSONObject(r9).optJSONObject("ext_data").getJSONArray("pngPathArr");     // Catch: JSONException -> L57
        int r19 = 0;
    L33:
        if (r19 >= r18.length()) goto L56;
        String r110 = r5 + r18.getString(r19);     // Catch: JSONException -> L57
        if (isFileExist(r110) == false) goto L36;
        r19 = r19 + 1;     // Catch: JSONException -> L57
        goto L33
    L36:
        YMFLog.error(null, "[Util    ]", "file loss, pngFileName:" + r110);     // Catch: JSONException -> L57
        return false;
    L40:
        if (r10.equals("BlendAnimationFilter") == false) goto L50;
        JSONArray r20 = r6.optJSONObject(r9).optJSONObject("ext_data").getJSONArray("pngPathArr");     // Catch: JSONException -> L57
        int r21 = 0;
    L43:
        if (r21 >= r20.length()) goto L56;
        String r111 = r5 + r20.getString(r21);     // Catch: JSONException -> L57
        if (isFileExist(r111) == false) goto L46;
        r21 = r21 + 1;     // Catch: JSONException -> L57
        goto L43
    L46:
        YMFLog.error(null, "[Util    ]", "file loss, pngFileName:" + r111);     // Catch: JSONException -> L57
        return false;
    L50:
        if (r10.equals("BlendFilter") == false) goto L56;
        String r22 = r5 + r6.optJSONObject(r9).optJSONObject("ext_data").optString("blendImagePath");     // Catch: JSONException -> L57
        if (isFileExist(r22) == true) goto L56;
        YMFLog.error(null, "[Util    ]", "file loss, pngFileName:" + r22);     // Catch: JSONException -> L57
        return false;
    L76:
        return true;
    L57:
        e = move-exception;
        YMFLog.error(null, "[Util    ]", "exception:" + e.toString() + " , jsonFile:" + r16);
        return false;
    L60:
        return true;
    }

    public static void copyAssetFile(Context r2, String r3, String r4) {
        String r0 = r3 + "/" + r4;
        File r1 = new File(r3);     // Catch: Exception -> L14
        if (r1.exists() == true) goto L6;
        r1.mkdirs();     // Catch: Exception -> L14
    L6:
        File r5 = new File(r0);     // Catch: Exception -> L14
        if (r5.exists() == true) goto L20;
        InputStream r6 = r2.getAssets().open(r4);     // Catch: Exception -> L14
        FileOutputStream r7 = new FileOutputStream(r5);     // Catch: Exception -> L14
        byte[] r8 = new byte[Segment.SHARE_MINIMUM];     // Catch: Exception -> L14
    L9:
        int r9 = r6.read(r8);     // Catch: Exception -> L14
        if (r9 <= 0) goto L12;
        r7.write(r8, 0, r9);     // Catch: Exception -> L14
        goto L9
    L12:
        r7.close();     // Catch: Exception -> L14
        r6.close();     // Catch: Exception -> L14
        return;
    L20:
        return;
    L14:
        e = move-exception;
        e.printStackTrace();
    }

    public static boolean createDir(String r1) {
        File r0 = new File(r1);
        if (r0.exists() == false) goto L7;
        return true;
    L7:
        return r0.mkdirs();
    }

    public static String getFileFromSD(String r4) {
        String r0 = "";
        FileInputStream r1 = new FileInputStream(r4);     // Catch: Exception -> L9
        BufferedReader r5 = new BufferedReader(new InputStreamReader(r1));     // Catch: Exception -> L9
    L4:
        String r2 = r5.readLine();     // Catch: Exception -> L9
        if (r2 == null) goto L7;
        r0 = r0 + r2;     // Catch: Exception -> L9
        goto L4
    L7:
        r1.close();     // Catch: Exception -> L9
        r5.close();     // Catch: Exception -> L9
    L11:
        return r0;
    L9:
        e = move-exception;
        YMFLog.error(null, "[Util    ]", "exception:" + e.toString());
        goto L11
    }

    public static boolean isFileExist(String r1) {
        if (new File(r1).exists() == true) goto L6;
        return false;
    L6:
        return true;
    }

    public static void safeClose(Closeable r3) {
        if (r3 != null) goto L9;
        return;
    L9:
        r3.close();     // Catch: IOException -> L6
        return;
    L6:
        e = move-exception;
        YMFLog.error(null, "[Util    ]", "exception:" + e.fillInStackTrace());
    }
}
