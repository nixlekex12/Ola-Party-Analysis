package net.ihago.money.api.theme3d;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BuyTicketRes extends AndroidMessage<BuyTicketRes, Builder> {
    public static final ProtoAdapter<BuyTicketRes> ADAPTER = null;
    public static final Parcelable.Creator<BuyTicketRes> CREATOR = null;
    public static final Long DEFAULT_TICKET_LEFTOVER = null;
    public static final Long DEFAULT_TICKET_NUM = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long ticket_leftover;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long ticket_num;

    public static final class Builder extends Message.Builder<BuyTicketRes, Builder> {
        public Result result;
        public long ticket_leftover;
        public long ticket_num;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BuyTicketRes build() {
            return new BuyTicketRes(this.result, Long.valueOf(this.ticket_num), Long.valueOf(this.ticket_leftover), super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder ticket_leftover(Long r3) {
            this.ticket_leftover = r3.longValue();
            return this;
        }

        public Builder ticket_num(Long r3) {
            this.ticket_num = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<BuyTicketRes> r0 = ProtoAdapter.newMessageAdapter(BuyTicketRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TICKET_NUM = 0L;
        DEFAULT_TICKET_LEFTOVER = 0L;
    }

    public BuyTicketRes(Result r2, Long r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public BuyTicketRes(Result r2, Long r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.ticket_num = r3;
        this.ticket_leftover = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BuyTicketRes) == true) goto L8;
        return false;
    L8:
        BuyTicketRes r6 = (BuyTicketRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.ticket_num, r6.ticket_num) == false) goto L17;
        if (Internal.equals(this.ticket_leftover, r6.ticket_leftover) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.ticket_num;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.ticket_leftover;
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
        r0.result = this.result;
        r0.ticket_num = this.ticket_num.longValue();
        r0.ticket_leftover = this.ticket_leftover.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
