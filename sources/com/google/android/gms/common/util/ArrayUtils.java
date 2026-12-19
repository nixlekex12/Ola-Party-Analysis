package com.google.android.gms.common.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public final class ArrayUtils {
    private ArrayUtils() {
    }

    @NonNull
    @KeepForSdk
    public static <T> T[] concat(@NonNull T[]... r6) {
        if (r6.length == 0) goto L14;
        int r0 = 0;
        int r2 = 0;
    L6:
        if (r0 >= r6.length) goto L8;
        r2 = r2 + r6[r0].length;
        r0 = r0 + 1;
        goto L6
    L8:
        T[] r1 = (T[]) Arrays.copyOf(r6[0], r2);
        int r3 = r6[0].length;
        int r4 = 1;
    L10:
        if (r4 >= r6.length) goto L12;
        T[] r5 = r6[r4];
        int r7 = r5.length;
        System.arraycopy(r5, 0, r1, r3, r7);
        r3 = r3 + r7;
        r4 = r4 + 1;
        goto L10
    L12:
        return r1;
    L14:
        return (T[]) ((Object[]) Array.newInstance(r6.getClass(), 0));
    }

    @NonNull
    @KeepForSdk
    public static byte[] concatByteArrays(@NonNull byte[]... r6) {
        if (r6.length == 0) goto L14;
        int r0 = 0;
        int r2 = 0;
    L6:
        if (r0 >= r6.length) goto L8;
        r2 = r2 + r6[r0].length;
        r0 = r0 + 1;
        goto L6
    L8:
        byte[] r1 = Arrays.copyOf(r6[0], r2);
        int r3 = r6[0].length;
        int r4 = 1;
    L10:
        if (r4 >= r6.length) goto L12;
        byte[] r5 = r6[r4];
        int r7 = r5.length;
        System.arraycopy(r5, 0, r1, r3, r7);
        r3 = r3 + r7;
        r4 = r4 + 1;
        goto L10
    L12:
        return r1;
    L14:
        return new byte[0];
    }

    @KeepForSdk
    public static boolean contains(@Nullable int[] r3, int r4) {
        if (r3 == null) goto L12;
        int r1 = 0;
    L6:
        if (r1 >= r3.length) goto L12;
        if (r3[r1] == r4) goto L9;
        r1 = r1 + 1;
        goto L6
    L9:
        return true;
    L12:
        return false;
    }

    @KeepForSdk
    public static <T> boolean contains(@NonNull T[] r4, @Nullable T r5) {
        if (r4 == null) goto L5;
        int r1 = r4.length;
    L6:
        int r2 = 0;
    L7:
        if (r2 >= r1) goto L14;
        if (Objects.equal(r4[r2], r5) == true) goto L10;
        r2 = r2 + 1;
        goto L7
    L10:
        if (r2 < 0) goto L14;
        return true;
    L14:
        return false;
    L5:
        r1 = 0;
        goto L6
    }

    @NonNull
    @KeepForSdk
    public static <T> ArrayList<T> newArrayList() {
        return new ArrayList();
    }

    @Nullable
    @KeepForSdk
    public static <T> T[] removeAll(@NonNull T[] r8, @NonNull T... r9) {
        if (r8 != null) goto L5;
        return null;
    L5:
        if (r9 == null) goto L33;
        int r1 = r9.length;
        if (r1 == 0) goto L33;
        Class<?> r2 = r9.getClass();
        int r3 = r8.length;
        T[] r4 = (T[]) ((Object[]) Array.newInstance(r2.getComponentType(), r3));
        int r5 = 0;
        if (r1 != 1) goto L17;
        int r6 = 0;
        int r7 = 0;
    L12:
        if (r6 >= r3) goto L24;
        T r10 = r8[r6];
        if (Objects.equal(r9[0], r10) == true) goto L16;
        r4[r7] = r10;
        r7 = r7 + 1;
    L16:
        r6 = r6 + 1;
    L24:
        if (r4 != null) goto L27;
        return null;
    L27:
        if (r7 != r4.length) goto L31;
        return r4;
    L31:
        return (T[]) Arrays.copyOf(r4, r7);
    L17:
        int r11 = 0;
    L18:
        if (r5 >= r3) goto L23;
        T r12 = r8[r5];
        if (contains(r9, r12) == true) goto L22;
        r4[r11] = r12;
        r11 = r11 + 1;
    L22:
        r5 = r5 + 1;
        goto L18
    L23:
        r7 = r11;
    L33:
        return (T[]) Arrays.copyOf(r8, r8.length);
    }

    @NonNull
    @KeepForSdk
    public static <T> ArrayList<T> toArrayList(@NonNull T[] r4) {
        int r0 = r4.length;
        ArrayList<T> r1 = new ArrayList(r0);
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        r1.add(r4[r2]);
        r2 = r2 + 1;
        goto L3
    L5:
        return r1;
    }

    @NonNull
    @KeepForSdk
    public static int[] toPrimitiveArray(@Nullable Collection<Integer> r4) {
        int r0 = 0;
        if (r4 == null) goto L13;
        if (r4.isEmpty() == true) goto L13;
        int[] r1 = new int[r4.size()];
        Iterator<Integer> r5 = r4.iterator();
    L9:
        if (r5.hasNext() == false) goto L11;
        r1[r0] = r5.next().intValue();
        r0 = r0 + 1;
        goto L9
    L11:
        return r1;
    L13:
        return new int[0];
    }

    @Nullable
    @KeepForSdk
    public static Integer[] toWrapperArray(@Nullable int[] r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        int r0 = r4.length;
        Integer[] r1 = new Integer[r0];
        int r2 = 0;
    L6:
        if (r2 >= r0) goto L8;
        r1[r2] = Integer.valueOf(r4[r2]);
        r2 = r2 + 1;
        goto L6
    L8:
        return r1;
    }

    @KeepForSdk
    public static void writeArray(@NonNull StringBuilder r4, @NonNull double[] r5) {
        int r0 = r5.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L7;
        if (r1 == 0) goto L6;
        r4.append(",");
    L6:
        r4.append(r5[r1]);
        r1 = r1 + 1;
        goto L3
    }

    @KeepForSdk
    public static void writeArray(@NonNull StringBuilder r3, @NonNull float[] r4) {
        int r0 = r4.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L7;
        if (r1 == 0) goto L6;
        r3.append(",");
    L6:
        r3.append(r4[r1]);
        r1 = r1 + 1;
        goto L3
    }

    @KeepForSdk
    public static void writeArray(@NonNull StringBuilder r3, @NonNull int[] r4) {
        int r0 = r4.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L7;
        if (r1 == 0) goto L6;
        r3.append(",");
    L6:
        r3.append(r4[r1]);
        r1 = r1 + 1;
        goto L3
    }

    @KeepForSdk
    public static void writeArray(@NonNull StringBuilder r4, @NonNull long[] r5) {
        int r0 = r5.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L7;
        if (r1 == 0) goto L6;
        r4.append(",");
    L6:
        r4.append(r5[r1]);
        r1 = r1 + 1;
        goto L3
    }

    @KeepForSdk
    public static <T> void writeArray(@NonNull StringBuilder r3, @NonNull T[] r4) {
        int r0 = r4.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L7;
        if (r1 == 0) goto L6;
        r3.append(",");
    L6:
        r3.append(r4[r1]);
        r1 = r1 + 1;
        goto L3
    }

    @KeepForSdk
    public static void writeArray(@NonNull StringBuilder r3, @NonNull boolean[] r4) {
        int r0 = r4.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L7;
        if (r1 == 0) goto L6;
        r3.append(",");
    L6:
        r3.append(r4[r1]);
        r1 = r1 + 1;
        goto L3
    }

    @KeepForSdk
    public static void writeStringArray(@NonNull StringBuilder r4, @NonNull String[] r5) {
        int r0 = r5.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L7;
        if (r1 == 0) goto L6;
        r4.append(",");
    L6:
        r4.append("\"");
        r4.append(r5[r1]);
        r4.append("\"");
        r1 = r1 + 1;
        goto L3
    }
}
