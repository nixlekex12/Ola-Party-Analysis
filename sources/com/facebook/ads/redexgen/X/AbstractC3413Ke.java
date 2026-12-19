package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ke, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3413Ke {
    public static byte[] A00;
    public static String[] A01;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 7 out of bounds for length 7
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static Kd A00() throws ClassNotFoundException, NoSuchMethodException, NoSuchFieldException, InvocationTargetException, IllegalAccessException {
        Class<?> r5 = Class.forName(A03(8, 26, 93));
        String r0 = A03(66, 21, 92);
        Object r3 = r5.getMethod(r0, new Class[0]).invoke(null, new Object[0]);
        Field r1 = r5.getDeclaredField(A03(87, 11, 69));
        r1.setAccessible(true);
        Map r2 = (Map) r1.get(r3);
        if (r2 == null) goto L5;
        Iterator r6 = r2.values().iterator();
    L8:
        if (r6.hasNext() == false) goto L16;
        Object r7 = r6.next();
        Field r4 = r7.getClass().getDeclaredField(A03(0, 8, 87));
        r4.setAccessible(true);
        Activity r8 = (Activity) r4.get(r7);
        if (r8.isTaskRoot() == false) goto L8;
        if (r8.getIntent().getCategories().contains(A03(34, 32, 84)) == false) goto L8;
        return Kd.A06;
    L16:
        return Kd.A09;
    L5:
        return Kd.A0B;
    }

    public static String A03(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        int r3 = r7[r8] ^ r6;
        if (A01[4].charAt(13) == '3') goto L9;
        A01[2] = "lr9od7US3THgayVRC3YximplGEeGYREs";
        r7[r8] = (byte) (r3 ^ 10);
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A04() {
        A00 = new byte[]{60, 62, 41, 52, 43, 52, 41, 36, 54, 57, 51, 37, 56, 62, 51, 121, 54, 39, 39, 121, 22, 52, 35, 62, 33, 62, 35, 46, 3, Utf8.REPLACEMENT_BYTE, 37, 50, 54, 51, Utf8.REPLACEMENT_BYTE, 48, 58, 44, 49, 55, 58, 112, 55, 48, 42, 59, 48, 42, 112, 61, Utf8.REPLACEMENT_BYTE, 42, 59, 57, 49, 44, 39, 112, 18, 31, 11, 16, 29, 22, 27, 12, 53, 35, 36, 36, 51, 56, 34, 23, 53, 34, Utf8.REPLACEMENT_BYTE, 32, Utf8.REPLACEMENT_BYTE, 34, 47, 2, 62, 36, 51, 55, 50, 34, 14, 44, 59, 38, 57, 38, 59, 38, 42, 60};
    }

    static {
        A01 = new String[]{"4Hyw1ld0", "fEzx6YE0SeCvem7jc58qc1uowK5CeHyF", "mKjUZIiYyhCBAWVMkGfhIPNFhY8yjY7b", "XoO13E9Z", "T5DEyuoaMCuUHewoghibS1K19XR2WHTa", "iIUB3596vuf", "PRfLmBQ8OOom6oFwc8jxiiNxNKuVVsiK", "TWoMGSFYHQz"};
        A04();
    }

    public static Kd A01(Context r2) {
        if (Build.VERSION.SDK_INT < 21) goto L7;
        return A02(r2);
    L7:
        return A00();
    L9:
        return Kd.A04;
    }

    public static Kd A02(Context r5) {
        if (r5 == null) goto L4;
        ActivityManager mgr = (ActivityManager) r5.getSystemService(A03(0, 8, 87));
        if (mgr == null) goto L8;
        List<ActivityManager.AppTask> tasks = mgr.getAppTasks();
        if (tasks.isEmpty() == true) goto L12;
        Iterator<ActivityManager.AppTask> r6 = tasks.iterator();
    L15:
        if (r6.hasNext() == false) goto L32;
        ActivityManager.RecentTaskInfo taskInfo = r6.next().getTaskInfo();
        if (taskInfo == null) goto L15;
        if (taskInfo.baseIntent == null) goto L15;
        Set<String> r3 = taskInfo.baseIntent.getCategories();
        if (A01[4].charAt(13) == '3') goto L30;
        String[] r2 = A01;
        r2[7] = "rbRaEFWiZz7";
        r2[5] = "WgbgXmtUXm5";
        if (r3 == null) goto L15;
        if (taskInfo.baseIntent.getCategories().contains(A03(34, 32, 84)) == false) goto L15;
        return Kd.A05;
    L30:
        throw new RuntimeException();
    L32:
        return Kd.A08;
    L12:
        return Kd.A0A;
    L8:
        return Kd.A07;
    L4:
        return Kd.A0C;
    }
}
