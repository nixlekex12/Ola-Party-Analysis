package com.google.android.libraries.places.api.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzay extends zzt {
    public static final Parcelable.Creator<zzay> CREATOR = null;

    static {
        CREATOR = new zzax();
    }

    zzay(@Nullable String r1, @Nullable AddressComponents r2, @Nullable List r3, @Nullable Place.BusinessStatus r4, Place.BooleanPlaceAttributeValue r5, @Nullable OpeningHours r6, Place.BooleanPlaceAttributeValue r7, Place.BooleanPlaceAttributeValue r8, @Nullable Integer r9, @Nullable String r10, @Nullable String r11, @Nullable LatLng r12, @Nullable String r13, @Nullable OpeningHours r14, @Nullable String r15, @Nullable List r16, @Nullable PlusCode r17, @Nullable Integer r18, @Nullable Double r19, Place.BooleanPlaceAttributeValue r20, @Nullable List r21, Place.BooleanPlaceAttributeValue r22, Place.BooleanPlaceAttributeValue r23, Place.BooleanPlaceAttributeValue r24, Place.BooleanPlaceAttributeValue r25, Place.BooleanPlaceAttributeValue r26, Place.BooleanPlaceAttributeValue r27, Place.BooleanPlaceAttributeValue r28, Place.BooleanPlaceAttributeValue r29, @Nullable List r30, @Nullable Integer r31, @Nullable Integer r32, @Nullable LatLngBounds r33, @Nullable Uri r34, Place.BooleanPlaceAttributeValue r35) {
        super(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        if (getAddress() != null) goto L5;
        r6.writeInt(1);
    L6:
        r6.writeParcelable(getAddressComponents(), r7);
        r6.writeList(getAttributions());
        r6.writeParcelable(getBusinessStatus(), r7);
        r6.writeParcelable(getCurbsidePickup(), r7);
        r6.writeParcelable(getCurrentOpeningHours(), r7);
        r6.writeParcelable(getDelivery(), r7);
        r6.writeParcelable(getDineIn(), r7);
        if (getIconBackgroundColor() != null) goto L9;
        r6.writeInt(1);
    L11:
        if (getIconUrl() != null) goto L13;
        r6.writeInt(1);
    L15:
        if (getId() != null) goto L17;
        r6.writeInt(1);
    L18:
        r6.writeParcelable(getLatLng(), r7);
        if (getName() != null) goto L21;
        r6.writeInt(1);
    L22:
        r6.writeParcelable(getOpeningHours(), r7);
        if (getPhoneNumber() != null) goto L25;
        r6.writeInt(1);
    L26:
        r6.writeList(getPhotoMetadatas());
        r6.writeParcelable(getPlusCode(), r7);
        if (getPriceLevel() != null) goto L29;
        r6.writeInt(1);
    L31:
        if (getRating() != null) goto L33;
        r6.writeInt(1);
    L34:
        r6.writeParcelable(getReservable(), r7);
        r6.writeList(getSecondaryOpeningHours());
        r6.writeParcelable(getServesBeer(), r7);
        r6.writeParcelable(getServesBreakfast(), r7);
        r6.writeParcelable(getServesBrunch(), r7);
        r6.writeParcelable(getServesDinner(), r7);
        r6.writeParcelable(getServesLunch(), r7);
        r6.writeParcelable(getServesVegetarianFood(), r7);
        r6.writeParcelable(getServesWine(), r7);
        r6.writeParcelable(getTakeout(), r7);
        r6.writeList(getTypes());
        if (getUserRatingsTotal() != null) goto L37;
        r6.writeInt(1);
    L39:
        if (getUtcOffsetMinutes() != null) goto L41;
        r6.writeInt(1);
    L42:
        r6.writeParcelable(getViewport(), r7);
        r6.writeParcelable(getWebsiteUri(), r7);
        r6.writeParcelable(getWheelchairAccessibleEntrance(), r7);
        return;
    L41:
        r6.writeInt(0);
        r6.writeInt(getUtcOffsetMinutes().intValue());
        goto L42
    L37:
        r6.writeInt(0);
        r6.writeInt(getUserRatingsTotal().intValue());
        goto L39
    L33:
        r6.writeInt(0);
        r6.writeDouble(getRating().doubleValue());
        goto L34
    L29:
        r6.writeInt(0);
        r6.writeInt(getPriceLevel().intValue());
        goto L31
    L25:
        r6.writeInt(0);
        r6.writeString(getPhoneNumber());
        goto L26
    L21:
        r6.writeInt(0);
        r6.writeString(getName());
        goto L22
    L17:
        r6.writeInt(0);
        r6.writeString(getId());
        goto L18
    L13:
        r6.writeInt(0);
        r6.writeString(getIconUrl());
        goto L15
    L9:
        r6.writeInt(0);
        r6.writeInt(getIconBackgroundColor().intValue());
        goto L11
    L5:
        r6.writeInt(0);
        r6.writeString(getAddress());
        goto L6
    }
}
