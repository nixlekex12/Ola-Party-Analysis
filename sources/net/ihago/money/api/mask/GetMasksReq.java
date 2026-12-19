package net.ihago.money.api.mask;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetMasksReq extends AndroidMessage<GetMasksReq, Builder> {
    public static final ProtoAdapter<GetMasksReq> ADAPTER = null;
    public static final Parcelable.Creator<GetMasksReq> CREATOR = null;
    public static final String DEFAULT_CATEGORYID = "";
    public static final Integer DEFAULT_CLASSIFY = null;
    public static final String DEFAULT_MACHINE = "";
    public static final String DEFAULT_MODEL = "";
    public static final String DEFAULT_OS = "";
    public static final String DEFAULT_REQUEST_VERSION = "";
    public static final Long DEFAULT_SEQUENCE = null;
    public static final String DEFAULT_TEXTURE_SUPPORT = "";
    public static final Integer DEFAULT_TYPE = null;
    public static final Long DEFAULT_UID = null;
    public static final String DEFAULT_VERSION = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String categoryId;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer classify;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String machine;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String model;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String os;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String request_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long sequence;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String texture_support;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String version;

    public static final class Builder extends Message.Builder<GetMasksReq, Builder> {
        public String categoryId;
        public int classify;
        public String machine;
        public String model;
        public String os;
        public String request_version;
        public long sequence;
        public String texture_support;
        public int type;
        public long uid;
        public String version;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMasksReq build() {
            return new GetMasksReq(Long.valueOf(this.sequence), this.request_version, Integer.valueOf(this.type), Long.valueOf(this.uid), this.texture_support, this.version, this.os, this.categoryId, this.machine, this.model, Integer.valueOf(this.classify), super.buildUnknownFields());
        }

        public Builder categoryId(String r1) {
            this.categoryId = r1;
            return this;
        }

        public Builder classify(Integer r1) {
            this.classify = r1.intValue();
            return this;
        }

        public Builder machine(String r1) {
            this.machine = r1;
            return this;
        }

        public Builder model(String r1) {
            this.model = r1;
            return this;
        }

        public Builder os(String r1) {
            this.os = r1;
            return this;
        }

        public Builder request_version(String r1) {
            this.request_version = r1;
            return this;
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }

        public Builder texture_support(String r1) {
            this.texture_support = r1;
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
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
        ProtoAdapter<GetMasksReq> r0 = ProtoAdapter.newMessageAdapter(GetMasksReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
        DEFAULT_TYPE = 0;
        DEFAULT_UID = 0L;
        DEFAULT_CLASSIFY = 0;
    }

    public GetMasksReq(Long r14, String r15, Integer r16, Long r17, String r18, String r19, String r20, String r21, String r22, String r23, Integer r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public GetMasksReq(Long r2, String r3, Integer r4, Long r5, String r6, String r7, String r8, String r9, String r10, String r11, Integer r12, ByteString r13) {
        super(ADAPTER, r13);
        this.sequence = r2;
        this.request_version = r3;
        this.type = r4;
        this.uid = r5;
        this.texture_support = r6;
        this.version = r7;
        this.os = r8;
        this.categoryId = r9;
        this.machine = r10;
        this.model = r11;
        this.classify = r12;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMasksReq) == true) goto L8;
        return false;
    L8:
        GetMasksReq r6 = (GetMasksReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L33:
        return false;
    L11:
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L33;
        if (Internal.equals(this.request_version, r6.request_version) == false) goto L33;
        if (Internal.equals(this.type, r6.type) == false) goto L33;
        if (Internal.equals(this.uid, r6.uid) == false) goto L33;
        if (Internal.equals(this.texture_support, r6.texture_support) == false) goto L33;
        if (Internal.equals(this.version, r6.version) == false) goto L33;
        if (Internal.equals(this.os, r6.os) == false) goto L33;
        if (Internal.equals(this.categoryId, r6.categoryId) == false) goto L33;
        if (Internal.equals(this.machine, r6.machine) == false) goto L33;
        if (Internal.equals(this.model, r6.model) == false) goto L33;
        if (Internal.equals(this.classify, r6.classify) == false) goto L33;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L49;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.sequence;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.request_version;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.uid;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.texture_support;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.version;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.os;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.categoryId;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.machine;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.model;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Integer r33 = this.classify;
        if (r33 == null) goto L47;
        r3 = r33.hashCode();
    L47:
        int r34 = r32 + r3;
        this.hashCode = r34;
        return r34;
    L43:
        r31 = 0;
        goto L44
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
    L49:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.sequence = this.sequence.longValue();
        r0.request_version = this.request_version;
        r0.type = this.type.intValue();
        r0.uid = this.uid.longValue();
        r0.texture_support = this.texture_support;
        r0.version = this.version;
        r0.os = this.os;
        r0.categoryId = this.categoryId;
        r0.machine = this.machine;
        r0.model = this.model;
        r0.classify = this.classify.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
