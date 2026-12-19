package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.huawei.hms.api.ConnectionResult;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class DoubleProssStatus extends AndroidMessage<DoubleProssStatus, Builder> {
    public static final ProtoAdapter<DoubleProssStatus> ADAPTER = null;
    public static final Parcelable.Creator<DoubleProssStatus> CREATOR = null;
    public static final NotifyCode DEFAULT_CODE = null;
    public static final String DEFAULT_CODE_MSG = "";
    public static final String DEFAULT_GAME_ID = "";
    public static final GoldCoinGradeType DEFAULT_GRADE_TYPE = null;
    public static final Boolean DEFAULT_IS_LAST_DOUBLE = null;
    public static final Long DEFAULT_LAST_PLAYER = null;
    public static final Long DEFAULT_NEXT_PLAYER = null;
    public static final DoubleProcessState DEFAULT_NEXT_STATE = null;
    public static final ProcessOverCode DEFAULT_OVER_CODE = null;
    public static final Integer DEFAULT_ROUND = null;
    public static final Long DEFAULT_SEQUENCE = null;
    public static final Integer DEFAULT_STEP = null;
    public static final GameType DEFAULT_TYPE = null;
    public static final GoldCoinDoubleVersion DEFAULT_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _code_value;
    private int _grade_type_value;
    private int _next_state_value;
    private int _over_code_value;
    private int _type_value;
    private int _version_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 18)
    public final Map<Long, Long> accounts;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.NotifyCode#ADAPTER", tag = 1)
    public final NotifyCode code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String code_msg;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.DoubleProcessCoinInfo#ADAPTER", tag = 15)
    public final DoubleProcessCoinInfo coin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String game_id;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.GoldCoinGradeType#ADAPTER", tag = 21)
    public final GoldCoinGradeType grade_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 14)
    public final Boolean is_last_double;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long last_player;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 17)
    public final Long next_player;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.DoubleProcessState#ADAPTER", tag = 16)
    public final DoubleProcessState next_state;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.ProcessOverCode#ADAPTER", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final ProcessOverCode over_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer round;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long sequence;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer step;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.GameType#ADAPTER", tag = 10)
    public final GameType type;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.GoldCoinDoubleVersion#ADAPTER", tag = 20)
    public final GoldCoinDoubleVersion version;

    public static final class Builder extends Message.Builder<DoubleProssStatus, Builder> {
        private int _code_value;
        private int _grade_type_value;
        private int _next_state_value;
        private int _over_code_value;
        private int _type_value;
        private int _version_value;
        public Map<Long, Long> accounts;
        public NotifyCode code;
        public String code_msg;
        public DoubleProcessCoinInfo coin;
        public String game_id;
        public GoldCoinGradeType grade_type;
        public boolean is_last_double;
        public long last_player;
        public long next_player;
        public DoubleProcessState next_state;
        public ProcessOverCode over_code;
        public int round;
        public long sequence;
        public int step;
        public GameType type;
        public GoldCoinDoubleVersion version;

        public Builder() {
            this.accounts = Internal.newMutableMap();
        }

        static /* synthetic */ int access$000(Builder r0) {
            return r0._code_value;
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._code_value = r1;
            return r1;
        }

        static /* synthetic */ int access$100(Builder r0) {
            return r0._type_value;
        }

        static /* synthetic */ int access$102(Builder r0, int r1) {
            r0._type_value = r1;
            return r1;
        }

        static /* synthetic */ int access$200(Builder r0) {
            return r0._next_state_value;
        }

        static /* synthetic */ int access$202(Builder r0, int r1) {
            r0._next_state_value = r1;
            return r1;
        }

        static /* synthetic */ int access$300(Builder r0) {
            return r0._over_code_value;
        }

        static /* synthetic */ int access$302(Builder r0, int r1) {
            r0._over_code_value = r1;
            return r1;
        }

        static /* synthetic */ int access$400(Builder r0) {
            return r0._version_value;
        }

        static /* synthetic */ int access$402(Builder r0, int r1) {
            r0._version_value = r1;
            return r1;
        }

        static /* synthetic */ int access$500(Builder r0) {
            return r0._grade_type_value;
        }

        static /* synthetic */ int access$502(Builder r0, int r1) {
            r0._grade_type_value = r1;
            return r1;
        }

        public Builder accounts(Map<Long, Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.accounts = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public DoubleProssStatus build() {
            return new DoubleProssStatus(this, super.buildUnknownFields());
        }

        public Builder code(NotifyCode r2) {
            this.code = r2;
            if (r2 == NotifyCode.UNRECOGNIZED) goto L5;
            this._code_value = r2.getValue();
        L5:
            return this;
        }

        public Builder code_msg(String r1) {
            this.code_msg = r1;
            return this;
        }

        public Builder coin(DoubleProcessCoinInfo r1) {
            this.coin = r1;
            return this;
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder grade_type(GoldCoinGradeType r2) {
            this.grade_type = r2;
            if (r2 == GoldCoinGradeType.UNRECOGNIZED) goto L5;
            this._grade_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder is_last_double(Boolean r1) {
            this.is_last_double = r1.booleanValue();
            return this;
        }

        public Builder last_player(Long r3) {
            this.last_player = r3.longValue();
            return this;
        }

        public Builder next_player(Long r3) {
            this.next_player = r3.longValue();
            return this;
        }

        public Builder next_state(DoubleProcessState r2) {
            this.next_state = r2;
            if (r2 == DoubleProcessState.UNRECOGNIZED) goto L5;
            this._next_state_value = r2.getValue();
        L5:
            return this;
        }

        public Builder over_code(ProcessOverCode r2) {
            this.over_code = r2;
            if (r2 == ProcessOverCode.UNRECOGNIZED) goto L5;
            this._over_code_value = r2.getValue();
        L5:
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
        ProtoAdapter<DoubleProssStatus> r0 = ProtoAdapter.newMessageAdapter(DoubleProssStatus.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CODE = NotifyCode.kNotifyCodeOk;
        DEFAULT_SEQUENCE = 0L;
        DEFAULT_TYPE = GameType.kNoneType;
        DEFAULT_ROUND = 0;
        DEFAULT_STEP = 0;
        DEFAULT_LAST_PLAYER = 0L;
        DEFAULT_IS_LAST_DOUBLE = Boolean.FALSE;
        DEFAULT_NEXT_STATE = DoubleProcessState.kNoneState;
        DEFAULT_NEXT_PLAYER = 0L;
        DEFAULT_OVER_CODE = ProcessOverCode.kOverNormal;
        DEFAULT_VERSION = GoldCoinDoubleVersion.kOrigin;
        DEFAULT_GRADE_TYPE = GoldCoinGradeType.GOLD_COIN_GRADE_NONE;
    }

    public DoubleProssStatus(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this._code_value = DEFAULT_CODE.getValue();
        this._type_value = DEFAULT_TYPE.getValue();
        this._next_state_value = DEFAULT_NEXT_STATE.getValue();
        this._over_code_value = DEFAULT_OVER_CODE.getValue();
        this._version_value = DEFAULT_VERSION.getValue();
        this._grade_type_value = DEFAULT_GRADE_TYPE.getValue();
        this.code = r3.code;
        this._code_value = Builder.access$000(r3);
        this.code_msg = r3.code_msg;
        this.sequence = Long.valueOf(r3.sequence);
        this.game_id = r3.game_id;
        this.type = r3.type;
        this._type_value = Builder.access$100(r3);
        this.round = Integer.valueOf(r3.round);
        this.step = Integer.valueOf(r3.step);
        this.last_player = Long.valueOf(r3.last_player);
        this.is_last_double = Boolean.valueOf(r3.is_last_double);
        this.coin = r3.coin;
        this.next_state = r3.next_state;
        this._next_state_value = Builder.access$200(r3);
        this.next_player = Long.valueOf(r3.next_player);
        this.accounts = Internal.immutableCopyOf("accounts", r3.accounts);
        this.over_code = r3.over_code;
        this._over_code_value = Builder.access$300(r3);
        this.version = r3.version;
        this._version_value = Builder.access$400(r3);
        this.grade_type = r3.grade_type;
        this._grade_type_value = Builder.access$500(r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof DoubleProssStatus) == true) goto L8;
        return false;
    L8:
        DoubleProssStatus r6 = (DoubleProssStatus) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L55:
        return false;
    L11:
        if (Internal.equals(this.code, r6.code) == false) goto L55;
        if (Internal.equals(Integer.valueOf(this._code_value), Integer.valueOf(r6._code_value)) == false) goto L55;
        if (Internal.equals(this.code_msg, r6.code_msg) == false) goto L55;
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L55;
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L55;
        if (Internal.equals(this.type, r6.type) == false) goto L55;
        if (Internal.equals(Integer.valueOf(this._type_value), Integer.valueOf(r6._type_value)) == false) goto L55;
        if (Internal.equals(this.round, r6.round) == false) goto L55;
        if (Internal.equals(this.step, r6.step) == false) goto L55;
        if (Internal.equals(this.last_player, r6.last_player) == false) goto L55;
        if (Internal.equals(this.is_last_double, r6.is_last_double) == false) goto L55;
        if (Internal.equals(this.coin, r6.coin) == false) goto L55;
        if (Internal.equals(this.next_state, r6.next_state) == false) goto L55;
        if (Internal.equals(Integer.valueOf(this._next_state_value), Integer.valueOf(r6._next_state_value)) == false) goto L55;
        if (Internal.equals(this.next_player, r6.next_player) == false) goto L55;
        if (this.accounts.equals(r6.accounts) == false) goto L55;
        if (Internal.equals(this.over_code, r6.over_code) == false) goto L55;
        if (Internal.equals(Integer.valueOf(this._over_code_value), Integer.valueOf(r6._over_code_value)) == false) goto L55;
        if (Internal.equals(this.version, r6.version) == false) goto L55;
        if (Internal.equals(Integer.valueOf(this._version_value), Integer.valueOf(r6._version_value)) == false) goto L55;
        if (Internal.equals(this.grade_type, r6.grade_type) == false) goto L55;
        if (Internal.equals(Integer.valueOf(this._grade_type_value), Integer.valueOf(r6._grade_type_value)) == false) goto L55;
        return true;
    }

    public final int getCodeValue() {
        return this._code_value;
    }

    public final int getGrade_typeValue() {
        return this._grade_type_value;
    }

    public final int getNext_stateValue() {
        return this._next_state_value;
    }

    public final int getOver_codeValue() {
        return this._over_code_value;
    }

    public final int getTypeValue() {
        return this._type_value;
    }

    public final int getVersionValue() {
        return this._version_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L65;
        int r1 = unknownFields().hashCode() * 37;
        NotifyCode r2 = this.code;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._code_value) * 37;
        String r6 = this.code_msg;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.sequence;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.game_id;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        GameType r15 = this.type;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this._type_value) * 37;
        Integer r18 = this.round;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.step;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.last_player;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Boolean r27 = this.is_last_double;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        DoubleProcessCoinInfo r30 = this.coin;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        DoubleProcessState r33 = this.next_state;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (((r32 + r34) * 37) + this._next_state_value) * 37;
        Long r36 = this.next_player;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (((r35 + r37) * 37) + this.accounts.hashCode()) * 37;
        ProcessOverCode r39 = this.over_code;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (((r38 + r40) * 37) + this._over_code_value) * 37;
        GoldCoinDoubleVersion r42 = this.version;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (((r41 + r43) * 37) + this._version_value) * 37;
        GoldCoinGradeType r45 = this.grade_type;
        if (r45 == null) goto L63;
        r3 = r45.hashCode();
    L63:
        int r46 = ((r44 + r3) * 37) + this._grade_type_value;
        this.hashCode = r46;
        return r46;
    L59:
        r43 = 0;
        goto L60
    L55:
        r40 = 0;
        goto L56
    L51:
        r37 = 0;
        goto L52
    L47:
        r34 = 0;
        goto L48
    L43:
        r31 = 0;
        goto L44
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
    L65:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.code = this.code;
        Builder.access$002(r0, this._code_value);
        r0.code_msg = this.code_msg;
        r0.sequence = this.sequence.longValue();
        r0.game_id = this.game_id;
        r0.type = this.type;
        Builder.access$102(r0, this._type_value);
        r0.round = this.round.intValue();
        r0.step = this.step.intValue();
        r0.last_player = this.last_player.longValue();
        r0.is_last_double = this.is_last_double.booleanValue();
        r0.coin = this.coin;
        r0.next_state = this.next_state;
        Builder.access$202(r0, this._next_state_value);
        r0.next_player = this.next_player.longValue();
        r0.accounts = Internal.copyOf(this.accounts);
        r0.over_code = this.over_code;
        Builder.access$302(r0, this._over_code_value);
        r0.version = this.version;
        Builder.access$402(r0, this._version_value);
        r0.grade_type = this.grade_type;
        Builder.access$502(r0, this._grade_type_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
