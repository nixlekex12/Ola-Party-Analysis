package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class InfunMicWaveExtend extends AndroidMessage<InfunMicWaveExtend, Builder> {
    public static final ProtoAdapter<InfunMicWaveExtend> ADAPTER = null;
    public static final Parcelable.Creator<InfunMicWaveExtend> CREATOR = null;
    public static final ExpireType2D DEFAULT_EXPIRE_TYPE = null;
    public static final ScopeTypeInfun DEFAULT_SCOPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _expire_type_value;
    private int _scope_value;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.ExpireType2D#ADAPTER", tag = 1)
    public final ExpireType2D expire_type;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.ScopeTypeInfun#ADAPTER", tag = 3)
    public final ScopeTypeInfun scope;

    public static final class Builder extends Message.Builder<InfunMicWaveExtend, Builder> {
        private int _expire_type_value;
        private int _scope_value;
        public ExpireType2D expire_type;
        public ScopeTypeInfun scope;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._expire_type_value = r1;
            return r1;
        }

        static /* synthetic */ int access$102(Builder r0, int r1) {
            r0._scope_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public InfunMicWaveExtend build() {
            return new InfunMicWaveExtend(this.expire_type, this._expire_type_value, this.scope, this._scope_value, super.buildUnknownFields());
        }

        public Builder expire_type(ExpireType2D r2) {
            this.expire_type = r2;
            if (r2 == ExpireType2D.UNRECOGNIZED) goto L5;
            this._expire_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder scope(ScopeTypeInfun r2) {
            this.scope = r2;
            if (r2 == ScopeTypeInfun.UNRECOGNIZED) goto L5;
            this._scope_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<InfunMicWaveExtend> r0 = ProtoAdapter.newMessageAdapter(InfunMicWaveExtend.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_EXPIRE_TYPE = ExpireType2D.ExpireType2DNone;
        DEFAULT_SCOPE = ScopeTypeInfun.ScopeTypeInfunNone;
    }

    public InfunMicWaveExtend(ExpireType2D r7, int r8, ScopeTypeInfun r9, int r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public InfunMicWaveExtend(ExpireType2D r2, int r3, ScopeTypeInfun r4, int r5, ByteString r6) {
        super(ADAPTER, r6);
        this._expire_type_value = DEFAULT_EXPIRE_TYPE.getValue();
        DEFAULT_SCOPE.getValue();
        this.expire_type = r2;
        this._expire_type_value = r3;
        this.scope = r4;
        this._scope_value = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof InfunMicWaveExtend) == true) goto L8;
        return false;
    L8:
        InfunMicWaveExtend r6 = (InfunMicWaveExtend) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.expire_type, r6.expire_type) == false) goto L19;
        if (Internal.equals(Integer.valueOf(this._expire_type_value), Integer.valueOf(r6._expire_type_value)) == false) goto L19;
        if (Internal.equals(this.scope, r6.scope) == false) goto L19;
        if (Internal.equals(Integer.valueOf(this._scope_value), Integer.valueOf(r6._scope_value)) == false) goto L19;
        return true;
    }

    public final int getExpire_typeValue() {
        return this._expire_type_value;
    }

    public final int getScopeValue() {
        return this._scope_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        ExpireType2D r2 = this.expire_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._expire_type_value) * 37;
        ScopeTypeInfun r6 = this.scope;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this._scope_value;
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
        r0.expire_type = this.expire_type;
        Builder.access$002(r0, this._expire_type_value);
        r0.scope = this.scope;
        Builder.access$102(r0, this._scope_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
