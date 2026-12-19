package net.ihago.ymicro.srv.gamemall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BuyGameSkinReq extends AndroidMessage<BuyGameSkinReq, Builder> {
    public static final ProtoAdapter<BuyGameSkinReq> ADAPTER = null;
    public static final Parcelable.Creator<BuyGameSkinReq> CREATOR = null;
    public static final Long DEFAULT_COMMODITY_ID = null;
    public static final Integer DEFAULT_COMMODITY_TYPE = null;
    public static final Integer DEFAULT_CURRENCY_TYPE = null;
    public static final String DEFAULT_GID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long commodity_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer commodity_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer currency_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String gid;

    public static final class Builder extends Message.Builder<BuyGameSkinReq, Builder> {
        public long commodity_id;
        public int commodity_type;
        public int currency_type;
        public String gid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BuyGameSkinReq build() {
            return new BuyGameSkinReq(this.gid, Integer.valueOf(this.commodity_type), Long.valueOf(this.commodity_id), Integer.valueOf(this.currency_type), super.buildUnknownFields());
        }

        public Builder commodity_id(Long r3) {
            this.commodity_id = r3.longValue();
            return this;
        }

        public Builder commodity_type(Integer r1) {
            this.commodity_type = r1.intValue();
            return this;
        }

        public Builder currency_type(Integer r1) {
            this.currency_type = r1.intValue();
            return this;
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BuyGameSkinReq> r0 = ProtoAdapter.newMessageAdapter(BuyGameSkinReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_COMMODITY_TYPE = 0;
        DEFAULT_COMMODITY_ID = 0L;
        DEFAULT_CURRENCY_TYPE = 0;
    }

    public BuyGameSkinReq(String r7, Integer r8, Long r9, Integer r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public BuyGameSkinReq(String r2, Integer r3, Long r4, Integer r5, ByteString r6) {
        super(ADAPTER, r6);
        this.gid = r2;
        this.commodity_type = r3;
        this.commodity_id = r4;
        this.currency_type = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BuyGameSkinReq) == true) goto L8;
        return false;
    L8:
        BuyGameSkinReq r6 = (BuyGameSkinReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.gid, r6.gid) == false) goto L19;
        if (Internal.equals(this.commodity_type, r6.commodity_type) == false) goto L19;
        if (Internal.equals(this.commodity_id, r6.commodity_id) == false) goto L19;
        if (Internal.equals(this.currency_type, r6.currency_type) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.gid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.commodity_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.commodity_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.currency_type;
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
        r0.gid = this.gid;
        r0.commodity_type = this.commodity_type.intValue();
        r0.commodity_id = this.commodity_id.longValue();
        r0.currency_type = this.currency_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
