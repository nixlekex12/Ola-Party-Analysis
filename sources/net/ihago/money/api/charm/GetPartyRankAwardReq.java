package net.ihago.money.api.charm;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetPartyRankAwardReq extends AndroidMessage<GetPartyRankAwardReq, Builder> {
    public static final ProtoAdapter<GetPartyRankAwardReq> ADAPTER = null;
    public static final Parcelable.Creator<GetPartyRankAwardReq> CREATOR = null;
    public static final Integer DEFAULT_DATE_TYPE = null;
    public static final Integer DEFAULT_PARTY_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer date_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer party_type;

    public static final class Builder extends Message.Builder<GetPartyRankAwardReq, Builder> {
        public int date_type;
        public int party_type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPartyRankAwardReq build() {
            return new GetPartyRankAwardReq(Integer.valueOf(this.party_type), Integer.valueOf(this.date_type), super.buildUnknownFields());
        }

        public Builder date_type(Integer r1) {
            this.date_type = r1.intValue();
            return this;
        }

        public Builder party_type(Integer r1) {
            this.party_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetPartyRankAwardReq> r0 = ProtoAdapter.newMessageAdapter(GetPartyRankAwardReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PARTY_TYPE = 0;
        DEFAULT_DATE_TYPE = 0;
    }

    public GetPartyRankAwardReq(Integer r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetPartyRankAwardReq(Integer r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.party_type = r2;
        this.date_type = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPartyRankAwardReq) == true) goto L8;
        return false;
    L8:
        GetPartyRankAwardReq r6 = (GetPartyRankAwardReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.party_type, r6.party_type) == false) goto L15;
        if (Internal.equals(this.date_type, r6.date_type) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.party_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.date_type;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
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
        r0.party_type = this.party_type.intValue();
        r0.date_type = this.date_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
