package net.ihago.money.api.adsleaderboard;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import commodity.CommodityReward;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PrivilegeItem extends AndroidMessage<PrivilegeItem, Builder> {
    public static final ProtoAdapter<PrivilegeItem> ADAPTER = null;
    public static final Parcelable.Creator<PrivilegeItem> CREATOR = null;
    public static final Long DEFAULT_NEXT_EXCHANGE_TIME = null;
    public static final Long DEFAULT_SCORE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long next_exchange_time;

    @WireField(adapter = "commodity.CommodityReward#ADAPTER", tag = 1)
    public final CommodityReward reward;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long score;

    public static final class Builder extends Message.Builder<PrivilegeItem, Builder> {
        public long next_exchange_time;
        public CommodityReward reward;
        public long score;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PrivilegeItem build() {
            return new PrivilegeItem(this.reward, Long.valueOf(this.score), Long.valueOf(this.next_exchange_time), super.buildUnknownFields());
        }

        public Builder next_exchange_time(Long r3) {
            this.next_exchange_time = r3.longValue();
            return this;
        }

        public Builder reward(CommodityReward r1) {
            this.reward = r1;
            return this;
        }

        public Builder score(Long r3) {
            this.score = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PrivilegeItem> r0 = ProtoAdapter.newMessageAdapter(PrivilegeItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SCORE = 0L;
        DEFAULT_NEXT_EXCHANGE_TIME = 0L;
    }

    public PrivilegeItem(CommodityReward r2, Long r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public PrivilegeItem(CommodityReward r2, Long r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.reward = r2;
        this.score = r3;
        this.next_exchange_time = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PrivilegeItem) == true) goto L8;
        return false;
    L8:
        PrivilegeItem r6 = (PrivilegeItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.reward, r6.reward) == false) goto L17;
        if (Internal.equals(this.score, r6.score) == false) goto L17;
        if (Internal.equals(this.next_exchange_time, r6.next_exchange_time) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        CommodityReward r2 = this.reward;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.score;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.next_exchange_time;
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
        r0.reward = this.reward;
        r0.score = this.score.longValue();
        r0.next_exchange_time = this.next_exchange_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
