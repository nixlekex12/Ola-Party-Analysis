package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FreezeSeatReq extends AndroidMessage<FreezeSeatReq, Builder> {
    public static final ProtoAdapter<FreezeSeatReq> ADAPTER = null;
    public static final Parcelable.Creator<FreezeSeatReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Boolean DEFAULT_FREEZE = null;
    public static final Integer DEFAULT_SEAT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean freeze;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer seat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 4)
    public final List<Integer> seats;

    public static final class Builder extends Message.Builder<FreezeSeatReq, Builder> {
        public String cid;
        public boolean freeze;
        public int seat;
        public List<Integer> seats;

        public Builder() {
            this.seats = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FreezeSeatReq build() {
            return new FreezeSeatReq(this.cid, Integer.valueOf(this.seat), Boolean.valueOf(this.freeze), this.seats, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder freeze(Boolean r1) {
            this.freeze = r1.booleanValue();
            return this;
        }

        public Builder seat(Integer r1) {
            this.seat = r1.intValue();
            return this;
        }

        public Builder seats(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.seats = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<FreezeSeatReq> r0 = ProtoAdapter.newMessageAdapter(FreezeSeatReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEAT = 0;
        DEFAULT_FREEZE = Boolean.FALSE;
    }

    public FreezeSeatReq(String r7, Integer r8, Boolean r9, List<Integer> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public FreezeSeatReq(String r2, Integer r3, Boolean r4, List<Integer> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.cid = r2;
        this.seat = r3;
        this.freeze = r4;
        this.seats = Internal.immutableCopyOf("seats", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FreezeSeatReq) == true) goto L8;
        return false;
    L8:
        FreezeSeatReq r6 = (FreezeSeatReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L19;
        if (Internal.equals(this.seat, r6.seat) == false) goto L19;
        if (Internal.equals(this.freeze, r6.freeze) == false) goto L19;
        if (this.seats.equals(r6.seats) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.seat;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.freeze;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.seats.hashCode();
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
        r0.cid = this.cid;
        r0.seat = this.seat.intValue();
        r0.freeze = this.freeze.booleanValue();
        r0.seats = Internal.copyOf(this.seats);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
