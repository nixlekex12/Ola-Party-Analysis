package net.ihago.money.api.theme3d;

import android.os.Parcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.List;
import okio.ByteString;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes11.dex */
public final class ThemeInfo extends AndroidMessage<ThemeInfo, Builder> {
    public static final ProtoAdapter<ThemeInfo> ADAPTER = null;
    public static final Parcelable.Creator<ThemeInfo> CREATOR = null;
    public static final Long DEFAULT_ADD_ROOM_SCORE = null;
    public static final Long DEFAULT_CRYSTAL_VALUE = null;
    public static final Long DEFAULT_DEADLINE = null;
    public static final Long DEFAULT_DECORATE_CUR = null;
    public static final Long DEFAULT_DECORATE_TARGET = null;
    public static final String DEFAULT_DESCRIBE = "";
    public static final Long DEFAULT_EFFECT_TS = null;
    public static final Long DEFAULT_EXPIRE_SEC = null;
    public static final String DEFAULT_LAYA_GAME_ID = "";
    public static final Boolean DEFAULT_OFFICIAL_REWARD = null;
    public static final Long DEFAULT_ONLINE_BEGIN_TS = null;
    public static final Long DEFAULT_ONLINE_END_TS = null;
    public static final String DEFAULT_THEME_ID = "";
    public static final Integer DEFAULT_THEME_TYPE = null;
    public static final String DEFAULT_UNITY_GAME_ID = "";
    public static final Integer DEFAULT_UNLOCK_LV = null;
    public static final Long DEFAULT_UNLOCK_TS = null;
    public static final Boolean DEFAULT_VALID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 20)
    public final Long add_room_score;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long crystal_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long deadline;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long decorate_cur;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long decorate_target;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String describe;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final Long effect_ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long expire_sec;

    @WireField(adapter = "net.ihago.money.api.theme3d.LabelRes#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<LabelRes> labels;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String laya_game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = TJ.FLAG_FORCESSE2)
    public final Boolean official_reward;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 21)
    public final Long online_begin_ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Long online_end_ts;

    @WireField(adapter = "net.ihago.money.api.theme3d.Resource#ADAPTER", label = WireField.Label.REPEATED, tag = 5)
    public final List<Resource> pre_ress;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String theme_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer theme_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String unity_game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 30)
    public final Integer unlock_lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 33)
    public final Long unlock_ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean valid;

    public static final class Builder extends Message.Builder<ThemeInfo, Builder> {
        public long add_room_score;
        public long crystal_value;
        public long deadline;
        public long decorate_cur;
        public long decorate_target;
        public String describe;
        public long effect_ts;
        public long expire_sec;
        public List<LabelRes> labels;
        public String laya_game_id;
        public boolean official_reward;
        public long online_begin_ts;
        public long online_end_ts;
        public List<Resource> pre_ress;
        public String theme_id;
        public int theme_type;
        public String unity_game_id;
        public int unlock_lv;
        public long unlock_ts;
        public boolean valid;

        public Builder() {
            this.labels = Internal.newMutableList();
            this.pre_ress = Internal.newMutableList();
        }

        public Builder add_room_score(Long r3) {
            this.add_room_score = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ThemeInfo build() {
            return new ThemeInfo(this, super.buildUnknownFields());
        }

        public Builder crystal_value(Long r3) {
            this.crystal_value = r3.longValue();
            return this;
        }

        public Builder deadline(Long r3) {
            this.deadline = r3.longValue();
            return this;
        }

        public Builder decorate_cur(Long r3) {
            this.decorate_cur = r3.longValue();
            return this;
        }

        public Builder decorate_target(Long r3) {
            this.decorate_target = r3.longValue();
            return this;
        }

        public Builder describe(String r1) {
            this.describe = r1;
            return this;
        }

        public Builder effect_ts(Long r3) {
            this.effect_ts = r3.longValue();
            return this;
        }

        public Builder expire_sec(Long r3) {
            this.expire_sec = r3.longValue();
            return this;
        }

        public Builder labels(List<LabelRes> r1) {
            Internal.checkElementsNotNull(r1);
            this.labels = r1;
            return this;
        }

        public Builder laya_game_id(String r1) {
            this.laya_game_id = r1;
            return this;
        }

        public Builder official_reward(Boolean r1) {
            this.official_reward = r1.booleanValue();
            return this;
        }

        public Builder online_begin_ts(Long r3) {
            this.online_begin_ts = r3.longValue();
            return this;
        }

        public Builder online_end_ts(Long r3) {
            this.online_end_ts = r3.longValue();
            return this;
        }

        public Builder pre_ress(List<Resource> r1) {
            Internal.checkElementsNotNull(r1);
            this.pre_ress = r1;
            return this;
        }

        public Builder theme_id(String r1) {
            this.theme_id = r1;
            return this;
        }

        public Builder theme_type(Integer r1) {
            this.theme_type = r1.intValue();
            return this;
        }

        public Builder unity_game_id(String r1) {
            this.unity_game_id = r1;
            return this;
        }

        public Builder unlock_lv(Integer r1) {
            this.unlock_lv = r1.intValue();
            return this;
        }

        public Builder unlock_ts(Long r3) {
            this.unlock_ts = r3.longValue();
            return this;
        }

        public Builder valid(Boolean r1) {
            this.valid = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ThemeInfo> r0 = ProtoAdapter.newMessageAdapter(ThemeInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_THEME_TYPE = 0;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_VALID = r1;
        DEFAULT_DECORATE_CUR = 0L;
        DEFAULT_DECORATE_TARGET = 0L;
        DEFAULT_DEADLINE = 0L;
        DEFAULT_EXPIRE_SEC = 0L;
        DEFAULT_CRYSTAL_VALUE = 0L;
        DEFAULT_ADD_ROOM_SCORE = 0L;
        DEFAULT_ONLINE_BEGIN_TS = 0L;
        DEFAULT_ONLINE_END_TS = 0L;
        DEFAULT_UNLOCK_LV = 0;
        DEFAULT_EFFECT_TS = 0L;
        DEFAULT_OFFICIAL_REWARD = r1;
        DEFAULT_UNLOCK_TS = 0L;
    }

    public ThemeInfo(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.theme_type = Integer.valueOf(r3.theme_type);
        this.theme_id = r3.theme_id;
        this.valid = Boolean.valueOf(r3.valid);
        this.labels = Internal.immutableCopyOf("labels", r3.labels);
        this.pre_ress = Internal.immutableCopyOf("pre_ress", r3.pre_ress);
        this.laya_game_id = r3.laya_game_id;
        this.unity_game_id = r3.unity_game_id;
        this.decorate_cur = Long.valueOf(r3.decorate_cur);
        this.decorate_target = Long.valueOf(r3.decorate_target);
        this.deadline = Long.valueOf(r3.deadline);
        this.expire_sec = Long.valueOf(r3.expire_sec);
        this.crystal_value = Long.valueOf(r3.crystal_value);
        this.describe = r3.describe;
        this.add_room_score = Long.valueOf(r3.add_room_score);
        this.online_begin_ts = Long.valueOf(r3.online_begin_ts);
        this.online_end_ts = Long.valueOf(r3.online_end_ts);
        this.unlock_lv = Integer.valueOf(r3.unlock_lv);
        this.effect_ts = Long.valueOf(r3.effect_ts);
        this.official_reward = Boolean.valueOf(r3.official_reward);
        this.unlock_ts = Long.valueOf(r3.unlock_ts);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ThemeInfo) == true) goto L8;
        return false;
    L8:
        ThemeInfo r6 = (ThemeInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L51:
        return false;
    L11:
        if (Internal.equals(this.theme_type, r6.theme_type) == false) goto L51;
        if (Internal.equals(this.theme_id, r6.theme_id) == false) goto L51;
        if (Internal.equals(this.valid, r6.valid) == false) goto L51;
        if (this.labels.equals(r6.labels) == false) goto L51;
        if (this.pre_ress.equals(r6.pre_ress) == false) goto L51;
        if (Internal.equals(this.laya_game_id, r6.laya_game_id) == false) goto L51;
        if (Internal.equals(this.unity_game_id, r6.unity_game_id) == false) goto L51;
        if (Internal.equals(this.decorate_cur, r6.decorate_cur) == false) goto L51;
        if (Internal.equals(this.decorate_target, r6.decorate_target) == false) goto L51;
        if (Internal.equals(this.deadline, r6.deadline) == false) goto L51;
        if (Internal.equals(this.expire_sec, r6.expire_sec) == false) goto L51;
        if (Internal.equals(this.crystal_value, r6.crystal_value) == false) goto L51;
        if (Internal.equals(this.describe, r6.describe) == false) goto L51;
        if (Internal.equals(this.add_room_score, r6.add_room_score) == false) goto L51;
        if (Internal.equals(this.online_begin_ts, r6.online_begin_ts) == false) goto L51;
        if (Internal.equals(this.online_end_ts, r6.online_end_ts) == false) goto L51;
        if (Internal.equals(this.unlock_lv, r6.unlock_lv) == false) goto L51;
        if (Internal.equals(this.effect_ts, r6.effect_ts) == false) goto L51;
        if (Internal.equals(this.official_reward, r6.official_reward) == false) goto L51;
        if (Internal.equals(this.unlock_ts, r6.unlock_ts) == false) goto L51;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L77;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.theme_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.theme_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.valid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((((r8 + r10) * 37) + this.labels.hashCode()) * 37) + this.pre_ress.hashCode()) * 37;
        String r12 = this.laya_game_id;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.unity_game_id;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.decorate_cur;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.decorate_target;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.deadline;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.expire_sec;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.crystal_value;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.describe;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Long r36 = this.add_room_score;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Long r39 = this.online_begin_ts;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Long r42 = this.online_end_ts;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        Integer r45 = this.unlock_lv;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        Long r48 = this.effect_ts;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        Boolean r51 = this.official_reward;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        Long r54 = this.unlock_ts;
        if (r54 == null) goto L75;
        r3 = r54.hashCode();
    L75:
        int r55 = r53 + r3;
        this.hashCode = r55;
        return r55;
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
    L77:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.theme_type = this.theme_type.intValue();
        r0.theme_id = this.theme_id;
        r0.valid = this.valid.booleanValue();
        r0.labels = Internal.copyOf(this.labels);
        r0.pre_ress = Internal.copyOf(this.pre_ress);
        r0.laya_game_id = this.laya_game_id;
        r0.unity_game_id = this.unity_game_id;
        r0.decorate_cur = this.decorate_cur.longValue();
        r0.decorate_target = this.decorate_target.longValue();
        r0.deadline = this.deadline.longValue();
        r0.expire_sec = this.expire_sec.longValue();
        r0.crystal_value = this.crystal_value.longValue();
        r0.describe = this.describe;
        r0.add_room_score = this.add_room_score.longValue();
        r0.online_begin_ts = this.online_begin_ts.longValue();
        r0.online_end_ts = this.online_end_ts.longValue();
        r0.unlock_lv = this.unlock_lv.intValue();
        r0.effect_ts = this.effect_ts.longValue();
        r0.official_reward = this.official_reward.booleanValue();
        r0.unlock_ts = this.unlock_ts.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
