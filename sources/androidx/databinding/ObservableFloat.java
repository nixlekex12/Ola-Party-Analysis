package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class ObservableFloat extends b implements Parcelable, Serializable {
    public static final Parcelable.Creator<ObservableFloat> CREATOR = null;
    static final long serialVersionUID = 1;
    private float mValue;

    class a implements Parcelable.Creator<ObservableFloat> {
        a() {
        }

        public ObservableFloat a(Parcel r2) {
            return new ObservableFloat(r2.readFloat());
        }

        public ObservableFloat[] b(int r1) {
            return new ObservableFloat[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ObservableFloat createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ObservableFloat[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public ObservableFloat() {
    }

    public ObservableFloat(float r1) {
        this.mValue = r1;
    }

    public ObservableFloat(j... r1) {
        super(r1);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float get() {
        return this.mValue;
    }

    public void set(float r2) {
        if (r2 == this.mValue) goto L6;
        this.mValue = r2;
        notifyChange();
        return;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeFloat(this.mValue);
    }
}
