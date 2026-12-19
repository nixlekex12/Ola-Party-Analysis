package net.ihago.money.api.familyparty;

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
public final class RebateItem extends AndroidMessage<RebateItem, Builder> {
    public static final ProtoAdapter<RebateItem> ADAPTER = null;
    public static final Parcelable.Creator<RebateItem> CREATOR = null;
    public static final Long DEFAULT_ACTIVIST_REQUIRE = null;
    public static final Long DEFAULT_CONSUME_REQUIRE = null;
    public static final Long DEFAULT_LV = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long activist_require;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long consume_require;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long lv;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", label = WireField.Label.REPEATED, tag = 20)
    public final List<Reward> rewards;

    public static final class Builder extends Message.Builder<RebateItem, Builder> {
        public long activist_require;
        public long consume_require;
        public long lv;
        public List<Reward> rewards;

        public Builder() {
            this.rewards = Internal.newMutableList();
        }

        public Builder activist_require(Long r3) {
            this.activist_require = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RebateItem build() {
            return new RebateItem(Long.valueOf(this.lv), Long.valueOf(this.consume_require), Long.valueOf(this.activist_require), this.rewards, super.buildUnknownFields());
        }

        public Builder consume_require(Long r3) {
            this.consume_require = r3.longValue();
            return this;
        }

        public Builder lv(Long r3) {
            this.lv = r3.longValue();
            return this;
        }

        public Builder rewards(List<Reward> r1) {
            Internal.checkElementsNotNull(r1);
            this.rewards = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RebateItem> r0 = ProtoAdapter.newMessageAdapter(RebateItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LV = 0L;
        DEFAULT_CONSUME_REQUIRE = 0L;
        DEFAULT_ACTIVIST_REQUIRE = 0L;
    }

    public RebateItem(Long r7, Long r8, Long r9, List<Reward> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public RebateItem(Long r2, Long r3, Long r4, List<Reward> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.lv = r2;
        this.consume_require = r3;
        this.activist_require = r4;
        this.rewards = Internal.immutableCopyOf("rewards", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RebateItem) == true) goto L8;
        return false;
    L8:
        RebateItem r6 = (RebateItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.lv, r6.lv) == false) goto L19;
        if (Internal.equals(this.consume_require, r6.consume_require) == false) goto L19;
        if (Internal.equals(this.activist_require, r6.activist_require) == false) goto L19;
        if (this.rewards.equals(r6.rewards) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.lv;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.consume_require;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.activist_require;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.rewards.hashCode();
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
        r0.lv = this.lv.longValue();
        r0.consume_require = this.consume_require.longValue();
        r0.activist_require = this.activist_require.longValue();
        r0.rewards = Internal.copyOf(this.rewards);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
