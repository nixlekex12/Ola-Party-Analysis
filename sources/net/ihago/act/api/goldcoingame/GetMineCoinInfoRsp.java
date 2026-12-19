package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetMineCoinInfoRsp extends AndroidMessage<GetMineCoinInfoRsp, Builder> {
    public static final ProtoAdapter<GetMineCoinInfoRsp> ADAPTER = null;
    public static final Parcelable.Creator<GetMineCoinInfoRsp> CREATOR = null;
    public static final Boolean DEFAULT_IS_INIT = null;
    public static final Boolean DEFAULT_IS_LOGIN_TODAY = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseRsp#ADAPTER", tag = 1)
    public final BaseRsp base;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.UserCoinInfo#ADAPTER", tag = 2)
    public final UserCoinInfo info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public final Boolean is_init;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public final Boolean is_login_today;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Map<Integer, Integer> ticket_coins;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Map<Integer, Integer> unit_coins;

    public static final class Builder extends Message.Builder<GetMineCoinInfoRsp, Builder> {
        public BaseRsp base;
        public UserCoinInfo info;
        public boolean is_init;
        public boolean is_login_today;
        public Map<Integer, Integer> ticket_coins;
        public Map<Integer, Integer> unit_coins;

        public Builder() {
            this.unit_coins = Internal.newMutableMap();
            this.ticket_coins = Internal.newMutableMap();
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
        public GetMineCoinInfoRsp build() {
            return new GetMineCoinInfoRsp(this.base, this.info, this.unit_coins, this.ticket_coins, Boolean.valueOf(this.is_init), Boolean.valueOf(this.is_login_today), super.buildUnknownFields());
        }

        public Builder info(UserCoinInfo r1) {
            this.info = r1;
            return this;
        }

        public Builder is_init(Boolean r1) {
            this.is_init = r1.booleanValue();
            return this;
        }

        public Builder is_login_today(Boolean r1) {
            this.is_login_today = r1.booleanValue();
            return this;
        }

        public Builder ticket_coins(Map<Integer, Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.ticket_coins = r1;
            return this;
        }

        public Builder unit_coins(Map<Integer, Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.unit_coins = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetMineCoinInfoRsp> r0 = ProtoAdapter.newMessageAdapter(GetMineCoinInfoRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_IS_INIT = r1;
        DEFAULT_IS_LOGIN_TODAY = r1;
    }

    public GetMineCoinInfoRsp(BaseRsp r9, UserCoinInfo r10, Map<Integer, Integer> r11, Map<Integer, Integer> r12, Boolean r13, Boolean r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetMineCoinInfoRsp(BaseRsp r2, UserCoinInfo r3, Map<Integer, Integer> r4, Map<Integer, Integer> r5, Boolean r6, Boolean r7, ByteString r8) {
        super(ADAPTER, r8);
        this.base = r2;
        this.info = r3;
        this.unit_coins = Internal.immutableCopyOf("unit_coins", r4);
        this.ticket_coins = Internal.immutableCopyOf("ticket_coins", r5);
        this.is_init = r6;
        this.is_login_today = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMineCoinInfoRsp) == true) goto L8;
        return false;
    L8:
        GetMineCoinInfoRsp r6 = (GetMineCoinInfoRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L23;
        if (Internal.equals(this.info, r6.info) == false) goto L23;
        if (this.unit_coins.equals(r6.unit_coins) == false) goto L23;
        if (this.ticket_coins.equals(r6.ticket_coins) == false) goto L23;
        if (Internal.equals(this.is_init, r6.is_init) == false) goto L23;
        if (Internal.equals(this.is_login_today, r6.is_login_today) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        BaseRsp r2 = this.base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        UserCoinInfo r6 = this.info;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((((r5 + r7) * 37) + this.unit_coins.hashCode()) * 37) + this.ticket_coins.hashCode()) * 37;
        Boolean r9 = this.is_init;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.is_login_today;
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
        r0.base = this.base;
        r0.info = this.info;
        r0.unit_coins = Internal.copyOf(this.unit_coins);
        r0.ticket_coins = Internal.copyOf(this.ticket_coins);
        r0.is_init = this.is_init.booleanValue();
        r0.is_login_today = this.is_login_today.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
