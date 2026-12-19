package net.ihago.base.api.subaccount;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetMySubAccountInfoResp extends AndroidMessage<GetMySubAccountInfoResp, Builder> {
    public static final ProtoAdapter<GetMySubAccountInfoResp> ADAPTER = null;
    public static final Parcelable.Creator<GetMySubAccountInfoResp> CREATOR = null;
    public static final PopWindowMode DEFAULT_POP_MODE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _pop_mode_value;

    @WireField(adapter = "net.ihago.base.api.subaccount.SubAccountInfo#ADAPTER", tag = 11)
    public final SubAccountInfo info;

    @WireField(adapter = "net.ihago.base.api.subaccount.SubMember#ADAPTER", tag = 10)
    public final SubMember member;

    @WireField(adapter = "net.ihago.base.api.subaccount.PopWindowMode#ADAPTER", tag = 12)
    public final PopWindowMode pop_mode;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetMySubAccountInfoResp, Builder> {
        private int _pop_mode_value;
        public SubAccountInfo info;
        public SubMember member;
        public PopWindowMode pop_mode;
        public Result result;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._pop_mode_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMySubAccountInfoResp build() {
            return new GetMySubAccountInfoResp(this.result, this.member, this.info, this.pop_mode, this._pop_mode_value, super.buildUnknownFields());
        }

        public Builder info(SubAccountInfo r1) {
            this.info = r1;
            return this;
        }

        public Builder member(SubMember r1) {
            this.member = r1;
            return this;
        }

        public Builder pop_mode(PopWindowMode r2) {
            this.pop_mode = r2;
            if (r2 == PopWindowMode.UNRECOGNIZED) goto L5;
            this._pop_mode_value = r2.getValue();
        L5:
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetMySubAccountInfoResp> r0 = ProtoAdapter.newMessageAdapter(GetMySubAccountInfoResp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_POP_MODE = PopWindowMode.NOTHING;
    }

    public GetMySubAccountInfoResp(Result r8, SubMember r9, SubAccountInfo r10, PopWindowMode r11, int r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetMySubAccountInfoResp(Result r2, SubMember r3, SubAccountInfo r4, PopWindowMode r5, int r6, ByteString r7) {
        super(ADAPTER, r7);
        DEFAULT_POP_MODE.getValue();
        this.result = r2;
        this.member = r3;
        this.info = r4;
        this.pop_mode = r5;
        this._pop_mode_value = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMySubAccountInfoResp) == true) goto L8;
        return false;
    L8:
        GetMySubAccountInfoResp r6 = (GetMySubAccountInfoResp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.member, r6.member) == false) goto L21;
        if (Internal.equals(this.info, r6.info) == false) goto L21;
        if (Internal.equals(this.pop_mode, r6.pop_mode) == false) goto L21;
        if (Internal.equals(Integer.valueOf(this._pop_mode_value), Integer.valueOf(r6._pop_mode_value)) == false) goto L21;
        return true;
    }

    public final int getPop_modeValue() {
        return this._pop_mode_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        SubMember r6 = this.member;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        SubAccountInfo r9 = this.info;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        PopWindowMode r12 = this.pop_mode;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = ((r11 + r3) * 37) + this._pop_mode_value;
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
        r0.result = this.result;
        r0.member = this.member;
        r0.info = this.info;
        r0.pop_mode = this.pop_mode;
        Builder.access$002(r0, this._pop_mode_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
