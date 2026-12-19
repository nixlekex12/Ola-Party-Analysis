package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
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

/* JADX INFO: loaded from: classes11.dex */
public final class Medal2DExtend extends AndroidMessage<Medal2DExtend, Builder> {
    public static final ProtoAdapter<Medal2DExtend> ADAPTER = null;
    public static final Parcelable.Creator<Medal2DExtend> CREATOR = null;
    public static final String DEFAULT_ACTIVITY_URL = "";
    public static final Long DEFAULT_ALL_ACTIVITY_END_TIME = null;
    public static final String DEFAULT_DIY_BG_ICON = "";
    public static final String DEFAULT_DIY_COLOR = "";
    public static final String DEFAULT_DIY_LEFT_ICON = "";
    public static final Long DEFAULT_END_TIME = null;
    public static final ExpireType2D DEFAULT_EXPIRE_TYPE = null;
    public static final Long DEFAULT_HEIGHT = null;
    public static final Long DEFAULT_IS_ALL_COUNTRY = null;
    public static final Boolean DEFAULT_IS_PRIVILEGE_TYPE_COVER = null;
    public static final Long DEFAULT_IS_WHITELIST = null;
    public static final Medal2DLocation DEFAULT_LOCATION = null;
    public static final Long DEFAULT_PRIVILEGE_TYPE = null;
    public static final Long DEFAULT_SHOW_ORDER = null;
    public static final Long DEFAULT_START_TIME = null;
    public static final String DEFAULT_TEXT_LOCATION = "";
    public static final String DEFAULT_URI = "";
    public static final String DEFAULT_URL = "";
    public static final String DEFAULT_URL_H5 = "";
    public static final String DEFAULT_URL_POPUP = "";
    public static final Long DEFAULT_VALID_SECS = null;
    public static final String DEFAULT_WHITELIST_UID = "";
    public static final Long DEFAULT_WIDTH = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _expire_type_value;
    private int _location_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final Map<String, Long> activity_end_times;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 20)
    public final String activity_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 17)
    public final Long all_activity_end_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final Map<String, String> descriptions;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 23)
    public final String diy_bg_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = AvailableCode.ERROR_ON_ACTIVITY_RESULT)
    public final String diy_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 24)
    public final String diy_left_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long end_time;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.ExpireType2D#ADAPTER", tag = 4)
    public final ExpireType2D expire_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long height;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 16)
    public final Long is_all_country;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = AvailableCode.ERROR_NO_ACTIVITY)
    public final Boolean is_privilege_type_cover;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 18)
    public final Long is_whitelist;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.Medal2DLocation#ADAPTER", tag = 5)
    public final Medal2DLocation location;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long privilege_type;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.Resource#ADAPTER", label = WireField.Label.REPEATED, tag = 21)
    public final List<Resource> resources;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long show_order;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long start_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final String text_location;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String uri;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String url_h5;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String url_popup;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long valid_secs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final String whitelist_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long width;

    public static final class Builder extends Message.Builder<Medal2DExtend, Builder> {
        private int _expire_type_value;
        private int _location_value;
        public Map<String, Long> activity_end_times;
        public String activity_url;
        public long all_activity_end_time;
        public Map<String, String> descriptions;
        public String diy_bg_icon;
        public String diy_color;
        public String diy_left_icon;
        public long end_time;
        public ExpireType2D expire_type;
        public long height;
        public long is_all_country;
        public boolean is_privilege_type_cover;
        public long is_whitelist;
        public Medal2DLocation location;
        public long privilege_type;
        public List<Resource> resources;
        public long show_order;
        public long start_time;
        public String text_location;
        public String uri;
        public String url;
        public String url_h5;
        public String url_popup;
        public long valid_secs;
        public String whitelist_uid;
        public long width;

        public Builder() {
            this.descriptions = Internal.newMutableMap();
            this.activity_end_times = Internal.newMutableMap();
            this.resources = Internal.newMutableList();
        }

        static /* synthetic */ int access$000(Builder r0) {
            return r0._expire_type_value;
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._expire_type_value = r1;
            return r1;
        }

        static /* synthetic */ int access$100(Builder r0) {
            return r0._location_value;
        }

        static /* synthetic */ int access$102(Builder r0, int r1) {
            r0._location_value = r1;
            return r1;
        }

        public Builder activity_end_times(Map<String, Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.activity_end_times = r1;
            return this;
        }

        public Builder activity_url(String r1) {
            this.activity_url = r1;
            return this;
        }

        public Builder all_activity_end_time(Long r3) {
            this.all_activity_end_time = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Medal2DExtend build() {
            return new Medal2DExtend(this, super.buildUnknownFields());
        }

        public Builder descriptions(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.descriptions = r1;
            return this;
        }

        public Builder diy_bg_icon(String r1) {
            this.diy_bg_icon = r1;
            return this;
        }

        public Builder diy_color(String r1) {
            this.diy_color = r1;
            return this;
        }

        public Builder diy_left_icon(String r1) {
            this.diy_left_icon = r1;
            return this;
        }

        public Builder end_time(Long r3) {
            this.end_time = r3.longValue();
            return this;
        }

        public Builder expire_type(ExpireType2D r2) {
            this.expire_type = r2;
            if (r2 == ExpireType2D.UNRECOGNIZED) goto L5;
            this._expire_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder height(Long r3) {
            this.height = r3.longValue();
            return this;
        }

        public Builder is_all_country(Long r3) {
            this.is_all_country = r3.longValue();
            return this;
        }

        public Builder is_privilege_type_cover(Boolean r1) {
            this.is_privilege_type_cover = r1.booleanValue();
            return this;
        }

        public Builder is_whitelist(Long r3) {
            this.is_whitelist = r3.longValue();
            return this;
        }

        public Builder location(Medal2DLocation r2) {
            this.location = r2;
            if (r2 == Medal2DLocation.UNRECOGNIZED) goto L5;
            this._location_value = r2.getValue();
        L5:
            return this;
        }

        public Builder privilege_type(Long r3) {
            this.privilege_type = r3.longValue();
            return this;
        }

        public Builder resources(List<Resource> r1) {
            Internal.checkElementsNotNull(r1);
            this.resources = r1;
            return this;
        }

        public Builder show_order(Long r3) {
            this.show_order = r3.longValue();
            return this;
        }

        public Builder start_time(Long r3) {
            this.start_time = r3.longValue();
            return this;
        }

        public Builder text_location(String r1) {
            this.text_location = r1;
            return this;
        }

        public Builder uri(String r1) {
            this.uri = r1;
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }

        public Builder url_h5(String r1) {
            this.url_h5 = r1;
            return this;
        }

        public Builder url_popup(String r1) {
            this.url_popup = r1;
            return this;
        }

        public Builder valid_secs(Long r3) {
            this.valid_secs = r3.longValue();
            return this;
        }

        public Builder whitelist_uid(String r1) {
            this.whitelist_uid = r1;
            return this;
        }

        public Builder width(Long r3) {
            this.width = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<Medal2DExtend> r0 = ProtoAdapter.newMessageAdapter(Medal2DExtend.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SHOW_ORDER = 0L;
        DEFAULT_PRIVILEGE_TYPE = 0L;
        DEFAULT_IS_PRIVILEGE_TYPE_COVER = Boolean.FALSE;
        DEFAULT_EXPIRE_TYPE = ExpireType2D.ExpireType2DNone;
        DEFAULT_LOCATION = Medal2DLocation.Medal2DLocationNone;
        DEFAULT_VALID_SECS = 0L;
        DEFAULT_HEIGHT = 0L;
        DEFAULT_WIDTH = 0L;
        DEFAULT_START_TIME = 0L;
        DEFAULT_END_TIME = 0L;
        DEFAULT_IS_ALL_COUNTRY = 0L;
        DEFAULT_ALL_ACTIVITY_END_TIME = 0L;
        DEFAULT_IS_WHITELIST = 0L;
    }

    public Medal2DExtend(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this._expire_type_value = DEFAULT_EXPIRE_TYPE.getValue();
        this._location_value = DEFAULT_LOCATION.getValue();
        this.descriptions = Internal.immutableCopyOf("descriptions", r3.descriptions);
        this.show_order = Long.valueOf(r3.show_order);
        this.privilege_type = Long.valueOf(r3.privilege_type);
        this.is_privilege_type_cover = Boolean.valueOf(r3.is_privilege_type_cover);
        this.expire_type = r3.expire_type;
        this._expire_type_value = Builder.access$000(r3);
        this.location = r3.location;
        this._location_value = Builder.access$100(r3);
        this.valid_secs = Long.valueOf(r3.valid_secs);
        this.url = r3.url;
        this.height = Long.valueOf(r3.height);
        this.width = Long.valueOf(r3.width);
        this.url_h5 = r3.url_h5;
        this.url_popup = r3.url_popup;
        this.start_time = Long.valueOf(r3.start_time);
        this.end_time = Long.valueOf(r3.end_time);
        this.activity_end_times = Internal.immutableCopyOf("activity_end_times", r3.activity_end_times);
        this.uri = r3.uri;
        this.is_all_country = Long.valueOf(r3.is_all_country);
        this.all_activity_end_time = Long.valueOf(r3.all_activity_end_time);
        this.is_whitelist = Long.valueOf(r3.is_whitelist);
        this.whitelist_uid = r3.whitelist_uid;
        this.activity_url = r3.activity_url;
        this.resources = Internal.immutableCopyOf("resources", r3.resources);
        this.text_location = r3.text_location;
        this.diy_bg_icon = r3.diy_bg_icon;
        this.diy_left_icon = r3.diy_left_icon;
        this.diy_color = r3.diy_color;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Medal2DExtend) == true) goto L8;
        return false;
    L8:
        Medal2DExtend r6 = (Medal2DExtend) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L67:
        return false;
    L11:
        if (this.descriptions.equals(r6.descriptions) == false) goto L67;
        if (Internal.equals(this.show_order, r6.show_order) == false) goto L67;
        if (Internal.equals(this.privilege_type, r6.privilege_type) == false) goto L67;
        if (Internal.equals(this.is_privilege_type_cover, r6.is_privilege_type_cover) == false) goto L67;
        if (Internal.equals(this.expire_type, r6.expire_type) == false) goto L67;
        if (Internal.equals(Integer.valueOf(this._expire_type_value), Integer.valueOf(r6._expire_type_value)) == false) goto L67;
        if (Internal.equals(this.location, r6.location) == false) goto L67;
        if (Internal.equals(Integer.valueOf(this._location_value), Integer.valueOf(r6._location_value)) == false) goto L67;
        if (Internal.equals(this.valid_secs, r6.valid_secs) == false) goto L67;
        if (Internal.equals(this.url, r6.url) == false) goto L67;
        if (Internal.equals(this.height, r6.height) == false) goto L67;
        if (Internal.equals(this.width, r6.width) == false) goto L67;
        if (Internal.equals(this.url_h5, r6.url_h5) == false) goto L67;
        if (Internal.equals(this.url_popup, r6.url_popup) == false) goto L67;
        if (Internal.equals(this.start_time, r6.start_time) == false) goto L67;
        if (Internal.equals(this.end_time, r6.end_time) == false) goto L67;
        if (this.activity_end_times.equals(r6.activity_end_times) == false) goto L67;
        if (Internal.equals(this.uri, r6.uri) == false) goto L67;
        if (Internal.equals(this.is_all_country, r6.is_all_country) == false) goto L67;
        if (Internal.equals(this.all_activity_end_time, r6.all_activity_end_time) == false) goto L67;
        if (Internal.equals(this.is_whitelist, r6.is_whitelist) == false) goto L67;
        if (Internal.equals(this.whitelist_uid, r6.whitelist_uid) == false) goto L67;
        if (Internal.equals(this.activity_url, r6.activity_url) == false) goto L67;
        if (this.resources.equals(r6.resources) == false) goto L67;
        if (Internal.equals(this.text_location, r6.text_location) == false) goto L67;
        if (Internal.equals(this.diy_bg_icon, r6.diy_bg_icon) == false) goto L67;
        if (Internal.equals(this.diy_left_icon, r6.diy_left_icon) == false) goto L67;
        if (Internal.equals(this.diy_color, r6.diy_color) == false) goto L67;
        return true;
    }

    public final int getExpire_typeValue() {
        return this._expire_type_value;
    }

    public final int getLocationValue() {
        return this._location_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L97;
        int r1 = ((unknownFields().hashCode() * 37) + this.descriptions.hashCode()) * 37;
        Long r2 = this.show_order;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.privilege_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.is_privilege_type_cover;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        ExpireType2D r12 = this.expire_type;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this._expire_type_value) * 37;
        Medal2DLocation r15 = this.location;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this._location_value) * 37;
        Long r18 = this.valid_secs;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.url;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.height;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.width;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.url_h5;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.url_popup;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Long r36 = this.start_time;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Long r39 = this.end_time;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (((r38 + r40) * 37) + this.activity_end_times.hashCode()) * 37;
        String r42 = this.uri;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        Long r45 = this.is_all_country;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        Long r48 = this.all_activity_end_time;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        Long r51 = this.is_whitelist;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        String r54 = this.whitelist_uid;
        if (r54 == null) goto L75;
        int r55 = r54.hashCode();
    L76:
        int r56 = (r53 + r55) * 37;
        String r57 = this.activity_url;
        if (r57 == null) goto L79;
        int r58 = r57.hashCode();
    L80:
        int r59 = (((r56 + r58) * 37) + this.resources.hashCode()) * 37;
        String r60 = this.text_location;
        if (r60 == null) goto L83;
        int r61 = r60.hashCode();
    L84:
        int r62 = (r59 + r61) * 37;
        String r63 = this.diy_bg_icon;
        if (r63 == null) goto L87;
        int r64 = r63.hashCode();
    L88:
        int r65 = (r62 + r64) * 37;
        String r66 = this.diy_left_icon;
        if (r66 == null) goto L91;
        int r67 = r66.hashCode();
    L92:
        int r68 = (r65 + r67) * 37;
        String r69 = this.diy_color;
        if (r69 == null) goto L95;
        r3 = r69.hashCode();
    L95:
        int r70 = r68 + r3;
        this.hashCode = r70;
        return r70;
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
    L97:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.descriptions = Internal.copyOf(this.descriptions);
        r0.show_order = this.show_order.longValue();
        r0.privilege_type = this.privilege_type.longValue();
        r0.is_privilege_type_cover = this.is_privilege_type_cover.booleanValue();
        r0.expire_type = this.expire_type;
        Builder.access$002(r0, this._expire_type_value);
        r0.location = this.location;
        Builder.access$102(r0, this._location_value);
        r0.valid_secs = this.valid_secs.longValue();
        r0.url = this.url;
        r0.height = this.height.longValue();
        r0.width = this.width.longValue();
        r0.url_h5 = this.url_h5;
        r0.url_popup = this.url_popup;
        r0.start_time = this.start_time.longValue();
        r0.end_time = this.end_time.longValue();
        r0.activity_end_times = Internal.copyOf(this.activity_end_times);
        r0.uri = this.uri;
        r0.is_all_country = this.is_all_country.longValue();
        r0.all_activity_end_time = this.all_activity_end_time.longValue();
        r0.is_whitelist = this.is_whitelist.longValue();
        r0.whitelist_uid = this.whitelist_uid;
        r0.activity_url = this.activity_url;
        r0.resources = Internal.copyOf(this.resources);
        r0.text_location = this.text_location;
        r0.diy_bg_icon = this.diy_bg_icon;
        r0.diy_left_icon = this.diy_left_icon;
        r0.diy_color = this.diy_color;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
