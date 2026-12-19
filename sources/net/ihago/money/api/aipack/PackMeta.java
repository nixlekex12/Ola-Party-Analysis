package net.ihago.money.api.aipack;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import net.ihago.money.api.reward.Reward;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PackMeta extends AndroidMessage<PackMeta, Builder> {
    public static final ProtoAdapter<PackMeta> ADAPTER = null;
    public static final Parcelable.Creator<PackMeta> CREATOR = null;
    public static final Long DEFAULT_PACK_ID = null;
    public static final Integer DEFAULT_PACK_LV = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.aipack.FunctionReward#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<FunctionReward> func_rewards;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long pack_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer pack_lv;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", tag = 3)
    public final Reward pack_reward;

    public static final class Builder extends Message.Builder<PackMeta, Builder> {
        public List<FunctionReward> func_rewards;
        public long pack_id;
        public int pack_lv;
        public Reward pack_reward;

        public Builder() {
            this.func_rewards = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PackMeta build() {
            return new PackMeta(Long.valueOf(this.pack_id), Integer.valueOf(this.pack_lv), this.pack_reward, this.func_rewards, super.buildUnknownFields());
        }

        public Builder func_rewards(List<FunctionReward> r1) {
            Internal.checkElementsNotNull(r1);
            this.func_rewards = r1;
            return this;
        }

        public Builder pack_id(Long r3) {
            this.pack_id = r3.longValue();
            return this;
        }

        public Builder pack_lv(Integer r1) {
            this.pack_lv = r1.intValue();
            return this;
        }

        public Builder pack_reward(Reward r1) {
            this.pack_reward = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PackMeta> r0 = ProtoAdapter.newMessageAdapter(PackMeta.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PACK_ID = 0L;
        DEFAULT_PACK_LV = 0;
    }

    public PackMeta(Long r7, Integer r8, Reward r9, List<FunctionReward> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public PackMeta(Long r2, Integer r3, Reward r4, List<FunctionReward> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.pack_id = r2;
        this.pack_lv = r3;
        this.pack_reward = r4;
        this.func_rewards = Internal.immutableCopyOf("func_rewards", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PackMeta) == true) goto L8;
        return false;
    L8:
        PackMeta r6 = (PackMeta) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.pack_id, r6.pack_id) == false) goto L19;
        if (Internal.equals(this.pack_lv, r6.pack_lv) == false) goto L19;
        if (Internal.equals(this.pack_reward, r6.pack_reward) == false) goto L19;
        if (this.func_rewards.equals(r6.func_rewards) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.pack_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.pack_lv;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Reward r9 = this.pack_reward;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.func_rewards.hashCode();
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
        r0.pack_id = this.pack_id.longValue();
        r0.pack_lv = this.pack_lv.intValue();
        r0.pack_reward = this.pack_reward;
        r0.func_rewards = Internal.copyOf(this.func_rewards);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
