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
import commodity.CommodityType;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Commodity extends AndroidMessage<Commodity, Builder> {
    public static final ProtoAdapter<Commodity> ADAPTER = null;
    public static final Parcelable.Creator<Commodity> CREATOR = null;
    public static final Long DEFAULT_COMMODITY_ID = null;
    public static final CommodityType DEFAULT_COMMODITY_TYPE = null;
    public static final Long DEFAULT_CREATE_TIME = null;
    public static final String DEFAULT_CREATOR = "";
    public static final String DEFAULT_DESCRIPTION = "";
    public static final String DEFAULT_EXTEND = "";
    public static final GenderType DEFAULT_GENDER = null;
    public static final Boolean DEFAULT_IS_UGC = null;
    public static final String DEFAULT_NAME = "";
    public static final String DEFAULT_OPERATOR = "";
    public static final Long DEFAULT_SYNC_STATUS = null;
    public static final Long DEFAULT_TAB_ID = null;
    public static final Long DEFAULT_UNIT_SECONDS = null;
    public static final Long DEFAULT_UNIT_VALUE = null;
    public static final Long DEFAULT_UPDATE_TIME = null;
    public static final Long DEFAULT_VALUE = null;
    public static final Long DEFAULT_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _commodity_type_value;
    private int _gender_value;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.CommodityClassifyReference#ADAPTER", tag = AvailableCode.ERROR_ON_ACTIVITY_RESULT)
    public final CommodityClassifyReference classify_reference;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.CommodityExtend#ADAPTER", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final CommodityExtend commodity_extend;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long commodity_id;

    @WireField(adapter = "commodity.CommodityType#ADAPTER", tag = 3)
    public final CommodityType commodity_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long create_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 17)
    public final String creator;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String extend;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.GenderType#ADAPTER", tag = AvailableCode.USER_IGNORE_PREVIOUS_POPUP)
    public final GenderType gender;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.Resource#ADAPTER", tag = 11)
    public final Resource icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 30)
    public final Boolean is_ugc;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.CommodityLabel#ADAPTER", label = WireField.Label.REPEATED, tag = 20)
    public final List<CommodityLabel> labels;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final Map<String, String> languages;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 16)
    public final String operator;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.Version#ADAPTER", tag = AvailableCode.HMS_IS_SPOOF)
    public final Version require_version;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.Resource#ADAPTER", tag = 21)
    public final Resource resource;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 24)
    public final Long sync_status;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.CommoditySystemConfig#ADAPTER", tag = 100)
    public final CommoditySystemConfig system_config;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 18)
    public final Long tab_id;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.UGCInfo#ADAPTER", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final UGCInfo ugc_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long unit_seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final Long unit_value;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.PlatformResource#ADAPTER", tag = AvailableCode.APP_IS_BACKGROUND_OR_LOCKED)
    public final PlatformResource unity_resource;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 15)
    public final Long update_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 23)
    public final Long version;

    public static final class Builder extends Message.Builder<Commodity, Builder> {
        private int _commodity_type_value;
        private int _gender_value;
        public CommodityClassifyReference classify_reference;
        public CommodityExtend commodity_extend;
        public long commodity_id;
        public CommodityType commodity_type;
        public long create_time;
        public String creator;
        public String description;
        public String extend;
        public GenderType gender;
        public Resource icon;
        public boolean is_ugc;
        public List<CommodityLabel> labels;
        public Map<String, String> languages;
        public String name;
        public String operator;
        public Version require_version;
        public Resource resource;
        public long sync_status;
        public CommoditySystemConfig system_config;
        public long tab_id;
        public UGCInfo ugc_info;
        public long unit_seconds;
        public long unit_value;
        public PlatformResource unity_resource;
        public long update_time;
        public long value;
        public long version;

        public Builder() {
            this.languages = Internal.newMutableMap();
            this.labels = Internal.newMutableList();
        }

        static /* synthetic */ int access$000(Builder r0) {
            return r0._commodity_type_value;
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._commodity_type_value = r1;
            return r1;
        }

        static /* synthetic */ int access$100(Builder r0) {
            return r0._gender_value;
        }

        static /* synthetic */ int access$102(Builder r0, int r1) {
            r0._gender_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Commodity build() {
            return new Commodity(this, super.buildUnknownFields());
        }

        public Builder classify_reference(CommodityClassifyReference r1) {
            this.classify_reference = r1;
            return this;
        }

        public Builder commodity_extend(CommodityExtend r1) {
            this.commodity_extend = r1;
            return this;
        }

        public Builder commodity_id(Long r3) {
            this.commodity_id = r3.longValue();
            return this;
        }

        public Builder commodity_type(CommodityType r2) {
            this.commodity_type = r2;
            if (r2 == CommodityType.UNRECOGNIZED) goto L5;
            this._commodity_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder create_time(Long r3) {
            this.create_time = r3.longValue();
            return this;
        }

        public Builder creator(String r1) {
            this.creator = r1;
            return this;
        }

        public Builder description(String r1) {
            this.description = r1;
            return this;
        }

        public Builder extend(String r1) {
            this.extend = r1;
            return this;
        }

        public Builder gender(GenderType r2) {
            this.gender = r2;
            if (r2 == GenderType.UNRECOGNIZED) goto L5;
            this._gender_value = r2.getValue();
        L5:
            return this;
        }

        public Builder icon(Resource r1) {
            this.icon = r1;
            return this;
        }

        public Builder is_ugc(Boolean r1) {
            this.is_ugc = r1.booleanValue();
            return this;
        }

        public Builder labels(List<CommodityLabel> r1) {
            Internal.checkElementsNotNull(r1);
            this.labels = r1;
            return this;
        }

        public Builder languages(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.languages = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder operator(String r1) {
            this.operator = r1;
            return this;
        }

        public Builder require_version(Version r1) {
            this.require_version = r1;
            return this;
        }

        public Builder resource(Resource r1) {
            this.resource = r1;
            return this;
        }

        public Builder sync_status(Long r3) {
            this.sync_status = r3.longValue();
            return this;
        }

        public Builder system_config(CommoditySystemConfig r1) {
            this.system_config = r1;
            return this;
        }

        public Builder tab_id(Long r3) {
            this.tab_id = r3.longValue();
            return this;
        }

        public Builder ugc_info(UGCInfo r1) {
            this.ugc_info = r1;
            return this;
        }

        public Builder unit_seconds(Long r3) {
            this.unit_seconds = r3.longValue();
            return this;
        }

        public Builder unit_value(Long r3) {
            this.unit_value = r3.longValue();
            return this;
        }

        public Builder unity_resource(PlatformResource r1) {
            this.unity_resource = r1;
            return this;
        }

        public Builder update_time(Long r3) {
            this.update_time = r3.longValue();
            return this;
        }

        public Builder value(Long r3) {
            this.value = r3.longValue();
            return this;
        }

        public Builder version(Long r3) {
            this.version = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<Commodity> r0 = ProtoAdapter.newMessageAdapter(Commodity.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_COMMODITY_ID = 0L;
        DEFAULT_COMMODITY_TYPE = CommodityType.CommodityTypeNone;
        DEFAULT_VALUE = 0L;
        DEFAULT_UNIT_SECONDS = 0L;
        DEFAULT_CREATE_TIME = 0L;
        DEFAULT_UPDATE_TIME = 0L;
        DEFAULT_TAB_ID = 0L;
        DEFAULT_UNIT_VALUE = 0L;
        DEFAULT_VERSION = 0L;
        DEFAULT_SYNC_STATUS = 0L;
        DEFAULT_GENDER = GenderType.GenderTypeNone;
        DEFAULT_IS_UGC = Boolean.FALSE;
    }

    public Commodity(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this._commodity_type_value = DEFAULT_COMMODITY_TYPE.getValue();
        this._gender_value = DEFAULT_GENDER.getValue();
        this.commodity_id = Long.valueOf(r3.commodity_id);
        this.commodity_type = r3.commodity_type;
        this._commodity_type_value = Builder.access$000(r3);
        this.value = Long.valueOf(r3.value);
        this.name = r3.name;
        this.unit_seconds = Long.valueOf(r3.unit_seconds);
        this.languages = Internal.immutableCopyOf("languages", r3.languages);
        this.description = r3.description;
        this.icon = r3.icon;
        this.extend = r3.extend;
        this.create_time = Long.valueOf(r3.create_time);
        this.update_time = Long.valueOf(r3.update_time);
        this.operator = r3.operator;
        this.creator = r3.creator;
        this.tab_id = Long.valueOf(r3.tab_id);
        this.unit_value = Long.valueOf(r3.unit_value);
        this.labels = Internal.immutableCopyOf("labels", r3.labels);
        this.resource = r3.resource;
        this.commodity_extend = r3.commodity_extend;
        this.version = Long.valueOf(r3.version);
        this.sync_status = Long.valueOf(r3.sync_status);
        this.classify_reference = r3.classify_reference;
        this.gender = r3.gender;
        this._gender_value = Builder.access$100(r3);
        this.unity_resource = r3.unity_resource;
        this.require_version = r3.require_version;
        this.is_ugc = Boolean.valueOf(r3.is_ugc);
        this.ugc_info = r3.ugc_info;
        this.system_config = r3.system_config;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Commodity) == true) goto L8;
        return false;
    L8:
        Commodity r6 = (Commodity) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L69:
        return false;
    L11:
        if (Internal.equals(this.commodity_id, r6.commodity_id) == false) goto L69;
        if (Internal.equals(this.commodity_type, r6.commodity_type) == false) goto L69;
        if (Internal.equals(Integer.valueOf(this._commodity_type_value), Integer.valueOf(r6._commodity_type_value)) == false) goto L69;
        if (Internal.equals(this.value, r6.value) == false) goto L69;
        if (Internal.equals(this.name, r6.name) == false) goto L69;
        if (Internal.equals(this.unit_seconds, r6.unit_seconds) == false) goto L69;
        if (this.languages.equals(r6.languages) == false) goto L69;
        if (Internal.equals(this.description, r6.description) == false) goto L69;
        if (Internal.equals(this.icon, r6.icon) == false) goto L69;
        if (Internal.equals(this.extend, r6.extend) == false) goto L69;
        if (Internal.equals(this.create_time, r6.create_time) == false) goto L69;
        if (Internal.equals(this.update_time, r6.update_time) == false) goto L69;
        if (Internal.equals(this.operator, r6.operator) == false) goto L69;
        if (Internal.equals(this.creator, r6.creator) == false) goto L69;
        if (Internal.equals(this.tab_id, r6.tab_id) == false) goto L69;
        if (Internal.equals(this.unit_value, r6.unit_value) == false) goto L69;
        if (this.labels.equals(r6.labels) == false) goto L69;
        if (Internal.equals(this.resource, r6.resource) == false) goto L69;
        if (Internal.equals(this.commodity_extend, r6.commodity_extend) == false) goto L69;
        if (Internal.equals(this.version, r6.version) == false) goto L69;
        if (Internal.equals(this.sync_status, r6.sync_status) == false) goto L69;
        if (Internal.equals(this.classify_reference, r6.classify_reference) == false) goto L69;
        if (Internal.equals(this.gender, r6.gender) == false) goto L69;
        if (Internal.equals(Integer.valueOf(this._gender_value), Integer.valueOf(r6._gender_value)) == false) goto L69;
        if (Internal.equals(this.unity_resource, r6.unity_resource) == false) goto L69;
        if (Internal.equals(this.require_version, r6.require_version) == false) goto L69;
        if (Internal.equals(this.is_ugc, r6.is_ugc) == false) goto L69;
        if (Internal.equals(this.ugc_info, r6.ugc_info) == false) goto L69;
        if (Internal.equals(this.system_config, r6.system_config) == false) goto L69;
        return true;
    }

    public final int getCommodity_typeValue() {
        return this._commodity_type_value;
    }

    public final int getGenderValue() {
        return this._gender_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L105;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.commodity_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        CommodityType r6 = this.commodity_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._commodity_type_value) * 37;
        Long r9 = this.value;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.name;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.unit_seconds;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this.languages.hashCode()) * 37;
        String r18 = this.description;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Resource r21 = this.icon;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.extend;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.create_time;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.update_time;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.operator;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.creator;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Long r39 = this.tab_id;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Long r42 = this.unit_value;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (((r41 + r43) * 37) + this.labels.hashCode()) * 37;
        Resource r45 = this.resource;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        CommodityExtend r48 = this.commodity_extend;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        Long r51 = this.version;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        Long r54 = this.sync_status;
        if (r54 == null) goto L75;
        int r55 = r54.hashCode();
    L76:
        int r56 = (r53 + r55) * 37;
        CommodityClassifyReference r57 = this.classify_reference;
        if (r57 == null) goto L79;
        int r58 = r57.hashCode();
    L80:
        int r59 = (r56 + r58) * 37;
        GenderType r60 = this.gender;
        if (r60 == null) goto L83;
        int r61 = r60.hashCode();
    L84:
        int r62 = (((r59 + r61) * 37) + this._gender_value) * 37;
        PlatformResource r63 = this.unity_resource;
        if (r63 == null) goto L87;
        int r64 = r63.hashCode();
    L88:
        int r65 = (r62 + r64) * 37;
        Version r66 = this.require_version;
        if (r66 == null) goto L91;
        int r67 = r66.hashCode();
    L92:
        int r68 = (r65 + r67) * 37;
        Boolean r69 = this.is_ugc;
        if (r69 == null) goto L95;
        int r70 = r69.hashCode();
    L96:
        int r71 = (r68 + r70) * 37;
        UGCInfo r72 = this.ugc_info;
        if (r72 == null) goto L99;
        int r73 = r72.hashCode();
    L100:
        int r74 = (r71 + r73) * 37;
        CommoditySystemConfig r75 = this.system_config;
        if (r75 == null) goto L103;
        r3 = r75.hashCode();
    L103:
        int r76 = r74 + r3;
        this.hashCode = r76;
        return r76;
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
    L105:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.commodity_id = this.commodity_id.longValue();
        r0.commodity_type = this.commodity_type;
        Builder.access$002(r0, this._commodity_type_value);
        r0.value = this.value.longValue();
        r0.name = this.name;
        r0.unit_seconds = this.unit_seconds.longValue();
        r0.languages = Internal.copyOf(this.languages);
        r0.description = this.description;
        r0.icon = this.icon;
        r0.extend = this.extend;
        r0.create_time = this.create_time.longValue();
        r0.update_time = this.update_time.longValue();
        r0.operator = this.operator;
        r0.creator = this.creator;
        r0.tab_id = this.tab_id.longValue();
        r0.unit_value = this.unit_value.longValue();
        r0.labels = Internal.copyOf(this.labels);
        r0.resource = this.resource;
        r0.commodity_extend = this.commodity_extend;
        r0.version = this.version.longValue();
        r0.sync_status = this.sync_status.longValue();
        r0.classify_reference = this.classify_reference;
        r0.gender = this.gender;
        Builder.access$102(r0, this._gender_value);
        r0.unity_resource = this.unity_resource;
        r0.require_version = this.require_version;
        r0.is_ugc = this.is_ugc.booleanValue();
        r0.ugc_info = this.ugc_info;
        r0.system_config = this.system_config;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
