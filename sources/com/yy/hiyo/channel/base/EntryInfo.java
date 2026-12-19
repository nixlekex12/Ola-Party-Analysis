package com.yy.hiyo.channel.base;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class EntryInfo implements Parcelable {

    @NotNull
    public static final a CREATOR = null;

    @NotNull
    private FirstEntType firstEntType;

    @Nullable
    private String secondEntType;

    @Nullable
    private String thirdEntType;

    public static final class a implements Parcelable.Creator<EntryInfo> {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public EntryInfo a(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "parcel");
            return new EntryInfo(r2);
        }

        @NotNull
        public EntryInfo[] b(int r1) {
            return new EntryInfo[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ EntryInfo createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ EntryInfo[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a(null);
    }

    public EntryInfo(@NotNull Parcel r3) {
        Intrinsics.checkNotNullParameter(r3, "parcel");
        this(FirstEntType.values()[r3.readInt()], r3.readString(), r3.readString());
    }

    public EntryInfo(@NotNull FirstEntType r2, @Nullable String r3, @Nullable String r4) {
        Intrinsics.checkNotNullParameter(r2, "firstEntType");
        this.firstEntType = r2;
        this.secondEntType = r3;
        this.thirdEntType = r4;
    }

    public /* synthetic */ EntryInfo(FirstEntType r2, String r3, String r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L6;
        r3 = null;
    L6:
        if ((r5 & 4) == 0) goto L8;
        r4 = null;
    L8:
        this(r2, r3, r4);
    }

    public static /* synthetic */ EntryInfo copy$default(EntryInfo r0, FirstEntType r1, String r2, String r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.firstEntType;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r0.secondEntType;
    L9:
        if ((r4 & 4) == 0) goto L12;
        r3 = r0.thirdEntType;
    L12:
        return r0.copy(r1, r2, r3);
    }

    @NotNull
    public final FirstEntType component1() {
        return this.firstEntType;
    }

    @Nullable
    public final String component2() {
        return this.secondEntType;
    }

    @Nullable
    public final String component3() {
        return this.thirdEntType;
    }

    @NotNull
    public final EntryInfo copy(@NotNull FirstEntType r2, @Nullable String r3, @Nullable String r4) {
        Intrinsics.checkNotNullParameter(r2, "firstEntType");
        return new EntryInfo(r2, r3, r4);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof EntryInfo) == true) goto L8;
        return false;
    L8:
        EntryInfo r6 = (EntryInfo) r5;
        if (this.firstEntType == r6.firstEntType) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.secondEntType, r6.secondEntType) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.thirdEntType, r6.thirdEntType) == true) goto L17;
        return false;
    L17:
        return true;
    }

    @NotNull
    public final FirstEntType getFirstEntType() {
        return this.firstEntType;
    }

    @Nullable
    public final String getSecondEntType() {
        return this.secondEntType;
    }

    @Nullable
    public final String getThirdEntType() {
        return this.thirdEntType;
    }

    public int hashCode() {
        int r0 = this.firstEntType.hashCode() * 31;
        String r1 = this.secondEntType;
        int r2 = 0;
        if (r1 != null) goto L5;
        int r3 = 0;
    L6:
        int r4 = (r0 + r3) * 31;
        String r5 = this.thirdEntType;
        if (r5 == null) goto L11;
        r2 = r5.hashCode();
    L11:
        return r4 + r2;
    L5:
        r3 = r1.hashCode();
        goto L6
    }

    public final void setFirstEntType(@NotNull FirstEntType r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.firstEntType = r2;
    }

    public final void setSecondEntType(@Nullable String r1) {
        this.secondEntType = r1;
    }

    public final void setThirdEntType(@Nullable String r1) {
        this.thirdEntType = r1;
    }

    @NotNull
    public String toString() {
        return "EntryInfo(firstEntType=" + this.firstEntType + ", secondEntType=" + this.secondEntType + ", thirdEntType=" + this.thirdEntType + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "parcel");
        r1.writeInt(this.firstEntType.ordinal());
        r1.writeString(this.secondEntType);
        r1.writeString(this.thirdEntType);
    }
}
