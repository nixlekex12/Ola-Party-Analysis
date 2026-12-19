package net.ihago.money.api.privilege;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GiftDiamondLevelConf extends AndroidMessage<GiftDiamondLevelConf, Builder> {
    public static final ProtoAdapter<GiftDiamondLevelConf> ADAPTER = null;
    public static final Parcelable.Creator<GiftDiamondLevelConf> CREATOR = null;
    public static final Long DEFAULT_DIAMOND = null;
    public static final Long DEFAULT_LEVEL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long diamond;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long level;

    public static final class Builder extends Message.Builder<GiftDiamondLevelConf, Builder> {
        public long diamond;
        public long level;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GiftDiamondLevelConf build() {
            return new GiftDiamondLevelConf(Long.valueOf(this.diamond), Long.valueOf(this.level), super.buildUnknownFields());
        }

        public Builder diamond(Long r3) {
            this.diamond = r3.longValue();
            return this;
        }

        public Builder level(Long r3) {
            this.level = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GiftDiamondLevelConf> r0 = ProtoAdapter.newMessageAdapter(GiftDiamondLevelConf.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_DIAMOND = 0L;
        DEFAULT_LEVEL = 0L;
    }

    public GiftDiamondLevelConf(Long r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GiftDiamondLevelConf(Long r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.diamond = r2;
        this.level = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GiftDiamondLevelConf) == true) goto L8;
        return false;
    L8:
        GiftDiamondLevelConf r6 = (GiftDiamondLevelConf) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.diamond, r6.diamond) == false) goto L15;
        if (Internal.equals(this.level, r6.level) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.diamond;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.level;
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
        r0.diamond = this.diamond.longValue();
        r0.level = this.level.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
