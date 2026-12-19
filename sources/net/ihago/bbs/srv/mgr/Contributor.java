package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import net.ihago.bbs.srv.entity.Post;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class Contributor extends AndroidMessage<Contributor, Builder> {
    public static final ProtoAdapter<Contributor> ADAPTER = null;
    public static final Parcelable.Creator<Contributor> CREATOR = null;
    public static final Long DEFAULT_LIKE_COUNT = null;
    public static final Long DEFAULT_POST_COUNT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long like_count;

    @WireField(adapter = "net.ihago.bbs.srv.entity.Post#ADAPTER", tag = 6)
    public final Post post;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long post_count;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 3)
    public final UserInfo user;

    public static final class Builder extends Message.Builder<Contributor, Builder> {
        public long like_count;
        public Post post;
        public long post_count;
        public UserInfo user;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Contributor build() {
            return new Contributor(this.user, Long.valueOf(this.post_count), Long.valueOf(this.like_count), this.post, super.buildUnknownFields());
        }

        public Builder like_count(Long r3) {
            this.like_count = r3.longValue();
            return this;
        }

        public Builder post(Post r1) {
            this.post = r1;
            return this;
        }

        public Builder post_count(Long r3) {
            this.post_count = r3.longValue();
            return this;
        }

        public Builder user(UserInfo r1) {
            this.user = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Contributor> r0 = ProtoAdapter.newMessageAdapter(Contributor.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_POST_COUNT = 0L;
        DEFAULT_LIKE_COUNT = 0L;
    }

    public Contributor(UserInfo r7, Long r8, Long r9, Post r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public Contributor(UserInfo r2, Long r3, Long r4, Post r5, ByteString r6) {
        super(ADAPTER, r6);
        this.user = r2;
        this.post_count = r3;
        this.like_count = r4;
        this.post = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Contributor) == true) goto L8;
        return false;
    L8:
        Contributor r6 = (Contributor) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.user, r6.user) == false) goto L19;
        if (Internal.equals(this.post_count, r6.post_count) == false) goto L19;
        if (Internal.equals(this.like_count, r6.like_count) == false) goto L19;
        if (Internal.equals(this.post, r6.post) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        UserInfo r2 = this.user;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.post_count;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.like_count;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Post r12 = this.post;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.user = this.user;
        r0.post_count = this.post_count.longValue();
        r0.like_count = this.like_count.longValue();
        r0.post = this.post;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
