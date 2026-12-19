package com.vk.sdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VKApiAudio extends VKAttachments.VKApiAttachment {
    public static Parcelable.Creator<VKApiAudio> CREATOR;
    public String access_key;
    public int album_id;
    public String artist;
    public int duration;
    public int genre;
    public int id;
    public int lyrics_id;
    public int owner_id;
    public String title;
    public String url;

    static class a implements Parcelable.Creator<VKApiAudio> {
        a() {
        }

        public VKApiAudio a(Parcel r2) {
            return new VKApiAudio(r2);
        }

        public VKApiAudio[] b(int r1) {
            return new VKApiAudio[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiAudio createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiAudio[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public VKApiAudio() {
    }

    public VKApiAudio(Parcel r2) {
        this.id = r2.readInt();
        this.owner_id = r2.readInt();
        this.artist = r2.readString();
        this.title = r2.readString();
        this.duration = r2.readInt();
        this.url = r2.readString();
        this.lyrics_id = r2.readInt();
        this.album_id = r2.readInt();
        this.genre = r2.readInt();
        this.access_key = r2.readString();
    }

    public VKApiAudio(JSONObject r1) {
        parse(r1);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.vk.sdk.api.model.VKAttachments.VKApiAttachment, com.vk.sdk.api.model.a
    public int getId() {
        return this.id;
    }

    @Override // com.vk.sdk.api.model.VKAttachments.VKApiAttachment
    public String getType() {
        return "audio";
    }

    @Override // com.vk.sdk.api.model.VKApiModel
    public VKApiAudio parse(JSONObject r2) {
        this.id = r2.optInt("id");
        this.owner_id = r2.optInt("owner_id");
        this.artist = r2.optString("artist");
        this.title = r2.optString("title");
        this.duration = r2.optInt("duration");
        this.url = r2.optString(RemoteMessageConst.Notification.URL);
        this.lyrics_id = r2.optInt("lyrics_id");
        this.album_id = r2.optInt("album_id");
        this.genre = r2.optInt("genre_id");
        this.access_key = r2.optString("access_key");
        return this;
    }

    @Override // com.vk.sdk.api.model.VKApiModel
    public /* bridge */ /* synthetic */ VKApiModel parse(JSONObject r1) throws JSONException {
        return parse(r1);
    }

    @Override // com.vk.sdk.api.model.VKAttachments.VKApiAttachment
    public CharSequence toAttachmentString() {
        StringBuilder r0 = new StringBuilder("audio");
        r0.append(this.owner_id);
        r0.append('_');
        r0.append(this.id);
        if (TextUtils.isEmpty(this.access_key) == true) goto L5;
        r0.append('_');
        r0.append(this.access_key);
    L5:
        return r0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeInt(this.id);
        r1.writeInt(this.owner_id);
        r1.writeString(this.artist);
        r1.writeString(this.title);
        r1.writeInt(this.duration);
        r1.writeString(this.url);
        r1.writeInt(this.lyrics_id);
        r1.writeInt(this.album_id);
        r1.writeInt(this.genre);
        r1.writeString(this.access_key);
    }
}
