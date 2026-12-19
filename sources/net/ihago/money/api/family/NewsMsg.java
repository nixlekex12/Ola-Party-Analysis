package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import moneycom.yy.hiyo.proto.User;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NewsMsg extends AndroidMessage<NewsMsg, Builder> {
    public static final ProtoAdapter<NewsMsg> ADAPTER = null;
    public static final Parcelable.Creator<NewsMsg> CREATOR = null;
    public static final Integer DEFAULT_GIFT_AMOUNT = null;
    public static final Integer DEFAULT_GIFT_ID = null;
    public static final Long DEFAULT_ID = null;
    public static final Integer DEFAULT_IDENTITY = null;
    public static final NewsType DEFAULT_NEWS_TYPE = null;
    public static final Long DEFAULT_SCORE = null;
    public static final Long DEFAULT_UPDATE_TIME = null;
    public static final Integer DEFAULT_UPGRADED_LV = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _news_type_value;

    @WireField(adapter = "net.ihago.money.api.family.FamilySimpleInfo#ADAPTER", tag = 3)
    public final FamilySimpleInfo family_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer gift_amount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer gift_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer identity;

    @WireField(adapter = "net.ihago.money.api.family.NewsType#ADAPTER", tag = 2)
    public final NewsType news_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long score;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 20)
    public final Long update_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer upgraded_lv;

    @WireField(adapter = "moneycom.yy.hiyo.proto.User#ADAPTER", tag = 4)
    public final User user;

    public static final class Builder extends Message.Builder<NewsMsg, Builder> {
        private int _news_type_value;
        public FamilySimpleInfo family_info;
        public int gift_amount;
        public int gift_id;
        public long id;
        public int identity;
        public NewsType news_type;
        public long score;
        public long update_time;
        public int upgraded_lv;
        public User user;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._news_type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NewsMsg build() {
            return new NewsMsg(Long.valueOf(this.id), this.news_type, this._news_type_value, this.family_info, this.user, Integer.valueOf(this.gift_id), Integer.valueOf(this.gift_amount), Long.valueOf(this.score), Integer.valueOf(this.upgraded_lv), Integer.valueOf(this.identity), Long.valueOf(this.update_time), super.buildUnknownFields());
        }

        public Builder family_info(FamilySimpleInfo r1) {
            this.family_info = r1;
            return this;
        }

        public Builder gift_amount(Integer r1) {
            this.gift_amount = r1.intValue();
            return this;
        }

        public Builder gift_id(Integer r1) {
            this.gift_id = r1.intValue();
            return this;
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder identity(Integer r1) {
            this.identity = r1.intValue();
            return this;
        }

        public Builder news_type(NewsType r2) {
            this.news_type = r2;
            if (r2 == NewsType.UNRECOGNIZED) goto L5;
            this._news_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder score(Long r3) {
            this.score = r3.longValue();
            return this;
        }

        public Builder update_time(Long r3) {
            this.update_time = r3.longValue();
            return this;
        }

        public Builder upgraded_lv(Integer r1) {
            this.upgraded_lv = r1.intValue();
            return this;
        }

        public Builder user(User r1) {
            this.user = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<NewsMsg> r0 = ProtoAdapter.newMessageAdapter(NewsMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_NEWS_TYPE = NewsType.NEWS_TYPE_SEND_GIFT;
        DEFAULT_GIFT_ID = 0;
        DEFAULT_GIFT_AMOUNT = 0;
        DEFAULT_SCORE = 0L;
        DEFAULT_UPGRADED_LV = 0;
        DEFAULT_IDENTITY = 0;
        DEFAULT_UPDATE_TIME = 0L;
    }

    public NewsMsg(Long r14, NewsType r15, int r16, FamilySimpleInfo r17, User r18, Integer r19, Integer r20, Long r21, Integer r22, Integer r23, Long r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public NewsMsg(Long r2, NewsType r3, int r4, FamilySimpleInfo r5, User r6, Integer r7, Integer r8, Long r9, Integer r10, Integer r11, Long r12, ByteString r13) {
        super(ADAPTER, r13);
        DEFAULT_NEWS_TYPE.getValue();
        this.id = r2;
        this.news_type = r3;
        this._news_type_value = r4;
        this.family_info = r5;
        this.user = r6;
        this.gift_id = r7;
        this.gift_amount = r8;
        this.score = r9;
        this.upgraded_lv = r10;
        this.identity = r11;
        this.update_time = r12;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NewsMsg) == true) goto L8;
        return false;
    L8:
        NewsMsg r6 = (NewsMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L33:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L33;
        if (Internal.equals(this.news_type, r6.news_type) == false) goto L33;
        if (Internal.equals(Integer.valueOf(this._news_type_value), Integer.valueOf(r6._news_type_value)) == false) goto L33;
        if (Internal.equals(this.family_info, r6.family_info) == false) goto L33;
        if (Internal.equals(this.user, r6.user) == false) goto L33;
        if (Internal.equals(this.gift_id, r6.gift_id) == false) goto L33;
        if (Internal.equals(this.gift_amount, r6.gift_amount) == false) goto L33;
        if (Internal.equals(this.score, r6.score) == false) goto L33;
        if (Internal.equals(this.upgraded_lv, r6.upgraded_lv) == false) goto L33;
        if (Internal.equals(this.identity, r6.identity) == false) goto L33;
        if (Internal.equals(this.update_time, r6.update_time) == false) goto L33;
        return true;
    }

    public final int getNews_typeValue() {
        return this._news_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L45;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        NewsType r6 = this.news_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._news_type_value) * 37;
        FamilySimpleInfo r9 = this.family_info;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        User r12 = this.user;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.gift_id;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.gift_amount;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.score;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.upgraded_lv;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Integer r27 = this.identity;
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
        r0.id = this.id.longValue();
        r0.news_type = this.news_type;
        Builder.access$002(r0, this._news_type_value);
        r0.family_info = this.family_info;
        r0.user = this.user;
        r0.gift_id = this.gift_id.intValue();
        r0.gift_amount = this.gift_amount.intValue();
        r0.score = this.score.longValue();
        r0.upgraded_lv = this.upgraded_lv.intValue();
        r0.identity = this.identity.intValue();
        r0.update_time = this.update_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
