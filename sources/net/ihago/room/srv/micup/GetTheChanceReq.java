package net.ihago.room.srv.micup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetTheChanceReq extends AndroidMessage<GetTheChanceReq, Builder> {
    public static final ProtoAdapter<GetTheChanceReq> ADAPTER = null;
    public static final Parcelable.Creator<GetTheChanceReq> CREATOR = null;
    public static final Integer DEFAULT_ROUND = null;
    public static final Integer DEFAULT_TERM = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer round;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer term;

    public static final class Builder extends Message.Builder<GetTheChanceReq, Builder> {
        public int round;
        public int term;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTheChanceReq build() {
            return new GetTheChanceReq(Integer.valueOf(this.term), Integer.valueOf(this.round), super.buildUnknownFields());
        }

        public Builder round(Integer r1) {
            this.round = r1.intValue();
            return this;
        }

        public Builder term(Integer r1) {
            this.term = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetTheChanceReq> r0 = ProtoAdapter.newMessageAdapter(GetTheChanceReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TERM = 0;
        DEFAULT_ROUND = 0;
    }

    public GetTheChanceReq(Integer r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetTheChanceReq(Integer r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.term = r2;
        this.round = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTheChanceReq) == true) goto L8;
        return false;
    L8:
        GetTheChanceReq r6 = (GetTheChanceReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.term, r6.term) == false) goto L15;
        if (Internal.equals(this.round, r6.round) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.term;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.round;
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
        r0.term = this.term.intValue();
        r0.round = this.round.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
