package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetSimilarBalanceUsersReq extends AndroidMessage<GetSimilarBalanceUsersReq, Builder> {
    public static final ProtoAdapter<GetSimilarBalanceUsersReq> ADAPTER = null;
    public static final Parcelable.Creator<GetSimilarBalanceUsersReq> CREATOR = null;
    public static final Long DEFAULT_BALANCE_LOWER = null;
    public static final Long DEFAULT_BALANCE_UPPER = null;
    public static final Long DEFAULT_LIMIT = null;
    public static final Boolean DEFAULT_RANDOM_WHEN_EMPTY = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long balance_lower;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long balance_upper;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseReq#ADAPTER", tag = 1)
    public final BaseReq base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean random_when_empty;

    public static final class Builder extends Message.Builder<GetSimilarBalanceUsersReq, Builder> {
        public long balance_lower;
        public long balance_upper;
        public BaseReq base;
        public long limit;
        public boolean random_when_empty;

        public Builder() {
        }

        public Builder balance_lower(Long r3) {
            this.balance_lower = r3.longValue();
            return this;
        }

        public Builder balance_upper(Long r3) {
            this.balance_upper = r3.longValue();
            return this;
        }

        public Builder base(BaseReq r1) {
            this.base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetSimilarBalanceUsersReq build() {
            return new GetSimilarBalanceUsersReq(this.base, Long.valueOf(this.balance_lower), Long.valueOf(this.balance_upper), Boolean.valueOf(this.random_when_empty), Long.valueOf(this.limit), super.buildUnknownFields());
        }

        public Builder limit(Long r3) {
            this.limit = r3.longValue();
            return this;
        }

        public Builder random_when_empty(Boolean r1) {
            this.random_when_empty = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetSimilarBalanceUsersReq> r0 = ProtoAdapter.newMessageAdapter(GetSimilarBalanceUsersReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_BALANCE_LOWER = 0L;
        DEFAULT_BALANCE_UPPER = 0L;
        DEFAULT_RANDOM_WHEN_EMPTY = Boolean.FALSE;
        DEFAULT_LIMIT = 0L;
    }

    public GetSimilarBalanceUsersReq(BaseReq r8, Long r9, Long r10, Boolean r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetSimilarBalanceUsersReq(BaseReq r2, Long r3, Long r4, Boolean r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.base = r2;
        this.balance_lower = r3;
        this.balance_upper = r4;
        this.random_when_empty = r5;
        this.limit = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetSimilarBalanceUsersReq) == true) goto L8;
        return false;
    L8:
        GetSimilarBalanceUsersReq r6 = (GetSimilarBalanceUsersReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L21;
        if (Internal.equals(this.balance_lower, r6.balance_lower) == false) goto L21;
        if (Internal.equals(this.balance_upper, r6.balance_upper) == false) goto L21;
        if (Internal.equals(this.random_when_empty, r6.random_when_empty) == false) goto L21;
        if (Internal.equals(this.limit, r6.limit) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        BaseReq r2 = this.base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.balance_lower;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.balance_upper;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.random_when_empty;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.limit;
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
        r0.base = this.base;
        r0.balance_lower = this.balance_lower.longValue();
        r0.balance_upper = this.balance_upper.longValue();
        r0.random_when_empty = this.random_when_empty.booleanValue();
        r0.limit = this.limit.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
