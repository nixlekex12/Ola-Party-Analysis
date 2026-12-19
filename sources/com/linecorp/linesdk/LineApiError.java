package com.linecorp.linesdk;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes4.dex */
public class LineApiError implements Parcelable {
    public static final Parcelable.Creator<LineApiError> CREATOR = null;
    public static final LineApiError DEFAULT = null;
    private final int httpResponseCode;

    @Nullable
    private final String message;

    static class a implements Parcelable.Creator<LineApiError> {
        a() {
        }

        public final LineApiError a(Parcel r3) {
            return new LineApiError(r3, null);
        }

        public final LineApiError[] b(int r1) {
            return new LineApiError[r1];
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ LineApiError createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ LineApiError[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
        DEFAULT = new LineApiError(-1, "");
    }

    public LineApiError(int r1, @Nullable Exception r2) {
        this(r1, toString(r2));
    }

    public LineApiError(int r1, @Nullable String r2) {
        this.httpResponseCode = r1;
        this.message = r2;
    }

    private LineApiError(@NonNull Parcel r2) {
        this.httpResponseCode = r2.readInt();
        this.message = r2.readString();
    }

    /* synthetic */ LineApiError(Parcel r1, a r2) {
        this(r1);
    }

    public LineApiError(@Nullable Exception r2) {
        this(-1, toString(r2));
    }

    public LineApiError(@Nullable String r2) {
        this(-1, r2);
    }

    @Nullable
    private static String toString(@Nullable Exception r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        StringWriter r0 = new StringWriter();
        r2.printStackTrace(new PrintWriter(r0));
        return r0.toString();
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
    L19:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L19;
        LineApiError r6 = (LineApiError) r5;
        if (this.httpResponseCode == r6.httpResponseCode) goto L13;
        return false;
    L13:
        String r2 = this.message;
        String r7 = r6.message;
        if (r2 != null) goto L16;
        if (r7 != null) goto L19;
        return true;
    L16:
        return r2.equals(r7);
    }

    public int getHttpResponseCode() {
        return this.httpResponseCode;
    }

    @Nullable
    public String getMessage() {
        return this.message;
    }

    public int hashCode() {
        int r0 = this.httpResponseCode * 31;
        String r1 = this.message;
        if (r1 == null) goto L5;
        int r2 = r1.hashCode();
    L7:
        return r0 + r2;
    L5:
        r2 = 0;
        goto L7
    }

    public String toString() {
        return "LineApiError{httpResponseCode=" + this.httpResponseCode + ", message='" + this.message + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeInt(this.httpResponseCode);
        r1.writeString(this.message);
    }
}
