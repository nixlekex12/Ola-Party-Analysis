package net.ihago.room.api.calculator;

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
public final class GetCharmContributorsRankRes extends AndroidMessage<GetCharmContributorsRankRes, Builder> {
    public static final ProtoAdapter<GetCharmContributorsRankRes> ADAPTER = null;
    public static final Parcelable.Creator<GetCharmContributorsRankRes> CREATOR = null;
    public static final Long DEFAULT_CHARM_VALUE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long charm_value;

    @WireField(adapter = "net.ihago.room.api.calculator.ContributorsRank#ADAPTER", label = WireField.Label.REPEATED, tag = 13)
    public final List<ContributorsRank> ranks;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetCharmContributorsRankRes, Builder> {
        public long charm_value;
        public List<ContributorsRank> ranks;
        public Result result;

        public Builder() {
            this.ranks = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetCharmContributorsRankRes build() {
            return new GetCharmContributorsRankRes(this.result, Long.valueOf(this.charm_value), this.ranks, super.buildUnknownFields());
        }

        public Builder charm_value(Long r3) {
            this.charm_value = r3.longValue();
            return this;
        }

        public Builder ranks(List<ContributorsRank> r1) {
            Internal.checkElementsNotNull(r1);
            this.ranks = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetCharmContributorsRankRes> r0 = ProtoAdapter.newMessageAdapter(GetCharmContributorsRankRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CHARM_VALUE = 0L;
    }

    public GetCharmContributorsRankRes(Result r2, Long r3, List<ContributorsRank> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetCharmContributorsRankRes(Result r2, Long r3, List<ContributorsRank> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.charm_value = r3;
        this.ranks = Internal.immutableCopyOf("ranks", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetCharmContributorsRankRes) == true) goto L8;
        return false;
    L8:
        GetCharmContributorsRankRes r6 = (GetCharmContributorsRankRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.charm_value, r6.charm_value) == false) goto L17;
        if (this.ranks.equals(r6.ranks) == false) goto L17;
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
        int r5 = (r1 + r4) * 37;
        Long r6 = this.charm_value;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.ranks.hashCode();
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
        r0.charm_value = this.charm_value.longValue();
        r0.ranks = Internal.copyOf(this.ranks);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
