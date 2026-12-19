package net.ihago.act.api.lowactive;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetGoodRoomsReq extends AndroidMessage<GetGoodRoomsReq, Builder> {
    public static final ProtoAdapter<GetGoodRoomsReq> ADAPTER = null;
    public static final Parcelable.Creator<GetGoodRoomsReq> CREATOR = null;
    public static final Long DEFAULT_LIMIT = null;
    public static final OrderType DEFAULT_ORDERTYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _orderType_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long limit;

    @WireField(adapter = "net.ihago.act.api.lowactive.OrderType#ADAPTER", tag = 2)
    public final OrderType orderType;

    public static final class Builder extends Message.Builder<GetGoodRoomsReq, Builder> {
        private int _orderType_value;
        public long limit;
        public OrderType orderType;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._orderType_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGoodRoomsReq build() {
            return new GetGoodRoomsReq(Long.valueOf(this.limit), this.orderType, this._orderType_value, super.buildUnknownFields());
        }

        public Builder limit(Long r3) {
            this.limit = r3.longValue();
            return this;
        }

        public Builder orderType(OrderType r2) {
            this.orderType = r2;
            if (r2 == OrderType.UNRECOGNIZED) goto L5;
            this._orderType_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<GetGoodRoomsReq> r0 = ProtoAdapter.newMessageAdapter(GetGoodRoomsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LIMIT = 0L;
        DEFAULT_ORDERTYPE = OrderType.TRand;
    }

    public GetGoodRoomsReq(Long r2, OrderType r3, int r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetGoodRoomsReq(Long r2, OrderType r3, int r4, ByteString r5) {
        super(ADAPTER, r5);
        DEFAULT_ORDERTYPE.getValue();
        this.limit = r2;
        this.orderType = r3;
        this._orderType_value = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGoodRoomsReq) == true) goto L8;
        return false;
    L8:
        GetGoodRoomsReq r6 = (GetGoodRoomsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.limit, r6.limit) == false) goto L17;
        if (Internal.equals(this.orderType, r6.orderType) == false) goto L17;
        if (Internal.equals(Integer.valueOf(this._orderType_value), Integer.valueOf(r6._orderType_value)) == false) goto L17;
        return true;
    }

    public final int getOrderTypeValue() {
        return this._orderType_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.limit;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        OrderType r6 = this.orderType;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this._orderType_value;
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
        r0.limit = this.limit.longValue();
        r0.orderType = this.orderType;
        Builder.access$002(r0, this._orderType_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
