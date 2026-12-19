package com.vk.sdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VKApiPhotoAlbum extends VKAttachments.VKApiAttachment {
    public static Parcelable.Creator<VKApiPhotoAlbum> CREATOR;
    public boolean can_upload;
    public long created;
    public String description;
    public int id;
    public int owner_id;
    public VKPhotoSizes photo;
    public int privacy;
    public int size;
    public int thumb_id;
    public String thumb_src;
    public String title;
    public long updated;

    static class a implements Parcelable.Creator<VKApiPhotoAlbum> {
        a() {
        }

        public VKApiPhotoAlbum a(Parcel r2) {
            return new VKApiPhotoAlbum(r2);
        }

        public VKApiPhotoAlbum[] b(int r1) {
            return new VKApiPhotoAlbum[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiPhotoAlbum createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiPhotoAlbum[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public VKApiPhotoAlbum() {
        this.photo = new VKPhotoSizes();
    }

    public VKApiPhotoAlbum(Parcel r3) {
        this.photo = new VKPhotoSizes();
        this.id = r3.readInt();
        this.title = r3.readString();
        this.size = r3.readInt();
        this.privacy = r3.readInt();
        this.description = r3.readString();
        this.owner_id = r3.readInt();
        if (r3.readByte() == 0) goto L5;
        boolean r0 = true;
    L6:
        this.can_upload = r0;
        this.updated = r3.readLong();
        this.created = r3.readLong();
        this.thumb_id = r3.readInt();
        this.thumb_src = r3.readString();
        this.photo = (VKPhotoSizes) r3.readParcelable(VKPhotoSizes.class.getClassLoader());
        return;
    L5:
        r0 = false;
        goto L6
    }

    public VKApiPhotoAlbum(JSONObject r2) throws JSONException {
        this.photo = new VKPhotoSizes();
        parse(r2);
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
        return "album";
    }

    public boolean isClosed() {
        if (this.privacy == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.vk.sdk.api.model.VKApiModel
    public /* bridge */ /* synthetic */ VKApiModel parse(JSONObject r1) throws JSONException {
        return parse(r1);
    }

    @Override // com.vk.sdk.api.model.VKApiModel
    public VKApiPhotoAlbum parse(JSONObject r4) {
        this.id = r4.optInt("id");
        this.thumb_id = r4.optInt("thumb_id");
        this.owner_id = r4.optInt("owner_id");
        this.title = r4.optString("title");
        this.description = r4.optString("description");
        this.created = r4.optLong("created");
        this.updated = r4.optLong("updated");
        this.size = r4.optInt("size");
        this.can_upload = b.b(r4, "can_upload");
        this.thumb_src = r4.optString("thumb_src");
        if (r4.has("privacy") == false) goto L5;
        int r0 = r4.optInt("privacy");
    L6:
        this.privacy = r0;
        JSONArray r5 = r4.optJSONArray("sizes");
        if (r5 == null) goto L9;
        this.photo.fill(r5);
    L10:
        return this;
    L9:
        this.photo.add(VKApiPhotoSize.create("http://vk.com/images/s_noalbum.png", 75, 55));
        this.photo.add(VKApiPhotoSize.create("http://vk.com/images/m_noalbum.png", 130, 97));
        this.photo.add(VKApiPhotoSize.create("http://vk.com/images/x_noalbum.png", 432, 249));
        this.photo.sort();
        goto L10
    L5:
        r0 = c.a(r4.optJSONObject("privacy_view"));
        goto L6
    }

    @Override // com.vk.sdk.api.model.VKAttachments.VKApiAttachment
    public CharSequence toAttachmentString() {
        StringBuilder r0 = new StringBuilder("album");
        r0.append(this.owner_id);
        r0.append('_');
        r0.append(this.id);
        return r0;
    }

    public String toString() {
        return this.title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeInt(this.id);
        r3.writeString(this.title);
        r3.writeInt(this.size);
        r3.writeInt(this.privacy);
        r3.writeString(this.description);
        r3.writeInt(this.owner_id);
        r3.writeByte(this.can_upload ? 1 : 0);
        r3.writeLong(this.updated);
        r3.writeLong(this.created);
        r3.writeInt(this.thumb_id);
        r3.writeString(this.thumb_src);
        r3.writeParcelable(this.photo, r4);
    }
}
