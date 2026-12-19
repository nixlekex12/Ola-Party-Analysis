package com.google.android.gms.common.internal.safeparcel;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.internal.common.zzag;
import java.util.ArrayList;
import java.util.Iterator;
import org.jsoup.helper.ChangeNotifyingArrayList;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public final class SafeParcelableSerializer {
    private SafeParcelableSerializer() {
    }

    @NonNull
    @KeepForSdk
    public static <T extends SafeParcelable> T deserializeFromBytes(@NonNull byte[] r3, @NonNull Parcelable.Creator<T> r4) {
        Preconditions.checkNotNull(r4);
        Parcel r0 = Parcel.obtain();
        r0.unmarshall(r3, 0, r3.length);
        r0.setDataPosition(0);
        T r5 = r4.createFromParcel(r0);
        r0.recycle();
        return r5;
    }

    @Nullable
    @KeepForSdk
    public static <T extends SafeParcelable> T deserializeFromIntentExtra(@NonNull Intent r0, @NonNull String r1, @NonNull Parcelable.Creator<T> r2) {
        byte[] r3 = r0.getByteArrayExtra(r1);
        if (r3 != null) goto L7;
        return null;
    L7:
        return (T) deserializeFromBytes(r3, r2);
    }

    @NonNull
    @KeepForSdk
    public static <T extends SafeParcelable> T deserializeFromString(@NonNull String r0, @NonNull Parcelable.Creator<T> r1) {
        return (T) deserializeFromBytes(Base64Utils.decodeUrlSafe(r0), r1);
    }

    @Nullable
    @Deprecated
    public static <T extends SafeParcelable> ArrayList<T> deserializeIterableFromBundle(@NonNull Bundle r3, @NonNull String r4, @NonNull Parcelable.Creator<T> r5) {
        ArrayList r6 = (ArrayList) r3.getSerializable(r4);
        if (r6 != null) goto L6;
        return null;
    L6:
        ChangeNotifyingArrayList r7 = (ArrayList<T>) new ArrayList(r6.size());
        int r0 = r6.size();
        int r1 = 0;
    L7:
        if (r1 >= r0) goto L9;
        r7.add(deserializeFromBytes((byte[]) r6.get(r1), r5));
        r1 = r1 + 1;
        goto L7
    L9:
        return r7;
    }

    @Nullable
    @KeepForSdk
    public static <T extends SafeParcelable> ArrayList<T> deserializeIterableFromBundleSafe(@NonNull Bundle r0, @NonNull String r1, @NonNull Parcelable.Creator<T> r2) {
        return deserializeIterableFromBytes(r0.getByteArray(r1), r2);
    }

    @Nullable
    public static <T extends SafeParcelable> ArrayList<T> deserializeIterableFromBytes(@Nullable byte[] r3, @NonNull Parcelable.Creator<T> r4) {
        if (r3 != null) goto L5;
        return null;
    L5:
        Parcel r0 = Parcel.obtain();
        r0.unmarshall(r3, 0, r3.length);
        r0.setDataPosition(0);
        ArrayList<T> r5 = new ArrayList();     // Catch: Throwable -> L9
        r0.readTypedList(r5, r4);     // Catch: Throwable -> L9
        r0.recycle();
        return r5;
    L9:
        th = move-exception;
        r0.recycle();
        throw th;
    }

    @Nullable
    @KeepForSdk
    @Deprecated
    public static <T extends SafeParcelable> ArrayList<T> deserializeIterableFromIntentExtra(@NonNull Intent r3, @NonNull String r4, @NonNull Parcelable.Creator<T> r5) {
        ArrayList r6 = (ArrayList) r3.getSerializableExtra(r4);
        if (r6 != null) goto L6;
        return null;
    L6:
        ChangeNotifyingArrayList r7 = (ArrayList<T>) new ArrayList(r6.size());
        int r0 = r6.size();
        int r1 = 0;
    L7:
        if (r1 >= r0) goto L9;
        r7.add(deserializeFromBytes((byte[]) r6.get(r1), r5));
        r1 = r1 + 1;
        goto L7
    L9:
        return r7;
    }

    @Nullable
    @KeepForSdk
    public static <T extends SafeParcelable> ArrayList<T> deserializeIterableFromIntentExtraSafe(@NonNull Intent r0, @NonNull String r1, @NonNull Parcelable.Creator<T> r2) {
        return deserializeIterableFromBytes(r0.getByteArrayExtra(r1), r2);
    }

    @Deprecated
    public static <T extends SafeParcelable> void serializeIterableToBundle(@NonNull Iterable<T> r2, @NonNull Bundle r3, @NonNull String r4) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r5 = r2.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r0.add(serializeToBytes(r5.next()));
        goto L4
    L6:
        r3.putSerializable(r4, r0);
    }

    public static <T extends SafeParcelable> void serializeIterableToBundleSafe(@NonNull Iterable<T> r0, @NonNull Bundle r1, @NonNull String r2) {
        r1.putByteArray(r2, zza(r0));
    }

    @KeepForSdk
    @Deprecated
    public static <T extends SafeParcelable> void serializeIterableToIntentExtra(@NonNull Iterable<T> r2, @NonNull Intent r3, @NonNull String r4) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r5 = r2.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r0.add(serializeToBytes(r5.next()));
        goto L4
    L6:
        r3.putExtra(r4, r0);
    }

    @KeepForSdk
    public static <T extends SafeParcelable> void serializeIterableToIntentExtraSafe(@NonNull Iterable<T> r0, @NonNull Intent r1, @NonNull String r2) {
        r1.putExtra(r2, zza(r0));
    }

    @NonNull
    @KeepForSdk
    public static <T extends SafeParcelable> byte[] serializeToBytes(@NonNull T r2) {
        Parcel r0 = Parcel.obtain();
        r2.writeToParcel(r0, 0);
        byte[] r3 = r0.marshall();
        r0.recycle();
        return r3;
    }

    @KeepForSdk
    public static <T extends SafeParcelable> void serializeToIntentExtra(@NonNull T r0, @NonNull Intent r1, @NonNull String r2) {
        r1.putExtra(r2, serializeToBytes(r0));
    }

    @NonNull
    @KeepForSdk
    public static <T extends SafeParcelable> String serializeToString(@NonNull T r0) {
        return Base64Utils.encodeUrlSafe(serializeToBytes(r0));
    }

    private static byte[] zza(Iterable r1) {
        Parcel r0 = Parcel.obtain();
        r0.writeTypedList(zzag.zzj(r1));     // Catch: Throwable -> L6
        byte[] r2 = r0.marshall();     // Catch: Throwable -> L6
        r0.recycle();
        return r2;
    L6:
        th = move-exception;
        r0.recycle();
        throw th;
    }
}
