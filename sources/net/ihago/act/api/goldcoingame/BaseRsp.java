package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class BaseRsp extends AndroidMessage<BaseRsp, Builder> {
    public static final ProtoAdapter<BaseRsp> ADAPTER = null;
    public static final Parcelable.Creator<BaseRsp> CREATOR = null;
    public static final RetCode DEFAULT_CODE = null;
    public static final String DEFAULT_MSG = "";
    public static final Long DEFAULT_SEQUENCE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _code_value;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.RetCode#ADAPTER", tag = 2)
    public final RetCode code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long sequence;

    public static final class Builder extends Message.Builder<BaseRsp, Builder> {
        private int _code_value;
        public RetCode code;
        public String msg;
        public long sequence;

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
        public BaseRsp build() {
            return new BaseRsp(Long.valueOf(this.sequence), this.code, this._code_value, this.msg, super.buildUnknownFields());
        }

        public Builder code(RetCode r2) {
            this.code = r2;
            if (r2 == RetCode.UNRECOGNIZED) goto L5;
            this._code_value = r2.getValue();
        L5:
            return this;
        }

        public Builder msg(String r1) {
            this.msg = r1;
            return this;
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<BaseRsp> r0 = ProtoAdapter.newMessageAdapter(BaseRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
        DEFAULT_CODE = RetCode.kRetCodeOk;
    }

    public BaseRsp(Long r7, RetCode r8, int r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public BaseRsp(Long r2, RetCode r3, int r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        DEFAULT_CODE.getValue();
        this.sequence = r2;
        this.code = r3;
        this._code_value = r4;
        this.msg = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BaseRsp) == true) goto L8;
        return false;
    L8:
        BaseRsp r6 = (BaseRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L19;
        if (Internal.equals(this.code, r6.code) == false) goto L19;
        if (Internal.equals(Integer.valueOf(this._code_value), Integer.valueOf(r6._code_value)) == false) goto L19;
        if (Internal.equals(this.msg, r6.msg) == false) goto L19;
        return true;
    }

    public final int getCodeValue() {
        return this._code_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.sequence;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        RetCode r6 = this.code;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._code_value) * 37;
        String r9 = this.msg;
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
        r0.sequence = this.sequence.longValue();
        r0.code = this.code;
        Builder.access$002(r0, this._code_value);
        r0.msg = this.msg;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
