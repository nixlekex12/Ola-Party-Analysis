package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetFamilyMonthRanksReq extends AndroidMessage<GetFamilyMonthRanksReq, Builder> {
    public static final ProtoAdapter<GetFamilyMonthRanksReq> ADAPTER = null;
    public static final Parcelable.Creator<GetFamilyMonthRanksReq> CREATOR = null;
    public static final Integer DEFAULT_LAST_RANK = null;
    public static final String DEFAULT_MONTH = "";
    public static final Long DEFAULT_SEQUENCE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer last_rank;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String month;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long sequence;

    public static final class Builder extends Message.Builder<GetFamilyMonthRanksReq, Builder> {
        public int last_rank;
        public String month;
        public long sequence;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetFamilyMonthRanksReq build() {
            return new GetFamilyMonthRanksReq(Long.valueOf(this.sequence), Integer.valueOf(this.last_rank), this.month, super.buildUnknownFields());
        }

        public Builder last_rank(Integer r1) {
            this.last_rank = r1.intValue();
            return this;
        }

        public Builder month(String r1) {
            this.month = r1;
            return this;
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetFamilyMonthRanksReq> r0 = ProtoAdapter.newMessageAdapter(GetFamilyMonthRanksReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
        DEFAULT_LAST_RANK = 0;
    }

    public GetFamilyMonthRanksReq(Long r2, Integer r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetFamilyMonthRanksReq(Long r2, Integer r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.sequence = r2;
        this.last_rank = r3;
        this.month = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetFamilyMonthRanksReq) == true) goto L8;
        return false;
    L8:
        GetFamilyMonthRanksReq r6 = (GetFamilyMonthRanksReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L17;
        if (Internal.equals(this.last_rank, r6.last_rank) == false) goto L17;
        if (Internal.equals(this.month, r6.month) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.sequence;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.last_rank;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.month;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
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
        r0.last_rank = this.last_rank.intValue();
        r0.month = this.month;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
