package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NotifyUnlockSeat extends AndroidMessage<NotifyUnlockSeat, Builder> {
    public static final ProtoAdapter<NotifyUnlockSeat> ADAPTER = null;
    public static final Parcelable.Creator<NotifyUnlockSeat> CREATOR = null;
    public static final Integer DEFAULT_SEAT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer seat;

    public static final class Builder extends Message.Builder<NotifyUnlockSeat, Builder> {
        public int seat;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotifyUnlockSeat build() {
            return new NotifyUnlockSeat(Integer.valueOf(this.seat), super.buildUnknownFields());
        }

        public Builder seat(Integer r1) {
            this.seat = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<NotifyUnlockSeat> r0 = ProtoAdapter.newMessageAdapter(NotifyUnlockSeat.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEAT = 0;
    }

    public NotifyUnlockSeat(Integer r2) {
        this(r2, ByteString.EMPTY);
    }

    public NotifyUnlockSeat(Integer r2, ByteString r3) {
        super(ADAPTER, r3);
        this.seat = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotifyUnlockSeat) == true) goto L8;
        return false;
    L8:
        NotifyUnlockSeat r6 = (NotifyUnlockSeat) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.seat, r6.seat) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.seat;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.seat = this.seat.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
