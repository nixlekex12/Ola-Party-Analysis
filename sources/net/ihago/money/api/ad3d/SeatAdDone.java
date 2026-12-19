package net.ihago.money.api.ad3d;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SeatAdDone extends AndroidMessage<SeatAdDone, Builder> {
    public static final ProtoAdapter<SeatAdDone> ADAPTER = null;
    public static final Parcelable.Creator<SeatAdDone> CREATOR = null;
    public static final Long DEFAULT_SEAT_ID = null;
    public static final Long DEFAULT_STATUS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long seat_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long status;

    public static final class Builder extends Message.Builder<SeatAdDone, Builder> {
        public long seat_id;
        public long status;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SeatAdDone build() {
            return new SeatAdDone(Long.valueOf(this.seat_id), Long.valueOf(this.status), super.buildUnknownFields());
        }

        public Builder seat_id(Long r3) {
            this.seat_id = r3.longValue();
            return this;
        }

        public Builder status(Long r3) {
            this.status = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SeatAdDone> r0 = ProtoAdapter.newMessageAdapter(SeatAdDone.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEAT_ID = 0L;
        DEFAULT_STATUS = 0L;
    }

    public SeatAdDone(Long r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public SeatAdDone(Long r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.seat_id = r2;
        this.status = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SeatAdDone) == true) goto L8;
        return false;
    L8:
        SeatAdDone r6 = (SeatAdDone) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.seat_id, r6.seat_id) == false) goto L15;
        if (Internal.equals(this.status, r6.status) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.seat_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.status;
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
        r0.seat_id = this.seat_id.longValue();
        r0.status = this.status.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
