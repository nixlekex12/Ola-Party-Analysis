package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class UpdateDoubleProcessStatusReq extends AndroidMessage<UpdateDoubleProcessStatusReq, Builder> {
    public static final ProtoAdapter<UpdateDoubleProcessStatusReq> ADAPTER = null;
    public static final Parcelable.Creator<UpdateDoubleProcessStatusReq> CREATOR = null;
    public static final Boolean DEFAULT_IS_DOUBLE = null;
    public static final Integer DEFAULT_RATIO = null;
    public static final Integer DEFAULT_ROUND = null;
    public static final Long DEFAULT_SEQUENCE = null;
    public static final DoubleProcessState DEFAULT_STATE = null;
    public static final Integer DEFAULT_STEP = null;
    public static final GameType DEFAULT_TYPE = null;
    public static final GoldCoinDoubleVersion DEFAULT_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _state_value;
    private int _type_value;
    private int _version_value;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseReq#ADAPTER", tag = 1)
    public final BaseReq base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean is_double;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer ratio;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer round;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long sequence;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.DoubleProcessState#ADAPTER", tag = 6)
    public final DoubleProcessState state;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer step;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.GameType#ADAPTER", tag = 2)
    public final GameType type;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.GoldCoinDoubleVersion#ADAPTER", tag = 9)
    public final GoldCoinDoubleVersion version;

    public static final class Builder extends Message.Builder<UpdateDoubleProcessStatusReq, Builder> {
        private int _state_value;
        private int _type_value;
        private int _version_value;
        public BaseReq base;
        public boolean is_double;
        public int ratio;
        public int round;
        public long sequence;
        public DoubleProcessState state;
        public int step;
        public GameType type;
        public GoldCoinDoubleVersion version;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._type_value = r1;
            return r1;
        }

        static /* synthetic */ int access$102(Builder r0, int r1) {
            r0._state_value = r1;
            return r1;
        }

        static /* synthetic */ int access$202(Builder r0, int r1) {
            r0._version_value = r1;
            return r1;
        }

        public Builder base(BaseReq r1) {
            this.base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UpdateDoubleProcessStatusReq build() {
            return new UpdateDoubleProcessStatusReq(this.base, this.type, this._type_value, Long.valueOf(this.sequence), Integer.valueOf(this.round), Integer.valueOf(this.step), this.state, this._state_value, Boolean.valueOf(this.is_double), Integer.valueOf(this.ratio), this.version, this._version_value, super.buildUnknownFields());
        }

        public Builder is_double(Boolean r1) {
            this.is_double = r1.booleanValue();
            return this;
        }

        public Builder ratio(Integer r1) {
            this.ratio = r1.intValue();
            return this;
        }

        public Builder round(Integer r1) {
            this.round = r1.intValue();
            return this;
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }

        public Builder state(DoubleProcessState r2) {
            this.state = r2;
            if (r2 == DoubleProcessState.UNRECOGNIZED) goto L5;
            this._state_value = r2.getValue();
        L5:
            return this;
        }

        public Builder step(Integer r1) {
            this.step = r1.intValue();
            return this;
        }

        public Builder type(GameType r2) {
            this.type = r2;
            if (r2 == GameType.UNRECOGNIZED) goto L5;
            this._type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder version(GoldCoinDoubleVersion r2) {
            this.version = r2;
            if (r2 == GoldCoinDoubleVersion.UNRECOGNIZED) goto L5;
            this._version_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<UpdateDoubleProcessStatusReq> r0 = ProtoAdapter.newMessageAdapter(UpdateDoubleProcessStatusReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = GameType.kNoneType;
        DEFAULT_SEQUENCE = 0L;
        DEFAULT_ROUND = 0;
        DEFAULT_STEP = 0;
        DEFAULT_STATE = DoubleProcessState.kNoneState;
        DEFAULT_IS_DOUBLE = Boolean.FALSE;
        DEFAULT_RATIO = 0;
        DEFAULT_VERSION = GoldCoinDoubleVersion.kOrigin;
    }

    public UpdateDoubleProcessStatusReq(BaseReq r15, GameType r16, int r17, Long r18, Integer r19, Integer r20, DoubleProcessState r21, int r22, Boolean r23, Integer r24, GoldCoinDoubleVersion r25, int r26) {
        this(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, ByteString.EMPTY);
    }

    public UpdateDoubleProcessStatusReq(BaseReq r2, GameType r3, int r4, Long r5, Integer r6, Integer r7, DoubleProcessState r8, int r9, Boolean r10, Integer r11, GoldCoinDoubleVersion r12, int r13, ByteString r14) {
        super(ADAPTER, r14);
        this._type_value = DEFAULT_TYPE.getValue();
        this._state_value = DEFAULT_STATE.getValue();
        DEFAULT_VERSION.getValue();
        this.base = r2;
        this.type = r3;
        this._type_value = r4;
        this.sequence = r5;
        this.round = r6;
        this.step = r7;
        this.state = r8;
        this._state_value = r9;
        this.is_double = r10;
        this.ratio = r11;
        this.version = r12;
        this._version_value = r13;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UpdateDoubleProcessStatusReq) == true) goto L8;
        return false;
    L8:
        UpdateDoubleProcessStatusReq r6 = (UpdateDoubleProcessStatusReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L35:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L35;
        if (Internal.equals(this.type, r6.type) == false) goto L35;
        if (Internal.equals(Integer.valueOf(this._type_value), Integer.valueOf(r6._type_value)) == false) goto L35;
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L35;
        if (Internal.equals(this.round, r6.round) == false) goto L35;
        if (Internal.equals(this.step, r6.step) == false) goto L35;
        if (Internal.equals(this.state, r6.state) == false) goto L35;
        if (Internal.equals(Integer.valueOf(this._state_value), Integer.valueOf(r6._state_value)) == false) goto L35;
        if (Internal.equals(this.is_double, r6.is_double) == false) goto L35;
        if (Internal.equals(this.ratio, r6.ratio) == false) goto L35;
        if (Internal.equals(this.version, r6.version) == false) goto L35;
        if (Internal.equals(Integer.valueOf(this._version_value), Integer.valueOf(r6._version_value)) == false) goto L35;
        return true;
    }

    public final int getStateValue() {
        return this._state_value;
    }

    public final int getTypeValue() {
        return this._type_value;
    }

    public final int getVersionValue() {
        return this._version_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        BaseReq r2 = this.base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        GameType r6 = this.type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._type_value) * 37;
        Long r9 = this.sequence;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.round;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.step;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        DoubleProcessState r18 = this.state;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (((r17 + r19) * 37) + this._state_value) * 37;
        Boolean r21 = this.is_double;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.ratio;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        GoldCoinDoubleVersion r27 = this.version;
        if (r27 == null) goto L39;
        r3 = r27.hashCode();
    L39:
        int r28 = ((r26 + r3) * 37) + this._version_value;
        this.hashCode = r28;
        return r28;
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
    L41:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.base = this.base;
        r0.type = this.type;
        Builder.access$002(r0, this._type_value);
        r0.sequence = this.sequence.longValue();
        r0.round = this.round.intValue();
        r0.step = this.step.intValue();
        r0.state = this.state;
        Builder.access$102(r0, this._state_value);
        r0.is_double = this.is_double.booleanValue();
        r0.ratio = this.ratio.intValue();
        r0.version = this.version;
        Builder.access$202(r0, this._version_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
