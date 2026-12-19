package net.ihago.inform.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Basic extends AndroidMessage<Basic, Builder> {
    public static final ProtoAdapter<Basic> ADAPTER = null;
    public static final Parcelable.Creator<Basic> CREATOR = null;
    public static final String DEFAULT_APPID = "";
    public static final String DEFAULT_CODE = "";
    public static final String DEFAULT_CONTENT = "";
    public static final String DEFAULT_REASON = "";
    public static final String DEFAULT_SERIAL = "";
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String appid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String reason;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String serial;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long uid;

    public static final class Builder extends Message.Builder<Basic, Builder> {
        public String appid;
        public String code;
        public String content;
        public String reason;
        public String serial;
        public long uid;

        public Builder() {
        }

        public Builder appid(String r1) {
            this.appid = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Basic build() {
            return new Basic(this.code, this.content, Long.valueOf(this.uid), this.reason, this.serial, this.appid, super.buildUnknownFields());
        }

        public Builder code(String r1) {
            this.code = r1;
            return this;
        }

        public Builder content(String r1) {
            this.content = r1;
            return this;
        }

        public Builder reason(String r1) {
            this.reason = r1;
            return this;
        }

        public Builder serial(String r1) {
            this.serial = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<Basic> r0 = ProtoAdapter.newMessageAdapter(Basic.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
    }

    public Basic(String r9, String r10, Long r11, String r12, String r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public Basic(String r2, String r3, Long r4, String r5, String r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.code = r2;
        this.content = r3;
        this.uid = r4;
        this.reason = r5;
        this.serial = r6;
        this.appid = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Basic) == true) goto L8;
        return false;
    L8:
        Basic r6 = (Basic) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.code, r6.code) == false) goto L23;
        if (Internal.equals(this.content, r6.content) == false) goto L23;
        if (Internal.equals(this.uid, r6.uid) == false) goto L23;
        if (Internal.equals(this.reason, r6.reason) == false) goto L23;
        if (Internal.equals(this.serial, r6.serial) == false) goto L23;
        if (Internal.equals(this.appid, r6.appid) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.code;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.content;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.uid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.reason;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.serial;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.appid;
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
        r0.code = this.code;
        r0.content = this.content;
        r0.uid = this.uid.longValue();
        r0.reason = this.reason;
        r0.serial = this.serial;
        r0.appid = this.appid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
