package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SetSeatPatternReq extends AndroidMessage<SetSeatPatternReq, Builder> {
    public static final ProtoAdapter<SetSeatPatternReq> ADAPTER = null;
    public static final Parcelable.Creator<SetSeatPatternReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Integer DEFAULT_SEAT_PATTERN = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer seat_pattern;

    public static final class Builder extends Message.Builder<SetSeatPatternReq, Builder> {
        public String cid;
        public int seat_pattern;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SetSeatPatternReq build() {
            return new SetSeatPatternReq(this.cid, Integer.valueOf(this.seat_pattern), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder seat_pattern(Integer r1) {
            this.seat_pattern = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SetSeatPatternReq> r0 = ProtoAdapter.newMessageAdapter(SetSeatPatternReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEAT_PATTERN = 0;
    }

    public SetSeatPatternReq(String r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public SetSeatPatternReq(String r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.cid = r2;
        this.seat_pattern = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SetSeatPatternReq) == true) goto L8;
        return false;
    L8:
        SetSeatPatternReq r6 = (SetSeatPatternReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L15;
        if (Internal.equals(this.seat_pattern, r6.seat_pattern) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.seat_pattern;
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
        r0.cid = this.cid;
        r0.seat_pattern = this.seat_pattern.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
