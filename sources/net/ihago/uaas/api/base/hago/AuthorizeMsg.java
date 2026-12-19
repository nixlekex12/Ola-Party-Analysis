package net.ihago.uaas.api.base.hago;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AuthorizeMsg extends AndroidMessage<AuthorizeMsg, Builder> {
    public static final ProtoAdapter<AuthorizeMsg> ADAPTER = null;
    public static final Parcelable.Creator<AuthorizeMsg> CREATOR = null;
    public static final String DEFAULT_APP = "";
    public static final String DEFAULT_DEVID = "";
    public static final String DEFAULT_DEV_TYPE = "";
    public static final String DEFAULT_MAJOR_DEV_ID = "";
    public static final String DEFAULT_OS = "";
    public static final String DEFAULT_SESSION_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String app;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String dev_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String devid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String major_dev_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String os;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String session_id;

    public static final class Builder extends Message.Builder<AuthorizeMsg, Builder> {
        public String app;
        public String dev_type;
        public String devid;
        public String major_dev_id;
        public String os;
        public String session_id;

        public Builder() {
        }

        public Builder app(String r1) {
            this.app = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AuthorizeMsg build() {
            return new AuthorizeMsg(this.devid, this.dev_type, this.app, this.os, this.session_id, this.major_dev_id, super.buildUnknownFields());
        }

        public Builder dev_type(String r1) {
            this.dev_type = r1;
            return this;
        }

        public Builder devid(String r1) {
            this.devid = r1;
            return this;
        }

        public Builder major_dev_id(String r1) {
            this.major_dev_id = r1;
            return this;
        }

        public Builder os(String r1) {
            this.os = r1;
            return this;
        }

        public Builder session_id(String r1) {
            this.session_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<AuthorizeMsg> r0 = ProtoAdapter.newMessageAdapter(AuthorizeMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public AuthorizeMsg(String r9, String r10, String r11, String r12, String r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public AuthorizeMsg(String r2, String r3, String r4, String r5, String r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.devid = r2;
        this.dev_type = r3;
        this.app = r4;
        this.os = r5;
        this.session_id = r6;
        this.major_dev_id = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AuthorizeMsg) == true) goto L8;
        return false;
    L8:
        AuthorizeMsg r6 = (AuthorizeMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.devid, r6.devid) == false) goto L23;
        if (Internal.equals(this.dev_type, r6.dev_type) == false) goto L23;
        if (Internal.equals(this.app, r6.app) == false) goto L23;
        if (Internal.equals(this.os, r6.os) == false) goto L23;
        if (Internal.equals(this.session_id, r6.session_id) == false) goto L23;
        if (Internal.equals(this.major_dev_id, r6.major_dev_id) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.devid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.dev_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.app;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.os;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.session_id;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.major_dev_id;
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
        r0.devid = this.devid;
        r0.dev_type = this.dev_type;
        r0.app = this.app;
        r0.os = this.os;
        r0.session_id = this.session_id;
        r0.major_dev_id = this.major_dev_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
