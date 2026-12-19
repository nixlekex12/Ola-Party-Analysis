package net.ihago.money.api.giftwall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetGiftwallEntranceRes extends AndroidMessage<GetGiftwallEntranceRes, Builder> {
    public static final ProtoAdapter<GetGiftwallEntranceRes> ADAPTER = null;
    public static final Parcelable.Creator<GetGiftwallEntranceRes> CREATOR = null;
    public static final Long DEFAULT_GIFT_NUM = null;
    public static final String DEFAULT_JUMP_URL = "";
    public static final Long DEFAULT_LITUP_NUM = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long gift_num;

    @WireField(adapter = "net.ihago.money.api.giftwall.Gift#ADAPTER", label = WireField.Label.REPEATED, tag = 13)
    public final List<Gift> gifts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long litup_num;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetGiftwallEntranceRes, Builder> {
        public long gift_num;
        public List<Gift> gifts;
        public String jump_url;
        public long litup_num;
        public Result result;

        public Builder() {
            this.gifts = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGiftwallEntranceRes build() {
            return new GetGiftwallEntranceRes(this.result, Long.valueOf(this.litup_num), Long.valueOf(this.gift_num), this.gifts, this.jump_url, super.buildUnknownFields());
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

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder litup_num(Long r3) {
            this.litup_num = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetGiftwallEntranceRes> r0 = ProtoAdapter.newMessageAdapter(GetGiftwallEntranceRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LITUP_NUM = 0L;
        DEFAULT_GIFT_NUM = 0L;
    }

    public GetGiftwallEntranceRes(Result r8, Long r9, Long r10, List<Gift> r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetGiftwallEntranceRes(Result r2, Long r3, Long r4, List<Gift> r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.litup_num = r3;
        this.gift_num = r4;
        this.gifts = Internal.immutableCopyOf("gifts", r5);
        this.jump_url = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGiftwallEntranceRes) == true) goto L8;
        return false;
    L8:
        GetGiftwallEntranceRes r6 = (GetGiftwallEntranceRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.litup_num, r6.litup_num) == false) goto L21;
        if (Internal.equals(this.gift_num, r6.gift_num) == false) goto L21;
        if (this.gifts.equals(r6.gifts) == false) goto L21;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.litup_num;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.gift_num;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.gifts.hashCode()) * 37;
        String r12 = this.jump_url;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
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
        r0.litup_num = this.litup_num.longValue();
        r0.gift_num = this.gift_num.longValue();
        r0.gifts = Internal.copyOf(this.gifts);
        r0.jump_url = this.jump_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
