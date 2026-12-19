package com.google.android.gms.common.data;

import android.content.ContentValues;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.huawei.hms.push.constant.RemoteMessageConst;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class DataBufferSafeParcelable<T extends SafeParcelable> extends AbstractDataBuffer<T> {
    private static final String[] zaa = null;
    private final Parcelable.Creator zab;

    static {
        zaa = new String[]{RemoteMessageConst.DATA};
    }

    @KeepForSdk
    public DataBufferSafeParcelable(@NonNull DataHolder r1, @NonNull Parcelable.Creator<T> r2) {
        super(r1);
        this.zab = r2;
    }

    @KeepForSdk
    public static <T extends SafeParcelable> void addValue(@NonNull DataHolder.Builder r3, @NonNull T r4) {
        Parcel r0 = Parcel.obtain();
        r4.writeToParcel(r0, 0);
        ContentValues r5 = new ContentValues();
        r5.put(RemoteMessageConst.DATA, r0.marshall());
        r3.withRow(r5);
        r0.recycle();
    }

    @NonNull
    @KeepForSdk
    public static DataHolder.Builder buildDataHolder() {
        return DataHolder.builder(zaa);
    }

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer
    @NonNull
    @KeepForSdk
    public T get(int r4) {
        DataHolder r0 = (DataHolder) Preconditions.checkNotNull(this.mDataHolder);
        byte[] r5 = r0.getByteArray(RemoteMessageConst.DATA, r4, r0.getWindowIndex(r4));
        Parcel r1 = Parcel.obtain();
        r1.unmarshall(r5, 0, r5.length);
        r1.setDataPosition(0);
        T r6 = (T) this.zab.createFromParcel(r1);
        r1.recycle();
        return r6;
    }

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer
    @NonNull
    @KeepForSdk
    public final /* bridge */ /* synthetic */ Object get(int r1) {
        return get(r1);
    }
}
