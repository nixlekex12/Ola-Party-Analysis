package net.ihago.room.api.calculator;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SeatUserCharmData extends AndroidMessage<SeatUserCharmData, Builder> {
    public static final ProtoAdapter<SeatUserCharmData> ADAPTER = null;
    public static final Parcelable.Creator<SeatUserCharmData> CREATOR = null;
    public static final Long DEFAULT_CHARM = null;
    public static final Long DEFAULT_RAISE_VALUE = null;
    public static final Long DEFAULT_SEAT = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long charm;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long raise_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long seat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<SeatUserCharmData, Builder> {
        public long charm;
        public long raise_value;
        public long seat;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SeatUserCharmData build() {
            return new SeatUserCharmData(Long.valueOf(this.uid), Long.valueOf(this.charm), Long.valueOf(this.seat), Long.valueOf(this.raise_value), super.buildUnknownFields());
        }

        public Builder charm(Long r3) {
            this.charm = r3.longValue();
            return this;
        }

        public Builder raise_value(Long r3) {
            this.raise_value = r3.longValue();
            return this;
        }

        public Builder seat(Long r3) {
            this.seat = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SeatUserCharmData> r0 = ProtoAdapter.newMessageAdapter(SeatUserCharmData.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_CHARM = 0L;
        DEFAULT_SEAT = 0L;
        DEFAULT_RAISE_VALUE = 0L;
    }

    public SeatUserCharmData(Long r7, Long r8, Long r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public SeatUserCharmData(Long r2, Long r3, Long r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.uid = r2;
        this.charm = r3;
        this.seat = r4;
        this.raise_value = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SeatUserCharmData) == true) goto L8;
        return false;
    L8:
        SeatUserCharmData r6 = (SeatUserCharmData) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L19;
        if (Internal.equals(this.charm, r6.charm) == false) goto L19;
        if (Internal.equals(this.seat, r6.seat) == false) goto L19;
        if (Internal.equals(this.raise_value, r6.raise_value) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.charm;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.seat;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.raise_value;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.uid = this.uid.longValue();
        r0.charm = this.charm.longValue();
        r0.seat = this.seat.longValue();
        r0.raise_value = this.raise_value.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
