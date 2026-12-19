package net.ihago.channel.srv.teamBattle;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetUserRankScoreYesterdayRes extends AndroidMessage<GetUserRankScoreYesterdayRes, Builder> {
    public static final ProtoAdapter<GetUserRankScoreYesterdayRes> ADAPTER = null;
    public static final Parcelable.Creator<GetUserRankScoreYesterdayRes> CREATOR = null;
    public static final String DEFAULT_FIRSTAVATAR = "";
    public static final String DEFAULT_FIRSTNICK = "";
    public static final Long DEFAULT_FIRSTUID = null;
    public static final Long DEFAULT_RANK = null;
    public static final Long DEFAULT_SCORE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String firstAvatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String firstNick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long firstUid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long rank;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long score;

    public static final class Builder extends Message.Builder<GetUserRankScoreYesterdayRes, Builder> {
        public String firstAvatar;
        public String firstNick;
        public long firstUid;
        public long rank;
        public Result result;
        public long score;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserRankScoreYesterdayRes build() {
            return new GetUserRankScoreYesterdayRes(this.result, Long.valueOf(this.rank), Long.valueOf(this.score), this.firstAvatar, this.firstNick, Long.valueOf(this.firstUid), super.buildUnknownFields());
        }

        public Builder firstAvatar(String r1) {
            this.firstAvatar = r1;
            return this;
        }

        public Builder firstNick(String r1) {
            this.firstNick = r1;
            return this;
        }

        public Builder firstUid(Long r3) {
            this.firstUid = r3.longValue();
            return this;
        }

        public Builder rank(Long r3) {
            this.rank = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder score(Long r3) {
            this.score = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserRankScoreYesterdayRes> r0 = ProtoAdapter.newMessageAdapter(GetUserRankScoreYesterdayRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RANK = 0L;
        DEFAULT_SCORE = 0L;
        DEFAULT_FIRSTUID = 0L;
    }

    public GetUserRankScoreYesterdayRes(Result r9, Long r10, Long r11, String r12, String r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetUserRankScoreYesterdayRes(Result r2, Long r3, Long r4, String r5, String r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.rank = r3;
        this.score = r4;
        this.firstAvatar = r5;
        this.firstNick = r6;
        this.firstUid = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserRankScoreYesterdayRes) == true) goto L8;
        return false;
    L8:
        GetUserRankScoreYesterdayRes r6 = (GetUserRankScoreYesterdayRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.rank, r6.rank) == false) goto L23;
        if (Internal.equals(this.score, r6.score) == false) goto L23;
        if (Internal.equals(this.firstAvatar, r6.firstAvatar) == false) goto L23;
        if (Internal.equals(this.firstNick, r6.firstNick) == false) goto L23;
        if (Internal.equals(this.firstUid, r6.firstUid) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.rank;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.score;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.firstAvatar;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.firstNick;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.firstUid;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
    L23:
        r16 = 0;
        goto L24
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
    L29:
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
        r0.rank = this.rank.longValue();
        r0.score = this.score.longValue();
        r0.firstAvatar = this.firstAvatar;
        r0.firstNick = this.firstNick;
        r0.firstUid = this.firstUid.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
