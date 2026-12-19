package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ServerIsRadioReq extends AndroidMessage<ServerIsRadioReq, Builder> {
    public static final ProtoAdapter<ServerIsRadioReq> ADAPTER = null;
    public static final Parcelable.Creator<ServerIsRadioReq> CREATOR = null;
    public static final Long DEFAULT_APPVER = null;
    public static final Boolean DEFAULT_FROMHEADER = null;
    public static final String DEFAULT_LANGCODE = "";
    public static final String DEFAULT_OSTYPE = "";
    public static final Long DEFAULT_SYSTEM = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long appVer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public final Boolean fromHeader;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String langCode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String osType;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long system;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<ServerIsRadioReq, Builder> {
        public long appVer;
        public boolean fromHeader;
        public String langCode;
        public String osType;
        public long system;
        public long uid;

        public Builder() {
        }

        public Builder appVer(Long r3) {
            this.appVer = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ServerIsRadioReq build() {
            return new ServerIsRadioReq(Long.valueOf(this.uid), Long.valueOf(this.appVer), this.langCode, this.osType, Long.valueOf(this.system), Boolean.valueOf(this.fromHeader), super.buildUnknownFields());
        }

        public Builder fromHeader(Boolean r1) {
            this.fromHeader = r1.booleanValue();
            return this;
        }

        public Builder langCode(String r1) {
            this.langCode = r1;
            return this;
        }

        public Builder osType(String r1) {
            this.osType = r1;
            return this;
        }

        public Builder system(Long r3) {
            this.system = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ServerIsRadioReq> r0 = ProtoAdapter.newMessageAdapter(ServerIsRadioReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_APPVER = 0L;
        DEFAULT_SYSTEM = 0L;
        DEFAULT_FROMHEADER = Boolean.FALSE;
    }

    public ServerIsRadioReq(Long r9, Long r10, String r11, String r12, Long r13, Boolean r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public ServerIsRadioReq(Long r2, Long r3, String r4, String r5, Long r6, Boolean r7, ByteString r8) {
        super(ADAPTER, r8);
        this.uid = r2;
        this.appVer = r3;
        this.langCode = r4;
        this.osType = r5;
        this.system = r6;
        this.fromHeader = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ServerIsRadioReq) == true) goto L8;
        return false;
    L8:
        ServerIsRadioReq r6 = (ServerIsRadioReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L23;
        if (Internal.equals(this.appVer, r6.appVer) == false) goto L23;
        if (Internal.equals(this.langCode, r6.langCode) == false) goto L23;
        if (Internal.equals(this.osType, r6.osType) == false) goto L23;
        if (Internal.equals(this.system, r6.system) == false) goto L23;
        if (Internal.equals(this.fromHeader, r6.fromHeader) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.appVer;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.langCode;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.osType;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.system;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Boolean r18 = this.fromHeader;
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
        r0.uid = this.uid.longValue();
        r0.appVer = this.appVer.longValue();
        r0.langCode = this.langCode;
        r0.osType = this.osType;
        r0.system = this.system.longValue();
        r0.fromHeader = this.fromHeader.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
