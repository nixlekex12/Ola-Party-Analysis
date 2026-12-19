package net.ihago.money.api.couples;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BeCouple extends AndroidMessage<BeCouple, Builder> {
    public static final ProtoAdapter<BeCouple> ADAPTER = null;
    public static final Parcelable.Creator<BeCouple> CREATOR = null;
    public static final ECpType DEFAULT_CP_TYPE = null;
    public static final String DEFAULT_JUMP_URL = "";
    public static final String DEFAULT_MSG = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _cp_type_value;

    @WireField(adapter = "net.ihago.money.api.couples.ECpType#ADAPTER", tag = 3)
    public final ECpType cp_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String msg;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 2)
    public final UserInfo receiver;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 1)
    public final UserInfo sender;

    public static final class Builder extends Message.Builder<BeCouple, Builder> {
        private int _cp_type_value;
        public ECpType cp_type;
        public String jump_url;
        public String msg;
        public UserInfo receiver;
        public UserInfo sender;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._cp_type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BeCouple build() {
            return new BeCouple(this.sender, this.receiver, this.cp_type, this._cp_type_value, this.jump_url, this.msg, super.buildUnknownFields());
        }

        public Builder cp_type(ECpType r2) {
            this.cp_type = r2;
            if (r2 == ECpType.UNRECOGNIZED) goto L5;
            this._cp_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder msg(String r1) {
            this.msg = r1;
            return this;
        }

        public Builder receiver(UserInfo r1) {
            this.receiver = r1;
            return this;
        }

        public Builder sender(UserInfo r1) {
            this.sender = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BeCouple> r0 = ProtoAdapter.newMessageAdapter(BeCouple.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CP_TYPE = ECpType.CP_TYPE_NONE;
    }

    public BeCouple(UserInfo r9, UserInfo r10, ECpType r11, int r12, String r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public BeCouple(UserInfo r2, UserInfo r3, ECpType r4, int r5, String r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        DEFAULT_CP_TYPE.getValue();
        this.sender = r2;
        this.receiver = r3;
        this.cp_type = r4;
        this._cp_type_value = r5;
        this.jump_url = r6;
        this.msg = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BeCouple) == true) goto L8;
        return false;
    L8:
        BeCouple r6 = (BeCouple) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.sender, r6.sender) == false) goto L23;
        if (Internal.equals(this.receiver, r6.receiver) == false) goto L23;
        if (Internal.equals(this.cp_type, r6.cp_type) == false) goto L23;
        if (Internal.equals(Integer.valueOf(this._cp_type_value), Integer.valueOf(r6._cp_type_value)) == false) goto L23;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L23;
        if (Internal.equals(this.msg, r6.msg) == false) goto L23;
        return true;
    }

    public final int getCp_typeValue() {
        return this._cp_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        UserInfo r2 = this.sender;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        UserInfo r6 = this.receiver;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        ECpType r9 = this.cp_type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this._cp_type_value) * 37;
        String r12 = this.jump_url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.msg;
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
        r0.sender = this.sender;
        r0.receiver = this.receiver;
        r0.cp_type = this.cp_type;
        Builder.access$002(r0, this._cp_type_value);
        r0.jump_url = this.jump_url;
        r0.msg = this.msg;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
