package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NotifyJoinMicQueue extends AndroidMessage<NotifyJoinMicQueue, Builder> {
    public static final ProtoAdapter<NotifyJoinMicQueue> ADAPTER = null;
    public static final Parcelable.Creator<NotifyJoinMicQueue> CREATOR = null;
    public static final Long DEFAULT_ANCHOR_UID = null;
    public static final Boolean DEFAULT_DELETE = null;
    public static final Integer DEFAULT_JOIN_MIC_TYPE = null;
    public static final Long DEFAULT_JOIN_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long anchor_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean delete;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer join_mic_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long join_uid;

    public static final class Builder extends Message.Builder<NotifyJoinMicQueue, Builder> {
        public long anchor_uid;
        public boolean delete;
        public int join_mic_type;
        public long join_uid;

        public Builder() {
        }

        public Builder anchor_uid(Long r3) {
            this.anchor_uid = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotifyJoinMicQueue build() {
            return new NotifyJoinMicQueue(Long.valueOf(this.join_uid), Long.valueOf(this.anchor_uid), Integer.valueOf(this.join_mic_type), Boolean.valueOf(this.delete), super.buildUnknownFields());
        }

        public Builder delete(Boolean r1) {
            this.delete = r1.booleanValue();
            return this;
        }

        public Builder join_mic_type(Integer r1) {
            this.join_mic_type = r1.intValue();
            return this;
        }

        public Builder join_uid(Long r3) {
            this.join_uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<NotifyJoinMicQueue> r0 = ProtoAdapter.newMessageAdapter(NotifyJoinMicQueue.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_JOIN_UID = 0L;
        DEFAULT_ANCHOR_UID = 0L;
        DEFAULT_JOIN_MIC_TYPE = 0;
        DEFAULT_DELETE = Boolean.FALSE;
    }

    public NotifyJoinMicQueue(Long r7, Long r8, Integer r9, Boolean r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public NotifyJoinMicQueue(Long r2, Long r3, Integer r4, Boolean r5, ByteString r6) {
        super(ADAPTER, r6);
        this.join_uid = r2;
        this.anchor_uid = r3;
        this.join_mic_type = r4;
        this.delete = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotifyJoinMicQueue) == true) goto L8;
        return false;
    L8:
        NotifyJoinMicQueue r6 = (NotifyJoinMicQueue) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.join_uid, r6.join_uid) == false) goto L19;
        if (Internal.equals(this.anchor_uid, r6.anchor_uid) == false) goto L19;
        if (Internal.equals(this.join_mic_type, r6.join_mic_type) == false) goto L19;
        if (Internal.equals(this.delete, r6.delete) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.join_uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.anchor_uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.join_mic_type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.delete;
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
        r0.join_uid = this.join_uid.longValue();
        r0.anchor_uid = this.anchor_uid.longValue();
        r0.join_mic_type = this.join_mic_type.intValue();
        r0.delete = this.delete.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
