package net.ihago.money.api.anchorlevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetShowRankLocalRegionReq extends AndroidMessage<GetShowRankLocalRegionReq, Builder> {
    public static final ProtoAdapter<GetShowRankLocalRegionReq> ADAPTER = null;
    public static final Parcelable.Creator<GetShowRankLocalRegionReq> CREATOR = null;
    public static final Long DEFAULT_AFTER = null;
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_CURSOR = "";
    public static final Integer DEFAULT_LIMIT = null;
    public static final Integer DEFAULT_RANK_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long after;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer rank_type;

    public static final class Builder extends Message.Builder<GetShowRankLocalRegionReq, Builder> {
        public long after;
        public String cid;
        public String cursor;
        public int limit;
        public int rank_type;

        public Builder() {
        }

        public Builder after(Long r3) {
            this.after = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetShowRankLocalRegionReq build() {
            return new GetShowRankLocalRegionReq(this.cid, Integer.valueOf(this.rank_type), this.cursor, Integer.valueOf(this.limit), Long.valueOf(this.after), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder cursor(String r1) {
            this.cursor = r1;
            return this;
        }

        public Builder limit(Integer r1) {
            this.limit = r1.intValue();
            return this;
        }

        public Builder rank_type(Integer r1) {
            this.rank_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetShowRankLocalRegionReq> r0 = ProtoAdapter.newMessageAdapter(GetShowRankLocalRegionReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RANK_TYPE = 0;
        DEFAULT_LIMIT = 0;
        DEFAULT_AFTER = 0L;
    }

    public GetShowRankLocalRegionReq(String r8, Integer r9, String r10, Integer r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetShowRankLocalRegionReq(String r2, Integer r3, String r4, Integer r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.cid = r2;
        this.rank_type = r3;
        this.cursor = r4;
        this.limit = r5;
        this.after = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetShowRankLocalRegionReq) == true) goto L8;
        return false;
    L8:
        GetShowRankLocalRegionReq r6 = (GetShowRankLocalRegionReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L21;
        if (Internal.equals(this.rank_type, r6.rank_type) == false) goto L21;
        if (Internal.equals(this.cursor, r6.cursor) == false) goto L21;
        if (Internal.equals(this.limit, r6.limit) == false) goto L21;
        if (Internal.equals(this.after, r6.after) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.rank_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.cursor;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.limit;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.after;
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
        r0.cid = this.cid;
        r0.rank_type = this.rank_type.intValue();
        r0.cursor = this.cursor;
        r0.limit = this.limit.intValue();
        r0.after = this.after.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
