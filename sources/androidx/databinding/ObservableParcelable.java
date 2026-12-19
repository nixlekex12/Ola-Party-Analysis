package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class ObservableParcelable<T extends Parcelable> extends ObservableField<T> implements Parcelable {
    public static final Parcelable.Creator<ObservableParcelable> CREATOR = null;
    static final long serialVersionUID = 1;

    class a implements Parcelable.Creator<ObservableParcelable> {
        a() {
        }

        public ObservableParcelable a(Parcel r3) {
            return new ObservableParcelable(r3.readParcelable(getClass().getClassLoader()));
        }

        public ObservableParcelable[] b(int r1) {
            return new ObservableParcelable[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ObservableParcelable createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ObservableParcelable[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public ObservableParcelable() {
    }

    public ObservableParcelable(T r1) {
        super(r1);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r2, int r3) {
        r2.writeParcelable(get(), 0);
    }
}
