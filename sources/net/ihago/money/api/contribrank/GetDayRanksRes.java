package net.ihago.money.api.contribrank;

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
public final class GetDayRanksRes extends AndroidMessage<GetDayRanksRes, Builder> {
    public static final ProtoAdapter<GetDayRanksRes> ADAPTER = null;
    public static final Parcelable.Creator<GetDayRanksRes> CREATOR = null;
    public static final Long DEFAULT_CONTRIBUTIONS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long contributions;

    @WireField(adapter = "net.ihago.money.api.contribrank.RankInfo#ADAPTER", tag = 12)
    public final RankInfo my_info;

    @WireField(adapter = "net.ihago.money.api.contribrank.RankInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<RankInfo> ranks;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetDayRanksRes, Builder> {
        public long contributions;
        public RankInfo my_info;
        public List<RankInfo> ranks;
        public Result result;

        public Builder() {
            this.ranks = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetDayRanksRes build() {
            return new GetDayRanksRes(this.result, this.ranks, Long.valueOf(this.contributions), this.my_info, super.buildUnknownFields());
        }

        public Builder contributions(Long r3) {
            this.contributions = r3.longValue();
            return this;
        }

        public Builder my_info(RankInfo r1) {
            this.my_info = r1;
            return this;
        }

        public Builder ranks(List<RankInfo> r1) {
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
        ProtoAdapter<GetDayRanksRes> r0 = ProtoAdapter.newMessageAdapter(GetDayRanksRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CONTRIBUTIONS = 0L;
    }

    public GetDayRanksRes(Result r7, List<RankInfo> r8, Long r9, RankInfo r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetDayRanksRes(Result r2, List<RankInfo> r3, Long r4, RankInfo r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.ranks = Internal.immutableCopyOf("ranks", r3);
        this.contributions = r4;
        this.my_info = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetDayRanksRes) == true) goto L8;
        return false;
    L8:
        GetDayRanksRes r6 = (GetDayRanksRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (this.ranks.equals(r6.ranks) == false) goto L19;
        if (Internal.equals(this.contributions, r6.contributions) == false) goto L19;
        if (Internal.equals(this.my_info, r6.my_info) == false) goto L19;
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
        Long r6 = this.contributions;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        RankInfo r9 = this.my_info;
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
        r0.contributions = this.contributions.longValue();
        r0.my_info = this.my_info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
