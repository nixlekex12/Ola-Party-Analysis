package net.ihago.act.api.lowactive;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ReplyMessageReq extends AndroidMessage<ReplyMessageReq, Builder> {
    public static final ProtoAdapter<ReplyMessageReq> ADAPTER = null;
    public static final Parcelable.Creator<ReplyMessageReq> CREATOR = null;
    public static final Long DEFAULT_AI_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long ai_uid;

    public static final class Builder extends Message.Builder<ReplyMessageReq, Builder> {
        public long ai_uid;

        public Builder() {
        }

        public Builder ai_uid(Long r3) {
            this.ai_uid = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ReplyMessageReq build() {
            return new ReplyMessageReq(Long.valueOf(this.ai_uid), super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<ReplyMessageReq> r0 = ProtoAdapter.newMessageAdapter(ReplyMessageReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_AI_UID = 0L;
    }

    public ReplyMessageReq(Long r2) {
        this(r2, ByteString.EMPTY);
    }

    public ReplyMessageReq(Long r2, ByteString r3) {
        super(ADAPTER, r3);
        this.ai_uid = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ReplyMessageReq) == true) goto L8;
        return false;
    L8:
        ReplyMessageReq r6 = (ReplyMessageReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.ai_uid, r6.ai_uid) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.ai_uid;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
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
        r0.ai_uid = this.ai_uid.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
