package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NotifySitdownRemind extends AndroidMessage<NotifySitdownRemind, Builder> {
    public static final ProtoAdapter<NotifySitdownRemind> ADAPTER = null;
    public static final Parcelable.Creator<NotifySitdownRemind> CREATOR = null;
    public static final Integer DEFAULT_SEAT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final Map<String, String> msgs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer seat;

    public static final class Builder extends Message.Builder<NotifySitdownRemind, Builder> {
        public Map<String, String> msgs;
        public int seat;

        public Builder() {
            this.msgs = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotifySitdownRemind build() {
            return new NotifySitdownRemind(Integer.valueOf(this.seat), this.msgs, super.buildUnknownFields());
        }

        public Builder msgs(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.msgs = r1;
            return this;
        }

        public Builder seat(Integer r1) {
            this.seat = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<NotifySitdownRemind> r0 = ProtoAdapter.newMessageAdapter(NotifySitdownRemind.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEAT = 0;
    }

    public NotifySitdownRemind(Integer r2, Map<String, String> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public NotifySitdownRemind(Integer r2, Map<String, String> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.seat = r2;
        this.msgs = Internal.immutableCopyOf("msgs", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotifySitdownRemind) == true) goto L8;
        return false;
    L8:
        NotifySitdownRemind r6 = (NotifySitdownRemind) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.seat, r6.seat) == false) goto L15;
        if (this.msgs.equals(r6.msgs) == false) goto L15;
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
        int r4 = ((r1 + r3) * 37) + this.msgs.hashCode();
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
        r0.msgs = Internal.copyOf(this.msgs);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
