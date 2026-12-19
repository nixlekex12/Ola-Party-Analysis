package net.ihago.oss.api.upload;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GoogleTokenInfo extends AndroidMessage<GoogleTokenInfo, Builder> {
    public static final ProtoAdapter<GoogleTokenInfo> ADAPTER = null;
    public static final Parcelable.Creator<GoogleTokenInfo> CREATOR = null;
    public static final String DEFAULT_BLOB_PREFIX = "";
    public static final String DEFAULT_BUCKET = "";
    public static final String DEFAULT_CDN_ACCESS_DOMAIN = "";
    public static final String DEFAULT_METHOD = "";
    public static final String DEFAULT_RESUMABLE_URL = "";
    public static final String DEFAULT_SIGNED_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String blob_prefix;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String bucket;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String cdn_access_domain;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final Map<String, String> header;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String method;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String resumable_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String signed_url;

    public static final class Builder extends Message.Builder<GoogleTokenInfo, Builder> {
        public String blob_prefix;
        public String bucket;
        public String cdn_access_domain;
        public Map<String, String> header;
        public String method;
        public String resumable_url;
        public String signed_url;

        public Builder() {
            this.header = Internal.newMutableMap();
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
        public GoogleTokenInfo build() {
            return new GoogleTokenInfo(this.signed_url, this.header, this.method, this.resumable_url, this.bucket, this.cdn_access_domain, this.blob_prefix, super.buildUnknownFields());
        }

        public Builder cdn_access_domain(String r1) {
            this.cdn_access_domain = r1;
            return this;
        }

        public Builder header(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.header = r1;
            return this;
        }

        public Builder method(String r1) {
            this.method = r1;
            return this;
        }

        public Builder resumable_url(String r1) {
            this.resumable_url = r1;
            return this;
        }

        public Builder signed_url(String r1) {
            this.signed_url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GoogleTokenInfo> r0 = ProtoAdapter.newMessageAdapter(GoogleTokenInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GoogleTokenInfo(String r10, Map<String, String> r11, String r12, String r13, String r14, String r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GoogleTokenInfo(String r2, Map<String, String> r3, String r4, String r5, String r6, String r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        this.signed_url = r2;
        this.header = Internal.immutableCopyOf("header", r3);
        this.method = r4;
        this.resumable_url = r5;
        this.bucket = r6;
        this.cdn_access_domain = r7;
        this.blob_prefix = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GoogleTokenInfo) == true) goto L8;
        return false;
    L8:
        GoogleTokenInfo r6 = (GoogleTokenInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.signed_url, r6.signed_url) == false) goto L25;
        if (this.header.equals(r6.header) == false) goto L25;
        if (Internal.equals(this.method, r6.method) == false) goto L25;
        if (Internal.equals(this.resumable_url, r6.resumable_url) == false) goto L25;
        if (Internal.equals(this.bucket, r6.bucket) == false) goto L25;
        if (Internal.equals(this.cdn_access_domain, r6.cdn_access_domain) == false) goto L25;
        if (Internal.equals(this.blob_prefix, r6.blob_prefix) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.signed_url;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.header.hashCode()) * 37;
        String r6 = this.method;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.resumable_url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.bucket;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.cdn_access_domain;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.blob_prefix;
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
        r0.signed_url = this.signed_url;
        r0.header = Internal.copyOf(this.header);
        r0.method = this.method;
        r0.resumable_url = this.resumable_url;
        r0.bucket = this.bucket;
        r0.cdn_access_domain = this.cdn_access_domain;
        r0.blob_prefix = this.blob_prefix;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
