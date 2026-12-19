package net.ihago.money.api.busitask;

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
public final class RewardLog extends AndroidMessage<RewardLog, Builder> {
    public static final ProtoAdapter<RewardLog> ADAPTER = null;
    public static final Parcelable.Creator<RewardLog> CREATOR = null;
    public static final Integer DEFAULT_BSS_TYPE = null;
    public static final Long DEFAULT_PARAM = null;
    public static final Long DEFAULT_TS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer bss_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long param;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<Reward> reward;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long ts;

    public static final class Builder extends Message.Builder<RewardLog, Builder> {
        public int bss_type;
        public long param;
        public List<Reward> reward;
        public long ts;

        public Builder() {
            this.reward = Internal.newMutableList();
        }

        public Builder bss_type(Integer r1) {
            this.bss_type = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RewardLog build() {
            return new RewardLog(this.reward, Long.valueOf(this.ts), Integer.valueOf(this.bss_type), Long.valueOf(this.param), super.buildUnknownFields());
        }

        public Builder param(Long r3) {
            this.param = r3.longValue();
            return this;
        }

        public Builder reward(List<Reward> r1) {
            Internal.checkElementsNotNull(r1);
            this.reward = r1;
            return this;
        }

        public Builder ts(Long r3) {
            this.ts = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<RewardLog> r0 = ProtoAdapter.newMessageAdapter(RewardLog.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TS = 0L;
        DEFAULT_BSS_TYPE = 0;
        DEFAULT_PARAM = 0L;
    }

    public RewardLog(List<Reward> r7, Long r8, Integer r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public RewardLog(List<Reward> r2, Long r3, Integer r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.reward = Internal.immutableCopyOf("reward", r2);
        this.ts = r3;
        this.bss_type = r4;
        this.param = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RewardLog) == true) goto L8;
        return false;
    L8:
        RewardLog r6 = (RewardLog) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (this.reward.equals(r6.reward) == false) goto L19;
        if (Internal.equals(this.ts, r6.ts) == false) goto L19;
        if (Internal.equals(this.bss_type, r6.bss_type) == false) goto L19;
        if (Internal.equals(this.param, r6.param) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = ((unknownFields().hashCode() * 37) + this.reward.hashCode()) * 37;
        Long r2 = this.ts;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.bss_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.param;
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
        r0.reward = Internal.copyOf(this.reward);
        r0.ts = this.ts.longValue();
        r0.bss_type = this.bss_type.intValue();
        r0.param = this.param.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
