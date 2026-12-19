package net.ihago.oss.api.upload;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UploadTokenForAppReq extends AndroidMessage<UploadTokenForAppReq, Builder> {
    public static final ProtoAdapter<UploadTokenForAppReq> ADAPTER = null;
    public static final Parcelable.Creator<UploadTokenForAppReq> CREATOR = null;
    public static final String DEFAULT_APPID = "";
    public static final String DEFAULT_CONTENT_TYPE = "";
    public static final String DEFAULT_LOCAL_FILE_PATH = "";
    public static final String DEFAULT_METHOD = "";
    public static final Integer DEFAULT_PROVIDER = null;
    public static final String DEFAULT_REG_COUNTRY_CODE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String appid;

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

    public static final class Builder extends Message.Builder<UploadTokenForAppReq, Builder> {
        public String appid;
        public String content_type;
        public String local_file_path;
        public String method;
        public int provider;
        public String reg_country_code;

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
        public UploadTokenForAppReq build() {
            return new UploadTokenForAppReq(Integer.valueOf(this.provider), this.reg_country_code, this.local_file_path, this.content_type, this.method, this.appid, super.buildUnknownFields());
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
        ProtoAdapter<UploadTokenForAppReq> r0 = ProtoAdapter.newMessageAdapter(UploadTokenForAppReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PROVIDER = 0;
    }

    public UploadTokenForAppReq(Integer r9, String r10, String r11, String r12, String r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public UploadTokenForAppReq(Integer r2, String r3, String r4, String r5, String r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.provider = r2;
        this.reg_country_code = r3;
        this.local_file_path = r4;
        this.content_type = r5;
        this.method = r6;
        this.appid = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UploadTokenForAppReq) == true) goto L8;
        return false;
    L8:
        UploadTokenForAppReq r6 = (UploadTokenForAppReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.provider, r6.provider) == false) goto L23;
        if (Internal.equals(this.reg_country_code, r6.reg_country_code) == false) goto L23;
        if (Internal.equals(this.local_file_path, r6.local_file_path) == false) goto L23;
        if (Internal.equals(this.content_type, r6.content_type) == false) goto L23;
        if (Internal.equals(this.method, r6.method) == false) goto L23;
        if (Internal.equals(this.appid, r6.appid) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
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
        r0.provider = this.provider.intValue();
        r0.reg_country_code = this.reg_country_code;
        r0.local_file_path = this.local_file_path;
        r0.content_type = this.content_type;
        r0.method = this.method;
        r0.appid = this.appid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
