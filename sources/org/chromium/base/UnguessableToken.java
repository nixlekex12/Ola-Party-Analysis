package org.chromium.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import org.chromium.base.annotations.CalledByNative;

/* JADX INFO: loaded from: classes10.dex */
public class UnguessableToken implements Parcelable {
    public static final Parcelable.Creator<UnguessableToken> CREATOR = null;
    private final long mHigh;
    private final long mLow;

    class a implements Parcelable.Creator<UnguessableToken> {
        a() {
        }

        public UnguessableToken a(Parcel r8) {
            long r1 = r8.readLong();
            long r3 = r8.readLong();
            if (r1 != 0) goto L5;
            return null;
        L5:
            if (r3 != 0) goto L8;
            return null;
        L8:
            return new UnguessableToken(r1, r3, null);
        }

        public UnguessableToken[] b(int r1) {
            return new UnguessableToken[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ UnguessableToken createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ UnguessableToken[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    private UnguessableToken(long r1, long r3) {
        this.mHigh = r1;
        this.mLow = r3;
    }

    /* synthetic */ UnguessableToken(long r1, long r3, a r5) {
        this(r1, r3);
    }

    @CalledByNative
    private static UnguessableToken create(long r1, long r3) {
        return new UnguessableToken(r1, r3);
    }

    @CalledByNative
    private UnguessableToken parcelAndUnparcelForTesting() {
        Parcel r0 = Parcel.obtain();
        writeToParcel(r0, 0);
        r0.setDataPosition(0);
        UnguessableToken r1 = CREATOR.createFromParcel(r0);
        r0.recycle();
        return r1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object r7) {
        if (r7 != null) goto L5;
        return false;
    L5:
        if (getClass() != r7.getClass()) goto L16;
        UnguessableToken r8 = (UnguessableToken) r7;
        if (r8.mHigh == this.mHigh) goto L10;
        return false;
    L10:
        if (r8.mLow != this.mLow) goto L15;
        return true;
    L15:
        return false;
    L16:
        return false;
    }

    @CalledByNative
    public long getHighForSerialization() {
        return this.mHigh;
    }

    @CalledByNative
    public long getLowForSerialization() {
        return this.mLow;
    }

    public int hashCode() {
        long r0 = this.mLow;
        int r1 = (int) (r0 ^ (r0 >>> 32));
        long r3 = this.mHigh;
        int r2 = r1 * 31;
        return r2 + ((int) (r3 ^ (r3 >>> 32)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeLong(this.mHigh);
        r3.writeLong(this.mLow);
    }
}
