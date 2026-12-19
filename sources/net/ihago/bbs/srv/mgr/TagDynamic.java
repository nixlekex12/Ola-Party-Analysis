package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class TagDynamic extends AndroidMessage<TagDynamic, Builder> {
    public static final ProtoAdapter<TagDynamic> ADAPTER = null;
    public static final Parcelable.Creator<TagDynamic> CREATOR = null;
    public static final Long DEFAULT_JOINED = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.AlbumInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<AlbumInfo> hot_posts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 3)
    public final List<String> images;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long joined;

    @WireField(adapter = "biz.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<UserInfo> users;

    public static final class Builder extends Message.Builder<TagDynamic, Builder> {
        public List<AlbumInfo> hot_posts;
        public List<String> images;
        public long joined;
        public List<UserInfo> users;

        public Builder() {
            this.users = Internal.newMutableList();
            this.images = Internal.newMutableList();
            this.hot_posts = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TagDynamic build() {
            return new TagDynamic(Long.valueOf(this.joined), this.users, this.images, this.hot_posts, super.buildUnknownFields());
        }

        public Builder hot_posts(List<AlbumInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.hot_posts = r1;
            return this;
        }

        public Builder images(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.images = r1;
            return this;
        }

        public Builder joined(Long r3) {
            this.joined = r3.longValue();
            return this;
        }

        public Builder users(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.users = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<TagDynamic> r0 = ProtoAdapter.newMessageAdapter(TagDynamic.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_JOINED = 0L;
    }

    public TagDynamic(Long r7, List<UserInfo> r8, List<String> r9, List<AlbumInfo> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public TagDynamic(Long r2, List<UserInfo> r3, List<String> r4, List<AlbumInfo> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.joined = r2;
        this.users = Internal.immutableCopyOf("users", r3);
        this.images = Internal.immutableCopyOf("images", r4);
        this.hot_posts = Internal.immutableCopyOf("hot_posts", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TagDynamic) == true) goto L8;
        return false;
    L8:
        TagDynamic r6 = (TagDynamic) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.joined, r6.joined) == false) goto L19;
        if (this.users.equals(r6.users) == false) goto L19;
        if (this.images.equals(r6.images) == false) goto L19;
        if (this.hot_posts.equals(r6.hot_posts) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.joined;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((((((r1 + r3) * 37) + this.users.hashCode()) * 37) + this.images.hashCode()) * 37) + this.hot_posts.hashCode();
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.joined = this.joined.longValue();
        r0.users = Internal.copyOf(this.users);
        r0.images = Internal.copyOf(this.images);
        r0.hot_posts = Internal.copyOf(this.hot_posts);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
