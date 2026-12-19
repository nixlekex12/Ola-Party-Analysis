package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class LikeReq extends AndroidMessage<LikeReq, Builder> {
    public static final ProtoAdapter<LikeReq> ADAPTER = null;
    public static final Parcelable.Creator<LikeReq> CREATOR = null;
    public static final Boolean DEFAULT_LIKE = null;
    public static final String DEFAULT_POST_ID = "";
    public static final String DEFAULT_POST_PG_SOURCE = "";
    public static final String DEFAULT_TOKEN = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean like;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String post_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String post_pg_source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String token;

    public static final class Builder extends Message.Builder<LikeReq, Builder> {
        public boolean like;
        public String post_id;
        public String post_pg_source;
        public String token;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public LikeReq build() {
            return new LikeReq(this.post_id, Boolean.valueOf(this.like), this.token, this.post_pg_source, super.buildUnknownFields());
        }

        public Builder like(Boolean r1) {
            this.like = r1.booleanValue();
            return this;
        }

        public Builder post_id(String r1) {
            this.post_id = r1;
            return this;
        }

        public Builder post_pg_source(String r1) {
            this.post_pg_source = r1;
            return this;
        }

        public Builder token(String r1) {
            this.token = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<LikeReq> r0 = ProtoAdapter.newMessageAdapter(LikeReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LIKE = Boolean.FALSE;
    }

    public LikeReq(String r7, Boolean r8, String r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public LikeReq(String r2, Boolean r3, String r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.post_id = r2;
        this.like = r3;
        this.token = r4;
        this.post_pg_source = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof LikeReq) == true) goto L8;
        return false;
    L8:
        LikeReq r6 = (LikeReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.post_id, r6.post_id) == false) goto L19;
        if (Internal.equals(this.like, r6.like) == false) goto L19;
        if (Internal.equals(this.token, r6.token) == false) goto L19;
        if (Internal.equals(this.post_pg_source, r6.post_pg_source) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.post_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.like;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.token;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.post_pg_source;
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
        r0.post_id = this.post_id;
        r0.like = this.like.booleanValue();
        r0.token = this.token;
        r0.post_pg_source = this.post_pg_source;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
