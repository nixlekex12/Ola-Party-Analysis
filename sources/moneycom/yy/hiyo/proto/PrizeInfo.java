package moneycom.yy.hiyo.proto;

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

/* JADX INFO: loaded from: classes10.dex */
public final class PrizeInfo extends AndroidMessage<PrizeInfo, Builder> {
    public static final ProtoAdapter<PrizeInfo> ADAPTER = null;
    public static final Parcelable.Creator<PrizeInfo> CREATOR = null;
    public static final Long DEFAULT_CREATE_TIME = null;
    public static final String DEFAULT_EXTEND = "";
    public static final String DEFAULT_ICON_URL = "";
    public static final String DEFAULT_OBJECT_ID = "";
    public static final Integer DEFAULT_PRIZE_CNT = null;
    public static final Integer DEFAULT_PRIZE_DIAMONDS = null;
    public static final Integer DEFAULT_PRIZE_ID = null;
    public static final String DEFAULT_PRIZE_NAME = "";
    public static final EPrizeType DEFAULT_PRIZE_TYPE = null;
    public static final Long DEFAULT_TTL = null;
    public static final Float DEFAULT_TTL_AMOUNT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _prize_type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Long create_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 23)
    public final String extend;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String icon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 24)
    public final Map<String, String> map_extend;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String object_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer prize_cnt;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer prize_diamonds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer prize_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String prize_name;

    @WireField(adapter = "moneycom.yy.hiyo.proto.MultiLangPrizeName#ADAPTER", label = WireField.Label.REPEATED, tag = 30)
    public final List<MultiLangPrizeName> prize_names;

    @WireField(adapter = "moneycom.yy.hiyo.proto.EPrizeType#ADAPTER", tag = 10)
    public final EPrizeType prize_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 20)
    public final Long ttl;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 21)
    public final Float ttl_amount;

    public static final class Builder extends Message.Builder<PrizeInfo, Builder> {
        private int _prize_type_value;
        public long create_time;
        public String extend;
        public String icon_url;
        public Map<String, String> map_extend;
        public String object_id;
        public int prize_cnt;
        public int prize_diamonds;
        public int prize_id;
        public String prize_name;
        public List<MultiLangPrizeName> prize_names;
        public EPrizeType prize_type;
        public long ttl;
        public float ttl_amount;

        public Builder() {
            this.map_extend = Internal.newMutableMap();
            this.prize_names = Internal.newMutableList();
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._prize_type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PrizeInfo build() {
            return new PrizeInfo(this.object_id, this.prize_type, this._prize_type_value, Integer.valueOf(this.prize_id), Integer.valueOf(this.prize_diamonds), Integer.valueOf(this.prize_cnt), this.prize_name, this.icon_url, Long.valueOf(this.ttl), Float.valueOf(this.ttl_amount), Long.valueOf(this.create_time), this.extend, this.map_extend, this.prize_names, super.buildUnknownFields());
        }

        public Builder create_time(Long r3) {
            this.create_time = r3.longValue();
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

        public Builder map_extend(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.map_extend = r1;
            return this;
        }

        public Builder object_id(String r1) {
            this.object_id = r1;
            return this;
        }

        public Builder prize_cnt(Integer r1) {
            this.prize_cnt = r1.intValue();
            return this;
        }

        public Builder prize_diamonds(Integer r1) {
            this.prize_diamonds = r1.intValue();
            return this;
        }

        public Builder prize_id(Integer r1) {
            this.prize_id = r1.intValue();
            return this;
        }

        public Builder prize_name(String r1) {
            this.prize_name = r1;
            return this;
        }

        public Builder prize_names(List<MultiLangPrizeName> r1) {
            Internal.checkElementsNotNull(r1);
            this.prize_names = r1;
            return this;
        }

        public Builder prize_type(EPrizeType r2) {
            this.prize_type = r2;
            if (r2 == EPrizeType.UNRECOGNIZED) goto L5;
            this._prize_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder ttl(Long r3) {
            this.ttl = r3.longValue();
            return this;
        }

        public Builder ttl_amount(Float r1) {
            this.ttl_amount = r1.floatValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PrizeInfo> r0 = ProtoAdapter.newMessageAdapter(PrizeInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PRIZE_TYPE = EPrizeType.EPrizeNone;
        DEFAULT_PRIZE_ID = 0;
        DEFAULT_PRIZE_DIAMONDS = 0;
        DEFAULT_PRIZE_CNT = 0;
        DEFAULT_TTL = 0L;
        DEFAULT_TTL_AMOUNT = Float.valueOf(0.0f);
        DEFAULT_CREATE_TIME = 0L;
    }

    public PrizeInfo(String r17, EPrizeType r18, int r19, Integer r20, Integer r21, Integer r22, String r23, String r24, Long r25, Float r26, Long r27, String r28, Map<String, String> r29, List<MultiLangPrizeName> r30) {
        this(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, ByteString.EMPTY);
    }

    public PrizeInfo(String r4, EPrizeType r5, int r6, Integer r7, Integer r8, Integer r9, String r10, String r11, Long r12, Float r13, Long r14, String r15, Map<String, String> r16, List<MultiLangPrizeName> r17, ByteString r18) {
        super(ADAPTER, r18);
        DEFAULT_PRIZE_TYPE.getValue();
        this.object_id = r4;
        this.prize_type = r5;
        this._prize_type_value = r6;
        this.prize_id = r7;
        this.prize_diamonds = r8;
        this.prize_cnt = r9;
        this.prize_name = r10;
        this.icon_url = r11;
        this.ttl = r12;
        this.ttl_amount = r13;
        this.create_time = r14;
        this.extend = r15;
        this.map_extend = Internal.immutableCopyOf("map_extend", r16);
        this.prize_names = Internal.immutableCopyOf("prize_names", r17);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PrizeInfo) == true) goto L8;
        return false;
    L8:
        PrizeInfo r6 = (PrizeInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L39:
        return false;
    L11:
        if (Internal.equals(this.object_id, r6.object_id) == false) goto L39;
        if (Internal.equals(this.prize_type, r6.prize_type) == false) goto L39;
        if (Internal.equals(Integer.valueOf(this._prize_type_value), Integer.valueOf(r6._prize_type_value)) == false) goto L39;
        if (Internal.equals(this.prize_id, r6.prize_id) == false) goto L39;
        if (Internal.equals(this.prize_diamonds, r6.prize_diamonds) == false) goto L39;
        if (Internal.equals(this.prize_cnt, r6.prize_cnt) == false) goto L39;
        if (Internal.equals(this.prize_name, r6.prize_name) == false) goto L39;
        if (Internal.equals(this.icon_url, r6.icon_url) == false) goto L39;
        if (Internal.equals(this.ttl, r6.ttl) == false) goto L39;
        if (Internal.equals(this.ttl_amount, r6.ttl_amount) == false) goto L39;
        if (Internal.equals(this.create_time, r6.create_time) == false) goto L39;
        if (Internal.equals(this.extend, r6.extend) == false) goto L39;
        if (this.map_extend.equals(r6.map_extend) == false) goto L39;
        if (this.prize_names.equals(r6.prize_names) == false) goto L39;
        return true;
    }

    public final int getPrize_typeValue() {
        return this._prize_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L49;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.object_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        EPrizeType r6 = this.prize_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._prize_type_value) * 37;
        Integer r9 = this.prize_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.prize_diamonds;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.prize_cnt;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.prize_name;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.icon_url;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.ttl;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Float r27 = this.ttl_amount;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.create_time;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.extend;
        if (r33 == null) goto L47;
        r3 = r33.hashCode();
    L47:
        int r34 = ((((r32 + r3) * 37) + this.map_extend.hashCode()) * 37) + this.prize_names.hashCode();
        this.hashCode = r34;
        return r34;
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
    L49:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.object_id = this.object_id;
        r0.prize_type = this.prize_type;
        Builder.access$002(r0, this._prize_type_value);
        r0.prize_id = this.prize_id.intValue();
        r0.prize_diamonds = this.prize_diamonds.intValue();
        r0.prize_cnt = this.prize_cnt.intValue();
        r0.prize_name = this.prize_name;
        r0.icon_url = this.icon_url;
        r0.ttl = this.ttl.longValue();
        r0.ttl_amount = this.ttl_amount.floatValue();
        r0.create_time = this.create_time.longValue();
        r0.extend = this.extend;
        r0.map_extend = Internal.copyOf(this.map_extend);
        r0.prize_names = Internal.copyOf(this.prize_names);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
