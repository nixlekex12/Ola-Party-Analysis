package com.facebook.ads.redexgen.X;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3E, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class C3E {
    public DataSetObserver A00;
    public final DataSetObservable A01;

    public abstract int A01();

    public abstract int A02(Object r1);

    public abstract Object A04(ViewGroup r1, int r2);

    public abstract void A07(ViewGroup r1, int r2, Object r3);

    public abstract boolean A08(View r1, Object r2);

    public C3E() {
        this.A01 = new DataSetObservable();
    }

    public final float A00(int r2) {
        return 1.0f;
    }

    public final Parcelable A03() {
        return null;
    }

    public final void A05() {
        monitor-enter(this);
        DataSetObserver r0 = this.A00;     // Catch: Throwable -> L9
        if (r0 == null) goto L6;
        r0.onChanged();     // Catch: Throwable -> L9
    L6:
        monitor-exit(this);     // Catch: Throwable -> L9
        this.A01.notifyChanged();
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public final void A06(DataSetObserver r2) {
        monitor-enter(this);
        this.A00 = r2;     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
