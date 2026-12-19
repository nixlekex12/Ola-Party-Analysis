package com.yy.hiyo.user.profile.instagram;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes9.dex */
public class SocialUser implements Parcelable {
    public static final Parcelable.Creator<SocialUser> CREATOR = null;
    public String accessToken;
    public String email;
    public String fullName;
    public String pageLink;
    public String profilePictureUrl;
    public String userId;
    public String username;

    class a implements Parcelable.Creator<SocialUser> {
        a() {
        }

        public SocialUser a(Parcel r2) {
            return new SocialUser(r2);
        }

        public SocialUser[] b(int r1) {
            return new SocialUser[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ SocialUser createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ SocialUser[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public SocialUser() {
    }

    protected SocialUser(Parcel r2) {
        this.userId = r2.readString();
        this.accessToken = r2.readString();
        this.profilePictureUrl = r2.readString();
        this.username = r2.readString();
        this.fullName = r2.readString();
        this.email = r2.readString();
        this.pageLink = r2.readString();
    }

    public SocialUser(SocialUser r2) {
        this.userId = r2.userId;
        this.accessToken = r2.accessToken;
        this.profilePictureUrl = r2.profilePictureUrl;
        this.username = r2.username;
        this.fullName = r2.fullName;
        this.email = r2.email;
        this.pageLink = r2.pageLink;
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
        if (getClass() != r5.getClass()) goto L17;
        String r2 = this.userId;
        String r6 = ((SocialUser) r5).userId;
        if (r2 != null) goto L18;
        if (r6 == null) goto L19;
        return false;
    L19:
        return true;
    L18:
        return r2.equals(r6);
    }

    public int hashCode() {
        String r0 = this.userId;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.hashCode();
    }

    public String toString() {
        return "SocialUser {\n\nuserId=" + this.userId + "\n\nusername=" + this.username + "\n\nfullName=" + this.fullName + "\n\nemail=" + this.email + "\n\nprofilePictureUrl=" + this.profilePictureUrl + "\n\npageLink=" + this.pageLink + "\n\naccessToken=" + this.accessToken + "\n\n}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeString(this.userId);
        r1.writeString(this.accessToken);
        r1.writeString(this.profilePictureUrl);
        r1.writeString(this.username);
        r1.writeString(this.fullName);
        r1.writeString(this.email);
        r1.writeString(this.pageLink);
    }
}
