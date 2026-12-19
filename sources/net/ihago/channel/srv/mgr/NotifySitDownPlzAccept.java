package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NotifySitDownPlzAccept extends AndroidMessage<NotifySitDownPlzAccept, Builder> {
    public static final ProtoAdapter<NotifySitDownPlzAccept> ADAPTER = null;
    public static final Parcelable.Creator<NotifySitDownPlzAccept> CREATOR = null;
    public static final Boolean DEFAULT_ACCEPT = null;
    public static final Integer DEFAULT_SEAT = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean accept;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer seat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<NotifySitDownPlzAccept, Builder> {
        public boolean accept;
        public int seat;
        public long uid;

        public Builder() {
        }

        public Builder accept(Boolean r1) {
            this.accept = r1.booleanValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotifySitDownPlzAccept build() {
            return new NotifySitDownPlzAccept(Long.valueOf(this.uid), Boolean.valueOf(this.accept), Integer.valueOf(this.seat), super.buildUnknownFields());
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
        ProtoAdapter<NotifySitDownPlzAccept> r0 = ProtoAdapter.newMessageAdapter(NotifySitDownPlzAccept.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_ACCEPT = Boolean.FALSE;
        DEFAULT_SEAT = 0;
    }

    public NotifySitDownPlzAccept(Long r2, Boolean r3, Integer r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public NotifySitDownPlzAccept(Long r2, Boolean r3, Integer r4, ByteString r5) {
        super(ADAPTER, r5);
        this.uid = r2;
        this.accept = r3;
        this.seat = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotifySitDownPlzAccept) == true) goto L8;
        return false;
    L8:
        NotifySitDownPlzAccept r6 = (NotifySitDownPlzAccept) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L17;
        if (Internal.equals(this.accept, r6.accept) == false) goto L17;
        if (Internal.equals(this.seat, r6.seat) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.accept;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.seat;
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
        r0.uid = this.uid.longValue();
        r0.accept = this.accept.booleanValue();
        r0.seat = this.seat.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
