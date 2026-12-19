package net.ihago.money.api.charm;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetContributionRankRes extends AndroidMessage<GetContributionRankRes, Builder> {
    public static final ProtoAdapter<GetContributionRankRes> ADAPTER = null;
    public static final Parcelable.Creator<GetContributionRankRes> CREATOR = null;
    public static final Boolean DEFAULT_HAVE_HISTORY_RANK = null;
    public static final Long DEFAULT_SETTLEMENT_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.charm.RankItem#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<RankItem> contribution_ranks;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 14)
    public final Boolean have_history_rank;

    @WireField(adapter = "net.ihago.money.api.charm.RankItem#ADAPTER", tag = 12)
    public final RankItem my_rank;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long settlement_time;

    public static final class Builder extends Message.Builder<GetContributionRankRes, Builder> {
        public List<RankItem> contribution_ranks;
        public boolean have_history_rank;
        public RankItem my_rank;
        public Result result;
        public long settlement_time;

        public Builder() {
            this.contribution_ranks = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetContributionRankRes build() {
            return new GetContributionRankRes(this.result, this.contribution_ranks, this.my_rank, Long.valueOf(this.settlement_time), Boolean.valueOf(this.have_history_rank), super.buildUnknownFields());
        }

        public Builder contribution_ranks(List<RankItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.contribution_ranks = r1;
            return this;
        }

        public Builder have_history_rank(Boolean r1) {
            this.have_history_rank = r1.booleanValue();
            return this;
        }

        public Builder my_rank(RankItem r1) {
            this.my_rank = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder settlement_time(Long r3) {
            this.settlement_time = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetContributionRankRes> r0 = ProtoAdapter.newMessageAdapter(GetContributionRankRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SETTLEMENT_TIME = 0L;
        DEFAULT_HAVE_HISTORY_RANK = Boolean.FALSE;
    }

    public GetContributionRankRes(Result r8, List<RankItem> r9, RankItem r10, Long r11, Boolean r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetContributionRankRes(Result r2, List<RankItem> r3, RankItem r4, Long r5, Boolean r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.contribution_ranks = Internal.immutableCopyOf("contribution_ranks", r3);
        this.my_rank = r4;
        this.settlement_time = r5;
        this.have_history_rank = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetContributionRankRes) == true) goto L8;
        return false;
    L8:
        GetContributionRankRes r6 = (GetContributionRankRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (this.contribution_ranks.equals(r6.contribution_ranks) == false) goto L21;
        if (Internal.equals(this.my_rank, r6.my_rank) == false) goto L21;
        if (Internal.equals(this.settlement_time, r6.settlement_time) == false) goto L21;
        if (Internal.equals(this.have_history_rank, r6.have_history_rank) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.contribution_ranks.hashCode()) * 37;
        RankItem r6 = this.my_rank;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.settlement_time;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.have_history_rank;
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
        r0.result = this.result;
        r0.contribution_ranks = Internal.copyOf(this.contribution_ranks);
        r0.my_rank = this.my_rank;
        r0.settlement_time = this.settlement_time.longValue();
        r0.have_history_rank = this.have_history_rank.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
