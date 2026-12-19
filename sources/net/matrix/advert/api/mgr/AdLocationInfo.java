package net.matrix.advert.api.mgr;

import android.os.Parcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AdLocationInfo extends AndroidMessage<AdLocationInfo, Builder> {
    public static final ProtoAdapter<AdLocationInfo> ADAPTER = null;
    public static final Parcelable.Creator<AdLocationInfo> CREATOR = null;
    public static final Long DEFAULT_CACHE_NUM = null;
    public static final Integer DEFAULT_CACHE_TIMING = null;
    public static final String DEFAULT_CONTENT_MAPPING_URL = "";
    public static final Long DEFAULT_GROUP_ID = null;
    public static final Boolean DEFAULT_IS_AD_FREE = null;
    public static final Long DEFAULT_LOCATION_ID = null;
    public static final Integer DEFAULT_SCENE_TYPE = null;
    public static final Integer DEFAULT_SHOW_TYPE = null;
    public static final Integer DEFAULT_STATUS = null;
    public static final Long DEFAULT_STRATEGY_ID = null;
    public static final String DEFAULT_STR_VERSION = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long cache_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer cache_timing;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String content_mapping_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long group_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public final Boolean is_ad_free;

    @WireField(adapter = "net.matrix.advert.api.mgr.AdLimitation#ADAPTER", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final AdLimitation limitation;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long location_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer scene_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer show_type;

    @WireField(adapter = "net.matrix.advert.api.mgr.AdSource#ADAPTER", label = WireField.Label.REPEATED, tag = 30)
    public final List<AdSource> source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String str_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long strategy_id;

    public static final class Builder extends Message.Builder<AdLocationInfo, Builder> {
        public long cache_num;
        public int cache_timing;
        public String content_mapping_url;
        public long group_id;
        public boolean is_ad_free;
        public AdLimitation limitation;
        public long location_id;
        public int scene_type;
        public int show_type;
        public List<AdSource> source;
        public int status;
        public String str_version;
        public long strategy_id;

        public Builder() {
            this.source = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AdLocationInfo build() {
            return new AdLocationInfo(Long.valueOf(this.location_id), Integer.valueOf(this.scene_type), Long.valueOf(this.strategy_id), this.content_mapping_url, Long.valueOf(this.cache_num), Integer.valueOf(this.cache_timing), Integer.valueOf(this.status), Long.valueOf(this.group_id), Integer.valueOf(this.show_type), this.str_version, Boolean.valueOf(this.is_ad_free), this.source, this.limitation, super.buildUnknownFields());
        }

        public Builder cache_num(Long r3) {
            this.cache_num = r3.longValue();
            return this;
        }

        public Builder cache_timing(Integer r1) {
            this.cache_timing = r1.intValue();
            return this;
        }

        public Builder content_mapping_url(String r1) {
            this.content_mapping_url = r1;
            return this;
        }

        public Builder group_id(Long r3) {
            this.group_id = r3.longValue();
            return this;
        }

        public Builder is_ad_free(Boolean r1) {
            this.is_ad_free = r1.booleanValue();
            return this;
        }

        public Builder limitation(AdLimitation r1) {
            this.limitation = r1;
            return this;
        }

        public Builder location_id(Long r3) {
            this.location_id = r3.longValue();
            return this;
        }

        public Builder scene_type(Integer r1) {
            this.scene_type = r1.intValue();
            return this;
        }

        public Builder show_type(Integer r1) {
            this.show_type = r1.intValue();
            return this;
        }

        public Builder source(List<AdSource> r1) {
            Internal.checkElementsNotNull(r1);
            this.source = r1;
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }

        public Builder str_version(String r1) {
            this.str_version = r1;
            return this;
        }

        public Builder strategy_id(Long r3) {
            this.strategy_id = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<AdLocationInfo> r0 = ProtoAdapter.newMessageAdapter(AdLocationInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LOCATION_ID = 0L;
        DEFAULT_SCENE_TYPE = 0;
        DEFAULT_STRATEGY_ID = 0L;
        DEFAULT_CACHE_NUM = 0L;
        DEFAULT_CACHE_TIMING = 0;
        DEFAULT_STATUS = 0;
        DEFAULT_GROUP_ID = 0L;
        DEFAULT_SHOW_TYPE = 0;
        DEFAULT_IS_AD_FREE = Boolean.FALSE;
    }

    public AdLocationInfo(Long r16, Integer r17, Long r18, String r19, Long r20, Integer r21, Integer r22, Long r23, Integer r24, String r25, Boolean r26, List<AdSource> r27, AdLimitation r28) {
        this(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, ByteString.EMPTY);
    }

    public AdLocationInfo(Long r2, Integer r3, Long r4, String r5, Long r6, Integer r7, Integer r8, Long r9, Integer r10, String r11, Boolean r12, List<AdSource> r13, AdLimitation r14, ByteString r15) {
        super(ADAPTER, r15);
        this.location_id = r2;
        this.scene_type = r3;
        this.strategy_id = r4;
        this.content_mapping_url = r5;
        this.cache_num = r6;
        this.cache_timing = r7;
        this.status = r8;
        this.group_id = r9;
        this.show_type = r10;
        this.str_version = r11;
        this.is_ad_free = r12;
        this.source = Internal.immutableCopyOf("source", r13);
        this.limitation = r14;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AdLocationInfo) == true) goto L8;
        return false;
    L8:
        AdLocationInfo r6 = (AdLocationInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L37:
        return false;
    L11:
        if (Internal.equals(this.location_id, r6.location_id) == false) goto L37;
        if (Internal.equals(this.scene_type, r6.scene_type) == false) goto L37;
        if (Internal.equals(this.strategy_id, r6.strategy_id) == false) goto L37;
        if (Internal.equals(this.content_mapping_url, r6.content_mapping_url) == false) goto L37;
        if (Internal.equals(this.cache_num, r6.cache_num) == false) goto L37;
        if (Internal.equals(this.cache_timing, r6.cache_timing) == false) goto L37;
        if (Internal.equals(this.status, r6.status) == false) goto L37;
        if (Internal.equals(this.group_id, r6.group_id) == false) goto L37;
        if (Internal.equals(this.show_type, r6.show_type) == false) goto L37;
        if (Internal.equals(this.str_version, r6.str_version) == false) goto L37;
        if (Internal.equals(this.is_ad_free, r6.is_ad_free) == false) goto L37;
        if (this.source.equals(r6.source) == false) goto L37;
        if (Internal.equals(this.limitation, r6.limitation) == false) goto L37;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L53;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.location_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.scene_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.strategy_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.content_mapping_url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.cache_num;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.cache_timing;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.status;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.group_id;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Integer r27 = this.show_type;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.str_version;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Boolean r33 = this.is_ad_free;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (((r32 + r34) * 37) + this.source.hashCode()) * 37;
        AdLimitation r36 = this.limitation;
        if (r36 == null) goto L51;
        r3 = r36.hashCode();
    L51:
        int r37 = r35 + r3;
        this.hashCode = r37;
        return r37;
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
    L53:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.location_id = this.location_id.longValue();
        r0.scene_type = this.scene_type.intValue();
        r0.strategy_id = this.strategy_id.longValue();
        r0.content_mapping_url = this.content_mapping_url;
        r0.cache_num = this.cache_num.longValue();
        r0.cache_timing = this.cache_timing.intValue();
        r0.status = this.status.intValue();
        r0.group_id = this.group_id.longValue();
        r0.show_type = this.show_type.intValue();
        r0.str_version = this.str_version;
        r0.is_ad_free = this.is_ad_free.booleanValue();
        r0.source = Internal.copyOf(this.source);
        r0.limitation = this.limitation;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
