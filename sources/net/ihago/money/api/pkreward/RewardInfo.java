package net.ihago.money.api.pkreward;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RewardInfo extends AndroidMessage<RewardInfo, Builder> {
    public static final ProtoAdapter<RewardInfo> ADAPTER = null;
    public static final Parcelable.Creator<RewardInfo> CREATOR = null;
    public static final Long DEFAULT_TODAY_RECV_AMOUNT = null;
    public static final Long DEFAULT_TODAY_REWARD_AMOUNT = null;
    public static final Long DEFAULT_TOTAL_RECV_AMOUNT = null;
    public static final Long DEFAULT_TOTAL_REWARD_AMOUNT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long today_recv_amount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long today_reward_amount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long total_recv_amount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long total_reward_amount;

    public static final class Builder extends Message.Builder<RewardInfo, Builder> {
        public long today_recv_amount;
        public long today_reward_amount;
        public long total_recv_amount;
        public long total_reward_amount;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RewardInfo build() {
            return new RewardInfo(Long.valueOf(this.today_recv_amount), Long.valueOf(this.total_recv_amount), Long.valueOf(this.today_reward_amount), Long.valueOf(this.total_reward_amount), super.buildUnknownFields());
        }

        public Builder today_recv_amount(Long r3) {
            this.today_recv_amount = r3.longValue();
            return this;
        }

        public Builder today_reward_amount(Long r3) {
            this.today_reward_amount = r3.longValue();
            return this;
        }

        public Builder total_recv_amount(Long r3) {
            this.total_recv_amount = r3.longValue();
            return this;
        }

        public Builder total_reward_amount(Long r3) {
            this.total_reward_amount = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<RewardInfo> r0 = ProtoAdapter.newMessageAdapter(RewardInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TODAY_RECV_AMOUNT = 0L;
        DEFAULT_TOTAL_RECV_AMOUNT = 0L;
        DEFAULT_TODAY_REWARD_AMOUNT = 0L;
        DEFAULT_TOTAL_REWARD_AMOUNT = 0L;
    }

    public RewardInfo(Long r7, Long r8, Long r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public RewardInfo(Long r2, Long r3, Long r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.today_recv_amount = r2;
        this.total_recv_amount = r3;
        this.today_reward_amount = r4;
        this.total_reward_amount = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RewardInfo) == true) goto L8;
        return false;
    L8:
        RewardInfo r6 = (RewardInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.today_recv_amount, r6.today_recv_amount) == false) goto L19;
        if (Internal.equals(this.total_recv_amount, r6.total_recv_amount) == false) goto L19;
        if (Internal.equals(this.today_reward_amount, r6.today_reward_amount) == false) goto L19;
        if (Internal.equals(this.total_reward_amount, r6.total_reward_amount) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.today_recv_amount;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.total_recv_amount;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.today_reward_amount;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.total_reward_amount;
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
        r0.today_recv_amount = this.today_recv_amount.longValue();
        r0.total_recv_amount = this.total_recv_amount.longValue();
        r0.today_reward_amount = this.today_reward_amount.longValue();
        r0.total_reward_amount = this.total_reward_amount.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
