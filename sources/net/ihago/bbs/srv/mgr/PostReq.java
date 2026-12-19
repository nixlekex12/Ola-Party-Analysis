package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import net.ihago.bbs.srv.entity.Post;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class PostReq extends AndroidMessage<PostReq, Builder> {
    public static final ProtoAdapter<PostReq> ADAPTER = null;
    public static final Parcelable.Creator<PostReq> CREATOR = null;
    public static final String DEFAULT_COMMENT_ID = "";
    public static final String DEFAULT_POST_PG_SOURCE = "";
    public static final Integer DEFAULT_POST_TYPE = null;
    public static final Integer DEFAULT_SOURCE_TYPE = null;
    public static final String DEFAULT_SPECIAL_STICKER_ID = "";
    public static final String DEFAULT_TOKEN = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String comment_id;

    @WireField(adapter = "net.ihago.bbs.srv.entity.Post#ADAPTER", tag = 2)
    public final Post post;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String post_pg_source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer post_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer source_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String special_sticker_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 5)
    public final List<String> sync_cids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String token;

    public static final class Builder extends Message.Builder<PostReq, Builder> {
        public String comment_id;
        public Post post;
        public String post_pg_source;
        public int post_type;
        public int source_type;
        public String special_sticker_id;
        public List<String> sync_cids;
        public String token;

        public Builder() {
            this.sync_cids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PostReq build() {
            return new PostReq(this.post, this.comment_id, this.sync_cids, this.token, Integer.valueOf(this.source_type), this.post_pg_source, Integer.valueOf(this.post_type), this.special_sticker_id, super.buildUnknownFields());
        }

        public Builder comment_id(String r1) {
            this.comment_id = r1;
            return this;
        }

        public Builder post(Post r1) {
            this.post = r1;
            return this;
        }

        public Builder post_pg_source(String r1) {
            this.post_pg_source = r1;
            return this;
        }

        public Builder post_type(Integer r1) {
            this.post_type = r1.intValue();
            return this;
        }

        public Builder source_type(Integer r1) {
            this.source_type = r1.intValue();
            return this;
        }

        public Builder special_sticker_id(String r1) {
            this.special_sticker_id = r1;
            return this;
        }

        public Builder sync_cids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.sync_cids = r1;
            return this;
        }

        public Builder token(String r1) {
            this.token = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PostReq> r0 = ProtoAdapter.newMessageAdapter(PostReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SOURCE_TYPE = 0;
        DEFAULT_POST_TYPE = 0;
    }

    public PostReq(Post r11, String r12, List<String> r13, String r14, Integer r15, String r16, Integer r17, String r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public PostReq(Post r2, String r3, List<String> r4, String r5, Integer r6, String r7, Integer r8, String r9, ByteString r10) {
        super(ADAPTER, r10);
        this.post = r2;
        this.comment_id = r3;
        this.sync_cids = Internal.immutableCopyOf("sync_cids", r4);
        this.token = r5;
        this.source_type = r6;
        this.post_pg_source = r7;
        this.post_type = r8;
        this.special_sticker_id = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PostReq) == true) goto L8;
        return false;
    L8:
        PostReq r6 = (PostReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.post, r6.post) == false) goto L27;
        if (Internal.equals(this.comment_id, r6.comment_id) == false) goto L27;
        if (this.sync_cids.equals(r6.sync_cids) == false) goto L27;
        if (Internal.equals(this.token, r6.token) == false) goto L27;
        if (Internal.equals(this.source_type, r6.source_type) == false) goto L27;
        if (Internal.equals(this.post_pg_source, r6.post_pg_source) == false) goto L27;
        if (Internal.equals(this.post_type, r6.post_type) == false) goto L27;
        if (Internal.equals(this.special_sticker_id, r6.special_sticker_id) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Post r2 = this.post;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.comment_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.sync_cids.hashCode()) * 37;
        String r9 = this.token;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.source_type;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.post_pg_source;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.post_type;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.special_sticker_id;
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
        r0.post = this.post;
        r0.comment_id = this.comment_id;
        r0.sync_cids = Internal.copyOf(this.sync_cids);
        r0.token = this.token;
        r0.source_type = this.source_type.intValue();
        r0.post_pg_source = this.post_pg_source;
        r0.post_type = this.post_type.intValue();
        r0.special_sticker_id = this.special_sticker_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
