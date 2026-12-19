package com.yy.appbase.push;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes5.dex */
public class FloatPushItem implements Parcelable {
    public static final Parcelable.Creator<FloatPushItem> CREATOR = null;
    private String content;
    private String imageUrl;
    private long pushId;
    private String pushSource;
    private String title;
    private long uid;

    class a implements Parcelable.Creator<FloatPushItem> {
        a() {
        }

        public FloatPushItem a(Parcel r2) {
            return new FloatPushItem(r2);
        }

        public FloatPushItem[] b(int r1) {
            return new FloatPushItem[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ FloatPushItem createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ FloatPushItem[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public FloatPushItem() {
    }

    protected FloatPushItem(Parcel r3) {
        this.pushSource = r3.readString();
        this.pushId = r3.readLong();
        this.uid = r3.readLong();
        this.imageUrl = r3.readString();
        this.title = r3.readString();
        this.content = r3.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getContent() {
        return this.content;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public long getPushId() {
        return this.pushId;
    }

    public String getPushSource() {
        return this.pushSource;
    }

    public String getTitle() {
        return this.title;
    }

    public long getUid() {
        return this.uid;
    }

    public void setContent(String r1) {
        this.content = r1;
    }

    public void setImageUrl(String r1) {
        this.imageUrl = r1;
    }

    public void setPushId(long r1) {
        this.pushId = r1;
    }

    public void setPushSource(String r1) {
        this.pushSource = r1;
    }

    public void setTitle(String r1) {
        this.title = r1;
    }

    public void setUid(long r1) {
        this.uid = r1;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeString(this.pushSource);
        r3.writeLong(this.pushId);
        r3.writeLong(this.uid);
        r3.writeString(this.imageUrl);
        r3.writeString(this.title);
        r3.writeString(this.content);
    }
}
