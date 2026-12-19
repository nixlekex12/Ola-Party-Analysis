package com.applovin.impl;

import android.os.Bundle;
import android.os.Parcel;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a5 {
    public a5() {
    }

    public ab a(byte[] r4) {
        Parcel r0 = Parcel.obtain();
        r0.unmarshall(r4, 0, r4.length);
        r0.setDataPosition(0);
        Bundle r5 = r0.readBundle(Bundle.class.getClassLoader());
        r0.recycle();
        ArrayList r6 = (ArrayList) a1.a(r5.getParcelableArrayList("c"));
        return n2.a(z4.t, r6);
    }
}
