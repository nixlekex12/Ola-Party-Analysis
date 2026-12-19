package com.linecorp.linesdk;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class LineAccessToken implements Parcelable {
    public static final Parcelable.Creator<LineAccessToken> CREATOR = null;

    @NonNull
    private final String accessToken;
    private final long expiresInMillis;
    private final long issuedClientTimeMillis;

    static class a implements Parcelable.Creator<LineAccessToken> {
        a() {
        }

        public final LineAccessToken a(Parcel r3) {
            return new LineAccessToken(r3, null);
        }

        public final LineAccessToken[] b(int r1) {
            return new LineAccessToken[r1];
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ LineAccessToken createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ LineAccessToken[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    private LineAccessToken(@NonNull Parcel r3) {
        this.accessToken = r3.readString();
        this.expiresInMillis = r3.readLong();
        this.issuedClientTimeMillis = r3.readLong();
    }

    /* synthetic */ LineAccessToken(Parcel r1, a r2) {
        this(r1);
    }

    public LineAccessToken(@NonNull String r1, long r2, long r4) {
        this.accessToken = r1;
        this.expiresInMillis = r2;
        this.issuedClientTimeMillis = r4;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L18:
        return false;
    L8:
        if (getClass() != r7.getClass()) goto L18;
        LineAccessToken r8 = (LineAccessToken) r7;
        if (this.expiresInMillis == r8.expiresInMillis) goto L14;
        return false;
    L14:
        if (this.issuedClientTimeMillis == r8.issuedClientTimeMillis) goto L17;
        return false;
    L17:
        return this.accessToken.equals(r8.accessToken);
    }

    @NonNull
    public String getAccessToken() {
        return this.accessToken;
    }

    public long getEstimatedExpirationTimeMillis() {
        return getIssuedClientTimeMillis() + getExpiresInMillis();
    }

    public long getExpiresInMillis() {
        return this.expiresInMillis;
    }

    public long getIssuedClientTimeMillis() {
        return this.issuedClientTimeMillis;
    }

    public int hashCode() {
        int r0 = this.accessToken.hashCode() * 31;
        long r1 = this.expiresInMillis;
        int r2 = (r0 + ((int) (r1 ^ (r1 >>> 32)))) * 31;
        long r3 = this.issuedClientTimeMillis;
        return r2 + ((int) (r3 ^ (r3 >>> 32)));
    }

    public String toString() {
        return "LineAccessToken{accessToken='#####', expiresInMillis=" + this.expiresInMillis + ", issuedClientTimeMillis=" + this.issuedClientTimeMillis + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeString(this.accessToken);
        r3.writeLong(this.expiresInMillis);
        r3.writeLong(this.issuedClientTimeMillis);
    }
}
