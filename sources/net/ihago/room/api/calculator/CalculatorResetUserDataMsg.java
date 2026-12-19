package net.ihago.room.api.calculator;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CalculatorResetUserDataMsg extends AndroidMessage<CalculatorResetUserDataMsg, Builder> {
    public static final ProtoAdapter<CalculatorResetUserDataMsg> ADAPTER = null;
    public static final Parcelable.Creator<CalculatorResetUserDataMsg> CREATOR = null;
    public static final Integer DEFAULT_EVENT_TYPE = null;
    public static final Long DEFAULT_SEAT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer event_type;

    @WireField(adapter = "net.ihago.room.api.calculator.CalculatorMsgBase#ADAPTER", tag = 1)
    public final CalculatorMsgBase info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long seat;

    public static final class Builder extends Message.Builder<CalculatorResetUserDataMsg, Builder> {
        public int event_type;
        public CalculatorMsgBase info;
        public long seat;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CalculatorResetUserDataMsg build() {
            return new CalculatorResetUserDataMsg(this.info, Integer.valueOf(this.event_type), Long.valueOf(this.seat), super.buildUnknownFields());
        }

        public Builder event_type(Integer r1) {
            this.event_type = r1.intValue();
            return this;
        }

        public Builder info(CalculatorMsgBase r1) {
            this.info = r1;
            return this;
        }

        public Builder seat(Long r3) {
            this.seat = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CalculatorResetUserDataMsg> r0 = ProtoAdapter.newMessageAdapter(CalculatorResetUserDataMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_EVENT_TYPE = 0;
        DEFAULT_SEAT = 0L;
    }

    public CalculatorResetUserDataMsg(CalculatorMsgBase r2, Integer r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public CalculatorResetUserDataMsg(CalculatorMsgBase r2, Integer r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.info = r2;
        this.event_type = r3;
        this.seat = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CalculatorResetUserDataMsg) == true) goto L8;
        return false;
    L8:
        CalculatorResetUserDataMsg r6 = (CalculatorResetUserDataMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.info, r6.info) == false) goto L17;
        if (Internal.equals(this.event_type, r6.event_type) == false) goto L17;
        if (Internal.equals(this.seat, r6.seat) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        CalculatorMsgBase r2 = this.info;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.event_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.seat;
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
        r0.info = this.info;
        r0.event_type = this.event_type.intValue();
        r0.seat = this.seat.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
