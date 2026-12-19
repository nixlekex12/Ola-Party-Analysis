package com.google.android.gms.common.internal.safeparcel;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.util.SparseLongArray;
import androidx.annotation.NonNull;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class SafeParcelReader {

    public static class ParseException extends RuntimeException {
        public ParseException(@NonNull String r3, @NonNull Parcel r4) {
            super(r3 + " Parcel: pos=" + r4.dataPosition() + " size=" + r4.dataSize());
        }
    }

    private SafeParcelReader() {
    }

    @NonNull
    public static BigDecimal createBigDecimal(@NonNull Parcel r3, int r4) {
        int r5 = readSize(r3, r4);
        int r0 = r3.dataPosition();
        if (r5 != 0) goto L6;
        return null;
    L6:
        byte[] r1 = r3.createByteArray();
        int r2 = r3.readInt();
        r3.setDataPosition(r0 + r5);
        return new BigDecimal(new BigInteger(r1), r2);
    }

    @NonNull
    public static BigDecimal[] createBigDecimalArray(@NonNull Parcel r8, int r9) {
        int r10 = readSize(r8, r9);
        int r0 = r8.dataPosition();
        if (r10 != 0) goto L6;
        return null;
    L6:
        int r1 = r8.readInt();
        BigDecimal[] r2 = new BigDecimal[r1];
        int r3 = 0;
    L7:
        if (r3 >= r1) goto L9;
        byte[] r4 = r8.createByteArray();
        int r5 = r8.readInt();
        r2[r3] = new BigDecimal(new BigInteger(r4), r5);
        r3 = r3 + 1;
        goto L7
    L9:
        r8.setDataPosition(r0 + r10);
        return r2;
    }

    @NonNull
    public static BigInteger createBigInteger(@NonNull Parcel r2, int r3) {
        int r4 = readSize(r2, r3);
        int r0 = r2.dataPosition();
        if (r4 != 0) goto L6;
        return null;
    L6:
        byte[] r1 = r2.createByteArray();
        r2.setDataPosition(r0 + r4);
        return new BigInteger(r1);
    }

    @NonNull
    public static BigInteger[] createBigIntegerArray(@NonNull Parcel r6, int r7) {
        int r8 = readSize(r6, r7);
        int r0 = r6.dataPosition();
        if (r8 != 0) goto L6;
        return null;
    L6:
        int r1 = r6.readInt();
        BigInteger[] r2 = new BigInteger[r1];
        int r3 = 0;
    L7:
        if (r3 >= r1) goto L9;
        r2[r3] = new BigInteger(r6.createByteArray());
        r3 = r3 + 1;
        goto L7
    L9:
        r6.setDataPosition(r0 + r8);
        return r2;
    }

    @NonNull
    public static boolean[] createBooleanArray(@NonNull Parcel r2, int r3) {
        int r4 = readSize(r2, r3);
        int r0 = r2.dataPosition();
        if (r4 != 0) goto L6;
        return null;
    L6:
        boolean[] r1 = r2.createBooleanArray();
        r2.setDataPosition(r0 + r4);
        return r1;
    }

    @NonNull
    public static ArrayList<Boolean> createBooleanList(@NonNull Parcel r6, int r7) {
        int r8 = readSize(r6, r7);
        int r0 = r6.dataPosition();
        if (r8 != 0) goto L6;
        return null;
    L6:
        ArrayList<Boolean> r1 = new ArrayList();
        int r2 = r6.readInt();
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

    @NonNull
    public static Bundle createBundle(@NonNull Parcel r2, int r3) {
        int r4 = readSize(r2, r3);
        int r0 = r2.dataPosition();
        if (r4 != 0) goto L6;
        return null;
    L6:
        Bundle r1 = r2.readBundle();
        r2.setDataPosition(r0 + r4);
        return r1;
    }

    @NonNull
    public static byte[] createByteArray(@NonNull Parcel r2, int r3) {
        int r4 = readSize(r2, r3);
        int r0 = r2.dataPosition();
        if (r4 != 0) goto L6;
        return null;
    L6:
        byte[] r1 = r2.createByteArray();
        r2.setDataPosition(r0 + r4);
        return r1;
    }

    @NonNull
    public static byte[][] createByteArrayArray(@NonNull Parcel r5, int r6) {
        int r7 = readSize(r5, r6);
        int r0 = r5.dataPosition();
        if (r7 != 0) goto L6;
        return null;
    L6:
        int r1 = r5.readInt();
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

    @NonNull
    public static SparseArray<byte[]> createByteArraySparseArray(@NonNull Parcel r6, int r7) {
        int r8 = readSize(r6, r7);
        int r0 = r6.dataPosition();
        if (r8 != 0) goto L6;
        return null;
    L6:
        int r1 = r6.readInt();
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

    @NonNull
    public static char[] createCharArray(@NonNull Parcel r2, int r3) {
        int r4 = readSize(r2, r3);
        int r0 = r2.dataPosition();
        if (r4 != 0) goto L6;
        return null;
    L6:
        char[] r1 = r2.createCharArray();
        r2.setDataPosition(r0 + r4);
        return r1;
    }

    @NonNull
    public static double[] createDoubleArray(@NonNull Parcel r2, int r3) {
        int r4 = readSize(r2, r3);
        int r0 = r2.dataPosition();
        if (r4 != 0) goto L6;
        return null;
    L6:
        double[] r1 = r2.createDoubleArray();
        r2.setDataPosition(r0 + r4);
        return r1;
    }

    @NonNull
    public static ArrayList<Double> createDoubleList(@NonNull Parcel r6, int r7) {
        int r8 = readSize(r6, r7);
        int r0 = r6.dataPosition();
        if (r8 != 0) goto L6;
        return null;
    L6:
        ArrayList<Double> r1 = new ArrayList();
        int r2 = r6.readInt();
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

    @NonNull
    public static SparseArray<Double> createDoubleSparseArray(@NonNull Parcel r7, int r8) {
        int r9 = readSize(r7, r8);
        int r0 = r7.dataPosition();
        if (r9 != 0) goto L6;
        return null;
    L6:
        SparseArray<Double> r1 = new SparseArray();
        int r2 = r7.readInt();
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

    @NonNull
    public static float[] createFloatArray(@NonNull Parcel r2, int r3) {
        int r4 = readSize(r2, r3);
        int r0 = r2.dataPosition();
        if (r4 != 0) goto L6;
        return null;
    L6:
        float[] r1 = r2.createFloatArray();
        r2.setDataPosition(r0 + r4);
        return r1;
    }

    @NonNull
    public static ArrayList<Float> createFloatList(@NonNull Parcel r5, int r6) {
        int r7 = readSize(r5, r6);
        int r0 = r5.dataPosition();
        if (r7 != 0) goto L6;
        return null;
    L6:
        ArrayList<Float> r1 = new ArrayList();
        int r2 = r5.readInt();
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

    @NonNull
    public static SparseArray<Float> createFloatSparseArray(@NonNull Parcel r6, int r7) {
        int r8 = readSize(r6, r7);
        int r0 = r6.dataPosition();
        if (r8 != 0) goto L6;
        return null;
    L6:
        SparseArray<Float> r1 = new SparseArray();
        int r2 = r6.readInt();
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

    @NonNull
    public static IBinder[] createIBinderArray(@NonNull Parcel r2, int r3) {
        int r4 = readSize(r2, r3);
        int r0 = r2.dataPosition();
        if (r4 != 0) goto L6;
        return null;
    L6:
        IBinder[] r1 = r2.createBinderArray();
        r2.setDataPosition(r0 + r4);
        return r1;
    }

    @NonNull
    public static ArrayList<IBinder> createIBinderList(@NonNull Parcel r2, int r3) {
        int r4 = readSize(r2, r3);
        int r0 = r2.dataPosition();
        if (r4 != 0) goto L6;
        return null;
    L6:
        ArrayList<IBinder> r1 = r2.createBinderArrayList();
        r2.setDataPosition(r0 + r4);
        return r1;
    }

    @NonNull
    public static SparseArray<IBinder> createIBinderSparseArray(@NonNull Parcel r6, int r7) {
        int r8 = readSize(r6, r7);
        int r0 = r6.dataPosition();
        if (r8 != 0) goto L6;
        return null;
    L6:
        int r1 = r6.readInt();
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

    @NonNull
    public static int[] createIntArray(@NonNull Parcel r2, int r3) {
        int r4 = readSize(r2, r3);
        int r0 = r2.dataPosition();
        if (r4 != 0) goto L6;
        return null;
    L6:
        int[] r1 = r2.createIntArray();
        r2.setDataPosition(r0 + r4);
        return r1;
    }

    @NonNull
    public static ArrayList<Integer> createIntegerList(@NonNull Parcel r5, int r6) {
        int r7 = readSize(r5, r6);
        int r0 = r5.dataPosition();
        if (r7 != 0) goto L6;
        return null;
    L6:
        ArrayList<Integer> r1 = new ArrayList();
        int r2 = r5.readInt();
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

    @NonNull
    public static long[] createLongArray(@NonNull Parcel r2, int r3) {
        int r4 = readSize(r2, r3);
        int r0 = r2.dataPosition();
        if (r4 != 0) goto L6;
        return null;
    L6:
        long[] r1 = r2.createLongArray();
        r2.setDataPosition(r0 + r4);
        return r1;
    }

    @NonNull
    public static ArrayList<Long> createLongList(@NonNull Parcel r6, int r7) {
        int r8 = readSize(r6, r7);
        int r0 = r6.dataPosition();
        if (r8 != 0) goto L6;
        return null;
    L6:
        ArrayList<Long> r1 = new ArrayList();
        int r2 = r6.readInt();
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

    @NonNull
    public static Parcel createParcel(@NonNull Parcel r2, int r3) {
        int r4 = readSize(r2, r3);
        int r0 = r2.dataPosition();
        if (r4 != 0) goto L6;
        return null;
    L6:
        Parcel r1 = Parcel.obtain();
        r1.appendFrom(r2, r0, r4);
        r2.setDataPosition(r0 + r4);
        return r1;
    }

    @NonNull
    public static Parcel[] createParcelArray(@NonNull Parcel r8, int r9) {
        int r10 = readSize(r8, r9);
        int r0 = r8.dataPosition();
        if (r10 != 0) goto L5;
        return null;
    L5:
        int r2 = r8.readInt();
        Parcel[] r3 = new Parcel[r2];
        int r4 = 0;
    L6:
        if (r4 >= r2) goto L12;
        int r5 = r8.readInt();
        if (r5 == 0) goto L10;
        int r6 = r8.dataPosition();
        Parcel r7 = Parcel.obtain();
        r7.appendFrom(r8, r6, r5);
        r3[r4] = r7;
        r8.setDataPosition(r6 + r5);
    L11:
        r4 = r4 + 1;
        goto L6
    L10:
        r3[r4] = null;
        goto L11
    L12:
        r8.setDataPosition(r0 + r10);
        return r3;
    }

    @NonNull
    public static ArrayList<Parcel> createParcelList(@NonNull Parcel r8, int r9) {
        int r10 = readSize(r8, r9);
        int r0 = r8.dataPosition();
        if (r10 != 0) goto L5;
        return null;
    L5:
        int r2 = r8.readInt();
        ArrayList<Parcel> r3 = new ArrayList();
        int r4 = 0;
    L6:
        if (r4 >= r2) goto L12;
        int r5 = r8.readInt();
        if (r5 == 0) goto L10;
        int r6 = r8.dataPosition();
        Parcel r7 = Parcel.obtain();
        r7.appendFrom(r8, r6, r5);
        r3.add(r7);
        r8.setDataPosition(r6 + r5);
    L11:
        r4 = r4 + 1;
        goto L6
    L10:
        r3.add(null);
        goto L11
    L12:
        r8.setDataPosition(r0 + r10);
        return r3;
    }

    @NonNull
    public static SparseArray<Parcel> createParcelSparseArray(@NonNull Parcel r9, int r10) {
        int r11 = readSize(r9, r10);
        int r0 = r9.dataPosition();
        if (r11 != 0) goto L5;
        return null;
    L5:
        int r2 = r9.readInt();
        SparseArray<Parcel> r3 = new SparseArray();
        int r4 = 0;
    L6:
        if (r4 >= r2) goto L12;
        int r5 = r9.readInt();
        int r6 = r9.readInt();
        if (r6 == 0) goto L10;
        int r7 = r9.dataPosition();
        Parcel r8 = Parcel.obtain();
        r8.appendFrom(r9, r7, r6);
        r3.append(r5, r8);
        r9.setDataPosition(r7 + r6);
    L11:
        r4 = r4 + 1;
        goto L6
    L10:
        r3.append(r5, null);
        goto L11
    L12:
        r9.setDataPosition(r0 + r11);
        return r3;
    }

    @NonNull
    public static <T extends Parcelable> T createParcelable(@NonNull Parcel r1, int r2, @NonNull Parcelable.Creator<T> r3) {
        int r4 = readSize(r1, r2);
        int r0 = r1.dataPosition();
        if (r4 != 0) goto L6;
        return null;
    L6:
        T r5 = r3.createFromParcel(r1);
        r1.setDataPosition(r0 + r4);
        return r5;
    }

    @NonNull
    public static SparseBooleanArray createSparseBooleanArray(@NonNull Parcel r2, int r3) {
        int r4 = readSize(r2, r3);
        int r0 = r2.dataPosition();
        if (r4 != 0) goto L6;
        return null;
    L6:
        SparseBooleanArray r1 = r2.readSparseBooleanArray();
        r2.setDataPosition(r0 + r4);
        return r1;
    }

    @NonNull
    public static SparseIntArray createSparseIntArray(@NonNull Parcel r6, int r7) {
        int r8 = readSize(r6, r7);
        int r0 = r6.dataPosition();
        if (r8 != 0) goto L6;
        return null;
    L6:
        SparseIntArray r1 = new SparseIntArray();
        int r2 = r6.readInt();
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

    @NonNull
    public static SparseLongArray createSparseLongArray(@NonNull Parcel r7, int r8) {
        int r9 = readSize(r7, r8);
        int r0 = r7.dataPosition();
        if (r9 != 0) goto L6;
        return null;
    L6:
        SparseLongArray r1 = new SparseLongArray();
        int r2 = r7.readInt();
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

    @NonNull
    public static String createString(@NonNull Parcel r2, int r3) {
        int r4 = readSize(r2, r3);
        int r0 = r2.dataPosition();
        if (r4 != 0) goto L6;
        return null;
    L6:
        String r1 = r2.readString();
        r2.setDataPosition(r0 + r4);
        return r1;
    }

    @NonNull
    public static String[] createStringArray(@NonNull Parcel r2, int r3) {
        int r4 = readSize(r2, r3);
        int r0 = r2.dataPosition();
        if (r4 != 0) goto L6;
        return null;
    L6:
        String[] r1 = r2.createStringArray();
        r2.setDataPosition(r0 + r4);
        return r1;
    }

    @NonNull
    public static ArrayList<String> createStringList(@NonNull Parcel r2, int r3) {
        int r4 = readSize(r2, r3);
        int r0 = r2.dataPosition();
        if (r4 != 0) goto L6;
        return null;
    L6:
        ArrayList<String> r1 = r2.createStringArrayList();
        r2.setDataPosition(r0 + r4);
        return r1;
    }

    @NonNull
    public static SparseArray<String> createStringSparseArray(@NonNull Parcel r6, int r7) {
        int r8 = readSize(r6, r7);
        int r0 = r6.dataPosition();
        if (r8 != 0) goto L6;
        return null;
    L6:
        SparseArray<String> r1 = new SparseArray();
        int r2 = r6.readInt();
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

    @NonNull
    public static <T> T[] createTypedArray(@NonNull Parcel r1, int r2, @NonNull Parcelable.Creator<T> r3) {
        int r4 = readSize(r1, r2);
        int r0 = r1.dataPosition();
        if (r4 != 0) goto L6;
        return null;
    L6:
        T[] r5 = (T[]) r1.createTypedArray(r3);
        r1.setDataPosition(r0 + r4);
        return r5;
    }

    @NonNull
    public static <T> ArrayList<T> createTypedList(@NonNull Parcel r1, int r2, @NonNull Parcelable.Creator<T> r3) {
        int r4 = readSize(r1, r2);
        int r0 = r1.dataPosition();
        if (r4 != 0) goto L6;
        return null;
    L6:
        ArrayList<T> r5 = r1.createTypedArrayList(r3);
        r1.setDataPosition(r0 + r4);
        return r5;
    }

    @NonNull
    public static <T> SparseArray<T> createTypedSparseArray(@NonNull Parcel r7, int r8, @NonNull Parcelable.Creator<T> r9) {
        int r10 = readSize(r7, r8);
        int r0 = r7.dataPosition();
        if (r10 != 0) goto L5;
        return null;
    L5:
        int r2 = r7.readInt();
        SparseArray<T> r3 = new SparseArray();
        int r4 = 0;
    L6:
        if (r4 >= r2) goto L12;
        int r5 = r7.readInt();
        if (r7.readInt() == 0) goto L10;
        T r6 = r9.createFromParcel(r7);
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

    public static void ensureAtEnd(@NonNull Parcel r3, int r4) {
        if (r3.dataPosition() != r4) goto L6;
        return;
    L6:
        throw new ParseException("Overread allowed size end=" + r4, r3);
    }

    public static int getFieldId(int r0) {
        return (char) r0;
    }

    public static boolean readBoolean(@NonNull Parcel r1, int r2) {
        zzb(r1, r2, 4);
        if (r1.readInt() == 0) goto L6;
        return true;
    L6:
        return false;
    }

    @NonNull
    public static Boolean readBooleanObject(@NonNull Parcel r2, int r3) {
        int r0 = readSize(r2, r3);
        if (r0 != 0) goto L6;
        return null;
    L6:
        zza(r2, r3, r0, 4);
        if (r2.readInt() == 0) goto L9;
        boolean r4 = true;
    L11:
        return Boolean.valueOf(r4);
    L9:
        r4 = false;
        goto L11
    }

    public static byte readByte(@NonNull Parcel r1, int r2) {
        zzb(r1, r2, 4);
        return (byte) r1.readInt();
    }

    public static char readChar(@NonNull Parcel r1, int r2) {
        zzb(r1, r2, 4);
        return (char) r1.readInt();
    }

    public static double readDouble(@NonNull Parcel r1, int r2) {
        zzb(r1, r2, 8);
        return r1.readDouble();
    }

    @NonNull
    public static Double readDoubleObject(@NonNull Parcel r2, int r3) {
        int r0 = readSize(r2, r3);
        if (r0 != 0) goto L6;
        return null;
    L6:
        zza(r2, r3, r0, 8);
        return Double.valueOf(r2.readDouble());
    }

    public static float readFloat(@NonNull Parcel r1, int r2) {
        zzb(r1, r2, 4);
        return r1.readFloat();
    }

    @NonNull
    public static Float readFloatObject(@NonNull Parcel r2, int r3) {
        int r0 = readSize(r2, r3);
        if (r0 != 0) goto L6;
        return null;
    L6:
        zza(r2, r3, r0, 4);
        return Float.valueOf(r2.readFloat());
    }

    public static int readHeader(@NonNull Parcel r0) {
        return r0.readInt();
    }

    @NonNull
    public static IBinder readIBinder(@NonNull Parcel r2, int r3) {
        int r4 = readSize(r2, r3);
        int r0 = r2.dataPosition();
        if (r4 != 0) goto L6;
        return null;
    L6:
        IBinder r1 = r2.readStrongBinder();
        r2.setDataPosition(r0 + r4);
        return r1;
    }

    public static int readInt(@NonNull Parcel r1, int r2) {
        zzb(r1, r2, 4);
        return r1.readInt();
    }

    @NonNull
    public static Integer readIntegerObject(@NonNull Parcel r2, int r3) {
        int r0 = readSize(r2, r3);
        if (r0 != 0) goto L6;
        return null;
    L6:
        zza(r2, r3, r0, 4);
        return Integer.valueOf(r2.readInt());
    }

    public static void readList(@NonNull Parcel r1, int r2, @NonNull List r3, @NonNull ClassLoader r4) {
        int r5 = readSize(r1, r2);
        int r0 = r1.dataPosition();
        if (r5 != 0) goto L5;
        return;
    L5:
        r1.readList(r3, r4);
        r1.setDataPosition(r0 + r5);
    }

    public static long readLong(@NonNull Parcel r1, int r2) {
        zzb(r1, r2, 8);
        return r1.readLong();
    }

    @NonNull
    public static Long readLongObject(@NonNull Parcel r2, int r3) {
        int r0 = readSize(r2, r3);
        if (r0 != 0) goto L6;
        return null;
    L6:
        zza(r2, r3, r0, 8);
        return Long.valueOf(r2.readLong());
    }

    @NonNull
    public static PendingIntent readPendingIntent(@NonNull Parcel r2, int r3) {
        int r4 = readSize(r2, r3);
        int r0 = r2.dataPosition();
        if (r4 != 0) goto L6;
        return null;
    L6:
        PendingIntent r1 = PendingIntent.readPendingIntentOrNullFromParcel(r2);
        r2.setDataPosition(r0 + r4);
        return r1;
    }

    public static short readShort(@NonNull Parcel r1, int r2) {
        zzb(r1, r2, 4);
        return (short) r1.readInt();
    }

    public static int readSize(@NonNull Parcel r2, int r3) {
        if ((r3 & (-65536)) == (-65536)) goto L7;
        return (char) (r3 >> 16);
    L7:
        return r2.readInt();
    }

    public static void skipUnknownField(@NonNull Parcel r1, int r2) {
        int r3 = readSize(r1, r2);
        r1.setDataPosition(r1.dataPosition() + r3);
    }

    public static int validateObjectHeader(@NonNull Parcel r5) {
        int r0 = readHeader(r5);
        int r1 = readSize(r5, r0);
        int r2 = getFieldId(r0);
        int r3 = r5.dataPosition();
        if (r2 != 20293) goto L12;
        int r4 = r1 + r3;
        if (r4 < r3) goto L10;
        if (r4 > r5.dataSize()) goto L10;
        return r4;
    L10:
        throw new ParseException("Size read is invalid start=" + r3 + " end=" + r4, r5);
    L12:
        throw new ParseException("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(r0))), r5);
    }

    private static void zza(Parcel r3, int r4, int r5, int r6) {
        if (r5 != r6) goto L5;
        return;
    L5:
        throw new ParseException("Expected size " + r6 + " got " + r5 + " (0x" + Integer.toHexString(r5) + ")", r3);
    }

    private static void zzb(Parcel r4, int r5, int r6) {
        int r7 = readSize(r4, r5);
        if (r7 != r6) goto L6;
        return;
    L6:
        throw new ParseException("Expected size " + r6 + " got " + r7 + " (0x" + Integer.toHexString(r7) + ")", r4);
    }
}
