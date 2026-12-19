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
public final class CpackReward extends AndroidMessage<CpackReward, Builder> {
    public static final ProtoAdapter<CpackReward> ADAPTER = null;
    public static final Parcelable.Creator<CpackReward> CREATOR = null;
    public static final String DEFAULT_EXTEND = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String extend;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<Reward> rewards;

    public static final class Builder extends Message.Builder<CpackReward, Builder> {
        public String extend;
        public List<Reward> rewards;

        public Builder() {
            this.rewards = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CpackReward build() {
            return new CpackReward(this.rewards, this.extend, super.buildUnknownFields());
        }

        public Builder extend(String r1) {
            this.extend = r1;
            return this;
        }

        public Builder rewards(List<Reward> r1) {
            Internal.checkElementsNotNull(r1);
            this.rewards = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CpackReward> r0 = ProtoAdapter.newMessageAdapter(CpackReward.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public CpackReward(List<Reward> r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public CpackReward(List<Reward> r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.rewards = Internal.immutableCopyOf("rewards", r2);
        this.extend = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CpackReward) == true) goto L8;
        return false;
    L8:
        CpackReward r6 = (CpackReward) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.rewards.equals(r6.rewards) == false) goto L15;
        if (Internal.equals(this.extend, r6.extend) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((unknownFields().hashCode() * 37) + this.rewards.hashCode()) * 37;
        String r2 = this.extend;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.rewards = Internal.copyOf(this.rewards);
        r0.extend = this.extend;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
