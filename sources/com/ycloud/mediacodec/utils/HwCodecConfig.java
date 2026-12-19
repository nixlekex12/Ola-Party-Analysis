package com.ycloud.mediacodec.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.util.Log;
import com.ycloud.toolbox.file.a;
import com.yy.base.taskexecutor.hook.f;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Calendar;
import java.util.concurrent.atomic.AtomicBoolean;
import okio.Segment;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class HwCodecConfig {
    public static AtomicBoolean firstConfig;
    private static Support h264DecoderSupport;
    private static Support h264EncoderSupport;
    private static String mCodecConfigDir;
    private static Context mCtx;

    class LoadThread implements Runnable {
        final /* synthetic */ HwCodecConfig this$0;

        LoadThread(HwCodecConfig r1) {
            this.this$0 = r1;
        }

        JSONObject getJsonConfig() {
            File r1 = new File(HwCodecConfig.access$200(), "Hw264Config");     // Catch: Exception -> L17
            if (r1.exists() == true) goto L6;
        L20:
            String r2 = HwCodecConfig.get("http://bi2.duowan.com/upgrade/Hw264Config");     // Catch: Exception -> L9
            JSONObject r3 = new JSONObject(r2);     // Catch: Exception -> L9
            FileWriter r4 = new FileWriter(r1);     // Catch: Exception -> L9
            r4.write(r2);     // Catch: Exception -> L9
            r4.close();     // Catch: Exception -> L9
            return r3;
        L9:
            e = move-exception;
            Log.e("HwCodecConfig", "getURL " + e.getMessage());     // Catch: Exception -> L17
        L11:
            FileInputStream r5 = new FileInputStream(r1);     // Catch: Exception -> L17
            ByteArrayOutputStream r6 = new ByteArrayOutputStream();     // Catch: Exception -> L17
            byte[] r7 = new byte[Segment.SHARE_MINIMUM];     // Catch: Exception -> L17
        L12:
            int r8 = r5.read(r7, 0, Segment.SHARE_MINIMUM);     // Catch: Exception -> L17
            if (r8 <= 0) goto L15;
            r6.write(r7, 0, r8);     // Catch: Exception -> L17
            goto L12
        L15:
            r5.close();     // Catch: Exception -> L17
            return new JSONObject(r6.toString());
        L6:
            if (HwCodecConfig.inToday(r1.lastModified()) == true) goto L11;
        L17:
            e = move-exception;
            e.printStackTrace();
            Log.e("HwCodecConfig", "getJsonConfig " + e.getMessage());
            return null;
        }

        boolean isInList(JSONObject r5, String r6) {
            JSONArray r7 = r5.getJSONArray(r6);     // Catch: Exception -> L16
            if (r7 == null) goto L15;
            if (r7.length() == 0) goto L15;
            int r8 = r7.length();     // Catch: Exception -> L16
            int r1 = 0;
        L9:
            if (r1 >= r8) goto L15;
            String r2 = r7.getJSONObject(r1).getString("model");     // Catch: Exception -> L16
            if (Build.MODEL.equals(r2) == true) goto L12;
            r1 = r1 + 1;
            goto L9
        L12:
            return true;
        L15:
            return false;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject r0 = getJsonConfig();     // Catch: Throwable -> L23 Exception -> L28
            if (r0.getInt("code") == 0) goto L7;
            HwCodecConfig.doCodecConfigOnce();
            return;
        L7:
            if (isInList(r0, "DecoderBlack") == false) goto L11;
            Support r1 = Support.UNSUPPORTED;     // Catch: Throwable -> L23 Exception -> L28
        L9:
            HwCodecConfig.access$002(r1);     // Catch: Throwable -> L23 Exception -> L28
            if (isInList(r0, "EncoderBlack") == false) goto L19;
            Support r2 = Support.UNSUPPORTED;     // Catch: Throwable -> L23 Exception -> L28
        L17:
            HwCodecConfig.access$102(r2);     // Catch: Throwable -> L23 Exception -> L28
            goto L26
        L19:
            if (isInList(r0, "EncoderWhite") == false) goto L21;
            r2 = Support.SUPPORTED;     // Catch: Throwable -> L23 Exception -> L28
            goto L17
        L21:
            r2 = Support.UNCERTAIN;     // Catch: Throwable -> L23 Exception -> L28
            goto L17
        L11:
            if (isInList(r0, "DecoderWhite") == false) goto L13;
            r1 = Support.SUPPORTED;     // Catch: Throwable -> L23 Exception -> L28
            goto L9
        L13:
            r1 = Support.UNCERTAIN;     // Catch: Throwable -> L23 Exception -> L28
        L23:
            th = move-exception;
            HwCodecConfig.doCodecConfigOnce();
            throw th;
        L26:
            HwCodecConfig.doCodecConfigOnce();
        }
    }

    public static final enum Support extends Enum<Support> {
        private static final /* synthetic */ Support[] $VALUES = null;
        public static final Support SUPPORTED = null;
        public static final Support UNCERTAIN = null;
        public static final Support UNSUPPORTED = null;
        private int sp;

        static {
            Support r0 = new Support("SUPPORTED", 0, 0);
            SUPPORTED = r0;
            Support r1 = new Support("UNSUPPORTED", 1, 1);
            UNSUPPORTED = r1;
            Support r3 = new Support("UNCERTAIN", 2, 2);
            UNCERTAIN = r3;
            $VALUES = new Support[]{r0, r1, r3};
        }

        private Support(String r1, int r2, int r3) {
            super(r1, r2);
            this.sp = r3;
        }

        public static Support valueOf(String r1) {
            return (Support) Enum.valueOf(Support.class, r1);
        }

        public static Support[] values() {
            return (Support[]) $VALUES.clone();
        }
    }

    static {
        Support r0 = Support.UNCERTAIN;
        h264DecoderSupport = r0;
        h264EncoderSupport = r0;
        firstConfig = new AtomicBoolean(true);
    }

    public HwCodecConfig() {
    }

    static /* synthetic */ Support access$002(Support r0) {
        h264DecoderSupport = r0;
        return r0;
    }

    static /* synthetic */ Support access$102(Support r0) {
        h264EncoderSupport = r0;
        return r0;
    }

    static /* synthetic */ String access$200() {
        return mCodecConfigDir;
    }

    public static void doCodecConfigOnce() {
        if (firstConfig.get() == false) goto L21;
        Support r0 = getH264DecoderSupport();
        Support r1 = Support.UNSUPPORTED;
        boolean r2 = true;
        if (r0 != r1) goto L7;
    L10:
        boolean r3 = false;
    L12:
        if (getH264EncoderSupport() != r1) goto L14;
    L15:
        r2 = false;
    L16:
        Context r4 = mCtx;
        if (r4 == null) goto L19;
        SharedPreferences.Editor r5 = r4.getSharedPreferences("Hw264Config", 0).edit();
        r5.putBoolean("h264_hardware_decode", r3);
        r5.putBoolean("h264_hardware_encode", r2);
        r5.commit();
    L19:
        firstConfig.set(false);
        return;
    L14:
        if (H264SurfaceEncoderUtils.isAvailable() == true) goto L16;
    L7:
        if (H264DecoderUtils.isAvailable() == false) goto L10;
        r3 = true;
        goto L12
    }

    static String get(String r3) throws Exception {
        HttpURLConnection r4 = (HttpURLConnection) new URL(r3).openConnection();
        r4.connect();
        BufferedReader r0 = new BufferedReader(new InputStreamReader(r4.getInputStream()));
        StringBuilder r1 = new StringBuilder();
    L3:
        String r2 = r0.readLine();
        if (r2 == null) goto L6;
        r1.append(r2);
        goto L3
    L6:
        r0.close();
        r4.disconnect();
        return r1.toString();
    }

    public static Support getH264DecoderSupport() {
        return h264DecoderSupport;
    }

    public static Support getH264EncoderSupport() {
        return h264EncoderSupport;
    }

    static boolean inToday(long r4) {
        Calendar r0 = Calendar.getInstance();
        r0.set(11, 0);
        r0.set(12, 0);
        r0.set(13, 0);
        r0.set(14, 0);
        if (r4 <= r0.getTimeInMillis()) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean isHw264DecodeEnabled() {
        Context r0 = mCtx;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.getSharedPreferences("Hw264Config", 0).getBoolean("h264_hardware_decode", false);
    }

    public static boolean isHw264EncodeEnabled() {
        Context r0 = mCtx;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.getSharedPreferences("Hw264Config", 0).getBoolean("h264_hardware_encode", false);
    }

    public static void setContext(Context r0) {
        mCtx = r0;
    }

    public void asyncLoad(Context r4) {
        mCtx = r4;
        StringBuilder r0 = new StringBuilder();
        r0.append(a.k(r4));
        String r5 = File.separator;
        r0.append(r5);
        r0.append("hwconfig");
        r0.append(r5);
        String r6 = r0.toString();
        mCodecConfigDir = r6;
        a.f(r6);
        f.h(new f(new LoadThread(this), "\u200bcom.ycloud.mediacodec.utils.HwCodecConfig", "com.ycloud.mediacodec.utils.HwCodecConfig#asyncLoad"), "\u200bcom.ycloud.mediacodec.utils.HwCodecConfig").start();
    }
}
