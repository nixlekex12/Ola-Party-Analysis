package net.ihago.ymicro.api.pkgameactivity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetGameResultRes extends AndroidMessage<GetGameResultRes, Builder> {
    public static final ProtoAdapter<GetGameResultRes> ADAPTER = null;
    public static final Parcelable.Creator<GetGameResultRes> CREATOR = null;
    public static final Long DEFAULT_CURRENT_INTEGRAL = null;
    public static final Long DEFAULT_DAN_DIFF = null;
    public static final Boolean DEFAULT_IS_WIN = null;
    public static final Long DEFAULT_NEXT_DAN_INTEGRAL = null;
    public static final Long DEFAULT_THIS_GAME_INTEGRAL = null;
    public static final Long DEFAULT_WIN_RATE = null;
    public static final Long DEFAULT_WIN_STREAK = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long current_integral;

    @WireField(adapter = "net.ihago.ymicro.api.pkgameactivity.DanInfo#ADAPTER", tag = 15)
    public final DanInfo dan;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 17)
    public final Long dan_diff;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean is_win;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long next_dan_integral;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 16)
    public final Long this_game_integral;

    @WireField(adapter = "net.ihago.ymicro.api.pkgameactivity.CardInfo#ADAPTER", tag = 14)
    public final CardInfo use_prop;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 18)
    public final Long win_rate;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long win_streak;

    public static final class Builder extends Message.Builder<GetGameResultRes, Builder> {
        public long current_integral;
        public DanInfo dan;
        public long dan_diff;
        public boolean is_win;
        public long next_dan_integral;
        public Result result;
        public long this_game_integral;
        public CardInfo use_prop;
        public long win_rate;
        public long win_streak;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGameResultRes build() {
            return new GetGameResultRes(this.result, Boolean.valueOf(this.is_win), Long.valueOf(this.current_integral), Long.valueOf(this.next_dan_integral), Long.valueOf(this.win_streak), this.use_prop, this.dan, Long.valueOf(this.this_game_integral), Long.valueOf(this.dan_diff), Long.valueOf(this.win_rate), super.buildUnknownFields());
        }

        public Builder current_integral(Long r3) {
            this.current_integral = r3.longValue();
            return this;
        }

        public Builder dan(DanInfo r1) {
            this.dan = r1;
            return this;
        }

        public Builder dan_diff(Long r3) {
            this.dan_diff = r3.longValue();
            return this;
        }

        public Builder is_win(Boolean r1) {
            this.is_win = r1.booleanValue();
            return this;
        }

        public Builder next_dan_integral(Long r3) {
            this.next_dan_integral = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder this_game_integral(Long r3) {
            this.this_game_integral = r3.longValue();
            return this;
        }

        public Builder use_prop(CardInfo r1) {
            this.use_prop = r1;
            return this;
        }

        public Builder win_rate(Long r3) {
            this.win_rate = r3.longValue();
            return this;
        }

        public Builder win_streak(Long r3) {
            this.win_streak = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetGameResultRes> r0 = ProtoAdapter.newMessageAdapter(GetGameResultRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_WIN = Boolean.FALSE;
        DEFAULT_CURRENT_INTEGRAL = 0L;
        DEFAULT_NEXT_DAN_INTEGRAL = 0L;
        DEFAULT_WIN_STREAK = 0L;
        DEFAULT_THIS_GAME_INTEGRAL = 0L;
        DEFAULT_DAN_DIFF = 0L;
        DEFAULT_WIN_RATE = 0L;
    }

    public GetGameResultRes(Result r13, Boolean r14, Long r15, Long r16, Long r17, CardInfo r18, DanInfo r19, Long r20, Long r21, Long r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, ByteString.EMPTY);
    }

    public GetGameResultRes(Result r2, Boolean r3, Long r4, Long r5, Long r6, CardInfo r7, DanInfo r8, Long r9, Long r10, Long r11, ByteString r12) {
        super(ADAPTER, r12);
        this.result = r2;
        this.is_win = r3;
        this.current_integral = r4;
        this.next_dan_integral = r5;
        this.win_streak = r6;
        this.use_prop = r7;
        this.dan = r8;
        this.this_game_integral = r9;
        this.dan_diff = r10;
        this.win_rate = r11;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGameResultRes) == true) goto L8;
        return false;
    L8:
        GetGameResultRes r6 = (GetGameResultRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L31:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L31;
        if (Internal.equals(this.is_win, r6.is_win) == false) goto L31;
        if (Internal.equals(this.current_integral, r6.current_integral) == false) goto L31;
        if (Internal.equals(this.next_dan_integral, r6.next_dan_integral) == false) goto L31;
        if (Internal.equals(this.win_streak, r6.win_streak) == false) goto L31;
        if (Internal.equals(this.use_prop, r6.use_prop) == false) goto L31;
        if (Internal.equals(this.dan, r6.dan) == false) goto L31;
        if (Internal.equals(this.this_game_integral, r6.this_game_integral) == false) goto L31;
        if (Internal.equals(this.dan_diff, r6.dan_diff) == false) goto L31;
        if (Internal.equals(this.win_rate, r6.win_rate) == false) goto L31;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L45;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.is_win;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.current_integral;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.next_dan_integral;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.win_streak;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        CardInfo r18 = this.use_prop;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        DanInfo r21 = this.dan;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.this_game_integral;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.dan_diff;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.win_rate;
        if (r30 == null) goto L43;
        r3 = r30.hashCode();
    L43:
        int r31 = r29 + r3;
        this.hashCode = r31;
        return r31;
    L39:
        r28 = 0;
        goto L40
    L35:
        r25 = 0;
        goto L36
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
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
    L45:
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
        r0.is_win = this.is_win.booleanValue();
        r0.current_integral = this.current_integral.longValue();
        r0.next_dan_integral = this.next_dan_integral.longValue();
        r0.win_streak = this.win_streak.longValue();
        r0.use_prop = this.use_prop;
        r0.dan = this.dan;
        r0.this_game_integral = this.this_game_integral.longValue();
        r0.dan_diff = this.dan_diff.longValue();
        r0.win_rate = this.win_rate.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
