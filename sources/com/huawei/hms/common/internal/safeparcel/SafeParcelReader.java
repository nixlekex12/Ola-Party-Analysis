package com.huawei.hms.common.internal.safeparcel;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.util.SparseLongArray;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SafeParcelReader {
    private static final int BIT16_MARK = 65535;
    private static final int FIELD_ID_CHECKER = 20293;
    private static final int MAX_ARRAY_LENGTH = 1024;
    private static final int NEGATIVE_MARK = -65536;
    private static final int OFFSET16 = 16;

    public static class ParseException extends RuntimeException {
        public ParseException(String r3, Parcel r4) {
            StringBuffer r0 = new StringBuffer(String.valueOf(r3).length() + 41);
            r0.append(r3);
            r0.append(" Parcel: pos=");
            r0.append(r4.dataPosition());
            r0.append(" size=");
            r0.append(r4.dataSize());
            super(r0.toString());
        }
    }

    private SafeParcelReader() {
    }

    public static BigDecimal createBigDecimal(Parcel r3, int r4) {
        int r5 = readSize(r3, r4);
        int r0 = r3.dataPosition();
        if (r5 != 0) goto L6;
        return null;
    L6:
        ensureDataPositionValid(r3, r5, r0);
        byte[] r1 = r3.createByteArray();
        int r2 = r3.readInt();
        r3.setDataPosition(r5 + r0);
        return new BigDecimal(new BigInteger(r1), r2);
    }

    public static BigDecimal[] createBigDecimalArray(Parcel r7, int r8) {
        int r9 = readSize(r7, r8);
        int r0 = r7.dataPosition();
        int r1 = 0;
        if (r9 == 0) goto L5;
        ensureDataPositionValid(r7, r9, r0);
        int r2 = r7.readInt();
        ensureArrayLengthValid(r7, r2);
        BigDecimal[] r3 = new BigDecimal[r2];
    L7:
        if (r1 >= r2) goto L9;
        r3[r1] = new BigDecimal(new BigInteger(r7.createByteArray()), r7.readInt());
        r1 = r1 + 1;
        goto L7
    L9:
        r7.setDataPosition(r0 + r9);
        return r3;
    L5:
        return new BigDecimal[0];
    }

    public static BigInteger createBigInteger(Parcel r2, int r3) {
        int r4 = readSize(r2, r3);
        int r0 = r2.dataPosition();
        if (r4 != 0) goto L6;
        return null;
    L6:
        ensureDataPositionValid(r2, r4, r0);
        byte[] r1 = r2.createByteArray();
        r2.setDataPosition(r4 + r0);
        return new BigInteger(r1);
    }

    public static BigInteger[] createBigIntegerArray(Parcel r6, int r7) {
        int r8 = readSize(r6, r7);
        int r0 = r6.dataPosition();
        int r1 = 0;
        if (r8 == 0) goto L5;
        ensureDataPositionValid(r6, r8, r0);
        int r2 = r6.readInt();
        ensureArrayLengthValid(r6, r2);
        BigInteger[] r3 = new BigInteger[r2];
    L7:
        if (r1 >= r2) goto L9;
        r3[r1] = new BigInteger(r6.createByteArray());
        r1 = r1 + 1;
        goto L7
    L9:
        r6.setDataPosition(r0 + r8);
        return r3;
    L5:
        return new BigInteger[0];
    }

    public static boolean[] createBooleanArray(Parcel r2, int r3) {
        int r4 = readSize(r2, r3);
        int r0 = r2.dataPosition();
        if (r4 == 0) goto L5;
        ensureDataPositionValid(r2, r4, r0);
        boolean[] r1 = r2.createBooleanArray();
        r2.setDataPosition(r4 + r0);
        return r1;
    L5:
        return new boolean[0];
    }

    public static ArrayList<Boolean> createBooleanList(Parcel r6, int r7) {
        int r8 = readSize(r6, r7);
        int r0 = r6.dataPosition();
        if (r8 != 0) goto L6;
        return null;
    L6:
        ensureDataPositionValid(r6, r8, r0);
        ArrayList<Boolean> r1 = new ArrayList();
        int r2 = r6.readInt();
        ensureArrayLengthValid(r6, r2);
        int r4 = 0;
    L7:
        if (r4 >= r2) goto L13;
        if (r6.readInt() == 0) goto L11;
        boolean r5 = true;
    L12:
        r1.add(Boolean.valueOf(r5));
        r4 = r4 + 1;
        goto L7
    L11:
        r5 = false;
        goto L12
    L13:
        r6.setDataPosition(r0 + r8);
        return r1;
    }

    public static Bundle createBundle(Parcel r2, int r3) {
        int r4 = readSize(r2, r3);
        int r0 = r2.dataPosition();
        if (r4 != 0) goto L6;
        return null;
    L6:
        ensureDataPositionValid(r2, r4, r0);
        Bundle r1 = r2.readBundle();
        r2.setDataPosition(r4 + r0);
        return r1;
    }

    public static byte[] createByteArray(Parcel r2, int r3) {
        int r4 = readSize(r2, r3);
        int r0 = r2.dataPosition();
        if (r4 == 0) goto L5;
        ensureDataPositionValid(r2, r4, r0);
        byte[] r1 = r2.createByteArray();
        r2.setDataPosition(r4 + r0);
        return r1;
    L5:
        return new byte[0];
    }

    public static byte[][] createByteArrayArray(Parcel r5, int r6) {
        int r7 = readSize(r5, r6);
        int r0 = r5.dataPosition();
        if (r7 != 0) goto L6;
        return null;
    L6:
        ensureDataPositionValid(r5, r7, r0);
        int r1 = r5.readInt();
        ensureArrayLengthValid(r5, r1);
        byte[][] r2 = new byte[r1][];
        int r3 = 0;
    L7:
        if (r3 >= r1) goto L9;
        r2[r3] = r5.createByteArray();
        r3 = r3 + 1;
        goto L7
    L9:
        r5.setDataPosition(r0 + r7);
        return r2;
    }

    public static SparseArray<byte[]> createByteArraySparseArray(Parcel r6, int r7) {
        int r8 = readSize(r6, r7);
        int r0 = r6.dataPosition();
        if (r8 != 0) goto L6;
        return null;
    L6:
        ensureDataPositionValid(r6, r8, r0);
        int r1 = r6.readInt();
        ensureArrayLengthValid(r6, r1);
        SparseArray<byte[]> r2 = new SparseArray(r1);
        int r3 = 0;
    L7:
        if (r3 >= r1) goto L9;
        r2.append(r6.readInt(), r6.createByteArray());
        r3 = r3 + 1;
        goto L7
    L9:
        r6.setDataPosition(r0 + r8);
        return r2;
    }

    public static char[] createCharArray(Parcel r2, int r3) {
        int r4 = readSize(r2, r3);
        int r0 = r2.dataPosition();
        if (r4 == 0) goto L5;
        ensureDataPositionValid(r2, r4, r0);
        char[] r1 = r2.createCharArray();
        r2.setDataPosition(r4 + r0);
        return r1;
    L5:
        return new char[0];
    }

    public static double[] createDoubleArray(Parcel r2, int r3) {
        int r4 = readSize(r2, r3);
        int r0 = r2.dataPosition();
        if (r4 == 0) goto L5;
        ensureDataPositionValid(r2, r4, r0);
        double[] r1 = r2.createDoubleArray();
        r2.setDataPosition(r4 + r0);
        return r1;
    L5:
        return new double[0];
    }

    public static ArrayList<Double> createDoubleList(Parcel r6, int r7) {
        int r8 = readSize(r6, r7);
        int r0 = r6.dataPosition();
        if (r8 != 0) goto L6;
        return null;
    L6:
        ensureDataPositionValid(r6, r8, r0);
        ArrayList<Double> r1 = new ArrayList();
        int r2 = r6.readInt();
        ensureArrayLengthValid(r6, r2);
        int r3 = 0;
    L7:
        if (r3 >= r2) goto L9;
        r1.add(Double.valueOf(r6.readDouble()));
        r3 = r3 + 1;
        goto L7
    L9:
        r6.setDataPosition(r0 + r8);
        return r1;
    }

    public static SparseArray<Double> createDoubleSparseArray(Parcel r7, int r8) {
        int r9 = readSize(r7, r8);
        int r0 = r7.dataPosition();
        if (r9 != 0) goto L6;
        return null;
    L6:
        ensureDataPositionValid(r7, r9, r0);
        SparseArray<Double> r1 = new SparseArray();
        int r2 = r7.readInt();
        ensureArrayLengthValid(r7, r2);
        int r3 = 0;
    L7:
        if (r3 >= r2) goto L9;
        r1.append(r7.readInt(), Double.valueOf(r7.readDouble()));
        r3 = r3 + 1;
        goto L7
    L9:
        r7.setDataPosition(r0 + r9);
        return r1;
    }

    public static float[] createFloatArray(Parcel r2, int r3) {
        int r4 = readSize(r2, r3);
        int r0 = r2.dataPosition();
        if (r4 == 0) goto L5;
        ensureDataPositionValid(r2, r4, r0);
        float[] r1 = r2.createFloatArray();
        r2.setDataPosition(r4 + r0);
        return r1;
    L5:
        return new float[0];
    }

    public static ArrayList<Float> createFloatList(Parcel r5, int r6) {
        int r7 = readSize(r5, r6);
        int r0 = r5.dataPosition();
        if (r7 != 0) goto L6;
        return null;
    L6:
        ensureDataPositionValid(r5, r7, r0);
        ArrayList<Float> r1 = new ArrayList();
        int r2 = r5.readInt();
        ensureArrayLengthValid(r5, r2);
        int r3 = 0;
    L7:
        if (r3 >= r2) goto L9;
        r1.add(Float.valueOf(r5.readFloat()));
        r3 = r3 + 1;
        goto L7
    L9:
        r5.setDataPosition(r0 + r7);
        return r1;
    }

    public static SparseArray<Float> createFloatSparseArray(Parcel r6, int r7) {
        int r8 = readSize(r6, r7);
        int r0 = r6.dataPosition();
        if (r8 != 0) goto L6;
        return null;
    L6:
        ensureDataPositionValid(r6, r8, r0);
        SparseArray<Float> r1 = new SparseArray();
        int r2 = r6.readInt();
        ensureArrayLengthValid(r6, r2);
        int r3 = 0;
    L7:
        if (r3 >= r2) goto L9;
        r1.append(r6.readInt(), Float.valueOf(r6.readFloat()));
        r3 = r3 + 1;
        goto L7
    L9:
        r6.setDataPosition(r0 + r8);
        return r1;
    }

    public static IBinder[] createIBinderArray(Parcel r2, int r3) {
        int r4 = readSize(r2, r3);
        int r0 = r2.dataPosition();
        if (r4 == 0) goto L5;
        ensureDataPositionValid(r2, r4, r0);
        IBinder[] r1 = r2.createBinderArray();
        r2.setDataPosition(r4 + r0);
        return r1;
    L5:
        return new IBinder[0];
    }

    public static ArrayList<IBinder> createIBinderList(Parcel r2, int r3) {
        int r4 = readSize(r2, r3);
        int r0 = r2.dataPosition();
        if (r4 != 0) goto L6;
        return null;
    L6:
        ensureDataPositionValid(r2, r4, r0);
        ArrayList<IBinder> r1 = r2.createBinderArrayList();
        r2.setDataPosition(r4 + r0);
        return r1;
    }

    public static SparseArray<IBinder> createIBinderSparseArray(Parcel r6, int r7) {
        int r8 = readSize(r6, r7);
        int r0 = r6.dataPosition();
        if (r8 != 0) goto L6;
        return null;
    L6:
        ensureDataPositionValid(r6, r8, r0);
        int r1 = r6.readInt();
        ensureArrayLengthValid(r6, r1);
        SparseArray<IBinder> r2 = new SparseArray(r1);
        int r3 = 0;
    L7:
        if (r3 >= r1) goto L9;
        r2.append(r6.readInt(), r6.readStrongBinder());
        r3 = r3 + 1;
        goto L7
    L9:
        r6.setDataPosition(r0 + r8);
        return r2;
    }

    public static int[] createIntArray(Parcel r2, int r3) {
        int r4 = readSize(r2, r3);
        int r0 = r2.dataPosition();
        if (r4 == 0) goto L5;
        ensureDataPositionValid(r2, r4, r0);
        int[] r1 = r2.createIntArray();
        r2.setDataPosition(r4 + r0);
        return r1;
    L5:
        return new int[0];
    }

    public static ArrayList<Integer> createIntegerList(Parcel r5, int r6) {
        int r7 = readSize(r5, r6);
        int r0 = r5.dataPosition();
        if (r7 != 0) goto L6;
        return null;
    L6:
        ensureDataPositionValid(r5, r7, r0);
        ArrayList<Integer> r1 = new ArrayList();
        int r2 = r5.readInt();
        ensureArrayLengthValid(r5, r2);
        int r3 = 0;
    L7:
        if (r3 >= r2) goto L9;
        r1.add(Integer.valueOf(r5.readInt()));
        r3 = r3 + 1;
        goto L7
    L9:
        r5.setDataPosition(r0 + r7);
        return r1;
    }

    public static long[] createLongArray(Parcel r2, int r3) {
        int r4 = readSize(r2, r3);
        int r0 = r2.dataPosition();
        if (r4 == 0) goto L5;
        ensureDataPositionValid(r2, r4, r0);
        long[] r1 = r2.createLongArray();
        r2.setDataPosition(r4 + r0);
        return r1;
    L5:
        return new long[0];
    }

    public static ArrayList<Long> createLongList(Parcel r6, int r7) {
        int r8 = readSize(r6, r7);
        int r0 = r6.dataPosition();
        if (r8 != 0) goto L6;
        return null;
    L6:
        ensureDataPositionValid(r6, r8, r0);
        ArrayList<Long> r1 = new ArrayList();
        int r2 = r6.readInt();
        ensureArrayLengthValid(r6, r2);
        int r3 = 0;
    L7:
        if (r3 >= r2) goto L9;
        r1.add(Long.valueOf(r6.readLong()));
        r3 = r3 + 1;
        goto L7
    L9:
        r6.setDataPosition(r0 + r8);
        return r1;
    }

    public static Parcel createParcel(Parcel r2, int r3) {
        int r4 = readSize(r2, r3);
        int r0 = r2.dataPosition();
        if (r4 != 0) goto L6;
        return null;
    L6:
        ensureDataPositionValid(r2, r4, r0);
        Parcel r1 = Parcel.obtain();
        r1.appendFrom(r2, r0, r4);
        r2.setDataPosition(r4 + r0);
        return r1;
    }

    public static Parcel[] createParcelArray(Parcel r7, int r8) {
        int r9 = readSize(r7, r8);
        int r0 = r7.dataPosition();
        int r1 = 0;
        if (r9 == 0) goto L5;
        ensureDataPositionValid(r7, r9, r0);
        int r2 = r7.readInt();
        ensureArrayLengthValid(r7, r2);
        Parcel[] r3 = new Parcel[r2];
    L7:
        if (r1 >= r2) goto L13;
        int r4 = r7.readInt();
        if (r4 != 0) goto L11;
        r3[r1] = null;
    L12:
        r1 = r1 + 1;
        goto L7
    L11:
        int r5 = r7.dataPosition();
        ensureDataPositionValid(r7, r4, r5);
        Parcel r6 = Parcel.obtain();
        r6.appendFrom(r7, r5, r4);
        r3[r1] = r6;
        r7.setDataPosition(r4 + r5);
        goto L12
    L13:
        r7.setDataPosition(r0 + r9);
        return r3;
    L5:
        return new Parcel[0];
    }

    public static ArrayList<Parcel> createParcelList(Parcel r8, int r9) {
        int r10 = readSize(r8, r9);
        int r0 = r8.dataPosition();
        if (r10 != 0) goto L5;
        return null;
    L5:
        ensureDataPositionValid(r8, r10, r0);
        int r2 = r8.readInt();
        ensureArrayLengthValid(r8, r2);
        ArrayList<Parcel> r3 = new ArrayList();
        int r4 = 0;
    L6:
        if (r4 >= r2) goto L12;
        int r5 = r8.readInt();
        if (r5 != 0) goto L10;
        r3.add(null);
    L11:
        r4 = r4 + 1;
        goto L6
    L10:
        int r6 = r8.dataPosition();
        ensureDataPositionValid(r8, r5, r6);
        Parcel r7 = Parcel.obtain();
        r7.appendFrom(r8, r6, r5);
        r3.add(r7);
        r8.setDataPosition(r5 + r6);
        goto L11
    L12:
        r8.setDataPosition(r0 + r10);
        return r3;
    }

    public static SparseArray<Parcel> createParcelSparseArray(Parcel r9, int r10) {
        int r11 = readSize(r9, r10);
        int r0 = r9.dataPosition();
        if (r11 != 0) goto L5;
        return null;
    L5:
        ensureDataPositionValid(r9, r11, r0);
        int r2 = r9.readInt();
        ensureArrayLengthValid(r9, r2);
        SparseArray<Parcel> r3 = new SparseArray();
        int r4 = 0;
    L6:
        if (r4 >= r2) goto L12;
        int r5 = r9.readInt();
        int r6 = r9.readInt();
        if (r6 != 0) goto L10;
        r3.append(r5, null);
    L11:
        r4 = r4 + 1;
        goto L6
    L10:
        int r7 = r9.dataPosition();
        ensureDataPositionValid(r9, r6, r7);
        Parcel r8 = Parcel.obtain();
        r8.appendFrom(r9, r7, r6);
        r3.append(r5, r8);
        r9.setDataPosition(r7 + r6);
        goto L11
    L12:
        r9.setDataPosition(r0 + r11);
        return r3;
    }

    public static <P extends Parcelable> P createParcelable(Parcel r1, int r2, Parcelable.Creator<P> r3) {
        int r4 = readSize(r1, r2);
        int r0 = r1.dataPosition();
        if (r4 != 0) goto L6;
        return null;
    L6:
        ensureDataPositionValid(r1, r4, r0);
        P r5 = r3.createFromParcel(r1);
        r1.setDataPosition(r4 + r0);
        return r5;
    }

    public static SparseBooleanArray createSparseBooleanArray(Parcel r2, int r3) {
        int r4 = readSize(r2, r3);
        int r0 = r2.dataPosition();
        if (r4 != 0) goto L6;
        return null;
    L6:
        ensureDataPositionValid(r2, r4, r0);
        SparseBooleanArray r1 = r2.readSparseBooleanArray();
        r2.setDataPosition(r4 + r0);
        return r1;
    }

    public static SparseIntArray createSparseIntArray(Parcel r6, int r7) {
        int r8 = readSize(r6, r7);
        int r0 = r6.dataPosition();
        if (r8 != 0) goto L6;
        return null;
    L6:
        ensureDataPositionValid(r6, r8, r0);
        SparseIntArray r1 = new SparseIntArray();
        int r2 = r6.readInt();
        ensureArrayLengthValid(r6, r2);
        int r3 = 0;
    L7:
        if (r3 >= r2) goto L9;
        r1.append(r6.readInt(), r6.readInt());
        r3 = r3 + 1;
        goto L7
    L9:
        r6.setDataPosition(r0 + r8);
        return r1;
    }

    public static SparseLongArray createSparseLongArray(Parcel r7, int r8) {
        int r9 = readSize(r7, r8);
        int r0 = r7.dataPosition();
        if (r9 != 0) goto L6;
        return null;
    L6:
        ensureDataPositionValid(r7, r9, r0);
        SparseLongArray r1 = new SparseLongArray();
        int r2 = r7.readInt();
        ensureArrayLengthValid(r7, r2);
        int r3 = 0;
    L7:
        if (r3 >= r2) goto L9;
        r1.append(r7.readInt(), r7.readLong());
        r3 = r3 + 1;
        goto L7
    L9:
        r7.setDataPosition(r0 + r9);
        return r1;
    }

    public static String createString(Parcel r2, int r3) {
        int r4 = readSize(r2, r3);
        int r0 = r2.dataPosition();
        if (r4 != 0) goto L6;
        return null;
    L6:
        ensureDataPositionValid(r2, r4, r0);
        String r1 = r2.readString();
        r2.setDataPosition(r4 + r0);
        return r1;
    }

    public static String[] createStringArray(Parcel r2, int r3) {
        int r4 = readSize(r2, r3);
        int r0 = r2.dataPosition();
        if (r4 == 0) goto L5;
        ensureDataPositionValid(r2, r4, r0);
        String[] r1 = r2.createStringArray();
        r2.setDataPosition(r4 + r0);
        return r1;
    L5:
        return new String[0];
    }

    public static ArrayList<String> createStringList(Parcel r2, int r3) {
        int r4 = readSize(r2, r3);
        int r0 = r2.dataPosition();
        if (r4 != 0) goto L6;
        return null;
    L6:
        ensureDataPositionValid(r2, r4, r0);
        ArrayList<String> r1 = r2.createStringArrayList();
        r2.setDataPosition(r4 + r0);
        return r1;
    }

    public static SparseArray<String> createStringSparseArray(Parcel r6, int r7) {
        int r8 = readSize(r6, r7);
        int r0 = r6.dataPosition();
        if (r8 != 0) goto L6;
        return null;
    L6:
        ensureDataPositionValid(r6, r8, r0);
        SparseArray<String> r1 = new SparseArray();
        int r2 = r6.readInt();
        ensureArrayLengthValid(r6, r2);
        int r3 = 0;
    L7:
        if (r3 >= r2) goto L9;
        r1.append(r6.readInt(), r6.readString());
        r3 = r3 + 1;
        goto L7
    L9:
        r6.setDataPosition(r0 + r8);
        return r1;
    }

    public static <C> C[] createTypedArray(Parcel r1, int r2, Parcelable.Creator<C> r3) {
        int r4 = readSize(r1, r2);
        int r0 = r1.dataPosition();
        if (r4 == 0) goto L5;
        ensureDataPositionValid(r1, r4, r0);
        C[] r5 = (C[]) r1.createTypedArray(r3);
        r1.setDataPosition(r4 + r0);
        return r5;
    L5:
        return r3.newArray(0);
    }

    public static <C> ArrayList<C> createTypedList(Parcel r1, int r2, Parcelable.Creator<C> r3) {
        int r4 = readSize(r1, r2);
        int r0 = r1.dataPosition();
        if (r4 != 0) goto L6;
        return null;
    L6:
        ensureDataPositionValid(r1, r4, r0);
        ArrayList<C> r5 = r1.createTypedArrayList(r3);
        r1.setDataPosition(r4 + r0);
        return r5;
    }

    public static <C> SparseArray<C> createTypedSparseArray(Parcel r7, int r8, Parcelable.Creator<C> r9) {
        int r10 = readSize(r7, r8);
        int r0 = r7.dataPosition();
        if (r10 != 0) goto L5;
        return null;
    L5:
        ensureDataPositionValid(r7, r10, r0);
        int r2 = r7.readInt();
        ensureArrayLengthValid(r7, r2);
        SparseArray<C> r3 = new SparseArray();
        int r4 = 0;
    L6:
        if (r4 >= r2) goto L12;
        int r5 = r7.readInt();
        if (r7.readInt() == 0) goto L10;
        C r6 = r9.createFromParcel(r7);
    L11:
        r3.append(r5, r6);
        r4 = r4 + 1;
        goto L6
    L10:
        r6 = null;
        goto L11
    L12:
        r7.setDataPosition(r0 + r10);
        return r3;
    }

    private static void ensureArrayLengthValid(Parcel r1, int r2) {
        if (r2 > 1024) goto L6;
        return;
    L6:
        throw new ParseException("arraySize cannot be beyond 65535", r1);
    }

    public static void ensureAtEnd(Parcel r3, int r4) {
        if (r3.dataPosition() != r4) goto L6;
        return;
    L6:
        throw new ParseException("Overread allowed size end=" + r4, r3);
    }

    private static void ensureDataPositionValid(Parcel r0, int r1, int r2) {
        if (r1 < 0) goto L7;
        if (isOutOfIntBoundary(r1, r2) == true) goto L7;
        return;
    L7:
        throw new ParseException("dataPosition cannot be beyond integer scope", r0);
    }

    public static int getFieldId(int r1) {
        return r1 & BIT16_MARK;
    }

    private static boolean isOutOfIntBoundary(int r3, int r4) {
        long r0 = ((long) r3) + ((long) r4);
        if (r0 <= 2147483647L) goto L5;
    L8:
        return true;
    L5:
        if (r0 < (-2147483648L)) goto L8;
        return false;
    }

    public static boolean readBoolean(Parcel r1, int r2) {
        sizeChecker(r1, r2, 4);
        if (r1.readInt() == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static Boolean readBooleanObject(Parcel r2, int r3) {
        int r0 = readSize(r2, r3);
        if (r0 == 0) goto L5;
        sizeChecker(r2, r3, r0, 4);
        if (r2.readInt() == 0) goto L9;
        boolean r4 = true;
    L11:
        return Boolean.valueOf(r4);
    L9:
        r4 = false;
        goto L11
    L5:
        return Boolean.FALSE;
    }

    public static byte readByte(Parcel r1, int r2) {
        sizeChecker(r1, r2, 4);
        return (byte) r1.readInt();
    }

    public static char readChar(Parcel r1, int r2) {
        sizeChecker(r1, r2, 4);
        return (char) r1.readInt();
    }

    public static double readDouble(Parcel r1, int r2) {
        sizeChecker(r1, r2, 8);
        return r1.readDouble();
    }

    public static Double readDoubleObject(Parcel r2, int r3) {
        int r0 = readSize(r2, r3);
        if (r0 != 0) goto L6;
        return null;
    L6:
        sizeChecker(r2, r3, r0, 8);
        return Double.valueOf(r2.readDouble());
    }

    public static float readFloat(Parcel r1, int r2) {
        sizeChecker(r1, r2, 4);
        return r1.readFloat();
    }

    public static Float readFloatObject(Parcel r2, int r3) {
        int r0 = readSize(r2, r3);
        if (r0 != 0) goto L6;
        return null;
    L6:
        sizeChecker(r2, r3, r0, 4);
        return Float.valueOf(r2.readFloat());
    }

    public static int readHeader(Parcel r0) {
        return r0.readInt();
    }

    public static IBinder readIBinder(Parcel r2, int r3) {
        int r4 = readSize(r2, r3);
        int r0 = r2.dataPosition();
        if (r4 != 0) goto L6;
        return null;
    L6:
        ensureDataPositionValid(r2, r4, r0);
        IBinder r1 = r2.readStrongBinder();
        r2.setDataPosition(r4 + r0);
        return r1;
    }

    public static int readInt(Parcel r1, int r2) {
        sizeChecker(r1, r2, 4);
        return r1.readInt();
    }

    public static Integer readIntegerObject(Parcel r2, int r3) {
        int r0 = readSize(r2, r3);
        if (r0 != 0) goto L6;
        return null;
    L6:
        sizeChecker(r2, r3, r0, 4);
        return Integer.valueOf(r2.readInt());
    }

    public static void readList(Parcel r1, int r2, List r3, ClassLoader r4) {
        int r5 = readSize(r1, r2);
        int r0 = r1.dataPosition();
        if (r5 == 0) goto L6;
        ensureDataPositionValid(r1, r5, r0);
        r1.readList(r3, r4);
        r1.setDataPosition(r5 + r0);
        return;
    }

    public static long readLong(Parcel r1, int r2) {
        sizeChecker(r1, r2, 8);
        return r1.readLong();
    }

    public static Long readLongObject(Parcel r2, int r3) {
        int r0 = readSize(r2, r3);
        if (r0 != 0) goto L6;
        return null;
    L6:
        sizeChecker(r2, r3, r0, 8);
        return Long.valueOf(r2.readLong());
    }

    public static short readShort(Parcel r1, int r2) {
        sizeChecker(r1, r2, 4);
        return (short) r1.readInt();
    }

    public static int readSize(Parcel r2, int r3) {
        if ((r3 & NEGATIVE_MARK) == NEGATIVE_MARK) goto L6;
        return (r3 >> 16) & BIT16_MARK;
    L6:
        return r2.readInt();
    }

    private static void sizeChecker(Parcel r4, int r5, int r6) {
        int r7 = readSize(r4, r5);
        if (r7 != r6) goto L5;
        return;
    L5:
        String r0 = Integer.toHexString(r7);
        StringBuilder r2 = new StringBuilder(r0.length() + 46);
        r2.append("Expected size ");
        r2.append(r6);
        r2.append(" got ");
        r2.append(r7);
        r2.append(" (0x");
        r2.append(r0);
        r2.append(")");
        throw new ParseException(r2.toString(), r4);
    }

    private static void sizeChecker(Parcel r3, int r4, int r5, int r6) {
        if (r5 != r6) goto L4;
        return;
    L4:
        String r7 = Integer.toHexString(r5);
        StringBuilder r1 = new StringBuilder(r7.length() + 46);
        r1.append("Expected size ");
        r1.append(r6);
        r1.append(" got ");
        r1.append(r5);
        r1.append(" (0x");
        r1.append(r7);
        r1.append(")");
        throw new ParseException(r1.toString(), r3);
    }

    public static void skipUnknownField(Parcel r1, int r2) {
        int r3 = readSize(r1, r2);
        int r0 = r1.dataPosition();
        ensureDataPositionValid(r1, r3, r0);
        r1.setDataPosition(r3 + r0);
    }

    public static int validateObjectHeader(Parcel r5) {
        int r0 = readHeader(r5);
        int r1 = readSize(r5, r0);
        int r2 = r5.dataPosition();
        if (getFieldId(r0) == FIELD_ID_CHECKER) goto L9;
        String r3 = "Expected object header. Got 0x";
        String r4 = Integer.toHexString(r0);
        if (r4.length() == 0) goto L8;
        r3 = "Expected object header. Got 0x".concat(r4);
    L8:
        throw new ParseException(r3, r5);
    L9:
        int r6 = r1 + r2;
        if (r6 < r2) goto L15;
        if (r6 > r5.dataSize()) goto L15;
        return r6;
    L15:
        throw new ParseException("invalid start=" + r2 + " end=" + r6, r5);
    }
}
