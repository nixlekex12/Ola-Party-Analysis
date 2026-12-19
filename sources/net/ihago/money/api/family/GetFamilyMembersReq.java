package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetFamilyMembersReq extends AndroidMessage<GetFamilyMembersReq, Builder> {
    public static final ProtoAdapter<GetFamilyMembersReq> ADAPTER = null;
    public static final Parcelable.Creator<GetFamilyMembersReq> CREATOR = null;
    public static final String DEFAULT_FID = "";
    public static final Integer DEFAULT_LAST_RANK = null;
    public static final OrderSource DEFAULT_ORDER_SOURCE = null;
    public static final OrderType DEFAULT_ORDER_TYPE = null;
    public static final Long DEFAULT_SEQUENCE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _order_source_value;
    private int _order_type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String fid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer last_rank;

    @WireField(adapter = "net.ihago.money.api.family.OrderSource#ADAPTER", tag = 3)
    public final OrderSource order_source;

    @WireField(adapter = "net.ihago.money.api.family.OrderType#ADAPTER", tag = 4)
    public final OrderType order_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long sequence;

    public static final class Builder extends Message.Builder<GetFamilyMembersReq, Builder> {
        private int _order_source_value;
        private int _order_type_value;
        public String fid;
        public int last_rank;
        public OrderSource order_source;
        public OrderType order_type;
        public long sequence;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._order_source_value = r1;
            return r1;
        }

        static /* synthetic */ int access$102(Builder r0, int r1) {
            r0._order_type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetFamilyMembersReq build() {
            return new GetFamilyMembersReq(Long.valueOf(this.sequence), this.fid, this.order_source, this._order_source_value, this.order_type, this._order_type_value, Integer.valueOf(this.last_rank), super.buildUnknownFields());
        }

        public Builder fid(String r1) {
            this.fid = r1;
            return this;
        }

        public Builder last_rank(Integer r1) {
            this.last_rank = r1.intValue();
            return this;
        }

        public Builder order_source(OrderSource r2) {
            this.order_source = r2;
            if (r2 == OrderSource.UNRECOGNIZED) goto L5;
            this._order_source_value = r2.getValue();
        L5:
            return this;
        }

        public Builder order_type(OrderType r2) {
            this.order_type = r2;
            if (r2 == OrderType.UNRECOGNIZED) goto L5;
            this._order_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetFamilyMembersReq> r0 = ProtoAdapter.newMessageAdapter(GetFamilyMembersReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
        DEFAULT_ORDER_SOURCE = OrderSource.ORDER_SOURCE_SCORE;
        DEFAULT_ORDER_TYPE = OrderType.ORDER_TYPE_DESC;
        DEFAULT_LAST_RANK = 0;
    }

    public GetFamilyMembersReq(Long r10, String r11, OrderSource r12, int r13, OrderType r14, int r15, Integer r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GetFamilyMembersReq(Long r2, String r3, OrderSource r4, int r5, OrderType r6, int r7, Integer r8, ByteString r9) {
        super(ADAPTER, r9);
        this._order_source_value = DEFAULT_ORDER_SOURCE.getValue();
        DEFAULT_ORDER_TYPE.getValue();
        this.sequence = r2;
        this.fid = r3;
        this.order_source = r4;
        this._order_source_value = r5;
        this.order_type = r6;
        this._order_type_value = r7;
        this.last_rank = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetFamilyMembersReq) == true) goto L8;
        return false;
    L8:
        GetFamilyMembersReq r6 = (GetFamilyMembersReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L25;
        if (Internal.equals(this.fid, r6.fid) == false) goto L25;
        if (Internal.equals(this.order_source, r6.order_source) == false) goto L25;
        if (Internal.equals(Integer.valueOf(this._order_source_value), Integer.valueOf(r6._order_source_value)) == false) goto L25;
        if (Internal.equals(this.order_type, r6.order_type) == false) goto L25;
        if (Internal.equals(Integer.valueOf(this._order_type_value), Integer.valueOf(r6._order_type_value)) == false) goto L25;
        if (Internal.equals(this.last_rank, r6.last_rank) == false) goto L25;
        return true;
    }

    public final int getOrder_sourceValue() {
        return this._order_source_value;
    }

    public final int getOrder_typeValue() {
        return this._order_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.sequence;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.fid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        OrderSource r9 = this.order_source;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this._order_source_value) * 37;
        OrderType r12 = this.order_type;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this._order_type_value) * 37;
        Integer r15 = this.last_rank;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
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
        r0.fid = this.fid;
        r0.order_source = this.order_source;
        Builder.access$002(r0, this._order_source_value);
        r0.order_type = this.order_type;
        Builder.access$102(r0, this._order_type_value);
        r0.last_rank = this.last_rank.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
