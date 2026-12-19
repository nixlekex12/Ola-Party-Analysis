package com.facebook.ads.internal.exoplayer2.thirdparty.drm;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.AbstractC3336Ha;
import com.facebook.ads.redexgen.X.BV;
import com.facebook.ads.redexgen.X.BW;
import com.facebook.ads.redexgen.X.C9W;
import com.facebook.ads.redexgen.X.IF;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class DrmInitData implements Comparator<SchemeData>, Parcelable {
    public static final Parcelable.Creator<DrmInitData> CREATOR = null;
    public int A00;
    public final int A01;
    public final String A02;
    public final SchemeData[] A03;

    public static final class SchemeData implements Parcelable {
        public static final Parcelable.Creator<SchemeData> CREATOR = null;
        public int A00;
        public final String A01;
        public final String A02;
        public final boolean A03;
        public final byte[] A04;
        public final UUID A05;

        static {
            CREATOR = new BW();
        }

        public SchemeData(Parcel r6) {
            this.A05 = new UUID(r6.readLong(), r6.readLong());
            this.A01 = r6.readString();
            this.A02 = r6.readString();
            this.A04 = r6.createByteArray();
            if (r6.readByte() == 0) goto L7;
            boolean r0 = true;
        L5:
            this.A03 = r0;
            return;
        L7:
            r0 = false;
            goto L5
        }

        public SchemeData(UUID r2, String r3, String r4, byte[] r5, boolean r6) {
            this.A05 = (UUID) AbstractC3336Ha.A01(r2);
            this.A01 = r3;
            this.A02 = (String) AbstractC3336Ha.A01(r4);
            this.A04 = r5;
            this.A03 = r6;
        }

        public SchemeData(UUID r2, String r3, byte[] r4) {
            this(r2, r3, r4, false);
        }

        public SchemeData(UUID r7, String r8, byte[] r9, boolean r10) {
            this(r7, null, r8, r9, r10);
        }

        public static /* synthetic */ UUID A00(SchemeData r0) {
            return r0.A05;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object r4) {
            if ((r4 instanceof SchemeData) == true) goto L6;
            return false;
        L6:
            if (r4 != this) goto L8;
            return true;
        L8:
            SchemeData r5 = (SchemeData) r4;
            if (IF.A0g(this.A01, r5.A01) == true) goto L11;
            return false;
        L11:
            if (IF.A0g(this.A02, r5.A02) == true) goto L13;
            return false;
        L13:
            if (IF.A0g(this.A05, r5.A05) == true) goto L15;
            return false;
        L15:
            if (Arrays.equals(this.A04, r5.A04) == false) goto L21;
            return true;
        L21:
            return false;
        }

        public final int hashCode() {
            if (this.A00 != 0) goto L9;
            int result = this.A05.hashCode();
            int r1 = result * 31;
            String r0 = this.A01;
            if (r0 != null) goto L10;
            int result2 = 0;
        L7:
            int result3 = (((r1 + result2) * 31) + this.A02.hashCode()) * 31;
            int result4 = Arrays.hashCode(this.A04);
            this.A00 = result3 + result4;
            goto L9
        L10:
            result2 = r0.hashCode();
        L9:
            return this.A00;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel r3, int r4) {
            r3.writeLong(this.A05.getMostSignificantBits());
            r3.writeLong(this.A05.getLeastSignificantBits());
            r3.writeString(this.A01);
            r3.writeString(this.A02);
            r3.writeByteArray(this.A04);
            r3.writeByte(this.A03 ? 1 : 0);
        }
    }

    static {
        CREATOR = new BV();
    }

    public DrmInitData(Parcel r2) {
        this.A02 = r2.readString();
        SchemeData[] r0 = (SchemeData[]) r2.createTypedArray(SchemeData.CREATOR);
        this.A03 = r0;
        this.A01 = r0.length;
    }

    public DrmInitData(String r2, boolean r3, SchemeData... r4) {
        this.A02 = r2;
        if (r3 == false) goto L5;
        r4 = (SchemeData[]) r4.clone();
    L5:
        Arrays.sort(r4, this);
        this.A03 = r4;
        this.A01 = r4.length;
    }

    public DrmInitData(String r2, SchemeData... r3) {
        this(r2, true, r3);
    }

    public DrmInitData(List<SchemeData> schemeDatas) {
        this(null, false, (SchemeData[]) schemeDatas.toArray(new SchemeData[schemeDatas.size()]));
    }

    public DrmInitData(SchemeData... r2) {
        this(null, r2);
    }

    private final int A00(SchemeData r3, SchemeData r4) {
        if (C9W.A04.equals(SchemeData.A00(r3)) == false) goto L11;
        if (C9W.A04.equals(SchemeData.A00(r4)) == false) goto L8;
        return 0;
    L8:
        return 1;
    L11:
        return SchemeData.A00(r3).compareTo(SchemeData.A00(r4));
    }

    public final SchemeData A01(int r2) {
        return this.A03[r2];
    }

    public final DrmInitData A02(String r4) {
        if (IF.A0g(this.A02, r4) == false) goto L6;
        return this;
    L6:
        return new DrmInitData(r4, false, this.A03);
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(SchemeData r2, SchemeData r3) {
        return A00(r2, r3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L9:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L9;
        DrmInitData r6 = (DrmInitData) r5;
        if (IF.A0g(this.A02, r6.A02) == true) goto L13;
    L15:
        return false;
    L13:
        if (Arrays.equals(this.A03, r6.A03) == false) goto L15;
        return true;
    }

    public final int hashCode() {
        if (this.A00 != 0) goto L9;
        String r0 = this.A02;
        if (r0 != null) goto L10;
        int result = 0;
    L7:
        int r1 = result * 31;
        int result2 = Arrays.hashCode(this.A03);
        this.A00 = r1 + result2;
        goto L9
    L10:
        result = r0.hashCode();
    L9:
        return this.A00;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        r3.writeString(this.A02);
        r3.writeTypedArray(this.A03, 0);
    }
}
