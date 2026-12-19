package net.ihago.money.api.charm;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetUserCharmContributionRes extends AndroidMessage<GetUserCharmContributionRes, Builder> {
    public static final ProtoAdapter<GetUserCharmContributionRes> ADAPTER = null;
    public static final Parcelable.Creator<GetUserCharmContributionRes> CREATOR = null;
    public static final Long DEFAULT_CHARM_RANK = null;
    public static final Long DEFAULT_CHARM_VALUE = null;
    public static final Long DEFAULT_CONTRIBUTION = null;
    public static final Long DEFAULT_CONTRIBUTION_RANK = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long charm_rank;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long charm_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long contribution;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long contribution_rank;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetUserCharmContributionRes, Builder> {
        public long charm_rank;
        public long charm_value;
        public long contribution;
        public long contribution_rank;
        public Result result;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserCharmContributionRes build() {
            return new GetUserCharmContributionRes(this.result, Long.valueOf(this.charm_value), Long.valueOf(this.charm_rank), Long.valueOf(this.contribution), Long.valueOf(this.contribution_rank), super.buildUnknownFields());
        }

        public Builder charm_rank(Long r3) {
            this.charm_rank = r3.longValue();
            return this;
        }

        public Builder charm_value(Long r3) {
            this.charm_value = r3.longValue();
            return this;
        }

        public Builder contribution(Long r3) {
            this.contribution = r3.longValue();
            return this;
        }

        public Builder contribution_rank(Long r3) {
            this.contribution_rank = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserCharmContributionRes> r0 = ProtoAdapter.newMessageAdapter(GetUserCharmContributionRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CHARM_VALUE = 0L;
        DEFAULT_CHARM_RANK = 0L;
        DEFAULT_CONTRIBUTION = 0L;
        DEFAULT_CONTRIBUTION_RANK = 0L;
    }

    public GetUserCharmContributionRes(Result r8, Long r9, Long r10, Long r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetUserCharmContributionRes(Result r2, Long r3, Long r4, Long r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.charm_value = r3;
        this.charm_rank = r4;
        this.contribution = r5;
        this.contribution_rank = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserCharmContributionRes) == true) goto L8;
        return false;
    L8:
        GetUserCharmContributionRes r6 = (GetUserCharmContributionRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.charm_value, r6.charm_value) == false) goto L21;
        if (Internal.equals(this.charm_rank, r6.charm_rank) == false) goto L21;
        if (Internal.equals(this.contribution, r6.contribution) == false) goto L21;
        if (Internal.equals(this.contribution_rank, r6.contribution_rank) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.charm_value;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.charm_rank;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.contribution;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.contribution_rank;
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
        r0.result = this.result;
        r0.charm_value = this.charm_value.longValue();
        r0.charm_rank = this.charm_rank.longValue();
        r0.contribution = this.contribution.longValue();
        r0.contribution_rank = this.contribution_rank.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
