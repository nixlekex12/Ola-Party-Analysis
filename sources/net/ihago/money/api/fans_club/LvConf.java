package net.ihago.money.api.fans_club;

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
public final class LvConf extends AndroidMessage<LvConf, Builder> {
    public static final ProtoAdapter<LvConf> ADAPTER = null;
    public static final Parcelable.Creator<LvConf> CREATOR = null;
    public static final Long DEFAULT_INTIMACY = null;
    public static final Integer DEFAULT_LV = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long intimacy;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", tag = 1)
    public final Integer lv;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<Reward> rewards;

    public static final class Builder extends Message.Builder<LvConf, Builder> {
        public long intimacy;
        public int lv;
        public List<Reward> rewards;

        public Builder() {
            this.rewards = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public LvConf build() {
            return new LvConf(Integer.valueOf(this.lv), Long.valueOf(this.intimacy), this.rewards, super.buildUnknownFields());
        }

        public Builder intimacy(Long r3) {
            this.intimacy = r3.longValue();
            return this;
        }

        public Builder lv(Integer r1) {
            this.lv = r1.intValue();
            return this;
        }

        public Builder rewards(List<Reward> r1) {
            Internal.checkElementsNotNull(r1);
            this.rewards = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<LvConf> r0 = ProtoAdapter.newMessageAdapter(LvConf.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LV = 0;
        DEFAULT_INTIMACY = 0L;
    }

    public LvConf(Integer r2, Long r3, List<Reward> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public LvConf(Integer r2, Long r3, List<Reward> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.lv = r2;
        this.intimacy = r3;
        this.rewards = Internal.immutableCopyOf("rewards", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof LvConf) == true) goto L8;
        return false;
    L8:
        LvConf r6 = (LvConf) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.lv, r6.lv) == false) goto L17;
        if (Internal.equals(this.intimacy, r6.intimacy) == false) goto L17;
        if (this.rewards.equals(r6.rewards) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.lv;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.intimacy;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.rewards.hashCode();
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.lv = this.lv.intValue();
        r0.intimacy = this.intimacy.longValue();
        r0.rewards = Internal.copyOf(this.rewards);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
