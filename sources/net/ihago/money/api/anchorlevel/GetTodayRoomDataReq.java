package net.ihago.money.api.anchorlevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetTodayRoomDataReq extends AndroidMessage<GetTodayRoomDataReq, Builder> {
    public static final ProtoAdapter<GetTodayRoomDataReq> ADAPTER = null;
    public static final Parcelable.Creator<GetTodayRoomDataReq> CREATOR = null;
    public static final Long DEFAULT_SEQUENCE = null;
    public static final StatType DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long sequence;

    @WireField(adapter = "net.ihago.money.api.anchorlevel.StatType#ADAPTER", tag = 2)
    public final StatType type;

    public static final class Builder extends Message.Builder<GetTodayRoomDataReq, Builder> {
        private int _type_value;
        public long sequence;
        public StatType type;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTodayRoomDataReq build() {
            return new GetTodayRoomDataReq(Long.valueOf(this.sequence), this.type, this._type_value, super.buildUnknownFields());
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }

        public Builder type(StatType r2) {
            this.type = r2;
            if (r2 == StatType.UNRECOGNIZED) goto L5;
            this._type_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<GetTodayRoomDataReq> r0 = ProtoAdapter.newMessageAdapter(GetTodayRoomDataReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
        DEFAULT_TYPE = StatType.StatTypeNone;
    }

    public GetTodayRoomDataReq(Long r2, StatType r3, int r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetTodayRoomDataReq(Long r2, StatType r3, int r4, ByteString r5) {
        super(ADAPTER, r5);
        DEFAULT_TYPE.getValue();
        this.sequence = r2;
        this.type = r3;
        this._type_value = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTodayRoomDataReq) == true) goto L8;
        return false;
    L8:
        GetTodayRoomDataReq r6 = (GetTodayRoomDataReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L17;
        if (Internal.equals(this.type, r6.type) == false) goto L17;
        if (Internal.equals(Integer.valueOf(this._type_value), Integer.valueOf(r6._type_value)) == false) goto L17;
        return true;
    }

    public final int getTypeValue() {
        return this._type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.sequence;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        StatType r6 = this.type;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this._type_value;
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
        r0.sequence = this.sequence.longValue();
        r0.type = this.type;
        Builder.access$002(r0, this._type_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
