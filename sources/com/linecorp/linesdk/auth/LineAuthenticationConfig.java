package com.linecorp.linesdk.auth;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class LineAuthenticationConfig implements Parcelable {
    public static final Parcelable.Creator<LineAuthenticationConfig> CREATOR = null;
    private static int FLAGS_ENCRYPTOR_PREPARATION_DISABLED;
    private static int FLAGS_LINE_APP_AUTHENTICATION_DISABLED;

    @NonNull
    private final String channelId;

    @NonNull
    private final Uri endPointBaseUrl;
    private final boolean isEncryptorPreparationDisabled;
    private final boolean isLineAppAuthenticationDisabled;

    @NonNull
    private final Uri webLoginPageUrl;

    static class a implements Parcelable.Creator<LineAuthenticationConfig> {
        a() {
        }

        public final LineAuthenticationConfig a(Parcel r3) {
            return new LineAuthenticationConfig(r3, null);
        }

        public final LineAuthenticationConfig[] b(int r1) {
            return new LineAuthenticationConfig[r1];
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ LineAuthenticationConfig createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ LineAuthenticationConfig[] newArray(int r1) {
            return b(r1);
        }
    }

    public static class b {

        @NonNull
        private final String a;

        @NonNull
        private Uri b;

        @NonNull
        private Uri c;
        private boolean d;
        private boolean e;

        public b(@NonNull String r2) {
            if (TextUtils.isEmpty(r2) == true) goto L7;
            this.a = r2;
            this.b = Uri.parse("https://access.line.me/v2");
            this.c = Uri.parse("https://access.line.me/dialog/oauth/weblogin");
            return;
        L7:
            throw new IllegalArgumentException("channelId is empty.");
        }

        static /* synthetic */ String a(b r0) {
            return r0.a;
        }

        static /* synthetic */ Uri b(b r0) {
            return r0.b;
        }

        static /* synthetic */ Uri c(b r0) {
            return r0.c;
        }

        static /* synthetic */ boolean d(b r0) {
            return r0.d;
        }

        static /* synthetic */ boolean e(b r0) {
            return r0.e;
        }

        @NonNull
        public LineAuthenticationConfig f() {
            return new LineAuthenticationConfig(this, null);
        }
    }

    static {
        CREATOR = new a();
        FLAGS_LINE_APP_AUTHENTICATION_DISABLED = 1;
        FLAGS_ENCRYPTOR_PREPARATION_DISABLED = 2;
    }

    private LineAuthenticationConfig(@NonNull Parcel r4) {
        this.channelId = r4.readString();
        this.endPointBaseUrl = (Uri) r4.readParcelable(Uri.class.getClassLoader());
        this.webLoginPageUrl = (Uri) r4.readParcelable(Uri.class.getClassLoader());
        int r5 = r4.readInt();
        boolean r1 = true;
        if ((FLAGS_LINE_APP_AUTHENTICATION_DISABLED & r5) <= 0) goto L5;
        boolean r0 = true;
    L6:
        this.isLineAppAuthenticationDisabled = r0;
        if ((r5 & FLAGS_ENCRYPTOR_PREPARATION_DISABLED) > 0) goto L10;
        r1 = false;
    L10:
        this.isEncryptorPreparationDisabled = r1;
        return;
    L5:
        r0 = false;
        goto L6
    }

    /* synthetic */ LineAuthenticationConfig(Parcel r1, a r2) {
        this(r1);
    }

    private LineAuthenticationConfig(@NonNull b r2) {
        this.channelId = b.a(r2);
        this.endPointBaseUrl = b.b(r2);
        this.webLoginPageUrl = b.c(r2);
        this.isLineAppAuthenticationDisabled = b.d(r2);
        this.isEncryptorPreparationDisabled = b.e(r2);
    }

    /* synthetic */ LineAuthenticationConfig(b r1, a r2) {
        this(r1);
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
    L24:
        return false;
    L8:
        if (getClass() != r4.getClass()) goto L24;
        LineAuthenticationConfig r5 = (LineAuthenticationConfig) r4;
        if (this.isLineAppAuthenticationDisabled == r5.isLineAppAuthenticationDisabled) goto L14;
        return false;
    L14:
        if (this.isEncryptorPreparationDisabled == r5.isEncryptorPreparationDisabled) goto L17;
        return false;
    L17:
        if (this.channelId.equals(r5.channelId) == true) goto L20;
        return false;
    L20:
        if (this.endPointBaseUrl.equals(r5.endPointBaseUrl) == true) goto L23;
        return false;
    L23:
        return this.webLoginPageUrl.equals(r5.webLoginPageUrl);
    }

    @NonNull
    public String getChannelId() {
        return this.channelId;
    }

    @NonNull
    public Uri getEndPointBaseUrl() {
        return this.endPointBaseUrl;
    }

    @NonNull
    public Uri getWebLoginPageUrl() {
        return this.webLoginPageUrl;
    }

    public int hashCode() {
        return (((((((this.channelId.hashCode() * 31) + this.endPointBaseUrl.hashCode()) * 31) + this.webLoginPageUrl.hashCode()) * 31) + (this.isLineAppAuthenticationDisabled ? 1 : 0)) * 31) + (this.isEncryptorPreparationDisabled ? 1 : 0);
    }

    public boolean isEncryptorPreparationDisabled() {
        return this.isEncryptorPreparationDisabled;
    }

    public boolean isLineAppAuthenticationDisabled() {
        return this.isLineAppAuthenticationDisabled;
    }

    public String toString() {
        return "LineAuthenticationConfig{channelId=" + this.channelId + ", endPointBaseUrl=" + this.endPointBaseUrl + ", webLoginPageUrl=" + this.webLoginPageUrl + ", isLineAppAuthenticationDisabled=" + this.isLineAppAuthenticationDisabled + ", isEncryptorPreparationDisabled=" + this.isEncryptorPreparationDisabled + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeString(this.channelId);
        r3.writeParcelable(this.endPointBaseUrl, r4);
        r3.writeParcelable(this.webLoginPageUrl, r4);
        int r0 = 0;
        if (this.isLineAppAuthenticationDisabled == false) goto L5;
        int r5 = FLAGS_LINE_APP_AUTHENTICATION_DISABLED;
    L6:
        int r6 = r5 | 0;
        if (this.isEncryptorPreparationDisabled == false) goto L9;
        r0 = FLAGS_ENCRYPTOR_PREPARATION_DISABLED;
    L9:
        r3.writeInt(r6 | r0);
        return;
    L5:
        r5 = 0;
        goto L6
    }
}
