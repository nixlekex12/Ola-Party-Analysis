package com.ycloud.gpuimagefilter.utils;

import android.graphics.Point;
import android.graphics.RectF;
import com.orangefilter.OrangeFilter;
import com.ycloud.svplayer.TimeRange;
import com.ycloud.ymrmodel.YYMediaSample;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    static class a extends com.google.gson.reflect.a<List<String>> {
        a() {
        }
    }

    /* JADX INFO: renamed from: com.ycloud.gpuimagefilter.utils.b$b, reason: collision with other inner class name */
    static class C0712b extends com.google.gson.reflect.a<List<RectF>> {
        C0712b() {
        }
    }

    public static RectF a(LinkedHashMap<Integer, RectF> r3, int r4) {
        RectF r0 = null;
        if (r3 != null) goto L5;
        return null;
    L5:
        Iterator<Map.Entry<Integer, RectF>> r5 = r3.entrySet().iterator();
    L7:
        if (r5.hasNext() == false) goto L11;
        Map.Entry<Integer, RectF> r1 = r5.next();
        if (r4 < r1.getKey().intValue()) goto L11;
        r0 = r1.getValue();
    L11:
        return r0;
    }

    public static int b(LinkedHashMap<Integer, RectF> r2, int r3) {
        int r0 = -1;
        if (r2 != null) goto L5;
        return -1;
    L5:
        Iterator<Map.Entry<Integer, RectF>> r4 = r2.entrySet().iterator();
    L7:
        if (r4.hasNext() == false) goto L11;
        if (r3 < r4.next().getKey().intValue()) goto L11;
        r0 = r0 + 1;
    L11:
        return r0;
    }

    public static int c(long r1) {
        return (int) (r1 >> 32);
    }

    public static int d(LinkedHashMap<String, TimeRange> r5, long r6) {
        if (r5 == null) goto L10;
        int r0 = 0;
        Iterator<Map.Entry<String, TimeRange>> r7 = r5.entrySet().iterator();
    L5:
        if (r7.hasNext() == false) goto L14;
        Map.Entry<String, TimeRange> r1 = r7.next();
        if (r6 <= r1.getValue().mEndDts) goto L8;
        r6 = r6 - r1.getValue().mEndDts;
        r0 = r0 + 1;
        goto L5
    L8:
        return r0;
    L14:
        return -1;
    L10:
        return -1;
    }

    public static int e(long r2) {
        return (int) (r2 & (-1));
    }

    public static long f(int r2, int r3) {
        return r2 | (((long) r3) << 32);
    }

    public static ArrayList<RectF> g(String r2) {
        com.google.gson.h r3 = new com.google.gson.n().a(r2).e().q("cliprects");
        if (r3 != null) goto L7;
        return null;
    L7:
        return (ArrayList) new com.google.gson.e().m(r3.toString(), new C0712b().getType());
    }

    public static Point h(String r3) {
        com.google.gson.m r4 = new com.google.gson.n().a(r3).e();
        if (r4.p("outWidth") != null) goto L5;
        return null;
    L5:
        if (r4.p("outHeight") != null) goto L8;
        return null;
    L8:
        return new Point(r4.p("outWidth").c(), r4.p("outHeight").c());
    }

    public static ArrayList<String> i(String r2) {
        com.google.gson.h r3 = new com.google.gson.n().a(r2).e().q("videos");
        if (r3 != null) goto L7;
        return null;
    L7:
        return (ArrayList) new com.google.gson.e().m(r3.toString(), new a().getType());
    }

    public static LinkedHashMap<String, TimeRange> j(LinkedHashMap<String, TimeRange> r7) {
        if (r7 == null) goto L8;
        LinkedHashMap<String, TimeRange> r0 = new LinkedHashMap();
        long r1 = 0;
        Iterator<Map.Entry<String, TimeRange>> r8 = r7.entrySet().iterator();
    L5:
        if (r8.hasNext() == false) goto L7;
        Map.Entry<String, TimeRange> r3 = r8.next();
        TimeRange r4 = new TimeRange();
        r4.mStartDts = r3.getValue().mStartDts + r1;
        r4.mEndDts = r3.getValue().mEndDts + r1;
        r0.put(r3.getKey(), r4);
        r1 = r1 + r3.getValue().mEndDts;
        goto L5
    L7:
        return r0;
    L8:
        return null;
    }

    public static OrangeFilter.OF_Texture[] k(YYMediaSample r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        OrangeFilter.OF_Texture r2 = new OrangeFilter.OF_Texture();
        OrangeFilter.OF_Texture[] r0 = {r2};
        r2.format = 6408;
        r2.width = r3.mWidth;
        r2.height = r3.mHeight;
        r2.target = 3553;
        r2.textureID = r3.mTextureId;
        return r0;
    }

    public static OrangeFilter.OF_Texture[] l(int[] r8, YYMediaSample r9) {
        if (r9 != null) goto L5;
        return null;
    L5:
        OrangeFilter.OF_Texture[] r0 = new OrangeFilter.OF_Texture[r8.length + 1];
        int r1 = r8.length;
        int r2 = 0;
        int r3 = 0;
    L7:
        if (r2 >= r1) goto L10;
        int r6 = r8[r2];
        OrangeFilter.OF_Texture r7 = new OrangeFilter.OF_Texture();
        r0[r3] = r7;
        r7.format = 6408;
        r7.width = r9.mWidth;
        r7.height = r9.mHeight;
        r7.target = 3553;
        r7.textureID = r6;
        r3 = r3 + 1;
        r2 = r2 + 1;
        goto L7
    L10:
        if (r9.mTextureId == (-1)) goto L12;
        OrangeFilter.OF_Texture r10 = new OrangeFilter.OF_Texture();
        r0[r3] = r10;
        r10.format = 6408;
        r10.width = r9.mWidth;
        r10.height = r9.mHeight;
        r10.target = 3553;
        r10.textureID = r9.mTextureId;
    L12:
        return r0;
    }

    public static OrangeFilter.OF_Texture[] m(int r3, int r4, int r5) {
        OrangeFilter.OF_Texture r1 = new OrangeFilter.OF_Texture();
        OrangeFilter.OF_Texture[] r0 = {r1};
        r1.format = 6408;
        r1.width = r3;
        r1.height = r4;
        r1.target = 3553;
        r1.textureID = r5;
        return r0;
    }
}
