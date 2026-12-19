package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class InfunBigEmoji2DExtend extends AndroidMessage<InfunBigEmoji2DExtend, Builder> {
    public static final ProtoAdapter<InfunBigEmoji2DExtend> ADAPTER = null;
    public static final Parcelable.Creator<InfunBigEmoji2DExtend> CREATOR = null;
    public static final BigEmoji2DStatus DEFAULT_EMOJI_STATUS = null;
    public static final String DEFAULT_EXPAND = "";
    public static final String DEFAULT_NOTE = "";
    public static final String DEFAULT_OS_TYPE = "";
    public static final ScopeTypeInfun DEFAULT_SCOPE = null;
    public static final Long DEFAULT_TAB_ID = null;
    public static final Long DEFAULT_WEIGHT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _emoji_status_value;
    private int _scope_value;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.InfunBigEmoji2DMeta#ADAPTER", tag = 1)
    public final InfunBigEmoji2DMeta default_meta;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.BigEmoji2DStatus#ADAPTER", tag = 5)
    public final BigEmoji2DStatus emoji_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String expand;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String note;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String os_type;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.BigEmoji2DRandomVal#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<BigEmoji2DRandomVal> random_vals;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.ScopeTypeInfun#ADAPTER", tag = 20)
    public final ScopeTypeInfun scope;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long tab_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long weight;

    public static final class Builder extends Message.Builder<InfunBigEmoji2DExtend, Builder> {
        private int _emoji_status_value;
        private int _scope_value;
        public InfunBigEmoji2DMeta default_meta;
        public BigEmoji2DStatus emoji_status;
        public String expand;
        public String note;
        public String os_type;
        public List<BigEmoji2DRandomVal> random_vals;
        public ScopeTypeInfun scope;
        public long tab_id;
        public long weight;

        public Builder() {
            this.random_vals = Internal.newMutableList();
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._emoji_status_value = r1;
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
        public InfunBigEmoji2DExtend build() {
            return new InfunBigEmoji2DExtend(this.default_meta, Long.valueOf(this.weight), this.random_vals, this.os_type, this.emoji_status, this._emoji_status_value, Long.valueOf(this.tab_id), this.note, this.expand, this.scope, this._scope_value, super.buildUnknownFields());
        }

        public Builder default_meta(InfunBigEmoji2DMeta r1) {
            this.default_meta = r1;
            return this;
        }

        public Builder emoji_status(BigEmoji2DStatus r2) {
            this.emoji_status = r2;
            if (r2 == BigEmoji2DStatus.UNRECOGNIZED) goto L5;
            this._emoji_status_value = r2.getValue();
        L5:
            return this;
        }

        public Builder expand(String r1) {
            this.expand = r1;
            return this;
        }

        public Builder note(String r1) {
            this.note = r1;
            return this;
        }

        public Builder os_type(String r1) {
            this.os_type = r1;
            return this;
        }

        public Builder random_vals(List<BigEmoji2DRandomVal> r1) {
            Internal.checkElementsNotNull(r1);
            this.random_vals = r1;
            return this;
        }

        public Builder scope(ScopeTypeInfun r2) {
            this.scope = r2;
            if (r2 == ScopeTypeInfun.UNRECOGNIZED) goto L5;
            this._scope_value = r2.getValue();
        L5:
            return this;
        }

        public Builder tab_id(Long r3) {
            this.tab_id = r3.longValue();
            return this;
        }

        public Builder weight(Long r3) {
            this.weight = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<InfunBigEmoji2DExtend> r0 = ProtoAdapter.newMessageAdapter(InfunBigEmoji2DExtend.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_WEIGHT = 0L;
        DEFAULT_EMOJI_STATUS = BigEmoji2DStatus.BigEmoji2DStatusNone;
        DEFAULT_TAB_ID = 0L;
        DEFAULT_SCOPE = ScopeTypeInfun.ScopeTypeInfunNone;
    }

    public InfunBigEmoji2DExtend(InfunBigEmoji2DMeta r14, Long r15, List<BigEmoji2DRandomVal> r16, String r17, BigEmoji2DStatus r18, int r19, Long r20, String r21, String r22, ScopeTypeInfun r23, int r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public InfunBigEmoji2DExtend(InfunBigEmoji2DMeta r2, Long r3, List<BigEmoji2DRandomVal> r4, String r5, BigEmoji2DStatus r6, int r7, Long r8, String r9, String r10, ScopeTypeInfun r11, int r12, ByteString r13) {
        super(ADAPTER, r13);
        this._emoji_status_value = DEFAULT_EMOJI_STATUS.getValue();
        this._scope_value = DEFAULT_SCOPE.getValue();
        this.default_meta = r2;
        this.weight = r3;
        this.random_vals = Internal.immutableCopyOf("random_vals", r4);
        this.os_type = r5;
        this.emoji_status = r6;
        this._emoji_status_value = r7;
        this.tab_id = r8;
        this.note = r9;
        this.expand = r10;
        this.scope = r11;
        this._scope_value = r12;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof InfunBigEmoji2DExtend) == true) goto L8;
        return false;
    L8:
        InfunBigEmoji2DExtend r6 = (InfunBigEmoji2DExtend) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L33:
        return false;
    L11:
        if (Internal.equals(this.default_meta, r6.default_meta) == false) goto L33;
        if (Internal.equals(this.weight, r6.weight) == false) goto L33;
        if (this.random_vals.equals(r6.random_vals) == false) goto L33;
        if (Internal.equals(this.os_type, r6.os_type) == false) goto L33;
        if (Internal.equals(this.emoji_status, r6.emoji_status) == false) goto L33;
        if (Internal.equals(Integer.valueOf(this._emoji_status_value), Integer.valueOf(r6._emoji_status_value)) == false) goto L33;
        if (Internal.equals(this.tab_id, r6.tab_id) == false) goto L33;
        if (Internal.equals(this.note, r6.note) == false) goto L33;
        if (Internal.equals(this.expand, r6.expand) == false) goto L33;
        if (Internal.equals(this.scope, r6.scope) == false) goto L33;
        if (Internal.equals(Integer.valueOf(this._scope_value), Integer.valueOf(r6._scope_value)) == false) goto L33;
        return true;
    }

    public final int getEmoji_statusValue() {
        return this._emoji_status_value;
    }

    public final int getScopeValue() {
        return this._scope_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        InfunBigEmoji2DMeta r2 = this.default_meta;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.weight;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.random_vals.hashCode()) * 37;
        String r9 = this.os_type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        BigEmoji2DStatus r12 = this.emoji_status;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this._emoji_status_value) * 37;
        Long r15 = this.tab_id;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.note;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.expand;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        ScopeTypeInfun r24 = this.scope;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = ((r23 + r3) * 37) + this._scope_value;
        this.hashCode = r25;
        return r25;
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
    L37:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.default_meta = this.default_meta;
        r0.weight = this.weight.longValue();
        r0.random_vals = Internal.copyOf(this.random_vals);
        r0.os_type = this.os_type;
        r0.emoji_status = this.emoji_status;
        Builder.access$002(r0, this._emoji_status_value);
        r0.tab_id = this.tab_id.longValue();
        r0.note = this.note;
        r0.expand = this.expand;
        r0.scope = this.scope;
        Builder.access$102(r0, this._scope_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
