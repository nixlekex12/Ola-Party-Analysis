package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class UserRechargeResult extends AndroidMessage<UserRechargeResult, Builder> {
    public static final ProtoAdapter<UserRechargeResult> ADAPTER = null;
    public static final Parcelable.Creator<UserRechargeResult> CREATOR = null;
    public static final RetCode DEFAULT_CODE = null;
    public static final Integer DEFAULT_DENOMINATION = null;
    public static final Long DEFAULT_EXCHANGE_ID = null;
    public static final Integer DEFAULT_ITEM_ID = null;
    public static final String DEFAULT_MSG = "";
    public static final Boolean DEFAULT_RECHARGE_OK = null;
    public static final String DEFAULT_RECHARGE_TIME = "";
    public static final Boolean DEFAULT_RESET_BIND = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _code_value;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.RetCode#ADAPTER", tag = 8)
    public final RetCode code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer denomination;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long exchange_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer item_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean recharge_ok;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String recharge_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean reset_bind;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<UserRechargeResult, Builder> {
        private int _code_value;
        public RetCode code;
        public int denomination;
        public long exchange_id;
        public int item_id;
        public String msg;
        public boolean recharge_ok;
        public String recharge_time;
        public boolean reset_bind;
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
        public UserRechargeResult build() {
            return new UserRechargeResult(Long.valueOf(this.uid), Long.valueOf(this.exchange_id), Boolean.valueOf(this.recharge_ok), Boolean.valueOf(this.reset_bind), Integer.valueOf(this.item_id), Integer.valueOf(this.denomination), this.recharge_time, this.code, this._code_value, this.msg, super.buildUnknownFields());
        }

        public Builder code(RetCode r2) {
            this.code = r2;
            if (r2 == RetCode.UNRECOGNIZED) goto L5;
            this._code_value = r2.getValue();
        L5:
            return this;
        }

        public Builder denomination(Integer r1) {
            this.denomination = r1.intValue();
            return this;
        }

        public Builder exchange_id(Long r3) {
            this.exchange_id = r3.longValue();
            return this;
        }

        public Builder item_id(Integer r1) {
            this.item_id = r1.intValue();
            return this;
        }

        public Builder msg(String r1) {
            this.msg = r1;
            return this;
        }

        public Builder recharge_ok(Boolean r1) {
            this.recharge_ok = r1.booleanValue();
            return this;
        }

        public Builder recharge_time(String r1) {
            this.recharge_time = r1;
            return this;
        }

        public Builder reset_bind(Boolean r1) {
            this.reset_bind = r1.booleanValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<UserRechargeResult> r0 = ProtoAdapter.newMessageAdapter(UserRechargeResult.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_EXCHANGE_ID = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_RECHARGE_OK = r1;
        DEFAULT_RESET_BIND = r1;
        DEFAULT_ITEM_ID = 0;
        DEFAULT_DENOMINATION = 0;
        DEFAULT_CODE = RetCode.kRetCodeOk;
    }

    public UserRechargeResult(Long r13, Long r14, Boolean r15, Boolean r16, Integer r17, Integer r18, String r19, RetCode r20, int r21, String r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, ByteString.EMPTY);
    }

    public UserRechargeResult(Long r2, Long r3, Boolean r4, Boolean r5, Integer r6, Integer r7, String r8, RetCode r9, int r10, String r11, ByteString r12) {
        super(ADAPTER, r12);
        DEFAULT_CODE.getValue();
        this.uid = r2;
        this.exchange_id = r3;
        this.recharge_ok = r4;
        this.reset_bind = r5;
        this.item_id = r6;
        this.denomination = r7;
        this.recharge_time = r8;
        this.code = r9;
        this._code_value = r10;
        this.msg = r11;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UserRechargeResult) == true) goto L8;
        return false;
    L8:
        UserRechargeResult r6 = (UserRechargeResult) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L31:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L31;
        if (Internal.equals(this.exchange_id, r6.exchange_id) == false) goto L31;
        if (Internal.equals(this.recharge_ok, r6.recharge_ok) == false) goto L31;
        if (Internal.equals(this.reset_bind, r6.reset_bind) == false) goto L31;
        if (Internal.equals(this.item_id, r6.item_id) == false) goto L31;
        if (Internal.equals(this.denomination, r6.denomination) == false) goto L31;
        if (Internal.equals(this.recharge_time, r6.recharge_time) == false) goto L31;
        if (Internal.equals(this.code, r6.code) == false) goto L31;
        if (Internal.equals(Integer.valueOf(this._code_value), Integer.valueOf(r6._code_value)) == false) goto L31;
        if (Internal.equals(this.msg, r6.msg) == false) goto L31;
        return true;
    }

    public final int getCodeValue() {
        return this._code_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.exchange_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.recharge_ok;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.reset_bind;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.item_id;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.denomination;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.recharge_time;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        RetCode r24 = this.code;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (((r23 + r25) * 37) + this._code_value) * 37;
        String r27 = this.msg;
        if (r27 == null) goto L39;
        r3 = r27.hashCode();
    L39:
        int r28 = r26 + r3;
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
        r0.uid = this.uid.longValue();
        r0.exchange_id = this.exchange_id.longValue();
        r0.recharge_ok = this.recharge_ok.booleanValue();
        r0.reset_bind = this.reset_bind.booleanValue();
        r0.item_id = this.item_id.intValue();
        r0.denomination = this.denomination.intValue();
        r0.recharge_time = this.recharge_time;
        r0.code = this.code;
        Builder.access$002(r0, this._code_value);
        r0.msg = this.msg;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
