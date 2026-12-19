package net.ihago.room.api.calculator;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ResetCalculatorNotify extends AndroidMessage<ResetCalculatorNotify, Builder> {
    public static final ProtoAdapter<ResetCalculatorNotify> ADAPTER = null;
    public static final Parcelable.Creator<ResetCalculatorNotify> CREATOR = null;
    public static final String DEFAULT_NICK = "";
    public static final Long DEFAULT_SEAT = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.api.calculator.NotifyExtend#ADAPTER", tag = 20)
    public final NotifyExtend ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long seat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long uid;

    public static final class Builder extends Message.Builder<ResetCalculatorNotify, Builder> {
        public NotifyExtend ext;
        public String nick;
        public long seat;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ResetCalculatorNotify build() {
            return new ResetCalculatorNotify(Long.valueOf(this.uid), this.nick, Long.valueOf(this.seat), this.ext, super.buildUnknownFields());
        }

        public Builder ext(NotifyExtend r1) {
            this.ext = r1;
            return this;
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder seat(Long r3) {
            this.seat = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ResetCalculatorNotify> r0 = ProtoAdapter.newMessageAdapter(ResetCalculatorNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_SEAT = 0L;
    }

    public ResetCalculatorNotify(Long r7, String r8, Long r9, NotifyExtend r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public ResetCalculatorNotify(Long r2, String r3, Long r4, NotifyExtend r5, ByteString r6) {
        super(ADAPTER, r6);
        this.uid = r2;
        this.nick = r3;
        this.seat = r4;
        this.ext = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ResetCalculatorNotify) == true) goto L8;
        return false;
    L8:
        ResetCalculatorNotify r6 = (ResetCalculatorNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L19;
        if (Internal.equals(this.nick, r6.nick) == false) goto L19;
        if (Internal.equals(this.seat, r6.seat) == false) goto L19;
        if (Internal.equals(this.ext, r6.ext) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.nick;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.seat;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        NotifyExtend r12 = this.ext;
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
        r0.uid = this.uid.longValue();
        r0.nick = this.nick;
        r0.seat = this.seat.longValue();
        r0.ext = this.ext;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
