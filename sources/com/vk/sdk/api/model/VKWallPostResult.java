package com.vk.sdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public class VKWallPostResult extends VKApiModel {
    public static Parcelable.Creator<VKWallPostResult> CREATOR;
    public int post_id;

    static class a implements Parcelable.Creator<VKWallPostResult> {
        a() {
        }

        public VKWallPostResult a(Parcel r2) {
            VKWallPostResult r0 = new VKWallPostResult();
            r0.post_id = r2.readInt();
            return r0;
        }

        public VKWallPostResult[] b(int r1) {
            return new VKWallPostResult[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKWallPostResult createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKWallPostResult[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public VKWallPostResult() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeInt(this.post_id);
    }
}
