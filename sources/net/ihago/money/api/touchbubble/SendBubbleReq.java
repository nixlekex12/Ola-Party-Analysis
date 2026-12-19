package net.ihago.money.api.touchbubble;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SendBubbleReq extends AndroidMessage<SendBubbleReq, Builder> {
    public static final ProtoAdapter<SendBubbleReq> ADAPTER = null;
    public static final Parcelable.Creator<SendBubbleReq> CREATOR = null;
    public static final Integer DEFAULT_BUBBLE_ID = null;
    public static final Integer DEFAULT_TIMES = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer bubble_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer times;

    public static final class Builder extends Message.Builder<SendBubbleReq, Builder> {
        public int bubble_id;
        public int times;

        public Builder() {
        }

        public Builder bubble_id(Integer r1) {
            this.bubble_id = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SendBubbleReq build() {
            return new SendBubbleReq(Integer.valueOf(this.bubble_id), Integer.valueOf(this.times), super.buildUnknownFields());
        }

        public Builder times(Integer r1) {
            this.times = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SendBubbleReq> r0 = ProtoAdapter.newMessageAdapter(SendBubbleReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_BUBBLE_ID = 0;
        DEFAULT_TIMES = 0;
    }

    public SendBubbleReq(Integer r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public SendBubbleReq(Integer r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.bubble_id = r2;
        this.times = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SendBubbleReq) == true) goto L8;
        return false;
    L8:
        SendBubbleReq r6 = (SendBubbleReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.bubble_id, r6.bubble_id) == false) goto L15;
        if (Internal.equals(this.times, r6.times) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.bubble_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.times;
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
        r0.bubble_id = this.bubble_id.intValue();
        r0.times = this.times.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
