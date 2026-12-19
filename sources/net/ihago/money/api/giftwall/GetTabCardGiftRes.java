package net.ihago.money.api.giftwall;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetTabCardGiftRes extends AndroidMessage<GetTabCardGiftRes, Builder> {
    public static final ProtoAdapter<GetTabCardGiftRes> ADAPTER = null;
    public static final Parcelable.Creator<GetTabCardGiftRes> CREATOR = null;
    public static final Long DEFAULT_CARD_NUM = null;
    public static final Long DEFAULT_GIFT_NUM = null;
    public static final Long DEFAULT_LITUP_CARD = null;
    public static final Long DEFAULT_LITUP_GIFT = null;
    public static final Long DEFAULT_TAB_ID = null;
    public static final Long DEFAULT_WIN_RATE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long card_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long gift_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long litup_card;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long litup_gift;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 21)
    public final Long tab_id;

    @WireField(adapter = "net.ihago.money.api.giftwall.TabInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 20)
    public final List<TabInfo> tab_infos;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 10)
    public final UserInfo uinfo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 15)
    public final Long win_rate;

    public static final class Builder extends Message.Builder<GetTabCardGiftRes, Builder> {
        public long card_num;
        public long gift_num;
        public long litup_card;
        public long litup_gift;
        public Result result;
        public long tab_id;
        public List<TabInfo> tab_infos;
        public UserInfo uinfo;
        public long win_rate;

        public Builder() {
            this.tab_infos = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTabCardGiftRes build() {
            return new GetTabCardGiftRes(this.result, this.uinfo, Long.valueOf(this.litup_gift), Long.valueOf(this.gift_num), Long.valueOf(this.litup_card), Long.valueOf(this.card_num), Long.valueOf(this.win_rate), this.tab_infos, Long.valueOf(this.tab_id), super.buildUnknownFields());
        }

        public Builder card_num(Long r3) {
            this.card_num = r3.longValue();
            return this;
        }

        public Builder gift_num(Long r3) {
            this.gift_num = r3.longValue();
            return this;
        }

        public Builder litup_card(Long r3) {
            this.litup_card = r3.longValue();
            return this;
        }

        public Builder litup_gift(Long r3) {
            this.litup_gift = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder tab_id(Long r3) {
            this.tab_id = r3.longValue();
            return this;
        }

        public Builder tab_infos(List<TabInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.tab_infos = r1;
            return this;
        }

        public Builder uinfo(UserInfo r1) {
            this.uinfo = r1;
            return this;
        }

        public Builder win_rate(Long r3) {
            this.win_rate = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetTabCardGiftRes> r0 = ProtoAdapter.newMessageAdapter(GetTabCardGiftRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LITUP_GIFT = 0L;
        DEFAULT_GIFT_NUM = 0L;
        DEFAULT_LITUP_CARD = 0L;
        DEFAULT_CARD_NUM = 0L;
        DEFAULT_WIN_RATE = 0L;
        DEFAULT_TAB_ID = 0L;
    }

    public GetTabCardGiftRes(Result r12, UserInfo r13, Long r14, Long r15, Long r16, Long r17, Long r18, List<TabInfo> r19, Long r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public GetTabCardGiftRes(Result r2, UserInfo r3, Long r4, Long r5, Long r6, Long r7, Long r8, List<TabInfo> r9, Long r10, ByteString r11) {
        super(ADAPTER, r11);
        this.result = r2;
        this.uinfo = r3;
        this.litup_gift = r4;
        this.gift_num = r5;
        this.litup_card = r6;
        this.card_num = r7;
        this.win_rate = r8;
        this.tab_infos = Internal.immutableCopyOf("tab_infos", r9);
        this.tab_id = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTabCardGiftRes) == true) goto L8;
        return false;
    L8:
        GetTabCardGiftRes r6 = (GetTabCardGiftRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L29;
        if (Internal.equals(this.uinfo, r6.uinfo) == false) goto L29;
        if (Internal.equals(this.litup_gift, r6.litup_gift) == false) goto L29;
        if (Internal.equals(this.gift_num, r6.gift_num) == false) goto L29;
        if (Internal.equals(this.litup_card, r6.litup_card) == false) goto L29;
        if (Internal.equals(this.card_num, r6.card_num) == false) goto L29;
        if (Internal.equals(this.win_rate, r6.win_rate) == false) goto L29;
        if (this.tab_infos.equals(r6.tab_infos) == false) goto L29;
        if (Internal.equals(this.tab_id, r6.tab_id) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        UserInfo r6 = this.uinfo;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.litup_gift;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.gift_num;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.litup_card;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.card_num;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.win_rate;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (((r20 + r22) * 37) + this.tab_infos.hashCode()) * 37;
        Long r24 = this.tab_id;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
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
        r0.result = this.result;
        r0.uinfo = this.uinfo;
        r0.litup_gift = this.litup_gift.longValue();
        r0.gift_num = this.gift_num.longValue();
        r0.litup_card = this.litup_card.longValue();
        r0.card_num = this.card_num.longValue();
        r0.win_rate = this.win_rate.longValue();
        r0.tab_infos = Internal.copyOf(this.tab_infos);
        r0.tab_id = this.tab_id.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
