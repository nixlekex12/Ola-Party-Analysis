package com.tencent.tcr.sdk.api.data;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class MultiUser implements Parcelable {
    public static final Parcelable.Creator<MultiUser> CREATOR = null;
    public int micStatus;
    public int seatIndex;
    public String userID;

    public static enum Role extends Enum<Role> {
        private static final /* synthetic */ Role[] $VALUES = null;
        public static final Role PLAYER = null;
        public static final Role VIEWER = null;

        static {
            final String r1 = "VIEWER";
            final int r2 = 0;
            Role r0 = new AnonymousClass1(r1, r2);
            VIEWER = r0;
            final String r3 = "PLAYER";
            final int r4 = 1;
            Role r5 = new AnonymousClass2(r3, r4);
            PLAYER = r5;
            $VALUES = new Role[]{r0, r5};
        }

        private Role(String r1, int r2) {
            super(r1, r2);
        }

        public /* synthetic */ Role(String r1, int r2, AnonymousClass1 r3) {
            this(r1, r2);
        }

        public static Role valueOf(String r1) {
            return (Role) Enum.valueOf(Role.class, r1);
        }

        public static Role[] values() {
            return (Role[]) $VALUES.clone();
        }
    }

    static {
        CREATOR = new AnonymousClass1();
    }

    public MultiUser(Parcel r2) {
        this.userID = r2.readString();
        this.seatIndex = r2.readInt();
        this.micStatus = r2.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NonNull
    public String toString() {
        return "user:" + this.userID + " seat:" + this.seatIndex + " mic:" + this.micStatus;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeString(this.userID);
        r1.writeInt(this.seatIndex);
        r1.writeInt(this.micStatus);
    }
}
