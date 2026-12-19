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
public final class GetPartyRankRes extends AndroidMessage<GetPartyRankRes, Builder> {
    public static final ProtoAdapter<GetPartyRankRes> ADAPTER = null;
    public static final Parcelable.Creator<GetPartyRankRes> CREATOR = null;
    public static final Long DEFAULT_CLEAR_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long clear_time;

    @WireField(adapter = "net.ihago.money.api.charm.RankItem#ADAPTER", tag = 12)
    public final RankItem my_rank;

    @WireField(adapter = "net.ihago.money.api.charm.RankItem#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<RankItem> ranks;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetPartyRankRes, Builder> {
        public long clear_time;
        public RankItem my_rank;
        public List<RankItem> ranks;
        public Result result;

        public Builder() {
            this.ranks = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPartyRankRes build() {
            return new GetPartyRankRes(this.result, this.ranks, this.my_rank, Long.valueOf(this.clear_time), super.buildUnknownFields());
        }

        public Builder clear_time(Long r3) {
            this.clear_time = r3.longValue();
            return this;
        }

        public Builder my_rank(RankItem r1) {
            this.my_rank = r1;
            return this;
        }

        public Builder ranks(List<RankItem> r1) {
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
        ProtoAdapter<GetPartyRankRes> r0 = ProtoAdapter.newMessageAdapter(GetPartyRankRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CLEAR_TIME = 0L;
    }

    public GetPartyRankRes(Result r7, List<RankItem> r8, RankItem r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetPartyRankRes(Result r2, List<RankItem> r3, RankItem r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.ranks = Internal.immutableCopyOf("ranks", r3);
        this.my_rank = r4;
        this.clear_time = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPartyRankRes) == true) goto L8;
        return false;
    L8:
        GetPartyRankRes r6 = (GetPartyRankRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (this.ranks.equals(r6.ranks) == false) goto L19;
        if (Internal.equals(this.my_rank, r6.my_rank) == false) goto L19;
        if (Internal.equals(this.clear_time, r6.clear_time) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.ranks.hashCode()) * 37;
        RankItem r6 = this.my_rank;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.clear_time;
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
        r0.result = this.result;
        r0.ranks = Internal.copyOf(this.ranks);
        r0.my_rank = this.my_rank;
        r0.clear_time = this.clear_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
