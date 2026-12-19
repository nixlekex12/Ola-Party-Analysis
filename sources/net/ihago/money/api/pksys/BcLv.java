package net.ihago.money.api.pksys;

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
public final class BcLv extends AndroidMessage<BcLv, Builder> {
    public static final ProtoAdapter<BcLv> ADAPTER = null;
    public static final Parcelable.Creator<BcLv> CREATOR = null;
    public static final String DEFAULT_ICON = "";
    public static final Long DEFAULT_LV = null;
    public static final Long DEFAULT_STAGE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long lv;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<Reward> rewards;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long stage;

    public static final class Builder extends Message.Builder<BcLv, Builder> {
        public String icon;
        public long lv;
        public List<Reward> rewards;
        public long stage;

        public Builder() {
            this.rewards = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BcLv build() {
            return new BcLv(Long.valueOf(this.stage), Long.valueOf(this.lv), this.rewards, this.icon, super.buildUnknownFields());
        }

        public Builder icon(String r1) {
            this.icon = r1;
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

        public Builder stage(Long r3) {
            this.stage = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<BcLv> r0 = ProtoAdapter.newMessageAdapter(BcLv.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_STAGE = 0L;
        DEFAULT_LV = 0L;
    }

    public BcLv(Long r7, Long r8, List<Reward> r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public BcLv(Long r2, Long r3, List<Reward> r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.stage = r2;
        this.lv = r3;
        this.rewards = Internal.immutableCopyOf("rewards", r4);
        this.icon = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BcLv) == true) goto L8;
        return false;
    L8:
        BcLv r6 = (BcLv) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.stage, r6.stage) == false) goto L19;
        if (Internal.equals(this.lv, r6.lv) == false) goto L19;
        if (this.rewards.equals(r6.rewards) == false) goto L19;
        if (Internal.equals(this.icon, r6.icon) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.stage;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.lv;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.rewards.hashCode()) * 37;
        String r9 = this.icon;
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
        r0.stage = this.stage.longValue();
        r0.lv = this.lv.longValue();
        r0.rewards = Internal.copyOf(this.rewards);
        r0.icon = this.icon;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
