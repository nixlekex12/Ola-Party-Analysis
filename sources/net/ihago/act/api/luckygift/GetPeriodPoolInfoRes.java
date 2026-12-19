package net.ihago.act.api.luckygift;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetPeriodPoolInfoRes extends AndroidMessage<GetPeriodPoolInfoRes, Builder> {
    public static final ProtoAdapter<GetPeriodPoolInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetPeriodPoolInfoRes> CREATOR = null;
    public static final Long DEFAULT_AMOUNT = null;
    public static final String DEFAULT_ICON_URL = "";
    public static final Boolean DEFAULT_IS_LEVEL_GIFT = null;
    public static final Integer DEFAULT_USER_LEVEL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long amount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String icon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean is_level_gift;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer user_level;

    public static final class Builder extends Message.Builder<GetPeriodPoolInfoRes, Builder> {
        public long amount;
        public String icon_url;
        public boolean is_level_gift;
        public Result result;
        public int user_level;

        public Builder() {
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
        public GetPeriodPoolInfoRes build() {
            return new GetPeriodPoolInfoRes(this.result, this.icon_url, Long.valueOf(this.amount), Boolean.valueOf(this.is_level_gift), Integer.valueOf(this.user_level), super.buildUnknownFields());
        }

        public Builder icon_url(String r1) {
            this.icon_url = r1;
            return this;
        }

        public Builder is_level_gift(Boolean r1) {
            this.is_level_gift = r1.booleanValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder user_level(Integer r1) {
            this.user_level = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetPeriodPoolInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetPeriodPoolInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_AMOUNT = 0L;
        DEFAULT_IS_LEVEL_GIFT = Boolean.FALSE;
        DEFAULT_USER_LEVEL = 0;
    }

    public GetPeriodPoolInfoRes(Result r8, String r9, Long r10, Boolean r11, Integer r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetPeriodPoolInfoRes(Result r2, String r3, Long r4, Boolean r5, Integer r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.icon_url = r3;
        this.amount = r4;
        this.is_level_gift = r5;
        this.user_level = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPeriodPoolInfoRes) == true) goto L8;
        return false;
    L8:
        GetPeriodPoolInfoRes r6 = (GetPeriodPoolInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.icon_url, r6.icon_url) == false) goto L21;
        if (Internal.equals(this.amount, r6.amount) == false) goto L21;
        if (Internal.equals(this.is_level_gift, r6.is_level_gift) == false) goto L21;
        if (Internal.equals(this.user_level, r6.user_level) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.icon_url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.amount;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.is_level_gift;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.user_level;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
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
        r0.result = this.result;
        r0.icon_url = this.icon_url;
        r0.amount = this.amount.longValue();
        r0.is_level_gift = this.is_level_gift.booleanValue();
        r0.user_level = this.user_level.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
