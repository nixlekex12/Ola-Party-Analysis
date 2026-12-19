package net.ihago.ymicro.srv.uaasadmin;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UploadParam extends AndroidMessage<UploadParam, Builder> {
    public static final ProtoAdapter<UploadParam> ADAPTER = null;
    public static final Parcelable.Creator<UploadParam> CREATOR = null;
    public static final String DEFAULT_ACCESS_KEY_ID = "";
    public static final String DEFAULT_ACCESS_KEY_SECRET = "";
    public static final String DEFAULT_BLOB_PREFIX = "";
    public static final String DEFAULT_BUCKET = "";
    public static final String DEFAULT_CDN_ACCESS_DOMAIN = "";
    public static final String DEFAULT_ENDPOINT = "";
    public static final String DEFAULT_FILE_PATH = "";
    public static final String DEFAULT_PIC_ID = "";
    public static final String DEFAULT_SECURITY_TOKEN = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String access_key_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String access_key_secret;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String blob_prefix;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String bucket;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String cdn_access_domain;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String endpoint;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String file_path;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String pic_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String security_token;

    public static final class Builder extends Message.Builder<UploadParam, Builder> {
        public String access_key_id;
        public String access_key_secret;
        public String blob_prefix;
        public String bucket;
        public String cdn_access_domain;
        public String endpoint;
        public String file_path;
        public String pic_id;
        public String security_token;

        public Builder() {
        }

        public Builder access_key_id(String r1) {
            this.access_key_id = r1;
            return this;
        }

        public Builder access_key_secret(String r1) {
            this.access_key_secret = r1;
            return this;
        }

        public Builder blob_prefix(String r1) {
            this.blob_prefix = r1;
            return this;
        }

        public Builder bucket(String r1) {
            this.bucket = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UploadParam build() {
            return new UploadParam(this.pic_id, this.access_key_id, this.access_key_secret, this.security_token, this.endpoint, this.bucket, this.file_path, this.blob_prefix, this.cdn_access_domain, super.buildUnknownFields());
        }

        public Builder cdn_access_domain(String r1) {
            this.cdn_access_domain = r1;
            return this;
        }

        public Builder endpoint(String r1) {
            this.endpoint = r1;
            return this;
        }

        public Builder file_path(String r1) {
            this.file_path = r1;
            return this;
        }

        public Builder pic_id(String r1) {
            this.pic_id = r1;
            return this;
        }

        public Builder security_token(String r1) {
            this.security_token = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UploadParam> r0 = ProtoAdapter.newMessageAdapter(UploadParam.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public UploadParam(String r12, String r13, String r14, String r15, String r16, String r17, String r18, String r19, String r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public UploadParam(String r2, String r3, String r4, String r5, String r6, String r7, String r8, String r9, String r10, ByteString r11) {
        super(ADAPTER, r11);
        this.pic_id = r2;
        this.access_key_id = r3;
        this.access_key_secret = r4;
        this.security_token = r5;
        this.endpoint = r6;
        this.bucket = r7;
        this.file_path = r8;
        this.blob_prefix = r9;
        this.cdn_access_domain = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UploadParam) == true) goto L8;
        return false;
    L8:
        UploadParam r6 = (UploadParam) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.pic_id, r6.pic_id) == false) goto L29;
        if (Internal.equals(this.access_key_id, r6.access_key_id) == false) goto L29;
        if (Internal.equals(this.access_key_secret, r6.access_key_secret) == false) goto L29;
        if (Internal.equals(this.security_token, r6.security_token) == false) goto L29;
        if (Internal.equals(this.endpoint, r6.endpoint) == false) goto L29;
        if (Internal.equals(this.bucket, r6.bucket) == false) goto L29;
        if (Internal.equals(this.file_path, r6.file_path) == false) goto L29;
        if (Internal.equals(this.blob_prefix, r6.blob_prefix) == false) goto L29;
        if (Internal.equals(this.cdn_access_domain, r6.cdn_access_domain) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.pic_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.access_key_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.access_key_secret;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.security_token;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.endpoint;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.bucket;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.file_path;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.blob_prefix;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.cdn_access_domain;
        if (r27 == null) goto L39;
        r3 = r27.hashCode();
    L39:
        int r28 = r26 + r3;
        this.hashCode = r28;
        return r28;
    L35:
        r25 = 0;
        goto L36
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
    L41:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.pic_id = this.pic_id;
        r0.access_key_id = this.access_key_id;
        r0.access_key_secret = this.access_key_secret;
        r0.security_token = this.security_token;
        r0.endpoint = this.endpoint;
        r0.bucket = this.bucket;
        r0.file_path = this.file_path;
        r0.blob_prefix = this.blob_prefix;
        r0.cdn_access_domain = this.cdn_access_domain;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
