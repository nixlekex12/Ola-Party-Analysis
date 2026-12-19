package net.ihago.room.api.calculator;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ResetRoomCalculatorReq extends AndroidMessage<ResetRoomCalculatorReq, Builder> {
    public static final ProtoAdapter<ResetRoomCalculatorReq> ADAPTER = null;
    public static final Parcelable.Creator<ResetRoomCalculatorReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<ResetRoomCalculatorReq, Builder> {
        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ResetRoomCalculatorReq build() {
            return new ResetRoomCalculatorReq(super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<ResetRoomCalculatorReq> r0 = ProtoAdapter.newMessageAdapter(ResetRoomCalculatorReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ResetRoomCalculatorReq() {
        this(ByteString.EMPTY);
    }

    public ResetRoomCalculatorReq(ByteString r2) {
        super(ADAPTER, r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof ResetRoomCalculatorReq) == true) goto L10;
        return false;
    L10:
        return unknownFields().equals(((ResetRoomCalculatorReq) r2).unknownFields());
    }

    public int hashCode() {
        return unknownFields().hashCode();
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
