package com.yy.appbase.push.lockscreen;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class LockScreenInfo implements Parcelable {
    public static final Parcelable.Creator<LockScreenInfo> CREATOR = null;
    public String avatar;
    public String content;
    public boolean customize;
    public String fromChannel;
    public boolean isOfflineMsg;
    public String payload;
    public long pushId;
    public String pushSource;
    public int style;
    public String title;
    public long uid;

    class a implements Parcelable.Creator<LockScreenInfo> {
        a() {
        }

        public LockScreenInfo a(Parcel r2) {
            return new LockScreenInfo(r2);
        }

        public LockScreenInfo[] b(int r1) {
            return new LockScreenInfo[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ LockScreenInfo createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ LockScreenInfo[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public LockScreenInfo(int r1, String r2, String r3, String r4, String r5, String r6, long r7, long r9, String r11, boolean r12, boolean r13) {
        this.style = r1;
        this.pushSource = r2;
        this.content = r3;
        this.title = r4;
        this.avatar = r5;
        this.payload = r6;
        this.uid = r7;
        this.pushId = r9;
        this.fromChannel = r11;
        this.customize = r12;
        this.isOfflineMsg = r13;
    }

    protected LockScreenInfo(Parcel r4) {
        this.style = r4.readInt();
        this.pushSource = r4.readString();
        this.content = r4.readString();
        this.title = r4.readString();
        this.avatar = r4.readString();
        this.payload = r4.readString();
        this.uid = r4.readLong();
        this.pushId = r4.readLong();
        this.fromChannel = r4.readString();
        boolean r1 = true;
        if (r4.readByte() == 0) goto L5;
        boolean r0 = true;
    L6:
        this.customize = r0;
        if (r4.readByte() != 0) goto L10;
        r1 = false;
    L10:
        this.isOfflineMsg = r1;
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeInt(this.style);
        r3.writeString(this.pushSource);
        r3.writeString(this.content);
        r3.writeString(this.title);
        r3.writeString(this.avatar);
        r3.writeString(this.payload);
        r3.writeLong(this.uid);
        r3.writeLong(this.pushId);
        r3.writeString(this.fromChannel);
        r3.writeByte(this.customize ? 1 : 0);
        r3.writeByte(this.isOfflineMsg ? 1 : 0);
    }
}
