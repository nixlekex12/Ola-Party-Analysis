package net.ihago.ymicro.srv.oss;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetUploadTokenResponse extends AndroidMessage<GetUploadTokenResponse, Builder> {
    public static final ProtoAdapter<GetUploadTokenResponse> ADAPTER = null;
    public static final Parcelable.Creator<GetUploadTokenResponse> CREATOR = null;
    public static final String DEFAULT_ACCESSHOST = "";
    public static final String DEFAULT_BUCKET = "";
    public static final String DEFAULT_MANAGEHOST = "";
    public static final String DEFAULT_UPLOADHOST = "";
    public static final String DEFAULT_UPLOADTOKEN = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String accessHost;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String bucket;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String manageHost;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String uploadHost;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String uploadToken;

    public static final class Builder extends Message.Builder<GetUploadTokenResponse, Builder> {
        public String accessHost;
        public String bucket;
        public String manageHost;
        public String uploadHost;
        public String uploadToken;

        public Builder() {
        }

        public Builder accessHost(String r1) {
            this.accessHost = r1;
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
        public GetUploadTokenResponse build() {
            return new GetUploadTokenResponse(this.uploadToken, this.uploadHost, this.manageHost, this.accessHost, this.bucket, super.buildUnknownFields());
        }

        public Builder manageHost(String r1) {
            this.manageHost = r1;
            return this;
        }

        public Builder uploadHost(String r1) {
            this.uploadHost = r1;
            return this;
        }

        public Builder uploadToken(String r1) {
            this.uploadToken = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetUploadTokenResponse> r0 = ProtoAdapter.newMessageAdapter(GetUploadTokenResponse.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetUploadTokenResponse(String r8, String r9, String r10, String r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetUploadTokenResponse(String r2, String r3, String r4, String r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.uploadToken = r2;
        this.uploadHost = r3;
        this.manageHost = r4;
        this.accessHost = r5;
        this.bucket = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUploadTokenResponse) == true) goto L8;
        return false;
    L8:
        GetUploadTokenResponse r6 = (GetUploadTokenResponse) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.uploadToken, r6.uploadToken) == false) goto L21;
        if (Internal.equals(this.uploadHost, r6.uploadHost) == false) goto L21;
        if (Internal.equals(this.manageHost, r6.manageHost) == false) goto L21;
        if (Internal.equals(this.accessHost, r6.accessHost) == false) goto L21;
        if (Internal.equals(this.bucket, r6.bucket) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.uploadToken;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.uploadHost;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.manageHost;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.accessHost;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.bucket;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.uploadToken = this.uploadToken;
        r0.uploadHost = this.uploadHost;
        r0.manageHost = this.manageHost;
        r0.accessHost = this.accessHost;
        r0.bucket = this.bucket;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
