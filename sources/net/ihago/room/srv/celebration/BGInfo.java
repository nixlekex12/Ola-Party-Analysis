package net.ihago.room.srv.celebration;

import android.os.Parcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BGInfo extends AndroidMessage<BGInfo, Builder> {
    public static final ProtoAdapter<BGInfo> ADAPTER = null;
    public static final Parcelable.Creator<BGInfo> CREATOR = null;
    public static final Integer DEFAULT_AUDIT_STATUS = null;
    public static final Integer DEFAULT_NUMBER = null;
    public static final String DEFAULT_SERIAL = "";
    public static final Long DEFAULT_UPLOADER = null;
    public static final Long DEFAULT_UPLOAD_TIME = null;
    public static final String DEFAULT_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final Integer audit_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer number;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String serial;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 24)
    public final Long upload_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 23)
    public final Long uploader;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String url;

    public static final class Builder extends Message.Builder<BGInfo, Builder> {
        public int audit_status;
        public int number;
        public String serial;
        public long upload_time;
        public long uploader;
        public String url;

        public Builder() {
        }

        public Builder audit_status(Integer r1) {
            this.audit_status = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BGInfo build() {
            return new BGInfo(this.serial, Integer.valueOf(this.number), this.url, Long.valueOf(this.uploader), Long.valueOf(this.upload_time), Integer.valueOf(this.audit_status), super.buildUnknownFields());
        }

        public Builder number(Integer r1) {
            this.number = r1.intValue();
            return this;
        }

        public Builder serial(String r1) {
            this.serial = r1;
            return this;
        }

        public Builder upload_time(Long r3) {
            this.upload_time = r3.longValue();
            return this;
        }

        public Builder uploader(Long r3) {
            this.uploader = r3.longValue();
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BGInfo> r0 = ProtoAdapter.newMessageAdapter(BGInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_NUMBER = 0;
        DEFAULT_UPLOADER = 0L;
        DEFAULT_UPLOAD_TIME = 0L;
        DEFAULT_AUDIT_STATUS = 0;
    }

    public BGInfo(String r9, Integer r10, String r11, Long r12, Long r13, Integer r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public BGInfo(String r2, Integer r3, String r4, Long r5, Long r6, Integer r7, ByteString r8) {
        super(ADAPTER, r8);
        this.serial = r2;
        this.number = r3;
        this.url = r4;
        this.uploader = r5;
        this.upload_time = r6;
        this.audit_status = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BGInfo) == true) goto L8;
        return false;
    L8:
        BGInfo r6 = (BGInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.serial, r6.serial) == false) goto L23;
        if (Internal.equals(this.number, r6.number) == false) goto L23;
        if (Internal.equals(this.url, r6.url) == false) goto L23;
        if (Internal.equals(this.uploader, r6.uploader) == false) goto L23;
        if (Internal.equals(this.upload_time, r6.upload_time) == false) goto L23;
        if (Internal.equals(this.audit_status, r6.audit_status) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.serial;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.number;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.uploader;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.upload_time;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.audit_status;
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
        r0.serial = this.serial;
        r0.number = this.number.intValue();
        r0.url = this.url;
        r0.uploader = this.uploader.longValue();
        r0.upload_time = this.upload_time.longValue();
        r0.audit_status = this.audit_status.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
