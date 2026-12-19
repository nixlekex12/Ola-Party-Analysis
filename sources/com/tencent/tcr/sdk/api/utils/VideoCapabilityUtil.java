package com.tencent.tcr.sdk.api.utils;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.util.Pair;
import android.util.Range;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.tencent.tcr.sdk.hide.g;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class VideoCapabilityUtil {
    private static g<Integer> sIntersectHeightRange;
    private static g<Integer> sIntersectWidthRange;

    public VideoCapabilityUtil() {
    }

    @NonNull
    @RequiresApi
    private static Pair<Range<Integer>, Range<Integer>> getIntersectSupportedRange() {
        MediaCodecInfo[] r0 = new MediaCodecList(0).getCodecInfos();
        int r2 = r0.length;
        Range<Integer> r3 = null;
        Range<Integer> r4 = null;
        int r5 = 0;
    L3:
        if (r5 >= r2) goto L22;
        MediaCodecInfo r6 = r0[r5];
        if (r6.isEncoder() == true) goto L20;
        String[] r7 = r6.getSupportedTypes();
        int r8 = r7.length;
        int r9 = 0;
    L8:
        if (r9 >= r8) goto L20;
        String r10 = r7[r9];
        if (r10.equals("video/hevc") == false) goto L12;
    L13:
        MediaCodecInfo.CodecCapabilities r11 = r6.getCapabilitiesForType(r10);
        Range<Integer> r12 = r11.getVideoCapabilities().getSupportedWidths();
        Range<Integer> r13 = r11.getVideoCapabilities().getSupportedHeights();
        if (r3 == null) goto L18;
        if (r4 == null) goto L18;
        r3 = r3.intersect(r12);
        r4 = r4.intersect(r13);
    L19:
        r9 = r9 + 1;
    L18:
        r4 = r13;
        r3 = r12;
        goto L19
    L12:
        if (r10.equals("video/avc") == false) goto L19;
    L20:
        r5 = r5 + 1;
        goto L3
    L22:
        return new Pair(r3, r4);
    }

    public static Pair<Integer, Integer> getRecommendedResolution(int r5, int r6) {
        Integer r1 = Integer.valueOf(TJ.FLAG_FORCESSE3);
        g<Integer> r0 = new g(r1, 1920);
        g<Integer> r3 = new g(r1, 1920);
        if (sIntersectWidthRange != null) goto L5;
    L6:
        Pair<Range<Integer>, Range<Integer>> r2 = getIntersectSupportedRange();
        Object r4 = r2.first;
        if (r4 == null) goto L10;
        r0 = new g((Integer) ((Range) r4).getLower(), (Integer) ((Range) r2.first).getUpper());
    L10:
        sIntersectWidthRange = r0;
        Object r7 = r2.second;
        if (r7 == null) goto L14;
        r3 = new g((Integer) ((Range) r7).getLower(), (Integer) ((Range) r2.second).getUpper());
    L14:
        sIntersectHeightRange = r3;
    L16:
        return getRecommendedResolution(sIntersectWidthRange, sIntersectHeightRange, r5, r6);
    L5:
        if (sIntersectHeightRange != null) goto L16;
        goto L6
    }

    @Nullable
    private static Pair<Integer, Integer> getRecommendedResolution(@NonNull g<Integer> r4, @NonNull g<Integer> r5, int r6, int r7) {
        float r8 = (float) ((((double) r7) * 1.0d) / ((double) r6));
        int r9 = ((Integer) r4.a(Integer.valueOf(r6))).intValue();
        int r0 = (int) (r9 * r8);
        if (r5.b(Integer.valueOf(r0)) == true) goto L9;
        r0 = ((Integer) r5.a(Integer.valueOf(r0))).intValue();
        r9 = (int) (r0 / r8);
        if (r4.b(Integer.valueOf(r9)) == true) goto L9;
        return null;
    L9:
        return new Pair(Integer.valueOf(r9), Integer.valueOf(r0));
    }
}
