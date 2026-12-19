package net.ihago.money.api.familyparty;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FamilyPartyMsg extends AndroidMessage<FamilyPartyMsg, Builder> {
    public static final ProtoAdapter<FamilyPartyMsg> ADAPTER = null;
    public static final Parcelable.Creator<FamilyPartyMsg> CREATOR = null;
    public static final Long DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.money.api.familyparty.PartyBegin#ADAPTER", tag = 12)
    public final PartyBegin party_begin;

    @WireField(adapter = "net.ihago.money.api.familyparty.PartyCancel#ADAPTER", tag = 11)
    public final PartyCancel party_cancel;

    @WireField(adapter = "net.ihago.money.api.familyparty.PartyCreate#ADAPTER", tag = 10)
    public final PartyCreate party_create;

    @WireField(adapter = "net.ihago.money.api.familyparty.PartyEnd#ADAPTER", tag = 13)
    public final PartyEnd party_end;

    @WireField(adapter = "net.ihago.money.api.familyparty.PartyPrepare#ADAPTER", tag = 14)
    public final PartyPrepare party_prepare;

    @WireField(adapter = "net.ihago.money.api.familyparty.RebateLvChange#ADAPTER", tag = 15)
    public final RebateLvChange rebate_lv_change;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long uri;

    public static final class Builder extends Message.Builder<FamilyPartyMsg, Builder> {
        public Header header;
        public PartyBegin party_begin;
        public PartyCancel party_cancel;
        public PartyCreate party_create;
        public PartyEnd party_end;
        public PartyPrepare party_prepare;
        public RebateLvChange rebate_lv_change;
        public long uri;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FamilyPartyMsg build() {
            return new FamilyPartyMsg(this.header, Long.valueOf(this.uri), this.party_create, this.party_cancel, this.party_begin, this.party_end, this.party_prepare, this.rebate_lv_change, super.buildUnknownFields());
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder party_begin(PartyBegin r1) {
            this.party_begin = r1;
            return this;
        }

        public Builder party_cancel(PartyCancel r1) {
            this.party_cancel = r1;
            return this;
        }

        public Builder party_create(PartyCreate r1) {
            this.party_create = r1;
            return this;
        }

        public Builder party_end(PartyEnd r1) {
            this.party_end = r1;
            return this;
        }

        public Builder party_prepare(PartyPrepare r1) {
            this.party_prepare = r1;
            return this;
        }

        public Builder rebate_lv_change(RebateLvChange r1) {
            this.rebate_lv_change = r1;
            return this;
        }

        public Builder uri(Long r3) {
            this.uri = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<FamilyPartyMsg> r0 = ProtoAdapter.newMessageAdapter(FamilyPartyMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = 0L;
    }

    public FamilyPartyMsg(Header r11, Long r12, PartyCreate r13, PartyCancel r14, PartyBegin r15, PartyEnd r16, PartyPrepare r17, RebateLvChange r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public FamilyPartyMsg(Header r2, Long r3, PartyCreate r4, PartyCancel r5, PartyBegin r6, PartyEnd r7, PartyPrepare r8, RebateLvChange r9, ByteString r10) {
        super(ADAPTER, r10);
        this.header = r2;
        this.uri = r3;
        this.party_create = r4;
        this.party_cancel = r5;
        this.party_begin = r6;
        this.party_end = r7;
        this.party_prepare = r8;
        this.rebate_lv_change = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FamilyPartyMsg) == true) goto L8;
        return false;
    L8:
        FamilyPartyMsg r6 = (FamilyPartyMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L27;
        if (Internal.equals(this.uri, r6.uri) == false) goto L27;
        if (Internal.equals(this.party_create, r6.party_create) == false) goto L27;
        if (Internal.equals(this.party_cancel, r6.party_cancel) == false) goto L27;
        if (Internal.equals(this.party_begin, r6.party_begin) == false) goto L27;
        if (Internal.equals(this.party_end, r6.party_end) == false) goto L27;
        if (Internal.equals(this.party_prepare, r6.party_prepare) == false) goto L27;
        if (Internal.equals(this.rebate_lv_change, r6.rebate_lv_change) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        PartyCreate r9 = this.party_create;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        PartyCancel r12 = this.party_cancel;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        PartyBegin r15 = this.party_begin;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        PartyEnd r18 = this.party_end;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        PartyPrepare r21 = this.party_prepare;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        RebateLvChange r24 = this.rebate_lv_change;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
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
    L37:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.header = this.header;
        r0.uri = this.uri.longValue();
        r0.party_create = this.party_create;
        r0.party_cancel = this.party_cancel;
        r0.party_begin = this.party_begin;
        r0.party_end = this.party_end;
        r0.party_prepare = this.party_prepare;
        r0.rebate_lv_change = this.rebate_lv_change;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
