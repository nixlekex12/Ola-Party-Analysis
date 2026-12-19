package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.alibaba.sdk.android.oss_android_sdk.BuildConfig;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.api.ConnectionResult;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.List;
import java.util.Map;
import okio.ByteString;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes11.dex */
public final class OpChannelCard extends AndroidMessage<OpChannelCard, Builder> {
    public static final ProtoAdapter<OpChannelCard> ADAPTER = null;
    public static final Parcelable.Creator<OpChannelCard> CREATOR = null;
    public static final String DEFAULT_AB_TEST_ID = "";
    public static final Long DEFAULT_BOTTOM_MESSAGE = null;
    public static final Long DEFAULT_CARD_ID = null;
    public static final String DEFAULT_COLOR = "";
    public static final String DEFAULT_COVER = "";
    public static final String DEFAULT_DESCRIPTION = "";
    public static final Long DEFAULT_DISPLAY_USER = null;
    public static final String DEFAULT_EXT = "";
    public static final Boolean DEFAULT_FILTER_COVER_CHANNEL = null;
    public static final String DEFAULT_ICON_URL = "";
    public static final Boolean DEFAULT_IS_CANARY = null;
    public static final Boolean DEFAULT_IS_FILL_BY_SERVER = null;
    public static final Boolean DEFAULT_IS_SPECIAL = null;
    public static final String DEFAULT_JUMP_URL = "";
    public static final Integer DEFAULT_MAX_VISIBLE_COUNT = null;
    public static final Integer DEFAULT_MIN_VISIBLE_COUNT = null;
    public static final Long DEFAULT_MODULE_ATTRIBUTE = null;
    public static final String DEFAULT_NAME = "";
    public static final Boolean DEFAULT_ON_HAGO_INDEX = null;
    public static final Integer DEFAULT_OS_TYPE = null;
    public static final Long DEFAULT_POS = null;
    public static final Integer DEFAULT_SOURCE = null;
    public static final String DEFAULT_SPECIAL_KEY = "";
    public static final Long DEFAULT_SP_MODULE_TYPE = null;
    public static final Long DEFAULT_STYLE = null;
    public static final Boolean DEFAULT_SUPPORT_CUSTOM = null;
    public static final Long DEFAULT_TAB_ID = null;
    public static final Integer DEFAULT_VERSION = null;
    public static final Integer DEFAULT_VISIBLE_USER_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = AvailableCode.ERROR_NO_ACTIVITY)
    public final String ab_test_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 38)
    public final List<String> all_system_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = BuildConfig.VERSION_CODE)
    public final List<String> appname;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long bottom_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long card_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 6)
    public final List<String> cids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final String cover;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 30)
    public final List<String> cover_avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 17)
    public final String description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long display_user;

    @WireField(adapter = "net.ihago.channel.srv.mgr.EnterInfo#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Map<String, EnterInfo> enter_infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 37)
    public final String ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 35)
    public final Boolean filter_cover_channel;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = TJ.FLAG_FORCESSE2)
    public final Map<String, String> icon_msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String icon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 23)
    public final Boolean is_canary;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 13)
    public final Boolean is_fill_by_server;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 18)
    public final Boolean is_special;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 39)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 21)
    public final Map<String, String> lang_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 33)
    public final Map<String, String> main_title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = AvailableCode.APP_IS_BACKGROUND_OR_LOCKED)
    public final Integer max_visible_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = AvailableCode.USER_IGNORE_PREVIOUS_POPUP)
    public final Integer min_visible_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 15)
    public final Long module_attribute;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean on_hago_index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 24)
    public final Integer os_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long pos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 16)
    public final List<String> search_word;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final Long sp_module_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 36)
    public final String special_key;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 34)
    public final Map<String, String> sub_title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean support_custom;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long tab_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = AvailableCode.ERROR_ON_ACTIVITY_RESULT)
    public final Integer version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = AvailableCode.HMS_IS_SPOOF)
    public final Integer visible_user_type;

    public static final class Builder extends Message.Builder<OpChannelCard, Builder> {
        public String ab_test_id;
        public List<String> all_system_version;
        public List<String> appname;
        public long bottom_message;
        public long card_id;
        public List<String> cids;
        public String color;
        public String cover;
        public List<String> cover_avatar;
        public String description;
        public long display_user;
        public Map<String, EnterInfo> enter_infos;
        public String ext;
        public boolean filter_cover_channel;
        public Map<String, String> icon_msg;
        public String icon_url;
        public boolean is_canary;
        public boolean is_fill_by_server;
        public boolean is_special;
        public String jump_url;
        public Map<String, String> lang_name;
        public Map<String, String> main_title;
        public int max_visible_count;
        public int min_visible_count;
        public long module_attribute;
        public String name;
        public boolean on_hago_index;
        public int os_type;
        public long pos;
        public List<String> search_word;
        public int source;
        public long sp_module_type;
        public String special_key;
        public long style;
        public Map<String, String> sub_title;
        public boolean support_custom;
        public long tab_id;
        public int version;
        public int visible_user_type;

        public Builder() {
            this.cids = Internal.newMutableList();
            this.search_word = Internal.newMutableList();
            this.lang_name = Internal.newMutableMap();
            this.enter_infos = Internal.newMutableMap();
            this.cover_avatar = Internal.newMutableList();
            this.icon_msg = Internal.newMutableMap();
            this.main_title = Internal.newMutableMap();
            this.sub_title = Internal.newMutableMap();
            this.all_system_version = Internal.newMutableList();
            this.appname = Internal.newMutableList();
        }

        public Builder ab_test_id(String r1) {
            this.ab_test_id = r1;
            return this;
        }

        public Builder all_system_version(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.all_system_version = r1;
            return this;
        }

        public Builder appname(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.appname = r1;
            return this;
        }

        public Builder bottom_message(Long r3) {
            this.bottom_message = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public OpChannelCard build() {
            return new OpChannelCard(this, super.buildUnknownFields());
        }

        public Builder card_id(Long r3) {
            this.card_id = r3.longValue();
            return this;
        }

        public Builder cids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.cids = r1;
            return this;
        }

        public Builder color(String r1) {
            this.color = r1;
            return this;
        }

        public Builder cover(String r1) {
            this.cover = r1;
            return this;
        }

        public Builder cover_avatar(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.cover_avatar = r1;
            return this;
        }

        public Builder description(String r1) {
            this.description = r1;
            return this;
        }

        public Builder display_user(Long r3) {
            this.display_user = r3.longValue();
            return this;
        }

        public Builder enter_infos(Map<String, EnterInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.enter_infos = r1;
            return this;
        }

        public Builder ext(String r1) {
            this.ext = r1;
            return this;
        }

        public Builder filter_cover_channel(Boolean r1) {
            this.filter_cover_channel = r1.booleanValue();
            return this;
        }

        public Builder icon_msg(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.icon_msg = r1;
            return this;
        }

        public Builder icon_url(String r1) {
            this.icon_url = r1;
            return this;
        }

        public Builder is_canary(Boolean r1) {
            this.is_canary = r1.booleanValue();
            return this;
        }

        public Builder is_fill_by_server(Boolean r1) {
            this.is_fill_by_server = r1.booleanValue();
            return this;
        }

        public Builder is_special(Boolean r1) {
            this.is_special = r1.booleanValue();
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder lang_name(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.lang_name = r1;
            return this;
        }

        public Builder main_title(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.main_title = r1;
            return this;
        }

        public Builder max_visible_count(Integer r1) {
            this.max_visible_count = r1.intValue();
            return this;
        }

        public Builder min_visible_count(Integer r1) {
            this.min_visible_count = r1.intValue();
            return this;
        }

        public Builder module_attribute(Long r3) {
            this.module_attribute = r3.longValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder on_hago_index(Boolean r1) {
            this.on_hago_index = r1.booleanValue();
            return this;
        }

        public Builder os_type(Integer r1) {
            this.os_type = r1.intValue();
            return this;
        }

        public Builder pos(Long r3) {
            this.pos = r3.longValue();
            return this;
        }

        public Builder search_word(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.search_word = r1;
            return this;
        }

        public Builder source(Integer r1) {
            this.source = r1.intValue();
            return this;
        }

        public Builder sp_module_type(Long r3) {
            this.sp_module_type = r3.longValue();
            return this;
        }

        public Builder special_key(String r1) {
            this.special_key = r1;
            return this;
        }

        public Builder style(Long r3) {
            this.style = r3.longValue();
            return this;
        }

        public Builder sub_title(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.sub_title = r1;
            return this;
        }

        public Builder support_custom(Boolean r1) {
            this.support_custom = r1.booleanValue();
            return this;
        }

        public Builder tab_id(Long r3) {
            this.tab_id = r3.longValue();
            return this;
        }

        public Builder version(Integer r1) {
            this.version = r1.intValue();
            return this;
        }

        public Builder visible_user_type(Integer r1) {
            this.visible_user_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<OpChannelCard> r0 = ProtoAdapter.newMessageAdapter(OpChannelCard.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CARD_ID = 0L;
        DEFAULT_POS = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_ON_HAGO_INDEX = r1;
        DEFAULT_SUPPORT_CUSTOM = r1;
        DEFAULT_TAB_ID = 0L;
        DEFAULT_SOURCE = 0;
        DEFAULT_STYLE = 0L;
        DEFAULT_BOTTOM_MESSAGE = 0L;
        DEFAULT_IS_FILL_BY_SERVER = r1;
        DEFAULT_DISPLAY_USER = 0L;
        DEFAULT_MODULE_ATTRIBUTE = 0L;
        DEFAULT_IS_SPECIAL = r1;
        DEFAULT_SP_MODULE_TYPE = 0L;
        DEFAULT_IS_CANARY = r1;
        DEFAULT_OS_TYPE = 0;
        DEFAULT_VERSION = 0;
        DEFAULT_MIN_VISIBLE_COUNT = 0;
        DEFAULT_MAX_VISIBLE_COUNT = 0;
        DEFAULT_VISIBLE_USER_TYPE = 0;
        DEFAULT_FILTER_COVER_CHANNEL = r1;
    }

    public OpChannelCard(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.card_id = Long.valueOf(r3.card_id);
        this.name = r3.name;
        this.pos = Long.valueOf(r3.pos);
        this.color = r3.color;
        this.on_hago_index = Boolean.valueOf(r3.on_hago_index);
        this.cids = Internal.immutableCopyOf("cids", r3.cids);
        this.support_custom = Boolean.valueOf(r3.support_custom);
        this.icon_url = r3.icon_url;
        this.tab_id = Long.valueOf(r3.tab_id);
        this.source = Integer.valueOf(r3.source);
        this.style = Long.valueOf(r3.style);
        this.bottom_message = Long.valueOf(r3.bottom_message);
        this.is_fill_by_server = Boolean.valueOf(r3.is_fill_by_server);
        this.display_user = Long.valueOf(r3.display_user);
        this.module_attribute = Long.valueOf(r3.module_attribute);
        this.search_word = Internal.immutableCopyOf("search_word", r3.search_word);
        this.description = r3.description;
        this.is_special = Boolean.valueOf(r3.is_special);
        this.sp_module_type = Long.valueOf(r3.sp_module_type);
        this.lang_name = Internal.immutableCopyOf("lang_name", r3.lang_name);
        this.enter_infos = Internal.immutableCopyOf("enter_infos", r3.enter_infos);
        this.is_canary = Boolean.valueOf(r3.is_canary);
        this.os_type = Integer.valueOf(r3.os_type);
        this.version = Integer.valueOf(r3.version);
        this.ab_test_id = r3.ab_test_id;
        this.min_visible_count = Integer.valueOf(r3.min_visible_count);
        this.max_visible_count = Integer.valueOf(r3.max_visible_count);
        this.visible_user_type = Integer.valueOf(r3.visible_user_type);
        this.cover_avatar = Internal.immutableCopyOf("cover_avatar", r3.cover_avatar);
        this.cover = r3.cover;
        this.icon_msg = Internal.immutableCopyOf("icon_msg", r3.icon_msg);
        this.main_title = Internal.immutableCopyOf("main_title", r3.main_title);
        this.sub_title = Internal.immutableCopyOf("sub_title", r3.sub_title);
        this.filter_cover_channel = Boolean.valueOf(r3.filter_cover_channel);
        this.special_key = r3.special_key;
        this.ext = r3.ext;
        this.all_system_version = Internal.immutableCopyOf("all_system_version", r3.all_system_version);
        this.jump_url = r3.jump_url;
        this.appname = Internal.immutableCopyOf("appname", r3.appname);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof OpChannelCard) == true) goto L8;
        return false;
    L8:
        OpChannelCard r6 = (OpChannelCard) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L89:
        return false;
    L11:
        if (Internal.equals(this.card_id, r6.card_id) == false) goto L89;
        if (Internal.equals(this.name, r6.name) == false) goto L89;
        if (Internal.equals(this.pos, r6.pos) == false) goto L89;
        if (Internal.equals(this.color, r6.color) == false) goto L89;
        if (Internal.equals(this.on_hago_index, r6.on_hago_index) == false) goto L89;
        if (this.cids.equals(r6.cids) == false) goto L89;
        if (Internal.equals(this.support_custom, r6.support_custom) == false) goto L89;
        if (Internal.equals(this.icon_url, r6.icon_url) == false) goto L89;
        if (Internal.equals(this.tab_id, r6.tab_id) == false) goto L89;
        if (Internal.equals(this.source, r6.source) == false) goto L89;
        if (Internal.equals(this.style, r6.style) == false) goto L89;
        if (Internal.equals(this.bottom_message, r6.bottom_message) == false) goto L89;
        if (Internal.equals(this.is_fill_by_server, r6.is_fill_by_server) == false) goto L89;
        if (Internal.equals(this.display_user, r6.display_user) == false) goto L89;
        if (Internal.equals(this.module_attribute, r6.module_attribute) == false) goto L89;
        if (this.search_word.equals(r6.search_word) == false) goto L89;
        if (Internal.equals(this.description, r6.description) == false) goto L89;
        if (Internal.equals(this.is_special, r6.is_special) == false) goto L89;
        if (Internal.equals(this.sp_module_type, r6.sp_module_type) == false) goto L89;
        if (this.lang_name.equals(r6.lang_name) == false) goto L89;
        if (this.enter_infos.equals(r6.enter_infos) == false) goto L89;
        if (Internal.equals(this.is_canary, r6.is_canary) == false) goto L89;
        if (Internal.equals(this.os_type, r6.os_type) == false) goto L89;
        if (Internal.equals(this.version, r6.version) == false) goto L89;
        if (Internal.equals(this.ab_test_id, r6.ab_test_id) == false) goto L89;
        if (Internal.equals(this.min_visible_count, r6.min_visible_count) == false) goto L89;
        if (Internal.equals(this.max_visible_count, r6.max_visible_count) == false) goto L89;
        if (Internal.equals(this.visible_user_type, r6.visible_user_type) == false) goto L89;
        if (this.cover_avatar.equals(r6.cover_avatar) == false) goto L89;
        if (Internal.equals(this.cover, r6.cover) == false) goto L89;
        if (this.icon_msg.equals(r6.icon_msg) == false) goto L89;
        if (this.main_title.equals(r6.main_title) == false) goto L89;
        if (this.sub_title.equals(r6.sub_title) == false) goto L89;
        if (Internal.equals(this.filter_cover_channel, r6.filter_cover_channel) == false) goto L89;
        if (Internal.equals(this.special_key, r6.special_key) == false) goto L89;
        if (Internal.equals(this.ext, r6.ext) == false) goto L89;
        if (this.all_system_version.equals(r6.all_system_version) == false) goto L89;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L89;
        if (this.appname.equals(r6.appname) == false) goto L89;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L121;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.card_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.pos;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.color;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.on_hago_index;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this.cids.hashCode()) * 37;
        Boolean r18 = this.support_custom;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.icon_url;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.tab_id;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Integer r27 = this.source;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.style;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Long r33 = this.bottom_message;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Boolean r36 = this.is_fill_by_server;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Long r39 = this.display_user;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Long r42 = this.module_attribute;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (((r41 + r43) * 37) + this.search_word.hashCode()) * 37;
        String r45 = this.description;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        Boolean r48 = this.is_special;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        Long r51 = this.sp_module_type;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (((((r50 + r52) * 37) + this.lang_name.hashCode()) * 37) + this.enter_infos.hashCode()) * 37;
        Boolean r54 = this.is_canary;
        if (r54 == null) goto L75;
        int r55 = r54.hashCode();
    L76:
        int r56 = (r53 + r55) * 37;
        Integer r57 = this.os_type;
        if (r57 == null) goto L79;
        int r58 = r57.hashCode();
    L80:
        int r59 = (r56 + r58) * 37;
        Integer r60 = this.version;
        if (r60 == null) goto L83;
        int r61 = r60.hashCode();
    L84:
        int r62 = (r59 + r61) * 37;
        String r63 = this.ab_test_id;
        if (r63 == null) goto L87;
        int r64 = r63.hashCode();
    L88:
        int r65 = (r62 + r64) * 37;
        Integer r66 = this.min_visible_count;
        if (r66 == null) goto L91;
        int r67 = r66.hashCode();
    L92:
        int r68 = (r65 + r67) * 37;
        Integer r69 = this.max_visible_count;
        if (r69 == null) goto L95;
        int r70 = r69.hashCode();
    L96:
        int r71 = (r68 + r70) * 37;
        Integer r72 = this.visible_user_type;
        if (r72 == null) goto L99;
        int r73 = r72.hashCode();
    L100:
        int r74 = (((r71 + r73) * 37) + this.cover_avatar.hashCode()) * 37;
        String r75 = this.cover;
        if (r75 == null) goto L103;
        int r76 = r75.hashCode();
    L104:
        int r77 = (((((((r74 + r76) * 37) + this.icon_msg.hashCode()) * 37) + this.main_title.hashCode()) * 37) + this.sub_title.hashCode()) * 37;
        Boolean r78 = this.filter_cover_channel;
        if (r78 == null) goto L107;
        int r79 = r78.hashCode();
    L108:
        int r80 = (r77 + r79) * 37;
        String r81 = this.special_key;
        if (r81 == null) goto L111;
        int r82 = r81.hashCode();
    L112:
        int r83 = (r80 + r82) * 37;
        String r84 = this.ext;
        if (r84 == null) goto L115;
        int r85 = r84.hashCode();
    L116:
        int r86 = (((r83 + r85) * 37) + this.all_system_version.hashCode()) * 37;
        String r87 = this.jump_url;
        if (r87 == null) goto L119;
        r3 = r87.hashCode();
    L119:
        int r88 = ((r86 + r3) * 37) + this.appname.hashCode();
        this.hashCode = r88;
        return r88;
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
    L121:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.card_id = this.card_id.longValue();
        r0.name = this.name;
        r0.pos = this.pos.longValue();
        r0.color = this.color;
        r0.on_hago_index = this.on_hago_index.booleanValue();
        r0.cids = Internal.copyOf(this.cids);
        r0.support_custom = this.support_custom.booleanValue();
        r0.icon_url = this.icon_url;
        r0.tab_id = this.tab_id.longValue();
        r0.source = this.source.intValue();
        r0.style = this.style.longValue();
        r0.bottom_message = this.bottom_message.longValue();
        r0.is_fill_by_server = this.is_fill_by_server.booleanValue();
        r0.display_user = this.display_user.longValue();
        r0.module_attribute = this.module_attribute.longValue();
        r0.search_word = Internal.copyOf(this.search_word);
        r0.description = this.description;
        r0.is_special = this.is_special.booleanValue();
        r0.sp_module_type = this.sp_module_type.longValue();
        r0.lang_name = Internal.copyOf(this.lang_name);
        r0.enter_infos = Internal.copyOf(this.enter_infos);
        r0.is_canary = this.is_canary.booleanValue();
        r0.os_type = this.os_type.intValue();
        r0.version = this.version.intValue();
        r0.ab_test_id = this.ab_test_id;
        r0.min_visible_count = this.min_visible_count.intValue();
        r0.max_visible_count = this.max_visible_count.intValue();
        r0.visible_user_type = this.visible_user_type.intValue();
        r0.cover_avatar = Internal.copyOf(this.cover_avatar);
        r0.cover = this.cover;
        r0.icon_msg = Internal.copyOf(this.icon_msg);
        r0.main_title = Internal.copyOf(this.main_title);
        r0.sub_title = Internal.copyOf(this.sub_title);
        r0.filter_cover_channel = this.filter_cover_channel.booleanValue();
        r0.special_key = this.special_key;
        r0.ext = this.ext;
        r0.all_system_version = Internal.copyOf(this.all_system_version);
        r0.jump_url = this.jump_url;
        r0.appname = Internal.copyOf(this.appname);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
