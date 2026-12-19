package net.ihago.money.api.charm;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetPartyRankReq extends AndroidMessage<GetPartyRankReq, Builder> {
    public static final ProtoAdapter<GetPartyRankReq> ADAPTER = null;
    public static final Parcelable.Creator<GetPartyRankReq> CREATOR = null;
    public static final Integer DEFAULT_DATE_TYPE = null;
    public static final Long DEFAULT_LIMIT = null;
    public static final Long DEFAULT_OFFSET = null;
    public static final Integer DEFAULT_PARTY_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer date_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long offset;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer party_type;

    public static final class Builder extends Message.Builder<GetPartyRankReq, Builder> {
        public int date_type;
        public long limit;
        public long offset;
        public int party_type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPartyRankReq build() {
            return new GetPartyRankReq(Integer.valueOf(this.party_type), Integer.valueOf(this.date_type), Long.valueOf(this.offset), Long.valueOf(this.limit), super.buildUnknownFields());
        }

        public Builder date_type(Integer r1) {
            this.date_type = r1.intValue();
            return this;
        }

        public Builder limit(Long r3) {
            this.limit = r3.longValue();
            return this;
        }

        public Builder offset(Long r3) {
            this.offset = r3.longValue();
            return this;
        }

        public Builder party_type(Integer r1) {
            this.party_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetPartyRankReq> r0 = ProtoAdapter.newMessageAdapter(GetPartyRankReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PARTY_TYPE = 0;
        DEFAULT_DATE_TYPE = 0;
        DEFAULT_OFFSET = 0L;
        DEFAULT_LIMIT = 0L;
    }

    public GetPartyRankReq(Integer r7, Integer r8, Long r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetPartyRankReq(Integer r2, Integer r3, Long r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.party_type = r2;
        this.date_type = r3;
        this.offset = r4;
        this.limit = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPartyRankReq) == true) goto L8;
        return false;
    L8:
        GetPartyRankReq r6 = (GetPartyRankReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.party_type, r6.party_type) == false) goto L19;
        if (Internal.equals(this.date_type, r6.date_type) == false) goto L19;
        if (Internal.equals(this.offset, r6.offset) == false) goto L19;
        if (Internal.equals(this.limit, r6.limit) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.party_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.date_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.offset;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.limit;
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
        r0.party_type = this.party_type.intValue();
        r0.date_type = this.date_type.intValue();
        r0.offset = this.offset.longValue();
        r0.limit = this.limit.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
