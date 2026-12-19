package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class CoinInfo extends AndroidMessage<CoinInfo, Builder> {
    public static final ProtoAdapter<CoinInfo> ADAPTER = null;
    public static final Parcelable.Creator<CoinInfo> CREATOR = null;
    public static final Long DEFAULT_BALANCE = null;
    public static final String DEFAULT_EXPAND = "";
    public static final Long DEFAULT_FREEZED = null;
    public static final Integer DEFAULT_HASPLAYEDGAME = null;
    public static final Integer DEFAULT_LOSECOUNT = null;
    public static final Integer DEFAULT_TIECOUNT = null;
    public static final Integer DEFAULT_UNFINISHCOUNT = null;
    public static final Integer DEFAULT_WINCOUNT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long balance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String expand;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long freezed;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer hasplayedgame;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer losecount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer tiecount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer unfinishcount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer wincount;

    public static final class Builder extends Message.Builder<CoinInfo, Builder> {
        public long balance;
        public String expand;
        public long freezed;
        public int hasplayedgame;
        public int losecount;
        public int tiecount;
        public int unfinishcount;
        public int wincount;

        public Builder() {
        }

        public Builder balance(Long r3) {
            this.balance = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CoinInfo build() {
            return new CoinInfo(Long.valueOf(this.balance), Long.valueOf(this.freezed), Integer.valueOf(this.hasplayedgame), Integer.valueOf(this.wincount), Integer.valueOf(this.losecount), Integer.valueOf(this.tiecount), Integer.valueOf(this.unfinishcount), this.expand, super.buildUnknownFields());
        }

        public Builder expand(String r1) {
            this.expand = r1;
            return this;
        }

        public Builder freezed(Long r3) {
            this.freezed = r3.longValue();
            return this;
        }

        public Builder hasplayedgame(Integer r1) {
            this.hasplayedgame = r1.intValue();
            return this;
        }

        public Builder losecount(Integer r1) {
            this.losecount = r1.intValue();
            return this;
        }

        public Builder tiecount(Integer r1) {
            this.tiecount = r1.intValue();
            return this;
        }

        public Builder unfinishcount(Integer r1) {
            this.unfinishcount = r1.intValue();
            return this;
        }

        public Builder wincount(Integer r1) {
            this.wincount = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CoinInfo> r0 = ProtoAdapter.newMessageAdapter(CoinInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_BALANCE = 0L;
        DEFAULT_FREEZED = 0L;
        DEFAULT_HASPLAYEDGAME = 0;
        DEFAULT_WINCOUNT = 0;
        DEFAULT_LOSECOUNT = 0;
        DEFAULT_TIECOUNT = 0;
        DEFAULT_UNFINISHCOUNT = 0;
    }

    public CoinInfo(Long r11, Long r12, Integer r13, Integer r14, Integer r15, Integer r16, Integer r17, String r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public CoinInfo(Long r2, Long r3, Integer r4, Integer r5, Integer r6, Integer r7, Integer r8, String r9, ByteString r10) {
        super(ADAPTER, r10);
        this.balance = r2;
        this.freezed = r3;
        this.hasplayedgame = r4;
        this.wincount = r5;
        this.losecount = r6;
        this.tiecount = r7;
        this.unfinishcount = r8;
        this.expand = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CoinInfo) == true) goto L8;
        return false;
    L8:
        CoinInfo r6 = (CoinInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.balance, r6.balance) == false) goto L27;
        if (Internal.equals(this.freezed, r6.freezed) == false) goto L27;
        if (Internal.equals(this.hasplayedgame, r6.hasplayedgame) == false) goto L27;
        if (Internal.equals(this.wincount, r6.wincount) == false) goto L27;
        if (Internal.equals(this.losecount, r6.losecount) == false) goto L27;
        if (Internal.equals(this.tiecount, r6.tiecount) == false) goto L27;
        if (Internal.equals(this.unfinishcount, r6.unfinishcount) == false) goto L27;
        if (Internal.equals(this.expand, r6.expand) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.balance;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.freezed;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.hasplayedgame;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.wincount;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.losecount;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.tiecount;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.unfinishcount;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.expand;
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
        r0.balance = this.balance.longValue();
        r0.freezed = this.freezed.longValue();
        r0.hasplayedgame = this.hasplayedgame.intValue();
        r0.wincount = this.wincount.intValue();
        r0.losecount = this.losecount.intValue();
        r0.tiecount = this.tiecount.intValue();
        r0.unfinishcount = this.unfinishcount.intValue();
        r0.expand = this.expand;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
