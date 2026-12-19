package net.ihago.money.api.newuserlabel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import net.ihago.money.api.reward.Reward;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetMicGiftRes extends AndroidMessage<GetMicGiftRes, Builder> {
    public static final ProtoAdapter<GetMicGiftRes> ADAPTER = null;
    public static final Parcelable.Creator<GetMicGiftRes> CREATOR = null;
    public static final Boolean DEFAULT_CAN_GET = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean can_get;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", tag = 10)
    public final Reward gift;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetMicGiftRes, Builder> {
        public boolean can_get;
        public Reward gift;
        public Result result;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMicGiftRes build() {
            return new GetMicGiftRes(this.result, this.gift, Boolean.valueOf(this.can_get), super.buildUnknownFields());
        }

        public Builder can_get(Boolean r1) {
            this.can_get = r1.booleanValue();
            return this;
        }

        public Builder gift(Reward r1) {
            this.gift = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetMicGiftRes> r0 = ProtoAdapter.newMessageAdapter(GetMicGiftRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CAN_GET = Boolean.FALSE;
    }

    public GetMicGiftRes(Result r2, Reward r3, Boolean r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetMicGiftRes(Result r2, Reward r3, Boolean r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.gift = r3;
        this.can_get = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMicGiftRes) == true) goto L8;
        return false;
    L8:
        GetMicGiftRes r6 = (GetMicGiftRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.gift, r6.gift) == false) goto L17;
        if (Internal.equals(this.can_get, r6.can_get) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Reward r6 = this.gift;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.can_get;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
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
        r0.gift = this.gift;
        r0.can_get = this.can_get.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
