package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class InfunChatBubbleExtend extends AndroidMessage<InfunChatBubbleExtend, Builder> {
    public static final ProtoAdapter<InfunChatBubbleExtend> ADAPTER = null;
    public static final Parcelable.Creator<InfunChatBubbleExtend> CREATOR = null;
    public static final ExpireType2D DEFAULT_EXPIRE_TYPE = null;
    public static final Long DEFAULT_HEIGHT = null;
    public static final ScopeTypeInfun DEFAULT_SCOPE = null;
    public static final Long DEFAULT_WIDTH = null;
    public static final Long DEFAULT_X = null;
    public static final Long DEFAULT_Y = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _expire_type_value;
    private int _scope_value;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.ExpireType2D#ADAPTER", tag = 1)
    public final ExpireType2D expire_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long height;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.ScopeTypeInfun#ADAPTER", tag = 10)
    public final ScopeTypeInfun scope;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long width;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long x;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long y;

    public static final class Builder extends Message.Builder<InfunChatBubbleExtend, Builder> {
        private int _expire_type_value;
        private int _scope_value;
        public ExpireType2D expire_type;
        public long height;
        public ScopeTypeInfun scope;
        public long width;
        public long x;
        public long y;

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
        public InfunChatBubbleExtend build() {
            return new InfunChatBubbleExtend(this.expire_type, this._expire_type_value, Long.valueOf(this.width), Long.valueOf(this.height), Long.valueOf(this.x), Long.valueOf(this.y), this.scope, this._scope_value, super.buildUnknownFields());
        }

        public Builder expire_type(ExpireType2D r2) {
            this.expire_type = r2;
            if (r2 == ExpireType2D.UNRECOGNIZED) goto L5;
            this._expire_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder height(Long r3) {
            this.height = r3.longValue();
            return this;
        }

        public Builder scope(ScopeTypeInfun r2) {
            this.scope = r2;
            if (r2 == ScopeTypeInfun.UNRECOGNIZED) goto L5;
            this._scope_value = r2.getValue();
        L5:
            return this;
        }

        public Builder width(Long r3) {
            this.width = r3.longValue();
            return this;
        }

        public Builder x(Long r3) {
            this.x = r3.longValue();
            return this;
        }

        public Builder y(Long r3) {
            this.y = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<InfunChatBubbleExtend> r0 = ProtoAdapter.newMessageAdapter(InfunChatBubbleExtend.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_EXPIRE_TYPE = ExpireType2D.ExpireType2DNone;
        DEFAULT_WIDTH = 0L;
        DEFAULT_HEIGHT = 0L;
        DEFAULT_X = 0L;
        DEFAULT_Y = 0L;
        DEFAULT_SCOPE = ScopeTypeInfun.ScopeTypeInfunNone;
    }

    public InfunChatBubbleExtend(ExpireType2D r11, int r12, Long r13, Long r14, Long r15, Long r16, ScopeTypeInfun r17, int r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public InfunChatBubbleExtend(ExpireType2D r2, int r3, Long r4, Long r5, Long r6, Long r7, ScopeTypeInfun r8, int r9, ByteString r10) {
        super(ADAPTER, r10);
        this._expire_type_value = DEFAULT_EXPIRE_TYPE.getValue();
        DEFAULT_SCOPE.getValue();
        this.expire_type = r2;
        this._expire_type_value = r3;
        this.width = r4;
        this.height = r5;
        this.x = r6;
        this.y = r7;
        this.scope = r8;
        this._scope_value = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof InfunChatBubbleExtend) == true) goto L8;
        return false;
    L8:
        InfunChatBubbleExtend r6 = (InfunChatBubbleExtend) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.expire_type, r6.expire_type) == false) goto L27;
        if (Internal.equals(Integer.valueOf(this._expire_type_value), Integer.valueOf(r6._expire_type_value)) == false) goto L27;
        if (Internal.equals(this.width, r6.width) == false) goto L27;
        if (Internal.equals(this.height, r6.height) == false) goto L27;
        if (Internal.equals(this.x, r6.x) == false) goto L27;
        if (Internal.equals(this.y, r6.y) == false) goto L27;
        if (Internal.equals(this.scope, r6.scope) == false) goto L27;
        if (Internal.equals(Integer.valueOf(this._scope_value), Integer.valueOf(r6._scope_value)) == false) goto L27;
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
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        ExpireType2D r2 = this.expire_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._expire_type_value) * 37;
        Long r6 = this.width;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.height;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.x;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.y;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        ScopeTypeInfun r18 = this.scope;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = ((r17 + r3) * 37) + this._scope_value;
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
        r0.expire_type = this.expire_type;
        Builder.access$002(r0, this._expire_type_value);
        r0.width = this.width.longValue();
        r0.height = this.height.longValue();
        r0.x = this.x.longValue();
        r0.y = this.y.longValue();
        r0.scope = this.scope;
        Builder.access$102(r0, this._scope_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
