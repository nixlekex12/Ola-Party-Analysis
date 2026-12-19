package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class ObservableLong extends b implements Parcelable, Serializable {
    public static final Parcelable.Creator<ObservableLong> CREATOR = null;
    static final long serialVersionUID = 1;
    private long mValue;

    class a implements Parcelable.Creator<ObservableLong> {
        a() {
        }

        public ObservableLong a(Parcel r4) {
            return new ObservableLong(r4.readLong());
        }

        public ObservableLong[] b(int r1) {
            return new ObservableLong[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ObservableLong createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ObservableLong[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public ObservableLong() {
    }

    public ObservableLong(long r1) {
        this.mValue = r1;
    }

    public ObservableLong(j... r1) {
        super(r1);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long get() {
        return this.mValue;
    }

    public void set(long r4) {
        if (r4 == this.mValue) goto L6;
        this.mValue = r4;
        notifyChange();
        return;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeLong(this.mValue);
    }
}
