package net.ihago.room.srv.navigationbar;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ActivityConfig extends AndroidMessage<ActivityConfig, Builder> {
    public static final ProtoAdapter<ActivityConfig> ADAPTER = null;
    public static final Parcelable.Creator<ActivityConfig> CREATOR = null;
    public static final String DEFAULT_BG_URL = "";
    public static final String DEFAULT_BRAND_LOGO = "";
    public static final String DEFAULT_COUNTRY = "";
    public static final Long DEFAULT_CREATE_TIME = null;
    public static final Long DEFAULT_END_TIME = null;
    public static final Long DEFAULT_ID = null;
    public static final String DEFAULT_LIVE_BUTTON = "";
    public static final String DEFAULT_LIVE_BUTTON_4_FIRST_TIME = "";
    public static final Boolean DEFAULT_LOOP_REPLAY = null;
    public static final String DEFAULT_NAME = "";
    public static final Boolean DEFAULT_NEW_FRAME = null;
    public static final String DEFAULT_OPERATOR = "";
    public static final Long DEFAULT_OPERAT_TIME = null;
    public static final String DEFAULT_OS = "";
    public static final Long DEFAULT_REPLAY_FROM = null;
    public static final Long DEFAULT_START_TIME = null;
    public static final Integer DEFAULT_STATE = null;
    public static final String DEFAULT_TIME_ZONE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 12)
    public final List<String> apps;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String bg_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 23)
    public final String brand_logo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String country;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Long create_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long end_time;

    @WireField(adapter = "net.ihago.room.srv.navigationbar.IconInfo#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Map<Integer, IconInfo> icon_infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String live_button;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    @Deprecated
    public final String live_button_4_first_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public final Boolean loop_replay;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 24)
    public final Boolean new_frame;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 21)
    public final Long operat_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 20)
    public final String operator;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String os;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 3)
    public final List<String> regions;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 16)
    public final Long replay_from;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long start_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 14)
    public final Integer state;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String time_zone;

    public static final class Builder extends Message.Builder<ActivityConfig, Builder> {
        public List<String> apps;
        public String bg_url;
        public String brand_logo;
        public String country;
        public long create_time;
        public long end_time;
        public Map<Integer, IconInfo> icon_infos;
        public long id;
        public String live_button;
        public String live_button_4_first_time;
        public boolean loop_replay;
        public String name;
        public boolean new_frame;
        public long operat_time;
        public String operator;
        public String os;
        public List<String> regions;
        public long replay_from;
        public long start_time;
        public int state;
        public String time_zone;

        public Builder() {
            this.regions = Internal.newMutableList();
            this.icon_infos = Internal.newMutableMap();
            this.apps = Internal.newMutableList();
        }

        public Builder apps(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.apps = r1;
            return this;
        }

        public Builder bg_url(String r1) {
            this.bg_url = r1;
            return this;
        }

        public Builder brand_logo(String r1) {
            this.brand_logo = r1;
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

        public Builder create_time(Long r3) {
            this.create_time = r3.longValue();
            return this;
        }

        public Builder end_time(Long r3) {
            this.end_time = r3.longValue();
            return this;
        }

        public Builder icon_infos(Map<Integer, IconInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.icon_infos = r1;
            return this;
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder live_button(String r1) {
            this.live_button = r1;
            return this;
        }

        @Deprecated
        public Builder live_button_4_first_time(String r1) {
            this.live_button_4_first_time = r1;
            return this;
        }

        public Builder loop_replay(Boolean r1) {
            this.loop_replay = r1.booleanValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder new_frame(Boolean r1) {
            this.new_frame = r1.booleanValue();
            return this;
        }

        public Builder operat_time(Long r3) {
            this.operat_time = r3.longValue();
            return this;
        }

        public Builder operator(String r1) {
            this.operator = r1;
            return this;
        }

        public Builder os(String r1) {
            this.os = r1;
            return this;
        }

        public Builder regions(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.regions = r1;
            return this;
        }

        public Builder replay_from(Long r3) {
            this.replay_from = r3.longValue();
            return this;
        }

        public Builder start_time(Long r3) {
            this.start_time = r3.longValue();
            return this;
        }

        public Builder state(Integer r1) {
            this.state = r1.intValue();
            return this;
        }

        public Builder time_zone(String r1) {
            this.time_zone = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ActivityConfig> r0 = ProtoAdapter.newMessageAdapter(ActivityConfig.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_START_TIME = 0L;
        DEFAULT_END_TIME = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_LOOP_REPLAY = r1;
        DEFAULT_STATE = 0;
        DEFAULT_REPLAY_FROM = 0L;
        DEFAULT_OPERAT_TIME = 0L;
        DEFAULT_CREATE_TIME = 0L;
        DEFAULT_NEW_FRAME = r1;
    }

    public ActivityConfig(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.id = Long.valueOf(r3.id);
        this.name = r3.name;
        this.regions = Internal.immutableCopyOf("regions", r3.regions);
        this.start_time = Long.valueOf(r3.start_time);
        this.end_time = Long.valueOf(r3.end_time);
        this.time_zone = r3.time_zone;
        this.live_button = r3.live_button;
        this.live_button_4_first_time = r3.live_button_4_first_time;
        this.loop_replay = Boolean.valueOf(r3.loop_replay);
        this.icon_infos = Internal.immutableCopyOf("icon_infos", r3.icon_infos);
        this.bg_url = r3.bg_url;
        this.apps = Internal.immutableCopyOf("apps", r3.apps);
        this.os = r3.os;
        this.state = Integer.valueOf(r3.state);
        this.country = r3.country;
        this.replay_from = Long.valueOf(r3.replay_from);
        this.operator = r3.operator;
        this.operat_time = Long.valueOf(r3.operat_time);
        this.create_time = Long.valueOf(r3.create_time);
        this.brand_logo = r3.brand_logo;
        this.new_frame = Boolean.valueOf(r3.new_frame);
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
    L53:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L53;
        if (Internal.equals(this.name, r6.name) == false) goto L53;
        if (this.regions.equals(r6.regions) == false) goto L53;
        if (Internal.equals(this.start_time, r6.start_time) == false) goto L53;
        if (Internal.equals(this.end_time, r6.end_time) == false) goto L53;
        if (Internal.equals(this.time_zone, r6.time_zone) == false) goto L53;
        if (Internal.equals(this.live_button, r6.live_button) == false) goto L53;
        if (Internal.equals(this.live_button_4_first_time, r6.live_button_4_first_time) == false) goto L53;
        if (Internal.equals(this.loop_replay, r6.loop_replay) == false) goto L53;
        if (this.icon_infos.equals(r6.icon_infos) == false) goto L53;
        if (Internal.equals(this.bg_url, r6.bg_url) == false) goto L53;
        if (this.apps.equals(r6.apps) == false) goto L53;
        if (Internal.equals(this.os, r6.os) == false) goto L53;
        if (Internal.equals(this.state, r6.state) == false) goto L53;
        if (Internal.equals(this.country, r6.country) == false) goto L53;
        if (Internal.equals(this.replay_from, r6.replay_from) == false) goto L53;
        if (Internal.equals(this.operator, r6.operator) == false) goto L53;
        if (Internal.equals(this.operat_time, r6.operat_time) == false) goto L53;
        if (Internal.equals(this.create_time, r6.create_time) == false) goto L53;
        if (Internal.equals(this.brand_logo, r6.brand_logo) == false) goto L53;
        if (Internal.equals(this.new_frame, r6.new_frame) == false) goto L53;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L77;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.regions.hashCode()) * 37;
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
        String r15 = this.time_zone;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.live_button;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.live_button_4_first_time;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Boolean r24 = this.loop_replay;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (((r23 + r25) * 37) + this.icon_infos.hashCode()) * 37;
        String r27 = this.bg_url;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (((r26 + r28) * 37) + this.apps.hashCode()) * 37;
        String r30 = this.os;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Integer r33 = this.state;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.country;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Long r39 = this.replay_from;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        String r42 = this.operator;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        Long r45 = this.operat_time;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        Long r48 = this.create_time;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        String r51 = this.brand_logo;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        Boolean r54 = this.new_frame;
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
        r0.id = this.id.longValue();
        r0.name = this.name;
        r0.regions = Internal.copyOf(this.regions);
        r0.start_time = this.start_time.longValue();
        r0.end_time = this.end_time.longValue();
        r0.time_zone = this.time_zone;
        r0.live_button = this.live_button;
        r0.live_button_4_first_time = this.live_button_4_first_time;
        r0.loop_replay = this.loop_replay.booleanValue();
        r0.icon_infos = Internal.copyOf(this.icon_infos);
        r0.bg_url = this.bg_url;
        r0.apps = Internal.copyOf(this.apps);
        r0.os = this.os;
        r0.state = this.state.intValue();
        r0.country = this.country;
        r0.replay_from = this.replay_from.longValue();
        r0.operator = this.operator;
        r0.operat_time = this.operat_time.longValue();
        r0.create_time = this.create_time.longValue();
        r0.brand_logo = this.brand_logo;
        r0.new_frame = this.new_frame.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
