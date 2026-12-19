package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import commodity.CommodityType;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CommodityClassify extends AndroidMessage<CommodityClassify, Builder> {
    public static final ProtoAdapter<CommodityClassify> ADAPTER = null;
    public static final Parcelable.Creator<CommodityClassify> CREATOR = null;
    public static final Long DEFAULT_CACHE_TTL = null;
    public static final CommodityClassifyType DEFAULT_CLASSIFY_TYPE = null;
    public static final CommodityType DEFAULT_COMMODITY_TYPE = null;
    public static final Long DEFAULT_CREATE_TIME = null;
    public static final String DEFAULT_CREATOR = "";
    public static final Long DEFAULT_ID = null;
    public static final IssueStrategyType DEFAULT_ISSUE_STRATEGY_TYPE = null;
    public static final String DEFAULT_NAME = "";
    public static final String DEFAULT_OPERATOR = "";
    public static final SyncStatus DEFAULT_SYNC_STATUS = null;
    public static final Long DEFAULT_UPDATE_TIME = null;
    public static final ClassifyValueType DEFAULT_VALUE_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _classify_type_value;
    private int _commodity_type_value;
    private int _issue_strategy_type_value;
    private int _sync_status_value;
    private int _value_type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long cache_ttl;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.CommodityClassifyType#ADAPTER", tag = 11)
    public final CommodityClassifyType classify_type;

    @WireField(adapter = "commodity.CommodityType#ADAPTER", tag = 2)
    public final CommodityType commodity_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long create_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String creator;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.IssueStrategyType#ADAPTER", tag = 12)
    public final IssueStrategyType issue_strategy_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String operator;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.SyncStatus#ADAPTER", tag = 8)
    public final SyncStatus sync_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long update_time;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.ClassifyValueType#ADAPTER", tag = 9)
    public final ClassifyValueType value_type;

    public static final class Builder extends Message.Builder<CommodityClassify, Builder> {
        private int _classify_type_value;
        private int _commodity_type_value;
        private int _issue_strategy_type_value;
        private int _sync_status_value;
        private int _value_type_value;
        public long cache_ttl;
        public CommodityClassifyType classify_type;
        public CommodityType commodity_type;
        public long create_time;
        public String creator;
        public long id;
        public IssueStrategyType issue_strategy_type;
        public String name;
        public String operator;
        public SyncStatus sync_status;
        public long update_time;
        public ClassifyValueType value_type;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._commodity_type_value = r1;
            return r1;
        }

        static /* synthetic */ int access$102(Builder r0, int r1) {
            r0._sync_status_value = r1;
            return r1;
        }

        static /* synthetic */ int access$202(Builder r0, int r1) {
            r0._value_type_value = r1;
            return r1;
        }

        static /* synthetic */ int access$302(Builder r0, int r1) {
            r0._classify_type_value = r1;
            return r1;
        }

        static /* synthetic */ int access$402(Builder r0, int r1) {
            r0._issue_strategy_type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CommodityClassify build() {
            return new CommodityClassify(Long.valueOf(this.id), this.commodity_type, this._commodity_type_value, this.name, Long.valueOf(this.create_time), Long.valueOf(this.update_time), this.creator, this.operator, this.sync_status, this._sync_status_value, this.value_type, this._value_type_value, Long.valueOf(this.cache_ttl), this.classify_type, this._classify_type_value, this.issue_strategy_type, this._issue_strategy_type_value, super.buildUnknownFields());
        }

        public Builder cache_ttl(Long r3) {
            this.cache_ttl = r3.longValue();
            return this;
        }

        public Builder classify_type(CommodityClassifyType r2) {
            this.classify_type = r2;
            if (r2 == CommodityClassifyType.UNRECOGNIZED) goto L5;
            this._classify_type_value = r2.getValue();
        L5:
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

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder issue_strategy_type(IssueStrategyType r2) {
            this.issue_strategy_type = r2;
            if (r2 == IssueStrategyType.UNRECOGNIZED) goto L5;
            this._issue_strategy_type_value = r2.getValue();
        L5:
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

        public Builder sync_status(SyncStatus r2) {
            this.sync_status = r2;
            if (r2 == SyncStatus.UNRECOGNIZED) goto L5;
            this._sync_status_value = r2.getValue();
        L5:
            return this;
        }

        public Builder update_time(Long r3) {
            this.update_time = r3.longValue();
            return this;
        }

        public Builder value_type(ClassifyValueType r2) {
            this.value_type = r2;
            if (r2 == ClassifyValueType.UNRECOGNIZED) goto L5;
            this._value_type_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<CommodityClassify> r0 = ProtoAdapter.newMessageAdapter(CommodityClassify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_COMMODITY_TYPE = CommodityType.CommodityTypeNone;
        DEFAULT_CREATE_TIME = 0L;
        DEFAULT_UPDATE_TIME = 0L;
        DEFAULT_SYNC_STATUS = SyncStatus.SyncStatusReady;
        DEFAULT_VALUE_TYPE = ClassifyValueType.ClassifyValueTYpeNone;
        DEFAULT_CACHE_TTL = 0L;
        DEFAULT_CLASSIFY_TYPE = CommodityClassifyType.CommodityClassifyTypeNone;
        DEFAULT_ISSUE_STRATEGY_TYPE = IssueStrategyType.IssueStrategyTypeNone;
    }

    public CommodityClassify(Long r20, CommodityType r21, int r22, String r23, Long r24, Long r25, String r26, String r27, SyncStatus r28, int r29, ClassifyValueType r30, int r31, Long r32, CommodityClassifyType r33, int r34, IssueStrategyType r35, int r36) {
        this(r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, ByteString.EMPTY);
    }

    public CommodityClassify(Long r4, CommodityType r5, int r6, String r7, Long r8, Long r9, String r10, String r11, SyncStatus r12, int r13, ClassifyValueType r14, int r15, Long r16, CommodityClassifyType r17, int r18, IssueStrategyType r19, int r20, ByteString r21) {
        super(ADAPTER, r21);
        this._commodity_type_value = DEFAULT_COMMODITY_TYPE.getValue();
        this._sync_status_value = DEFAULT_SYNC_STATUS.getValue();
        this._value_type_value = DEFAULT_VALUE_TYPE.getValue();
        this._classify_type_value = DEFAULT_CLASSIFY_TYPE.getValue();
        DEFAULT_ISSUE_STRATEGY_TYPE.getValue();
        this.id = r4;
        this.commodity_type = r5;
        this._commodity_type_value = r6;
        this.name = r7;
        this.create_time = r8;
        this.update_time = r9;
        this.creator = r10;
        this.operator = r11;
        this.sync_status = r12;
        this._sync_status_value = r13;
        this.value_type = r14;
        this._value_type_value = r15;
        this.cache_ttl = r16;
        this.classify_type = r17;
        this._classify_type_value = r18;
        this.issue_strategy_type = r19;
        this._issue_strategy_type_value = r20;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CommodityClassify) == true) goto L8;
        return false;
    L8:
        CommodityClassify r6 = (CommodityClassify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L45:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L45;
        if (Internal.equals(this.commodity_type, r6.commodity_type) == false) goto L45;
        if (Internal.equals(Integer.valueOf(this._commodity_type_value), Integer.valueOf(r6._commodity_type_value)) == false) goto L45;
        if (Internal.equals(this.name, r6.name) == false) goto L45;
        if (Internal.equals(this.create_time, r6.create_time) == false) goto L45;
        if (Internal.equals(this.update_time, r6.update_time) == false) goto L45;
        if (Internal.equals(this.creator, r6.creator) == false) goto L45;
        if (Internal.equals(this.operator, r6.operator) == false) goto L45;
        if (Internal.equals(this.sync_status, r6.sync_status) == false) goto L45;
        if (Internal.equals(Integer.valueOf(this._sync_status_value), Integer.valueOf(r6._sync_status_value)) == false) goto L45;
        if (Internal.equals(this.value_type, r6.value_type) == false) goto L45;
        if (Internal.equals(Integer.valueOf(this._value_type_value), Integer.valueOf(r6._value_type_value)) == false) goto L45;
        if (Internal.equals(this.cache_ttl, r6.cache_ttl) == false) goto L45;
        if (Internal.equals(this.classify_type, r6.classify_type) == false) goto L45;
        if (Internal.equals(Integer.valueOf(this._classify_type_value), Integer.valueOf(r6._classify_type_value)) == false) goto L45;
        if (Internal.equals(this.issue_strategy_type, r6.issue_strategy_type) == false) goto L45;
        if (Internal.equals(Integer.valueOf(this._issue_strategy_type_value), Integer.valueOf(r6._issue_strategy_type_value)) == false) goto L45;
        return true;
    }

    public final int getClassify_typeValue() {
        return this._classify_type_value;
    }

    public final int getCommodity_typeValue() {
        return this._commodity_type_value;
    }

    public final int getIssue_strategy_typeValue() {
        return this._issue_strategy_type_value;
    }

    public final int getSync_statusValue() {
        return this._sync_status_value;
    }

    public final int getValue_typeValue() {
        return this._value_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L53;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.id;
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
        String r9 = this.name;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.create_time;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.update_time;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.creator;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.operator;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        SyncStatus r24 = this.sync_status;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (((r23 + r25) * 37) + this._sync_status_value) * 37;
        ClassifyValueType r27 = this.value_type;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (((r26 + r28) * 37) + this._value_type_value) * 37;
        Long r30 = this.cache_ttl;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        CommodityClassifyType r33 = this.classify_type;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (((r32 + r34) * 37) + this._classify_type_value) * 37;
        IssueStrategyType r36 = this.issue_strategy_type;
        if (r36 == null) goto L51;
        r3 = r36.hashCode();
    L51:
        int r37 = ((r35 + r3) * 37) + this._issue_strategy_type_value;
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
        r0.id = this.id.longValue();
        r0.commodity_type = this.commodity_type;
        Builder.access$002(r0, this._commodity_type_value);
        r0.name = this.name;
        r0.create_time = this.create_time.longValue();
        r0.update_time = this.update_time.longValue();
        r0.creator = this.creator;
        r0.operator = this.operator;
        r0.sync_status = this.sync_status;
        Builder.access$102(r0, this._sync_status_value);
        r0.value_type = this.value_type;
        Builder.access$202(r0, this._value_type_value);
        r0.cache_ttl = this.cache_ttl.longValue();
        r0.classify_type = this.classify_type;
        Builder.access$302(r0, this._classify_type_value);
        r0.issue_strategy_type = this.issue_strategy_type;
        Builder.access$402(r0, this._issue_strategy_type_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
