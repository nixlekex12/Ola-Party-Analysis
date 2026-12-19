package com.facebook.ads.internal.exoplayer2.thirdparty.source;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.FL;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class TrackGroupArray implements Parcelable {
    public static String[] A03;
    public static final TrackGroupArray A04 = null;
    public static final Parcelable.Creator<TrackGroupArray> CREATOR = null;
    public int A00;
    public final int A01;
    public final TrackGroup[] A02;

    static {
        A03 = new String[]{"CPEwG9kX5jD", "BuT4NFhECA4LIoxcibTyV2rTxW8D7NsJ", "VLvhUNyYrf820yvuRBkPHRPWgKLlpjnS", "oxeVMxvuq0fQP8O4UP99i7KUs83wljn7", "ullnJTMWkmSfBc1cpn0n9HDTgALaYzbW", "uWsPmZUlFuxS4B4B7078xNnndmjfetpu", "kBzYEJnvMy4hYPMlsmjxFp4F3Gjj42", "O4Dh4XK1VBS6gYYO8yxgdHKR7TJnBRof"};
        A04 = new TrackGroupArray(new TrackGroup[0]);
        CREATOR = new FL();
    }

    public TrackGroupArray(Parcel r4) {
        int r0 = r4.readInt();
        this.A01 = r0;
        this.A02 = new TrackGroup[r0];
        int r2 = 0;
    L3:
        int i = this.A01;
        if (r2 >= i) goto L6;
        this.A02[r2] = (TrackGroup) r4.readParcelable(TrackGroup.class.getClassLoader());
        r2 = r2 + 1;
        goto L3
    }

    public TrackGroupArray(TrackGroup... r2) {
        this.A02 = r2;
        this.A01 = r2.length;
    }

    public final int A00(TrackGroup r5) {
        int r1 = 0;
    L3:
        int i = this.A01;
        if (r1 >= i) goto L10;
        if (this.A02[r1] == r5) goto L7;
        r1 = r1 + 1;
        goto L3
    L7:
        return r1;
    L10:
        if (A03[6].length() != 30) goto L12;
        A03[0] = "RV";
        return -1;
    L12:
        throw new RuntimeException();
    }

    public final TrackGroup A01(int r2) {
        return this.A02[r2];
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L9:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L9;
        TrackGroupArray r6 = (TrackGroupArray) r5;
        if (this.A01 == r6.A01) goto L13;
    L15:
        return false;
    L13:
        if (Arrays.equals(this.A02, r6.A02) == false) goto L15;
        return true;
    }

    public final int hashCode() {
        if (this.A00 != 0) goto L6;
        this.A00 = Arrays.hashCode(this.A02);
    L6:
        return this.A00;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        r4.writeInt(this.A01);
        int r2 = 0;
    L3:
        int i = this.A01;
        if (r2 >= i) goto L6;
        r4.writeParcelable(this.A02[r2], 0);
        r2 = r2 + 1;
        goto L3
    }
}
