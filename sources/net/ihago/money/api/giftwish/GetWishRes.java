package net.ihago.money.api.giftwish;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetWishRes extends AndroidMessage<GetWishRes, Builder> {
    public static final ProtoAdapter<GetWishRes> ADAPTER = null;
    public static final Parcelable.Creator<GetWishRes> CREATOR = null;
    public static final Boolean DEFAULT_ENABLE = null;
    public static final String DEFAULT_JUMP_URL = "";
    public static final Long DEFAULT_UID = null;
    public static final Boolean DEFAULT_VALID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean enable;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String jump_url;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean valid;

    @WireField(adapter = "net.ihago.money.api.giftwish.WishItem#ADAPTER", tag = 10)
    public final WishItem wish;

    public static final class Builder extends Message.Builder<GetWishRes, Builder> {
        public boolean enable;
        public String jump_url;
        public Result result;
        public long uid;
        public boolean valid;
        public WishItem wish;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetWishRes build() {
            return new GetWishRes(this.result, Long.valueOf(this.uid), Boolean.valueOf(this.enable), Boolean.valueOf(this.valid), this.wish, this.jump_url, super.buildUnknownFields());
        }

        public Builder enable(Boolean r1) {
            this.enable = r1.booleanValue();
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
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

        public Builder valid(Boolean r1) {
            this.valid = r1.booleanValue();
            return this;
        }

        public Builder wish(WishItem r1) {
            this.wish = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetWishRes> r0 = ProtoAdapter.newMessageAdapter(GetWishRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_ENABLE = r1;
        DEFAULT_VALID = r1;
    }

    public GetWishRes(Result r9, Long r10, Boolean r11, Boolean r12, WishItem r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetWishRes(Result r2, Long r3, Boolean r4, Boolean r5, WishItem r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.uid = r3;
        this.enable = r4;
        this.valid = r5;
        this.wish = r6;
        this.jump_url = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetWishRes) == true) goto L8;
        return false;
    L8:
        GetWishRes r6 = (GetWishRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.uid, r6.uid) == false) goto L23;
        if (Internal.equals(this.enable, r6.enable) == false) goto L23;
        if (Internal.equals(this.valid, r6.valid) == false) goto L23;
        if (Internal.equals(this.wish, r6.wish) == false) goto L23;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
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
        Boolean r9 = this.enable;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.valid;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        WishItem r15 = this.wish;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.jump_url;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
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
    L29:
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
        r0.enable = this.enable.booleanValue();
        r0.valid = this.valid.booleanValue();
        r0.wish = this.wish;
        r0.jump_url = this.jump_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
