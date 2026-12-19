package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetLottoConfigRsp extends AndroidMessage<GetLottoConfigRsp, Builder> {
    public static final ProtoAdapter<GetLottoConfigRsp> ADAPTER = null;
    public static final Parcelable.Creator<GetLottoConfigRsp> CREATOR = null;
    public static final Integer DEFAULT_FREE_TIMES = null;
    public static final Boolean DEFAULT_IS_SHOW = null;
    public static final Integer DEFAULT_MAX_TIMES = null;
    public static final Integer DEFAULT_TICKET_COINS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseRsp#ADAPTER", tag = 1)
    public final BaseRsp base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer free_times;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean is_show;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer max_times;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer ticket_coins;

    public static final class Builder extends Message.Builder<GetLottoConfigRsp, Builder> {
        public BaseRsp base;
        public int free_times;
        public boolean is_show;
        public int max_times;
        public int ticket_coins;

        public Builder() {
        }

        public Builder base(BaseRsp r1) {
            this.base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetLottoConfigRsp build() {
            return new GetLottoConfigRsp(this.base, Integer.valueOf(this.ticket_coins), Integer.valueOf(this.max_times), Integer.valueOf(this.free_times), Boolean.valueOf(this.is_show), super.buildUnknownFields());
        }

        public Builder free_times(Integer r1) {
            this.free_times = r1.intValue();
            return this;
        }

        public Builder is_show(Boolean r1) {
            this.is_show = r1.booleanValue();
            return this;
        }

        public Builder max_times(Integer r1) {
            this.max_times = r1.intValue();
            return this;
        }

        public Builder ticket_coins(Integer r1) {
            this.ticket_coins = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetLottoConfigRsp> r0 = ProtoAdapter.newMessageAdapter(GetLottoConfigRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TICKET_COINS = 0;
        DEFAULT_MAX_TIMES = 0;
        DEFAULT_FREE_TIMES = 0;
        DEFAULT_IS_SHOW = Boolean.FALSE;
    }

    public GetLottoConfigRsp(BaseRsp r8, Integer r9, Integer r10, Integer r11, Boolean r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetLottoConfigRsp(BaseRsp r2, Integer r3, Integer r4, Integer r5, Boolean r6, ByteString r7) {
        super(ADAPTER, r7);
        this.base = r2;
        this.ticket_coins = r3;
        this.max_times = r4;
        this.free_times = r5;
        this.is_show = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetLottoConfigRsp) == true) goto L8;
        return false;
    L8:
        GetLottoConfigRsp r6 = (GetLottoConfigRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L21;
        if (Internal.equals(this.ticket_coins, r6.ticket_coins) == false) goto L21;
        if (Internal.equals(this.max_times, r6.max_times) == false) goto L21;
        if (Internal.equals(this.free_times, r6.free_times) == false) goto L21;
        if (Internal.equals(this.is_show, r6.is_show) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        BaseRsp r2 = this.base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.ticket_coins;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.max_times;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.free_times;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.is_show;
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
        r0.base = this.base;
        r0.ticket_coins = this.ticket_coins.intValue();
        r0.max_times = this.max_times.intValue();
        r0.free_times = this.free_times.intValue();
        r0.is_show = this.is_show.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
