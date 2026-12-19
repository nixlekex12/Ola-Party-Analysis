package com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity;

import android.content.Context;
import android.database.Cursor;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.live.party.R;

/* JADX INFO: loaded from: classes6.dex */
public class Album implements Parcelable {
    public static final String ALBUM_ID_ALL = null;
    public static final Parcelable.Creator<Album> CREATOR = null;
    private long mCount;
    private final String mCoverPath;
    private final String mDisplayName;
    private final String mId;

    class a implements Parcelable.Creator<Album> {
        a() {
        }

        @Nullable
        public Album a(Parcel r2) {
            return new Album(r2);
        }

        public Album[] b(int r1) {
            return new Album[r1];
        }

        @Override // android.os.Parcelable.Creator
        @Nullable
        public /* bridge */ /* synthetic */ Album createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ Album[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
        ALBUM_ID_ALL = String.valueOf(-1);
    }

    Album(Parcel r3) {
        this.mId = r3.readString();
        this.mCoverPath = r3.readString();
        this.mDisplayName = r3.readString();
        this.mCount = r3.readLong();
    }

    Album(String r1, String r2, String r3, long r4) {
        this.mId = r1;
        this.mCoverPath = r2;
        this.mDisplayName = r3;
        this.mCount = r4;
    }

    public static Album valueOf(Cursor r7) {
        return new Album(com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.utils.a.b(r7, "bucket_id"), com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.utils.a.b(r7, "uri"), com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.utils.a.b(r7, "bucket_display_name"), com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.utils.a.a(r7, "count"));
    }

    public void addCaptureCount() {
        this.mCount++;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getCount() {
        return this.mCount;
    }

    public String getCoverPath() {
        return this.mCoverPath;
    }

    public String getDisplayName(Context r2) {
        if (isAll() == false) goto L7;
        return r2.getString(R.string.album_name_all);
    L7:
        return this.mDisplayName;
    }

    public String getId() {
        return this.mId;
    }

    public boolean isAll() {
        return ALBUM_ID_ALL.equals(this.mId);
    }

    public boolean isEmpty() {
        if (this.mCount != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeString(this.mId);
        r3.writeString(this.mCoverPath);
        r3.writeString(this.mDisplayName);
        r3.writeLong(this.mCount);
    }
}
