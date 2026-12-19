package com.vk.sdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VKApiUserFull extends VKApiUser {
    public static Parcelable.Creator<VKApiUserFull> CREATOR;
    public String about;
    public String activities;
    public String activity;
    public int alcohol;
    public String bdate;
    public boolean blacklisted_by_me;
    public String books;
    public boolean can_post;
    public boolean can_see_all_posts;
    public boolean can_write_private_message;
    public VKApiCity city;
    public Counters counters;
    public VKApiCountry country;
    public String facebook;
    public String facebook_name;
    public String games;
    public String home_phone;
    public String inspired_by;
    public String instagram;
    public String interests;
    public boolean is_banned;
    public boolean is_deleted;
    public String[] langs;
    public long last_seen;
    public int life_main;
    public String livejournal;
    public String mobile_phone;
    public String movies;
    public String nickname;
    public Occupation occupation;
    public int people_main;
    public int political;
    public String quotes;
    public int relation;
    public VKList<Relative> relatives;
    public String religion;
    public VKList<VKApiSchool> schools;
    public String screen_name;
    public int sex;
    public String site;
    public String skype;
    public int smoking;
    public VKApiAudio status_audio;

    /* JADX INFO: renamed from: tv, reason: collision with root package name */
    public String f857tv;
    public String twitter;
    public VKList<VKApiUniversity> universities;
    public boolean verified;
    public boolean wall_comments;
    public boolean wall_default_owner;

    public static class Counters implements Parcelable {
        public static Parcelable.Creator<Counters> CREATOR;
        public int albums;
        public int audios;
        public int followers;
        public int friends;
        public int groups;
        public int mutual_friends;
        public int notes;
        public int online_friends;
        public int pages;
        public int photos;
        public int subscriptions;
        public int user_videos;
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
            this.albums = -1;
            this.videos = -1;
            this.audios = -1;
            this.notes = -1;
            this.friends = -1;
            this.photos = -1;
            this.groups = -1;
            this.online_friends = -1;
            this.mutual_friends = -1;
            this.user_videos = -1;
            this.followers = -1;
            this.subscriptions = -1;
            this.pages = -1;
            this.albums = r2.readInt();
            this.videos = r2.readInt();
            this.audios = r2.readInt();
            this.notes = r2.readInt();
            this.friends = r2.readInt();
            this.photos = r2.readInt();
            this.groups = r2.readInt();
            this.online_friends = r2.readInt();
            this.mutual_friends = r2.readInt();
            this.user_videos = r2.readInt();
            this.followers = r2.readInt();
            this.subscriptions = r2.readInt();
            this.pages = r2.readInt();
        }

        /* synthetic */ Counters(Parcel r1, a r2) {
            this(r1);
        }

        Counters(JSONObject r3) {
            this.albums = -1;
            this.videos = -1;
            this.audios = -1;
            this.notes = -1;
            this.friends = -1;
            this.photos = -1;
            this.groups = -1;
            this.online_friends = -1;
            this.mutual_friends = -1;
            this.user_videos = -1;
            this.followers = -1;
            this.subscriptions = -1;
            this.pages = -1;
            this.albums = r3.optInt("albums", -1);
            this.audios = r3.optInt("audios", this.audios);
            this.followers = r3.optInt("followers", this.followers);
            this.photos = r3.optInt("photos", this.photos);
            this.friends = r3.optInt("friends", this.friends);
            this.groups = r3.optInt("groups", this.groups);
            this.mutual_friends = r3.optInt("mutual_friends", this.mutual_friends);
            this.notes = r3.optInt("notes", this.notes);
            this.online_friends = r3.optInt("online_friends", this.online_friends);
            this.user_videos = r3.optInt("user_videos", this.user_videos);
            this.videos = r3.optInt("videos", this.videos);
            this.subscriptions = r3.optInt("subscriptions", this.subscriptions);
            this.pages = r3.optInt("pages", this.pages);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel r1, int r2) {
            r1.writeInt(this.albums);
            r1.writeInt(this.videos);
            r1.writeInt(this.audios);
            r1.writeInt(this.notes);
            r1.writeInt(this.friends);
            r1.writeInt(this.photos);
            r1.writeInt(this.groups);
            r1.writeInt(this.online_friends);
            r1.writeInt(this.mutual_friends);
            r1.writeInt(this.user_videos);
            r1.writeInt(this.followers);
            r1.writeInt(this.subscriptions);
            r1.writeInt(this.pages);
        }
    }

    public static class Occupation implements Parcelable {
        public static Parcelable.Creator<Occupation> CREATOR;
        public int id;
        public String name;
        public String type;

        static class a implements Parcelable.Creator<Occupation> {
            a() {
            }

            public Occupation a(Parcel r3) {
                return new Occupation(r3, null);
            }

            public Occupation[] b(int r1) {
                return new Occupation[r1];
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ Occupation createFromParcel(Parcel r1) {
                return a(r1);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ Occupation[] newArray(int r1) {
                return b(r1);
            }
        }

        static {
            CREATOR = new a();
        }

        private Occupation(Parcel r2) {
            this.id = -1;
            this.type = r2.readString();
            this.id = r2.readInt();
            this.name = r2.readString();
        }

        /* synthetic */ Occupation(Parcel r1, a r2) {
            this(r1);
        }

        Occupation(JSONObject r3) {
            this.id = -1;
            this.type = r3.optString("type");
            this.id = r3.optInt("id", this.id);
            this.name = r3.optString("name");
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel r1, int r2) {
            r1.writeString(this.type);
            r1.writeInt(this.id);
            r1.writeString(this.name);
        }
    }

    public static class Relative extends VKApiModel implements com.vk.sdk.api.model.a {
        public static Parcelable.Creator<Relative> CREATOR;
        public int id;
        public String name;

        static class a implements Parcelable.Creator<Relative> {
            a() {
            }

            public Relative a(Parcel r3) {
                return new Relative(r3, null);
            }

            public Relative[] b(int r1) {
                return new Relative[r1];
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ Relative createFromParcel(Parcel r1) {
                return a(r1);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ Relative[] newArray(int r1) {
                return b(r1);
            }
        }

        static {
            CREATOR = new a();
        }

        private Relative(Parcel r2) {
            this.id = r2.readInt();
            this.name = r2.readString();
        }

        /* synthetic */ Relative(Parcel r1, a r2) {
            this(r1);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.vk.sdk.api.model.a
        public int getId() {
            return this.id;
        }

        @Override // com.vk.sdk.api.model.VKApiModel
        public /* bridge */ /* synthetic */ VKApiModel parse(JSONObject r1) throws JSONException {
            return parse(r1);
        }

        @Override // com.vk.sdk.api.model.VKApiModel
        public Relative parse(JSONObject r2) {
            this.id = r2.optInt("id");
            this.name = r2.optString("name");
            return this;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel r1, int r2) {
            r1.writeInt(this.id);
            r1.writeString(this.name);
        }
    }

    static class a implements Parcelable.Creator<VKApiUserFull> {
        a() {
        }

        public VKApiUserFull a(Parcel r2) {
            return new VKApiUserFull(r2);
        }

        public VKApiUserFull[] b(int r1) {
            return new VKApiUserFull[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiUserFull createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ VKApiUserFull[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public VKApiUserFull() {
    }

    public VKApiUserFull(Parcel r4) {
        super(r4);
        this.activity = r4.readString();
        this.status_audio = (VKApiAudio) r4.readParcelable(VKApiAudio.class.getClassLoader());
        this.bdate = r4.readString();
        this.city = (VKApiCity) r4.readParcelable(VKApiCity.class.getClassLoader());
        this.country = (VKApiCountry) r4.readParcelable(VKApiCountry.class.getClassLoader());
        this.last_seen = r4.readLong();
        this.universities = (VKList) r4.readParcelable(VKList.class.getClassLoader());
        this.schools = (VKList) r4.readParcelable(VKList.class.getClassLoader());
        this.smoking = r4.readInt();
        this.alcohol = r4.readInt();
        this.political = r4.readInt();
        this.life_main = r4.readInt();
        this.people_main = r4.readInt();
        this.inspired_by = r4.readString();
        this.langs = r4.createStringArray();
        this.religion = r4.readString();
        this.facebook = r4.readString();
        this.facebook_name = r4.readString();
        this.livejournal = r4.readString();
        this.skype = r4.readString();
        this.site = r4.readString();
        this.twitter = r4.readString();
        this.instagram = r4.readString();
        this.mobile_phone = r4.readString();
        this.home_phone = r4.readString();
        this.screen_name = r4.readString();
        this.activities = r4.readString();
        this.interests = r4.readString();
        this.movies = r4.readString();
        this.f857tv = r4.readString();
        this.books = r4.readString();
        this.games = r4.readString();
        this.about = r4.readString();
        this.quotes = r4.readString();
        boolean r1 = true;
        if (r4.readByte() == 0) goto L5;
        boolean r0 = true;
    L6:
        this.can_post = r0;
        if (r4.readByte() == 0) goto L9;
        boolean r2 = true;
    L10:
        this.can_see_all_posts = r2;
        if (r4.readByte() == 0) goto L13;
        boolean r3 = true;
    L14:
        this.can_write_private_message = r3;
        if (r4.readByte() == 0) goto L17;
        boolean r5 = true;
    L18:
        this.wall_comments = r5;
        if (r4.readByte() == 0) goto L21;
        boolean r6 = true;
    L22:
        this.is_banned = r6;
        if (r4.readByte() == 0) goto L25;
        boolean r7 = true;
    L26:
        this.is_deleted = r7;
        if (r4.readByte() == 0) goto L29;
        boolean r8 = true;
    L30:
        this.wall_default_owner = r8;
        if (r4.readByte() == 0) goto L33;
        boolean r9 = true;
    L34:
        this.verified = r9;
        this.sex = r4.readInt();
        this.counters = (Counters) r4.readParcelable(Counters.class.getClassLoader());
        this.occupation = (Occupation) r4.readParcelable(Occupation.class.getClassLoader());
        this.relation = r4.readInt();
        this.relatives = (VKList) r4.readParcelable(VKList.class.getClassLoader());
        if (r4.readByte() != 0) goto L38;
        r1 = false;
    L38:
        this.blacklisted_by_me = r1;
        return;
    L33:
        r9 = false;
        goto L34
    L29:
        r8 = false;
        goto L30
    L25:
        r7 = false;
        goto L26
    L21:
        r6 = false;
        goto L22
    L17:
        r5 = false;
        goto L18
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

    public VKApiUserFull(JSONObject r1) throws JSONException {
        parse(r1);
    }

    @Override // com.vk.sdk.api.model.VKApiUser, com.vk.sdk.api.model.VKApiOwner, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.vk.sdk.api.model.VKApiUser, com.vk.sdk.api.model.VKApiOwner, com.vk.sdk.api.model.VKApiModel
    public /* bridge */ /* synthetic */ VKApiModel parse(JSONObject r1) throws JSONException {
        return parse(r1);
    }

    @Override // com.vk.sdk.api.model.VKApiUser, com.vk.sdk.api.model.VKApiOwner, com.vk.sdk.api.model.VKApiModel
    public /* bridge */ /* synthetic */ VKApiOwner parse(JSONObject r1) {
        return parse(r1);
    }

    @Override // com.vk.sdk.api.model.VKApiUser, com.vk.sdk.api.model.VKApiOwner, com.vk.sdk.api.model.VKApiModel
    public /* bridge */ /* synthetic */ VKApiUser parse(JSONObject r1) {
        return parse(r1);
    }

    @Override // com.vk.sdk.api.model.VKApiUser, com.vk.sdk.api.model.VKApiOwner, com.vk.sdk.api.model.VKApiModel
    public VKApiUserFull parse(JSONObject r5) {
        super.parse(r5);
        this.last_seen = b.d(r5.optJSONObject("last_seen"), CrashHianalyticsData.TIME);
        this.bdate = r5.optString("bdate");
        JSONObject r0 = r5.optJSONObject("city");
        if (r0 == null) goto L5;
        this.city = new VKApiCity().parse(r0);
    L5:
        JSONObject r1 = r5.optJSONObject("country");
        if (r1 == null) goto L8;
        this.country = new VKApiCountry().parse(r1);
    L8:
        this.universities = new VKList(r5.optJSONArray("universities"), VKApiUniversity.class);
        this.schools = new VKList(r5.optJSONArray("schools"), VKApiSchool.class);
        this.activity = r5.optString("activity");
        JSONObject r2 = r5.optJSONObject("status_audio");
        if (r2 == null) goto L11;
        this.status_audio = new VKApiAudio().parse(r2);
    L11:
        JSONObject r3 = r5.optJSONObject("personal");
        if (r3 == null) goto L21;
        this.smoking = r3.optInt("smoking");
        this.alcohol = r3.optInt("alcohol");
        this.political = r3.optInt("political");
        this.life_main = r3.optInt("life_main");
        this.people_main = r3.optInt("people_main");
        this.inspired_by = r3.optString("inspired_by");
        this.religion = r3.optString("religion");
        if (r3.has("langs") == false) goto L21;
        JSONArray r4 = r3.optJSONArray("langs");
        if (r4 == null) goto L21;
        this.langs = new String[r4.length()];
        int r6 = 0;
    L19:
        if (r6 >= r4.length()) goto L21;
        this.langs[r6] = r4.optString(r6);
        r6 = r6 + 1;
    L21:
        this.facebook = r5.optString("facebook");
        this.facebook_name = r5.optString("facebook_name");
        this.livejournal = r5.optString("livejournal");
        this.site = r5.optString("site");
        this.screen_name = r5.optString("screen_name", "id" + this.id);
        this.skype = r5.optString("skype");
        this.mobile_phone = r5.optString("mobile_phone");
        this.home_phone = r5.optString("home_phone");
        this.twitter = r5.optString("twitter");
        this.instagram = r5.optString("instagram");
        this.about = r5.optString("about");
        this.activities = r5.optString("activities");
        this.books = r5.optString("books");
        this.games = r5.optString("games");
        this.interests = r5.optString("interests");
        this.movies = r5.optString("movies");
        this.quotes = r5.optString("quotes");
        this.f857tv = r5.optString("tv");
        this.nickname = r5.optString("nickname", null);
        this.can_post = b.b(r5, "can_post");
        this.can_see_all_posts = b.b(r5, "can_see_all_posts");
        this.blacklisted_by_me = b.b(r5, "blacklisted_by_me");
        this.can_write_private_message = b.b(r5, "can_write_private_message");
        this.wall_comments = b.b(r5, "wall_default");
        String r7 = r5.optString("deactivated");
        this.is_deleted = "deleted".equals(r7);
        this.is_banned = "banned".equals(r7);
        this.wall_default_owner = "owner".equals(r5.optString("wall_default"));
        this.verified = b.b(r5, "verified");
        this.sex = r5.optInt("sex");
        JSONObject r8 = r5.optJSONObject("counters");
        if (r8 == null) goto L24;
        this.counters = new Counters(r8);
    L24:
        JSONObject r9 = r5.optJSONObject("occupation");
        if (r9 == null) goto L27;
        this.occupation = new Occupation(r9);
    L27:
        this.relation = r5.optInt("relation");
        if (r5.has("relatives") == true) goto L30;
    L33:
        return this;
    L30:
        if (this.relatives != null) goto L32;
        this.relatives = new VKList();
    L32:
        this.relatives.fill(r5.optJSONArray("relatives"), Relative.class);
        goto L33
    }

    @Override // com.vk.sdk.api.model.VKApiUser, com.vk.sdk.api.model.VKApiOwner, android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        super.writeToParcel(r3, r4);
        r3.writeString(this.activity);
        r3.writeParcelable(this.status_audio, r4);
        r3.writeString(this.bdate);
        r3.writeParcelable(this.city, r4);
        r3.writeParcelable(this.country, r4);
        r3.writeLong(this.last_seen);
        r3.writeParcelable(this.universities, r4);
        r3.writeParcelable(this.schools, r4);
        r3.writeInt(this.smoking);
        r3.writeInt(this.alcohol);
        r3.writeInt(this.political);
        r3.writeInt(this.life_main);
        r3.writeInt(this.people_main);
        r3.writeString(this.inspired_by);
        r3.writeStringArray(this.langs);
        r3.writeString(this.religion);
        r3.writeString(this.facebook);
        r3.writeString(this.facebook_name);
        r3.writeString(this.livejournal);
        r3.writeString(this.skype);
        r3.writeString(this.site);
        r3.writeString(this.twitter);
        r3.writeString(this.instagram);
        r3.writeString(this.mobile_phone);
        r3.writeString(this.home_phone);
        r3.writeString(this.screen_name);
        r3.writeString(this.activities);
        r3.writeString(this.interests);
        r3.writeString(this.movies);
        r3.writeString(this.f857tv);
        r3.writeString(this.books);
        r3.writeString(this.games);
        r3.writeString(this.about);
        r3.writeString(this.quotes);
        r3.writeByte(this.can_post ? 1 : 0);
        r3.writeByte(this.can_see_all_posts ? 1 : 0);
        r3.writeByte(this.can_write_private_message ? 1 : 0);
        r3.writeByte(this.wall_comments ? 1 : 0);
        r3.writeByte(this.is_banned ? 1 : 0);
        r3.writeByte(this.is_deleted ? 1 : 0);
        r3.writeByte(this.wall_default_owner ? 1 : 0);
        r3.writeByte(this.verified ? 1 : 0);
        r3.writeInt(this.sex);
        r3.writeParcelable(this.counters, r4);
        r3.writeParcelable(this.occupation, r4);
        r3.writeInt(this.relation);
        r3.writeParcelable(this.relatives, r4);
        r3.writeByte(this.blacklisted_by_me ? 1 : 0);
    }
}
