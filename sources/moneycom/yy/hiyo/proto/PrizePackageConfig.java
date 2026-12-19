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
public final class PrizePackageConfig extends AndroidMessage<PrizePackageConfig, Builder> {
    public static final ProtoAdapter<PrizePackageConfig> ADAPTER = null;
    public static final Parcelable.Creator<PrizePackageConfig> CREATOR = null;
    public static final Long DEFAULT_CREATE_TIME = null;
    public static final String DEFAULT_DESCRIPTION = "";
    public static final String DEFAULT_ICON_URL = "";
    public static final Integer DEFAULT_ID = null;
    public static final String DEFAULT_OPERATOR = "";
    public static final Integer DEFAULT_PRIZE_DIAMONDS = null;
    public static final Long DEFAULT_UPDATE_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long create_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String icon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final Map<String, String> map_extend;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String operator;

    @WireField(adapter = "moneycom.yy.hiyo.proto.PrizeConfig#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<PrizeConfig> prize_configs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer prize_diamonds;

    @WireField(adapter = "moneycom.yy.hiyo.proto.MultiLangPrizeName#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<MultiLangPrizeName> prize_names;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long update_time;

    public static final class Builder extends Message.Builder<PrizePackageConfig, Builder> {
        public long create_time;
        public String description;
        public String icon_url;
        public int id;
        public Map<String, String> map_extend;
        public String operator;
        public List<PrizeConfig> prize_configs;
        public int prize_diamonds;
        public List<MultiLangPrizeName> prize_names;
        public long update_time;

        public Builder() {
            this.prize_names = Internal.newMutableList();
            this.prize_configs = Internal.newMutableList();
            this.map_extend = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PrizePackageConfig build() {
            return new PrizePackageConfig(Integer.valueOf(this.id), this.prize_names, this.prize_configs, this.icon_url, Integer.valueOf(this.prize_diamonds), this.description, this.operator, this.map_extend, Long.valueOf(this.create_time), Long.valueOf(this.update_time), super.buildUnknownFields());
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

        public Builder prize_configs(List<PrizeConfig> r1) {
            Internal.checkElementsNotNull(r1);
            this.prize_configs = r1;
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

        public Builder update_time(Long r3) {
            this.update_time = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PrizePackageConfig> r0 = ProtoAdapter.newMessageAdapter(PrizePackageConfig.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0;
        DEFAULT_PRIZE_DIAMONDS = 0;
        DEFAULT_CREATE_TIME = 0L;
        DEFAULT_UPDATE_TIME = 0L;
    }

    public PrizePackageConfig(Integer r13, List<MultiLangPrizeName> r14, List<PrizeConfig> r15, String r16, Integer r17, String r18, String r19, Map<String, String> r20, Long r21, Long r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, ByteString.EMPTY);
    }

    public PrizePackageConfig(Integer r2, List<MultiLangPrizeName> r3, List<PrizeConfig> r4, String r5, Integer r6, String r7, String r8, Map<String, String> r9, Long r10, Long r11, ByteString r12) {
        super(ADAPTER, r12);
        this.id = r2;
        this.prize_names = Internal.immutableCopyOf("prize_names", r3);
        this.prize_configs = Internal.immutableCopyOf("prize_configs", r4);
        this.icon_url = r5;
        this.prize_diamonds = r6;
        this.description = r7;
        this.operator = r8;
        this.map_extend = Internal.immutableCopyOf("map_extend", r9);
        this.create_time = r10;
        this.update_time = r11;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PrizePackageConfig) == true) goto L8;
        return false;
    L8:
        PrizePackageConfig r6 = (PrizePackageConfig) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L31:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L31;
        if (this.prize_names.equals(r6.prize_names) == false) goto L31;
        if (this.prize_configs.equals(r6.prize_configs) == false) goto L31;
        if (Internal.equals(this.icon_url, r6.icon_url) == false) goto L31;
        if (Internal.equals(this.prize_diamonds, r6.prize_diamonds) == false) goto L31;
        if (Internal.equals(this.description, r6.description) == false) goto L31;
        if (Internal.equals(this.operator, r6.operator) == false) goto L31;
        if (this.map_extend.equals(r6.map_extend) == false) goto L31;
        if (Internal.equals(this.create_time, r6.create_time) == false) goto L31;
        if (Internal.equals(this.update_time, r6.update_time) == false) goto L31;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((((r1 + r4) * 37) + this.prize_names.hashCode()) * 37) + this.prize_configs.hashCode()) * 37;
        String r6 = this.icon_url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.prize_diamonds;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.description;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.operator;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this.map_extend.hashCode()) * 37;
        Long r18 = this.create_time;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.update_time;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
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
    L33:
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
        r0.prize_names = Internal.copyOf(this.prize_names);
        r0.prize_configs = Internal.copyOf(this.prize_configs);
        r0.icon_url = this.icon_url;
        r0.prize_diamonds = this.prize_diamonds.intValue();
        r0.description = this.description;
        r0.operator = this.operator;
        r0.map_extend = Internal.copyOf(this.map_extend);
        r0.create_time = this.create_time.longValue();
        r0.update_time = this.update_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
