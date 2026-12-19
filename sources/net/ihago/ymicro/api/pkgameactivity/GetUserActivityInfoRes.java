package net.ihago.ymicro.api.pkgameactivity;

import android.os.Parcelable;
import com.huawei.hms.api.ConnectionResult;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetUserActivityInfoRes extends AndroidMessage<GetUserActivityInfoRes, Builder> {
    public static final ProtoAdapter<GetUserActivityInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetUserActivityInfoRes> CREATOR = null;
    public static final Long DEFAULT_ACTIVITY_ID = null;
    public static final Long DEFAULT_AD_ID = null;
    public static final Long DEFAULT_COIN_AMOUNT = null;
    public static final Long DEFAULT_COIN_FOR_PK = null;
    public static final Long DEFAULT_COUNTDOWN = null;
    public static final Long DEFAULT_DAILY_COIN_LIMIT = null;
    public static final Boolean DEFAULT_GET_INITIAL_REWARD = null;
    public static final Long DEFAULT_INIT_COIN = null;
    public static final Boolean DEFAULT_IS_FREE = null;
    public static final Long DEFAULT_PKGAME_TAB_ID = null;
    public static final Long DEFAULT_START_TIME = null;
    public static final Long DEFAULT_STOP_TIME = null;
    public static final Long DEFAULT_WIN_RATE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Long activity_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 21)
    public final Long ad_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final Long coin_amount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long coin_for_pk;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long countdown;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 17)
    public final Long daily_coin_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 20)
    public final Boolean get_initial_reward;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 18)
    public final Long init_coin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public final Boolean is_free;

    @WireField(adapter = "net.ihago.ymicro.api.pkgameactivity.GameItem#ADAPTER", label = WireField.Label.REPEATED, tag = 14)
    public final List<GameItem> items;

    @WireField(adapter = "net.ihago.ymicro.api.pkgameactivity.RankInfo#ADAPTER", tag = 10)
    public final RankInfo my_rank;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 24)
    public final Long pkgame_tab_id;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 15)
    public final Long start_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 16)
    public final Long stop_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 23)
    public final Long win_rate;

    public static final class Builder extends Message.Builder<GetUserActivityInfoRes, Builder> {
        public long activity_id;
        public long ad_id;
        public long coin_amount;
        public long coin_for_pk;
        public long countdown;
        public long daily_coin_limit;
        public boolean get_initial_reward;
        public long init_coin;
        public boolean is_free;
        public List<GameItem> items;
        public RankInfo my_rank;
        public long pkgame_tab_id;
        public Result result;
        public long start_time;
        public long stop_time;
        public long win_rate;

        public Builder() {
            this.items = Internal.newMutableList();
        }

        public Builder activity_id(Long r3) {
            this.activity_id = r3.longValue();
            return this;
        }

        public Builder ad_id(Long r3) {
            this.ad_id = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserActivityInfoRes build() {
            return new GetUserActivityInfoRes(this, super.buildUnknownFields());
        }

        public Builder coin_amount(Long r3) {
            this.coin_amount = r3.longValue();
            return this;
        }

        public Builder coin_for_pk(Long r3) {
            this.coin_for_pk = r3.longValue();
            return this;
        }

        public Builder countdown(Long r3) {
            this.countdown = r3.longValue();
            return this;
        }

        public Builder daily_coin_limit(Long r3) {
            this.daily_coin_limit = r3.longValue();
            return this;
        }

        public Builder get_initial_reward(Boolean r1) {
            this.get_initial_reward = r1.booleanValue();
            return this;
        }

        public Builder init_coin(Long r3) {
            this.init_coin = r3.longValue();
            return this;
        }

        public Builder is_free(Boolean r1) {
            this.is_free = r1.booleanValue();
            return this;
        }

        public Builder items(List<GameItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.items = r1;
            return this;
        }

        public Builder my_rank(RankInfo r1) {
            this.my_rank = r1;
            return this;
        }

        public Builder pkgame_tab_id(Long r3) {
            this.pkgame_tab_id = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder start_time(Long r3) {
            this.start_time = r3.longValue();
            return this;
        }

        public Builder stop_time(Long r3) {
            this.stop_time = r3.longValue();
            return this;
        }

        public Builder win_rate(Long r3) {
            this.win_rate = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserActivityInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetUserActivityInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_COIN_FOR_PK = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_IS_FREE = r1;
        DEFAULT_COUNTDOWN = 0L;
        DEFAULT_START_TIME = 0L;
        DEFAULT_STOP_TIME = 0L;
        DEFAULT_DAILY_COIN_LIMIT = 0L;
        DEFAULT_INIT_COIN = 0L;
        DEFAULT_COIN_AMOUNT = 0L;
        DEFAULT_GET_INITIAL_REWARD = r1;
        DEFAULT_AD_ID = 0L;
        DEFAULT_ACTIVITY_ID = 0L;
        DEFAULT_WIN_RATE = 0L;
        DEFAULT_PKGAME_TAB_ID = 0L;
    }

    public GetUserActivityInfoRes(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r3.result;
        this.my_rank = r3.my_rank;
        this.coin_for_pk = Long.valueOf(r3.coin_for_pk);
        this.is_free = Boolean.valueOf(r3.is_free);
        this.countdown = Long.valueOf(r3.countdown);
        this.items = Internal.immutableCopyOf("items", r3.items);
        this.start_time = Long.valueOf(r3.start_time);
        this.stop_time = Long.valueOf(r3.stop_time);
        this.daily_coin_limit = Long.valueOf(r3.daily_coin_limit);
        this.init_coin = Long.valueOf(r3.init_coin);
        this.coin_amount = Long.valueOf(r3.coin_amount);
        this.get_initial_reward = Boolean.valueOf(r3.get_initial_reward);
        this.ad_id = Long.valueOf(r3.ad_id);
        this.activity_id = Long.valueOf(r3.activity_id);
        this.win_rate = Long.valueOf(r3.win_rate);
        this.pkgame_tab_id = Long.valueOf(r3.pkgame_tab_id);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserActivityInfoRes) == true) goto L8;
        return false;
    L8:
        GetUserActivityInfoRes r6 = (GetUserActivityInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L43:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L43;
        if (Internal.equals(this.my_rank, r6.my_rank) == false) goto L43;
        if (Internal.equals(this.coin_for_pk, r6.coin_for_pk) == false) goto L43;
        if (Internal.equals(this.is_free, r6.is_free) == false) goto L43;
        if (Internal.equals(this.countdown, r6.countdown) == false) goto L43;
        if (this.items.equals(r6.items) == false) goto L43;
        if (Internal.equals(this.start_time, r6.start_time) == false) goto L43;
        if (Internal.equals(this.stop_time, r6.stop_time) == false) goto L43;
        if (Internal.equals(this.daily_coin_limit, r6.daily_coin_limit) == false) goto L43;
        if (Internal.equals(this.init_coin, r6.init_coin) == false) goto L43;
        if (Internal.equals(this.coin_amount, r6.coin_amount) == false) goto L43;
        if (Internal.equals(this.get_initial_reward, r6.get_initial_reward) == false) goto L43;
        if (Internal.equals(this.ad_id, r6.ad_id) == false) goto L43;
        if (Internal.equals(this.activity_id, r6.activity_id) == false) goto L43;
        if (Internal.equals(this.win_rate, r6.win_rate) == false) goto L43;
        if (Internal.equals(this.pkgame_tab_id, r6.pkgame_tab_id) == false) goto L43;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L65;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        RankInfo r6 = this.my_rank;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.coin_for_pk;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.is_free;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.countdown;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this.items.hashCode()) * 37;
        Long r18 = this.start_time;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.stop_time;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.daily_coin_limit;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.init_coin;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.coin_amount;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Boolean r33 = this.get_initial_reward;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Long r36 = this.ad_id;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Long r39 = this.activity_id;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Long r42 = this.win_rate;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        Long r45 = this.pkgame_tab_id;
        if (r45 == null) goto L63;
        r3 = r45.hashCode();
    L63:
        int r46 = r44 + r3;
        this.hashCode = r46;
        return r46;
    L59:
        r43 = 0;
        goto L60
    L55:
        r40 = 0;
        goto L56
    L51:
        r37 = 0;
        goto L52
    L47:
        r34 = 0;
        goto L48
    L43:
        r31 = 0;
        goto L44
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
    L65:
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
        r0.my_rank = this.my_rank;
        r0.coin_for_pk = this.coin_for_pk.longValue();
        r0.is_free = this.is_free.booleanValue();
        r0.countdown = this.countdown.longValue();
        r0.items = Internal.copyOf(this.items);
        r0.start_time = this.start_time.longValue();
        r0.stop_time = this.stop_time.longValue();
        r0.daily_coin_limit = this.daily_coin_limit.longValue();
        r0.init_coin = this.init_coin.longValue();
        r0.coin_amount = this.coin_amount.longValue();
        r0.get_initial_reward = this.get_initial_reward.booleanValue();
        r0.ad_id = this.ad_id.longValue();
        r0.activity_id = this.activity_id.longValue();
        r0.win_rate = this.win_rate.longValue();
        r0.pkgame_tab_id = this.pkgame_tab_id.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
