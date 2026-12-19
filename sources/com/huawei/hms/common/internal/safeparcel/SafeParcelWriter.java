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
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SafeParcelWriter {
    private static final int BIT16_MARK = 65535;
    private static final int FIELD_ID_CHECKER = 20293;
    private static final int NEGATIVE_MARK = -65536;
    private static final int OFFSET16 = 16;

    private SafeParcelWriter() {
    }

    public static int beginObjectHeader(Parcel r1) {
        return getStartPosition(r1, FIELD_ID_CHECKER);
    }

    public static void finishObjectHeader(Parcel r0, int r1) {
        handleDataOver(r0, r1);
    }

    private static int getStartPosition(Parcel r1, int r2) {
        r1.writeInt(r2 | NEGATIVE_MARK);
        r1.writeInt(0);
        return r1.dataPosition();
    }

    private static void handleDataOver(Parcel r2, int r3) {
        int r0 = r2.dataPosition();
        r2.setDataPosition(r3 - 4);
        r2.writeInt(r0 - r3);
        r2.setDataPosition(r0);
    }

    private static void setHeader(Parcel r1, int r2, int r3) {
        if (r3 < BIT16_MARK) goto L6;
        r1.writeInt(r2 | NEGATIVE_MARK);
        r1.writeInt(r3);
        return;
    L6:
        r1.writeInt(r2 | (r3 << 16));
    }

    private static <P extends Parcelable> void setSizeOfData(Parcel r2, P r3, int r4) {
        int r0 = r2.dataPosition();
        r2.writeInt(1);
        int r1 = r2.dataPosition();
        r3.writeToParcel(r2, r4);
        int r5 = r2.dataPosition();
        r2.setDataPosition(r0);
        r2.writeInt(r5 - r1);
        r2.setDataPosition(r5);
    }

    public static void writeBigDecimal(Parcel r0, int r1, BigDecimal r2, boolean r3) {
        if (r2 == null) goto L4;
        int r4 = getStartPosition(r0, r1);
        r0.writeByteArray(r2.unscaledValue().toByteArray());
        r0.writeInt(r2.scale());
        handleDataOver(r0, r4);
        return;
    L4:
        if (r3 == false) goto L8;
        setHeader(r0, r1, 0);
        return;
    }

    public static void writeBigDecimalArray(Parcel r2, int r3, BigDecimal[] r4, boolean r5) {
        int r0 = 0;
        if (r4 == null) goto L8;
        int r6 = getStartPosition(r2, r3);
        int r7 = r4.length;
        r2.writeInt(r7);
    L5:
        if (r0 >= r7) goto L7;
        r2.writeByteArray(r4[r0].unscaledValue().toByteArray());
        r2.writeInt(r4[r0].scale());
        r0 = r0 + 1;
        goto L5
    L7:
        handleDataOver(r2, r6);
        return;
    L8:
        if (r5 == false) goto L13;
        setHeader(r2, r3, 0);
        return;
    }

    public static void writeBigInteger(Parcel r0, int r1, BigInteger r2, boolean r3) {
        if (r2 == null) goto L4;
        int r4 = getStartPosition(r0, r1);
        r0.writeByteArray(r2.toByteArray());
        handleDataOver(r0, r4);
        return;
    L4:
        if (r3 == false) goto L8;
        setHeader(r0, r1, 0);
        return;
    }

    public static void writeBigIntegerArray(Parcel r2, int r3, BigInteger[] r4, boolean r5) {
        int r0 = 0;
        if (r4 == null) goto L8;
        int r6 = getStartPosition(r2, r3);
        int r7 = r4.length;
        r2.writeInt(r7);
    L5:
        if (r0 >= r7) goto L7;
        r2.writeByteArray(r4[r0].toByteArray());
        r0 = r0 + 1;
        goto L5
    L7:
        handleDataOver(r2, r6);
        return;
    L8:
        if (r5 == false) goto L13;
        setHeader(r2, r3, 0);
        return;
    }

    public static void writeBoolean(Parcel r1, int r2, boolean r3) {
        setHeader(r1, r2, 4);
        if (r3 == false) goto L5;
        int r4 = 1;
    L6:
        r1.writeInt(r4);
        return;
    L5:
        r4 = 0;
        goto L6
    }

    public static void writeBooleanArray(Parcel r0, int r1, boolean[] r2, boolean r3) {
        if (r2 == null) goto L4;
        int r4 = getStartPosition(r0, r1);
        r0.writeBooleanArray(r2);
        handleDataOver(r0, r4);
        return;
    L4:
        if (r3 == false) goto L8;
        setHeader(r0, r1, 0);
        return;
    }

    public static void writeBooleanList(Parcel r2, int r3, List<Boolean> r4, boolean r5) {
        int r0 = 0;
        if (r4 == null) goto L8;
        int r6 = getStartPosition(r2, r3);
        int r7 = r4.size();
        r2.writeInt(r7);
    L5:
        if (r0 >= r7) goto L7;
        r2.writeInt(r4.get(r0).booleanValue() ? 1 : 0);
        r0 = r0 + 1;
        goto L5
    L7:
        handleDataOver(r2, r6);
        return;
    L8:
        if (r5 == false) goto L13;
        setHeader(r2, r3, 0);
        return;
    }

    public static void writeBooleanObject(Parcel r0, int r1, Boolean r2, boolean r3) {
        if (r2 == null) goto L4;
        setHeader(r0, r1, 4);
        r0.writeInt(r2.booleanValue() ? 1 : 0);
        return;
    L4:
        if (r3 == false) goto L8;
        setHeader(r0, r1, 0);
        return;
    }

    public static void writeBundle(Parcel r0, int r1, Bundle r2, boolean r3) {
        if (r2 == null) goto L4;
        int r4 = getStartPosition(r0, r1);
        r0.writeBundle(r2);
        handleDataOver(r0, r4);
        return;
    L4:
        if (r3 == false) goto L8;
        setHeader(r0, r1, 0);
        return;
    }

    public static void writeByte(Parcel r1, int r2, byte r3) {
        setHeader(r1, r2, 4);
        r1.writeInt(r3);
    }

    public static void writeByteArray(Parcel r0, int r1, byte[] r2, boolean r3) {
        if (r2 == null) goto L4;
        int r4 = getStartPosition(r0, r1);
        r0.writeByteArray(r2);
        handleDataOver(r0, r4);
        return;
    L4:
        if (r3 == false) goto L8;
        setHeader(r0, r1, 0);
        return;
    }

    public static void writeByteArrayArray(Parcel r2, int r3, byte[][] r4, boolean r5) {
        int r0 = 0;
        if (r4 == null) goto L8;
        int r6 = getStartPosition(r2, r3);
        int r7 = r4.length;
        r2.writeInt(r7);
    L5:
        if (r0 >= r7) goto L7;
        r2.writeByteArray(r4[r0]);
        r0 = r0 + 1;
        goto L5
    L7:
        handleDataOver(r2, r6);
        return;
    L8:
        if (r5 == false) goto L13;
        setHeader(r2, r3, 0);
        return;
    }

    public static void writeByteArraySparseArray(Parcel r2, int r3, SparseArray<byte[]> r4, boolean r5) {
        int r0 = 0;
        if (r4 == null) goto L8;
        int r6 = getStartPosition(r2, r3);
        int r7 = r4.size();
        r2.writeInt(r7);
    L5:
        if (r0 >= r7) goto L7;
        r2.writeInt(r4.keyAt(r0));
        r2.writeByteArray(r4.valueAt(r0));
        r0 = r0 + 1;
        goto L5
    L7:
        handleDataOver(r2, r6);
        return;
    L8:
        if (r5 == false) goto L13;
        setHeader(r2, r3, 0);
        return;
    }

    public static void writeChar(Parcel r1, int r2, char r3) {
        setHeader(r1, r2, 4);
        r1.writeInt(r3);
    }

    public static void writeCharArray(Parcel r0, int r1, char[] r2, boolean r3) {
        if (r2 == null) goto L4;
        int r4 = getStartPosition(r0, r1);
        r0.writeCharArray(r2);
        handleDataOver(r0, r4);
        return;
    L4:
        if (r3 == false) goto L8;
        setHeader(r0, r1, 0);
        return;
    }

    public static void writeDouble(Parcel r1, int r2, double r3) {
        setHeader(r1, r2, 8);
        r1.writeDouble(r3);
    }

    public static void writeDoubleArray(Parcel r0, int r1, double[] r2, boolean r3) {
        if (r2 == null) goto L4;
        int r4 = getStartPosition(r0, r1);
        r0.writeDoubleArray(r2);
        handleDataOver(r0, r4);
        return;
    L4:
        if (r3 == false) goto L8;
        setHeader(r0, r1, 0);
        return;
    }

    public static void writeDoubleList(Parcel r3, int r4, List<Double> r5, boolean r6) {
        int r0 = 0;
        if (r5 == null) goto L8;
        int r7 = getStartPosition(r3, r4);
        int r8 = r5.size();
        r3.writeInt(r8);
    L5:
        if (r0 >= r8) goto L7;
        r3.writeDouble(r5.get(r0).doubleValue());
        r0 = r0 + 1;
        goto L5
    L7:
        handleDataOver(r3, r7);
        return;
    L8:
        if (r6 == false) goto L13;
        setHeader(r3, r4, 0);
        return;
    }

    public static void writeDoubleObject(Parcel r0, int r1, Double r2, boolean r3) {
        if (r2 == null) goto L4;
        setHeader(r0, r1, 8);
        r0.writeDouble(r2.doubleValue());
        return;
    L4:
        if (r3 == false) goto L8;
        setHeader(r0, r1, 0);
        return;
    }

    public static void writeDoubleSparseArray(Parcel r3, int r4, SparseArray<Double> r5, boolean r6) {
        int r0 = 0;
        if (r5 == null) goto L8;
        int r7 = getStartPosition(r3, r4);
        int r8 = r5.size();
        r3.writeInt(r8);
    L5:
        if (r0 >= r8) goto L7;
        r3.writeInt(r5.keyAt(r0));
        r3.writeDouble(r5.valueAt(r0).doubleValue());
        r0 = r0 + 1;
        goto L5
    L7:
        handleDataOver(r3, r7);
        return;
    L8:
        if (r6 == false) goto L13;
        setHeader(r3, r4, 0);
        return;
    }

    public static void writeFloat(Parcel r1, int r2, float r3) {
        setHeader(r1, r2, 4);
        r1.writeFloat(r3);
    }

    public static void writeFloatArray(Parcel r0, int r1, float[] r2, boolean r3) {
        if (r2 == null) goto L4;
        int r4 = getStartPosition(r0, r1);
        r0.writeFloatArray(r2);
        handleDataOver(r0, r4);
        return;
    L4:
        if (r3 == false) goto L8;
        setHeader(r0, r1, 0);
        return;
    }

    public static void writeFloatList(Parcel r2, int r3, List<Float> r4, boolean r5) {
        int r0 = 0;
        if (r4 == null) goto L8;
        int r6 = getStartPosition(r2, r3);
        int r7 = r4.size();
        r2.writeInt(r7);
    L5:
        if (r0 >= r7) goto L7;
        r2.writeFloat(r4.get(r0).floatValue());
        r0 = r0 + 1;
        goto L5
    L7:
        handleDataOver(r2, r6);
        return;
    L8:
        if (r5 == false) goto L13;
        setHeader(r2, r3, 0);
        return;
    }

    public static void writeFloatObject(Parcel r0, int r1, Float r2, boolean r3) {
        if (r2 == null) goto L4;
        setHeader(r0, r1, 4);
        r0.writeFloat(r2.floatValue());
        return;
    L4:
        if (r3 == false) goto L8;
        setHeader(r0, r1, 0);
        return;
    }

    public static void writeFloatSparseArray(Parcel r2, int r3, SparseArray<Float> r4, boolean r5) {
        int r0 = 0;
        if (r4 == null) goto L8;
        int r6 = getStartPosition(r2, r3);
        int r7 = r4.size();
        r2.writeInt(r7);
    L5:
        if (r0 >= r7) goto L7;
        r2.writeInt(r4.keyAt(r0));
        r2.writeFloat(r4.valueAt(r0).floatValue());
        r0 = r0 + 1;
        goto L5
    L7:
        handleDataOver(r2, r6);
        return;
    L8:
        if (r5 == false) goto L13;
        setHeader(r2, r3, 0);
        return;
    }

    public static void writeIBinder(Parcel r0, int r1, IBinder r2, boolean r3) {
        if (r2 == null) goto L4;
        int r4 = getStartPosition(r0, r1);
        r0.writeStrongBinder(r2);
        handleDataOver(r0, r4);
        return;
    L4:
        if (r3 == false) goto L8;
        setHeader(r0, r1, 0);
        return;
    }

    public static void writeIBinderArray(Parcel r0, int r1, IBinder[] r2, boolean r3) {
        if (r2 == null) goto L4;
        int r4 = getStartPosition(r0, r1);
        r0.writeBinderArray(r2);
        handleDataOver(r0, r4);
        return;
    L4:
        if (r3 == false) goto L8;
        setHeader(r0, r1, 0);
        return;
    }

    public static void writeIBinderList(Parcel r0, int r1, List<IBinder> r2, boolean r3) {
        if (r2 == null) goto L4;
        int r4 = getStartPosition(r0, r1);
        r0.writeBinderList(r2);
        handleDataOver(r0, r4);
        return;
    L4:
        if (r3 == false) goto L8;
        setHeader(r0, r1, 0);
        return;
    }

    public static void writeIBinderSparseArray(Parcel r2, int r3, SparseArray<IBinder> r4, boolean r5) {
        int r0 = 0;
        if (r4 == null) goto L8;
        int r6 = getStartPosition(r2, r3);
        int r7 = r4.size();
        r2.writeInt(r7);
    L5:
        if (r0 >= r7) goto L7;
        r2.writeInt(r4.keyAt(r0));
        r2.writeStrongBinder(r4.valueAt(r0));
        r0 = r0 + 1;
        goto L5
    L7:
        handleDataOver(r2, r6);
        return;
    L8:
        if (r5 == false) goto L13;
        setHeader(r2, r3, 0);
        return;
    }

    public static void writeInt(Parcel r1, int r2, int r3) {
        setHeader(r1, r2, 4);
        r1.writeInt(r3);
    }

    public static void writeIntArray(Parcel r0, int r1, int[] r2, boolean r3) {
        if (r2 == null) goto L4;
        int r4 = getStartPosition(r0, r1);
        r0.writeIntArray(r2);
        handleDataOver(r0, r4);
        return;
    L4:
        if (r3 == false) goto L8;
        setHeader(r0, r1, 0);
        return;
    }

    public static void writeIntegerList(Parcel r2, int r3, List<Integer> r4, boolean r5) {
        int r0 = 0;
        if (r4 == null) goto L8;
        int r6 = getStartPosition(r2, r3);
        int r7 = r4.size();
        r2.writeInt(r7);
    L5:
        if (r0 >= r7) goto L7;
        r2.writeInt(r4.get(r0).intValue());
        r0 = r0 + 1;
        goto L5
    L7:
        handleDataOver(r2, r6);
        return;
    L8:
        if (r5 == false) goto L13;
        setHeader(r2, r3, 0);
        return;
    }

    public static void writeIntegerObject(Parcel r0, int r1, Integer r2, boolean r3) {
        if (r2 == null) goto L4;
        setHeader(r0, r1, 4);
        r0.writeInt(r2.intValue());
        return;
    L4:
        if (r3 == false) goto L8;
        setHeader(r0, r1, 0);
        return;
    }

    public static void writeList(Parcel r0, int r1, List r2, boolean r3) {
        if (r2 == null) goto L4;
        int r4 = getStartPosition(r0, r1);
        r0.writeList(r2);
        handleDataOver(r0, r4);
        return;
    L4:
        if (r3 == false) goto L8;
        setHeader(r0, r1, 0);
        return;
    }

    public static void writeLong(Parcel r1, int r2, long r3) {
        setHeader(r1, r2, 8);
        r1.writeLong(r3);
    }

    public static void writeLongArray(Parcel r0, int r1, long[] r2, boolean r3) {
        if (r2 == null) goto L4;
        int r4 = getStartPosition(r0, r1);
        r0.writeLongArray(r2);
        handleDataOver(r0, r4);
        return;
    L4:
        if (r3 == false) goto L8;
        setHeader(r0, r1, 0);
        return;
    }

    public static void writeLongList(Parcel r3, int r4, List<Long> r5, boolean r6) {
        int r0 = 0;
        if (r5 == null) goto L8;
        int r7 = getStartPosition(r3, r4);
        int r8 = r5.size();
        r3.writeInt(r8);
    L5:
        if (r0 >= r8) goto L7;
        r3.writeLong(r5.get(r0).longValue());
        r0 = r0 + 1;
        goto L5
    L7:
        handleDataOver(r3, r7);
        return;
    L8:
        if (r6 == false) goto L13;
        setHeader(r3, r4, 0);
        return;
    }

    public static void writeLongObject(Parcel r0, int r1, Long r2, boolean r3) {
        if (r2 == null) goto L4;
        setHeader(r0, r1, 8);
        r0.writeLong(r2.longValue());
        return;
    L4:
        if (r3 == false) goto L8;
        setHeader(r0, r1, 0);
        return;
    }

    public static void writeParcel(Parcel r1, int r2, Parcel r3, boolean r4) {
        if (r3 == null) goto L5;
        int r5 = getStartPosition(r1, r2);
        r1.appendFrom(r3, 0, r3.dataSize());
        handleDataOver(r1, r5);
        return;
    L5:
        if (r4 == false) goto L9;
        setHeader(r1, r2, 0);
        return;
    }

    public static void writeParcelArray(Parcel r4, int r5, Parcel[] r6, boolean r7) {
        if (r6 == null) goto L12;
        int r8 = getStartPosition(r4, r5);
        int r9 = r6.length;
        r4.writeInt(r9);
        int r1 = 0;
    L5:
        if (r1 >= r9) goto L11;
        Parcel r2 = r6[r1];
        if (r2 != null) goto L9;
        r4.writeInt(0);
    L10:
        r1 = r1 + 1;
        goto L5
    L9:
        r4.writeInt(r2.dataSize());
        Parcel r3 = r6[r1];
        r4.appendFrom(r3, 0, r3.dataSize());
        goto L10
    L11:
        handleDataOver(r4, r8);
        return;
    L12:
        if (r7 == false) goto L19;
        setHeader(r4, r5, 0);
        return;
    }

    public static void writeParcelList(Parcel r4, int r5, List<Parcel> r6, boolean r7) {
        if (r6 == null) goto L12;
        int r8 = getStartPosition(r4, r5);
        int r9 = r6.size();
        r4.writeInt(r9);
        int r1 = 0;
    L5:
        if (r1 >= r9) goto L11;
        Parcel r2 = r6.get(r1);
        if (r2 != null) goto L9;
        r4.writeInt(0);
    L10:
        r1 = r1 + 1;
        goto L5
    L9:
        r4.writeInt(r2.dataSize());
        r4.appendFrom(r2, 0, r2.dataSize());
        goto L10
    L11:
        handleDataOver(r4, r8);
        return;
    L12:
        if (r7 == false) goto L19;
        setHeader(r4, r5, 0);
        return;
    }

    public static void writeParcelSparseArray(Parcel r4, int r5, SparseArray<Parcel> r6, boolean r7) {
        if (r6 == null) goto L12;
        int r8 = getStartPosition(r4, r5);
        int r9 = r6.size();
        r4.writeInt(r9);
        int r1 = 0;
    L5:
        if (r1 >= r9) goto L11;
        r4.writeInt(r6.keyAt(r1));
        Parcel r2 = r6.valueAt(r1);
        if (r2 != null) goto L9;
        r4.writeInt(0);
    L10:
        r1 = r1 + 1;
        goto L5
    L9:
        r4.writeInt(r2.dataSize());
        r4.appendFrom(r2, 0, r2.dataSize());
        goto L10
    L11:
        handleDataOver(r4, r8);
        return;
    L12:
        if (r7 == false) goto L19;
        setHeader(r4, r5, 0);
        return;
    }

    public static void writeParcelable(Parcel r0, int r1, Parcelable r2, int r3, boolean r4) {
        if (r2 == null) goto L4;
        int r5 = getStartPosition(r0, r1);
        r2.writeToParcel(r0, r3);
        handleDataOver(r0, r5);
        return;
    L4:
        if (r4 == false) goto L8;
        setHeader(r0, r1, 0);
        return;
    }

    public static void writeShort(Parcel r1, int r2, short r3) {
        setHeader(r1, r2, 4);
        r1.writeInt(r3);
    }

    public static void writeSparseBooleanArray(Parcel r0, int r1, SparseBooleanArray r2, boolean r3) {
        if (r2 == null) goto L4;
        int r4 = getStartPosition(r0, r1);
        r0.writeSparseBooleanArray(r2);
        handleDataOver(r0, r4);
        return;
    L4:
        if (r3 == false) goto L8;
        setHeader(r0, r1, 0);
        return;
    }

    public static void writeSparseIntArray(Parcel r2, int r3, SparseIntArray r4, boolean r5) {
        int r0 = 0;
        if (r4 == null) goto L8;
        int r6 = getStartPosition(r2, r3);
        int r7 = r4.size();
        r2.writeInt(r7);
    L5:
        if (r0 >= r7) goto L7;
        r2.writeInt(r4.keyAt(r0));
        r2.writeInt(r4.valueAt(r0));
        r0 = r0 + 1;
        goto L5
    L7:
        handleDataOver(r2, r6);
        return;
    L8:
        if (r5 == false) goto L13;
        setHeader(r2, r3, 0);
        return;
    }

    public static void writeSparseLongArray(Parcel r3, int r4, SparseLongArray r5, boolean r6) {
        int r0 = 0;
        if (r5 == null) goto L8;
        int r7 = getStartPosition(r3, r4);
        int r8 = r5.size();
        r3.writeInt(r8);
    L5:
        if (r0 >= r8) goto L7;
        r3.writeInt(r5.keyAt(r0));
        r3.writeLong(r5.valueAt(r0));
        r0 = r0 + 1;
        goto L5
    L7:
        handleDataOver(r3, r7);
        return;
    L8:
        if (r6 == false) goto L13;
        setHeader(r3, r4, 0);
        return;
    }

    public static void writeString(Parcel r0, int r1, String r2, boolean r3) {
        if (r2 == null) goto L4;
        int r4 = getStartPosition(r0, r1);
        r0.writeString(r2);
        handleDataOver(r0, r4);
        return;
    L4:
        if (r3 == false) goto L8;
        setHeader(r0, r1, 0);
        return;
    }

    public static void writeStringArray(Parcel r0, int r1, String[] r2, boolean r3) {
        if (r2 == null) goto L4;
        int r4 = getStartPosition(r0, r1);
        r0.writeStringArray(r2);
        handleDataOver(r0, r4);
        return;
    L4:
        if (r3 == false) goto L8;
        setHeader(r0, r1, 0);
        return;
    }

    public static void writeStringList(Parcel r0, int r1, List<String> r2, boolean r3) {
        if (r2 == null) goto L4;
        int r4 = getStartPosition(r0, r1);
        r0.writeStringList(r2);
        handleDataOver(r0, r4);
        return;
    L4:
        if (r3 == false) goto L8;
        setHeader(r0, r1, 0);
        return;
    }

    public static void writeStringSparseArray(Parcel r2, int r3, SparseArray<String> r4, boolean r5) {
        int r0 = 0;
        if (r4 == null) goto L8;
        int r6 = getStartPosition(r2, r3);
        int r7 = r4.size();
        r2.writeInt(r7);
    L5:
        if (r0 >= r7) goto L7;
        r2.writeInt(r4.keyAt(r0));
        r2.writeString(r4.valueAt(r0));
        r0 = r0 + 1;
        goto L5
    L7:
        handleDataOver(r2, r6);
        return;
    L8:
        if (r5 == false) goto L13;
        setHeader(r2, r3, 0);
        return;
    }

    public static <P extends Parcelable> void writeTypedArray(Parcel r3, int r4, P[] r5, int r6, boolean r7) {
        if (r5 == null) goto L12;
        int r8 = getStartPosition(r3, r4);
        r3.writeInt(r8);
        int r9 = r5.length;
        int r1 = 0;
    L5:
        if (r1 >= r9) goto L11;
        P r2 = r5[r1];
        if (r2 == null) goto L9;
        setSizeOfData(r3, r2, r6);
    L10:
        r1 = r1 + 1;
        goto L5
    L9:
        r3.writeInt(0);
        goto L10
    L11:
        handleDataOver(r3, r8);
        return;
    L12:
        if (r7 == false) goto L19;
        setHeader(r3, r4, 0);
        return;
    }

    public static <T extends Parcelable> void writeTypedList(Parcel r3, int r4, List<T> r5, boolean r6) {
        if (r5 == null) goto L12;
        int r7 = getStartPosition(r3, r4);
        int r8 = r5.size();
        r3.writeInt(r8);
        int r1 = 0;
    L5:
        if (r1 >= r8) goto L11;
        T r2 = r5.get(r1);
        if (r2 == null) goto L9;
        setSizeOfData(r3, r2, 0);
    L10:
        r1 = r1 + 1;
        goto L5
    L9:
        r3.writeInt(0);
        goto L10
    L11:
        handleDataOver(r3, r7);
        return;
    L12:
        if (r6 == false) goto L19;
        setHeader(r3, r4, 0);
        return;
    }

    public static <T extends Parcelable> void writeTypedSparseArray(Parcel r3, int r4, SparseArray<T> r5, boolean r6) {
        if (r5 == null) goto L12;
        int r7 = getStartPosition(r3, r4);
        int r8 = r5.size();
        r3.writeInt(r8);
        int r1 = 0;
    L5:
        if (r1 >= r8) goto L11;
        r3.writeInt(r5.keyAt(r1));
        T r2 = r5.valueAt(r1);
        if (r2 == null) goto L9;
        setSizeOfData(r3, r2, 0);
    L10:
        r1 = r1 + 1;
        goto L5
    L9:
        r3.writeInt(0);
        goto L10
    L11:
        handleDataOver(r3, r7);
        return;
    L12:
        if (r6 == false) goto L19;
        setHeader(r3, r4, 0);
        return;
    }
}
