package net.ihago.money.api.broadcast;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BroadJump extends AndroidMessage<BroadJump, Builder> {
    public static final ProtoAdapter<BroadJump> ADAPTER = null;
    public static final Parcelable.Creator<BroadJump> CREATOR = null;
    public static final String DEFAULT_JUMP_DATA = "";
    public static final JumpType DEFAULT_JUMP_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _jump_type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String jump_data;

    @WireField(adapter = "net.ihago.money.api.broadcast.JumpType#ADAPTER", tag = 1)
    public final JumpType jump_type;

    public static final class Builder extends Message.Builder<BroadJump, Builder> {
        private int _jump_type_value;
        public String jump_data;
        public JumpType jump_type;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._jump_type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BroadJump build() {
            return new BroadJump(this.jump_type, this._jump_type_value, this.jump_data, super.buildUnknownFields());
        }

        public Builder jump_data(String r1) {
            this.jump_data = r1;
            return this;
        }

        public Builder jump_type(JumpType r2) {
            this.jump_type = r2;
            if (r2 == JumpType.UNRECOGNIZED) goto L5;
            this._jump_type_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<BroadJump> r0 = ProtoAdapter.newMessageAdapter(BroadJump.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_JUMP_TYPE = JumpType.None;
    }

    public BroadJump(JumpType r2, int r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public BroadJump(JumpType r2, int r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        DEFAULT_JUMP_TYPE.getValue();
        this.jump_type = r2;
        this._jump_type_value = r3;
        this.jump_data = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BroadJump) == true) goto L8;
        return false;
    L8:
        BroadJump r6 = (BroadJump) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.jump_type, r6.jump_type) == false) goto L17;
        if (Internal.equals(Integer.valueOf(this._jump_type_value), Integer.valueOf(r6._jump_type_value)) == false) goto L17;
        if (Internal.equals(this.jump_data, r6.jump_data) == false) goto L17;
        return true;
    }

    public final int getJump_typeValue() {
        return this._jump_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        JumpType r2 = this.jump_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._jump_type_value) * 37;
        String r6 = this.jump_data;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.jump_type = this.jump_type;
        Builder.access$002(r0, this._jump_type_value);
        r0.jump_data = this.jump_data;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
