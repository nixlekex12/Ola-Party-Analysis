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
public final class InfunInShowExtend extends AndroidMessage<InfunInShowExtend, Builder> {
    public static final ProtoAdapter<InfunInShowExtend> ADAPTER = null;
    public static final Parcelable.Creator<InfunInShowExtend> CREATOR = null;
    public static final String DEFAULT_BACKGROUND_URL = "";
    public static final String DEFAULT_BACKUP_URL = "";
    public static final ExpireType2D DEFAULT_EXPIRE_TYPE = null;
    public static final ScopeTypeInfun DEFAULT_SCOPE = null;
    public static final Boolean DEFAULT_SHAKE = null;
    public static final InShow2DShowType DEFAULT_SHOW_TYPE = null;
    public static final String DEFAULT_URL_H5 = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _expire_type_value;
    private int _scope_value;
    private int _show_type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String background_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String backup_url;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.ExpireType2D#ADAPTER", tag = 1)
    public final ExpireType2D expire_type;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.Resource#ADAPTER", label = WireField.Label.REPEATED, tag = 6)
    public final List<Resource> resources;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.ScopeTypeInfun#ADAPTER", tag = 10)
    public final ScopeTypeInfun scope;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean shake;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.InShow2DShowType#ADAPTER", tag = 2)
    public final InShow2DShowType show_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String url_h5;

    public static final class Builder extends Message.Builder<InfunInShowExtend, Builder> {
        private int _expire_type_value;
        private int _scope_value;
        private int _show_type_value;
        public String background_url;
        public String backup_url;
        public ExpireType2D expire_type;
        public List<Resource> resources;
        public ScopeTypeInfun scope;
        public boolean shake;
        public InShow2DShowType show_type;
        public String url_h5;

        public Builder() {
            this.resources = Internal.newMutableList();
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._expire_type_value = r1;
            return r1;
        }

        static /* synthetic */ int access$102(Builder r0, int r1) {
            r0._show_type_value = r1;
            return r1;
        }

        static /* synthetic */ int access$202(Builder r0, int r1) {
            r0._scope_value = r1;
            return r1;
        }

        public Builder background_url(String r1) {
            this.background_url = r1;
            return this;
        }

        public Builder backup_url(String r1) {
            this.backup_url = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public InfunInShowExtend build() {
            return new InfunInShowExtend(this.expire_type, this._expire_type_value, this.show_type, this._show_type_value, this.url_h5, this.backup_url, this.background_url, this.resources, Boolean.valueOf(this.shake), this.scope, this._scope_value, super.buildUnknownFields());
        }

        public Builder expire_type(ExpireType2D r2) {
            this.expire_type = r2;
            if (r2 == ExpireType2D.UNRECOGNIZED) goto L5;
            this._expire_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder resources(List<Resource> r1) {
            Internal.checkElementsNotNull(r1);
            this.resources = r1;
            return this;
        }

        public Builder scope(ScopeTypeInfun r2) {
            this.scope = r2;
            if (r2 == ScopeTypeInfun.UNRECOGNIZED) goto L5;
            this._scope_value = r2.getValue();
        L5:
            return this;
        }

        public Builder shake(Boolean r1) {
            this.shake = r1.booleanValue();
            return this;
        }

        public Builder show_type(InShow2DShowType r2) {
            this.show_type = r2;
            if (r2 == InShow2DShowType.UNRECOGNIZED) goto L5;
            this._show_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder url_h5(String r1) {
            this.url_h5 = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<InfunInShowExtend> r0 = ProtoAdapter.newMessageAdapter(InfunInShowExtend.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_EXPIRE_TYPE = ExpireType2D.ExpireType2DNone;
        DEFAULT_SHOW_TYPE = InShow2DShowType.InShow2DShowTypeNone;
        DEFAULT_SHAKE = Boolean.FALSE;
        DEFAULT_SCOPE = ScopeTypeInfun.ScopeTypeInfunNone;
    }

    public InfunInShowExtend(ExpireType2D r14, int r15, InShow2DShowType r16, int r17, String r18, String r19, String r20, List<Resource> r21, Boolean r22, ScopeTypeInfun r23, int r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public InfunInShowExtend(ExpireType2D r2, int r3, InShow2DShowType r4, int r5, String r6, String r7, String r8, List<Resource> r9, Boolean r10, ScopeTypeInfun r11, int r12, ByteString r13) {
        super(ADAPTER, r13);
        this._expire_type_value = DEFAULT_EXPIRE_TYPE.getValue();
        this._show_type_value = DEFAULT_SHOW_TYPE.getValue();
        this._scope_value = DEFAULT_SCOPE.getValue();
        this.expire_type = r2;
        this._expire_type_value = r3;
        this.show_type = r4;
        this._show_type_value = r5;
        this.url_h5 = r6;
        this.backup_url = r7;
        this.background_url = r8;
        this.resources = Internal.immutableCopyOf("resources", r9);
        this.shake = r10;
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
        if ((r5 instanceof InfunInShowExtend) == true) goto L8;
        return false;
    L8:
        InfunInShowExtend r6 = (InfunInShowExtend) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L33:
        return false;
    L11:
        if (Internal.equals(this.expire_type, r6.expire_type) == false) goto L33;
        if (Internal.equals(Integer.valueOf(this._expire_type_value), Integer.valueOf(r6._expire_type_value)) == false) goto L33;
        if (Internal.equals(this.show_type, r6.show_type) == false) goto L33;
        if (Internal.equals(Integer.valueOf(this._show_type_value), Integer.valueOf(r6._show_type_value)) == false) goto L33;
        if (Internal.equals(this.url_h5, r6.url_h5) == false) goto L33;
        if (Internal.equals(this.backup_url, r6.backup_url) == false) goto L33;
        if (Internal.equals(this.background_url, r6.background_url) == false) goto L33;
        if (this.resources.equals(r6.resources) == false) goto L33;
        if (Internal.equals(this.shake, r6.shake) == false) goto L33;
        if (Internal.equals(this.scope, r6.scope) == false) goto L33;
        if (Internal.equals(Integer.valueOf(this._scope_value), Integer.valueOf(r6._scope_value)) == false) goto L33;
        return true;
    }

    public final int getExpire_typeValue() {
        return this._expire_type_value;
    }

    public final int getScopeValue() {
        return this._scope_value;
    }

    public final int getShow_typeValue() {
        return this._show_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        ExpireType2D r2 = this.expire_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._expire_type_value) * 37;
        InShow2DShowType r6 = this.show_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._show_type_value) * 37;
        String r9 = this.url_h5;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.backup_url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.background_url;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this.resources.hashCode()) * 37;
        Boolean r18 = this.shake;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        ScopeTypeInfun r21 = this.scope;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = ((r20 + r3) * 37) + this._scope_value;
        this.hashCode = r22;
        return r22;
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
    L33:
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
        r0.show_type = this.show_type;
        Builder.access$102(r0, this._show_type_value);
        r0.url_h5 = this.url_h5;
        r0.backup_url = this.backup_url;
        r0.background_url = this.background_url;
        r0.resources = Internal.copyOf(this.resources);
        r0.shake = this.shake.booleanValue();
        r0.scope = this.scope;
        Builder.access$202(r0, this._scope_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
