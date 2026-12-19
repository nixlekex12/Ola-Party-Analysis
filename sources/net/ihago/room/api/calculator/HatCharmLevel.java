package net.ihago.room.api.calculator;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class HatCharmLevel extends AndroidMessage<HatCharmLevel, Builder> {
    public static final ProtoAdapter<HatCharmLevel> ADAPTER = null;
    public static final Parcelable.Creator<HatCharmLevel> CREATOR = null;
    public static final Integer DEFAULT_GIRL_CHARM_MAX = null;
    public static final Integer DEFAULT_GIRL_CHARM_MIN = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.api.calculator.CharmLevel#ADAPTER", tag = 1)
    public final CharmLevel baseLevel;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer girl_charm_max;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer girl_charm_min;

    public static final class Builder extends Message.Builder<HatCharmLevel, Builder> {
        public CharmLevel baseLevel;
        public int girl_charm_max;
        public int girl_charm_min;

        public Builder() {
        }

        public Builder baseLevel(CharmLevel r1) {
            this.baseLevel = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public HatCharmLevel build() {
            return new HatCharmLevel(this.baseLevel, Integer.valueOf(this.girl_charm_min), Integer.valueOf(this.girl_charm_max), super.buildUnknownFields());
        }

        public Builder girl_charm_max(Integer r1) {
            this.girl_charm_max = r1.intValue();
            return this;
        }

        public Builder girl_charm_min(Integer r1) {
            this.girl_charm_min = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<HatCharmLevel> r0 = ProtoAdapter.newMessageAdapter(HatCharmLevel.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GIRL_CHARM_MIN = 0;
        DEFAULT_GIRL_CHARM_MAX = 0;
    }

    public HatCharmLevel(CharmLevel r2, Integer r3, Integer r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public HatCharmLevel(CharmLevel r2, Integer r3, Integer r4, ByteString r5) {
        super(ADAPTER, r5);
        this.baseLevel = r2;
        this.girl_charm_min = r3;
        this.girl_charm_max = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof HatCharmLevel) == true) goto L8;
        return false;
    L8:
        HatCharmLevel r6 = (HatCharmLevel) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.baseLevel, r6.baseLevel) == false) goto L17;
        if (Internal.equals(this.girl_charm_min, r6.girl_charm_min) == false) goto L17;
        if (Internal.equals(this.girl_charm_max, r6.girl_charm_max) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        CharmLevel r2 = this.baseLevel;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.girl_charm_min;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.girl_charm_max;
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
        r0.baseLevel = this.baseLevel;
        r0.girl_charm_min = this.girl_charm_min.intValue();
        r0.girl_charm_max = this.girl_charm_max.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
