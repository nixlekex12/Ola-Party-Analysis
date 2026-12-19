package net.ihago.money.api.giftwall;

import android.os.Parcelable;
import com.huawei.hms.api.ConnectionResult;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetGiftwallRes extends AndroidMessage<GetGiftwallRes, Builder> {
    public static final ProtoAdapter<GetGiftwallRes> ADAPTER = null;
    public static final Parcelable.Creator<GetGiftwallRes> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final Long DEFAULT_GIFT_NUM = null;
    public static final Boolean DEFAULT_IS_MY_GIFTWALL = null;
    public static final Boolean DEFAULT_IS_SHARE = null;
    public static final Long DEFAULT_LITUP_NUM = null;
    public static final Long DEFAULT_LITUP_PROPSID = null;
    public static final Long DEFAULT_MY_NOLITUP_NUM = null;
    public static final String DEFAULT_NICK = "";
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 15)
    public final Long gift_num;

    @WireField(adapter = "net.ihago.money.api.giftwall.Gift#ADAPTER", label = WireField.Label.REPEATED, tag = 17)
    public final List<Gift> gifts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 20)
    public final Boolean is_my_giftwall;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 18)
    public final Boolean is_share;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long litup_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 21)
    public final Long litup_propsid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final Long my_nolitup_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String nick;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long uid;

    public static final class Builder extends Message.Builder<GetGiftwallRes, Builder> {
        public String avatar;
        public long gift_num;
        public List<Gift> gifts;
        public boolean is_my_giftwall;
        public boolean is_share;
        public long litup_num;
        public long litup_propsid;
        public long my_nolitup_num;
        public String nick;
        public Result result;
        public long uid;

        public Builder() {
            this.gifts = Internal.newMutableList();
        }

        public Builder avatar(String r1) {
            this.avatar = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGiftwallRes build() {
            return new GetGiftwallRes(this.result, Long.valueOf(this.uid), this.nick, this.avatar, Long.valueOf(this.litup_num), Long.valueOf(this.gift_num), this.gifts, Boolean.valueOf(this.is_share), Long.valueOf(this.my_nolitup_num), Boolean.valueOf(this.is_my_giftwall), Long.valueOf(this.litup_propsid), super.buildUnknownFields());
        }

        public Builder gift_num(Long r3) {
            this.gift_num = r3.longValue();
            return this;
        }

        public Builder gifts(List<Gift> r1) {
            Internal.checkElementsNotNull(r1);
            this.gifts = r1;
            return this;
        }

        public Builder is_my_giftwall(Boolean r1) {
            this.is_my_giftwall = r1.booleanValue();
            return this;
        }

        public Builder is_share(Boolean r1) {
            this.is_share = r1.booleanValue();
            return this;
        }

        public Builder litup_num(Long r3) {
            this.litup_num = r3.longValue();
            return this;
        }

        public Builder litup_propsid(Long r3) {
            this.litup_propsid = r3.longValue();
            return this;
        }

        public Builder my_nolitup_num(Long r3) {
            this.my_nolitup_num = r3.longValue();
            return this;
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetGiftwallRes> r0 = ProtoAdapter.newMessageAdapter(GetGiftwallRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_LITUP_NUM = 0L;
        DEFAULT_GIFT_NUM = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_IS_SHARE = r1;
        DEFAULT_MY_NOLITUP_NUM = 0L;
        DEFAULT_IS_MY_GIFTWALL = r1;
        DEFAULT_LITUP_PROPSID = 0L;
    }

    public GetGiftwallRes(Result r14, Long r15, String r16, String r17, Long r18, Long r19, List<Gift> r20, Boolean r21, Long r22, Boolean r23, Long r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public GetGiftwallRes(Result r2, Long r3, String r4, String r5, Long r6, Long r7, List<Gift> r8, Boolean r9, Long r10, Boolean r11, Long r12, ByteString r13) {
        super(ADAPTER, r13);
        this.result = r2;
        this.uid = r3;
        this.nick = r4;
        this.avatar = r5;
        this.litup_num = r6;
        this.gift_num = r7;
        this.gifts = Internal.immutableCopyOf("gifts", r8);
        this.is_share = r9;
        this.my_nolitup_num = r10;
        this.is_my_giftwall = r11;
        this.litup_propsid = r12;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGiftwallRes) == true) goto L8;
        return false;
    L8:
        GetGiftwallRes r6 = (GetGiftwallRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L33:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L33;
        if (Internal.equals(this.uid, r6.uid) == false) goto L33;
        if (Internal.equals(this.nick, r6.nick) == false) goto L33;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L33;
        if (Internal.equals(this.litup_num, r6.litup_num) == false) goto L33;
        if (Internal.equals(this.gift_num, r6.gift_num) == false) goto L33;
        if (this.gifts.equals(r6.gifts) == false) goto L33;
        if (Internal.equals(this.is_share, r6.is_share) == false) goto L33;
        if (Internal.equals(this.my_nolitup_num, r6.my_nolitup_num) == false) goto L33;
        if (Internal.equals(this.is_my_giftwall, r6.is_my_giftwall) == false) goto L33;
        if (Internal.equals(this.litup_propsid, r6.litup_propsid) == false) goto L33;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L45;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.nick;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.avatar;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.litup_num;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.gift_num;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (((r17 + r19) * 37) + this.gifts.hashCode()) * 37;
        Boolean r21 = this.is_share;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.my_nolitup_num;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Boolean r27 = this.is_my_giftwall;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.litup_propsid;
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
        r0.result = this.result;
        r0.uid = this.uid.longValue();
        r0.nick = this.nick;
        r0.avatar = this.avatar;
        r0.litup_num = this.litup_num.longValue();
        r0.gift_num = this.gift_num.longValue();
        r0.gifts = Internal.copyOf(this.gifts);
        r0.is_share = this.is_share.booleanValue();
        r0.my_nolitup_num = this.my_nolitup_num.longValue();
        r0.is_my_giftwall = this.is_my_giftwall.booleanValue();
        r0.litup_propsid = this.litup_propsid.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
