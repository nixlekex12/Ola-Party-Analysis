package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import net.ihago.base.tag.Tag;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class DetailTagInfo extends AndroidMessage<DetailTagInfo, Builder> {
    public static final ProtoAdapter<DetailTagInfo> ADAPTER = null;
    public static final Parcelable.Creator<DetailTagInfo> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final Long DEFAULT_CREATEUID = null;
    public static final Integer DEFAULT_NEWPOSTCOUNT = null;
    public static final String DEFAULT_NICK = "";
    public static final Boolean DEFAULT_SET_PASS = null;
    public static final Integer DEFAULT_TAGTYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long createUid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer newPostCount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String nick;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.PostInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 8)
    public final List<PostInfo> posts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public final Boolean set_pass;

    @WireField(adapter = "net.ihago.base.tag.Tag#ADAPTER", tag = 4)
    public final Tag tag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer tagType;

    public static final class Builder extends Message.Builder<DetailTagInfo, Builder> {
        public String avatar;
        public long createUid;
        public int newPostCount;
        public String nick;
        public List<PostInfo> posts;
        public boolean set_pass;
        public Tag tag;
        public int tagType;

        public Builder() {
            this.posts = Internal.newMutableList();
        }

        public Builder avatar(String r1) {
            this.avatar = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public DetailTagInfo build() {
            return new DetailTagInfo(Long.valueOf(this.createUid), this.nick, this.avatar, this.tag, Integer.valueOf(this.tagType), Integer.valueOf(this.newPostCount), this.posts, Boolean.valueOf(this.set_pass), super.buildUnknownFields());
        }

        public Builder createUid(Long r3) {
            this.createUid = r3.longValue();
            return this;
        }

        public Builder newPostCount(Integer r1) {
            this.newPostCount = r1.intValue();
            return this;
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder posts(List<PostInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.posts = r1;
            return this;
        }

        public Builder set_pass(Boolean r1) {
            this.set_pass = r1.booleanValue();
            return this;
        }

        public Builder tag(Tag r1) {
            this.tag = r1;
            return this;
        }

        public Builder tagType(Integer r1) {
            this.tagType = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<DetailTagInfo> r0 = ProtoAdapter.newMessageAdapter(DetailTagInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CREATEUID = 0L;
        DEFAULT_TAGTYPE = 0;
        DEFAULT_NEWPOSTCOUNT = 0;
        DEFAULT_SET_PASS = Boolean.FALSE;
    }

    public DetailTagInfo(Long r11, String r12, String r13, Tag r14, Integer r15, Integer r16, List<PostInfo> r17, Boolean r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public DetailTagInfo(Long r2, String r3, String r4, Tag r5, Integer r6, Integer r7, List<PostInfo> r8, Boolean r9, ByteString r10) {
        super(ADAPTER, r10);
        this.createUid = r2;
        this.nick = r3;
        this.avatar = r4;
        this.tag = r5;
        this.tagType = r6;
        this.newPostCount = r7;
        this.posts = Internal.immutableCopyOf("posts", r8);
        this.set_pass = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof DetailTagInfo) == true) goto L8;
        return false;
    L8:
        DetailTagInfo r6 = (DetailTagInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.createUid, r6.createUid) == false) goto L27;
        if (Internal.equals(this.nick, r6.nick) == false) goto L27;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L27;
        if (Internal.equals(this.tag, r6.tag) == false) goto L27;
        if (Internal.equals(this.tagType, r6.tagType) == false) goto L27;
        if (Internal.equals(this.newPostCount, r6.newPostCount) == false) goto L27;
        if (this.posts.equals(r6.posts) == false) goto L27;
        if (Internal.equals(this.set_pass, r6.set_pass) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.createUid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.nick;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.avatar;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Tag r12 = this.tag;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.tagType;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.newPostCount;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (((r17 + r19) * 37) + this.posts.hashCode()) * 37;
        Boolean r21 = this.set_pass;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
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
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.createUid = this.createUid.longValue();
        r0.nick = this.nick;
        r0.avatar = this.avatar;
        r0.tag = this.tag;
        r0.tagType = this.tagType.intValue();
        r0.newPostCount = this.newPostCount.intValue();
        r0.posts = Internal.copyOf(this.posts);
        r0.set_pass = this.set_pass.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
