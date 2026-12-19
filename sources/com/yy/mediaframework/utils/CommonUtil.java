package com.yy.mediaframework.utils;

import com.huawei.hms.framework.common.ContainerUtils;
import com.yy.mediaframework.base.VideoEncoderType;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class CommonUtil {

    /* JADX INFO: renamed from: com.yy.mediaframework.utils.CommonUtil$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$yy$mediaframework$base$VideoEncoderType = null;

        static {
            int[] r0 = new int[VideoEncoderType.values().length];
            $SwitchMap$com$yy$mediaframework$base$VideoEncoderType = r0;
            r0[VideoEncoderType.SOFT_ENCODER_X264.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            $SwitchMap$com$yy$mediaframework$base$VideoEncoderType[VideoEncoderType.HARD_ENCODER_H264.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            $SwitchMap$com$yy$mediaframework$base$VideoEncoderType[VideoEncoderType.SOFT_ENCODER_H265.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            $SwitchMap$com$yy$mediaframework$base$VideoEncoderType[VideoEncoderType.HARD_ENCODER_H265.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    public CommonUtil() {
    }

    public static int calcListMax(List<Integer> r2) {
        int r0 = 0;
        if (r2 != null) goto L5;
    L12:
        return r0;
    L5:
        if (r2.size() <= 0) goto L12;
        r0 = r2.get(0).intValue();
        Iterator<Integer> r3 = r2.iterator();
    L8:
        if (r3.hasNext() == false) goto L12;
        int r1 = r3.next().intValue();
        if (r0 > r1) goto L8;
        r0 = r1;
        goto L8
    }

    public static int calcListMean(List<Integer> r3) {
        int r0 = 0;
        if (r3 == null) goto L11;
        if (r3.size() <= 0) goto L11;
        Iterator<Integer> r1 = r3.iterator();
    L8:
        if (r1.hasNext() == false) goto L11;
        r0 = r0 + r1.next().intValue();
    L11:
        return r0 / r3.size();
    }

    public static int calcListMin(List<Integer> r2) {
        int r0 = 0;
        if (r2 != null) goto L5;
    L12:
        return r0;
    L5:
        if (r2.size() <= 0) goto L12;
        r0 = r2.get(0).intValue();
        Iterator<Integer> r3 = r2.iterator();
    L8:
        if (r3.hasNext() == false) goto L12;
        int r1 = r3.next().intValue();
        if (r0 < r1) goto L8;
        r0 = r1;
        goto L8
    }

    public static int calcListSum(List<Integer> r2) {
        int r0 = 0;
        if (r2 != null) goto L5;
    L10:
        return r0;
    L5:
        if (r2.size() <= 0) goto L10;
        Iterator<Integer> r3 = r2.iterator();
    L8:
        if (r3.hasNext() == false) goto L10;
        r0 = r0 + r3.next().intValue();
        goto L8
    }

    public static String getParamsOrderByKey(Map<String, Object> r4) {
        ArrayList r0 = new ArrayList(r4.size());
        r0.addAll(r4.keySet());
        Iterator r1 = r0.iterator();
        String r2 = "";
    L4:
        if (r1.hasNext() == false) goto L10;
        String r3 = (String) r1.next();
        StringBuilder r5 = new StringBuilder();
        r5.append(r2);
        r5.append(ContainerUtils.FIELD_DELIMITER);
        r5.append(r3);
        r5.append(ContainerUtils.KEY_VALUE_DELIMITER);
        if (r4.get(r3) != null) goto L8;
        Object r6 = 0;
    L9:
        r5.append(r6);
        r2 = r5.toString();
        goto L4
    L8:
        r6 = r4.get(r3);
        goto L9
    L10:
        return r2;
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

    public static int wrapperHiidoEncodeId(VideoEncoderType r4) {
        int r5 = AnonymousClass1.$SwitchMap$com$yy$mediaframework$base$VideoEncoderType[r4.ordinal()];
        if (r5 != 1) goto L5;
    L10:
        return 1;
    L5:
        if (r5 == 2) goto L9;
        if (r5 == 3) goto L10;
        if (r5 == 4) goto L12;
        return 0;
    L12:
        return 4;
    L9:
        return 3;
    }
}
