package com.facebook.ads.internal.util.parcelable;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: loaded from: classes2.dex */
@Nullsafe(Nullsafe.Mode.LOCAL)
public class WrappedParcelable implements Parcelable {
    public static final Parcelable.Creator<WrappedParcelable> CREATOR = null;

    @Nullable
    private final byte[] mParcelableBytes;

    class a implements Parcelable.Creator<WrappedParcelable> {
        a() {
        }

        public WrappedParcelable a(Parcel r2) {
            return new WrappedParcelable(r2);
        }

        public WrappedParcelable[] b(int r1) {
            return new WrappedParcelable[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ WrappedParcelable createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ WrappedParcelable[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    protected WrappedParcelable(Parcel r1) {
        this.mParcelableBytes = r1.createByteArray();
    }

    public WrappedParcelable(Parcelable r1) {
        this.mParcelableBytes = marshallParcelable(r1);
    }

    public WrappedParcelable(@Nullable byte[] r1) {
        this.mParcelableBytes = r1;
    }

    public static byte[] marshallParcelable(Parcelable r2) {
        Parcel r0 = Parcel.obtain();
        r0.writeParcelable(r2, 0);
        byte[] r3 = r0.marshall();
        r0.recycle();
        return r3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public Parcelable unwrap(ClassLoader r5) {
        Parcel r0 = Parcel.obtain();
        byte[] r1 = this.mParcelableBytes;
        if (r1 == null) goto L6;
        r0.unmarshall(r1, 0, r1.length);
        r0.setDataPosition(0);
        Parcelable r6 = r0.readParcelable(r5);
        r0.recycle();
        return r6;
    L6:
        return null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeByteArray(this.mParcelableBytes);
    }
}
