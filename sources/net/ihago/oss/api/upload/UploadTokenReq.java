package net.ihago.oss.api.upload;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UploadTokenReq extends AndroidMessage<UploadTokenReq, Builder> {
    public static final ProtoAdapter<UploadTokenReq> ADAPTER = null;
    public static final Parcelable.Creator<UploadTokenReq> CREATOR = null;
    public static final String DEFAULT_CONTENT_TYPE = "";
    public static final String DEFAULT_LOCAL_FILE_PATH = "";
    public static final String DEFAULT_METHOD = "";
    public static final Integer DEFAULT_PROVIDER = null;
    public static final String DEFAULT_REG_COUNTRY_CODE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String content_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String local_file_path;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String method;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer provider;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String reg_country_code;

    public static final class Builder extends Message.Builder<UploadTokenReq, Builder> {
        public String content_type;
        public String local_file_path;
        public String method;
        public int provider;
        public String reg_country_code;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UploadTokenReq build() {
            return new UploadTokenReq(Integer.valueOf(this.provider), this.reg_country_code, this.local_file_path, this.content_type, this.method, super.buildUnknownFields());
        }

        public Builder content_type(String r1) {
            this.content_type = r1;
            return this;
        }

        public Builder local_file_path(String r1) {
            this.local_file_path = r1;
            return this;
        }

        public Builder method(String r1) {
            this.method = r1;
            return this;
        }

        public Builder provider(Integer r1) {
            this.provider = r1.intValue();
            return this;
        }

        public Builder reg_country_code(String r1) {
            this.reg_country_code = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UploadTokenReq> r0 = ProtoAdapter.newMessageAdapter(UploadTokenReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PROVIDER = 0;
    }

    public UploadTokenReq(Integer r8, String r9, String r10, String r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public UploadTokenReq(Integer r2, String r3, String r4, String r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.provider = r2;
        this.reg_country_code = r3;
        this.local_file_path = r4;
        this.content_type = r5;
        this.method = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UploadTokenReq) == true) goto L8;
        return false;
    L8:
        UploadTokenReq r6 = (UploadTokenReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.provider, r6.provider) == false) goto L21;
        if (Internal.equals(this.reg_country_code, r6.reg_country_code) == false) goto L21;
        if (Internal.equals(this.local_file_path, r6.local_file_path) == false) goto L21;
        if (Internal.equals(this.content_type, r6.content_type) == false) goto L21;
        if (Internal.equals(this.method, r6.method) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.provider;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.reg_country_code;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.local_file_path;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.content_type;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.method;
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
        r0.provider = this.provider.intValue();
        r0.reg_country_code = this.reg_country_code;
        r0.local_file_path = this.local_file_path;
        r0.content_type = this.content_type;
        r0.method = this.method;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
