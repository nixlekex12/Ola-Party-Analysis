package moneycom.yy.hiyo.proto;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class PrizeConfig extends AndroidMessage<PrizeConfig, Builder> {
    public static final ProtoAdapter<PrizeConfig> ADAPTER = null;
    public static final Parcelable.Creator<PrizeConfig> CREATOR = null;
    public static final Integer DEFAULT_BASE_ID = null;
    public static final Long DEFAULT_CREATE_TIME = null;
    public static final String DEFAULT_DESCRIPTION = "";
    public static final String DEFAULT_ICON_URL = "";
    public static final Integer DEFAULT_ID = null;
    public static final String DEFAULT_OPERATOR = "";
    public static final Integer DEFAULT_PRIZE_CNT = null;
    public static final Integer DEFAULT_PRIZE_DIAMONDS = null;
    public static final Integer DEFAULT_PRIZE_TYPE = null;
    public static final Long DEFAULT_UPDATE_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer base_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long create_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String icon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final Map<String, String> map_extend;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String operator;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer prize_cnt;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer prize_diamonds;

    @WireField(adapter = "moneycom.yy.hiyo.proto.MultiLangPrizeName#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<MultiLangPrizeName> prize_names;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer prize_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long update_time;

    public static final class Builder extends Message.Builder<PrizeConfig, Builder> {
        public int base_id;
        public long create_time;
        public String description;
        public String icon_url;
        public int id;
        public Map<String, String> map_extend;
        public String operator;
        public int prize_cnt;
        public int prize_diamonds;
        public List<MultiLangPrizeName> prize_names;
        public int prize_type;
        public long update_time;

        public Builder() {
            this.prize_names = Internal.newMutableList();
            this.map_extend = Internal.newMutableMap();
        }

        public Builder base_id(Integer r1) {
            this.base_id = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PrizeConfig build() {
            return new PrizeConfig(Integer.valueOf(this.id), Integer.valueOf(this.base_id), this.prize_names, this.icon_url, Integer.valueOf(this.prize_diamonds), Integer.valueOf(this.prize_cnt), Integer.valueOf(this.prize_type), this.description, this.operator, this.map_extend, Long.valueOf(this.create_time), Long.valueOf(this.update_time), super.buildUnknownFields());
        }

        public Builder create_time(Long r3) {
            this.create_time = r3.longValue();
            return this;
        }

        public Builder description(String r1) {
            this.description = r1;
            return this;
        }

        public Builder icon_url(String r1) {
            this.icon_url = r1;
            return this;
        }

        public Builder id(Integer r1) {
            this.id = r1.intValue();
            return this;
        }

        public Builder map_extend(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.map_extend = r1;
            return this;
        }

        public Builder operator(String r1) {
            this.operator = r1;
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

        public Builder prize_names(List<MultiLangPrizeName> r1) {
            Internal.checkElementsNotNull(r1);
            this.prize_names = r1;
            return this;
        }

        public Builder prize_type(Integer r1) {
            this.prize_type = r1.intValue();
            return this;
        }

        public Builder update_time(Long r3) {
            this.update_time = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PrizeConfig> r0 = ProtoAdapter.newMessageAdapter(PrizeConfig.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0;
        DEFAULT_BASE_ID = 0;
        DEFAULT_PRIZE_DIAMONDS = 0;
        DEFAULT_PRIZE_CNT = 0;
        DEFAULT_PRIZE_TYPE = 0;
        DEFAULT_CREATE_TIME = 0L;
        DEFAULT_UPDATE_TIME = 0L;
    }

    public PrizeConfig(Integer r15, Integer r16, List<MultiLangPrizeName> r17, String r18, Integer r19, Integer r20, Integer r21, String r22, String r23, Map<String, String> r24, Long r25, Long r26) {
        this(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, ByteString.EMPTY);
    }

    public PrizeConfig(Integer r2, Integer r3, List<MultiLangPrizeName> r4, String r5, Integer r6, Integer r7, Integer r8, String r9, String r10, Map<String, String> r11, Long r12, Long r13, ByteString r14) {
        super(ADAPTER, r14);
        this.id = r2;
        this.base_id = r3;
        this.prize_names = Internal.immutableCopyOf("prize_names", r4);
        this.icon_url = r5;
        this.prize_diamonds = r6;
        this.prize_cnt = r7;
        this.prize_type = r8;
        this.description = r9;
        this.operator = r10;
        this.map_extend = Internal.immutableCopyOf("map_extend", r11);
        this.create_time = r12;
        this.update_time = r13;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PrizeConfig) == true) goto L8;
        return false;
    L8:
        PrizeConfig r6 = (PrizeConfig) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L35:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L35;
        if (Internal.equals(this.base_id, r6.base_id) == false) goto L35;
        if (this.prize_names.equals(r6.prize_names) == false) goto L35;
        if (Internal.equals(this.icon_url, r6.icon_url) == false) goto L35;
        if (Internal.equals(this.prize_diamonds, r6.prize_diamonds) == false) goto L35;
        if (Internal.equals(this.prize_cnt, r6.prize_cnt) == false) goto L35;
        if (Internal.equals(this.prize_type, r6.prize_type) == false) goto L35;
        if (Internal.equals(this.description, r6.description) == false) goto L35;
        if (Internal.equals(this.operator, r6.operator) == false) goto L35;
        if (this.map_extend.equals(r6.map_extend) == false) goto L35;
        if (Internal.equals(this.create_time, r6.create_time) == false) goto L35;
        if (Internal.equals(this.update_time, r6.update_time) == false) goto L35;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L45;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.base_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.prize_names.hashCode()) * 37;
        String r9 = this.icon_url;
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
        Integer r18 = this.prize_type;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.description;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.operator;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (((r23 + r25) * 37) + this.map_extend.hashCode()) * 37;
        Long r27 = this.create_time;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.update_time;
        if (r30 == null) goto L43;
        r3 = r30.hashCode();
    L43:
        int r31 = r29 + r3;
        this.hashCode = r31;
        return r31;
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
    L45:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.id = this.id.intValue();
        r0.base_id = this.base_id.intValue();
        r0.prize_names = Internal.copyOf(this.prize_names);
        r0.icon_url = this.icon_url;
        r0.prize_diamonds = this.prize_diamonds.intValue();
        r0.prize_cnt = this.prize_cnt.intValue();
        r0.prize_type = this.prize_type.intValue();
        r0.description = this.description;
        r0.operator = this.operator;
        r0.map_extend = Internal.copyOf(this.map_extend);
        r0.create_time = this.create_time.longValue();
        r0.update_time = this.update_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
