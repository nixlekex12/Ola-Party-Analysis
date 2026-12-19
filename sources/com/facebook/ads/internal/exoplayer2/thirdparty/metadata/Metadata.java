package com.facebook.ads.internal.exoplayer2.thirdparty.metadata;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.DT;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class Metadata implements Parcelable {
    public static final Parcelable.Creator<Metadata> CREATOR = null;
    public final Entry[] A00;

    public interface Entry extends Parcelable {
    }

    static {
        CREATOR = new DT();
    }

    public Metadata(Parcel r4) {
        this.A00 = new Entry[r4.readInt()];
        int r2 = 0;
    L3:
        Entry[] r1 = this.A00;
        int i = r1.length;
        if (r2 >= i) goto L6;
        r1[r2] = (Entry) r4.readParcelable(Entry.class.getClassLoader());
        r2 = r2 + 1;
        goto L3
    }

    public Metadata(List<? extends Entry> entries) {
        if (entries == null) goto L6;
        Entry[] r0 = new Entry[entries.size()];
        this.A00 = r0;
        entries.toArray(r0);
        return;
    L6:
        this.A00 = new Entry[0];
    }

    public Metadata(Entry... r2) {
        if (r2 != null) goto L5;
        r2 = new Entry[0];
    L5:
        this.A00 = r2;
    }

    public final int A00() {
        return this.A00.length;
    }

    public final Entry A01(int r2) {
        return this.A00[r2];
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object r3) {
        if (this != r3) goto L5;
        return true;
    L5:
        if (r3 != null) goto L7;
        return false;
    L7:
        if (getClass() == r3.getClass()) goto L11;
        return false;
    L11:
        return Arrays.equals(this.A00, ((Metadata) r3).A00);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.A00);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        r6.writeInt(this.A00.length);
        Entry[] r4 = this.A00;
        int r3 = r4.length;
        int r1 = 0;
    L3:
        if (r1 >= r3) goto L5;
        r6.writeParcelable(r4[r1], 0);
        r1 = r1 + 1;
        goto L3
    }
}
