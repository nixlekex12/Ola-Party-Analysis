package net.ihago.room.srv.micup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NextRoundNotify extends AndroidMessage<NextRoundNotify, Builder> {
    public static final ProtoAdapter<NextRoundNotify> ADAPTER = null;
    public static final Parcelable.Creator<NextRoundNotify> CREATOR = null;
    public static final Integer DEFAULT_MAX_ROUND = null;
    public static final Integer DEFAULT_ROUND = null;
    public static final Integer DEFAULT_TERM = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer max_round;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer round;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer term;

    public static final class Builder extends Message.Builder<NextRoundNotify, Builder> {
        public int max_round;
        public int round;
        public int term;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NextRoundNotify build() {
            return new NextRoundNotify(Integer.valueOf(this.round), Integer.valueOf(this.term), Integer.valueOf(this.max_round), super.buildUnknownFields());
        }

        public Builder max_round(Integer r1) {
            this.max_round = r1.intValue();
            return this;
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
        ProtoAdapter<NextRoundNotify> r0 = ProtoAdapter.newMessageAdapter(NextRoundNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ROUND = 0;
        DEFAULT_TERM = 0;
        DEFAULT_MAX_ROUND = 0;
    }

    public NextRoundNotify(Integer r2, Integer r3, Integer r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public NextRoundNotify(Integer r2, Integer r3, Integer r4, ByteString r5) {
        super(ADAPTER, r5);
        this.round = r2;
        this.term = r3;
        this.max_round = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NextRoundNotify) == true) goto L8;
        return false;
    L8:
        NextRoundNotify r6 = (NextRoundNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.round, r6.round) == false) goto L17;
        if (Internal.equals(this.term, r6.term) == false) goto L17;
        if (Internal.equals(this.max_round, r6.max_round) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.round;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.term;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.max_round;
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
        r0.round = this.round.intValue();
        r0.term = this.term.intValue();
        r0.max_round = this.max_round.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
