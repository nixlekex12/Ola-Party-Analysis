package net.ihago.channel.srv.teamBattle;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetUserRankScoreYesterdayReq extends AndroidMessage<GetUserRankScoreYesterdayReq, Builder> {
    public static final ProtoAdapter<GetUserRankScoreYesterdayReq> ADAPTER = null;
    public static final Parcelable.Creator<GetUserRankScoreYesterdayReq> CREATOR = null;
    public static final String DEFAULT_DAYSTR = "";
    public static final RankType DEFAULT_RANKTYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _rankType_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String dayStr;

    @WireField(adapter = "net.ihago.channel.srv.teamBattle.RankType#ADAPTER", tag = 2)
    public final RankType rankType;

    public static final class Builder extends Message.Builder<GetUserRankScoreYesterdayReq, Builder> {
        private int _rankType_value;
        public String dayStr;
        public RankType rankType;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._rankType_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserRankScoreYesterdayReq build() {
            return new GetUserRankScoreYesterdayReq(this.dayStr, this.rankType, this._rankType_value, super.buildUnknownFields());
        }

        public Builder dayStr(String r1) {
            this.dayStr = r1;
            return this;
        }

        public Builder rankType(RankType r2) {
            this.rankType = r2;
            if (r2 == RankType.UNRECOGNIZED) goto L5;
            this._rankType_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserRankScoreYesterdayReq> r0 = ProtoAdapter.newMessageAdapter(GetUserRankScoreYesterdayReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RANKTYPE = RankType.Rankchallenge;
    }

    public GetUserRankScoreYesterdayReq(String r2, RankType r3, int r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetUserRankScoreYesterdayReq(String r2, RankType r3, int r4, ByteString r5) {
        super(ADAPTER, r5);
        DEFAULT_RANKTYPE.getValue();
        this.dayStr = r2;
        this.rankType = r3;
        this._rankType_value = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserRankScoreYesterdayReq) == true) goto L8;
        return false;
    L8:
        GetUserRankScoreYesterdayReq r6 = (GetUserRankScoreYesterdayReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.dayStr, r6.dayStr) == false) goto L17;
        if (Internal.equals(this.rankType, r6.rankType) == false) goto L17;
        if (Internal.equals(Integer.valueOf(this._rankType_value), Integer.valueOf(r6._rankType_value)) == false) goto L17;
        return true;
    }

    public final int getRankTypeValue() {
        return this._rankType_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.dayStr;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        RankType r6 = this.rankType;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this._rankType_value;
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
        r0.dayStr = this.dayStr;
        r0.rankType = this.rankType;
        Builder.access$002(r0, this._rankType_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
