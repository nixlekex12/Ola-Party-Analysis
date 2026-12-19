package net.ihago.base.srv.splash;

import android.os.Parcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class UserSplashConfig extends AndroidMessage<UserSplashConfig, Builder> {
    public static final ProtoAdapter<UserSplashConfig> ADAPTER = null;
    public static final Parcelable.Creator<UserSplashConfig> CREATOR = null;
    public static final String DEFAULT_ACTION_URL = "";
    public static final String DEFAULT_ADVERTISE_ID = "";
    public static final Integer DEFAULT_BUSINESS_TYPE = null;
    public static final Integer DEFAULT_CAN_SKIP = null;
    public static final Integer DEFAULT_DURATION = null;
    public static final Long DEFAULT_END_TIME = null;
    public static final String DEFAULT_GAME_ID = "";
    public static final Long DEFAULT_NO_CLICK_SHOW_CNT_DAILY = null;
    public static final Long DEFAULT_NO_CLICK_SHOW_COUNT = null;
    public static final String DEFAULT_POST_ID = "";
    public static final Integer DEFAULT_REDIRECT_TYPE = null;
    public static final Long DEFAULT_RESOURCE_LOAD_LIMIT = null;
    public static final Integer DEFAULT_RESOURCE_TYPE = null;
    public static final String DEFAULT_RESOURCE_URL = "";
    public static final Long DEFAULT_SHOW_INTERVAL = null;
    public static final String DEFAULT_SIDE_COLOR = "";
    public static final String DEFAULT_SPLASH_ID = "";
    public static final Long DEFAULT_START_TIME = null;
    public static final String DEFAULT_TAG_ID = "";
    public static final String DEFAULT_THEME_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String action_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final String advertise_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 41)
    public final Integer business_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer can_skip;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer duration;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long end_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 21)
    public final Long no_click_show_cnt_daily;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 16)
    public final Long no_click_show_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String post_id;

    @WireField(adapter = "net.ihago.base.srv.splash.SplashRankInfo#ADAPTER", tag = 17)
    public final SplashRankInfo rank_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer redirect_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Long resource_load_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer resource_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String resource_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 15)
    public final Long show_interval;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String side_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String splash_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long start_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String tag_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String theme_id;

    public static final class Builder extends Message.Builder<UserSplashConfig, Builder> {
        public String action_url;
        public String advertise_id;
        public int business_type;
        public int can_skip;
        public int duration;
        public long end_time;
        public String game_id;
        public long no_click_show_cnt_daily;
        public long no_click_show_count;
        public String post_id;
        public SplashRankInfo rank_info;
        public int redirect_type;
        public long resource_load_limit;
        public int resource_type;
        public String resource_url;
        public long show_interval;
        public String side_color;
        public String splash_id;
        public long start_time;
        public String tag_id;
        public String theme_id;

        public Builder() {
        }

        public Builder action_url(String r1) {
            this.action_url = r1;
            return this;
        }

        public Builder advertise_id(String r1) {
            this.advertise_id = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UserSplashConfig build() {
            return new UserSplashConfig(this, super.buildUnknownFields());
        }

        public Builder business_type(Integer r1) {
            this.business_type = r1.intValue();
            return this;
        }

        public Builder can_skip(Integer r1) {
            this.can_skip = r1.intValue();
            return this;
        }

        public Builder duration(Integer r1) {
            this.duration = r1.intValue();
            return this;
        }

        public Builder end_time(Long r3) {
            this.end_time = r3.longValue();
            return this;
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder no_click_show_cnt_daily(Long r3) {
            this.no_click_show_cnt_daily = r3.longValue();
            return this;
        }

        public Builder no_click_show_count(Long r3) {
            this.no_click_show_count = r3.longValue();
            return this;
        }

        public Builder post_id(String r1) {
            this.post_id = r1;
            return this;
        }

        public Builder rank_info(SplashRankInfo r1) {
            this.rank_info = r1;
            return this;
        }

        public Builder redirect_type(Integer r1) {
            this.redirect_type = r1.intValue();
            return this;
        }

        public Builder resource_load_limit(Long r3) {
            this.resource_load_limit = r3.longValue();
            return this;
        }

        public Builder resource_type(Integer r1) {
            this.resource_type = r1.intValue();
            return this;
        }

        public Builder resource_url(String r1) {
            this.resource_url = r1;
            return this;
        }

        public Builder show_interval(Long r3) {
            this.show_interval = r3.longValue();
            return this;
        }

        public Builder side_color(String r1) {
            this.side_color = r1;
            return this;
        }

        public Builder splash_id(String r1) {
            this.splash_id = r1;
            return this;
        }

        public Builder start_time(Long r3) {
            this.start_time = r3.longValue();
            return this;
        }

        public Builder tag_id(String r1) {
            this.tag_id = r1;
            return this;
        }

        public Builder theme_id(String r1) {
            this.theme_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UserSplashConfig> r0 = ProtoAdapter.newMessageAdapter(UserSplashConfig.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_START_TIME = 0L;
        DEFAULT_END_TIME = 0L;
        DEFAULT_DURATION = 0;
        DEFAULT_RESOURCE_TYPE = 0;
        DEFAULT_CAN_SKIP = 0;
        DEFAULT_REDIRECT_TYPE = 0;
        DEFAULT_SHOW_INTERVAL = 0L;
        DEFAULT_NO_CLICK_SHOW_COUNT = 0L;
        DEFAULT_NO_CLICK_SHOW_CNT_DAILY = 0L;
        DEFAULT_RESOURCE_LOAD_LIMIT = 0L;
        DEFAULT_BUSINESS_TYPE = 0;
    }

    public UserSplashConfig(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.theme_id = r3.theme_id;
        this.splash_id = r3.splash_id;
        this.start_time = Long.valueOf(r3.start_time);
        this.end_time = Long.valueOf(r3.end_time);
        this.duration = Integer.valueOf(r3.duration);
        this.resource_type = Integer.valueOf(r3.resource_type);
        this.resource_url = r3.resource_url;
        this.can_skip = Integer.valueOf(r3.can_skip);
        this.action_url = r3.action_url;
        this.side_color = r3.side_color;
        this.game_id = r3.game_id;
        this.redirect_type = Integer.valueOf(r3.redirect_type);
        this.tag_id = r3.tag_id;
        this.post_id = r3.post_id;
        this.show_interval = Long.valueOf(r3.show_interval);
        this.no_click_show_count = Long.valueOf(r3.no_click_show_count);
        this.rank_info = r3.rank_info;
        this.no_click_show_cnt_daily = Long.valueOf(r3.no_click_show_cnt_daily);
        this.resource_load_limit = Long.valueOf(r3.resource_load_limit);
        this.advertise_id = r3.advertise_id;
        this.business_type = Integer.valueOf(r3.business_type);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UserSplashConfig) == true) goto L8;
        return false;
    L8:
        UserSplashConfig r6 = (UserSplashConfig) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L53:
        return false;
    L11:
        if (Internal.equals(this.theme_id, r6.theme_id) == false) goto L53;
        if (Internal.equals(this.splash_id, r6.splash_id) == false) goto L53;
        if (Internal.equals(this.start_time, r6.start_time) == false) goto L53;
        if (Internal.equals(this.end_time, r6.end_time) == false) goto L53;
        if (Internal.equals(this.duration, r6.duration) == false) goto L53;
        if (Internal.equals(this.resource_type, r6.resource_type) == false) goto L53;
        if (Internal.equals(this.resource_url, r6.resource_url) == false) goto L53;
        if (Internal.equals(this.can_skip, r6.can_skip) == false) goto L53;
        if (Internal.equals(this.action_url, r6.action_url) == false) goto L53;
        if (Internal.equals(this.side_color, r6.side_color) == false) goto L53;
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L53;
        if (Internal.equals(this.redirect_type, r6.redirect_type) == false) goto L53;
        if (Internal.equals(this.tag_id, r6.tag_id) == false) goto L53;
        if (Internal.equals(this.post_id, r6.post_id) == false) goto L53;
        if (Internal.equals(this.show_interval, r6.show_interval) == false) goto L53;
        if (Internal.equals(this.no_click_show_count, r6.no_click_show_count) == false) goto L53;
        if (Internal.equals(this.rank_info, r6.rank_info) == false) goto L53;
        if (Internal.equals(this.no_click_show_cnt_daily, r6.no_click_show_cnt_daily) == false) goto L53;
        if (Internal.equals(this.resource_load_limit, r6.resource_load_limit) == false) goto L53;
        if (Internal.equals(this.advertise_id, r6.advertise_id) == false) goto L53;
        if (Internal.equals(this.business_type, r6.business_type) == false) goto L53;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L89;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.theme_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.splash_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.start_time;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.end_time;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.duration;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.resource_type;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.resource_url;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.can_skip;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.action_url;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.side_color;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.game_id;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Integer r36 = this.redirect_type;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        String r39 = this.tag_id;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        String r42 = this.post_id;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        Long r45 = this.show_interval;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        Long r48 = this.no_click_show_count;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        SplashRankInfo r51 = this.rank_info;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        Long r54 = this.no_click_show_cnt_daily;
        if (r54 == null) goto L75;
        int r55 = r54.hashCode();
    L76:
        int r56 = (r53 + r55) * 37;
        Long r57 = this.resource_load_limit;
        if (r57 == null) goto L79;
        int r58 = r57.hashCode();
    L80:
        int r59 = (r56 + r58) * 37;
        String r60 = this.advertise_id;
        if (r60 == null) goto L83;
        int r61 = r60.hashCode();
    L84:
        int r62 = (r59 + r61) * 37;
        Integer r63 = this.business_type;
        if (r63 == null) goto L87;
        r3 = r63.hashCode();
    L87:
        int r64 = r62 + r3;
        this.hashCode = r64;
        return r64;
    L83:
        r61 = 0;
        goto L84
    L79:
        r58 = 0;
        goto L80
    L75:
        r55 = 0;
        goto L76
    L71:
        r52 = 0;
        goto L72
    L67:
        r49 = 0;
        goto L68
    L63:
        r46 = 0;
        goto L64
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
    L89:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.theme_id = this.theme_id;
        r0.splash_id = this.splash_id;
        r0.start_time = this.start_time.longValue();
        r0.end_time = this.end_time.longValue();
        r0.duration = this.duration.intValue();
        r0.resource_type = this.resource_type.intValue();
        r0.resource_url = this.resource_url;
        r0.can_skip = this.can_skip.intValue();
        r0.action_url = this.action_url;
        r0.side_color = this.side_color;
        r0.game_id = this.game_id;
        r0.redirect_type = this.redirect_type.intValue();
        r0.tag_id = this.tag_id;
        r0.post_id = this.post_id;
        r0.show_interval = this.show_interval.longValue();
        r0.no_click_show_count = this.no_click_show_count.longValue();
        r0.rank_info = this.rank_info;
        r0.no_click_show_cnt_daily = this.no_click_show_cnt_daily.longValue();
        r0.resource_load_limit = this.resource_load_limit.longValue();
        r0.advertise_id = this.advertise_id;
        r0.business_type = this.business_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
