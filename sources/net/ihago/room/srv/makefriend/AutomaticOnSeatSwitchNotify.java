package net.ihago.room.srv.makefriend;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AutomaticOnSeatSwitchNotify extends AndroidMessage<AutomaticOnSeatSwitchNotify, Builder> {
    public static final ProtoAdapter<AutomaticOnSeatSwitchNotify> ADAPTER = null;
    public static final Parcelable.Creator<AutomaticOnSeatSwitchNotify> CREATOR = null;
    public static final Boolean DEFAULT_FORBID_AUTOMATIC_SEAT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean forbid_automatic_seat;

    public static final class Builder extends Message.Builder<AutomaticOnSeatSwitchNotify, Builder> {
        public boolean forbid_automatic_seat;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AutomaticOnSeatSwitchNotify build() {
            return new AutomaticOnSeatSwitchNotify(Boolean.valueOf(this.forbid_automatic_seat), super.buildUnknownFields());
        }

        public Builder forbid_automatic_seat(Boolean r1) {
            this.forbid_automatic_seat = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<AutomaticOnSeatSwitchNotify> r0 = ProtoAdapter.newMessageAdapter(AutomaticOnSeatSwitchNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FORBID_AUTOMATIC_SEAT = Boolean.FALSE;
    }

    public AutomaticOnSeatSwitchNotify(Boolean r2) {
        this(r2, ByteString.EMPTY);
    }

    public AutomaticOnSeatSwitchNotify(Boolean r2, ByteString r3) {
        super(ADAPTER, r3);
        this.forbid_automatic_seat = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AutomaticOnSeatSwitchNotify) == true) goto L8;
        return false;
    L8:
        AutomaticOnSeatSwitchNotify r6 = (AutomaticOnSeatSwitchNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.forbid_automatic_seat, r6.forbid_automatic_seat) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.forbid_automatic_seat;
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
        r0.forbid_automatic_seat = this.forbid_automatic_seat.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
