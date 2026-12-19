package com.yy.hiyo.channel.base.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class SameCityInfo implements Serializable {

    @Nullable
    private String city;

    @Nullable
    private String country;

    @Nullable
    private String location;

    @Nullable
    private String locationTude;

    public SameCityInfo(@Nullable String r1, @Nullable String r2, @Nullable String r3, @Nullable String r4) {
        this.locationTude = r1;
        this.country = r2;
        this.city = r3;
        this.location = r4;
    }

    public static /* synthetic */ SameCityInfo copy$default(SameCityInfo r0, String r1, String r2, String r3, String r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = r0.locationTude;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = r0.country;
    L9:
        if ((r5 & 4) == 0) goto L12;
        r3 = r0.city;
    L12:
        if ((r5 & 8) == 0) goto L15;
        r4 = r0.location;
    L15:
        return r0.copy(r1, r2, r3, r4);
    }

    @Nullable
    public final String component1() {
        return this.locationTude;
    }

    @Nullable
    public final String component2() {
        return this.country;
    }

    @Nullable
    public final String component3() {
        return this.city;
    }

    @Nullable
    public final String component4() {
        return this.location;
    }

    @NotNull
    public final SameCityInfo copy(@Nullable String r2, @Nullable String r3, @Nullable String r4, @Nullable String r5) {
        return new SameCityInfo(r2, r3, r4, r5);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof SameCityInfo) == true) goto L8;
        return false;
    L8:
        SameCityInfo r6 = (SameCityInfo) r5;
        if (Intrinsics.c(this.locationTude, r6.locationTude) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.country, r6.country) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.city, r6.city) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.location, r6.location) == true) goto L20;
        return false;
    L20:
        return true;
    }

    @Nullable
    public final String getCity() {
        return this.city;
    }

    @Nullable
    public final String getCountry() {
        return this.country;
    }

    @Nullable
    public final String getLocation() {
        return this.location;
    }

    @Nullable
    public final String getLocationTude() {
        return this.locationTude;
    }

    public int hashCode() {
        String r0 = this.locationTude;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = r2 * 31;
        String r4 = this.country;
        if (r4 != null) goto L9;
        int r5 = 0;
    L10:
        int r6 = (r3 + r5) * 31;
        String r7 = this.city;
        if (r7 != null) goto L13;
        int r8 = 0;
    L14:
        int r9 = (r6 + r8) * 31;
        String r10 = this.location;
        if (r10 == null) goto L19;
        r1 = r10.hashCode();
    L19:
        return r9 + r1;
    L13:
        r8 = r7.hashCode();
        goto L14
    L9:
        r5 = r4.hashCode();
        goto L10
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    public final void setCity(@Nullable String r1) {
        this.city = r1;
    }

    public final void setCountry(@Nullable String r1) {
        this.country = r1;
    }

    public final void setLocation(@Nullable String r1) {
        this.location = r1;
    }

    public final void setLocationTude(@Nullable String r1) {
        this.locationTude = r1;
    }

    @NotNull
    public String toString() {
        return "SameCityInfo(locationTude=" + this.locationTude + ", country=" + this.country + ", city=" + this.city + ", location=" + this.location + ')';
    }
}
