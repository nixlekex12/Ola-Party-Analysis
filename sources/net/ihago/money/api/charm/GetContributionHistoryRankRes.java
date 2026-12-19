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
public final class GetContributionHistoryRankRes extends AndroidMessage<GetContributionHistoryRankRes, Builder> {
    public static final ProtoAdapter<GetContributionHistoryRankRes> ADAPTER = null;
    public static final Parcelable.Creator<GetContributionHistoryRankRes> CREATOR = null;
    public static final String DEFAULT_DATE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.charm.RankItem#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<RankItem> contribution_ranks;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String date;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetContributionHistoryRankRes, Builder> {
        public List<RankItem> contribution_ranks;
        public String date;
        public Result result;

        public Builder() {
            this.contribution_ranks = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetContributionHistoryRankRes build() {
            return new GetContributionHistoryRankRes(this.result, this.contribution_ranks, this.date, super.buildUnknownFields());
        }

        public Builder contribution_ranks(List<RankItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.contribution_ranks = r1;
            return this;
        }

        public Builder date(String r1) {
            this.date = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetContributionHistoryRankRes> r0 = ProtoAdapter.newMessageAdapter(GetContributionHistoryRankRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetContributionHistoryRankRes(Result r2, List<RankItem> r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetContributionHistoryRankRes(Result r2, List<RankItem> r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.contribution_ranks = Internal.immutableCopyOf("contribution_ranks", r3);
        this.date = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetContributionHistoryRankRes) == true) goto L8;
        return false;
    L8:
        GetContributionHistoryRankRes r6 = (GetContributionHistoryRankRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.contribution_ranks.equals(r6.contribution_ranks) == false) goto L17;
        if (Internal.equals(this.date, r6.date) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.contribution_ranks.hashCode()) * 37;
        String r6 = this.date;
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
        r0.result = this.result;
        r0.contribution_ranks = Internal.copyOf(this.contribution_ranks);
        r0.date = this.date;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
