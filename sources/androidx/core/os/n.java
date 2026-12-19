package androidx.core.os;

import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public interface n<T> {
    T createFromParcel(Parcel r1, ClassLoader r2);

    T[] newArray(int r1);
}
