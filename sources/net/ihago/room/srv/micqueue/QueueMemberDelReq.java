package net.ihago.room.srv.micqueue;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class QueueMemberDelReq extends AndroidMessage<QueueMemberDelReq, Builder> {
    public static final ProtoAdapter<QueueMemberDelReq> ADAPTER = null;
    public static final Parcelable.Creator<QueueMemberDelReq> CREATOR = null;
    public static final Integer DEFAULT_DEL_REASON = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer del_reason;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<QueueMemberDelReq, Builder> {
        public int del_reason;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public QueueMemberDelReq build() {
            return new QueueMemberDelReq(Long.valueOf(this.uid), Integer.valueOf(this.del_reason), super.buildUnknownFields());
        }

        public Builder del_reason(Integer r1) {
            this.del_reason = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<QueueMemberDelReq> r0 = ProtoAdapter.newMessageAdapter(QueueMemberDelReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_DEL_REASON = 0;
    }

    public QueueMemberDelReq(Long r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public QueueMemberDelReq(Long r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.uid = r2;
        this.del_reason = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof QueueMemberDelReq) == true) goto L8;
        return false;
    L8:
        QueueMemberDelReq r6 = (QueueMemberDelReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L15;
        if (Internal.equals(this.del_reason, r6.del_reason) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.del_reason;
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
        r0.uid = this.uid.longValue();
        r0.del_reason = this.del_reason.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
