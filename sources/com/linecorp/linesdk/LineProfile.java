package com.linecorp.linesdk;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class LineProfile implements Parcelable {
    public static final Parcelable.Creator<LineProfile> CREATOR = null;

    @NonNull
    private final String displayName;

    @Nullable
    private final Uri pictureUrl;

    @Nullable
    private final String statusMessage;

    @NonNull
    private final String userId;

    static class a implements Parcelable.Creator<LineProfile> {
        a() {
        }

        public final LineProfile a(Parcel r3) {
            return new LineProfile(r3, null);
        }

        public final LineProfile[] b(int r1) {
            return new LineProfile[r1];
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ LineProfile createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ LineProfile[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    private LineProfile(@NonNull Parcel r2) {
        this.userId = r2.readString();
        this.displayName = r2.readString();
        this.pictureUrl = (Uri) r2.readParcelable(Uri.class.getClassLoader());
        this.statusMessage = r2.readString();
    }

    /* synthetic */ LineProfile(Parcel r1, a r2) {
        this(r1);
    }

    public LineProfile(@NonNull String r1, @NonNull String r2, @Nullable Uri r3, @Nullable String r4) {
        this.userId = r1;
        this.displayName = r2;
        this.pictureUrl = r3;
        this.statusMessage = r4;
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
    L30:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L30;
        LineProfile r6 = (LineProfile) r5;
        if (this.userId.equals(r6.userId) == true) goto L14;
        return false;
    L14:
        if (this.displayName.equals(r6.displayName) == true) goto L16;
        return false;
    L16:
        Uri r2 = this.pictureUrl;
        if (r2 == null) goto L22;
        if (r2.equals(r6.pictureUrl) == false) goto L23;
    L24:
        String r3 = this.statusMessage;
        String r7 = r6.statusMessage;
        if (r3 != null) goto L27;
        if (r7 != null) goto L30;
        return true;
    L27:
        return r3.equals(r7);
    L23:
        return false;
    L22:
        if (r6.pictureUrl == null) goto L24;
        goto L23
    }

    @NonNull
    public String getDisplayName() {
        return this.displayName;
    }

    @Nullable
    public Uri getPictureUrl() {
        return this.pictureUrl;
    }

    @Nullable
    public String getStatusMessage() {
        return this.statusMessage;
    }

    @NonNull
    public String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        int r0 = ((this.userId.hashCode() * 31) + this.displayName.hashCode()) * 31;
        Uri r1 = this.pictureUrl;
        int r2 = 0;
        if (r1 == null) goto L5;
        int r3 = r1.hashCode();
    L6:
        int r4 = (r0 + r3) * 31;
        String r5 = this.statusMessage;
        if (r5 == null) goto L10;
        r2 = r5.hashCode();
    L10:
        return r4 + r2;
    L5:
        r3 = 0;
        goto L6
    }

    public String toString() {
        return "LineProfile{displayName='" + this.displayName + "', userId='" + this.userId + "', pictureUrl='" + this.pictureUrl + "', statusMessage='" + this.statusMessage + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r2, int r3) {
        r2.writeString(this.userId);
        r2.writeString(this.displayName);
        r2.writeParcelable(this.pictureUrl, r3);
        r2.writeString(this.statusMessage);
    }
}
