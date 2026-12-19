package net.ihago.room.srv.micqueue;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetConfigRes extends AndroidMessage<GetConfigRes, Builder> {
    public static final ProtoAdapter<GetConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetConfigRes> CREATOR = null;
    public static final Boolean DEFAULT_IS_QUEUE_WHITE_ROOM = null;
    public static final Long DEFAULT_JUMP_QUEUE_LEAST_DIAMOND = null;
    public static final Boolean DEFAULT_TURN_ON_MIC_QUEUE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean is_queue_white_room;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long jump_queue_least_diamond;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public final Boolean turn_on_mic_queue;

    public static final class Builder extends Message.Builder<GetConfigRes, Builder> {
        public boolean is_queue_white_room;
        public long jump_queue_least_diamond;
        public Result result;
        public boolean turn_on_mic_queue;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetConfigRes build() {
            return new GetConfigRes(this.result, Boolean.valueOf(this.is_queue_white_room), Long.valueOf(this.jump_queue_least_diamond), Boolean.valueOf(this.turn_on_mic_queue), super.buildUnknownFields());
        }

        public Builder is_queue_white_room(Boolean r1) {
            this.is_queue_white_room = r1.booleanValue();
            return this;
        }

        public Builder jump_queue_least_diamond(Long r3) {
            this.jump_queue_least_diamond = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder turn_on_mic_queue(Boolean r1) {
            this.turn_on_mic_queue = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_IS_QUEUE_WHITE_ROOM = r1;
        DEFAULT_JUMP_QUEUE_LEAST_DIAMOND = 0L;
        DEFAULT_TURN_ON_MIC_QUEUE = r1;
    }

    public GetConfigRes(Result r7, Boolean r8, Long r9, Boolean r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetConfigRes(Result r2, Boolean r3, Long r4, Boolean r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.is_queue_white_room = r3;
        this.jump_queue_least_diamond = r4;
        this.turn_on_mic_queue = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetConfigRes) == true) goto L8;
        return false;
    L8:
        GetConfigRes r6 = (GetConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.is_queue_white_room, r6.is_queue_white_room) == false) goto L19;
        if (Internal.equals(this.jump_queue_least_diamond, r6.jump_queue_least_diamond) == false) goto L19;
        if (Internal.equals(this.turn_on_mic_queue, r6.turn_on_mic_queue) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.is_queue_white_room;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.jump_queue_least_diamond;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.turn_on_mic_queue;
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
        r0.result = this.result;
        r0.is_queue_white_room = this.is_queue_white_room.booleanValue();
        r0.jump_queue_least_diamond = this.jump_queue_least_diamond.longValue();
        r0.turn_on_mic_queue = this.turn_on_mic_queue.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
