package com.vk.sdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VKApiCommunityFull extends VKApiCommunity {
    public static Parcelable.Creator<VKApiCommunityFull> CREATOR;
    public boolean blacklisted;
    public boolean can_post;
    public boolean can_see_all_posts;
    public VKApiCity city;
    public VKList<Contact> contacts;
    public Counters counters;
    public VKApiCountry country;
    public String description;
    public long end_date;
    public int fixed_post;
    public VKList<Link> links;
    public int members_count;
    public VKApiPlace place;
    public String site;
    public long start_date;
    public String status;
    public VKApiAudio status_audio;
    public boolean verified;
    public String wiki_page;

    public static class Contact extends VKApiModel implements com.vk.sdk.api.model.a {
        public static Parcelable.Creator<Contact> CREATOR;
        public String desc;
        public String email;
        public VKApiUser user;
        public int user_id;

        static class a implements Parcelable.Creator<Contact> {
            a() {
            }

            public Contact a(Parcel r3) {
                return new Contact(r3, null);
            }

            public Contact[] b(int r1) {
                return new Contact[r1];
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ Contact createFromParcel(Parcel r1) {
                return a(r1);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ Contact[] newArray(int r1) {
                return b(r1);
            }
        }

        static {
            CREATOR = new a();
        }

        private Contact(Parcel r2) {
            this.user_id = r2.readInt();
            this.desc = r2.readString();
        }

        /* synthetic */ Contact(Parcel r1, a r2) {
            this(r1);
        }

        public Contact(JSONObject r1) {
            parse(r1);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.vk.sdk.api.model.a
        public int getId() {
            return this.user_id;
        }

        @Override // com.vk.sdk.api.model.VKApiModel
        public Contact parse(JSONObject r2) {
            this.user_id = r2.optInt("user_id");
            this.desc = r2.optString("desc");
            this.email = r2.optString("email");
            return this;
        }

        @Override // com.vk.sdk.api.model.VKApiModel
        public /* bridge */ /* synthetic */ VKApiModel parse(JSONObject r1) throws JSONException {
            return parse(r1);
        }

        public String toString() {
            VKApiUser r0 = this.user;
            if (r0 != null) goto L5;
            String r1 = this.email;
            if (r1 == null) goto L9;
            return r1;
        L9:
            return null;
        L5:
            return r0.toString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel r1, int r2) {
            r1.writeInt(this.user_id);
            r1.writeString(this.desc);
        }
    }

    public static class Counters implements Parcelable {
        public static Parcelable.Creator<Counters> CREATOR;
        public int albums;
        public int audios;
        public int docs;
        public int photos;
        public int topics;
        public int videos;

        static class a implements Parcelable.Creator<Counters> {
            a() {
            }

            public Counters a(Parcel r3) {
                return new Counters(r3, null);
            }

            public Counters[] b(int r1) {
                return new Counters[r1];
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ Counters createFromParcel(Parcel r1) {
                return a(r1);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ Counters[] newArray(int r1) {
                return b(r1);
            }
        }

        static {
            CREATOR = new a();
        }

        private Counters(Parcel r2) {
            this.photos = -1;
            this.albums = -1;
            this.audios = -1;
            this.videos = -1;
            this.topics = -1;
            this.docs = -1;
            this.photos = r2.readInt();
            this.albums = r2.readInt();
            this.audios = r2.readInt();
            this.videos = r2.readInt();
            this.topics = r2.readInt();
            this.docs = r2.readInt();
        }

        /* synthetic */ Counters(Parcel r1, a r2) {
            this(r1);
        }

        public Counters(JSONObject r3) {
            this.photos = -1;
            this.albums = -1;
            this.audios = -1;
            this.videos = -1;
            this.topics = -1;
            this.docs = -1;
            this.photos = r3.optInt("photos", -1);
            this.albums = r3.optInt("albums", this.albums);
            this.audios = r3.optInt("audios", this.audios);
            this.videos = r3.optInt("videos", this.videos);
            this.topics = r3.optInt("topics", this.topics);
            this.docs = r3.optInt("docs", this.docs);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel r1, int r2) {
            r1.writeInt(this.photos);
            r1.writeInt(this.albums);
            r1.writeInt(this.audios);
            r1.writeInt(this.videos);
            r1.writeInt(this.topics);
            r1.writeInt(this.docs);
        }
    }

    public static class Link extends VKApiModel implements com.vk.sdk.api.model.a {
        public static Parcelable.Creator<Link> CREATOR;
        public String desc;
        public String name;
        public VKPhotoSizes photo;
        public String url;

        static class a implements Parcelable.Creator<Link> {
            a() {
            }

            public Link a(Parcel r2) {
                return new Link(r2);
            }

            public Link[] b(int r1) {
                return new Link[r1];
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ Link createFromParcel(Parcel r1) {
                return a(r1);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ Link[] newArray(int r1) {
                return b(r1);
            }
        }

        static {
            CREATOR = new a();
        }

        public Link(Parcel r2) {
            this.photo = new VKPhotoSizes();
            this.url = r2.readString();
            this.name = r2.readString();
            this.desc = r2.readString();
            this.photo = (VKPhotoSizes) r2.readParcelable(null);
        }

        public Link(JSONObject r2) {
            this.photo = new VKPhotoSizes();
            parse(r2);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.vk.sdk.api.model.a
        public int getId() {
            return 0;
        }

        @Override // com.vk.sdk.api.model.VKApiModel
        public Link parse(JSONObject r4) {
            this.url = r4.optString(RemoteMessageConst.Notification.URL);
            this.name = r4.optString("name");
            this.desc = r4.optString("desc");
            String r0 = r4.optString("photo_50");
            if (TextUtils.isEmpty(r0) == true) goto L5;
            this.photo.add(VKApiPhotoSize.create(r0, 50));
        L5:
            String r5 = r4.optString("photo_100");
            if (TextUtils.isEmpty(r5) == true) goto L8;
            this.photo.add(VKApiPhotoSize.create(r5, 100));
        L8:
            this.photo.sort();
            return this;
        }

        @Override // com.vk.sdk.api.model.VKApiModel
        public /* bridge */ /* synthetic */ VKApiModel parse(JSONObject r1) throws JSONException {
            return parse(r1);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel r2, int r3) {
            r2.writeString(this.url);
            r2.writeString(this.name);
            r2.writeString(this.desc);
            r2.writeParcelable(this.photo, r3);
        }
    }

    static class a implements Parcelable.Creator<VKApiCommunityFull> {
        a() {
        }

        public VKApiCommunityFull a(Parcel r2) {
            return new VKApiCommunityFull(r2);
        }

        public VKApiCommunityFull[] b(int r1) {
            return new VKApiCommunityFull[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiCommunityFull createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiCommunityFull[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public VKApiCommunityFull() {
    }

    public VKApiCommunityFull(Parcel r4) {
        super(r4);
        this.city = (VKApiCity) r4.readParcelable(VKApiCity.class.getClassLoader());
        this.country = (VKApiCountry) r4.readParcelable(VKApiCountry.class.getClassLoader());
        this.status_audio = (VKApiAudio) r4.readParcelable(VKApiAudio.class.getClassLoader());
        this.place = (VKApiPlace) r4.readParcelable(VKApiPlace.class.getClassLoader());
        this.description = r4.readString();
        this.wiki_page = r4.readString();
        this.members_count = r4.readInt();
        this.counters = (Counters) r4.readParcelable(Counters.class.getClassLoader());
        this.start_date = r4.readLong();
        this.end_date = r4.readLong();
        boolean r1 = true;
        if (r4.readByte() == 0) goto L5;
        boolean r0 = true;
    L6:
        this.can_post = r0;
        if (r4.readByte() == 0) goto L9;
        boolean r2 = true;
    L10:
        this.can_see_all_posts = r2;
        this.status = r4.readString();
        this.contacts = (VKList) r4.readParcelable(VKList.class.getClassLoader());
        this.links = (VKList) r4.readParcelable(VKList.class.getClassLoader());
        this.fixed_post = r4.readInt();
        if (r4.readByte() == 0) goto L13;
        boolean r3 = true;
    L14:
        this.verified = r3;
        this.site = r4.readString();
        if (r4.readByte() != 0) goto L18;
        r1 = false;
    L18:
        this.blacklisted = r1;
        return;
    L13:
        r3 = false;
        goto L14
    L9:
        r2 = false;
        goto L10
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.vk.sdk.api.model.VKApiCommunity, com.vk.sdk.api.model.VKApiOwner, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.vk.sdk.api.model.VKApiCommunity, com.vk.sdk.api.model.VKApiOwner, com.vk.sdk.api.model.VKApiModel
    public /* bridge */ /* synthetic */ VKApiCommunity parse(JSONObject r1) {
        return parse(r1);
    }

    @Override // com.vk.sdk.api.model.VKApiCommunity, com.vk.sdk.api.model.VKApiOwner, com.vk.sdk.api.model.VKApiModel
    public VKApiCommunityFull parse(JSONObject r4) {
        super.parse(r4);
        JSONObject r0 = r4.optJSONObject("city");
        if (r0 == null) goto L5;
        this.city = new VKApiCity().parse(r0);
    L5:
        JSONObject r1 = r4.optJSONObject("country");
        if (r1 == null) goto L8;
        this.country = new VKApiCountry().parse(r1);
    L8:
        JSONObject r2 = r4.optJSONObject("place");
        if (r2 == null) goto L11;
        this.place = new VKApiPlace().parse(r2);
    L11:
        this.description = r4.optString("description");
        this.wiki_page = r4.optString("wiki_page");
        this.members_count = r4.optInt("members_count");
        JSONObject r3 = r4.optJSONObject("counters");
        if (r3 == null) goto L14;
        this.counters = new Counters(r3);
    L14:
        this.start_date = r4.optLong("start_date");
        this.end_date = r4.optLong("end_date");
        this.can_post = b.b(r4, "can_post");
        this.can_see_all_posts = b.b(r4, "can_see_all_posts");
        this.status = r4.optString("status");
        JSONObject r5 = r4.optJSONObject("status_audio");
        if (r5 == null) goto L17;
        this.status_audio = new VKApiAudio().parse(r5);
    L17:
        this.contacts = new VKList(r4.optJSONArray("contacts"), Contact.class);
        this.links = new VKList(r4.optJSONArray("links"), Link.class);
        this.fixed_post = r4.optInt("fixed_post");
        this.verified = b.b(r4, "verified");
        this.blacklisted = b.b(r4, "verified");
        this.site = r4.optString("site");
        return this;
    }

    @Override // com.vk.sdk.api.model.VKApiCommunity, com.vk.sdk.api.model.VKApiOwner, com.vk.sdk.api.model.VKApiModel
    public /* bridge */ /* synthetic */ VKApiModel parse(JSONObject r1) throws JSONException {
        return parse(r1);
    }

    @Override // com.vk.sdk.api.model.VKApiCommunity, com.vk.sdk.api.model.VKApiOwner, com.vk.sdk.api.model.VKApiModel
    public /* bridge */ /* synthetic */ VKApiOwner parse(JSONObject r1) {
        return parse(r1);
    }

    @Override // com.vk.sdk.api.model.VKApiCommunity, com.vk.sdk.api.model.VKApiOwner, android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        super.writeToParcel(r3, r4);
        r3.writeParcelable(this.city, r4);
        r3.writeParcelable(this.country, r4);
        r3.writeParcelable(this.status_audio, r4);
        r3.writeParcelable(this.place, r4);
        r3.writeString(this.description);
        r3.writeString(this.wiki_page);
        r3.writeInt(this.members_count);
        r3.writeParcelable(this.counters, r4);
        r3.writeLong(this.start_date);
        r3.writeLong(this.end_date);
        r3.writeByte(this.can_post ? 1 : 0);
        r3.writeByte(this.can_see_all_posts ? 1 : 0);
        r3.writeString(this.status);
        r3.writeParcelable(this.contacts, r4);
        r3.writeParcelable(this.links, r4);
        r3.writeInt(this.fixed_post);
        r3.writeByte(this.verified ? 1 : 0);
        r3.writeString(this.site);
        r3.writeByte(this.blacklisted ? 1 : 0);
    }
}
