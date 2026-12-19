package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class SubTopPost extends AndroidMessage<SubTopPost, Builder> {
    public static final ProtoAdapter<SubTopPost> ADAPTER = null;
    public static final Parcelable.Creator<SubTopPost> CREATOR = null;
    public static final String DEFAULT_APP = "";
    public static final Long DEFAULT_EXPIRE_AT = null;
    public static final String DEFAULT_POST_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String app;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long expire_at;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String post_id;

    public static final class Builder extends Message.Builder<SubTopPost, Builder> {
        public String app;
        public long expire_at;
        public String post_id;

        public Builder() {
        }

        public Builder app(String r1) {
            this.app = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SubTopPost build() {
            return new SubTopPost(this.post_id, Long.valueOf(this.expire_at), this.app, super.buildUnknownFields());
        }

        public Builder expire_at(Long r3) {
            this.expire_at = r3.longValue();
            return this;
        }

        public Builder post_id(String r1) {
            this.post_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SubTopPost> r0 = ProtoAdapter.newMessageAdapter(SubTopPost.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_EXPIRE_AT = 0L;
    }

    public SubTopPost(String r2, Long r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public SubTopPost(String r2, Long r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.post_id = r2;
        this.expire_at = r3;
        this.app = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SubTopPost) == true) goto L8;
        return false;
    L8:
        SubTopPost r6 = (SubTopPost) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.post_id, r6.post_id) == false) goto L17;
        if (Internal.equals(this.expire_at, r6.expire_at) == false) goto L17;
        if (Internal.equals(this.app, r6.app) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.post_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.expire_at;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.app;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.post_id = this.post_id;
        r0.expire_at = this.expire_at.longValue();
        r0.app = this.app;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
