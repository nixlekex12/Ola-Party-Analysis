package net.ihago.room.srv.micqueue;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class QueueGetReq extends AndroidMessage<QueueGetReq, Builder> {
    public static final ProtoAdapter<QueueGetReq> ADAPTER = null;
    public static final Parcelable.Creator<QueueGetReq> CREATOR = null;
    public static final Boolean DEFAULT_RET_UID_JOINED = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Page#ADAPTER", tag = 1)
    public final Page page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean ret_uid_joined;

    public static final class Builder extends Message.Builder<QueueGetReq, Builder> {
        public Page page;
        public boolean ret_uid_joined;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public QueueGetReq build() {
            return new QueueGetReq(this.page, Boolean.valueOf(this.ret_uid_joined), super.buildUnknownFields());
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder ret_uid_joined(Boolean r1) {
            this.ret_uid_joined = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<QueueGetReq> r0 = ProtoAdapter.newMessageAdapter(QueueGetReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RET_UID_JOINED = Boolean.FALSE;
    }

    public QueueGetReq(Page r2, Boolean r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public QueueGetReq(Page r2, Boolean r3, ByteString r4) {
        super(ADAPTER, r4);
        this.page = r2;
        this.ret_uid_joined = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof QueueGetReq) == true) goto L8;
        return false;
    L8:
        QueueGetReq r6 = (QueueGetReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.page, r6.page) == false) goto L15;
        if (Internal.equals(this.ret_uid_joined, r6.ret_uid_joined) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Page r2 = this.page;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.ret_uid_joined;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.page = this.page;
        r0.ret_uid_joined = this.ret_uid_joined.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
