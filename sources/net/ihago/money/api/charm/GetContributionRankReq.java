package net.ihago.money.api.charm;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetContributionRankReq extends AndroidMessage<GetContributionRankReq, Builder> {
    public static final ProtoAdapter<GetContributionRankReq> ADAPTER = null;
    public static final Parcelable.Creator<GetContributionRankReq> CREATOR = null;
    public static final Long DEFAULT_LIMIT = null;
    public static final Long DEFAULT_OFFSET = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long offset;

    public static final class Builder extends Message.Builder<GetContributionRankReq, Builder> {
        public long limit;
        public long offset;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetContributionRankReq build() {
            return new GetContributionRankReq(Long.valueOf(this.offset), Long.valueOf(this.limit), super.buildUnknownFields());
        }

        public Builder limit(Long r3) {
            this.limit = r3.longValue();
            return this;
        }

        public Builder offset(Long r3) {
            this.offset = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetContributionRankReq> r0 = ProtoAdapter.newMessageAdapter(GetContributionRankReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OFFSET = 0L;
        DEFAULT_LIMIT = 0L;
    }

    public GetContributionRankReq(Long r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetContributionRankReq(Long r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.offset = r2;
        this.limit = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetContributionRankReq) == true) goto L8;
        return false;
    L8:
        GetContributionRankReq r6 = (GetContributionRankReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.offset, r6.offset) == false) goto L15;
        if (Internal.equals(this.limit, r6.limit) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.offset;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.limit;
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
        r0.offset = this.offset.longValue();
        r0.limit = this.limit.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
