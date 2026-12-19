package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class ObservableChar extends b implements Parcelable, Serializable {
    public static final Parcelable.Creator<ObservableChar> CREATOR = null;
    static final long serialVersionUID = 1;
    private char mValue;

    class a implements Parcelable.Creator<ObservableChar> {
        a() {
        }

        public ObservableChar a(Parcel r2) {
            return new ObservableChar((char) r2.readInt());
        }

        public ObservableChar[] b(int r1) {
            return new ObservableChar[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ObservableChar createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ObservableChar[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public ObservableChar() {
    }

    public ObservableChar(char r1) {
        this.mValue = r1;
    }

    public ObservableChar(j... r1) {
        super(r1);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public char get() {
        return this.mValue;
    }

    public void set(char r2) {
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
