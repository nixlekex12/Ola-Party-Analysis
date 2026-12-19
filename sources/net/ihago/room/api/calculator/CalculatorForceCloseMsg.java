package net.ihago.room.api.calculator;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CalculatorForceCloseMsg extends AndroidMessage<CalculatorForceCloseMsg, Builder> {
    public static final ProtoAdapter<CalculatorForceCloseMsg> ADAPTER = null;
    public static final Parcelable.Creator<CalculatorForceCloseMsg> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.api.calculator.CalculatorMsgBase#ADAPTER", tag = 1)
    public final CalculatorMsgBase info;

    public static final class Builder extends Message.Builder<CalculatorForceCloseMsg, Builder> {
        public CalculatorMsgBase info;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CalculatorForceCloseMsg build() {
            return new CalculatorForceCloseMsg(this.info, super.buildUnknownFields());
        }

        public Builder info(CalculatorMsgBase r1) {
            this.info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CalculatorForceCloseMsg> r0 = ProtoAdapter.newMessageAdapter(CalculatorForceCloseMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public CalculatorForceCloseMsg(CalculatorMsgBase r2) {
        this(r2, ByteString.EMPTY);
    }

    public CalculatorForceCloseMsg(CalculatorMsgBase r2, ByteString r3) {
        super(ADAPTER, r3);
        this.info = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CalculatorForceCloseMsg) == true) goto L8;
        return false;
    L8:
        CalculatorForceCloseMsg r6 = (CalculatorForceCloseMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.info, r6.info) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        CalculatorMsgBase r2 = this.info;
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
        r0.info = this.info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
