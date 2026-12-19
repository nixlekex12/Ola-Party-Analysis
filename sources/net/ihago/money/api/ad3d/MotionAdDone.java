package net.ihago.money.api.ad3d;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import net.ihago.money.api.reward.Reward;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MotionAdDone extends AndroidMessage<MotionAdDone, Builder> {
    public static final ProtoAdapter<MotionAdDone> ADAPTER = null;
    public static final Parcelable.Creator<MotionAdDone> CREATOR = null;
    public static final Long DEFAULT_COUNT_DOWN = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long count_down;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", tag = 1)
    public final Reward reward;

    public static final class Builder extends Message.Builder<MotionAdDone, Builder> {
        public long count_down;
        public Reward reward;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MotionAdDone build() {
            return new MotionAdDone(this.reward, Long.valueOf(this.count_down), super.buildUnknownFields());
        }

        public Builder count_down(Long r3) {
            this.count_down = r3.longValue();
            return this;
        }

        public Builder reward(Reward r1) {
            this.reward = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<MotionAdDone> r0 = ProtoAdapter.newMessageAdapter(MotionAdDone.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_COUNT_DOWN = 0L;
    }

    public MotionAdDone(Reward r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public MotionAdDone(Reward r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.reward = r2;
        this.count_down = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MotionAdDone) == true) goto L8;
        return false;
    L8:
        MotionAdDone r6 = (MotionAdDone) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.reward, r6.reward) == false) goto L15;
        if (Internal.equals(this.count_down, r6.count_down) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Reward r2 = this.reward;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.count_down;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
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
        r0.reward = this.reward;
        r0.count_down = this.count_down.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
