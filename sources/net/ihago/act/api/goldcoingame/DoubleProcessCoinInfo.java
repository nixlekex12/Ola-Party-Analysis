package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class DoubleProcessCoinInfo extends AndroidMessage<DoubleProcessCoinInfo, Builder> {
    public static final ProtoAdapter<DoubleProcessCoinInfo> ADAPTER = null;
    public static final Parcelable.Creator<DoubleProcessCoinInfo> CREATOR = null;
    public static final Integer DEFAULT_DOUBLE_PLAYER_COUNT = null;
    public static final Integer DEFAULT_RATIO = null;
    public static final Integer DEFAULT_UNIT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer double_player_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer ratio;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer unit;

    public static final class Builder extends Message.Builder<DoubleProcessCoinInfo, Builder> {
        public int double_player_count;
        public int ratio;
        public int unit;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public DoubleProcessCoinInfo build() {
            return new DoubleProcessCoinInfo(Integer.valueOf(this.ratio), Integer.valueOf(this.unit), Integer.valueOf(this.double_player_count), super.buildUnknownFields());
        }

        public Builder double_player_count(Integer r1) {
            this.double_player_count = r1.intValue();
            return this;
        }

        public Builder ratio(Integer r1) {
            this.ratio = r1.intValue();
            return this;
        }

        public Builder unit(Integer r1) {
            this.unit = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<DoubleProcessCoinInfo> r0 = ProtoAdapter.newMessageAdapter(DoubleProcessCoinInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RATIO = 0;
        DEFAULT_UNIT = 0;
        DEFAULT_DOUBLE_PLAYER_COUNT = 0;
    }

    public DoubleProcessCoinInfo(Integer r2, Integer r3, Integer r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public DoubleProcessCoinInfo(Integer r2, Integer r3, Integer r4, ByteString r5) {
        super(ADAPTER, r5);
        this.ratio = r2;
        this.unit = r3;
        this.double_player_count = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof DoubleProcessCoinInfo) == true) goto L8;
        return false;
    L8:
        DoubleProcessCoinInfo r6 = (DoubleProcessCoinInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.ratio, r6.ratio) == false) goto L17;
        if (Internal.equals(this.unit, r6.unit) == false) goto L17;
        if (Internal.equals(this.double_player_count, r6.double_player_count) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.ratio;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.unit;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.double_player_count;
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
        r0.ratio = this.ratio.intValue();
        r0.unit = this.unit.intValue();
        r0.double_player_count = this.double_player_count.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
