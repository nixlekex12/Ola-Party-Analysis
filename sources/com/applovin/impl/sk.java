package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class sk extends pk {
    public static final Parcelable.Creator<sk> CREATOR = null;

    class a implements Parcelable.Creator {
        a() {
        }

        public sk a(Parcel r1) {
            return new sk();
        }

        public sk[] a(int r1) {
            return new sk[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ Object createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ Object[] newArray(int r1) {
            return a(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public sk() {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
    }
}
