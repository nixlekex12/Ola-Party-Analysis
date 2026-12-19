package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetCityPostsRes extends AndroidMessage<GetCityPostsRes, Builder> {
    public static final ProtoAdapter<GetCityPostsRes> ADAPTER = null;
    public static final Parcelable.Creator<GetCityPostsRes> CREATOR = null;
    public static final String DEFAULT_CITY = "";
    public static final Long DEFAULT_TOTAL_POSTS = null;
    public static final Long DEFAULT_TOTAL_USERS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String city;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.CityUser#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<CityUser> city_users;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.PostInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 6)
    public final List<PostInfo> posts;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long total_posts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long total_users;

    public static final class Builder extends Message.Builder<GetCityPostsRes, Builder> {
        public String city;
        public List<CityUser> city_users;
        public Page page;
        public List<PostInfo> posts;
        public Result result;
        public long total_posts;
        public long total_users;

        public Builder() {
            this.city_users = Internal.newMutableList();
            this.posts = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetCityPostsRes build() {
            return new GetCityPostsRes(this.result, this.page, Long.valueOf(this.total_users), this.city_users, Long.valueOf(this.total_posts), this.posts, this.city, super.buildUnknownFields());
        }

        public Builder city(String r1) {
            this.city = r1;
            return this;
        }

        public Builder city_users(List<CityUser> r1) {
            Internal.checkElementsNotNull(r1);
            this.city_users = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder posts(List<PostInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.posts = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder total_posts(Long r3) {
            this.total_posts = r3.longValue();
            return this;
        }

        public Builder total_users(Long r3) {
            this.total_users = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetCityPostsRes> r0 = ProtoAdapter.newMessageAdapter(GetCityPostsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TOTAL_USERS = 0L;
        DEFAULT_TOTAL_POSTS = 0L;
    }

    public GetCityPostsRes(Result r10, Page r11, Long r12, List<CityUser> r13, Long r14, List<PostInfo> r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GetCityPostsRes(Result r2, Page r3, Long r4, List<CityUser> r5, Long r6, List<PostInfo> r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        this.result = r2;
        this.page = r3;
        this.total_users = r4;
        this.city_users = Internal.immutableCopyOf("city_users", r5);
        this.total_posts = r6;
        this.posts = Internal.immutableCopyOf("posts", r7);
        this.city = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetCityPostsRes) == true) goto L8;
        return false;
    L8:
        GetCityPostsRes r6 = (GetCityPostsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L25;
        if (Internal.equals(this.page, r6.page) == false) goto L25;
        if (Internal.equals(this.total_users, r6.total_users) == false) goto L25;
        if (this.city_users.equals(r6.city_users) == false) goto L25;
        if (Internal.equals(this.total_posts, r6.total_posts) == false) goto L25;
        if (this.posts.equals(r6.posts) == false) goto L25;
        if (Internal.equals(this.city, r6.city) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Page r6 = this.page;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.total_users;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.city_users.hashCode()) * 37;
        Long r12 = this.total_posts;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this.posts.hashCode()) * 37;
        String r15 = this.city;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.page = this.page;
        r0.total_users = this.total_users.longValue();
        r0.city_users = Internal.copyOf(this.city_users);
        r0.total_posts = this.total_posts.longValue();
        r0.posts = Internal.copyOf(this.posts);
        r0.city = this.city;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
