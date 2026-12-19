package com.applovin.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.framework.common.ContainerUtils;

/* JADX INFO: loaded from: classes.dex */
public final class er implements we.b {
    public static final Parcelable.Creator<er> CREATOR = null;
    public final String a;
    public final String b;

    class a implements Parcelable.Creator {
        a() {
        }

        public er a(Parcel r2) {
            return new er(r2);
        }

        public er[] a(int r1) {
            return new er[r1];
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

    er(Parcel r2) {
        this.a = (String) yp.a(r2.readString());
        this.b = (String) yp.a(r2.readString());
    }

    public er(String r1, String r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // com.applovin.impl.we.b
    public void a(qd.b r4) {
        String r0 = this.a;
        r0.hashCode();
        byte r2 = -1;
        switch(r0.hashCode()) {
            case 62359119: goto L22;
            case 79833656: goto L18;
            case 428414940: goto L14;
            case 1746739798: goto L10;
            case 1939198791: goto L6;
            default: goto L25;
        };
    L25:
        switch(r2) {
            case 0: goto L31;
            case 1: goto L30;
            case 2: goto L29;
            case 3: goto L28;
            case 4: goto L27;
            default: goto L37;
        };
    L27:
        r4.c(this.b);
        return;
    L28:
        r4.a(this.b);
        return;
    L29:
        r4.g(this.b);
        return;
    L30:
        r4.k(this.b);
        return;
    L31:
        r4.b(this.b);
        return;
    L37:
        return;
    L6:
        if (r0.equals("ARTIST") == false) goto L25;
        r2 = 4;
        goto L25
    L10:
        if (r0.equals("ALBUMARTIST") == false) goto L25;
        r2 = 3;
        goto L25
    L14:
        if (r0.equals("DESCRIPTION") == false) goto L25;
        r2 = 2;
        goto L25
    L18:
        if (r0.equals("TITLE") == false) goto L25;
        r2 = 1;
        goto L25
    L22:
        if (r0.equals("ALBUM") == false) goto L25;
        r2 = 0;
        goto L25
    }

    @Override // com.applovin.impl.we.b
    public /* synthetic */ byte[] a() {
        return f90.b(this);
    }

    @Override // com.applovin.impl.we.b
    public /* synthetic */ d9 b() {
        return f90.c(this);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L17:
        return false;
    L8:
        if (er.class != r5.getClass()) goto L17;
        er r6 = (er) r5;
        if (this.a.equals(r6.a) == true) goto L13;
    L15:
        return false;
    L13:
        if (this.b.equals(r6.b) == false) goto L15;
        return true;
    }

    public int hashCode() {
        return ((this.a.hashCode() + 527) * 31) + this.b.hashCode();
    }

    public String toString() {
        return "VC: " + this.a + ContainerUtils.KEY_VALUE_DELIMITER + this.b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeString(this.a);
        r1.writeString(this.b);
    }
}
