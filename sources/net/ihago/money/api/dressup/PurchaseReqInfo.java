package net.ihago.money.api.dressup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PurchaseReqInfo extends AndroidMessage<PurchaseReqInfo, Builder> {
    public static final ProtoAdapter<PurchaseReqInfo> ADAPTER = null;
    public static final Parcelable.Creator<PurchaseReqInfo> CREATOR = null;
    public static final Integer DEFAULT_CATEGORY = null;
    public static final Long DEFAULT_ID = null;
    public static final Long DEFAULT_PRICE_ID = null;
    public static final Long DEFAULT_SEQ_ID = null;
    public static final Long DEFAULT_VER = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer category;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long price_id;

    @WireField(adapter = "net.ihago.money.api.dressup.RenewReq#ADAPTER", tag = 11)
    public final RenewReq renew;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long seq_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long ver;

    public static final class Builder extends Message.Builder<PurchaseReqInfo, Builder> {
        public int category;
        public long id;
        public long price_id;
        public RenewReq renew;
        public long seq_id;
        public long ver;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PurchaseReqInfo build() {
            return new PurchaseReqInfo(Long.valueOf(this.id), Long.valueOf(this.ver), Long.valueOf(this.seq_id), Long.valueOf(this.price_id), Integer.valueOf(this.category), this.renew, super.buildUnknownFields());
        }

        public Builder category(Integer r1) {
            this.category = r1.intValue();
            return this;
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder price_id(Long r3) {
            this.price_id = r3.longValue();
            return this;
        }

        public Builder renew(RenewReq r1) {
            this.renew = r1;
            return this;
        }

        public Builder seq_id(Long r3) {
            this.seq_id = r3.longValue();
            return this;
        }

        public Builder ver(Long r3) {
            this.ver = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PurchaseReqInfo> r0 = ProtoAdapter.newMessageAdapter(PurchaseReqInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_VER = 0L;
        DEFAULT_SEQ_ID = 0L;
        DEFAULT_PRICE_ID = 0L;
        DEFAULT_CATEGORY = 0;
    }

    public PurchaseReqInfo(Long r9, Long r10, Long r11, Long r12, Integer r13, RenewReq r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public PurchaseReqInfo(Long r2, Long r3, Long r4, Long r5, Integer r6, RenewReq r7, ByteString r8) {
        super(ADAPTER, r8);
        this.id = r2;
        this.ver = r3;
        this.seq_id = r4;
        this.price_id = r5;
        this.category = r6;
        this.renew = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PurchaseReqInfo) == true) goto L8;
        return false;
    L8:
        PurchaseReqInfo r6 = (PurchaseReqInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L23;
        if (Internal.equals(this.ver, r6.ver) == false) goto L23;
        if (Internal.equals(this.seq_id, r6.seq_id) == false) goto L23;
        if (Internal.equals(this.price_id, r6.price_id) == false) goto L23;
        if (Internal.equals(this.category, r6.category) == false) goto L23;
        if (Internal.equals(this.renew, r6.renew) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.ver;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.seq_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.price_id;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.category;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        RenewReq r18 = this.renew;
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
        r0.id = this.id.longValue();
        r0.ver = this.ver.longValue();
        r0.seq_id = this.seq_id.longValue();
        r0.price_id = this.price_id.longValue();
        r0.category = this.category.intValue();
        r0.renew = this.renew;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
