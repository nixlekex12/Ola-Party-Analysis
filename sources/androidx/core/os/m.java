package androidx.core.os;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class m {

    static class a<T> implements Parcelable.ClassLoaderCreator<T> {
        private final n<T> a;

        a(n<T> r1) {
            this.a = r1;
        }

        @Override // android.os.Parcelable.Creator
        public T createFromParcel(Parcel r3) {
            return this.a.createFromParcel(r3, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        public T createFromParcel(Parcel r2, ClassLoader r3) {
            return this.a.createFromParcel(r2, r3);
        }

        @Override // android.os.Parcelable.Creator
        public T[] newArray(int r2) {
            return this.a.newArray(r2);
        }
    }

    @Deprecated
    public static <T> Parcelable.Creator<T> a(n<T> r1) {
        return new a(r1);
    }
}
