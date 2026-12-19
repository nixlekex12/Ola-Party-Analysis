package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class LevelQuickenCard2DExtend extends AndroidMessage<LevelQuickenCard2DExtend, Builder> {
    public static final ProtoAdapter<LevelQuickenCard2DExtend> ADAPTER = null;
    public static final Parcelable.Creator<LevelQuickenCard2DExtend> CREATOR = null;
    public static final Long DEFAULT_ACCELERATION = null;
    public static final Long DEFAULT_ACTIVITY_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long acceleration;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long activity_id;

    public static final class Builder extends Message.Builder<LevelQuickenCard2DExtend, Builder> {
        public long acceleration;
        public long activity_id;

        public Builder() {
        }

        public Builder acceleration(Long r3) {
            this.acceleration = r3.longValue();
            return this;
        }

        public Builder activity_id(Long r3) {
            this.activity_id = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public LevelQuickenCard2DExtend build() {
            return new LevelQuickenCard2DExtend(Long.valueOf(this.acceleration), Long.valueOf(this.activity_id), super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<LevelQuickenCard2DExtend> r0 = ProtoAdapter.newMessageAdapter(LevelQuickenCard2DExtend.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ACCELERATION = 0L;
        DEFAULT_ACTIVITY_ID = 0L;
    }

    public LevelQuickenCard2DExtend(Long r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public LevelQuickenCard2DExtend(Long r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.acceleration = r2;
        this.activity_id = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof LevelQuickenCard2DExtend) == true) goto L8;
        return false;
    L8:
        LevelQuickenCard2DExtend r6 = (LevelQuickenCard2DExtend) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.acceleration, r6.acceleration) == false) goto L15;
        if (Internal.equals(this.activity_id, r6.activity_id) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.acceleration;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.activity_id;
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
        r0.acceleration = this.acceleration.longValue();
        r0.activity_id = this.activity_id.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
