package net.ihago.room.srv.micup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class DeterminationNotify extends AndroidMessage<DeterminationNotify, Builder> {
    public static final ProtoAdapter<DeterminationNotify> ADAPTER = null;
    public static final Parcelable.Creator<DeterminationNotify> CREATOR = null;
    public static final ECode DEFAULT_CODE = null;
    public static final Boolean DEFAULT_IS_OUT = null;
    public static final Boolean DEFAULT_IS_OVER = null;
    public static final Boolean DEFAULT_IS_SUCCESS = null;
    public static final Integer DEFAULT_REVIVAL_TIME = null;
    public static final Integer DEFAULT_ROUND = null;
    public static final Integer DEFAULT_TERM = null;
    public static final Boolean DEFAULT_TRY_REVIVAL = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _code_value;

    @WireField(adapter = "net.ihago.room.srv.micup.ECode#ADAPTER", tag = 8)
    public final ECode code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean is_out;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean is_over;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean is_success;

    @WireField(adapter = "net.ihago.room.srv.micup.PlayerInfo#ADAPTER", tag = 7)
    public final PlayerInfo player;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer revival_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer round;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer term;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public final Boolean try_revival;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long uid;

    public static final class Builder extends Message.Builder<DeterminationNotify, Builder> {
        private int _code_value;
        public ECode code;
        public boolean is_out;
        public boolean is_over;
        public boolean is_success;
        public PlayerInfo player;
        public int revival_time;
        public int round;
        public int term;
        public boolean try_revival;
        public long uid;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._code_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public DeterminationNotify build() {
            return new DeterminationNotify(Boolean.valueOf(this.is_success), Boolean.valueOf(this.is_out), Boolean.valueOf(this.is_over), Long.valueOf(this.uid), Integer.valueOf(this.round), Integer.valueOf(this.term), this.player, this.code, this._code_value, Boolean.valueOf(this.try_revival), Integer.valueOf(this.revival_time), super.buildUnknownFields());
        }

        public Builder code(ECode r2) {
            this.code = r2;
            if (r2 == ECode.UNRECOGNIZED) goto L5;
            this._code_value = r2.getValue();
        L5:
            return this;
        }

        public Builder is_out(Boolean r1) {
            this.is_out = r1.booleanValue();
            return this;
        }

        public Builder is_over(Boolean r1) {
            this.is_over = r1.booleanValue();
            return this;
        }

        public Builder is_success(Boolean r1) {
            this.is_success = r1.booleanValue();
            return this;
        }

        public Builder player(PlayerInfo r1) {
            this.player = r1;
            return this;
        }

        public Builder revival_time(Integer r1) {
            this.revival_time = r1.intValue();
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

        public Builder try_revival(Boolean r1) {
            this.try_revival = r1.booleanValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<DeterminationNotify> r0 = ProtoAdapter.newMessageAdapter(DeterminationNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_IS_SUCCESS = r1;
        DEFAULT_IS_OUT = r1;
        DEFAULT_IS_OVER = r1;
        DEFAULT_UID = 0L;
        DEFAULT_ROUND = 0;
        DEFAULT_TERM = 0;
        DEFAULT_CODE = ECode.kRetSuccess;
        DEFAULT_TRY_REVIVAL = r1;
        DEFAULT_REVIVAL_TIME = 0;
    }

    public DeterminationNotify(Boolean r14, Boolean r15, Boolean r16, Long r17, Integer r18, Integer r19, PlayerInfo r20, ECode r21, int r22, Boolean r23, Integer r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public DeterminationNotify(Boolean r2, Boolean r3, Boolean r4, Long r5, Integer r6, Integer r7, PlayerInfo r8, ECode r9, int r10, Boolean r11, Integer r12, ByteString r13) {
        super(ADAPTER, r13);
        DEFAULT_CODE.getValue();
        this.is_success = r2;
        this.is_out = r3;
        this.is_over = r4;
        this.uid = r5;
        this.round = r6;
        this.term = r7;
        this.player = r8;
        this.code = r9;
        this._code_value = r10;
        this.try_revival = r11;
        this.revival_time = r12;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof DeterminationNotify) == true) goto L8;
        return false;
    L8:
        DeterminationNotify r6 = (DeterminationNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L33:
        return false;
    L11:
        if (Internal.equals(this.is_success, r6.is_success) == false) goto L33;
        if (Internal.equals(this.is_out, r6.is_out) == false) goto L33;
        if (Internal.equals(this.is_over, r6.is_over) == false) goto L33;
        if (Internal.equals(this.uid, r6.uid) == false) goto L33;
        if (Internal.equals(this.round, r6.round) == false) goto L33;
        if (Internal.equals(this.term, r6.term) == false) goto L33;
        if (Internal.equals(this.player, r6.player) == false) goto L33;
        if (Internal.equals(this.code, r6.code) == false) goto L33;
        if (Internal.equals(Integer.valueOf(this._code_value), Integer.valueOf(r6._code_value)) == false) goto L33;
        if (Internal.equals(this.try_revival, r6.try_revival) == false) goto L33;
        if (Internal.equals(this.revival_time, r6.revival_time) == false) goto L33;
        return true;
    }

    public final int getCodeValue() {
        return this._code_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L45;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.is_success;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.is_out;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.is_over;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.uid;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.round;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.term;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        PlayerInfo r21 = this.player;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        ECode r24 = this.code;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (((r23 + r25) * 37) + this._code_value) * 37;
        Boolean r27 = this.try_revival;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Integer r30 = this.revival_time;
        if (r30 == null) goto L43;
        r3 = r30.hashCode();
    L43:
        int r31 = r29 + r3;
        this.hashCode = r31;
        return r31;
    L39:
        r28 = 0;
        goto L40
    L35:
        r25 = 0;
        goto L36
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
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
    L45:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.is_success = this.is_success.booleanValue();
        r0.is_out = this.is_out.booleanValue();
        r0.is_over = this.is_over.booleanValue();
        r0.uid = this.uid.longValue();
        r0.round = this.round.intValue();
        r0.term = this.term.intValue();
        r0.player = this.player;
        r0.code = this.code;
        Builder.access$002(r0, this._code_value);
        r0.try_revival = this.try_revival.booleanValue();
        r0.revival_time = this.revival_time.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
