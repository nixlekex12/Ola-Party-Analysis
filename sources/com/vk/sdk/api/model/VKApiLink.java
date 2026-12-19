package com.vk.sdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VKApiLink extends VKAttachments.VKApiAttachment {
    public static Parcelable.Creator<VKApiLink> CREATOR;
    public String description;
    public String image_src;
    public String preview_page;
    public String title;
    public String url;

    static class a implements Parcelable.Creator<VKApiLink> {
        a() {
        }

        public VKApiLink a(Parcel r3) {
            return new VKApiLink(r3, null);
        }

        public VKApiLink[] b(int r1) {
            return new VKApiLink[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiLink createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiLink[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public VKApiLink() {
    }

    private VKApiLink(Parcel r2) {
        this.url = r2.readString();
        this.title = r2.readString();
        this.description = r2.readString();
        this.image_src = r2.readString();
        this.preview_page = r2.readString();
    }

    /* synthetic */ VKApiLink(Parcel r1, a r2) {
        this(r1);
    }

    public VKApiLink(String r1) {
        this.url = r1;
    }

    public VKApiLink(JSONObject r1) throws JSONException {
        parse(r1);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.vk.sdk.api.model.VKAttachments.VKApiAttachment, com.vk.sdk.api.model.a
    public int getId() {
        return 0;
    }

    @Override // com.vk.sdk.api.model.VKAttachments.VKApiAttachment
    public String getType() {
        return "link";
    }

    @Override // com.vk.sdk.api.model.VKApiModel
    public VKApiLink parse(JSONObject r2) {
        this.url = r2.optString(RemoteMessageConst.Notification.URL);
        this.title = r2.optString("title");
        this.description = r2.optString("description");
        this.image_src = r2.optString("image_src");
        this.preview_page = r2.optString("preview_page");
        return this;
    }

    @Override // com.vk.sdk.api.model.VKApiModel
    public /* bridge */ /* synthetic */ VKApiModel parse(JSONObject r1) throws JSONException {
        return parse(r1);
    }

    @Override // com.vk.sdk.api.model.VKAttachments.VKApiAttachment
    public CharSequence toAttachmentString() {
        return this.url;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeString(this.url);
        r1.writeString(this.title);
        r1.writeString(this.description);
        r1.writeString(this.image_src);
        r1.writeString(this.preview_page);
    }
}
