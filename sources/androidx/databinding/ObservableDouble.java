package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class ObservableDouble extends b implements Parcelable, Serializable {
    public static final Parcelable.Creator<ObservableDouble> CREATOR = null;
    static final long serialVersionUID = 1;
    private double mValue;

    class a implements Parcelable.Creator<ObservableDouble> {
        a() {
        }

        public ObservableDouble a(Parcel r4) {
            return new ObservableDouble(r4.readDouble());
        }

        public ObservableDouble[] b(int r1) {
            return new ObservableDouble[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ObservableDouble createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ObservableDouble[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public ObservableDouble() {
    }

    public ObservableDouble(double r1) {
        this.mValue = r1;
    }

    public ObservableDouble(j... r1) {
        super(r1);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public double get() {
        return this.mValue;
    }

    public void set(double r4) {
        if (r4 == this.mValue) goto L6;
        this.mValue = r4;
        notifyChange();
        return;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeDouble(this.mValue);
    }
}
