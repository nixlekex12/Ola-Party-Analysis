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
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class SafeParcelWriter {
    private SafeParcelWriter() {
    }

    public static int beginObjectHeader(@NonNull Parcel r1) {
        return zza(r1, 20293);
    }

    public static void finishObjectHeader(@NonNull Parcel r0, int r1) {
        zzb(r0, r1);
    }

    public static void writeBigDecimal(@NonNull Parcel r0, int r1, @NonNull BigDecimal r2, boolean r3) {
        if (r2 != null) goto L6;
        if (r3 == false) goto L8;
        zzc(r0, r1, 0);
        return;
    L8:
        return;
    L6:
        int r4 = zza(r0, r1);
        r0.writeByteArray(r2.unscaledValue().toByteArray());
        r0.writeInt(r2.scale());
        zzb(r0, r4);
    }

    public static void writeBigDecimalArray(@NonNull Parcel r2, int r3, @NonNull BigDecimal[] r4, boolean r5) {
        int r0 = 0;
        if (r4 != null) goto L7;
        if (r5 == false) goto L13;
        zzc(r2, r3, 0);
        return;
    L13:
        return;
    L7:
        int r6 = zza(r2, r3);
        int r7 = r4.length;
        r2.writeInt(r7);
    L8:
        if (r0 >= r7) goto L10;
        r2.writeByteArray(r4[r0].unscaledValue().toByteArray());
        r2.writeInt(r4[r0].scale());
        r0 = r0 + 1;
        goto L8
    L10:
        zzb(r2, r6);
    }

    public static void writeBigInteger(@NonNull Parcel r0, int r1, @NonNull BigInteger r2, boolean r3) {
        if (r2 != null) goto L6;
        if (r3 == false) goto L8;
        zzc(r0, r1, 0);
        return;
    L8:
        return;
    L6:
        int r4 = zza(r0, r1);
        r0.writeByteArray(r2.toByteArray());
        zzb(r0, r4);
    }

    public static void writeBigIntegerArray(@NonNull Parcel r2, int r3, @NonNull BigInteger[] r4, boolean r5) {
        int r0 = 0;
        if (r4 != null) goto L7;
        if (r5 == false) goto L13;
        zzc(r2, r3, 0);
        return;
    L13:
        return;
    L7:
        int r6 = zza(r2, r3);
        int r7 = r4.length;
        r2.writeInt(r7);
    L8:
        if (r0 >= r7) goto L10;
        r2.writeByteArray(r4[r0].toByteArray());
        r0 = r0 + 1;
        goto L8
    L10:
        zzb(r2, r6);
    }

    public static void writeBoolean(@NonNull Parcel r1, int r2, boolean r3) {
        zzc(r1, r2, 4);
        r1.writeInt(r3 ? 1 : 0);
    }

    public static void writeBooleanArray(@NonNull Parcel r0, int r1, @NonNull boolean[] r2, boolean r3) {
        if (r2 != null) goto L6;
        if (r3 == false) goto L8;
        zzc(r0, r1, 0);
        return;
    L8:
        return;
    L6:
        int r4 = zza(r0, r1);
        r0.writeBooleanArray(r2);
        zzb(r0, r4);
    }

    public static void writeBooleanList(@NonNull Parcel r2, int r3, @NonNull List<Boolean> r4, boolean r5) {
        int r0 = 0;
        if (r4 != null) goto L7;
        if (r5 == false) goto L13;
        zzc(r2, r3, 0);
        return;
    L13:
        return;
    L7:
        int r6 = zza(r2, r3);
        int r7 = r4.size();
        r2.writeInt(r7);
    L8:
        if (r0 >= r7) goto L10;
        r2.writeInt(r4.get(r0).booleanValue() ? 1 : 0);
        r0 = r0 + 1;
        goto L8
    L10:
        zzb(r2, r6);
    }

    public static void writeBooleanObject(@NonNull Parcel r0, int r1, @NonNull Boolean r2, boolean r3) {
        if (r2 != null) goto L6;
        if (r3 == false) goto L8;
        zzc(r0, r1, 0);
        return;
    L8:
        return;
    L6:
        zzc(r0, r1, 4);
        r0.writeInt(r2.booleanValue() ? 1 : 0);
    }

    public static void writeBundle(@NonNull Parcel r0, int r1, @NonNull Bundle r2, boolean r3) {
        if (r2 != null) goto L6;
        if (r3 == false) goto L8;
        zzc(r0, r1, 0);
        return;
    L8:
        return;
    L6:
        int r4 = zza(r0, r1);
        r0.writeBundle(r2);
        zzb(r0, r4);
    }

    public static void writeByte(@NonNull Parcel r1, int r2, byte r3) {
        zzc(r1, r2, 4);
        r1.writeInt(r3);
    }

    public static void writeByteArray(@NonNull Parcel r0, int r1, @NonNull byte[] r2, boolean r3) {
        if (r2 != null) goto L6;
        if (r3 == false) goto L8;
        zzc(r0, r1, 0);
        return;
    L8:
        return;
    L6:
        int r4 = zza(r0, r1);
        r0.writeByteArray(r2);
        zzb(r0, r4);
    }

    public static void writeByteArrayArray(@NonNull Parcel r2, int r3, @NonNull byte[][] r4, boolean r5) {
        int r0 = 0;
        if (r4 != null) goto L7;
        if (r5 == false) goto L13;
        zzc(r2, r3, 0);
        return;
    L13:
        return;
    L7:
        int r6 = zza(r2, r3);
        int r7 = r4.length;
        r2.writeInt(r7);
    L8:
        if (r0 >= r7) goto L10;
        r2.writeByteArray(r4[r0]);
        r0 = r0 + 1;
        goto L8
    L10:
        zzb(r2, r6);
    }

    public static void writeByteArraySparseArray(@NonNull Parcel r2, int r3, @NonNull SparseArray<byte[]> r4, boolean r5) {
        int r0 = 0;
        if (r4 != null) goto L7;
        if (r5 == false) goto L13;
        zzc(r2, r3, 0);
        return;
    L13:
        return;
    L7:
        int r6 = zza(r2, r3);
        int r7 = r4.size();
        r2.writeInt(r7);
    L8:
        if (r0 >= r7) goto L10;
        r2.writeInt(r4.keyAt(r0));
        r2.writeByteArray(r4.valueAt(r0));
        r0 = r0 + 1;
        goto L8
    L10:
        zzb(r2, r6);
    }

    public static void writeChar(@NonNull Parcel r1, int r2, char r3) {
        zzc(r1, r2, 4);
        r1.writeInt(r3);
    }

    public static void writeCharArray(@NonNull Parcel r0, int r1, @NonNull char[] r2, boolean r3) {
        if (r2 != null) goto L6;
        if (r3 == false) goto L8;
        zzc(r0, r1, 0);
        return;
    L8:
        return;
    L6:
        int r4 = zza(r0, r1);
        r0.writeCharArray(r2);
        zzb(r0, r4);
    }

    public static void writeDouble(@NonNull Parcel r1, int r2, double r3) {
        zzc(r1, r2, 8);
        r1.writeDouble(r3);
    }

    public static void writeDoubleArray(@NonNull Parcel r0, int r1, @NonNull double[] r2, boolean r3) {
        if (r2 != null) goto L6;
        if (r3 == false) goto L8;
        zzc(r0, r1, 0);
        return;
    L8:
        return;
    L6:
        int r4 = zza(r0, r1);
        r0.writeDoubleArray(r2);
        zzb(r0, r4);
    }

    public static void writeDoubleList(@NonNull Parcel r3, int r4, @NonNull List<Double> r5, boolean r6) {
        int r0 = 0;
        if (r5 != null) goto L7;
        if (r6 == false) goto L13;
        zzc(r3, r4, 0);
        return;
    L13:
        return;
    L7:
        int r7 = zza(r3, r4);
        int r8 = r5.size();
        r3.writeInt(r8);
    L8:
        if (r0 >= r8) goto L10;
        r3.writeDouble(r5.get(r0).doubleValue());
        r0 = r0 + 1;
        goto L8
    L10:
        zzb(r3, r7);
    }

    public static void writeDoubleObject(@NonNull Parcel r0, int r1, @NonNull Double r2, boolean r3) {
        if (r2 != null) goto L6;
        if (r3 == false) goto L8;
        zzc(r0, r1, 0);
        return;
    L8:
        return;
    L6:
        zzc(r0, r1, 8);
        r0.writeDouble(r2.doubleValue());
    }

    public static void writeDoubleSparseArray(@NonNull Parcel r3, int r4, @NonNull SparseArray<Double> r5, boolean r6) {
        int r0 = 0;
        if (r5 != null) goto L7;
        if (r6 == false) goto L13;
        zzc(r3, r4, 0);
        return;
    L13:
        return;
    L7:
        int r7 = zza(r3, r4);
        int r8 = r5.size();
        r3.writeInt(r8);
    L8:
        if (r0 >= r8) goto L10;
        r3.writeInt(r5.keyAt(r0));
        r3.writeDouble(r5.valueAt(r0).doubleValue());
        r0 = r0 + 1;
        goto L8
    L10:
        zzb(r3, r7);
    }

    public static void writeFloat(@NonNull Parcel r1, int r2, float r3) {
        zzc(r1, r2, 4);
        r1.writeFloat(r3);
    }

    public static void writeFloatArray(@NonNull Parcel r0, int r1, @NonNull float[] r2, boolean r3) {
        if (r2 != null) goto L6;
        if (r3 == false) goto L8;
        zzc(r0, r1, 0);
        return;
    L8:
        return;
    L6:
        int r4 = zza(r0, r1);
        r0.writeFloatArray(r2);
        zzb(r0, r4);
    }

    public static void writeFloatList(@NonNull Parcel r2, int r3, @NonNull List<Float> r4, boolean r5) {
        int r0 = 0;
        if (r4 != null) goto L7;
        if (r5 == false) goto L13;
        zzc(r2, r3, 0);
        return;
    L13:
        return;
    L7:
        int r6 = zza(r2, r3);
        int r7 = r4.size();
        r2.writeInt(r7);
    L8:
        if (r0 >= r7) goto L10;
        r2.writeFloat(r4.get(r0).floatValue());
        r0 = r0 + 1;
        goto L8
    L10:
        zzb(r2, r6);
    }

    public static void writeFloatObject(@NonNull Parcel r0, int r1, @NonNull Float r2, boolean r3) {
        if (r2 != null) goto L6;
        if (r3 == false) goto L8;
        zzc(r0, r1, 0);
        return;
    L8:
        return;
    L6:
        zzc(r0, r1, 4);
        r0.writeFloat(r2.floatValue());
    }

    public static void writeFloatSparseArray(@NonNull Parcel r2, int r3, @NonNull SparseArray<Float> r4, boolean r5) {
        int r0 = 0;
        if (r4 != null) goto L7;
        if (r5 == false) goto L13;
        zzc(r2, r3, 0);
        return;
    L13:
        return;
    L7:
        int r6 = zza(r2, r3);
        int r7 = r4.size();
        r2.writeInt(r7);
    L8:
        if (r0 >= r7) goto L10;
        r2.writeInt(r4.keyAt(r0));
        r2.writeFloat(r4.valueAt(r0).floatValue());
        r0 = r0 + 1;
        goto L8
    L10:
        zzb(r2, r6);
    }

    public static void writeIBinder(@NonNull Parcel r0, int r1, @NonNull IBinder r2, boolean r3) {
        if (r2 != null) goto L6;
        if (r3 == false) goto L8;
        zzc(r0, r1, 0);
        return;
    L8:
        return;
    L6:
        int r4 = zza(r0, r1);
        r0.writeStrongBinder(r2);
        zzb(r0, r4);
    }

    public static void writeIBinderArray(@NonNull Parcel r0, int r1, @NonNull IBinder[] r2, boolean r3) {
        if (r2 != null) goto L6;
        if (r3 == false) goto L8;
        zzc(r0, r1, 0);
        return;
    L8:
        return;
    L6:
        int r4 = zza(r0, r1);
        r0.writeBinderArray(r2);
        zzb(r0, r4);
    }

    public static void writeIBinderList(@NonNull Parcel r0, int r1, @NonNull List<IBinder> r2, boolean r3) {
        if (r2 != null) goto L6;
        if (r3 == false) goto L8;
        zzc(r0, r1, 0);
        return;
    L8:
        return;
    L6:
        int r4 = zza(r0, r1);
        r0.writeBinderList(r2);
        zzb(r0, r4);
    }

    public static void writeIBinderSparseArray(@NonNull Parcel r2, int r3, @NonNull SparseArray<IBinder> r4, boolean r5) {
        int r0 = 0;
        if (r4 != null) goto L7;
        if (r5 == false) goto L13;
        zzc(r2, r3, 0);
        return;
    L13:
        return;
    L7:
        int r6 = zza(r2, r3);
        int r7 = r4.size();
        r2.writeInt(r7);
    L8:
        if (r0 >= r7) goto L10;
        r2.writeInt(r4.keyAt(r0));
        r2.writeStrongBinder(r4.valueAt(r0));
        r0 = r0 + 1;
        goto L8
    L10:
        zzb(r2, r6);
    }

    public static void writeInt(@NonNull Parcel r1, int r2, int r3) {
        zzc(r1, r2, 4);
        r1.writeInt(r3);
    }

    public static void writeIntArray(@NonNull Parcel r0, int r1, @NonNull int[] r2, boolean r3) {
        if (r2 != null) goto L6;
        if (r3 == false) goto L8;
        zzc(r0, r1, 0);
        return;
    L8:
        return;
    L6:
        int r4 = zza(r0, r1);
        r0.writeIntArray(r2);
        zzb(r0, r4);
    }

    public static void writeIntegerList(@NonNull Parcel r2, int r3, @NonNull List<Integer> r4, boolean r5) {
        int r0 = 0;
        if (r4 != null) goto L7;
        if (r5 == false) goto L13;
        zzc(r2, r3, 0);
        return;
    L13:
        return;
    L7:
        int r6 = zza(r2, r3);
        int r7 = r4.size();
        r2.writeInt(r7);
    L8:
        if (r0 >= r7) goto L10;
        r2.writeInt(r4.get(r0).intValue());
        r0 = r0 + 1;
        goto L8
    L10:
        zzb(r2, r6);
    }

    public static void writeIntegerObject(@NonNull Parcel r0, int r1, @NonNull Integer r2, boolean r3) {
        if (r2 != null) goto L6;
        if (r3 == false) goto L8;
        zzc(r0, r1, 0);
        return;
    L8:
        return;
    L6:
        zzc(r0, r1, 4);
        r0.writeInt(r2.intValue());
    }

    public static void writeList(@NonNull Parcel r0, int r1, @NonNull List r2, boolean r3) {
        if (r2 != null) goto L6;
        if (r3 == false) goto L8;
        zzc(r0, r1, 0);
        return;
    L8:
        return;
    L6:
        int r4 = zza(r0, r1);
        r0.writeList(r2);
        zzb(r0, r4);
    }

    public static void writeLong(@NonNull Parcel r1, int r2, long r3) {
        zzc(r1, r2, 8);
        r1.writeLong(r3);
    }

    public static void writeLongArray(@NonNull Parcel r0, int r1, @NonNull long[] r2, boolean r3) {
        if (r2 != null) goto L6;
        if (r3 == false) goto L8;
        zzc(r0, r1, 0);
        return;
    L8:
        return;
    L6:
        int r4 = zza(r0, r1);
        r0.writeLongArray(r2);
        zzb(r0, r4);
    }

    public static void writeLongList(@NonNull Parcel r3, int r4, @NonNull List<Long> r5, boolean r6) {
        int r0 = 0;
        if (r5 != null) goto L7;
        if (r6 == false) goto L13;
        zzc(r3, r4, 0);
        return;
    L13:
        return;
    L7:
        int r7 = zza(r3, r4);
        int r8 = r5.size();
        r3.writeInt(r8);
    L8:
        if (r0 >= r8) goto L10;
        r3.writeLong(r5.get(r0).longValue());
        r0 = r0 + 1;
        goto L8
    L10:
        zzb(r3, r7);
    }

    public static void writeLongObject(@NonNull Parcel r0, int r1, @NonNull Long r2, boolean r3) {
        if (r2 != null) goto L6;
        if (r3 == false) goto L8;
        zzc(r0, r1, 0);
        return;
    L8:
        return;
    L6:
        zzc(r0, r1, 8);
        r0.writeLong(r2.longValue());
    }

    public static void writeParcel(@NonNull Parcel r1, int r2, @NonNull Parcel r3, boolean r4) {
        if (r3 != null) goto L7;
        if (r4 == false) goto L9;
        zzc(r1, r2, 0);
        return;
    L9:
        return;
    L7:
        int r5 = zza(r1, r2);
        r1.appendFrom(r3, 0, r3.dataSize());
        zzb(r1, r5);
    }

    public static void writeParcelArray(@NonNull Parcel r4, int r5, @NonNull Parcel[] r6, boolean r7) {
        if (r6 != null) goto L7;
        if (r7 == false) goto L19;
        zzc(r4, r5, 0);
        return;
    L19:
        return;
    L7:
        int r8 = zza(r4, r5);
        int r9 = r6.length;
        r4.writeInt(r9);
        int r1 = 0;
    L8:
        if (r1 >= r9) goto L14;
        Parcel r2 = r6[r1];
        if (r2 == null) goto L12;
        r4.writeInt(r2.dataSize());
        r4.appendFrom(r2, 0, r2.dataSize());
    L13:
        r1 = r1 + 1;
        goto L8
    L12:
        r4.writeInt(0);
        goto L13
    L14:
        zzb(r4, r8);
    }

    public static void writeParcelList(@NonNull Parcel r4, int r5, @NonNull List<Parcel> r6, boolean r7) {
        if (r6 != null) goto L7;
        if (r7 == false) goto L19;
        zzc(r4, r5, 0);
        return;
    L19:
        return;
    L7:
        int r8 = zza(r4, r5);
        int r9 = r6.size();
        r4.writeInt(r9);
        int r1 = 0;
    L8:
        if (r1 >= r9) goto L14;
        Parcel r2 = r6.get(r1);
        if (r2 == null) goto L12;
        r4.writeInt(r2.dataSize());
        r4.appendFrom(r2, 0, r2.dataSize());
    L13:
        r1 = r1 + 1;
        goto L8
    L12:
        r4.writeInt(0);
        goto L13
    L14:
        zzb(r4, r8);
    }

    public static void writeParcelSparseArray(@NonNull Parcel r4, int r5, @NonNull SparseArray<Parcel> r6, boolean r7) {
        if (r6 != null) goto L7;
        if (r7 == false) goto L19;
        zzc(r4, r5, 0);
        return;
    L19:
        return;
    L7:
        int r8 = zza(r4, r5);
        int r9 = r6.size();
        r4.writeInt(r9);
        int r1 = 0;
    L8:
        if (r1 >= r9) goto L14;
        r4.writeInt(r6.keyAt(r1));
        Parcel r2 = r6.valueAt(r1);
        if (r2 == null) goto L12;
        r4.writeInt(r2.dataSize());
        r4.appendFrom(r2, 0, r2.dataSize());
    L13:
        r1 = r1 + 1;
        goto L8
    L12:
        r4.writeInt(0);
        goto L13
    L14:
        zzb(r4, r8);
    }

    public static void writeParcelable(@NonNull Parcel r0, int r1, @NonNull Parcelable r2, int r3, boolean r4) {
        if (r2 != null) goto L6;
        if (r4 == false) goto L8;
        zzc(r0, r1, 0);
        return;
    L8:
        return;
    L6:
        int r5 = zza(r0, r1);
        r2.writeToParcel(r0, r3);
        zzb(r0, r5);
    }

    public static void writePendingIntent(@NonNull Parcel r0, int r1, @NonNull PendingIntent r2, boolean r3) {
        if (r2 != null) goto L6;
        if (r3 == false) goto L8;
        zzc(r0, r1, 0);
        return;
    L8:
        return;
    L6:
        int r4 = zza(r0, r1);
        PendingIntent.writePendingIntentOrNullToParcel(r2, r0);
        zzb(r0, r4);
    }

    public static void writeShort(@NonNull Parcel r1, int r2, short r3) {
        zzc(r1, r2, 4);
        r1.writeInt(r3);
    }

    public static void writeSparseBooleanArray(@NonNull Parcel r0, int r1, @NonNull SparseBooleanArray r2, boolean r3) {
        if (r2 != null) goto L6;
        if (r3 == false) goto L8;
        zzc(r0, r1, 0);
        return;
    L8:
        return;
    L6:
        int r4 = zza(r0, r1);
        r0.writeSparseBooleanArray(r2);
        zzb(r0, r4);
    }

    public static void writeSparseIntArray(@NonNull Parcel r2, int r3, @NonNull SparseIntArray r4, boolean r5) {
        int r0 = 0;
        if (r4 != null) goto L7;
        if (r5 == false) goto L13;
        zzc(r2, r3, 0);
        return;
    L13:
        return;
    L7:
        int r6 = zza(r2, r3);
        int r7 = r4.size();
        r2.writeInt(r7);
    L8:
        if (r0 >= r7) goto L10;
        r2.writeInt(r4.keyAt(r0));
        r2.writeInt(r4.valueAt(r0));
        r0 = r0 + 1;
        goto L8
    L10:
        zzb(r2, r6);
    }

    public static void writeSparseLongArray(@NonNull Parcel r3, int r4, @NonNull SparseLongArray r5, boolean r6) {
        int r0 = 0;
        if (r5 != null) goto L7;
        if (r6 == false) goto L13;
        zzc(r3, r4, 0);
        return;
    L13:
        return;
    L7:
        int r7 = zza(r3, r4);
        int r8 = r5.size();
        r3.writeInt(r8);
    L8:
        if (r0 >= r8) goto L10;
        r3.writeInt(r5.keyAt(r0));
        r3.writeLong(r5.valueAt(r0));
        r0 = r0 + 1;
        goto L8
    L10:
        zzb(r3, r7);
    }

    public static void writeString(@NonNull Parcel r0, int r1, @NonNull String r2, boolean r3) {
        if (r2 != null) goto L6;
        if (r3 == false) goto L8;
        zzc(r0, r1, 0);
        return;
    L8:
        return;
    L6:
        int r4 = zza(r0, r1);
        r0.writeString(r2);
        zzb(r0, r4);
    }

    public static void writeStringArray(@NonNull Parcel r0, int r1, @NonNull String[] r2, boolean r3) {
        if (r2 != null) goto L6;
        if (r3 == false) goto L8;
        zzc(r0, r1, 0);
        return;
    L8:
        return;
    L6:
        int r4 = zza(r0, r1);
        r0.writeStringArray(r2);
        zzb(r0, r4);
    }

    public static void writeStringList(@NonNull Parcel r0, int r1, @NonNull List<String> r2, boolean r3) {
        if (r2 != null) goto L6;
        if (r3 == false) goto L8;
        zzc(r0, r1, 0);
        return;
    L8:
        return;
    L6:
        int r4 = zza(r0, r1);
        r0.writeStringList(r2);
        zzb(r0, r4);
    }

    public static void writeStringSparseArray(@NonNull Parcel r2, int r3, @NonNull SparseArray<String> r4, boolean r5) {
        int r0 = 0;
        if (r4 != null) goto L7;
        if (r5 == false) goto L13;
        zzc(r2, r3, 0);
        return;
    L13:
        return;
    L7:
        int r6 = zza(r2, r3);
        int r7 = r4.size();
        r2.writeInt(r7);
    L8:
        if (r0 >= r7) goto L10;
        r2.writeInt(r4.keyAt(r0));
        r2.writeString(r4.valueAt(r0));
        r0 = r0 + 1;
        goto L8
    L10:
        zzb(r2, r6);
    }

    public static <T extends Parcelable> void writeTypedArray(@NonNull Parcel r3, int r4, @NonNull T[] r5, int r6, boolean r7) {
        if (r5 != null) goto L7;
        if (r7 == false) goto L19;
        zzc(r3, r4, 0);
        return;
    L19:
        return;
    L7:
        int r8 = zza(r3, r4);
        int r9 = r5.length;
        r3.writeInt(r9);
        int r1 = 0;
    L8:
        if (r1 >= r9) goto L14;
        T r2 = r5[r1];
        if (r2 != null) goto L12;
        r3.writeInt(0);
    L13:
        r1 = r1 + 1;
        goto L8
    L12:
        zzd(r3, r2, r6);
        goto L13
    L14:
        zzb(r3, r8);
    }

    public static <T extends Parcelable> void writeTypedList(@NonNull Parcel r3, int r4, @NonNull List<T> r5, boolean r6) {
        if (r5 != null) goto L7;
        if (r6 == false) goto L19;
        zzc(r3, r4, 0);
        return;
    L19:
        return;
    L7:
        int r7 = zza(r3, r4);
        int r8 = r5.size();
        r3.writeInt(r8);
        int r1 = 0;
    L8:
        if (r1 >= r8) goto L14;
        T r2 = r5.get(r1);
        if (r2 != null) goto L12;
        r3.writeInt(0);
    L13:
        r1 = r1 + 1;
        goto L8
    L12:
        zzd(r3, r2, 0);
        goto L13
    L14:
        zzb(r3, r7);
    }

    public static <T extends Parcelable> void writeTypedSparseArray(@NonNull Parcel r3, int r4, @NonNull SparseArray<T> r5, boolean r6) {
        if (r5 != null) goto L7;
        if (r6 == false) goto L19;
        zzc(r3, r4, 0);
        return;
    L19:
        return;
    L7:
        int r7 = zza(r3, r4);
        int r8 = r5.size();
        r3.writeInt(r8);
        int r1 = 0;
    L8:
        if (r1 >= r8) goto L14;
        r3.writeInt(r5.keyAt(r1));
        T r2 = r5.valueAt(r1);
        if (r2 != null) goto L12;
        r3.writeInt(0);
    L13:
        r1 = r1 + 1;
        goto L8
    L12:
        zzd(r3, r2, 0);
        goto L13
    L14:
        zzb(r3, r7);
    }

    private static int zza(Parcel r1, int r2) {
        r1.writeInt(r2 | (-65536));
        r1.writeInt(0);
        return r1.dataPosition();
    }

    private static void zzb(Parcel r2, int r3) {
        int r0 = r2.dataPosition();
        r2.setDataPosition(r3 - 4);
        r2.writeInt(r0 - r3);
        r2.setDataPosition(r0);
    }

    private static void zzc(Parcel r0, int r1, int r2) {
        r0.writeInt(r1 | (r2 << 16));
    }

    private static void zzd(Parcel r2, Parcelable r3, int r4) {
        int r0 = r2.dataPosition();
        r2.writeInt(1);
        int r1 = r2.dataPosition();
        r3.writeToParcel(r2, r4);
        int r5 = r2.dataPosition();
        r2.setDataPosition(r0);
        r2.writeInt(r5 - r1);
        r2.setDataPosition(r5);
    }
}
