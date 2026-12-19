package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class ObservableBoolean extends b implements Parcelable, Serializable {
    public static final Parcelable.Creator<ObservableBoolean> CREATOR = null;
    static final long serialVersionUID = 1;
    private boolean mValue;

    class a implements Parcelable.Creator<ObservableBoolean> {
        a() {
        }

        public ObservableBoolean a(Parcel r3) {
            boolean r1 = true;
            if (r3.readInt() == 1) goto L7;
            r1 = false;
        L7:
            return new ObservableBoolean(r1);
        }

        public ObservableBoolean[] b(int r1) {
            return new ObservableBoolean[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ObservableBoolean createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ObservableBoolean[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public ObservableBoolean() {
    }

    public ObservableBoolean(boolean r1) {
        this.mValue = r1;
    }

    public ObservableBoolean(j... r1) {
        super(r1);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean get() {
        return this.mValue;
    }

    public void set(boolean r2) {
        if (r2 == this.mValue) goto L6;
        this.mValue = r2;
        notifyChange();
        return;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeInt(this.mValue ? 1 : 0);
    }
}
