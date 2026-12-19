package commodity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class Commodity extends AndroidMessage<Commodity, Builder> {
    public static final ProtoAdapter<Commodity> ADAPTER = null;
    public static final Parcelable.Creator<Commodity> CREATOR = null;
    public static final Long DEFAULT_COMMODITY_CRYSTALS = null;
    public static final Long DEFAULT_COMMODITY_ID = null;
    public static final CommodityType DEFAULT_COMMODITY_TYPE = null;
    public static final Long DEFAULT_CREATE_TIME = null;
    public static final Long DEFAULT_EXPIRE_SECONDS = null;
    public static final Long DEFAULT_ID = null;
    public static final Long DEFAULT_UPDATE_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _commodity_type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long commodity_crystals;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long commodity_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String commodity_name;

    @WireField(adapter = "commodity.CommodityType#ADAPTER", tag = 3)
    public final CommodityType commodity_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long create_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 17)
    public final String creator;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long expire_seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String extend;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String icon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;

    @WireField(adapter = "commodity.CommodityMultiLang#ADAPTER", label = WireField.Label.REPEATED, tag = 9)
    public final List<CommodityMultiLang> multi_language;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 16)
    public final String operator;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 15)
    public final Long update_time;

    public static final class Builder extends Message.Builder<Commodity, Builder> {
        private int _commodity_type_value;
        public long commodity_crystals;
        public long commodity_id;
        public String commodity_name;
        public CommodityType commodity_type;
        public long create_time;
        public String creator;
        public String description;
        public long expire_seconds;
        public String extend;
        public String icon_url;
        public long id;
        public List<CommodityMultiLang> multi_language;
        public String operator;
        public long update_time;

        public Builder() {
            this.multi_language = Internal.newMutableList();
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
        public Commodity build() {
            return new Commodity(Long.valueOf(this.id), Long.valueOf(this.commodity_id), this.commodity_type, this._commodity_type_value, Long.valueOf(this.commodity_crystals), this.commodity_name, Long.valueOf(this.expire_seconds), this.multi_language, this.description, this.icon_url, this.extend, Long.valueOf(this.create_time), Long.valueOf(this.update_time), this.operator, this.creator, super.buildUnknownFields());
        }

        public Builder commodity_crystals(Long r3) {
            this.commodity_crystals = r3.longValue();
            return this;
        }

        public Builder commodity_id(Long r3) {
            this.commodity_id = r3.longValue();
            return this;
        }

        public Builder commodity_name(String r1) {
            this.commodity_name = r1;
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

        public Builder expire_seconds(Long r3) {
            this.expire_seconds = r3.longValue();
            return this;
        }

        public Builder extend(String r1) {
            this.extend = r1;
            return this;
        }

        public Builder icon_url(String r1) {
            this.icon_url = r1;
            return this;
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder multi_language(List<CommodityMultiLang> r1) {
            Internal.checkElementsNotNull(r1);
            this.multi_language = r1;
            return this;
        }

        public Builder operator(String r1) {
            this.operator = r1;
            return this;
        }

        public Builder update_time(Long r3) {
            this.update_time = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<Commodity> r0 = ProtoAdapter.newMessageAdapter(Commodity.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_COMMODITY_ID = 0L;
        DEFAULT_COMMODITY_TYPE = CommodityType.CommodityTypeNone;
        DEFAULT_COMMODITY_CRYSTALS = 0L;
        DEFAULT_EXPIRE_SECONDS = 0L;
        DEFAULT_CREATE_TIME = 0L;
        DEFAULT_UPDATE_TIME = 0L;
    }

    public Commodity(Long r18, Long r19, CommodityType r20, int r21, Long r22, String r23, Long r24, List<CommodityMultiLang> r25, String r26, String r27, String r28, Long r29, Long r30, String r31, String r32) {
        this(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, ByteString.EMPTY);
    }

    public Commodity(Long r4, Long r5, CommodityType r6, int r7, Long r8, String r9, Long r10, List<CommodityMultiLang> r11, String r12, String r13, String r14, Long r15, Long r16, String r17, String r18, ByteString r19) {
        super(ADAPTER, r19);
        DEFAULT_COMMODITY_TYPE.getValue();
        this.id = r4;
        this.commodity_id = r5;
        this.commodity_type = r6;
        this._commodity_type_value = r7;
        this.commodity_crystals = r8;
        this.commodity_name = r9;
        this.expire_seconds = r10;
        this.multi_language = Internal.immutableCopyOf("multi_language", r11);
        this.description = r12;
        this.icon_url = r13;
        this.extend = r14;
        this.create_time = r15;
        this.update_time = r16;
        this.operator = r17;
        this.creator = r18;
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
    L41:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L41;
        if (Internal.equals(this.commodity_id, r6.commodity_id) == false) goto L41;
        if (Internal.equals(this.commodity_type, r6.commodity_type) == false) goto L41;
        if (Internal.equals(Integer.valueOf(this._commodity_type_value), Integer.valueOf(r6._commodity_type_value)) == false) goto L41;
        if (Internal.equals(this.commodity_crystals, r6.commodity_crystals) == false) goto L41;
        if (Internal.equals(this.commodity_name, r6.commodity_name) == false) goto L41;
        if (Internal.equals(this.expire_seconds, r6.expire_seconds) == false) goto L41;
        if (this.multi_language.equals(r6.multi_language) == false) goto L41;
        if (Internal.equals(this.description, r6.description) == false) goto L41;
        if (Internal.equals(this.icon_url, r6.icon_url) == false) goto L41;
        if (Internal.equals(this.extend, r6.extend) == false) goto L41;
        if (Internal.equals(this.create_time, r6.create_time) == false) goto L41;
        if (Internal.equals(this.update_time, r6.update_time) == false) goto L41;
        if (Internal.equals(this.operator, r6.operator) == false) goto L41;
        if (Internal.equals(this.creator, r6.creator) == false) goto L41;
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
        Long r6 = this.commodity_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        CommodityType r9 = this.commodity_type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this._commodity_type_value) * 37;
        Long r12 = this.commodity_crystals;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.commodity_name;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.expire_seconds;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (((r17 + r19) * 37) + this.multi_language.hashCode()) * 37;
        String r21 = this.description;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.icon_url;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.extend;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.create_time;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Long r33 = this.update_time;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.operator;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        String r39 = this.creator;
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
        r0.commodity_id = this.commodity_id.longValue();
        r0.commodity_type = this.commodity_type;
        Builder.access$002(r0, this._commodity_type_value);
        r0.commodity_crystals = this.commodity_crystals.longValue();
        r0.commodity_name = this.commodity_name;
        r0.expire_seconds = this.expire_seconds.longValue();
        r0.multi_language = Internal.copyOf(this.multi_language);
        r0.description = this.description;
        r0.icon_url = this.icon_url;
        r0.extend = this.extend;
        r0.create_time = this.create_time.longValue();
        r0.update_time = this.update_time.longValue();
        r0.operator = this.operator;
        r0.creator = this.creator;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
