package net.ihago.money.api.dressup;

import android.os.Parcelable;
import biz.UserInfo;
import com.alibaba.sdk.android.oss_android_sdk.BuildConfig;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class DressLog extends AndroidMessage<DressLog, Builder> {
    public static final ProtoAdapter<DressLog> ADAPTER = null;
    public static final Parcelable.Creator<DressLog> CREATOR = null;
    public static final Long DEFAULT_DISCOUNT = null;
    public static final Long DEFAULT_EXPIRE_AT = null;
    public static final Integer DEFAULT_LOG_TYPE = null;
    public static final String DEFAULT_NAME = "";
    public static final Long DEFAULT_PRICE = null;
    public static final Long DEFAULT_TS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.dressup.ActivityInfo#ADAPTER", tag = 12)
    public final ActivityInfo activity;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = BuildConfig.VERSION_CODE)
    public final Long discount;

    @WireField(adapter = "net.ihago.money.api.dressup.DressItem#ADAPTER", tag = 1)
    public final DressItem dress;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 20)
    public final Long expire_at;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer log_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 30)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long price;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 11)
    public final UserInfo receiver;

    @WireField(adapter = "net.ihago.money.api.dressup.DressSale#ADAPTER", tag = 13)
    public final DressSale sale_info;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 10)
    public final UserInfo sender;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long ts;

    public static final class Builder extends Message.Builder<DressLog, Builder> {
        public ActivityInfo activity;
        public long discount;
        public DressItem dress;
        public long expire_at;
        public int log_type;
        public String name;
        public long price;
        public UserInfo receiver;
        public DressSale sale_info;
        public UserInfo sender;
        public long ts;

        public Builder() {
        }

        public Builder activity(ActivityInfo r1) {
            this.activity = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public DressLog build() {
            return new DressLog(this.dress, Integer.valueOf(this.log_type), Long.valueOf(this.price), Long.valueOf(this.ts), this.sender, this.receiver, this.activity, this.sale_info, Long.valueOf(this.expire_at), this.name, Long.valueOf(this.discount), super.buildUnknownFields());
        }

        public Builder discount(Long r3) {
            this.discount = r3.longValue();
            return this;
        }

        public Builder dress(DressItem r1) {
            this.dress = r1;
            return this;
        }

        public Builder expire_at(Long r3) {
            this.expire_at = r3.longValue();
            return this;
        }

        public Builder log_type(Integer r1) {
            this.log_type = r1.intValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder price(Long r3) {
            this.price = r3.longValue();
            return this;
        }

        public Builder receiver(UserInfo r1) {
            this.receiver = r1;
            return this;
        }

        public Builder sale_info(DressSale r1) {
            this.sale_info = r1;
            return this;
        }

        public Builder sender(UserInfo r1) {
            this.sender = r1;
            return this;
        }

        public Builder ts(Long r3) {
            this.ts = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<DressLog> r0 = ProtoAdapter.newMessageAdapter(DressLog.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LOG_TYPE = 0;
        DEFAULT_PRICE = 0L;
        DEFAULT_TS = 0L;
        DEFAULT_EXPIRE_AT = 0L;
        DEFAULT_DISCOUNT = 0L;
    }

    public DressLog(DressItem r14, Integer r15, Long r16, Long r17, UserInfo r18, UserInfo r19, ActivityInfo r20, DressSale r21, Long r22, String r23, Long r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public DressLog(DressItem r2, Integer r3, Long r4, Long r5, UserInfo r6, UserInfo r7, ActivityInfo r8, DressSale r9, Long r10, String r11, Long r12, ByteString r13) {
        super(ADAPTER, r13);
        this.dress = r2;
        this.log_type = r3;
        this.price = r4;
        this.ts = r5;
        this.sender = r6;
        this.receiver = r7;
        this.activity = r8;
        this.sale_info = r9;
        this.expire_at = r10;
        this.name = r11;
        this.discount = r12;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof DressLog) == true) goto L8;
        return false;
    L8:
        DressLog r6 = (DressLog) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L33:
        return false;
    L11:
        if (Internal.equals(this.dress, r6.dress) == false) goto L33;
        if (Internal.equals(this.log_type, r6.log_type) == false) goto L33;
        if (Internal.equals(this.price, r6.price) == false) goto L33;
        if (Internal.equals(this.ts, r6.ts) == false) goto L33;
        if (Internal.equals(this.sender, r6.sender) == false) goto L33;
        if (Internal.equals(this.receiver, r6.receiver) == false) goto L33;
        if (Internal.equals(this.activity, r6.activity) == false) goto L33;
        if (Internal.equals(this.sale_info, r6.sale_info) == false) goto L33;
        if (Internal.equals(this.expire_at, r6.expire_at) == false) goto L33;
        if (Internal.equals(this.name, r6.name) == false) goto L33;
        if (Internal.equals(this.discount, r6.discount) == false) goto L33;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L49;
        int r1 = unknownFields().hashCode() * 37;
        DressItem r2 = this.dress;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.log_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.price;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.ts;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        UserInfo r15 = this.sender;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        UserInfo r18 = this.receiver;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        ActivityInfo r21 = this.activity;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        DressSale r24 = this.sale_info;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.expire_at;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.name;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Long r33 = this.discount;
        if (r33 == null) goto L47;
        r3 = r33.hashCode();
    L47:
        int r34 = r32 + r3;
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
        r0.dress = this.dress;
        r0.log_type = this.log_type.intValue();
        r0.price = this.price.longValue();
        r0.ts = this.ts.longValue();
        r0.sender = this.sender;
        r0.receiver = this.receiver;
        r0.activity = this.activity;
        r0.sale_info = this.sale_info;
        r0.expire_at = this.expire_at.longValue();
        r0.name = this.name;
        r0.discount = this.discount.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
