package net.ihago.money.api.giftwall;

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
public final class MgrCard extends AndroidMessage<MgrCard, Builder> {
    public static final ProtoAdapter<MgrCard> ADAPTER = null;
    public static final Parcelable.Creator<MgrCard> CREATOR = null;
    public static final Long DEFAULT_ADD_TIME = null;
    public static final String DEFAULT_CARD_CORNER = "";
    public static final Long DEFAULT_CARD_ID = null;
    public static final String DEFAULT_CORNER_TXT_COLOR = "";
    public static final String DEFAULT_DETAIL = "";
    public static final String DEFAULT_EDITER = "";
    public static final Long DEFAULT_END_TIME = null;
    public static final String DEFAULT_GIFT_FRAME = "";
    public static final String DEFAULT_NAME = "";
    public static final Long DEFAULT_START_TIME = null;
    public static final Integer DEFAULT_STATUS = null;
    public static final Long DEFAULT_TAB_ID = null;
    public static final Long DEFAULT_UPDATE_TIME = null;
    public static final Long DEFAULT_VALID_TIME = null;
    public static final Long DEFAULT_WEIGHT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Long add_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 4)
    public final List<String> apps;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String card_corner;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long card_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 16)
    public final String corner_txt_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final String detail;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 18)
    public final String editer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long end_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String gift_frame;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final Map<String, String> langs;

    @WireField(adapter = "net.ihago.money.api.giftwall.Resource#ADAPTER", tag = 12)
    public final Resource litup_bg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "net.ihago.money.api.giftwall.Resource#ADAPTER", tag = 13)
    public final Resource nolitup_bg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 20)
    public final List<Long> prop_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 6)
    public final List<String> regions;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long start_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long tab_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 23)
    public final Long update_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long valid_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long weight;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 21)
    public final List<Long> white_list;

    public static final class Builder extends Message.Builder<MgrCard, Builder> {
        public long add_time;
        public List<String> apps;
        public String card_corner;
        public long card_id;
        public String corner_txt_color;
        public String detail;
        public String editer;
        public long end_time;
        public String gift_frame;
        public Map<String, String> langs;
        public Resource litup_bg;
        public String name;
        public Resource nolitup_bg;
        public List<Long> prop_ids;
        public List<String> regions;
        public long start_time;
        public int status;
        public long tab_id;
        public long update_time;
        public long valid_time;
        public long weight;
        public List<Long> white_list;

        public Builder() {
            this.langs = Internal.newMutableMap();
            this.apps = Internal.newMutableList();
            this.regions = Internal.newMutableList();
            this.prop_ids = Internal.newMutableList();
            this.white_list = Internal.newMutableList();
        }

        public Builder add_time(Long r3) {
            this.add_time = r3.longValue();
            return this;
        }

        public Builder apps(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.apps = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MgrCard build() {
            return new MgrCard(this, super.buildUnknownFields());
        }

        public Builder card_corner(String r1) {
            this.card_corner = r1;
            return this;
        }

        public Builder card_id(Long r3) {
            this.card_id = r3.longValue();
            return this;
        }

        public Builder corner_txt_color(String r1) {
            this.corner_txt_color = r1;
            return this;
        }

        public Builder detail(String r1) {
            this.detail = r1;
            return this;
        }

        public Builder editer(String r1) {
            this.editer = r1;
            return this;
        }

        public Builder end_time(Long r3) {
            this.end_time = r3.longValue();
            return this;
        }

        public Builder gift_frame(String r1) {
            this.gift_frame = r1;
            return this;
        }

        public Builder langs(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.langs = r1;
            return this;
        }

        public Builder litup_bg(Resource r1) {
            this.litup_bg = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder nolitup_bg(Resource r1) {
            this.nolitup_bg = r1;
            return this;
        }

        public Builder prop_ids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.prop_ids = r1;
            return this;
        }

        public Builder regions(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.regions = r1;
            return this;
        }

        public Builder start_time(Long r3) {
            this.start_time = r3.longValue();
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }

        public Builder tab_id(Long r3) {
            this.tab_id = r3.longValue();
            return this;
        }

        public Builder update_time(Long r3) {
            this.update_time = r3.longValue();
            return this;
        }

        public Builder valid_time(Long r3) {
            this.valid_time = r3.longValue();
            return this;
        }

        public Builder weight(Long r3) {
            this.weight = r3.longValue();
            return this;
        }

        public Builder white_list(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.white_list = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<MgrCard> r0 = ProtoAdapter.newMessageAdapter(MgrCard.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CARD_ID = 0L;
        DEFAULT_STATUS = 0;
        DEFAULT_TAB_ID = 0L;
        DEFAULT_START_TIME = 0L;
        DEFAULT_END_TIME = 0L;
        DEFAULT_VALID_TIME = 0L;
        DEFAULT_WEIGHT = 0L;
        DEFAULT_ADD_TIME = 0L;
        DEFAULT_UPDATE_TIME = 0L;
    }

    public MgrCard(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.card_id = Long.valueOf(r3.card_id);
        this.name = r3.name;
        this.langs = Internal.immutableCopyOf("langs", r3.langs);
        this.apps = Internal.immutableCopyOf("apps", r3.apps);
        this.status = Integer.valueOf(r3.status);
        this.regions = Internal.immutableCopyOf("regions", r3.regions);
        this.tab_id = Long.valueOf(r3.tab_id);
        this.start_time = Long.valueOf(r3.start_time);
        this.end_time = Long.valueOf(r3.end_time);
        this.valid_time = Long.valueOf(r3.valid_time);
        this.weight = Long.valueOf(r3.weight);
        this.litup_bg = r3.litup_bg;
        this.nolitup_bg = r3.nolitup_bg;
        this.gift_frame = r3.gift_frame;
        this.card_corner = r3.card_corner;
        this.corner_txt_color = r3.corner_txt_color;
        this.editer = r3.editer;
        this.detail = r3.detail;
        this.prop_ids = Internal.immutableCopyOf("prop_ids", r3.prop_ids);
        this.white_list = Internal.immutableCopyOf("white_list", r3.white_list);
        this.add_time = Long.valueOf(r3.add_time);
        this.update_time = Long.valueOf(r3.update_time);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MgrCard) == true) goto L8;
        return false;
    L8:
        MgrCard r6 = (MgrCard) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L55:
        return false;
    L11:
        if (Internal.equals(this.card_id, r6.card_id) == false) goto L55;
        if (Internal.equals(this.name, r6.name) == false) goto L55;
        if (this.langs.equals(r6.langs) == false) goto L55;
        if (this.apps.equals(r6.apps) == false) goto L55;
        if (Internal.equals(this.status, r6.status) == false) goto L55;
        if (this.regions.equals(r6.regions) == false) goto L55;
        if (Internal.equals(this.tab_id, r6.tab_id) == false) goto L55;
        if (Internal.equals(this.start_time, r6.start_time) == false) goto L55;
        if (Internal.equals(this.end_time, r6.end_time) == false) goto L55;
        if (Internal.equals(this.valid_time, r6.valid_time) == false) goto L55;
        if (Internal.equals(this.weight, r6.weight) == false) goto L55;
        if (Internal.equals(this.litup_bg, r6.litup_bg) == false) goto L55;
        if (Internal.equals(this.nolitup_bg, r6.nolitup_bg) == false) goto L55;
        if (Internal.equals(this.gift_frame, r6.gift_frame) == false) goto L55;
        if (Internal.equals(this.card_corner, r6.card_corner) == false) goto L55;
        if (Internal.equals(this.corner_txt_color, r6.corner_txt_color) == false) goto L55;
        if (Internal.equals(this.editer, r6.editer) == false) goto L55;
        if (Internal.equals(this.detail, r6.detail) == false) goto L55;
        if (this.prop_ids.equals(r6.prop_ids) == false) goto L55;
        if (this.white_list.equals(r6.white_list) == false) goto L55;
        if (Internal.equals(this.add_time, r6.add_time) == false) goto L55;
        if (Internal.equals(this.update_time, r6.update_time) == false) goto L55;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L73;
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
        int r8 = (((((r5 + r7) * 37) + this.langs.hashCode()) * 37) + this.apps.hashCode()) * 37;
        Integer r9 = this.status;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.regions.hashCode()) * 37;
        Long r12 = this.tab_id;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.start_time;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.end_time;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.valid_time;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.weight;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Resource r27 = this.litup_bg;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Resource r30 = this.nolitup_bg;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.gift_frame;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.card_corner;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        String r39 = this.corner_txt_color;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        String r42 = this.editer;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        String r45 = this.detail;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (((((r44 + r46) * 37) + this.prop_ids.hashCode()) * 37) + this.white_list.hashCode()) * 37;
        Long r48 = this.add_time;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        Long r51 = this.update_time;
        if (r51 == null) goto L71;
        r3 = r51.hashCode();
    L71:
        int r52 = r50 + r3;
        this.hashCode = r52;
        return r52;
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
    L73:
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
        r0.langs = Internal.copyOf(this.langs);
        r0.apps = Internal.copyOf(this.apps);
        r0.status = this.status.intValue();
        r0.regions = Internal.copyOf(this.regions);
        r0.tab_id = this.tab_id.longValue();
        r0.start_time = this.start_time.longValue();
        r0.end_time = this.end_time.longValue();
        r0.valid_time = this.valid_time.longValue();
        r0.weight = this.weight.longValue();
        r0.litup_bg = this.litup_bg;
        r0.nolitup_bg = this.nolitup_bg;
        r0.gift_frame = this.gift_frame;
        r0.card_corner = this.card_corner;
        r0.corner_txt_color = this.corner_txt_color;
        r0.editer = this.editer;
        r0.detail = this.detail;
        r0.prop_ids = Internal.copyOf(this.prop_ids);
        r0.white_list = Internal.copyOf(this.white_list);
        r0.add_time = this.add_time.longValue();
        r0.update_time = this.update_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
