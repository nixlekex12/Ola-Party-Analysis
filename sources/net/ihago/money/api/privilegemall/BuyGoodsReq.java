package net.ihago.money.api.privilegemall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BuyGoodsReq extends AndroidMessage<BuyGoodsReq, Builder> {
    public static final ProtoAdapter<BuyGoodsReq> ADAPTER = null;
    public static final Parcelable.Creator<BuyGoodsReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Integer DEFAULT_CURRENCY_TYPE = null;
    public static final Integer DEFAULT_GEAR_ID = null;
    public static final String DEFAULT_GOODS_ID = "";
    public static final Long DEFAULT_SEQUENCE = null;
    public static final String DEFAULT_VERSION = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer currency_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer gear_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String goods_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long sequence;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 21)
    public final String version;

    public static final class Builder extends Message.Builder<BuyGoodsReq, Builder> {
        public String cid;
        public int currency_type;
        public int gear_id;
        public String goods_id;
        public long sequence;
        public String version;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BuyGoodsReq build() {
            return new BuyGoodsReq(Long.valueOf(this.sequence), this.goods_id, Integer.valueOf(this.currency_type), this.cid, Integer.valueOf(this.gear_id), this.version, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder currency_type(Integer r1) {
            this.currency_type = r1.intValue();
            return this;
        }

        public Builder gear_id(Integer r1) {
            this.gear_id = r1.intValue();
            return this;
        }

        public Builder goods_id(String r1) {
            this.goods_id = r1;
            return this;
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }

        public Builder version(String r1) {
            this.version = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BuyGoodsReq> r0 = ProtoAdapter.newMessageAdapter(BuyGoodsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
        DEFAULT_CURRENCY_TYPE = 0;
        DEFAULT_GEAR_ID = 0;
    }

    public BuyGoodsReq(Long r9, String r10, Integer r11, String r12, Integer r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public BuyGoodsReq(Long r2, String r3, Integer r4, String r5, Integer r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.sequence = r2;
        this.goods_id = r3;
        this.currency_type = r4;
        this.cid = r5;
        this.gear_id = r6;
        this.version = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BuyGoodsReq) == true) goto L8;
        return false;
    L8:
        BuyGoodsReq r6 = (BuyGoodsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L23;
        if (Internal.equals(this.goods_id, r6.goods_id) == false) goto L23;
        if (Internal.equals(this.currency_type, r6.currency_type) == false) goto L23;
        if (Internal.equals(this.cid, r6.cid) == false) goto L23;
        if (Internal.equals(this.gear_id, r6.gear_id) == false) goto L23;
        if (Internal.equals(this.version, r6.version) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.sequence;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.goods_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.currency_type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.cid;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.gear_id;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.version;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
    L23:
        r16 = 0;
        goto L24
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
    L29:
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
        r0.goods_id = this.goods_id;
        r0.currency_type = this.currency_type.intValue();
        r0.cid = this.cid;
        r0.gear_id = this.gear_id.intValue();
        r0.version = this.version;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
