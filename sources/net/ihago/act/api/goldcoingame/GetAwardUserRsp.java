package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetAwardUserRsp extends AndroidMessage<GetAwardUserRsp, Builder> {
    public static final ProtoAdapter<GetAwardUserRsp> ADAPTER = null;
    public static final Parcelable.Creator<GetAwardUserRsp> CREATOR = null;
    public static final Boolean DEFAULT_IS_EDIT = null;
    public static final String DEFAULT_NAME = "";
    public static final String DEFAULT_OPERATOR = "";
    public static final String DEFAULT_PAY_TM = "";
    public static final String DEFAULT_PHONE_NUMBER = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseRsp#ADAPTER", tag = 1)
    public final BaseRsp base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 20)
    public final Boolean is_edit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 21)
    public final String operator;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String pay_tm;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String phone_number;

    public static final class Builder extends Message.Builder<GetAwardUserRsp, Builder> {
        public BaseRsp base;
        public boolean is_edit;
        public String name;
        public String operator;
        public String pay_tm;
        public String phone_number;

        public Builder() {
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
        public GetAwardUserRsp build() {
            return new GetAwardUserRsp(this.base, this.name, this.phone_number, this.pay_tm, Boolean.valueOf(this.is_edit), this.operator, super.buildUnknownFields());
        }

        public Builder is_edit(Boolean r1) {
            this.is_edit = r1.booleanValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder operator(String r1) {
            this.operator = r1;
            return this;
        }

        public Builder pay_tm(String r1) {
            this.pay_tm = r1;
            return this;
        }

        public Builder phone_number(String r1) {
            this.phone_number = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetAwardUserRsp> r0 = ProtoAdapter.newMessageAdapter(GetAwardUserRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_EDIT = Boolean.FALSE;
    }

    public GetAwardUserRsp(BaseRsp r9, String r10, String r11, String r12, Boolean r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetAwardUserRsp(BaseRsp r2, String r3, String r4, String r5, Boolean r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.base = r2;
        this.name = r3;
        this.phone_number = r4;
        this.pay_tm = r5;
        this.is_edit = r6;
        this.operator = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetAwardUserRsp) == true) goto L8;
        return false;
    L8:
        GetAwardUserRsp r6 = (GetAwardUserRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L23;
        if (Internal.equals(this.name, r6.name) == false) goto L23;
        if (Internal.equals(this.phone_number, r6.phone_number) == false) goto L23;
        if (Internal.equals(this.pay_tm, r6.pay_tm) == false) goto L23;
        if (Internal.equals(this.is_edit, r6.is_edit) == false) goto L23;
        if (Internal.equals(this.operator, r6.operator) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        BaseRsp r2 = this.base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.phone_number;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.pay_tm;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.is_edit;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.operator;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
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
    L29:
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
        r0.name = this.name;
        r0.phone_number = this.phone_number;
        r0.pay_tm = this.pay_tm;
        r0.is_edit = this.is_edit.booleanValue();
        r0.operator = this.operator;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
