package com.linecorp.linesdk.auth;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.linecorp.linesdk.LineAccessToken;
import com.linecorp.linesdk.LineApiError;
import com.linecorp.linesdk.LineApiResponseCode;
import com.linecorp.linesdk.LineCredential;
import com.linecorp.linesdk.LineProfile;

/* JADX INFO: loaded from: classes4.dex */
public class LineLoginResult implements Parcelable {
    public static final LineLoginResult CANCEL = null;
    public static final Parcelable.Creator<LineLoginResult> CREATOR = null;

    @NonNull
    private final LineApiError errorData;

    @Nullable
    private final LineCredential lineCredential;

    @Nullable
    private final LineProfile lineProfile;

    @NonNull
    private final LineApiResponseCode responseCode;

    static class a implements Parcelable.Creator<LineLoginResult> {
        a() {
        }

        public final LineLoginResult a(Parcel r3) {
            return new LineLoginResult(r3, null);
        }

        public final LineLoginResult[] b(int r1) {
            return new LineLoginResult[r1];
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ LineLoginResult createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ LineLoginResult[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CANCEL = new LineLoginResult(LineApiResponseCode.CANCEL, LineApiError.DEFAULT);
        CREATOR = new a();
    }

    private LineLoginResult(@NonNull Parcel r2) {
        this.responseCode = (LineApiResponseCode) r2.readSerializable();
        this.lineProfile = (LineProfile) r2.readParcelable(LineProfile.class.getClassLoader());
        this.lineCredential = (LineCredential) r2.readParcelable(LineAccessToken.class.getClassLoader());
        this.errorData = (LineApiError) r2.readParcelable(LineApiError.class.getClassLoader());
    }

    /* synthetic */ LineLoginResult(Parcel r1, a r2) {
        this(r1);
    }

    public LineLoginResult(@NonNull LineApiResponseCode r2, @NonNull LineApiError r3) {
        this(r2, null, null, r3);
    }

    @VisibleForTesting
    LineLoginResult(@NonNull LineApiResponseCode r1, @Nullable LineProfile r2, @Nullable LineCredential r3, @NonNull LineApiError r4) {
        this.responseCode = r1;
        this.lineProfile = r2;
        this.lineCredential = r3;
        this.errorData = r4;
    }

    public LineLoginResult(@NonNull LineProfile r3, @NonNull LineCredential r4) {
        this(LineApiResponseCode.SUCCESS, r3, r4, LineApiError.DEFAULT);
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
    L31:
        return false;
    L8:
        if (getClass() != r4.getClass()) goto L31;
        LineLoginResult r5 = (LineLoginResult) r4;
        if (this.responseCode == r5.responseCode) goto L13;
        return false;
    L13:
        LineProfile r1 = this.lineProfile;
        if (r1 == null) goto L19;
        if (r1.equals(r5.lineProfile) == false) goto L20;
    L21:
        LineCredential r2 = this.lineCredential;
        if (r2 == null) goto L27;
        if (r2.equals(r5.lineCredential) == true) goto L30;
    L28:
        return false;
    L30:
        return this.errorData.equals(r5.errorData);
    L27:
        if (r5.lineCredential == null) goto L30;
    L20:
        return false;
    L19:
        if (r5.lineProfile == null) goto L21;
        goto L20
    }

    @NonNull
    public LineApiError getErrorData() {
        return this.errorData;
    }

    @Nullable
    public LineCredential getLineCredential() {
        return this.lineCredential;
    }

    @Nullable
    public LineProfile getLineProfile() {
        return this.lineProfile;
    }

    @NonNull
    public LineApiResponseCode getResponseCode() {
        return this.responseCode;
    }

    public int hashCode() {
        int r0 = this.responseCode.hashCode() * 31;
        LineProfile r1 = this.lineProfile;
        int r2 = 0;
        if (r1 == null) goto L5;
        int r3 = r1.hashCode();
    L6:
        int r4 = (r0 + r3) * 31;
        LineCredential r5 = this.lineCredential;
        if (r5 == null) goto L10;
        r2 = r5.hashCode();
    L10:
        return ((r4 + r2) * 31) + this.errorData.hashCode();
    L5:
        r3 = 0;
        goto L6
    }

    public boolean isSuccess() {
        if (this.responseCode != LineApiResponseCode.SUCCESS) goto L6;
        return true;
    L6:
        return false;
    }

    public String toString() {
        return "LineLoginResult{errorData=" + this.errorData + ", responseCode=" + this.responseCode + ", lineProfile=" + this.lineProfile + ", lineCredential=" + this.lineCredential + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r2, int r3) {
        r2.writeSerializable(this.responseCode);
        r2.writeParcelable(this.lineProfile, r3);
        r2.writeParcelable(this.lineCredential, r3);
        r2.writeParcelable(this.errorData, r3);
    }
}
