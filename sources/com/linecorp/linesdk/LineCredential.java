package com.linecorp.linesdk;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class LineCredential implements Parcelable {
    public static final Parcelable.Creator<LineCredential> CREATOR = null;

    @NonNull
    private final LineAccessToken accessToken;

    @NonNull
    private final List<String> permission;

    static class a implements Parcelable.Creator<LineCredential> {
        a() {
        }

        public final LineCredential a(Parcel r3) {
            return new LineCredential(r3, null);
        }

        public final LineCredential[] b(int r1) {
            return new LineCredential[r1];
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ LineCredential createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ LineCredential[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    private LineCredential(@NonNull Parcel r3) {
        this.accessToken = (LineAccessToken) r3.readParcelable(LineAccessToken.class.getClassLoader());
        ArrayList r0 = new ArrayList(8);
        r3.readStringList(r0);
        this.permission = Collections.unmodifiableList(r0);
    }

    /* synthetic */ LineCredential(Parcel r1, a r2) {
        this(r1);
    }

    public LineCredential(@NonNull LineAccessToken r1, @NonNull List<String> r2) {
        this.accessToken = r1;
        this.permission = r2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if (r4 != null) goto L8;
    L15:
        return false;
    L8:
        if (getClass() != r4.getClass()) goto L15;
        LineCredential r5 = (LineCredential) r4;
        if (this.accessToken.equals(r5.accessToken) == true) goto L14;
        return false;
    L14:
        return this.permission.equals(r5.permission);
    }

    @NonNull
    public LineAccessToken getAccessToken() {
        return this.accessToken;
    }

    @NonNull
    public List<String> getPermission() {
        return this.permission;
    }

    public int hashCode() {
        return (this.accessToken.hashCode() * 31) + this.permission.hashCode();
    }

    public String toString() {
        return "LineCredential{accessToken=#####, permission=" + this.permission + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r2, int r3) {
        r2.writeParcelable(this.accessToken, r3);
        r2.writeStringList(this.permission);
    }
}
