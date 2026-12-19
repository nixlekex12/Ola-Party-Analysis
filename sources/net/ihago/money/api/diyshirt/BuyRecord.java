package net.ihago.money.api.diyshirt;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import net.ihago.money.api.reward.Reward;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BuyRecord extends AndroidMessage<BuyRecord, Builder> {
    public static final ProtoAdapter<BuyRecord> ADAPTER = null;
    public static final Parcelable.Creator<BuyRecord> CREATOR = null;
    public static final Long DEFAULT_BUY_TS = null;
    public static final Long DEFAULT_CRYSTAL = null;
    public static final String DEFAULT_NO = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long buy_ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long crystal;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String no;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", tag = 1)
    public final Reward reward;

    public static final class Builder extends Message.Builder<BuyRecord, Builder> {
        public long buy_ts;
        public long crystal;
        public String no;
        public Reward reward;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BuyRecord build() {
            return new BuyRecord(this.reward, Long.valueOf(this.crystal), Long.valueOf(this.buy_ts), this.no, super.buildUnknownFields());
        }

        public Builder buy_ts(Long r3) {
            this.buy_ts = r3.longValue();
            return this;
        }

        public Builder crystal(Long r3) {
            this.crystal = r3.longValue();
            return this;
        }

        public Builder no(String r1) {
            this.no = r1;
            return this;
        }

        public Builder reward(Reward r1) {
            this.reward = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BuyRecord> r0 = ProtoAdapter.newMessageAdapter(BuyRecord.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CRYSTAL = 0L;
        DEFAULT_BUY_TS = 0L;
    }

    public BuyRecord(Reward r7, Long r8, Long r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public BuyRecord(Reward r2, Long r3, Long r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.reward = r2;
        this.crystal = r3;
        this.buy_ts = r4;
        this.no = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BuyRecord) == true) goto L8;
        return false;
    L8:
        BuyRecord r6 = (BuyRecord) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.reward, r6.reward) == false) goto L19;
        if (Internal.equals(this.crystal, r6.crystal) == false) goto L19;
        if (Internal.equals(this.buy_ts, r6.buy_ts) == false) goto L19;
        if (Internal.equals(this.no, r6.no) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Reward r2 = this.reward;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.crystal;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.buy_ts;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.no;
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
        r0.reward = this.reward;
        r0.crystal = this.crystal.longValue();
        r0.buy_ts = this.buy_ts.longValue();
        r0.no = this.no;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
