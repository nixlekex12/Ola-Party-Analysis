package net.ihago.ymicro.srv.uaasadmin;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class WorkOrder extends AndroidMessage<WorkOrder, Builder> {
    public static final ProtoAdapter<WorkOrder> ADAPTER = null;
    public static final Parcelable.Creator<WorkOrder> CREATOR = null;
    public static final Long DEFAULT_CREATE_TIMESTAMP = null;
    public static final String DEFAULT_ORDER_NO = "";
    public static final ClaimType DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _type_value;

    @WireField(adapter = "net.ihago.ymicro.srv.uaasadmin.AccountBindInfo#ADAPTER", tag = 3)
    public final AccountBindInfo bind_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long create_timestamp;

    @WireField(adapter = "net.ihago.ymicro.srv.uaasadmin.Customer#ADAPTER", tag = 2)
    public final Customer customer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String order_no;

    @WireField(adapter = "net.ihago.ymicro.srv.uaasadmin.ClaimType#ADAPTER", tag = 4)
    public final ClaimType type;

    public static final class Builder extends Message.Builder<WorkOrder, Builder> {
        private int _type_value;
        public AccountBindInfo bind_info;
        public long create_timestamp;
        public Customer customer;
        public String order_no;
        public ClaimType type;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._type_value = r1;
            return r1;
        }

        public Builder bind_info(AccountBindInfo r1) {
            this.bind_info = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public WorkOrder build() {
            return new WorkOrder(this.order_no, this.customer, this.bind_info, this.type, this._type_value, Long.valueOf(this.create_timestamp), super.buildUnknownFields());
        }

        public Builder create_timestamp(Long r3) {
            this.create_timestamp = r3.longValue();
            return this;
        }

        public Builder customer(Customer r1) {
            this.customer = r1;
            return this;
        }

        public Builder order_no(String r1) {
            this.order_no = r1;
            return this;
        }

        public Builder type(ClaimType r2) {
            this.type = r2;
            if (r2 == ClaimType.UNRECOGNIZED) goto L5;
            this._type_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<WorkOrder> r0 = ProtoAdapter.newMessageAdapter(WorkOrder.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = ClaimType.kCTDefault;
        DEFAULT_CREATE_TIMESTAMP = 0L;
    }

    public WorkOrder(String r9, Customer r10, AccountBindInfo r11, ClaimType r12, int r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public WorkOrder(String r2, Customer r3, AccountBindInfo r4, ClaimType r5, int r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        DEFAULT_TYPE.getValue();
        this.order_no = r2;
        this.customer = r3;
        this.bind_info = r4;
        this.type = r5;
        this._type_value = r6;
        this.create_timestamp = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof WorkOrder) == true) goto L8;
        return false;
    L8:
        WorkOrder r6 = (WorkOrder) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.order_no, r6.order_no) == false) goto L23;
        if (Internal.equals(this.customer, r6.customer) == false) goto L23;
        if (Internal.equals(this.bind_info, r6.bind_info) == false) goto L23;
        if (Internal.equals(this.type, r6.type) == false) goto L23;
        if (Internal.equals(Integer.valueOf(this._type_value), Integer.valueOf(r6._type_value)) == false) goto L23;
        if (Internal.equals(this.create_timestamp, r6.create_timestamp) == false) goto L23;
        return true;
    }

    public final int getTypeValue() {
        return this._type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.order_no;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Customer r6 = this.customer;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        AccountBindInfo r9 = this.bind_info;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        ClaimType r12 = this.type;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this._type_value) * 37;
        Long r15 = this.create_timestamp;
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
        r0.order_no = this.order_no;
        r0.customer = this.customer;
        r0.bind_info = this.bind_info;
        r0.type = this.type;
        Builder.access$002(r0, this._type_value);
        r0.create_timestamp = this.create_timestamp.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
