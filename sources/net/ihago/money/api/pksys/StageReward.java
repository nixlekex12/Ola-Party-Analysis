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
public final class StageReward extends AndroidMessage<StageReward, Builder> {
    public static final ProtoAdapter<StageReward> ADAPTER = null;
    public static final Parcelable.Creator<StageReward> CREATOR = null;
    public static final String DEFAULT_GRAY_ICON = "";
    public static final String DEFAULT_ICON = "";
    public static final Long DEFAULT_LV = null;
    public static final Long DEFAULT_POWER_END = null;
    public static final Long DEFAULT_POWER_START = null;
    public static final Long DEFAULT_STAGE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String gray_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long power_end;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long power_start;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<Reward> reward;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long stage;

    public static final class Builder extends Message.Builder<StageReward, Builder> {
        public String gray_icon;
        public String icon;
        public long lv;
        public long power_end;
        public long power_start;
        public List<Reward> reward;
        public long stage;

        public Builder() {
            this.reward = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public StageReward build() {
            return new StageReward(Long.valueOf(this.stage), Long.valueOf(this.lv), this.reward, this.icon, this.gray_icon, Long.valueOf(this.power_start), Long.valueOf(this.power_end), super.buildUnknownFields());
        }

        public Builder gray_icon(String r1) {
            this.gray_icon = r1;
            return this;
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder lv(Long r3) {
            this.lv = r3.longValue();
            return this;
        }

        public Builder power_end(Long r3) {
            this.power_end = r3.longValue();
            return this;
        }

        public Builder power_start(Long r3) {
            this.power_start = r3.longValue();
            return this;
        }

        public Builder reward(List<Reward> r1) {
            Internal.checkElementsNotNull(r1);
            this.reward = r1;
            return this;
        }

        public Builder stage(Long r3) {
            this.stage = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<StageReward> r0 = ProtoAdapter.newMessageAdapter(StageReward.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_STAGE = 0L;
        DEFAULT_LV = 0L;
        DEFAULT_POWER_START = 0L;
        DEFAULT_POWER_END = 0L;
    }

    public StageReward(Long r10, Long r11, List<Reward> r12, String r13, String r14, Long r15, Long r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public StageReward(Long r2, Long r3, List<Reward> r4, String r5, String r6, Long r7, Long r8, ByteString r9) {
        super(ADAPTER, r9);
        this.stage = r2;
        this.lv = r3;
        this.reward = Internal.immutableCopyOf("reward", r4);
        this.icon = r5;
        this.gray_icon = r6;
        this.power_start = r7;
        this.power_end = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof StageReward) == true) goto L8;
        return false;
    L8:
        StageReward r6 = (StageReward) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.stage, r6.stage) == false) goto L25;
        if (Internal.equals(this.lv, r6.lv) == false) goto L25;
        if (this.reward.equals(r6.reward) == false) goto L25;
        if (Internal.equals(this.icon, r6.icon) == false) goto L25;
        if (Internal.equals(this.gray_icon, r6.gray_icon) == false) goto L25;
        if (Internal.equals(this.power_start, r6.power_start) == false) goto L25;
        if (Internal.equals(this.power_end, r6.power_end) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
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
        int r8 = (((r5 + r7) * 37) + this.reward.hashCode()) * 37;
        String r9 = this.icon;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.gray_icon;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.power_start;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.power_end;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L29:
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
        r0.reward = Internal.copyOf(this.reward);
        r0.icon = this.icon;
        r0.gray_icon = this.gray_icon;
        r0.power_start = this.power_start.longValue();
        r0.power_end = this.power_end.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
