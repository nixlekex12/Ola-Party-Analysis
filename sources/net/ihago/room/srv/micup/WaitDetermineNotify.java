package net.ihago.room.srv.micup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class WaitDetermineNotify extends AndroidMessage<WaitDetermineNotify, Builder> {
    public static final ProtoAdapter<WaitDetermineNotify> ADAPTER = null;
    public static final Parcelable.Creator<WaitDetermineNotify> CREATOR = null;
    public static final Integer DEFAULT_ROUND = null;
    public static final Integer DEFAULT_TERM = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer round;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer term;

    public static final class Builder extends Message.Builder<WaitDetermineNotify, Builder> {
        public int round;
        public int term;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public WaitDetermineNotify build() {
            return new WaitDetermineNotify(Integer.valueOf(this.round), Integer.valueOf(this.term), super.buildUnknownFields());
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
        ProtoAdapter<WaitDetermineNotify> r0 = ProtoAdapter.newMessageAdapter(WaitDetermineNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ROUND = 0;
        DEFAULT_TERM = 0;
    }

    public WaitDetermineNotify(Integer r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public WaitDetermineNotify(Integer r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.round = r2;
        this.term = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof WaitDetermineNotify) == true) goto L8;
        return false;
    L8:
        WaitDetermineNotify r6 = (WaitDetermineNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.round, r6.round) == false) goto L15;
        if (Internal.equals(this.term, r6.term) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.round;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.term;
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
        r0.round = this.round.intValue();
        r0.term = this.term.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
