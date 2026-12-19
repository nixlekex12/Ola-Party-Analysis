package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import java.io.Serializable;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class LR {
    public static Serializable A00(byte[] r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        Parcel r2 = Parcel.obtain();
        r2.unmarshall(r3, 0, r3.length);
        r2.setDataPosition(0);
        Serializable r0 = r2.readSerializable();
        r2.recycle();
        return r0;
    }

    public static byte[] A01(Serializable r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        Parcel r1 = Parcel.obtain();
        r1.writeSerializable(r2);
        byte[] r0 = r1.marshall();
        r1.recycle();
        return r0;
    }
}
