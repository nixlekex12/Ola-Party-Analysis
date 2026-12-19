package net.ihago.channel.srv.callact;

import android.os.Parcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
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
public final class GetConfigRes extends AndroidMessage<GetConfigRes, Builder> {
    public static final ProtoAdapter<GetConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetConfigRes> CREATOR = null;
    public static final Long DEFAULT_ACT_LAST_MAX = null;
    public static final Long DEFAULT_ACT_LAST_MAX_HOURS = null;
    public static final Long DEFAULT_ACT_LAST_MIN = null;
    public static final Long DEFAULT_ACT_LESS_START = null;
    public static final Long DEFAULT_ACT_MORE_START = null;
    public static final Long DEFAULT_AWARD_CANCEL_LIMIT_MINUTES = null;
    public static final Long DEFAULT_CREATE_EXPIRE_TIME = null;
    public static final Long DEFAULT_DAILY_LIMIT_CNT = null;
    public static final Long DEFAULT_DESC_LENGTH_MAX = null;
    public static final Long DEFAULT_DESC_LENGTH_MIN = null;
    public static final Boolean DEFAULT_DISABLE_BRIEF_NOTIFY = null;
    public static final Boolean DEFAULT_IS_RESIDENT_ENTRANCE = null;
    public static final Long DEFAULT_MODIFY_LIMIT_TIME = null;
    public static final Long DEFAULT_NOTIFY_BEFORE_START = null;
    public static final String DEFAULT_OFFICIAL_LABEL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long act_last_max;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Long act_last_max_hours;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long act_last_min;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 16)
    public final Long act_less_start;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 21)
    public final Long act_more_start;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = AvailableCode.ERROR_NO_ACTIVITY)
    public final Long award_cancel_limit_minutes;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long create_expire_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long daily_limit_cnt;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 20)
    public final Long desc_length_max;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final Long desc_length_min;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 24)
    public final Boolean disable_brief_notify;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 23)
    public final Boolean is_resident_entrance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 18)
    public final Long modify_limit_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 15)
    public final Long notify_before_start;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = AvailableCode.ERROR_ON_ACTIVITY_RESULT)
    public final String official_label;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.channel.srv.callact.ThemeInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 17)
    public final List<ThemeInfo> theme_infos;

    public static final class Builder extends Message.Builder<GetConfigRes, Builder> {
        public long act_last_max;
        public long act_last_max_hours;
        public long act_last_min;
        public long act_less_start;
        public long act_more_start;
        public long award_cancel_limit_minutes;
        public long create_expire_time;
        public long daily_limit_cnt;
        public long desc_length_max;
        public long desc_length_min;
        public boolean disable_brief_notify;
        public boolean is_resident_entrance;
        public long modify_limit_time;
        public long notify_before_start;
        public String official_label;
        public Result result;
        public List<ThemeInfo> theme_infos;

        public Builder() {
            this.theme_infos = Internal.newMutableList();
        }

        public Builder act_last_max(Long r3) {
            this.act_last_max = r3.longValue();
            return this;
        }

        public Builder act_last_max_hours(Long r3) {
            this.act_last_max_hours = r3.longValue();
            return this;
        }

        public Builder act_last_min(Long r3) {
            this.act_last_min = r3.longValue();
            return this;
        }

        public Builder act_less_start(Long r3) {
            this.act_less_start = r3.longValue();
            return this;
        }

        public Builder act_more_start(Long r3) {
            this.act_more_start = r3.longValue();
            return this;
        }

        public Builder award_cancel_limit_minutes(Long r3) {
            this.award_cancel_limit_minutes = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetConfigRes build() {
            return new GetConfigRes(this, super.buildUnknownFields());
        }

        public Builder create_expire_time(Long r3) {
            this.create_expire_time = r3.longValue();
            return this;
        }

        public Builder daily_limit_cnt(Long r3) {
            this.daily_limit_cnt = r3.longValue();
            return this;
        }

        public Builder desc_length_max(Long r3) {
            this.desc_length_max = r3.longValue();
            return this;
        }

        public Builder desc_length_min(Long r3) {
            this.desc_length_min = r3.longValue();
            return this;
        }

        public Builder disable_brief_notify(Boolean r1) {
            this.disable_brief_notify = r1.booleanValue();
            return this;
        }

        public Builder is_resident_entrance(Boolean r1) {
            this.is_resident_entrance = r1.booleanValue();
            return this;
        }

        public Builder modify_limit_time(Long r3) {
            this.modify_limit_time = r3.longValue();
            return this;
        }

        public Builder notify_before_start(Long r3) {
            this.notify_before_start = r3.longValue();
            return this;
        }

        public Builder official_label(String r1) {
            this.official_label = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder theme_infos(List<ThemeInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.theme_infos = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_DAILY_LIMIT_CNT = 0L;
        DEFAULT_CREATE_EXPIRE_TIME = 0L;
        DEFAULT_ACT_LAST_MIN = 0L;
        DEFAULT_ACT_LAST_MAX = 0L;
        DEFAULT_NOTIFY_BEFORE_START = 0L;
        DEFAULT_ACT_LESS_START = 0L;
        DEFAULT_MODIFY_LIMIT_TIME = 0L;
        DEFAULT_DESC_LENGTH_MIN = 0L;
        DEFAULT_DESC_LENGTH_MAX = 0L;
        DEFAULT_ACT_MORE_START = 0L;
        DEFAULT_ACT_LAST_MAX_HOURS = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_IS_RESIDENT_ENTRANCE = r1;
        DEFAULT_DISABLE_BRIEF_NOTIFY = r1;
        DEFAULT_AWARD_CANCEL_LIMIT_MINUTES = 0L;
    }

    public GetConfigRes(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r3.result;
        this.daily_limit_cnt = Long.valueOf(r3.daily_limit_cnt);
        this.create_expire_time = Long.valueOf(r3.create_expire_time);
        this.act_last_min = Long.valueOf(r3.act_last_min);
        this.act_last_max = Long.valueOf(r3.act_last_max);
        this.notify_before_start = Long.valueOf(r3.notify_before_start);
        this.act_less_start = Long.valueOf(r3.act_less_start);
        this.theme_infos = Internal.immutableCopyOf("theme_infos", r3.theme_infos);
        this.modify_limit_time = Long.valueOf(r3.modify_limit_time);
        this.desc_length_min = Long.valueOf(r3.desc_length_min);
        this.desc_length_max = Long.valueOf(r3.desc_length_max);
        this.act_more_start = Long.valueOf(r3.act_more_start);
        this.act_last_max_hours = Long.valueOf(r3.act_last_max_hours);
        this.is_resident_entrance = Boolean.valueOf(r3.is_resident_entrance);
        this.disable_brief_notify = Boolean.valueOf(r3.disable_brief_notify);
        this.official_label = r3.official_label;
        this.award_cancel_limit_minutes = Long.valueOf(r3.award_cancel_limit_minutes);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetConfigRes) == true) goto L8;
        return false;
    L8:
        GetConfigRes r6 = (GetConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L45:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L45;
        if (Internal.equals(this.daily_limit_cnt, r6.daily_limit_cnt) == false) goto L45;
        if (Internal.equals(this.create_expire_time, r6.create_expire_time) == false) goto L45;
        if (Internal.equals(this.act_last_min, r6.act_last_min) == false) goto L45;
        if (Internal.equals(this.act_last_max, r6.act_last_max) == false) goto L45;
        if (Internal.equals(this.notify_before_start, r6.notify_before_start) == false) goto L45;
        if (Internal.equals(this.act_less_start, r6.act_less_start) == false) goto L45;
        if (this.theme_infos.equals(r6.theme_infos) == false) goto L45;
        if (Internal.equals(this.modify_limit_time, r6.modify_limit_time) == false) goto L45;
        if (Internal.equals(this.desc_length_min, r6.desc_length_min) == false) goto L45;
        if (Internal.equals(this.desc_length_max, r6.desc_length_max) == false) goto L45;
        if (Internal.equals(this.act_more_start, r6.act_more_start) == false) goto L45;
        if (Internal.equals(this.act_last_max_hours, r6.act_last_max_hours) == false) goto L45;
        if (Internal.equals(this.is_resident_entrance, r6.is_resident_entrance) == false) goto L45;
        if (Internal.equals(this.disable_brief_notify, r6.disable_brief_notify) == false) goto L45;
        if (Internal.equals(this.official_label, r6.official_label) == false) goto L45;
        if (Internal.equals(this.award_cancel_limit_minutes, r6.award_cancel_limit_minutes) == false) goto L45;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L69;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.daily_limit_cnt;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.create_expire_time;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.act_last_min;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.act_last_max;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.notify_before_start;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.act_less_start;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (((r20 + r22) * 37) + this.theme_infos.hashCode()) * 37;
        Long r24 = this.modify_limit_time;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.desc_length_min;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.desc_length_max;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Long r33 = this.act_more_start;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Long r36 = this.act_last_max_hours;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Boolean r39 = this.is_resident_entrance;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Boolean r42 = this.disable_brief_notify;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        String r45 = this.official_label;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        Long r48 = this.award_cancel_limit_minutes;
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
        r0.result = this.result;
        r0.daily_limit_cnt = this.daily_limit_cnt.longValue();
        r0.create_expire_time = this.create_expire_time.longValue();
        r0.act_last_min = this.act_last_min.longValue();
        r0.act_last_max = this.act_last_max.longValue();
        r0.notify_before_start = this.notify_before_start.longValue();
        r0.act_less_start = this.act_less_start.longValue();
        r0.theme_infos = Internal.copyOf(this.theme_infos);
        r0.modify_limit_time = this.modify_limit_time.longValue();
        r0.desc_length_min = this.desc_length_min.longValue();
        r0.desc_length_max = this.desc_length_max.longValue();
        r0.act_more_start = this.act_more_start.longValue();
        r0.act_last_max_hours = this.act_last_max_hours.longValue();
        r0.is_resident_entrance = this.is_resident_entrance.booleanValue();
        r0.disable_brief_notify = this.disable_brief_notify.booleanValue();
        r0.official_label = this.official_label;
        r0.award_cancel_limit_minutes = this.award_cancel_limit_minutes.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
