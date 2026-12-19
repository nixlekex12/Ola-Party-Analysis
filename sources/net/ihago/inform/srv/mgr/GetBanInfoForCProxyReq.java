package net.ihago.inform.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetBanInfoForCProxyReq extends AndroidMessage<GetBanInfoForCProxyReq, Builder> {
    public static final ProtoAdapter<GetBanInfoForCProxyReq> ADAPTER = null;
    public static final Parcelable.Creator<GetBanInfoForCProxyReq> CREATOR = null;
    public static final String DEFAULT_APP_NAME = "";
    public static final String DEFAULT_BUILD_CODE = "";
    public static final String DEFAULT_DEVICE_INFO = "";
    public static final String DEFAULT_LANG = "";
    public static final String DEFAULT_OS = "";
    public static final Long DEFAULT_TS = null;
    public static final Long DEFAULT_UID = null;
    public static final String DEFAULT_VERSION = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String app_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String build_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String device_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String lang;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String os;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String version;

    public static final class Builder extends Message.Builder<GetBanInfoForCProxyReq, Builder> {
        public String app_name;
        public String build_code;
        public String device_info;
        public String lang;
        public String os;
        public long ts;
        public long uid;
        public String version;

        public Builder() {
        }

        public Builder app_name(String r1) {
            this.app_name = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetBanInfoForCProxyReq build() {
            return new GetBanInfoForCProxyReq(Long.valueOf(this.uid), this.device_info, this.lang, this.version, this.os, this.app_name, Long.valueOf(this.ts), this.build_code, super.buildUnknownFields());
        }

        public Builder build_code(String r1) {
            this.build_code = r1;
            return this;
        }

        public Builder device_info(String r1) {
            this.device_info = r1;
            return this;
        }

        public Builder lang(String r1) {
            this.lang = r1;
            return this;
        }

        public Builder os(String r1) {
            this.os = r1;
            return this;
        }

        public Builder ts(Long r3) {
            this.ts = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder version(String r1) {
            this.version = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetBanInfoForCProxyReq> r0 = ProtoAdapter.newMessageAdapter(GetBanInfoForCProxyReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_TS = 0L;
    }

    public GetBanInfoForCProxyReq(Long r11, String r12, String r13, String r14, String r15, String r16, Long r17, String r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public GetBanInfoForCProxyReq(Long r2, String r3, String r4, String r5, String r6, String r7, Long r8, String r9, ByteString r10) {
        super(ADAPTER, r10);
        this.uid = r2;
        this.device_info = r3;
        this.lang = r4;
        this.version = r5;
        this.os = r6;
        this.app_name = r7;
        this.ts = r8;
        this.build_code = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetBanInfoForCProxyReq) == true) goto L8;
        return false;
    L8:
        GetBanInfoForCProxyReq r6 = (GetBanInfoForCProxyReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L27;
        if (Internal.equals(this.device_info, r6.device_info) == false) goto L27;
        if (Internal.equals(this.lang, r6.lang) == false) goto L27;
        if (Internal.equals(this.version, r6.version) == false) goto L27;
        if (Internal.equals(this.os, r6.os) == false) goto L27;
        if (Internal.equals(this.app_name, r6.app_name) == false) goto L27;
        if (Internal.equals(this.ts, r6.ts) == false) goto L27;
        if (Internal.equals(this.build_code, r6.build_code) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.device_info;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.lang;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.version;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.os;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.app_name;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.ts;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.build_code;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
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
        r0.uid = this.uid.longValue();
        r0.device_info = this.device_info;
        r0.lang = this.lang;
        r0.version = this.version;
        r0.os = this.os;
        r0.app_name = this.app_name;
        r0.ts = this.ts.longValue();
        r0.build_code = this.build_code;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
