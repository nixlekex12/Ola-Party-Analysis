package com.google.android.libraries.places.api.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
final class zzax implements Parcelable.Creator {
    zzax() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r40) {
        if (r40.readInt() != 0) goto L5;
        String r3 = r40.readString();
    L6:
        AddressComponents r4 = (AddressComponents) r40.readParcelable(Place.class.getClassLoader());
        ArrayList r5 = r40.readArrayList(Place.class.getClassLoader());
        Place.BusinessStatus r6 = (Place.BusinessStatus) r40.readParcelable(Place.class.getClassLoader());
        Place.BooleanPlaceAttributeValue r7 = (Place.BooleanPlaceAttributeValue) r40.readParcelable(Place.class.getClassLoader());
        OpeningHours r8 = (OpeningHours) r40.readParcelable(Place.class.getClassLoader());
        Place.BooleanPlaceAttributeValue r9 = (Place.BooleanPlaceAttributeValue) r40.readParcelable(Place.class.getClassLoader());
        Place.BooleanPlaceAttributeValue r10 = (Place.BooleanPlaceAttributeValue) r40.readParcelable(Place.class.getClassLoader());
        if (r40.readInt() != 0) goto L9;
        Integer r11 = Integer.valueOf(r40.readInt());
    L11:
        if (r40.readInt() != 0) goto L13;
        String r12 = r40.readString();
    L15:
        if (r40.readInt() != 0) goto L17;
        String r13 = r40.readString();
    L18:
        LatLng r14 = (LatLng) r40.readParcelable(Place.class.getClassLoader());
        if (r40.readInt() != 0) goto L21;
        String r15 = r40.readString();
    L22:
        OpeningHours r16 = (OpeningHours) r40.readParcelable(Place.class.getClassLoader());
        if (r40.readInt() != 0) goto L25;
        String r17 = r40.readString();
    L26:
        ArrayList r18 = r40.readArrayList(Place.class.getClassLoader());
        PlusCode r19 = (PlusCode) r40.readParcelable(Place.class.getClassLoader());
        if (r40.readInt() != 0) goto L29;
        Integer r20 = Integer.valueOf(r40.readInt());
    L31:
        if (r40.readInt() != 0) goto L33;
        Double r21 = Double.valueOf(r40.readDouble());
    L34:
        Place.BooleanPlaceAttributeValue r22 = (Place.BooleanPlaceAttributeValue) r40.readParcelable(Place.class.getClassLoader());
        ArrayList r23 = r40.readArrayList(Place.class.getClassLoader());
        Place.BooleanPlaceAttributeValue r24 = (Place.BooleanPlaceAttributeValue) r40.readParcelable(Place.class.getClassLoader());
        Place.BooleanPlaceAttributeValue r25 = (Place.BooleanPlaceAttributeValue) r40.readParcelable(Place.class.getClassLoader());
        Place.BooleanPlaceAttributeValue r26 = (Place.BooleanPlaceAttributeValue) r40.readParcelable(Place.class.getClassLoader());
        Place.BooleanPlaceAttributeValue r27 = (Place.BooleanPlaceAttributeValue) r40.readParcelable(Place.class.getClassLoader());
        Place.BooleanPlaceAttributeValue r28 = (Place.BooleanPlaceAttributeValue) r40.readParcelable(Place.class.getClassLoader());
        Place.BooleanPlaceAttributeValue r29 = (Place.BooleanPlaceAttributeValue) r40.readParcelable(Place.class.getClassLoader());
        Place.BooleanPlaceAttributeValue r30 = (Place.BooleanPlaceAttributeValue) r40.readParcelable(Place.class.getClassLoader());
        Place.BooleanPlaceAttributeValue r31 = (Place.BooleanPlaceAttributeValue) r40.readParcelable(Place.class.getClassLoader());
        ArrayList r32 = r40.readArrayList(Place.class.getClassLoader());
        if (r40.readInt() != 0) goto L37;
        Integer r33 = Integer.valueOf(r40.readInt());
    L39:
        if (r40.readInt() != 0) goto L41;
        Integer r38 = Integer.valueOf(r40.readInt());
    L43:
        return new zzay(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r38, (LatLngBounds) r40.readParcelable(Place.class.getClassLoader()), (Uri) r40.readParcelable(Place.class.getClassLoader()), (Place.BooleanPlaceAttributeValue) r40.readParcelable(Place.class.getClassLoader()));
    L41:
        r38 = null;
        goto L43
    L37:
        r33 = null;
        goto L39
    L33:
        r21 = null;
        goto L34
    L29:
        r20 = null;
        goto L31
    L25:
        r17 = null;
        goto L26
    L21:
        r15 = null;
        goto L22
    L17:
        r13 = null;
        goto L18
    L13:
        r12 = null;
        goto L15
    L9:
        r11 = null;
        goto L11
    L5:
        r3 = null;
        goto L6
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new zzay[r1];
    }
}
