package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class ObservableShort extends b implements Parcelable, Serializable {
    public static final Parcelable.Creator<ObservableShort> CREATOR = null;
    static final long serialVersionUID = 1;
    private short mValue;

    class a implements Parcelable.Creator<ObservableShort> {
        a() {
        }

        public ObservableShort a(Parcel r2) {
            return new ObservableShort((short) r2.readInt());
        }

        public ObservableShort[] b(int r1) {
            return new ObservableShort[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ObservableShort createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ObservableShort[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public ObservableShort() {
    }

    public ObservableShort(short r1) {
        this.mValue = r1;
    }

    public ObservableShort(j... r1) {
        super(r1);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public short get() {
        return this.mValue;
    }

    public void set(short r2) {
        if (r2 == this.mValue) goto L6;
        this.mValue = r2;
        notifyChange();
        return;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeInt(this.mValue);
    }
}
