package net.ihago.im.api.imcheck;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CheckUseCimRequest extends AndroidMessage<CheckUseCimRequest, Builder> {
    public static final ProtoAdapter<CheckUseCimRequest> ADAPTER = null;
    public static final Parcelable.Creator<CheckUseCimRequest> CREATOR = null;
    public static final String DEFAULT_CIM_SDK_VERSION = "";
    public static final String DEFAULT_HAGO_APP_VERSION = "";
    public static final Long DEFAULT_LOG_ID = null;
    public static final String DEFAULT_MODEL_NAME = "";
    public static final String DEFAULT_OS_TYPE = "";
    public static final String DEFAULT_OS_VERSION = "";
    public static final Long DEFAULT_SELF_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String cim_sdk_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String hago_app_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long log_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String model_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String os_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String os_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long self_uid;

    public static final class Builder extends Message.Builder<CheckUseCimRequest, Builder> {
        public String cim_sdk_version;
        public String hago_app_version;
        public long log_id;
        public String model_name;
        public String os_type;
        public String os_version;
        public long self_uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CheckUseCimRequest build() {
            return new CheckUseCimRequest(Long.valueOf(this.log_id), Long.valueOf(this.self_uid), this.cim_sdk_version, this.hago_app_version, this.os_type, this.os_version, this.model_name, super.buildUnknownFields());
        }

        public Builder cim_sdk_version(String r1) {
            this.cim_sdk_version = r1;
            return this;
        }

        public Builder hago_app_version(String r1) {
            this.hago_app_version = r1;
            return this;
        }

        public Builder log_id(Long r3) {
            this.log_id = r3.longValue();
            return this;
        }

        public Builder model_name(String r1) {
            this.model_name = r1;
            return this;
        }

        public Builder os_type(String r1) {
            this.os_type = r1;
            return this;
        }

        public Builder os_version(String r1) {
            this.os_version = r1;
            return this;
        }

        public Builder self_uid(Long r3) {
            this.self_uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CheckUseCimRequest> r0 = ProtoAdapter.newMessageAdapter(CheckUseCimRequest.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LOG_ID = 0L;
        DEFAULT_SELF_UID = 0L;
    }

    public CheckUseCimRequest(Long r10, Long r11, String r12, String r13, String r14, String r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public CheckUseCimRequest(Long r2, Long r3, String r4, String r5, String r6, String r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        this.log_id = r2;
        this.self_uid = r3;
        this.cim_sdk_version = r4;
        this.hago_app_version = r5;
        this.os_type = r6;
        this.os_version = r7;
        this.model_name = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CheckUseCimRequest) == true) goto L8;
        return false;
    L8:
        CheckUseCimRequest r6 = (CheckUseCimRequest) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.log_id, r6.log_id) == false) goto L25;
        if (Internal.equals(this.self_uid, r6.self_uid) == false) goto L25;
        if (Internal.equals(this.cim_sdk_version, r6.cim_sdk_version) == false) goto L25;
        if (Internal.equals(this.hago_app_version, r6.hago_app_version) == false) goto L25;
        if (Internal.equals(this.os_type, r6.os_type) == false) goto L25;
        if (Internal.equals(this.os_version, r6.os_version) == false) goto L25;
        if (Internal.equals(this.model_name, r6.model_name) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.log_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.self_uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.cim_sdk_version;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.hago_app_version;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.os_type;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.os_version;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.model_name;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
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
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.log_id = this.log_id.longValue();
        r0.self_uid = this.self_uid.longValue();
        r0.cim_sdk_version = this.cim_sdk_version;
        r0.hago_app_version = this.hago_app_version;
        r0.os_type = this.os_type;
        r0.os_version = this.os_version;
        r0.model_name = this.model_name;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
