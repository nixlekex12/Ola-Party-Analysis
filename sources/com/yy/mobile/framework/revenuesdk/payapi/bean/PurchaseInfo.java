package com.yy.mobile.framework.revenuesdk.payapi.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.yy.mobile.framework.revenuesdk.baseapi.RevenuePurchaseState;

/* JADX INFO: loaded from: classes10.dex */
public class PurchaseInfo implements Parcelable {
    public static final Parcelable.Creator<PurchaseInfo> CREATOR = null;
    public final String data;
    public RevenuePurchaseState revenuePurchaseState;
    public final String signature;

    class a implements Parcelable.Creator<PurchaseInfo> {
        a() {
        }

        public PurchaseInfo a(Parcel r2) {
            return new PurchaseInfo(r2);
        }

        public PurchaseInfo[] b(int r1) {
            return new PurchaseInfo[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ PurchaseInfo createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ PurchaseInfo[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public PurchaseInfo() {
        this("", "", RevenuePurchaseState.UNSPECIFIED_STATE);
    }

    protected PurchaseInfo(Parcel r2) {
        this.revenuePurchaseState = RevenuePurchaseState.UNSPECIFIED_STATE;
        this.data = r2.readString();
        this.signature = r2.readString();
    }

    public PurchaseInfo(String r2, String r3) {
        this(r2, r3, RevenuePurchaseState.UNSPECIFIED_STATE);
    }

    public PurchaseInfo(String r2, String r3, RevenuePurchaseState r4) {
        RevenuePurchaseState r0 = RevenuePurchaseState.UNSPECIFIED_STATE;
        this.data = r2;
        this.signature = r3;
        this.revenuePurchaseState = r4;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "PurchaseInfo{data='" + this.data + "', signature='" + this.signature + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeString(this.data);
        r1.writeString(this.signature);
    }
}
