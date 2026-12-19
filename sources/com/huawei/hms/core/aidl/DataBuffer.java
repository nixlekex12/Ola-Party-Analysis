package com.huawei.hms.core.aidl;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public class DataBuffer implements Parcelable {
    public static final Parcelable.Creator<DataBuffer> CREATOR = null;
    public String URI;
    private int a;
    private Bundle b;
    public Bundle header;

    static class a implements Parcelable.Creator<DataBuffer> {
        a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DataBuffer createFromParcel(Parcel r3) {
            return new DataBuffer(r3, null);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ DataBuffer createFromParcel(Parcel r1) {
            return createFromParcel(r1);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DataBuffer[] newArray(int r1) {
            return new DataBuffer[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ DataBuffer[] newArray(int r1) {
            return newArray(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public DataBuffer() {
        this.header = null;
        this.a = 1;
        this.b = null;
    }

    private DataBuffer(Parcel r3) {
        this.header = null;
        this.a = 1;
        this.b = null;
        a(r3);
    }

    /* synthetic */ DataBuffer(Parcel r1, a r2) {
        this(r1);
    }

    public DataBuffer(String r3) {
        this.header = null;
        this.a = 1;
        this.b = null;
        this.URI = r3;
    }

    public DataBuffer(String r2, int r3) {
        this.header = null;
        this.b = null;
        this.URI = r2;
        this.a = r3;
    }

    private static ClassLoader a(Class r0) {
        return r0.getClassLoader();
    }

    private void a(Parcel r2) {
        this.a = r2.readInt();
        this.URI = r2.readString();
        this.header = r2.readBundle(a(Bundle.class));
        this.b = r2.readBundle(a(Bundle.class));
    }

    public DataBuffer addBody(Bundle r1) {
        this.b = r1;
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Bundle getBody() {
        return this.b;
    }

    public int getBodySize() {
        if (this.b != null) goto L5;
        return 0;
    L5:
        return 1;
    }

    public int getProtocol() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeInt(this.a);
        r1.writeString(this.URI);
        r1.writeBundle(this.header);
        r1.writeBundle(this.b);
    }
}
