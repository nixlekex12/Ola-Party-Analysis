package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ActivityConfig extends AndroidMessage<ActivityConfig, Builder> {
    public static final ProtoAdapter<ActivityConfig> ADAPTER = null;
    public static final Parcelable.Creator<ActivityConfig> CREATOR = null;
    public static final String DEFAULT_ACTIVITY_ID = "";
    public static final ActivityType DEFAULT_ACTIVITY_TYPE = null;
    public static final BannerType DEFAULT_BANNER_TYPE = null;
    public static final String DEFAULT_COUNTRY = "";
    public static final String DEFAULT_GAME_ID = "";
    public static final Long DEFAULT_INIT_JOIN_NUMBER = null;
    public static final Integer DEFAULT_ITEM_ID = null;
    public static final String DEFAULT_JUMP_URL = "";
    public static final Long DEFAULT_OPERATE_UID = null;
    public static final String DEFAULT_OPERATE_USERNAME = "";
    public static final Integer DEFAULT_ORDER = null;
    public static final Integer DEFAULT_UID_MAX = null;
    public static final Integer DEFAULT_UID_MIN = null;
    public static final Long DEFAULT_UPDATE_TIME = null;
    public static final Integer DEFAULT_USER_DAY_MAX = null;
    public static final Integer DEFAULT_USER_DAY_MIN = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _activity_type_value;
    private int _banner_type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String activity_id;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.ActivityType#ADAPTER", tag = 11)
    public final ActivityType activity_type;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BannerType#ADAPTER", tag = 7)
    public final BannerType banner_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String country;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long init_join_number;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer item_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String jump_url;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.ActivityLangInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<ActivityLangInfo> lang;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 21)
    public final Long operate_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 20)
    public final String operate_username;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer order;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 14)
    public final Integer uid_max;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer uid_min;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Long update_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer user_day_max;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer user_day_min;

    public static final class Builder extends Message.Builder<ActivityConfig, Builder> {
        private int _activity_type_value;
        private int _banner_type_value;
        public String activity_id;
        public ActivityType activity_type;
        public BannerType banner_type;
        public String country;
        public String game_id;
        public long init_join_number;
        public int item_id;
        public String jump_url;
        public List<ActivityLangInfo> lang;
        public long operate_uid;
        public String operate_username;
        public int order;
        public int uid_max;
        public int uid_min;
        public long update_time;
        public int user_day_max;
        public int user_day_min;

        public Builder() {
            this.lang = Internal.newMutableList();
        }

        static /* synthetic */ int access$000(Builder r0) {
            return r0._banner_type_value;
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._banner_type_value = r1;
            return r1;
        }

        static /* synthetic */ int access$100(Builder r0) {
            return r0._activity_type_value;
        }

        static /* synthetic */ int access$102(Builder r0, int r1) {
            r0._activity_type_value = r1;
            return r1;
        }

        public Builder activity_id(String r1) {
            this.activity_id = r1;
            return this;
        }

        public Builder activity_type(ActivityType r2) {
            this.activity_type = r2;
            if (r2 == ActivityType.UNRECOGNIZED) goto L5;
            this._activity_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder banner_type(BannerType r2) {
            this.banner_type = r2;
            if (r2 == BannerType.UNRECOGNIZED) goto L5;
            this._banner_type_value = r2.getValue();
        L5:
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ActivityConfig build() {
            return new ActivityConfig(this, super.buildUnknownFields());
        }

        public Builder country(String r1) {
            this.country = r1;
            return this;
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder init_join_number(Long r3) {
            this.init_join_number = r3.longValue();
            return this;
        }

        public Builder item_id(Integer r1) {
            this.item_id = r1.intValue();
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder lang(List<ActivityLangInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.lang = r1;
            return this;
        }

        public Builder operate_uid(Long r3) {
            this.operate_uid = r3.longValue();
            return this;
        }

        public Builder operate_username(String r1) {
            this.operate_username = r1;
            return this;
        }

        public Builder order(Integer r1) {
            this.order = r1.intValue();
            return this;
        }

        public Builder uid_max(Integer r1) {
            this.uid_max = r1.intValue();
            return this;
        }

        public Builder uid_min(Integer r1) {
            this.uid_min = r1.intValue();
            return this;
        }

        public Builder update_time(Long r3) {
            this.update_time = r3.longValue();
            return this;
        }

        public Builder user_day_max(Integer r1) {
            this.user_day_max = r1.intValue();
            return this;
        }

        public Builder user_day_min(Integer r1) {
            this.user_day_min = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ActivityConfig> r0 = ProtoAdapter.newMessageAdapter(ActivityConfig.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ITEM_ID = 0;
        DEFAULT_USER_DAY_MIN = 0;
        DEFAULT_USER_DAY_MAX = 0;
        DEFAULT_BANNER_TYPE = BannerType.Head;
        DEFAULT_ORDER = 0;
        DEFAULT_INIT_JOIN_NUMBER = 0L;
        DEFAULT_ACTIVITY_TYPE = ActivityType.H5;
        DEFAULT_UID_MIN = 0;
        DEFAULT_UID_MAX = 0;
        DEFAULT_OPERATE_UID = 0L;
        DEFAULT_UPDATE_TIME = 0L;
    }

    public ActivityConfig(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this._banner_type_value = DEFAULT_BANNER_TYPE.getValue();
        this._activity_type_value = DEFAULT_ACTIVITY_TYPE.getValue();
        this.item_id = Integer.valueOf(r3.item_id);
        this.activity_id = r3.activity_id;
        this.lang = Internal.immutableCopyOf("lang", r3.lang);
        this.country = r3.country;
        this.user_day_min = Integer.valueOf(r3.user_day_min);
        this.user_day_max = Integer.valueOf(r3.user_day_max);
        this.banner_type = r3.banner_type;
        this._banner_type_value = Builder.access$000(r3);
        this.order = Integer.valueOf(r3.order);
        this.jump_url = r3.jump_url;
        this.init_join_number = Long.valueOf(r3.init_join_number);
        this.activity_type = r3.activity_type;
        this._activity_type_value = Builder.access$100(r3);
        this.game_id = r3.game_id;
        this.uid_min = Integer.valueOf(r3.uid_min);
        this.uid_max = Integer.valueOf(r3.uid_max);
        this.operate_username = r3.operate_username;
        this.operate_uid = Long.valueOf(r3.operate_uid);
        this.update_time = Long.valueOf(r3.update_time);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ActivityConfig) == true) goto L8;
        return false;
    L8:
        ActivityConfig r6 = (ActivityConfig) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L49:
        return false;
    L11:
        if (Internal.equals(this.item_id, r6.item_id) == false) goto L49;
        if (Internal.equals(this.activity_id, r6.activity_id) == false) goto L49;
        if (this.lang.equals(r6.lang) == false) goto L49;
        if (Internal.equals(this.country, r6.country) == false) goto L49;
        if (Internal.equals(this.user_day_min, r6.user_day_min) == false) goto L49;
        if (Internal.equals(this.user_day_max, r6.user_day_max) == false) goto L49;
        if (Internal.equals(this.banner_type, r6.banner_type) == false) goto L49;
        if (Internal.equals(Integer.valueOf(this._banner_type_value), Integer.valueOf(r6._banner_type_value)) == false) goto L49;
        if (Internal.equals(this.order, r6.order) == false) goto L49;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L49;
        if (Internal.equals(this.init_join_number, r6.init_join_number) == false) goto L49;
        if (Internal.equals(this.activity_type, r6.activity_type) == false) goto L49;
        if (Internal.equals(Integer.valueOf(this._activity_type_value), Integer.valueOf(r6._activity_type_value)) == false) goto L49;
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L49;
        if (Internal.equals(this.uid_min, r6.uid_min) == false) goto L49;
        if (Internal.equals(this.uid_max, r6.uid_max) == false) goto L49;
        if (Internal.equals(this.operate_username, r6.operate_username) == false) goto L49;
        if (Internal.equals(this.operate_uid, r6.operate_uid) == false) goto L49;
        if (Internal.equals(this.update_time, r6.update_time) == false) goto L49;
        return true;
    }

    public final int getActivity_typeValue() {
        return this._activity_type_value;
    }

    public final int getBanner_typeValue() {
        return this._banner_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L69;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.item_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.activity_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.lang.hashCode()) * 37;
        String r9 = this.country;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.user_day_min;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.user_day_max;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        BannerType r18 = this.banner_type;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (((r17 + r19) * 37) + this._banner_type_value) * 37;
        Integer r21 = this.order;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.jump_url;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.init_join_number;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        ActivityType r30 = this.activity_type;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (((r29 + r31) * 37) + this._activity_type_value) * 37;
        String r33 = this.game_id;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Integer r36 = this.uid_min;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Integer r39 = this.uid_max;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        String r42 = this.operate_username;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        Long r45 = this.operate_uid;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        Long r48 = this.update_time;
        if (r48 == null) goto L67;
        r3 = r48.hashCode();
    L67:
        int r49 = r47 + r3;
        this.hashCode = r49;
        return r49;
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
    L69:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.item_id = this.item_id.intValue();
        r0.activity_id = this.activity_id;
        r0.lang = Internal.copyOf(this.lang);
        r0.country = this.country;
        r0.user_day_min = this.user_day_min.intValue();
        r0.user_day_max = this.user_day_max.intValue();
        r0.banner_type = this.banner_type;
        Builder.access$002(r0, this._banner_type_value);
        r0.order = this.order.intValue();
        r0.jump_url = this.jump_url;
        r0.init_join_number = this.init_join_number.longValue();
        r0.activity_type = this.activity_type;
        Builder.access$102(r0, this._activity_type_value);
        r0.game_id = this.game_id;
        r0.uid_min = this.uid_min.intValue();
        r0.uid_max = this.uid_max.intValue();
        r0.operate_username = this.operate_username;
        r0.operate_uid = this.operate_uid.longValue();
        r0.update_time = this.update_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
