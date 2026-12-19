package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetGoldCoinWorthRes extends AndroidMessage<GetGoldCoinWorthRes, Builder> {
    public static final ProtoAdapter<GetGoldCoinWorthRes> ADAPTER = null;
    public static final Parcelable.Creator<GetGoldCoinWorthRes> CREATOR = null;
    public static final Boolean DEFAULT_SHOW = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.GoldCoinExchangeWorth#ADAPTER", tag = 3)
    public final GoldCoinExchangeWorth exchange;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean show;

    public static final class Builder extends Message.Builder<GetGoldCoinWorthRes, Builder> {
        public GoldCoinExchangeWorth exchange;
        public Result result;
        public boolean show;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGoldCoinWorthRes build() {
            return new GetGoldCoinWorthRes(this.result, Boolean.valueOf(this.show), this.exchange, super.buildUnknownFields());
        }

        public Builder exchange(GoldCoinExchangeWorth r1) {
            this.exchange = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder show(Boolean r1) {
            this.show = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetGoldCoinWorthRes> r0 = ProtoAdapter.newMessageAdapter(GetGoldCoinWorthRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SHOW = Boolean.FALSE;
    }

    public GetGoldCoinWorthRes(Result r2, Boolean r3, GoldCoinExchangeWorth r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetGoldCoinWorthRes(Result r2, Boolean r3, GoldCoinExchangeWorth r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.show = r3;
        this.exchange = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGoldCoinWorthRes) == true) goto L8;
        return false;
    L8:
        GetGoldCoinWorthRes r6 = (GetGoldCoinWorthRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.show, r6.show) == false) goto L17;
        if (Internal.equals(this.exchange, r6.exchange) == false) goto L17;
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
        Boolean r6 = this.show;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        GoldCoinExchangeWorth r9 = this.exchange;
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
        r0.show = this.show.booleanValue();
        r0.exchange = this.exchange;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
