package com.yy.mediaframework.stat;

import android.os.Build;
import com.huawei.hms.framework.common.ContainerUtils;
import com.yy.mediaframework.utils.YMFLog;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes9.dex */
public class VideoDataStatUtil {
    private static ArrayList<Long> mBeautyTime;
    public static int mCaptureType;
    private static ConcurrentHashMap<Long, Object> mFluency;
    private static long mMaxBeautyTime;
    private static long mTempPtsStatTime;
    private static long mTempPtsTime;

    static {
        mFluency = new ConcurrentHashMap();
        mMaxBeautyTime = 0;
        mBeautyTime = new ArrayList();
        mCaptureType = 0;
    }

    public VideoDataStatUtil() {
    }

    public static void addPtsToList(long r9) {
        ConcurrentHashMap<Long, Object> r0 = mFluency;
        monitor-enter(r0);
        long r1 = System.currentTimeMillis();     // Catch: Throwable -> L13
        ArrayList<Long> r10 = createPtsList(r9);     // Catch: Throwable -> L13
        long r3 = mTempPtsTime;     // Catch: Throwable -> L13
        long r5 = r1 - r3;     // Catch: Throwable -> L13
        if (r3 != 0) goto L7;
    L10:
        mTempPtsTime = r1;     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L7:
        if ((System.currentTimeMillis() - mTempPtsStatTime) >= 3000) goto L9;
        r10.add(Long.valueOf(r5));     // Catch: Throwable -> L13
        goto L10
    L9:
        r10.clear();     // Catch: Throwable -> L13
        mTempPtsStatTime = System.currentTimeMillis();     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    }

    public static void clearPtsTimes(long r2) {
        ConcurrentHashMap<Long, Object> r0 = mFluency;
        monitor-enter(r0);
        mFluency.remove(Long.valueOf(r2));     // Catch: Throwable -> L7
        mTempPtsStatTime = 0;     // Catch: Throwable -> L7
        mTempPtsTime = 0;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private static ArrayList<Long> createPtsList(long r2) {
        ArrayList<Long> r0 = (ArrayList) mFluency.get(Long.valueOf(r2));
        if (r0 != null) goto L6;
        ArrayList<Long> r1 = new ArrayList();
        mFluency.put(Long.valueOf(r2), r1);
        return r1;
    L6:
        return r0;
    }

    public static String getAndroidInfo() {
        return Build.VERSION.RELEASE;
    }

    public static String getBeautyTime() {
        ArrayList<Long> r0 = mBeautyTime;
        monitor-enter(r0);
        ArrayList<Long> r1 = mBeautyTime;     // Catch: Throwable -> L16
        float r2 = 0.0f;
        if (r1 != null) goto L7;
    L12:
        mBeautyTime.clear();     // Catch: Throwable -> L16
        monitor-exit(r0);     // Catch: Throwable -> L16
        return ((long) r2) + "";
    L7:
        if (r1.size() == 0) goto L12;
        int r3 = mBeautyTime.size();     // Catch: Throwable -> L16
        int r4 = 0;
    L9:
        if (r4 >= r3) goto L11;
        r2 = r2 + mBeautyTime.get(r4).longValue();     // Catch: Throwable -> L16
        r4 = r4 + 1;     // Catch: Throwable -> L16
        goto L9
    L11:
        r2 = r2 / r3;     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    }

    public static String getCaptureType() {
        return mCaptureType + "";
    }

    public static String getCurrentTime() {
        Date r0 = new Date();
        return toURLEncoded(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(r0));
    }

    public static String getDPI(int r1, int r2) {
        StringBuilder r0 = new StringBuilder();
        r0.append((r1 << 16) | r2);
        r0.append("");
        return r0.toString();
    }

    public static int getFluency(long r13) {
        ConcurrentHashMap<Long, Object> r0 = mFluency;
        monitor-enter(r0);
        ArrayList<Long> r14 = createPtsList(r13);     // Catch: Throwable -> L33
        if (r14 == null) goto L31;
        if (r14.size() <= 1) goto L31;
        int r15 = r14.size();     // Catch: Throwable -> L33
        double[] r1 = new double[r15];     // Catch: Throwable -> L33
        int r3 = 0;
    L11:
        if (r3 >= r14.size()) goto L13;
        r1[r3] = r14.get(r3).longValue();     // Catch: Throwable -> L33
        r3 = r3 + 1;     // Catch: Throwable -> L33
        goto L11
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L33
        double r4 = 0.0d;
        double r5 = 0.0d;
        int r16 = 0;
    L15:
        if (r16 >= r15) goto L18;
        r5 = r5 + r1[r16];
        r16 = r16 + 1;
        goto L15
    L18:
        if (r5 != 0.0d) goto L20;
        return 0;
    L20:
        double r7 = r15;
        double r6 = r5 / r7;
        int r17 = 0;
    L21:
        if (r17 >= r15) goto L23;
        double r9 = r1[r17];
        r4 = r4 + ((r9 - r6) * (r9 - r6));
        r17 = r17 + 1;
        goto L21
    L23:
        int r18 = (int) ((Math.sqrt(r4 / r7) / r6) * 100.0d);
        if (r18 < 0) goto L41;
        if (r18 <= 1000) goto L29;
        return 1000;
    L29:
        return r18;
    L41:
        return 0;
    L31:
        monitor-exit(r0);     // Catch: Throwable -> L33
        return -1;
    L33:
        th = move-exception;
        throw th;
    }

    public static String getMaxBeautyTime() {
        String r0 = mMaxBeautyTime + "";
        mMaxBeautyTime = 0;
        return r0;
    }

    public static String getParamsOrderByKey(Map<String, Object> r4) {
        ArrayList r0 = new ArrayList(r4.size());
        r0.addAll(r4.keySet());
        Collections.sort(r0);
        Iterator r1 = r0.iterator();
        String r2 = "";
    L4:
        if (r1.hasNext() == false) goto L6;
        String r3 = (String) r1.next();
        r2 = r2 + ContainerUtils.FIELD_DELIMITER + r3 + ContainerUtils.KEY_VALUE_DELIMITER + r4.get(r3);
        goto L4
    L6:
        return r2;
    }

    public static int getVideoEncodeId() {
        return VideoDataStat.getInstance().getVideoEncodeId();
    }

    public static void putBeautyTime(long r3) {
        if (r3 <= mMaxBeautyTime) goto L5;
        mMaxBeautyTime = r3;
    L5:
        ArrayList<Long> r0 = mBeautyTime;
        monitor-enter(r0);
        mBeautyTime.add(Long.valueOf(r3));     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public static void putCaptureType(int r0) {
        mCaptureType = r0;
    }

    public static String toURLEncoded(String r4) {
        if (r4 != null) goto L5;
    L11:
        return "";
    L5:
        if (r4.equals("") == true) goto L11;
        return URLEncoder.encode(new String(r4.getBytes(), "UTF-8"), "UTF-8");
    L9:
        e = move-exception;
        YMFLog.error(null, "[Encoder ]", "toURLEncoded exception:" + e.toString());
        goto L11
    }
}
