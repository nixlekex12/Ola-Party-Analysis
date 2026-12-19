package net.ihago.room.srv.micqueue;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RoomMicQueueSwitchNotify extends AndroidMessage<RoomMicQueueSwitchNotify, Builder> {
    public static final ProtoAdapter<RoomMicQueueSwitchNotify> ADAPTER = null;
    public static final Parcelable.Creator<RoomMicQueueSwitchNotify> CREATOR = null;
    public static final Boolean DEFAULT_IS_ROOM_MIC_QUEUE_ON = null;
    public static final Long DEFAULT_OPERATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean is_room_mic_queue_on;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long operator;

    public static final class Builder extends Message.Builder<RoomMicQueueSwitchNotify, Builder> {
        public boolean is_room_mic_queue_on;
        public long operator;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RoomMicQueueSwitchNotify build() {
            return new RoomMicQueueSwitchNotify(Boolean.valueOf(this.is_room_mic_queue_on), Long.valueOf(this.operator), super.buildUnknownFields());
        }

        public Builder is_room_mic_queue_on(Boolean r1) {
            this.is_room_mic_queue_on = r1.booleanValue();
            return this;
        }

        public Builder operator(Long r3) {
            this.operator = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<RoomMicQueueSwitchNotify> r0 = ProtoAdapter.newMessageAdapter(RoomMicQueueSwitchNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_ROOM_MIC_QUEUE_ON = Boolean.FALSE;
        DEFAULT_OPERATOR = 0L;
    }

    public RoomMicQueueSwitchNotify(Boolean r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public RoomMicQueueSwitchNotify(Boolean r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.is_room_mic_queue_on = r2;
        this.operator = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomMicQueueSwitchNotify) == true) goto L8;
        return false;
    L8:
        RoomMicQueueSwitchNotify r6 = (RoomMicQueueSwitchNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.is_room_mic_queue_on, r6.is_room_mic_queue_on) == false) goto L15;
        if (Internal.equals(this.operator, r6.operator) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.is_room_mic_queue_on;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.operator;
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
        r0.is_room_mic_queue_on = this.is_room_mic_queue_on.booleanValue();
        r0.operator = this.operator.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
