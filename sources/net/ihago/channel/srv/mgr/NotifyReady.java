package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NotifyReady extends AndroidMessage<NotifyReady, Builder> {
    public static final ProtoAdapter<NotifyReady> ADAPTER = null;
    public static final Parcelable.Creator<NotifyReady> CREATOR = null;
    public static final Boolean DEFAULT_READY = null;
    public static final Integer DEFAULT_SEAT = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean ready;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer seat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long uid;

    public static final class Builder extends Message.Builder<NotifyReady, Builder> {
        public boolean ready;
        public int seat;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotifyReady build() {
            return new NotifyReady(Integer.valueOf(this.seat), Long.valueOf(this.uid), Boolean.valueOf(this.ready), super.buildUnknownFields());
        }

        public Builder ready(Boolean r1) {
            this.ready = r1.booleanValue();
            return this;
        }

        public Builder seat(Integer r1) {
            this.seat = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<NotifyReady> r0 = ProtoAdapter.newMessageAdapter(NotifyReady.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEAT = 0;
        DEFAULT_UID = 0L;
        DEFAULT_READY = Boolean.FALSE;
    }

    public NotifyReady(Integer r2, Long r3, Boolean r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public NotifyReady(Integer r2, Long r3, Boolean r4, ByteString r5) {
        super(ADAPTER, r5);
        this.seat = r2;
        this.uid = r3;
        this.ready = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotifyReady) == true) goto L8;
        return false;
    L8:
        NotifyReady r6 = (NotifyReady) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.seat, r6.seat) == false) goto L17;
        if (Internal.equals(this.uid, r6.uid) == false) goto L17;
        if (Internal.equals(this.ready, r6.ready) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.seat;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.ready;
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
        r0.seat = this.seat.intValue();
        r0.uid = this.uid.longValue();
        r0.ready = this.ready.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
