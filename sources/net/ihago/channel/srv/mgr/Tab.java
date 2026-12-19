package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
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

/* JADX INFO: loaded from: classes11.dex */
public final class Tab extends AndroidMessage<Tab, Builder> {
    public static final ProtoAdapter<Tab> ADAPTER = null;
    public static final Parcelable.Creator<Tab> CREATOR = null;
    public static final String DEFAULT_AB_TEST_ID = "";
    public static final Long DEFAULT_CANARY_NUM = null;
    public static final Long DEFAULT_CANARY_UID = null;
    public static final String DEFAULT_COLOR = "";
    public static final String DEFAULT_COUNTRY = "";
    public static final String DEFAULT_END_COLOR = "";
    public static final Boolean DEFAULT_IS_CANARY = null;
    public static final Boolean DEFAULT_IS_DEFAULT = null;
    public static final Long DEFAULT_MIN_CHANNEL_COUNT = null;
    public static final Integer DEFAULT_OS_TYPE = null;
    public static final Long DEFAULT_POS = null;
    public static final Long DEFAULT_RREC_TAG_ID = null;
    public static final Integer DEFAULT_SOURCE = null;
    public static final String DEFAULT_SPECIAL_KEY = "";
    public static final String DEFAULT_TAB_COVER = "";
    public static final String DEFAULT_TAB_ICON = "";
    public static final Long DEFAULT_TAB_ID = null;
    public static final Integer DEFAULT_TOP_TAB_TYPE = null;
    public static final Integer DEFAULT_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String ab_test_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 15)
    public final List<String> all_system_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long canary_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long canary_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 18)
    public final String color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 17)
    public final String country;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final String end_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public final Boolean is_canary;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public final Boolean is_default;

    @WireField(adapter = "net.ihago.channel.srv.mgr.SupportLang#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final Map<String, SupportLang> lang;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 21)
    public final Long min_channel_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final Map<String, String> name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer os_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long pos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 20)
    public final Long rrec_tag_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final String special_key;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String tab_cover;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String tab_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long tab_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 16)
    public final Integer top_tab_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer version;

    public static final class Builder extends Message.Builder<Tab, Builder> {
        public String ab_test_id;
        public List<String> all_system_version;
        public long canary_num;
        public long canary_uid;
        public String color;
        public String country;
        public String end_color;
        public boolean is_canary;
        public boolean is_default;
        public Map<String, SupportLang> lang;
        public long min_channel_count;
        public Map<String, String> name;
        public int os_type;
        public long pos;
        public long rrec_tag_id;
        public int source;
        public String special_key;
        public String tab_cover;
        public String tab_icon;
        public long tab_id;
        public int top_tab_type;
        public int version;

        public Builder() {
            this.lang = Internal.newMutableMap();
            this.name = Internal.newMutableMap();
            this.all_system_version = Internal.newMutableList();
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

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Tab build() {
            return new Tab(this, super.buildUnknownFields());
        }

        public Builder canary_num(Long r3) {
            this.canary_num = r3.longValue();
            return this;
        }

        public Builder canary_uid(Long r3) {
            this.canary_uid = r3.longValue();
            return this;
        }

        public Builder color(String r1) {
            this.color = r1;
            return this;
        }

        public Builder country(String r1) {
            this.country = r1;
            return this;
        }

        public Builder end_color(String r1) {
            this.end_color = r1;
            return this;
        }

        public Builder is_canary(Boolean r1) {
            this.is_canary = r1.booleanValue();
            return this;
        }

        public Builder is_default(Boolean r1) {
            this.is_default = r1.booleanValue();
            return this;
        }

        public Builder lang(Map<String, SupportLang> r1) {
            Internal.checkElementsNotNull(r1);
            this.lang = r1;
            return this;
        }

        public Builder min_channel_count(Long r3) {
            this.min_channel_count = r3.longValue();
            return this;
        }

        public Builder name(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.name = r1;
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

        public Builder rrec_tag_id(Long r3) {
            this.rrec_tag_id = r3.longValue();
            return this;
        }

        public Builder source(Integer r1) {
            this.source = r1.intValue();
            return this;
        }

        public Builder special_key(String r1) {
            this.special_key = r1;
            return this;
        }

        public Builder tab_cover(String r1) {
            this.tab_cover = r1;
            return this;
        }

        public Builder tab_icon(String r1) {
            this.tab_icon = r1;
            return this;
        }

        public Builder tab_id(Long r3) {
            this.tab_id = r3.longValue();
            return this;
        }

        public Builder top_tab_type(Integer r1) {
            this.top_tab_type = r1.intValue();
            return this;
        }

        public Builder version(Integer r1) {
            this.version = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<Tab> r0 = ProtoAdapter.newMessageAdapter(Tab.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TAB_ID = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_IS_CANARY = r1;
        DEFAULT_CANARY_UID = 0L;
        DEFAULT_CANARY_NUM = 0L;
        DEFAULT_IS_DEFAULT = r1;
        DEFAULT_SOURCE = 0;
        DEFAULT_POS = 0L;
        DEFAULT_OS_TYPE = 0;
        DEFAULT_VERSION = 0;
        DEFAULT_TOP_TAB_TYPE = 0;
        DEFAULT_RREC_TAG_ID = 0L;
        DEFAULT_MIN_CHANNEL_COUNT = 0L;
    }

    public Tab(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.tab_id = Long.valueOf(r3.tab_id);
        this.lang = Internal.immutableCopyOf("lang", r3.lang);
        this.name = Internal.immutableCopyOf("name", r3.name);
        this.tab_icon = r3.tab_icon;
        this.tab_cover = r3.tab_cover;
        this.is_canary = Boolean.valueOf(r3.is_canary);
        this.canary_uid = Long.valueOf(r3.canary_uid);
        this.canary_num = Long.valueOf(r3.canary_num);
        this.is_default = Boolean.valueOf(r3.is_default);
        this.source = Integer.valueOf(r3.source);
        this.pos = Long.valueOf(r3.pos);
        this.os_type = Integer.valueOf(r3.os_type);
        this.version = Integer.valueOf(r3.version);
        this.ab_test_id = r3.ab_test_id;
        this.all_system_version = Internal.immutableCopyOf("all_system_version", r3.all_system_version);
        this.top_tab_type = Integer.valueOf(r3.top_tab_type);
        this.country = r3.country;
        this.color = r3.color;
        this.end_color = r3.end_color;
        this.rrec_tag_id = Long.valueOf(r3.rrec_tag_id);
        this.min_channel_count = Long.valueOf(r3.min_channel_count);
        this.special_key = r3.special_key;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Tab) == true) goto L8;
        return false;
    L8:
        Tab r6 = (Tab) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L55:
        return false;
    L11:
        if (Internal.equals(this.tab_id, r6.tab_id) == false) goto L55;
        if (this.lang.equals(r6.lang) == false) goto L55;
        if (this.name.equals(r6.name) == false) goto L55;
        if (Internal.equals(this.tab_icon, r6.tab_icon) == false) goto L55;
        if (Internal.equals(this.tab_cover, r6.tab_cover) == false) goto L55;
        if (Internal.equals(this.is_canary, r6.is_canary) == false) goto L55;
        if (Internal.equals(this.canary_uid, r6.canary_uid) == false) goto L55;
        if (Internal.equals(this.canary_num, r6.canary_num) == false) goto L55;
        if (Internal.equals(this.is_default, r6.is_default) == false) goto L55;
        if (Internal.equals(this.source, r6.source) == false) goto L55;
        if (Internal.equals(this.pos, r6.pos) == false) goto L55;
        if (Internal.equals(this.os_type, r6.os_type) == false) goto L55;
        if (Internal.equals(this.version, r6.version) == false) goto L55;
        if (Internal.equals(this.ab_test_id, r6.ab_test_id) == false) goto L55;
        if (this.all_system_version.equals(r6.all_system_version) == false) goto L55;
        if (Internal.equals(this.top_tab_type, r6.top_tab_type) == false) goto L55;
        if (Internal.equals(this.country, r6.country) == false) goto L55;
        if (Internal.equals(this.color, r6.color) == false) goto L55;
        if (Internal.equals(this.end_color, r6.end_color) == false) goto L55;
        if (Internal.equals(this.rrec_tag_id, r6.rrec_tag_id) == false) goto L55;
        if (Internal.equals(this.min_channel_count, r6.min_channel_count) == false) goto L55;
        if (Internal.equals(this.special_key, r6.special_key) == false) goto L55;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L81;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.tab_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((((r1 + r4) * 37) + this.lang.hashCode()) * 37) + this.name.hashCode()) * 37;
        String r6 = this.tab_icon;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.tab_cover;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.is_canary;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.canary_uid;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.canary_num;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Boolean r21 = this.is_default;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.source;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.pos;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Integer r30 = this.os_type;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Integer r33 = this.version;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.ab_test_id;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (((r35 + r37) * 37) + this.all_system_version.hashCode()) * 37;
        Integer r39 = this.top_tab_type;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        String r42 = this.country;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        String r45 = this.color;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        String r48 = this.end_color;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        Long r51 = this.rrec_tag_id;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        Long r54 = this.min_channel_count;
        if (r54 == null) goto L75;
        int r55 = r54.hashCode();
    L76:
        int r56 = (r53 + r55) * 37;
        String r57 = this.special_key;
        if (r57 == null) goto L79;
        r3 = r57.hashCode();
    L79:
        int r58 = r56 + r3;
        this.hashCode = r58;
        return r58;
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
    L81:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.tab_id = this.tab_id.longValue();
        r0.lang = Internal.copyOf(this.lang);
        r0.name = Internal.copyOf(this.name);
        r0.tab_icon = this.tab_icon;
        r0.tab_cover = this.tab_cover;
        r0.is_canary = this.is_canary.booleanValue();
        r0.canary_uid = this.canary_uid.longValue();
        r0.canary_num = this.canary_num.longValue();
        r0.is_default = this.is_default.booleanValue();
        r0.source = this.source.intValue();
        r0.pos = this.pos.longValue();
        r0.os_type = this.os_type.intValue();
        r0.version = this.version.intValue();
        r0.ab_test_id = this.ab_test_id;
        r0.all_system_version = Internal.copyOf(this.all_system_version);
        r0.top_tab_type = this.top_tab_type.intValue();
        r0.country = this.country;
        r0.color = this.color;
        r0.end_color = this.end_color;
        r0.rrec_tag_id = this.rrec_tag_id.longValue();
        r0.min_channel_count = this.min_channel_count.longValue();
        r0.special_key = this.special_key;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
