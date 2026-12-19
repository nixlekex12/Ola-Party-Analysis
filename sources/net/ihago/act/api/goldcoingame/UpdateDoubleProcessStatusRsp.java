package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class UpdateDoubleProcessStatusRsp extends AndroidMessage<UpdateDoubleProcessStatusRsp, Builder> {
    public static final ProtoAdapter<UpdateDoubleProcessStatusRsp> ADAPTER = null;
    public static final Parcelable.Creator<UpdateDoubleProcessStatusRsp> CREATOR = null;
    public static final UpdateCode DEFAULT_OP_CODE = null;
    public static final String DEFAULT_OP_MSG = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _op_code_value;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseRsp#ADAPTER", tag = 1)
    public final BaseRsp base;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.DoubleProssStatus#ADAPTER", tag = 4)
    public final DoubleProssStatus current_status;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.UpdateCode#ADAPTER", tag = 2)
    public final UpdateCode op_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String op_msg;

    public static final class Builder extends Message.Builder<UpdateDoubleProcessStatusRsp, Builder> {
        private int _op_code_value;
        public BaseRsp base;
        public DoubleProssStatus current_status;
        public UpdateCode op_code;
        public String op_msg;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._op_code_value = r1;
            return r1;
        }

        public Builder base(BaseRsp r1) {
            this.base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UpdateDoubleProcessStatusRsp build() {
            return new UpdateDoubleProcessStatusRsp(this.base, this.op_code, this._op_code_value, this.op_msg, this.current_status, super.buildUnknownFields());
        }

        public Builder current_status(DoubleProssStatus r1) {
            this.current_status = r1;
            return this;
        }

        public Builder op_code(UpdateCode r2) {
            this.op_code = r2;
            if (r2 == UpdateCode.UNRECOGNIZED) goto L5;
            this._op_code_value = r2.getValue();
        L5:
            return this;
        }

        public Builder op_msg(String r1) {
            this.op_msg = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UpdateDoubleProcessStatusRsp> r0 = ProtoAdapter.newMessageAdapter(UpdateDoubleProcessStatusRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OP_CODE = UpdateCode.kUpdateOk;
    }

    public UpdateDoubleProcessStatusRsp(BaseRsp r8, UpdateCode r9, int r10, String r11, DoubleProssStatus r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public UpdateDoubleProcessStatusRsp(BaseRsp r2, UpdateCode r3, int r4, String r5, DoubleProssStatus r6, ByteString r7) {
        super(ADAPTER, r7);
        DEFAULT_OP_CODE.getValue();
        this.base = r2;
        this.op_code = r3;
        this._op_code_value = r4;
        this.op_msg = r5;
        this.current_status = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UpdateDoubleProcessStatusRsp) == true) goto L8;
        return false;
    L8:
        UpdateDoubleProcessStatusRsp r6 = (UpdateDoubleProcessStatusRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L21;
        if (Internal.equals(this.op_code, r6.op_code) == false) goto L21;
        if (Internal.equals(Integer.valueOf(this._op_code_value), Integer.valueOf(r6._op_code_value)) == false) goto L21;
        if (Internal.equals(this.op_msg, r6.op_msg) == false) goto L21;
        if (Internal.equals(this.current_status, r6.current_status) == false) goto L21;
        return true;
    }

    public final int getOp_codeValue() {
        return this._op_code_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        BaseRsp r2 = this.base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        UpdateCode r6 = this.op_code;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._op_code_value) * 37;
        String r9 = this.op_msg;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        DoubleProssStatus r12 = this.current_status;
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
        r0.base = this.base;
        r0.op_code = this.op_code;
        Builder.access$002(r0, this._op_code_value);
        r0.op_msg = this.op_msg;
        r0.current_status = this.current_status;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
