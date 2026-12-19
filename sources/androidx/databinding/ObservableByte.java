package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class ObservableByte extends b implements Parcelable, Serializable {
    public static final Parcelable.Creator<ObservableByte> CREATOR = null;
    static final long serialVersionUID = 1;
    private byte mValue;

    class a implements Parcelable.Creator<ObservableByte> {
        a() {
        }

        public ObservableByte a(Parcel r2) {
            return new ObservableByte(r2.readByte());
        }

        public ObservableByte[] b(int r1) {
            return new ObservableByte[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ObservableByte createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ObservableByte[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public ObservableByte() {
    }

    public ObservableByte(byte r1) {
        this.mValue = r1;
    }

    public ObservableByte(j... r1) {
        super(r1);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public byte get() {
        return this.mValue;
    }

    public void set(byte r2) {
        if (r2 == this.mValue) goto L6;
        this.mValue = r2;
        notifyChange();
        return;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeByte(this.mValue);
    }
}
