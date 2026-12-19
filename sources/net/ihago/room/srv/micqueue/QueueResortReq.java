package net.ihago.room.srv.micqueue;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class QueueResortReq extends AndroidMessage<QueueResortReq, Builder> {
    public static final ProtoAdapter<QueueResortReq> ADAPTER = null;
    public static final Parcelable.Creator<QueueResortReq> CREATOR = null;
    public static final Long DEFAULT_AFTER_UID = null;
    public static final Long DEFAULT_SORT_ID = null;
    public static final Long DEFAULT_SORT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long after_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long sort_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long sort_uid;

    public static final class Builder extends Message.Builder<QueueResortReq, Builder> {
        public long after_uid;
        public long sort_id;
        public long sort_uid;

        public Builder() {
        }

        public Builder after_uid(Long r3) {
            this.after_uid = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public QueueResortReq build() {
            return new QueueResortReq(Long.valueOf(this.sort_uid), Long.valueOf(this.after_uid), Long.valueOf(this.sort_id), super.buildUnknownFields());
        }

        public Builder sort_id(Long r3) {
            this.sort_id = r3.longValue();
            return this;
        }

        public Builder sort_uid(Long r3) {
            this.sort_uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<QueueResortReq> r0 = ProtoAdapter.newMessageAdapter(QueueResortReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SORT_UID = 0L;
        DEFAULT_AFTER_UID = 0L;
        DEFAULT_SORT_ID = 0L;
    }

    public QueueResortReq(Long r2, Long r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public QueueResortReq(Long r2, Long r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.sort_uid = r2;
        this.after_uid = r3;
        this.sort_id = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof QueueResortReq) == true) goto L8;
        return false;
    L8:
        QueueResortReq r6 = (QueueResortReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.sort_uid, r6.sort_uid) == false) goto L17;
        if (Internal.equals(this.after_uid, r6.after_uid) == false) goto L17;
        if (Internal.equals(this.sort_id, r6.sort_id) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.sort_uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.after_uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.sort_id;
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
        r0.sort_uid = this.sort_uid.longValue();
        r0.after_uid = this.after_uid.longValue();
        r0.sort_id = this.sort_id.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
