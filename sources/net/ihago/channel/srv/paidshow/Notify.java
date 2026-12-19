package net.ihago.channel.srv.paidshow;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Notify extends AndroidMessage<Notify, Builder> {
    public static final ProtoAdapter<Notify> ADAPTER = null;
    public static final Parcelable.Creator<Notify> CREATOR = null;
    public static final Integer DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.channel.srv.paidshow.PaidStatusNotify#ADAPTER", tag = 12)
    public final PaidStatusNotify paid_status;

    @WireField(adapter = "net.ihago.channel.srv.paidshow.TicketReceiptsNotify#ADAPTER", tag = 11)
    public final TicketReceiptsNotify ticket_receipts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer uri;

    public static final class Builder extends Message.Builder<Notify, Builder> {
        public Header header;
        public PaidStatusNotify paid_status;
        public TicketReceiptsNotify ticket_receipts;
        public int uri;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Notify build() {
            return new Notify(this.header, Integer.valueOf(this.uri), this.ticket_receipts, this.paid_status, super.buildUnknownFields());
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder paid_status(PaidStatusNotify r1) {
            this.paid_status = r1;
            return this;
        }

        public Builder ticket_receipts(TicketReceiptsNotify r1) {
            this.ticket_receipts = r1;
            return this;
        }

        public Builder uri(Integer r1) {
            this.uri = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<Notify> r0 = ProtoAdapter.newMessageAdapter(Notify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = 0;
    }

    public Notify(Header r7, Integer r8, TicketReceiptsNotify r9, PaidStatusNotify r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public Notify(Header r2, Integer r3, TicketReceiptsNotify r4, PaidStatusNotify r5, ByteString r6) {
        super(ADAPTER, r6);
        this.header = r2;
        this.uri = r3;
        this.ticket_receipts = r4;
        this.paid_status = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Notify) == true) goto L8;
        return false;
    L8:
        Notify r6 = (Notify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L19;
        if (Internal.equals(this.uri, r6.uri) == false) goto L19;
        if (Internal.equals(this.ticket_receipts, r6.ticket_receipts) == false) goto L19;
        if (Internal.equals(this.paid_status, r6.paid_status) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        TicketReceiptsNotify r9 = this.ticket_receipts;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        PaidStatusNotify r12 = this.paid_status;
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
        r0.header = this.header;
        r0.uri = this.uri.intValue();
        r0.ticket_receipts = this.ticket_receipts;
        r0.paid_status = this.paid_status;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
