package net.ihago.oss.api.upload;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AliTokenInfo extends AndroidMessage<AliTokenInfo, Builder> {
    public static final ProtoAdapter<AliTokenInfo> ADAPTER = null;
    public static final Parcelable.Creator<AliTokenInfo> CREATOR = null;
    public static final String DEFAULT_ACCESS_KEY_ID = "";
    public static final String DEFAULT_ACCESS_KEY_SECRET = "";
    public static final String DEFAULT_BLOB_PREFIX = "";
    public static final String DEFAULT_BUCKET = "";
    public static final String DEFAULT_CDN_ACCESS_DOMAIN = "";
    public static final String DEFAULT_ENDPOINT = "";
    public static final String DEFAULT_EXPIRATION = "";
    public static final Long DEFAULT_EXPIRE_AT = null;
    public static final String DEFAULT_SECURITY_TOKEN = "";
    public static final Long DEFAULT_TTL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String access_key_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String access_key_secret;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String blob_prefix;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String bucket;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String cdn_access_domain;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String endpoint;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String expiration;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long expire_at;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String security_token;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long ttl;

    public static final class Builder extends Message.Builder<AliTokenInfo, Builder> {
        public String access_key_id;
        public String access_key_secret;
        public String blob_prefix;
        public String bucket;
        public String cdn_access_domain;
        public String endpoint;
        public String expiration;
        public long expire_at;
        public String security_token;
        public long ttl;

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
        public AliTokenInfo build() {
            return new AliTokenInfo(this.access_key_id, this.access_key_secret, this.security_token, this.expiration, Long.valueOf(this.expire_at), Long.valueOf(this.ttl), this.endpoint, this.bucket, this.cdn_access_domain, this.blob_prefix, super.buildUnknownFields());
        }

        public Builder cdn_access_domain(String r1) {
            this.cdn_access_domain = r1;
            return this;
        }

        public Builder endpoint(String r1) {
            this.endpoint = r1;
            return this;
        }

        public Builder expiration(String r1) {
            this.expiration = r1;
            return this;
        }

        public Builder expire_at(Long r3) {
            this.expire_at = r3.longValue();
            return this;
        }

        public Builder security_token(String r1) {
            this.security_token = r1;
            return this;
        }

        public Builder ttl(Long r3) {
            this.ttl = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<AliTokenInfo> r0 = ProtoAdapter.newMessageAdapter(AliTokenInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_EXPIRE_AT = 0L;
        DEFAULT_TTL = 0L;
    }

    public AliTokenInfo(String r13, String r14, String r15, String r16, Long r17, Long r18, String r19, String r20, String r21, String r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, ByteString.EMPTY);
    }

    public AliTokenInfo(String r2, String r3, String r4, String r5, Long r6, Long r7, String r8, String r9, String r10, String r11, ByteString r12) {
        super(ADAPTER, r12);
        this.access_key_id = r2;
        this.access_key_secret = r3;
        this.security_token = r4;
        this.expiration = r5;
        this.expire_at = r6;
        this.ttl = r7;
        this.endpoint = r8;
        this.bucket = r9;
        this.cdn_access_domain = r10;
        this.blob_prefix = r11;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AliTokenInfo) == true) goto L8;
        return false;
    L8:
        AliTokenInfo r6 = (AliTokenInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L31:
        return false;
    L11:
        if (Internal.equals(this.access_key_id, r6.access_key_id) == false) goto L31;
        if (Internal.equals(this.access_key_secret, r6.access_key_secret) == false) goto L31;
        if (Internal.equals(this.security_token, r6.security_token) == false) goto L31;
        if (Internal.equals(this.expiration, r6.expiration) == false) goto L31;
        if (Internal.equals(this.expire_at, r6.expire_at) == false) goto L31;
        if (Internal.equals(this.ttl, r6.ttl) == false) goto L31;
        if (Internal.equals(this.endpoint, r6.endpoint) == false) goto L31;
        if (Internal.equals(this.bucket, r6.bucket) == false) goto L31;
        if (Internal.equals(this.cdn_access_domain, r6.cdn_access_domain) == false) goto L31;
        if (Internal.equals(this.blob_prefix, r6.blob_prefix) == false) goto L31;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L45;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.access_key_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.access_key_secret;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.security_token;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.expiration;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.expire_at;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.ttl;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.endpoint;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.bucket;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.cdn_access_domain;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.blob_prefix;
        if (r30 == null) goto L43;
        r3 = r30.hashCode();
    L43:
        int r31 = r29 + r3;
        this.hashCode = r31;
        return r31;
    L39:
        r28 = 0;
        goto L40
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
    L45:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.access_key_id = this.access_key_id;
        r0.access_key_secret = this.access_key_secret;
        r0.security_token = this.security_token;
        r0.expiration = this.expiration;
        r0.expire_at = this.expire_at.longValue();
        r0.ttl = this.ttl.longValue();
        r0.endpoint = this.endpoint;
        r0.bucket = this.bucket;
        r0.cdn_access_domain = this.cdn_access_domain;
        r0.blob_prefix = this.blob_prefix;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
