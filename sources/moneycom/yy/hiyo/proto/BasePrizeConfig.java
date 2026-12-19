package moneycom.yy.hiyo.proto;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class BasePrizeConfig extends AndroidMessage<BasePrizeConfig, Builder> {
    public static final ProtoAdapter<BasePrizeConfig> ADAPTER = null;
    public static final Parcelable.Creator<BasePrizeConfig> CREATOR = null;
    public static final Long DEFAULT_CREATE_TIME = null;
    public static final String DEFAULT_CREATOR = "";
    public static final String DEFAULT_DESCRIPTION = "";
    public static final String DEFAULT_EXTEND = "";
    public static final String DEFAULT_ICON_URL = "";
    public static final Integer DEFAULT_ID = null;
    public static final Boolean DEFAULT_OBSOLETED = null;
    public static final String DEFAULT_OPERATOR = "";
    public static final Integer DEFAULT_PRIZE_CNT = null;
    public static final Integer DEFAULT_PRIZE_DIAMONDS = null;
    public static final Integer DEFAULT_PRIZE_ID = null;
    public static final String DEFAULT_PRIZE_NAME = "";
    public static final Integer DEFAULT_PRIZE_TYPE = null;
    public static final Long DEFAULT_UPDATE_TIME = null;
    public static final String DEFAULT_URL_H5 = "";
    public static final Integer DEFAULT_VALID_SECS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long create_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String creator;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String extend;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String icon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final Map<String, String> map_extend;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 16)
    public final Boolean obsoleted;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String operator;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer prize_cnt;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer prize_diamonds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer prize_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String prize_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer prize_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long update_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 17)
    public final String url_h5;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer valid_secs;

    public static final class Builder extends Message.Builder<BasePrizeConfig, Builder> {
        public long create_time;
        public String creator;
        public String description;
        public String extend;
        public String icon_url;
        public int id;
        public Map<String, String> map_extend;
        public boolean obsoleted;
        public String operator;
        public int prize_cnt;
        public int prize_diamonds;
        public int prize_id;
        public String prize_name;
        public int prize_type;
        public long update_time;
        public String url_h5;
        public int valid_secs;

        public Builder() {
            this.map_extend = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BasePrizeConfig build() {
            return new BasePrizeConfig(this, super.buildUnknownFields());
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

        public Builder obsoleted(Boolean r1) {
            this.obsoleted = r1.booleanValue();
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

        public Builder prize_id(Integer r1) {
            this.prize_id = r1.intValue();
            return this;
        }

        public Builder prize_name(String r1) {
            this.prize_name = r1;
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

        public Builder url_h5(String r1) {
            this.url_h5 = r1;
            return this;
        }

        public Builder valid_secs(Integer r1) {
            this.valid_secs = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<BasePrizeConfig> r0 = ProtoAdapter.newMessageAdapter(BasePrizeConfig.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0;
        DEFAULT_PRIZE_ID = 0;
        DEFAULT_PRIZE_DIAMONDS = 0;
        DEFAULT_PRIZE_CNT = 0;
        DEFAULT_VALID_SECS = 0;
        DEFAULT_PRIZE_TYPE = 0;
        DEFAULT_CREATE_TIME = 0L;
        DEFAULT_UPDATE_TIME = 0L;
        DEFAULT_OBSOLETED = Boolean.FALSE;
    }

    public BasePrizeConfig(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.id = Integer.valueOf(r3.id);
        this.prize_id = Integer.valueOf(r3.prize_id);
        this.prize_diamonds = Integer.valueOf(r3.prize_diamonds);
        this.prize_cnt = Integer.valueOf(r3.prize_cnt);
        this.prize_name = r3.prize_name;
        this.description = r3.description;
        this.valid_secs = Integer.valueOf(r3.valid_secs);
        this.prize_type = Integer.valueOf(r3.prize_type);
        this.icon_url = r3.icon_url;
        this.operator = r3.operator;
        this.create_time = Long.valueOf(r3.create_time);
        this.update_time = Long.valueOf(r3.update_time);
        this.map_extend = Internal.immutableCopyOf("map_extend", r3.map_extend);
        this.extend = r3.extend;
        this.creator = r3.creator;
        this.obsoleted = Boolean.valueOf(r3.obsoleted);
        this.url_h5 = r3.url_h5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BasePrizeConfig) == true) goto L8;
        return false;
    L8:
        BasePrizeConfig r6 = (BasePrizeConfig) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L45:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L45;
        if (Internal.equals(this.prize_id, r6.prize_id) == false) goto L45;
        if (Internal.equals(this.prize_diamonds, r6.prize_diamonds) == false) goto L45;
        if (Internal.equals(this.prize_cnt, r6.prize_cnt) == false) goto L45;
        if (Internal.equals(this.prize_name, r6.prize_name) == false) goto L45;
        if (Internal.equals(this.description, r6.description) == false) goto L45;
        if (Internal.equals(this.valid_secs, r6.valid_secs) == false) goto L45;
        if (Internal.equals(this.prize_type, r6.prize_type) == false) goto L45;
        if (Internal.equals(this.icon_url, r6.icon_url) == false) goto L45;
        if (Internal.equals(this.operator, r6.operator) == false) goto L45;
        if (Internal.equals(this.create_time, r6.create_time) == false) goto L45;
        if (Internal.equals(this.update_time, r6.update_time) == false) goto L45;
        if (this.map_extend.equals(r6.map_extend) == false) goto L45;
        if (Internal.equals(this.extend, r6.extend) == false) goto L45;
        if (Internal.equals(this.creator, r6.creator) == false) goto L45;
        if (Internal.equals(this.obsoleted, r6.obsoleted) == false) goto L45;
        if (Internal.equals(this.url_h5, r6.url_h5) == false) goto L45;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L69;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.prize_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.prize_diamonds;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.prize_cnt;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.prize_name;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.description;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.valid_secs;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.prize_type;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.icon_url;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.operator;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Long r33 = this.create_time;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Long r36 = this.update_time;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (((r35 + r37) * 37) + this.map_extend.hashCode()) * 37;
        String r39 = this.extend;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        String r42 = this.creator;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        Boolean r45 = this.obsoleted;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        String r48 = this.url_h5;
        if (r48 == null) goto L67;
        r3 = r48.hashCode();
    L67:
        int r49 = r47 + r3;
        this.hashCode = r49;
        return r49;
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
    L69:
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
        r0.prize_id = this.prize_id.intValue();
        r0.prize_diamonds = this.prize_diamonds.intValue();
        r0.prize_cnt = this.prize_cnt.intValue();
        r0.prize_name = this.prize_name;
        r0.description = this.description;
        r0.valid_secs = this.valid_secs.intValue();
        r0.prize_type = this.prize_type.intValue();
        r0.icon_url = this.icon_url;
        r0.operator = this.operator;
        r0.create_time = this.create_time.longValue();
        r0.update_time = this.update_time.longValue();
        r0.map_extend = Internal.copyOf(this.map_extend);
        r0.extend = this.extend;
        r0.creator = this.creator;
        r0.obsoleted = this.obsoleted.booleanValue();
        r0.url_h5 = this.url_h5;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
