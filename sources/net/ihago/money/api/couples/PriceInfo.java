package net.ihago.money.api.couples;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import net.ihago.money.api.reward.Reward;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PriceInfo extends AndroidMessage<PriceInfo, Builder> {
    public static final ProtoAdapter<PriceInfo> ADAPTER = null;
    public static final Parcelable.Creator<PriceInfo> CREATOR = null;
    public static final Integer DEFAULT_APPLY_STATUS = null;
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_CLIENT_JUMP_URL = "";
    public static final String DEFAULT_DECLARATION = "";
    public static final Long DEFAULT_GIFT_AMOUNT = null;
    public static final Long DEFAULT_GIFT_ID = null;
    public static final Long DEFAULT_GIFT_NUM = null;
    public static final Boolean DEFAULT_IS_ONLINE = null;
    public static final Long DEFAULT_TOTAL_AMOUNT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer apply_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String client_jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String declaration;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", tag = 11)
    public final Reward gift;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long gift_amount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long gift_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long gift_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean is_online;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 12)
    public final UserInfo my_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long total_amount;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 1)
    public final UserInfo user_info;

    public static final class Builder extends Message.Builder<PriceInfo, Builder> {
        public int apply_status;
        public String cid;
        public String client_jump_url;
        public String declaration;
        public Reward gift;
        public long gift_amount;
        public long gift_id;
        public long gift_num;
        public boolean is_online;
        public UserInfo my_info;
        public long total_amount;
        public UserInfo user_info;

        public Builder() {
        }

        public Builder apply_status(Integer r1) {
            this.apply_status = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PriceInfo build() {
            return new PriceInfo(this.user_info, this.declaration, Long.valueOf(this.gift_id), Long.valueOf(this.gift_num), Long.valueOf(this.gift_amount), Long.valueOf(this.total_amount), Boolean.valueOf(this.is_online), this.cid, this.client_jump_url, Integer.valueOf(this.apply_status), this.gift, this.my_info, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder client_jump_url(String r1) {
            this.client_jump_url = r1;
            return this;
        }

        public Builder declaration(String r1) {
            this.declaration = r1;
            return this;
        }

        public Builder gift(Reward r1) {
            this.gift = r1;
            return this;
        }

        public Builder gift_amount(Long r3) {
            this.gift_amount = r3.longValue();
            return this;
        }

        public Builder gift_id(Long r3) {
            this.gift_id = r3.longValue();
            return this;
        }

        public Builder gift_num(Long r3) {
            this.gift_num = r3.longValue();
            return this;
        }

        public Builder is_online(Boolean r1) {
            this.is_online = r1.booleanValue();
            return this;
        }

        public Builder my_info(UserInfo r1) {
            this.my_info = r1;
            return this;
        }

        public Builder total_amount(Long r3) {
            this.total_amount = r3.longValue();
            return this;
        }

        public Builder user_info(UserInfo r1) {
            this.user_info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PriceInfo> r0 = ProtoAdapter.newMessageAdapter(PriceInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GIFT_ID = 0L;
        DEFAULT_GIFT_NUM = 0L;
        DEFAULT_GIFT_AMOUNT = 0L;
        DEFAULT_TOTAL_AMOUNT = 0L;
        DEFAULT_IS_ONLINE = Boolean.FALSE;
        DEFAULT_APPLY_STATUS = 0;
    }

    public PriceInfo(UserInfo r15, String r16, Long r17, Long r18, Long r19, Long r20, Boolean r21, String r22, String r23, Integer r24, Reward r25, UserInfo r26) {
        this(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, ByteString.EMPTY);
    }

    public PriceInfo(UserInfo r2, String r3, Long r4, Long r5, Long r6, Long r7, Boolean r8, String r9, String r10, Integer r11, Reward r12, UserInfo r13, ByteString r14) {
        super(ADAPTER, r14);
        this.user_info = r2;
        this.declaration = r3;
        this.gift_id = r4;
        this.gift_num = r5;
        this.gift_amount = r6;
        this.total_amount = r7;
        this.is_online = r8;
        this.cid = r9;
        this.client_jump_url = r10;
        this.apply_status = r11;
        this.gift = r12;
        this.my_info = r13;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PriceInfo) == true) goto L8;
        return false;
    L8:
        PriceInfo r6 = (PriceInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L35:
        return false;
    L11:
        if (Internal.equals(this.user_info, r6.user_info) == false) goto L35;
        if (Internal.equals(this.declaration, r6.declaration) == false) goto L35;
        if (Internal.equals(this.gift_id, r6.gift_id) == false) goto L35;
        if (Internal.equals(this.gift_num, r6.gift_num) == false) goto L35;
        if (Internal.equals(this.gift_amount, r6.gift_amount) == false) goto L35;
        if (Internal.equals(this.total_amount, r6.total_amount) == false) goto L35;
        if (Internal.equals(this.is_online, r6.is_online) == false) goto L35;
        if (Internal.equals(this.cid, r6.cid) == false) goto L35;
        if (Internal.equals(this.client_jump_url, r6.client_jump_url) == false) goto L35;
        if (Internal.equals(this.apply_status, r6.apply_status) == false) goto L35;
        if (Internal.equals(this.gift, r6.gift) == false) goto L35;
        if (Internal.equals(this.my_info, r6.my_info) == false) goto L35;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L53;
        int r1 = unknownFields().hashCode() * 37;
        UserInfo r2 = this.user_info;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.declaration;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.gift_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.gift_num;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.gift_amount;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.total_amount;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Boolean r21 = this.is_online;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.cid;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.client_jump_url;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Integer r30 = this.apply_status;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Reward r33 = this.gift;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        UserInfo r36 = this.my_info;
        if (r36 == null) goto L51;
        r3 = r36.hashCode();
    L51:
        int r37 = r35 + r3;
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
        r0.user_info = this.user_info;
        r0.declaration = this.declaration;
        r0.gift_id = this.gift_id.longValue();
        r0.gift_num = this.gift_num.longValue();
        r0.gift_amount = this.gift_amount.longValue();
        r0.total_amount = this.total_amount.longValue();
        r0.is_online = this.is_online.booleanValue();
        r0.cid = this.cid;
        r0.client_jump_url = this.client_jump_url;
        r0.apply_status = this.apply_status.intValue();
        r0.gift = this.gift;
        r0.my_info = this.my_info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
