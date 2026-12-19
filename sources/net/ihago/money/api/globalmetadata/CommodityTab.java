package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import commodity.CommodityType;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CommodityTab extends AndroidMessage<CommodityTab, Builder> {
    public static final ProtoAdapter<CommodityTab> ADAPTER = null;
    public static final Parcelable.Creator<CommodityTab> CREATOR = null;
    public static final CommodityType DEFAULT_COMMODITY_TYPE = null;
    public static final Long DEFAULT_CREATE_TIME = null;
    public static final String DEFAULT_CREATOR = "";
    public static final String DEFAULT_ICON = "";
    public static final String DEFAULT_ICON_SELECT = "";
    public static final Long DEFAULT_ID = null;
    public static final String DEFAULT_NAME = "";
    public static final String DEFAULT_OPERATOR = "";
    public static final Long DEFAULT_PARENT_ID = null;
    public static final Boolean DEFAULT_SHOW = null;
    public static final Long DEFAULT_SYNC_STATUS = null;
    public static final Long DEFAULT_UPDATE_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _commodity_type_value;

    @WireField(adapter = "commodity.CommodityType#ADAPTER", tag = 6)
    public final CommodityType commodity_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long create_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String creator;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.TabFlag#ADAPTER", tag = 14)
    public final TabFlag flag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String icon_select;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final Map<String, String> languages;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String operator;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long parent_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean show;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long sync_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long update_time;

    public static final class Builder extends Message.Builder<CommodityTab, Builder> {
        private int _commodity_type_value;
        public CommodityType commodity_type;
        public long create_time;
        public String creator;
        public TabFlag flag;
        public String icon;
        public String icon_select;
        public long id;
        public Map<String, String> languages;
        public String name;
        public String operator;
        public long parent_id;
        public boolean show;
        public long sync_status;
        public long update_time;

        public Builder() {
            this.languages = Internal.newMutableMap();
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._commodity_type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CommodityTab build() {
            return new CommodityTab(Long.valueOf(this.id), this.name, this.icon, this.languages, Long.valueOf(this.parent_id), this.commodity_type, this._commodity_type_value, Long.valueOf(this.create_time), Long.valueOf(this.update_time), this.creator, this.operator, Boolean.valueOf(this.show), Long.valueOf(this.sync_status), this.icon_select, this.flag, super.buildUnknownFields());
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

        public Builder flag(TabFlag r1) {
            this.flag = r1;
            return this;
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder icon_select(String r1) {
            this.icon_select = r1;
            return this;
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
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

        public Builder parent_id(Long r3) {
            this.parent_id = r3.longValue();
            return this;
        }

        public Builder show(Boolean r1) {
            this.show = r1.booleanValue();
            return this;
        }

        public Builder sync_status(Long r3) {
            this.sync_status = r3.longValue();
            return this;
        }

        public Builder update_time(Long r3) {
            this.update_time = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CommodityTab> r0 = ProtoAdapter.newMessageAdapter(CommodityTab.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_PARENT_ID = 0L;
        DEFAULT_COMMODITY_TYPE = CommodityType.CommodityTypeNone;
        DEFAULT_CREATE_TIME = 0L;
        DEFAULT_UPDATE_TIME = 0L;
        DEFAULT_SHOW = Boolean.FALSE;
        DEFAULT_SYNC_STATUS = 0L;
    }

    public CommodityTab(Long r18, String r19, String r20, Map<String, String> r21, Long r22, CommodityType r23, int r24, Long r25, Long r26, String r27, String r28, Boolean r29, Long r30, String r31, TabFlag r32) {
        this(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, ByteString.EMPTY);
    }

    public CommodityTab(Long r4, String r5, String r6, Map<String, String> r7, Long r8, CommodityType r9, int r10, Long r11, Long r12, String r13, String r14, Boolean r15, Long r16, String r17, TabFlag r18, ByteString r19) {
        super(ADAPTER, r19);
        this._commodity_type_value = DEFAULT_COMMODITY_TYPE.getValue();
        this.id = r4;
        this.name = r5;
        this.icon = r6;
        this.languages = Internal.immutableCopyOf("languages", r7);
        this.parent_id = r8;
        this.commodity_type = r9;
        this._commodity_type_value = r10;
        this.create_time = r11;
        this.update_time = r12;
        this.creator = r13;
        this.operator = r14;
        this.show = r15;
        this.sync_status = r16;
        this.icon_select = r17;
        this.flag = r18;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CommodityTab) == true) goto L8;
        return false;
    L8:
        CommodityTab r6 = (CommodityTab) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L41:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L41;
        if (Internal.equals(this.name, r6.name) == false) goto L41;
        if (Internal.equals(this.icon, r6.icon) == false) goto L41;
        if (this.languages.equals(r6.languages) == false) goto L41;
        if (Internal.equals(this.parent_id, r6.parent_id) == false) goto L41;
        if (Internal.equals(this.commodity_type, r6.commodity_type) == false) goto L41;
        if (Internal.equals(Integer.valueOf(this._commodity_type_value), Integer.valueOf(r6._commodity_type_value)) == false) goto L41;
        if (Internal.equals(this.create_time, r6.create_time) == false) goto L41;
        if (Internal.equals(this.update_time, r6.update_time) == false) goto L41;
        if (Internal.equals(this.creator, r6.creator) == false) goto L41;
        if (Internal.equals(this.operator, r6.operator) == false) goto L41;
        if (Internal.equals(this.show, r6.show) == false) goto L41;
        if (Internal.equals(this.sync_status, r6.sync_status) == false) goto L41;
        if (Internal.equals(this.icon_select, r6.icon_select) == false) goto L41;
        if (Internal.equals(this.flag, r6.flag) == false) goto L41;
        return true;
    }

    public final int getCommodity_typeValue() {
        return this._commodity_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L57;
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
        int r8 = (r5 + r7) * 37;
        String r9 = this.icon;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.languages.hashCode()) * 37;
        Long r12 = this.parent_id;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        CommodityType r15 = this.commodity_type;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this._commodity_type_value) * 37;
        Long r18 = this.create_time;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.update_time;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.creator;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.operator;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Boolean r30 = this.show;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Long r33 = this.sync_status;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.icon_select;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        TabFlag r39 = this.flag;
        if (r39 == null) goto L55;
        r3 = r39.hashCode();
    L55:
        int r40 = r38 + r3;
        this.hashCode = r40;
        return r40;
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
    L57:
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
        r0.icon = this.icon;
        r0.languages = Internal.copyOf(this.languages);
        r0.parent_id = this.parent_id.longValue();
        r0.commodity_type = this.commodity_type;
        Builder.access$002(r0, this._commodity_type_value);
        r0.create_time = this.create_time.longValue();
        r0.update_time = this.update_time.longValue();
        r0.creator = this.creator;
        r0.operator = this.operator;
        r0.show = this.show.booleanValue();
        r0.sync_status = this.sync_status.longValue();
        r0.icon_select = this.icon_select;
        r0.flag = this.flag;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
