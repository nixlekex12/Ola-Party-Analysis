package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MallCouponExtend extends AndroidMessage<MallCouponExtend, Builder> {
    public static final ProtoAdapter<MallCouponExtend> ADAPTER = null;
    public static final Parcelable.Creator<MallCouponExtend> CREATOR = null;
    public static final Long DEFAULT_AMOUNT = null;
    public static final MallCouponCommentType DEFAULT_COMMENT_TYPE = null;
    public static final Long DEFAULT_DISCOUNT = null;
    public static final Boolean DEFAULT_HAS_LIMIT_CATEGORY = null;
    public static final Boolean DEFAULT_HAS_LIMIT_COMMODITY = null;
    public static final Boolean DEFAULT_HAS_USAGE_LIMIT = null;
    public static final MallCouponType DEFAULT_TYPE = null;
    public static final Long DEFAULT_USAGE_LIMIT_AMOUNT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _comment_type_value;
    private int _type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long amount;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.MallCouponCommentType#ADAPTER", tag = 10)
    public final MallCouponCommentType comment_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final Map<String, String> comments;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long discount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public final Boolean has_limit_category;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public final Boolean has_limit_commodity;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean has_usage_limit;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.MallCategory#ADAPTER", label = WireField.Label.REPEATED, tag = 7)
    public final List<MallCategory> limit_categories;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.CommodityItem#ADAPTER", label = WireField.Label.REPEATED, tag = 9)
    public final List<CommodityItem> limit_commodities;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.MallCouponType#ADAPTER", tag = 1)
    public final MallCouponType type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long usage_limit_amount;

    public static final class Builder extends Message.Builder<MallCouponExtend, Builder> {
        private int _comment_type_value;
        private int _type_value;
        public long amount;
        public MallCouponCommentType comment_type;
        public Map<String, String> comments;
        public long discount;
        public boolean has_limit_category;
        public boolean has_limit_commodity;
        public boolean has_usage_limit;
        public List<MallCategory> limit_categories;
        public List<CommodityItem> limit_commodities;
        public MallCouponType type;
        public long usage_limit_amount;

        public Builder() {
            this.limit_categories = Internal.newMutableList();
            this.limit_commodities = Internal.newMutableList();
            this.comments = Internal.newMutableMap();
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._type_value = r1;
            return r1;
        }

        static /* synthetic */ int access$102(Builder r0, int r1) {
            r0._comment_type_value = r1;
            return r1;
        }

        public Builder amount(Long r3) {
            this.amount = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MallCouponExtend build() {
            return new MallCouponExtend(this.type, this._type_value, Long.valueOf(this.amount), Long.valueOf(this.discount), Boolean.valueOf(this.has_usage_limit), Long.valueOf(this.usage_limit_amount), Boolean.valueOf(this.has_limit_category), this.limit_categories, Boolean.valueOf(this.has_limit_commodity), this.limit_commodities, this.comment_type, this._comment_type_value, this.comments, super.buildUnknownFields());
        }

        public Builder comment_type(MallCouponCommentType r2) {
            this.comment_type = r2;
            if (r2 == MallCouponCommentType.UNRECOGNIZED) goto L5;
            this._comment_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder comments(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.comments = r1;
            return this;
        }

        public Builder discount(Long r3) {
            this.discount = r3.longValue();
            return this;
        }

        public Builder has_limit_category(Boolean r1) {
            this.has_limit_category = r1.booleanValue();
            return this;
        }

        public Builder has_limit_commodity(Boolean r1) {
            this.has_limit_commodity = r1.booleanValue();
            return this;
        }

        public Builder has_usage_limit(Boolean r1) {
            this.has_usage_limit = r1.booleanValue();
            return this;
        }

        public Builder limit_categories(List<MallCategory> r1) {
            Internal.checkElementsNotNull(r1);
            this.limit_categories = r1;
            return this;
        }

        public Builder limit_commodities(List<CommodityItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.limit_commodities = r1;
            return this;
        }

        public Builder type(MallCouponType r2) {
            this.type = r2;
            if (r2 == MallCouponType.UNRECOGNIZED) goto L5;
            this._type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder usage_limit_amount(Long r3) {
            this.usage_limit_amount = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<MallCouponExtend> r0 = ProtoAdapter.newMessageAdapter(MallCouponExtend.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = MallCouponType.MallCouponTypeNone;
        DEFAULT_AMOUNT = 0L;
        DEFAULT_DISCOUNT = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_HAS_USAGE_LIMIT = r1;
        DEFAULT_USAGE_LIMIT_AMOUNT = 0L;
        DEFAULT_HAS_LIMIT_CATEGORY = r1;
        DEFAULT_HAS_LIMIT_COMMODITY = r1;
        DEFAULT_COMMENT_TYPE = MallCouponCommentType.MallCouponCommentTypeNone;
    }

    public MallCouponExtend(MallCouponType r16, int r17, Long r18, Long r19, Boolean r20, Long r21, Boolean r22, List<MallCategory> r23, Boolean r24, List<CommodityItem> r25, MallCouponCommentType r26, int r27, Map<String, String> r28) {
        this(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, ByteString.EMPTY);
    }

    public MallCouponExtend(MallCouponType r2, int r3, Long r4, Long r5, Boolean r6, Long r7, Boolean r8, List<MallCategory> r9, Boolean r10, List<CommodityItem> r11, MallCouponCommentType r12, int r13, Map<String, String> r14, ByteString r15) {
        super(ADAPTER, r15);
        this._type_value = DEFAULT_TYPE.getValue();
        this._comment_type_value = DEFAULT_COMMENT_TYPE.getValue();
        this.type = r2;
        this._type_value = r3;
        this.amount = r4;
        this.discount = r5;
        this.has_usage_limit = r6;
        this.usage_limit_amount = r7;
        this.has_limit_category = r8;
        this.limit_categories = Internal.immutableCopyOf("limit_categories", r9);
        this.has_limit_commodity = r10;
        this.limit_commodities = Internal.immutableCopyOf("limit_commodities", r11);
        this.comment_type = r12;
        this._comment_type_value = r13;
        this.comments = Internal.immutableCopyOf("comments", r14);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MallCouponExtend) == true) goto L8;
        return false;
    L8:
        MallCouponExtend r6 = (MallCouponExtend) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L37:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L37;
        if (Internal.equals(Integer.valueOf(this._type_value), Integer.valueOf(r6._type_value)) == false) goto L37;
        if (Internal.equals(this.amount, r6.amount) == false) goto L37;
        if (Internal.equals(this.discount, r6.discount) == false) goto L37;
        if (Internal.equals(this.has_usage_limit, r6.has_usage_limit) == false) goto L37;
        if (Internal.equals(this.usage_limit_amount, r6.usage_limit_amount) == false) goto L37;
        if (Internal.equals(this.has_limit_category, r6.has_limit_category) == false) goto L37;
        if (this.limit_categories.equals(r6.limit_categories) == false) goto L37;
        if (Internal.equals(this.has_limit_commodity, r6.has_limit_commodity) == false) goto L37;
        if (this.limit_commodities.equals(r6.limit_commodities) == false) goto L37;
        if (Internal.equals(this.comment_type, r6.comment_type) == false) goto L37;
        if (Internal.equals(Integer.valueOf(this._comment_type_value), Integer.valueOf(r6._comment_type_value)) == false) goto L37;
        if (this.comments.equals(r6.comments) == false) goto L37;
        return true;
    }

    public final int getComment_typeValue() {
        return this._comment_type_value;
    }

    public final int getTypeValue() {
        return this._type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        MallCouponType r2 = this.type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._type_value) * 37;
        Long r6 = this.amount;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.discount;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.has_usage_limit;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.usage_limit_amount;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Boolean r18 = this.has_limit_category;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (((r17 + r19) * 37) + this.limit_categories.hashCode()) * 37;
        Boolean r21 = this.has_limit_commodity;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (((r20 + r22) * 37) + this.limit_commodities.hashCode()) * 37;
        MallCouponCommentType r24 = this.comment_type;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = ((((r23 + r3) * 37) + this._comment_type_value) * 37) + this.comments.hashCode();
        this.hashCode = r25;
        return r25;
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
    L37:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.type = this.type;
        Builder.access$002(r0, this._type_value);
        r0.amount = this.amount.longValue();
        r0.discount = this.discount.longValue();
        r0.has_usage_limit = this.has_usage_limit.booleanValue();
        r0.usage_limit_amount = this.usage_limit_amount.longValue();
        r0.has_limit_category = this.has_limit_category.booleanValue();
        r0.limit_categories = Internal.copyOf(this.limit_categories);
        r0.has_limit_commodity = this.has_limit_commodity.booleanValue();
        r0.limit_commodities = Internal.copyOf(this.limit_commodities);
        r0.comment_type = this.comment_type;
        Builder.access$102(r0, this._comment_type_value);
        r0.comments = Internal.copyOf(this.comments);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
