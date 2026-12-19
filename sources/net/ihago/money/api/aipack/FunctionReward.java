package net.ihago.money.api.aipack;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import net.ihago.money.api.reward.Reward;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FunctionReward extends AndroidMessage<FunctionReward, Builder> {
    public static final ProtoAdapter<FunctionReward> ADAPTER = null;
    public static final Parcelable.Creator<FunctionReward> CREATOR = null;
    public static final Long DEFAULT_FUNC_DATA = null;
    public static final Integer DEFAULT_FUNC_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long func_data;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", tag = 3)
    public final Reward func_reward;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer func_type;

    public static final class Builder extends Message.Builder<FunctionReward, Builder> {
        public long func_data;
        public Reward func_reward;
        public int func_type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FunctionReward build() {
            return new FunctionReward(Integer.valueOf(this.func_type), Long.valueOf(this.func_data), this.func_reward, super.buildUnknownFields());
        }

        public Builder func_data(Long r3) {
            this.func_data = r3.longValue();
            return this;
        }

        public Builder func_reward(Reward r1) {
            this.func_reward = r1;
            return this;
        }

        public Builder func_type(Integer r1) {
            this.func_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<FunctionReward> r0 = ProtoAdapter.newMessageAdapter(FunctionReward.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FUNC_TYPE = 0;
        DEFAULT_FUNC_DATA = 0L;
    }

    public FunctionReward(Integer r2, Long r3, Reward r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public FunctionReward(Integer r2, Long r3, Reward r4, ByteString r5) {
        super(ADAPTER, r5);
        this.func_type = r2;
        this.func_data = r3;
        this.func_reward = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FunctionReward) == true) goto L8;
        return false;
    L8:
        FunctionReward r6 = (FunctionReward) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.func_type, r6.func_type) == false) goto L17;
        if (Internal.equals(this.func_data, r6.func_data) == false) goto L17;
        if (Internal.equals(this.func_reward, r6.func_reward) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.func_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.func_data;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Reward r9 = this.func_reward;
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
        r0.func_type = this.func_type.intValue();
        r0.func_data = this.func_data.longValue();
        r0.func_reward = this.func_reward;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
