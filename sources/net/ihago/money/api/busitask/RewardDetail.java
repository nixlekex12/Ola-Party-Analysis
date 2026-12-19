package net.ihago.money.api.busitask;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import net.ihago.money.api.reward.Reward;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RewardDetail extends AndroidMessage<RewardDetail, Builder> {
    public static final ProtoAdapter<RewardDetail> ADAPTER = null;
    public static final Parcelable.Creator<RewardDetail> CREATOR = null;
    public static final Long DEFAULT_LABEL_ID = null;
    public static final String DEFAULT_POOL_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long label_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String pool_id;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", tag = 1)
    public final Reward reward;

    public static final class Builder extends Message.Builder<RewardDetail, Builder> {
        public long label_id;
        public String pool_id;
        public Reward reward;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RewardDetail build() {
            return new RewardDetail(this.reward, Long.valueOf(this.label_id), this.pool_id, super.buildUnknownFields());
        }

        public Builder label_id(Long r3) {
            this.label_id = r3.longValue();
            return this;
        }

        public Builder pool_id(String r1) {
            this.pool_id = r1;
            return this;
        }

        public Builder reward(Reward r1) {
            this.reward = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RewardDetail> r0 = ProtoAdapter.newMessageAdapter(RewardDetail.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LABEL_ID = 0L;
    }

    public RewardDetail(Reward r2, Long r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public RewardDetail(Reward r2, Long r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.reward = r2;
        this.label_id = r3;
        this.pool_id = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RewardDetail) == true) goto L8;
        return false;
    L8:
        RewardDetail r6 = (RewardDetail) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.reward, r6.reward) == false) goto L17;
        if (Internal.equals(this.label_id, r6.label_id) == false) goto L17;
        if (Internal.equals(this.pool_id, r6.pool_id) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Reward r2 = this.reward;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.label_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.pool_id;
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
        r0.label_id = this.label_id.longValue();
        r0.pool_id = this.pool_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
