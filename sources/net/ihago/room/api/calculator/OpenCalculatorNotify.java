package net.ihago.room.api.calculator;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class OpenCalculatorNotify extends AndroidMessage<OpenCalculatorNotify, Builder> {
    public static final ProtoAdapter<OpenCalculatorNotify> ADAPTER = null;
    public static final Parcelable.Creator<OpenCalculatorNotify> CREATOR = null;
    public static final Boolean DEFAULT_IS_SHOW_HAT = null;
    public static final String DEFAULT_NICK = "";
    public static final Long DEFAULT_SEAT = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.api.calculator.NotifyExtend#ADAPTER", tag = 20)
    public final NotifyExtend ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public final Boolean is_show_hat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long seat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long uid;

    public static final class Builder extends Message.Builder<OpenCalculatorNotify, Builder> {
        public NotifyExtend ext;
        public boolean is_show_hat;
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
        public OpenCalculatorNotify build() {
            return new OpenCalculatorNotify(Long.valueOf(this.uid), this.nick, Long.valueOf(this.seat), Boolean.valueOf(this.is_show_hat), this.ext, super.buildUnknownFields());
        }

        public Builder ext(NotifyExtend r1) {
            this.ext = r1;
            return this;
        }

        public Builder is_show_hat(Boolean r1) {
            this.is_show_hat = r1.booleanValue();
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
        ProtoAdapter<OpenCalculatorNotify> r0 = ProtoAdapter.newMessageAdapter(OpenCalculatorNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_SEAT = 0L;
        DEFAULT_IS_SHOW_HAT = Boolean.FALSE;
    }

    public OpenCalculatorNotify(Long r8, String r9, Long r10, Boolean r11, NotifyExtend r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public OpenCalculatorNotify(Long r2, String r3, Long r4, Boolean r5, NotifyExtend r6, ByteString r7) {
        super(ADAPTER, r7);
        this.uid = r2;
        this.nick = r3;
        this.seat = r4;
        this.is_show_hat = r5;
        this.ext = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof OpenCalculatorNotify) == true) goto L8;
        return false;
    L8:
        OpenCalculatorNotify r6 = (OpenCalculatorNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L21;
        if (Internal.equals(this.nick, r6.nick) == false) goto L21;
        if (Internal.equals(this.seat, r6.seat) == false) goto L21;
        if (Internal.equals(this.is_show_hat, r6.is_show_hat) == false) goto L21;
        if (Internal.equals(this.ext, r6.ext) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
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
        Boolean r12 = this.is_show_hat;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        NotifyExtend r15 = this.ext;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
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
        r0.is_show_hat = this.is_show_hat.booleanValue();
        r0.ext = this.ext;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
