package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CommodityClassifyReference extends AndroidMessage<CommodityClassifyReference, Builder> {
    public static final ProtoAdapter<CommodityClassifyReference> ADAPTER = null;
    public static final Parcelable.Creator<CommodityClassifyReference> CREATOR = null;
    public static final Long DEFAULT_CACHE_TTL = null;
    public static final CommodityClassifyType DEFAULT_CLASSIFY_TYPE = null;
    public static final Long DEFAULT_EXPIRE_TIME = null;
    public static final IssueStrategyType DEFAULT_ISSUE_STRATEGY_TYPE = null;
    public static final ClassifyValueType DEFAULT_VALUE_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _classify_type_value;
    private int _issue_strategy_type_value;
    private int _value_type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long cache_ttl;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.CommodityClassifyType#ADAPTER", tag = 10)
    public final CommodityClassifyType classify_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long expire_time;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.IssueStrategyType#ADAPTER", tag = 4)
    public final IssueStrategyType issue_strategy_type;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.ClassifyValueType#ADAPTER", tag = 1)
    public final ClassifyValueType value_type;

    public static final class Builder extends Message.Builder<CommodityClassifyReference, Builder> {
        private int _classify_type_value;
        private int _issue_strategy_type_value;
        private int _value_type_value;
        public long cache_ttl;
        public CommodityClassifyType classify_type;
        public long expire_time;
        public IssueStrategyType issue_strategy_type;
        public ClassifyValueType value_type;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._value_type_value = r1;
            return r1;
        }

        static /* synthetic */ int access$102(Builder r0, int r1) {
            r0._issue_strategy_type_value = r1;
            return r1;
        }

        static /* synthetic */ int access$202(Builder r0, int r1) {
            r0._classify_type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CommodityClassifyReference build() {
            return new CommodityClassifyReference(this.value_type, this._value_type_value, Long.valueOf(this.cache_ttl), Long.valueOf(this.expire_time), this.issue_strategy_type, this._issue_strategy_type_value, this.classify_type, this._classify_type_value, super.buildUnknownFields());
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

        public Builder expire_time(Long r3) {
            this.expire_time = r3.longValue();
            return this;
        }

        public Builder issue_strategy_type(IssueStrategyType r2) {
            this.issue_strategy_type = r2;
            if (r2 == IssueStrategyType.UNRECOGNIZED) goto L5;
            this._issue_strategy_type_value = r2.getValue();
        L5:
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
        ProtoAdapter<CommodityClassifyReference> r0 = ProtoAdapter.newMessageAdapter(CommodityClassifyReference.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_VALUE_TYPE = ClassifyValueType.ClassifyValueTYpeNone;
        DEFAULT_CACHE_TTL = 0L;
        DEFAULT_EXPIRE_TIME = 0L;
        DEFAULT_ISSUE_STRATEGY_TYPE = IssueStrategyType.IssueStrategyTypeNone;
        DEFAULT_CLASSIFY_TYPE = CommodityClassifyType.CommodityClassifyTypeNone;
    }

    public CommodityClassifyReference(ClassifyValueType r11, int r12, Long r13, Long r14, IssueStrategyType r15, int r16, CommodityClassifyType r17, int r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public CommodityClassifyReference(ClassifyValueType r2, int r3, Long r4, Long r5, IssueStrategyType r6, int r7, CommodityClassifyType r8, int r9, ByteString r10) {
        super(ADAPTER, r10);
        this._value_type_value = DEFAULT_VALUE_TYPE.getValue();
        this._issue_strategy_type_value = DEFAULT_ISSUE_STRATEGY_TYPE.getValue();
        DEFAULT_CLASSIFY_TYPE.getValue();
        this.value_type = r2;
        this._value_type_value = r3;
        this.cache_ttl = r4;
        this.expire_time = r5;
        this.issue_strategy_type = r6;
        this._issue_strategy_type_value = r7;
        this.classify_type = r8;
        this._classify_type_value = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CommodityClassifyReference) == true) goto L8;
        return false;
    L8:
        CommodityClassifyReference r6 = (CommodityClassifyReference) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.value_type, r6.value_type) == false) goto L27;
        if (Internal.equals(Integer.valueOf(this._value_type_value), Integer.valueOf(r6._value_type_value)) == false) goto L27;
        if (Internal.equals(this.cache_ttl, r6.cache_ttl) == false) goto L27;
        if (Internal.equals(this.expire_time, r6.expire_time) == false) goto L27;
        if (Internal.equals(this.issue_strategy_type, r6.issue_strategy_type) == false) goto L27;
        if (Internal.equals(Integer.valueOf(this._issue_strategy_type_value), Integer.valueOf(r6._issue_strategy_type_value)) == false) goto L27;
        if (Internal.equals(this.classify_type, r6.classify_type) == false) goto L27;
        if (Internal.equals(Integer.valueOf(this._classify_type_value), Integer.valueOf(r6._classify_type_value)) == false) goto L27;
        return true;
    }

    public final int getClassify_typeValue() {
        return this._classify_type_value;
    }

    public final int getIssue_strategy_typeValue() {
        return this._issue_strategy_type_value;
    }

    public final int getValue_typeValue() {
        return this._value_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        ClassifyValueType r2 = this.value_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._value_type_value) * 37;
        Long r6 = this.cache_ttl;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.expire_time;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        IssueStrategyType r12 = this.issue_strategy_type;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this._issue_strategy_type_value) * 37;
        CommodityClassifyType r15 = this.classify_type;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = ((r14 + r3) * 37) + this._classify_type_value;
        this.hashCode = r16;
        return r16;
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
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.value_type = this.value_type;
        Builder.access$002(r0, this._value_type_value);
        r0.cache_ttl = this.cache_ttl.longValue();
        r0.expire_time = this.expire_time.longValue();
        r0.issue_strategy_type = this.issue_strategy_type;
        Builder.access$102(r0, this._issue_strategy_type_value);
        r0.classify_type = this.classify_type;
        Builder.access$202(r0, this._classify_type_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
