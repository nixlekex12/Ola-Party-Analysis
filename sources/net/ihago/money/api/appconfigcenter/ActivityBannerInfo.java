package net.ihago.money.api.appconfigcenter;

import android.os.Parcelable;
import com.alibaba.sdk.android.oss_android_sdk.BuildConfig;
import com.applovin.mediation.MaxErrorCodes;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.inmobi.commons.core.configs.CrashConfig;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ActivityBannerInfo extends AndroidMessage<ActivityBannerInfo, Builder> {
    public static final ProtoAdapter<ActivityBannerInfo> ADAPTER = null;
    public static final Parcelable.Creator<ActivityBannerInfo> CREATOR = null;
    public static final Integer DEFAULT_BANNER_HEIGHT = null;
    public static final String DEFAULT_BG_URL = "";
    public static final Integer DEFAULT_COUNTDOWN_REMAIN_SECONDS = null;
    public static final Boolean DEFAULT_DISABLE_TAB = null;
    public static final Long DEFAULT_END_TIME = null;
    public static final String DEFAULT_GAME_ID = "";
    public static final Boolean DEFAULT_HAS_COUPON = null;
    public static final Boolean DEFAULT_HAS_RED = null;
    public static final Integer DEFAULT_ID = null;
    public static final Boolean DEFAULT_IS_BIG_PAGE = null;
    public static final Integer DEFAULT_LINK_STYLE = null;
    public static final String DEFAULT_LINK_URL = "";
    public static final Integer DEFAULT_LOW_END_HEIGHT = null;
    public static final String DEFAULT_LOW_END_URL = "";
    public static final Integer DEFAULT_LOW_END_WIDTH = null;
    public static final Integer DEFAULT_PIC_HEIGHT = null;
    public static final Integer DEFAULT_PIC_TYPE = null;
    public static final String DEFAULT_PIC_URL = "";
    public static final Integer DEFAULT_PIC_WIDTH = null;
    public static final Integer DEFAULT_PRIORITY = null;
    public static final String DEFAULT_PRIVILEGE_BUBBLE_TEXT = "";
    public static final Integer DEFAULT_REFRESH_MINS = null;
    public static final Integer DEFAULT_ROOM_PLUGIN_TYPE = null;
    public static final Integer DEFAULT_SHAKE_CONTINUE_TYPE = null;
    public static final Integer DEFAULT_SHAKE_SECONDS = null;
    public static final Integer DEFAULT_SHAKE_STAY_ROOM_SECONDS = null;
    public static final Integer DEFAULT_SHAKE_SVGA_TYPE = null;
    public static final Integer DEFAULT_SHOW_LOGIC = null;
    public static final Long DEFAULT_START_TIME = null;
    public static final String DEFAULT_TAB_ICON = "";
    public static final String DEFAULT_TAG_NAME = "";
    public static final String DEFAULT_TITLE = "";
    public static final Integer DEFAULT_TYPE = null;
    public static final Float DEFAULT_WINDOW_SCALE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 100)
    public final Map<String, String> act_extra_infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 15)
    public final Integer banner_height;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 47)
    public final String bg_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 210)
    public final Integer countdown_remain_seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 45)
    public final Boolean disable_tab;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long end_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 212)
    public final List<Integer> exclusion_plugins;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 46)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 43)
    public final List<String> gift_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 213)
    public final Boolean has_coupon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 20)
    public final Boolean has_red;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 17)
    public final Boolean is_big_page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer link_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String link_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = BuildConfig.VERSION_CODE)
    public final Integer low_end_height;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 16)
    public final String low_end_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 41)
    public final Integer low_end_width;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer pic_height;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer pic_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String pic_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer pic_width;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 30)
    public final Integer priority;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 42)
    public final String privilege_bubble_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer refresh_mins;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 211)
    public final Integer room_plugin_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 202)
    public final Integer shake_continue_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = MaxErrorCodes.NO_FILL)
    public final Integer shake_seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = CrashConfig.DEFAULT_MAX_NO_OF_LINES)
    public final Integer shake_stay_room_seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 203)
    public final Integer shake_svga_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer show_logic;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long start_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 44)
    public final String tab_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final String tag_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 14)
    public final Float window_scale;

    public static final class Builder extends Message.Builder<ActivityBannerInfo, Builder> {
        public Map<String, String> act_extra_infos;
        public int banner_height;
        public String bg_url;
        public int countdown_remain_seconds;
        public boolean disable_tab;
        public long end_time;
        public List<Integer> exclusion_plugins;
        public String game_id;
        public List<String> gift_ids;
        public boolean has_coupon;
        public boolean has_red;
        public int id;
        public boolean is_big_page;
        public int link_style;
        public String link_url;
        public int low_end_height;
        public String low_end_url;
        public int low_end_width;
        public int pic_height;
        public int pic_type;
        public String pic_url;
        public int pic_width;
        public int priority;
        public String privilege_bubble_text;
        public int refresh_mins;
        public int room_plugin_type;
        public int shake_continue_type;
        public int shake_seconds;
        public int shake_stay_room_seconds;
        public int shake_svga_type;
        public int show_logic;
        public long start_time;
        public String tab_icon;
        public String tag_name;
        public String title;
        public int type;
        public float window_scale;

        public Builder() {
            this.gift_ids = Internal.newMutableList();
            this.act_extra_infos = Internal.newMutableMap();
            this.exclusion_plugins = Internal.newMutableList();
        }

        public Builder act_extra_infos(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.act_extra_infos = r1;
            return this;
        }

        public Builder banner_height(Integer r1) {
            this.banner_height = r1.intValue();
            return this;
        }

        public Builder bg_url(String r1) {
            this.bg_url = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ActivityBannerInfo build() {
            return new ActivityBannerInfo(this, super.buildUnknownFields());
        }

        public Builder countdown_remain_seconds(Integer r1) {
            this.countdown_remain_seconds = r1.intValue();
            return this;
        }

        public Builder disable_tab(Boolean r1) {
            this.disable_tab = r1.booleanValue();
            return this;
        }

        public Builder end_time(Long r3) {
            this.end_time = r3.longValue();
            return this;
        }

        public Builder exclusion_plugins(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.exclusion_plugins = r1;
            return this;
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder gift_ids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.gift_ids = r1;
            return this;
        }

        public Builder has_coupon(Boolean r1) {
            this.has_coupon = r1.booleanValue();
            return this;
        }

        public Builder has_red(Boolean r1) {
            this.has_red = r1.booleanValue();
            return this;
        }

        public Builder id(Integer r1) {
            this.id = r1.intValue();
            return this;
        }

        public Builder is_big_page(Boolean r1) {
            this.is_big_page = r1.booleanValue();
            return this;
        }

        public Builder link_style(Integer r1) {
            this.link_style = r1.intValue();
            return this;
        }

        public Builder link_url(String r1) {
            this.link_url = r1;
            return this;
        }

        public Builder low_end_height(Integer r1) {
            this.low_end_height = r1.intValue();
            return this;
        }

        public Builder low_end_url(String r1) {
            this.low_end_url = r1;
            return this;
        }

        public Builder low_end_width(Integer r1) {
            this.low_end_width = r1.intValue();
            return this;
        }

        public Builder pic_height(Integer r1) {
            this.pic_height = r1.intValue();
            return this;
        }

        public Builder pic_type(Integer r1) {
            this.pic_type = r1.intValue();
            return this;
        }

        public Builder pic_url(String r1) {
            this.pic_url = r1;
            return this;
        }

        public Builder pic_width(Integer r1) {
            this.pic_width = r1.intValue();
            return this;
        }

        public Builder priority(Integer r1) {
            this.priority = r1.intValue();
            return this;
        }

        public Builder privilege_bubble_text(String r1) {
            this.privilege_bubble_text = r1;
            return this;
        }

        public Builder refresh_mins(Integer r1) {
            this.refresh_mins = r1.intValue();
            return this;
        }

        public Builder room_plugin_type(Integer r1) {
            this.room_plugin_type = r1.intValue();
            return this;
        }

        public Builder shake_continue_type(Integer r1) {
            this.shake_continue_type = r1.intValue();
            return this;
        }

        public Builder shake_seconds(Integer r1) {
            this.shake_seconds = r1.intValue();
            return this;
        }

        public Builder shake_stay_room_seconds(Integer r1) {
            this.shake_stay_room_seconds = r1.intValue();
            return this;
        }

        public Builder shake_svga_type(Integer r1) {
            this.shake_svga_type = r1.intValue();
            return this;
        }

        public Builder show_logic(Integer r1) {
            this.show_logic = r1.intValue();
            return this;
        }

        public Builder start_time(Long r3) {
            this.start_time = r3.longValue();
            return this;
        }

        public Builder tab_icon(String r1) {
            this.tab_icon = r1;
            return this;
        }

        public Builder tag_name(String r1) {
            this.tag_name = r1;
            return this;
        }

        public Builder title(String r1) {
            this.title = r1;
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }

        public Builder window_scale(Float r1) {
            this.window_scale = r1.floatValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ActivityBannerInfo> r0 = ProtoAdapter.newMessageAdapter(ActivityBannerInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = 0;
        DEFAULT_ID = 0;
        DEFAULT_LINK_STYLE = 0;
        DEFAULT_SHOW_LOGIC = 0;
        DEFAULT_REFRESH_MINS = 0;
        DEFAULT_PIC_TYPE = 0;
        DEFAULT_START_TIME = 0L;
        DEFAULT_END_TIME = 0L;
        DEFAULT_PIC_WIDTH = 0;
        DEFAULT_PIC_HEIGHT = 0;
        DEFAULT_WINDOW_SCALE = Float.valueOf(0.0f);
        DEFAULT_BANNER_HEIGHT = 0;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_IS_BIG_PAGE = r1;
        DEFAULT_HAS_RED = r1;
        DEFAULT_PRIORITY = 0;
        DEFAULT_LOW_END_HEIGHT = 0;
        DEFAULT_LOW_END_WIDTH = 0;
        DEFAULT_DISABLE_TAB = r1;
        DEFAULT_SHAKE_STAY_ROOM_SECONDS = 0;
        DEFAULT_SHAKE_CONTINUE_TYPE = 0;
        DEFAULT_SHAKE_SVGA_TYPE = 0;
        DEFAULT_SHAKE_SECONDS = 0;
        DEFAULT_COUNTDOWN_REMAIN_SECONDS = 0;
        DEFAULT_ROOM_PLUGIN_TYPE = 0;
        DEFAULT_HAS_COUPON = r1;
    }

    public ActivityBannerInfo(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.type = Integer.valueOf(r3.type);
        this.id = Integer.valueOf(r3.id);
        this.title = r3.title;
        this.pic_url = r3.pic_url;
        this.link_url = r3.link_url;
        this.link_style = Integer.valueOf(r3.link_style);
        this.show_logic = Integer.valueOf(r3.show_logic);
        this.refresh_mins = Integer.valueOf(r3.refresh_mins);
        this.pic_type = Integer.valueOf(r3.pic_type);
        this.start_time = Long.valueOf(r3.start_time);
        this.end_time = Long.valueOf(r3.end_time);
        this.pic_width = Integer.valueOf(r3.pic_width);
        this.pic_height = Integer.valueOf(r3.pic_height);
        this.window_scale = Float.valueOf(r3.window_scale);
        this.banner_height = Integer.valueOf(r3.banner_height);
        this.low_end_url = r3.low_end_url;
        this.is_big_page = Boolean.valueOf(r3.is_big_page);
        this.has_red = Boolean.valueOf(r3.has_red);
        this.priority = Integer.valueOf(r3.priority);
        this.tag_name = r3.tag_name;
        this.low_end_height = Integer.valueOf(r3.low_end_height);
        this.low_end_width = Integer.valueOf(r3.low_end_width);
        this.privilege_bubble_text = r3.privilege_bubble_text;
        this.gift_ids = Internal.immutableCopyOf("gift_ids", r3.gift_ids);
        this.tab_icon = r3.tab_icon;
        this.disable_tab = Boolean.valueOf(r3.disable_tab);
        this.game_id = r3.game_id;
        this.bg_url = r3.bg_url;
        this.act_extra_infos = Internal.immutableCopyOf("act_extra_infos", r3.act_extra_infos);
        this.shake_stay_room_seconds = Integer.valueOf(r3.shake_stay_room_seconds);
        this.shake_continue_type = Integer.valueOf(r3.shake_continue_type);
        this.shake_svga_type = Integer.valueOf(r3.shake_svga_type);
        this.shake_seconds = Integer.valueOf(r3.shake_seconds);
        this.countdown_remain_seconds = Integer.valueOf(r3.countdown_remain_seconds);
        this.room_plugin_type = Integer.valueOf(r3.room_plugin_type);
        this.exclusion_plugins = Internal.immutableCopyOf("exclusion_plugins", r3.exclusion_plugins);
        this.has_coupon = Boolean.valueOf(r3.has_coupon);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ActivityBannerInfo) == true) goto L8;
        return false;
    L8:
        ActivityBannerInfo r6 = (ActivityBannerInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L85:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L85;
        if (Internal.equals(this.id, r6.id) == false) goto L85;
        if (Internal.equals(this.title, r6.title) == false) goto L85;
        if (Internal.equals(this.pic_url, r6.pic_url) == false) goto L85;
        if (Internal.equals(this.link_url, r6.link_url) == false) goto L85;
        if (Internal.equals(this.link_style, r6.link_style) == false) goto L85;
        if (Internal.equals(this.show_logic, r6.show_logic) == false) goto L85;
        if (Internal.equals(this.refresh_mins, r6.refresh_mins) == false) goto L85;
        if (Internal.equals(this.pic_type, r6.pic_type) == false) goto L85;
        if (Internal.equals(this.start_time, r6.start_time) == false) goto L85;
        if (Internal.equals(this.end_time, r6.end_time) == false) goto L85;
        if (Internal.equals(this.pic_width, r6.pic_width) == false) goto L85;
        if (Internal.equals(this.pic_height, r6.pic_height) == false) goto L85;
        if (Internal.equals(this.window_scale, r6.window_scale) == false) goto L85;
        if (Internal.equals(this.banner_height, r6.banner_height) == false) goto L85;
        if (Internal.equals(this.low_end_url, r6.low_end_url) == false) goto L85;
        if (Internal.equals(this.is_big_page, r6.is_big_page) == false) goto L85;
        if (Internal.equals(this.has_red, r6.has_red) == false) goto L85;
        if (Internal.equals(this.priority, r6.priority) == false) goto L85;
        if (Internal.equals(this.tag_name, r6.tag_name) == false) goto L85;
        if (Internal.equals(this.low_end_height, r6.low_end_height) == false) goto L85;
        if (Internal.equals(this.low_end_width, r6.low_end_width) == false) goto L85;
        if (Internal.equals(this.privilege_bubble_text, r6.privilege_bubble_text) == false) goto L85;
        if (this.gift_ids.equals(r6.gift_ids) == false) goto L85;
        if (Internal.equals(this.tab_icon, r6.tab_icon) == false) goto L85;
        if (Internal.equals(this.disable_tab, r6.disable_tab) == false) goto L85;
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L85;
        if (Internal.equals(this.bg_url, r6.bg_url) == false) goto L85;
        if (this.act_extra_infos.equals(r6.act_extra_infos) == false) goto L85;
        if (Internal.equals(this.shake_stay_room_seconds, r6.shake_stay_room_seconds) == false) goto L85;
        if (Internal.equals(this.shake_continue_type, r6.shake_continue_type) == false) goto L85;
        if (Internal.equals(this.shake_svga_type, r6.shake_svga_type) == false) goto L85;
        if (Internal.equals(this.shake_seconds, r6.shake_seconds) == false) goto L85;
        if (Internal.equals(this.countdown_remain_seconds, r6.countdown_remain_seconds) == false) goto L85;
        if (Internal.equals(this.room_plugin_type, r6.room_plugin_type) == false) goto L85;
        if (this.exclusion_plugins.equals(r6.exclusion_plugins) == false) goto L85;
        if (Internal.equals(this.has_coupon, r6.has_coupon) == false) goto L85;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L141;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.title;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.pic_url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.link_url;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.link_style;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.show_logic;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.refresh_mins;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Integer r27 = this.pic_type;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.start_time;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Long r33 = this.end_time;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Integer r36 = this.pic_width;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Integer r39 = this.pic_height;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Float r42 = this.window_scale;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        Integer r45 = this.banner_height;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        String r48 = this.low_end_url;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        Boolean r51 = this.is_big_page;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        Boolean r54 = this.has_red;
        if (r54 == null) goto L75;
        int r55 = r54.hashCode();
    L76:
        int r56 = (r53 + r55) * 37;
        Integer r57 = this.priority;
        if (r57 == null) goto L79;
        int r58 = r57.hashCode();
    L80:
        int r59 = (r56 + r58) * 37;
        String r60 = this.tag_name;
        if (r60 == null) goto L83;
        int r61 = r60.hashCode();
    L84:
        int r62 = (r59 + r61) * 37;
        Integer r63 = this.low_end_height;
        if (r63 == null) goto L87;
        int r64 = r63.hashCode();
    L88:
        int r65 = (r62 + r64) * 37;
        Integer r66 = this.low_end_width;
        if (r66 == null) goto L91;
        int r67 = r66.hashCode();
    L92:
        int r68 = (r65 + r67) * 37;
        String r69 = this.privilege_bubble_text;
        if (r69 == null) goto L95;
        int r70 = r69.hashCode();
    L96:
        int r71 = (((r68 + r70) * 37) + this.gift_ids.hashCode()) * 37;
        String r72 = this.tab_icon;
        if (r72 == null) goto L99;
        int r73 = r72.hashCode();
    L100:
        int r74 = (r71 + r73) * 37;
        Boolean r75 = this.disable_tab;
        if (r75 == null) goto L103;
        int r76 = r75.hashCode();
    L104:
        int r77 = (r74 + r76) * 37;
        String r78 = this.game_id;
        if (r78 == null) goto L107;
        int r79 = r78.hashCode();
    L108:
        int r80 = (r77 + r79) * 37;
        String r81 = this.bg_url;
        if (r81 == null) goto L111;
        int r82 = r81.hashCode();
    L112:
        int r83 = (((r80 + r82) * 37) + this.act_extra_infos.hashCode()) * 37;
        Integer r84 = this.shake_stay_room_seconds;
        if (r84 == null) goto L115;
        int r85 = r84.hashCode();
    L116:
        int r86 = (r83 + r85) * 37;
        Integer r87 = this.shake_continue_type;
        if (r87 == null) goto L119;
        int r88 = r87.hashCode();
    L120:
        int r89 = (r86 + r88) * 37;
        Integer r90 = this.shake_svga_type;
        if (r90 == null) goto L123;
        int r91 = r90.hashCode();
    L124:
        int r92 = (r89 + r91) * 37;
        Integer r93 = this.shake_seconds;
        if (r93 == null) goto L127;
        int r94 = r93.hashCode();
    L128:
        int r95 = (r92 + r94) * 37;
        Integer r96 = this.countdown_remain_seconds;
        if (r96 == null) goto L131;
        int r97 = r96.hashCode();
    L132:
        int r98 = (r95 + r97) * 37;
        Integer r99 = this.room_plugin_type;
        if (r99 == null) goto L135;
        int r100 = r99.hashCode();
    L136:
        int r101 = (((r98 + r100) * 37) + this.exclusion_plugins.hashCode()) * 37;
        Boolean r102 = this.has_coupon;
        if (r102 == null) goto L139;
        r3 = r102.hashCode();
    L139:
        int r103 = r101 + r3;
        this.hashCode = r103;
        return r103;
    L135:
        r100 = 0;
        goto L136
    L131:
        r97 = 0;
        goto L132
    L127:
        r94 = 0;
        goto L128
    L123:
        r91 = 0;
        goto L124
    L119:
        r88 = 0;
        goto L120
    L115:
        r85 = 0;
        goto L116
    L111:
        r82 = 0;
        goto L112
    L107:
        r79 = 0;
        goto L108
    L103:
        r76 = 0;
        goto L104
    L99:
        r73 = 0;
        goto L100
    L95:
        r70 = 0;
        goto L96
    L91:
        r67 = 0;
        goto L92
    L87:
        r64 = 0;
        goto L88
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
    L141:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.type = this.type.intValue();
        r0.id = this.id.intValue();
        r0.title = this.title;
        r0.pic_url = this.pic_url;
        r0.link_url = this.link_url;
        r0.link_style = this.link_style.intValue();
        r0.show_logic = this.show_logic.intValue();
        r0.refresh_mins = this.refresh_mins.intValue();
        r0.pic_type = this.pic_type.intValue();
        r0.start_time = this.start_time.longValue();
        r0.end_time = this.end_time.longValue();
        r0.pic_width = this.pic_width.intValue();
        r0.pic_height = this.pic_height.intValue();
        r0.window_scale = this.window_scale.floatValue();
        r0.banner_height = this.banner_height.intValue();
        r0.low_end_url = this.low_end_url;
        r0.is_big_page = this.is_big_page.booleanValue();
        r0.has_red = this.has_red.booleanValue();
        r0.priority = this.priority.intValue();
        r0.tag_name = this.tag_name;
        r0.low_end_height = this.low_end_height.intValue();
        r0.low_end_width = this.low_end_width.intValue();
        r0.privilege_bubble_text = this.privilege_bubble_text;
        r0.gift_ids = Internal.copyOf(this.gift_ids);
        r0.tab_icon = this.tab_icon;
        r0.disable_tab = this.disable_tab.booleanValue();
        r0.game_id = this.game_id;
        r0.bg_url = this.bg_url;
        r0.act_extra_infos = Internal.copyOf(this.act_extra_infos);
        r0.shake_stay_room_seconds = this.shake_stay_room_seconds.intValue();
        r0.shake_continue_type = this.shake_continue_type.intValue();
        r0.shake_svga_type = this.shake_svga_type.intValue();
        r0.shake_seconds = this.shake_seconds.intValue();
        r0.countdown_remain_seconds = this.countdown_remain_seconds.intValue();
        r0.room_plugin_type = this.room_plugin_type.intValue();
        r0.exclusion_plugins = Internal.copyOf(this.exclusion_plugins);
        r0.has_coupon = this.has_coupon.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
