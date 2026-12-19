package net.ihago.channel.srv.roompk;

import android.os.Parcelable;
import biz.SeatUser;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Seat extends AndroidMessage<Seat, Builder> {
    public static final ProtoAdapter<Seat> ADAPTER = null;
    public static final Parcelable.Creator<Seat> CREATOR = null;
    public static final Long DEFAULT_LEVEL = null;
    public static final Boolean DEFAULT_LOSE_SEAT = null;
    public static final Long DEFAULT_SCORE = null;
    public static final Integer DEFAULT_SURRENDER_STATUS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public final Boolean lose_seat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long score;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer surrender_status;

    @WireField(adapter = "biz.SeatUser#ADAPTER", tag = 1)
    public final SeatUser user;

    public static final class Builder extends Message.Builder<Seat, Builder> {
        public long level;
        public boolean lose_seat;
        public long score;
        public int surrender_status;
        public SeatUser user;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Seat build() {
            return new Seat(this.user, Long.valueOf(this.score), Long.valueOf(this.level), Boolean.valueOf(this.lose_seat), Integer.valueOf(this.surrender_status), super.buildUnknownFields());
        }

        public Builder level(Long r3) {
            this.level = r3.longValue();
            return this;
        }

        public Builder lose_seat(Boolean r1) {
            this.lose_seat = r1.booleanValue();
            return this;
        }

        public Builder score(Long r3) {
            this.score = r3.longValue();
            return this;
        }

        public Builder surrender_status(Integer r1) {
            this.surrender_status = r1.intValue();
            return this;
        }

        public Builder user(SeatUser r1) {
            this.user = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Seat> r0 = ProtoAdapter.newMessageAdapter(Seat.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SCORE = 0L;
        DEFAULT_LEVEL = 0L;
        DEFAULT_LOSE_SEAT = Boolean.FALSE;
        DEFAULT_SURRENDER_STATUS = 0;
    }

    public Seat(SeatUser r8, Long r9, Long r10, Boolean r11, Integer r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public Seat(SeatUser r2, Long r3, Long r4, Boolean r5, Integer r6, ByteString r7) {
        super(ADAPTER, r7);
        this.user = r2;
        this.score = r3;
        this.level = r4;
        this.lose_seat = r5;
        this.surrender_status = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Seat) == true) goto L8;
        return false;
    L8:
        Seat r6 = (Seat) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.user, r6.user) == false) goto L21;
        if (Internal.equals(this.score, r6.score) == false) goto L21;
        if (Internal.equals(this.level, r6.level) == false) goto L21;
        if (Internal.equals(this.lose_seat, r6.lose_seat) == false) goto L21;
        if (Internal.equals(this.surrender_status, r6.surrender_status) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        SeatUser r2 = this.user;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.score;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.level;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.lose_seat;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.surrender_status;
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
        r0.user = this.user;
        r0.score = this.score.longValue();
        r0.level = this.level.longValue();
        r0.lose_seat = this.lose_seat.booleanValue();
        r0.surrender_status = this.surrender_status.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
