package net.ihago.room.api.calculator;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ForceCloseCalculatorNotify extends AndroidMessage<ForceCloseCalculatorNotify, Builder> {
    public static final ProtoAdapter<ForceCloseCalculatorNotify> ADAPTER = null;
    public static final Parcelable.Creator<ForceCloseCalculatorNotify> CREATOR = null;
    public static final ForceCloseType DEFAULT_FORCE_TYPE = null;
    public static final String DEFAULT_REASON = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _force_type_value;

    @WireField(adapter = "net.ihago.room.api.calculator.NotifyExtend#ADAPTER", tag = 20)
    public final NotifyExtend ext;

    @WireField(adapter = "net.ihago.room.api.calculator.ForceCloseType#ADAPTER", tag = 3)
    public final ForceCloseType force_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String reason;

    public static final class Builder extends Message.Builder<ForceCloseCalculatorNotify, Builder> {
        private int _force_type_value;
        public NotifyExtend ext;
        public ForceCloseType force_type;
        public String reason;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._force_type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ForceCloseCalculatorNotify build() {
            return new ForceCloseCalculatorNotify(this.force_type, this._force_type_value, this.reason, this.ext, super.buildUnknownFields());
        }

        public Builder ext(NotifyExtend r1) {
            this.ext = r1;
            return this;
        }

        public Builder force_type(ForceCloseType r2) {
            this.force_type = r2;
            if (r2 == ForceCloseType.UNRECOGNIZED) goto L5;
            this._force_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder reason(String r1) {
            this.reason = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ForceCloseCalculatorNotify> r0 = ProtoAdapter.newMessageAdapter(ForceCloseCalculatorNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FORCE_TYPE = ForceCloseType.kSeatNoBody;
    }

    public ForceCloseCalculatorNotify(ForceCloseType r7, int r8, String r9, NotifyExtend r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public ForceCloseCalculatorNotify(ForceCloseType r2, int r3, String r4, NotifyExtend r5, ByteString r6) {
        super(ADAPTER, r6);
        DEFAULT_FORCE_TYPE.getValue();
        this.force_type = r2;
        this._force_type_value = r3;
        this.reason = r4;
        this.ext = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ForceCloseCalculatorNotify) == true) goto L8;
        return false;
    L8:
        ForceCloseCalculatorNotify r6 = (ForceCloseCalculatorNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.force_type, r6.force_type) == false) goto L19;
        if (Internal.equals(Integer.valueOf(this._force_type_value), Integer.valueOf(r6._force_type_value)) == false) goto L19;
        if (Internal.equals(this.reason, r6.reason) == false) goto L19;
        if (Internal.equals(this.ext, r6.ext) == false) goto L19;
        return true;
    }

    public final int getForce_typeValue() {
        return this._force_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        ForceCloseType r2 = this.force_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._force_type_value) * 37;
        String r6 = this.reason;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        NotifyExtend r9 = this.ext;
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
        r0.force_type = this.force_type;
        Builder.access$002(r0, this._force_type_value);
        r0.reason = this.reason;
        r0.ext = this.ext;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
