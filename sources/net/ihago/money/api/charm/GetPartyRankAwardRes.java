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
public final class GetPartyRankAwardRes extends AndroidMessage<GetPartyRankAwardRes, Builder> {
    public static final ProtoAdapter<GetPartyRankAwardRes> ADAPTER = null;
    public static final Parcelable.Creator<GetPartyRankAwardRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.charm.RankAwardItem#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<RankAwardItem> rank_awards;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetPartyRankAwardRes, Builder> {
        public List<RankAwardItem> rank_awards;
        public Result result;

        public Builder() {
            this.rank_awards = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPartyRankAwardRes build() {
            return new GetPartyRankAwardRes(this.result, this.rank_awards, super.buildUnknownFields());
        }

        public Builder rank_awards(List<RankAwardItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.rank_awards = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetPartyRankAwardRes> r0 = ProtoAdapter.newMessageAdapter(GetPartyRankAwardRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetPartyRankAwardRes(Result r2, List<RankAwardItem> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetPartyRankAwardRes(Result r2, List<RankAwardItem> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.rank_awards = Internal.immutableCopyOf("rank_awards", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPartyRankAwardRes) == true) goto L8;
        return false;
    L8:
        GetPartyRankAwardRes r6 = (GetPartyRankAwardRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (this.rank_awards.equals(r6.rank_awards) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.rank_awards.hashCode();
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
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
        r0.rank_awards = Internal.copyOf(this.rank_awards);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
