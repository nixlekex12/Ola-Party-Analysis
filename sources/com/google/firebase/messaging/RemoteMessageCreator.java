package com.google.firebase.messaging;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: loaded from: classes2.dex */
public class RemoteMessageCreator implements Parcelable.Creator<RemoteMessage> {
    public RemoteMessageCreator() {
    }

    static void writeToParcel(RemoteMessage r2, Parcel r3, int r4) {
        int r5 = SafeParcelWriter.beginObjectHeader(r3);
        SafeParcelWriter.writeBundle(r3, 2, r2.bundle, false);
        SafeParcelWriter.finishObjectHeader(r3, r5);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    @Nullable
    public RemoteMessage createFromParcel(Parcel r6) {
        int r0 = SafeParcelReader.validateObjectHeader(r6);
        Bundle r1 = null;
    L4:
        if (r6.dataPosition() >= r0) goto L9;
        int r2 = SafeParcelReader.readHeader(r6);
        if (SafeParcelReader.getFieldId(r2) != 2) goto L7;
        r1 = SafeParcelReader.createBundle(r6, r2);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r6, r2);
        goto L4
    L9:
        SafeParcelReader.ensureAtEnd(r6, r0);
        return new RemoteMessage(r1);
    }

    @Override // android.os.Parcelable.Creator
    @Nullable
    public /* bridge */ /* synthetic */ RemoteMessage createFromParcel(Parcel r1) {
        return createFromParcel(r1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    @Nullable
    public RemoteMessage[] newArray(int r1) {
        return new RemoteMessage[r1];
    }

    @Override // android.os.Parcelable.Creator
    @Nullable
    public /* bridge */ /* synthetic */ RemoteMessage[] newArray(int r1) {
        return newArray(r1);
    }
}
