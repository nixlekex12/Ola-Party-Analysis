package com.huawei.hms.common.internal.safeparcel;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.common.util.Base64Utils;
import java.util.ArrayList;
import java.util.Iterator;
import org.jsoup.helper.ChangeNotifyingArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class SafeParcelableSerializer {
    public SafeParcelableSerializer() {
    }

    public static <S extends SafeParcelable> S deserializeFromBytes(byte[] r3, Parcelable.Creator<S> r4) {
        Preconditions.checkNotNull(r4);
        Parcel r0 = Parcel.obtain();
        r0.unmarshall(r3, 0, r3.length);
        r0.setDataPosition(0);
        S r5 = r4.createFromParcel(r0);
        r0.recycle();
        return r5;
    }

    public static <S extends SafeParcelable> S deserializeFromIntentExtra(Intent r0, String r1, Parcelable.Creator<S> r2) {
        byte[] r3 = r0.getByteArrayExtra(r1);
        if (r3 != null) goto L7;
        return null;
    L7:
        return (S) deserializeFromBytes(r3, r2);
    }

    public static <S extends SafeParcelable> S deserializeFromString(String r0, Parcelable.Creator<S> r1) {
        return (S) deserializeFromBytes(Base64Utils.decodeUrlSafe(r0), r1);
    }

    public static <S extends SafeParcelable> ArrayList<S> deserializeIterableFromBundle(Bundle r1, String r2, Parcelable.Creator<S> r3) {
        if (r1 != null) goto L5;
        return null;
    L5:
        ArrayList r4 = (ArrayList) r1.getSerializable(r2);
        if (r4 != null) goto L8;
        return null;
    L8:
        ChangeNotifyingArrayList r5 = (ArrayList<S>) new ArrayList(r4.size());
        Iterator r6 = r4.iterator();
    L10:
        if (r6.hasNext() == false) goto L12;
        r5.add(deserializeFromBytes((byte[]) r6.next(), r3));
        goto L10
    L12:
        return r5;
    }

    public static <S extends SafeParcelable> ArrayList<S> deserializeIterableFromIntentExtra(Intent r1, String r2, Parcelable.Creator<S> r3) {
        ArrayList r4 = (ArrayList) r1.getSerializableExtra(r2);
        if (r4 != null) goto L6;
        return null;
    L6:
        ChangeNotifyingArrayList r5 = (ArrayList<S>) new ArrayList(r4.size());
        Iterator r6 = r4.iterator();
    L8:
        if (r6.hasNext() == false) goto L10;
        r5.add(deserializeFromBytes((byte[]) r6.next(), r3));
        goto L8
    L10:
        return r5;
    }

    public static <S extends SafeParcelable> void serializeIterableToBundle(Iterable<S> r2, Bundle r3, String r4) {
        ArrayList r0 = new ArrayList();
        Iterator<S> r5 = r2.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r0.add(serializeToBytes(r5.next()));
        goto L4
    L6:
        r3.putSerializable(r4, r0);
    }

    public static <S extends SafeParcelable> void serializeIterableToIntentExtra(Iterable<S> r2, Intent r3, String r4) {
        ArrayList r0 = new ArrayList();
        Iterator<S> r5 = r2.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r0.add(serializeToBytes(r5.next()));
        goto L4
    L6:
        r3.putExtra(r4, r0);
    }

    public static <S extends SafeParcelable> byte[] serializeToBytes(S r2) {
        Parcel r0 = Parcel.obtain();
        r2.writeToParcel(r0, 0);
        byte[] r3 = r0.marshall();
        r0.recycle();
        return r3;
    }

    public static <S extends SafeParcelable> void serializeToIntentExtra(S r0, Intent r1, String r2) {
        r1.putExtra(r2, serializeToBytes(r0));
    }

    public static <S extends SafeParcelable> String serializeToString(S r0) {
        return Base64Utils.encodeUrlSafe(serializeToBytes(r0));
    }
}
