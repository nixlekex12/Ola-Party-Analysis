package net.ihago.money.api.dressup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetPaletteInfoRes extends AndroidMessage<GetPaletteInfoRes, Builder> {
    public static final ProtoAdapter<GetPaletteInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetPaletteInfoRes> CREATOR = null;
    public static final Integer DEFAULT_CATEGORY = null;
    public static final Boolean DEFAULT_UNLOCK = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.dressup.BagItem#ADAPTER", tag = 21)
    public final BagItem bag_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer category;

    @WireField(adapter = "net.ihago.money.api.dressup.MallItem#ADAPTER", tag = 10)
    public final MallItem mall_info;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 20)
    public final Boolean unlock;

    public static final class Builder extends Message.Builder<GetPaletteInfoRes, Builder> {
        public BagItem bag_info;
        public int category;
        public MallItem mall_info;
        public Result result;
        public boolean unlock;

        public Builder() {
        }

        public Builder bag_info(BagItem r1) {
            this.bag_info = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPaletteInfoRes build() {
            return new GetPaletteInfoRes(this.result, this.mall_info, Integer.valueOf(this.category), Boolean.valueOf(this.unlock), this.bag_info, super.buildUnknownFields());
        }

        public Builder category(Integer r1) {
            this.category = r1.intValue();
            return this;
        }

        public Builder mall_info(MallItem r1) {
            this.mall_info = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder unlock(Boolean r1) {
            this.unlock = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetPaletteInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetPaletteInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CATEGORY = 0;
        DEFAULT_UNLOCK = Boolean.FALSE;
    }

    public GetPaletteInfoRes(Result r8, MallItem r9, Integer r10, Boolean r11, BagItem r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetPaletteInfoRes(Result r2, MallItem r3, Integer r4, Boolean r5, BagItem r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.mall_info = r3;
        this.category = r4;
        this.unlock = r5;
        this.bag_info = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPaletteInfoRes) == true) goto L8;
        return false;
    L8:
        GetPaletteInfoRes r6 = (GetPaletteInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.mall_info, r6.mall_info) == false) goto L21;
        if (Internal.equals(this.category, r6.category) == false) goto L21;
        if (Internal.equals(this.unlock, r6.unlock) == false) goto L21;
        if (Internal.equals(this.bag_info, r6.bag_info) == false) goto L21;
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
        MallItem r6 = this.mall_info;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.category;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.unlock;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        BagItem r15 = this.bag_info;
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
        r0.mall_info = this.mall_info;
        r0.category = this.category.intValue();
        r0.unlock = this.unlock.booleanValue();
        r0.bag_info = this.bag_info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
