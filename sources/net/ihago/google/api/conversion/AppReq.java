package net.ihago.google.api.conversion;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AppReq extends AndroidMessage<AppReq, Builder> {
    public static final ProtoAdapter<AppReq> ADAPTER = null;
    public static final Parcelable.Creator<AppReq> CREATOR = null;
    public static final String DEFAULT_APP_EVENT_TYPE = "";
    public static final String DEFAULT_APP_VERSION = "";
    public static final String DEFAULT_CAMPAIGN_NAME = "";
    public static final String DEFAULT_HDID = "";
    public static final String DEFAULT_ID_TYPE = "";
    public static final Long DEFAULT_LAT = null;
    public static final String DEFAULT_OS_VERSION = "";
    public static final String DEFAULT_RDID = "";
    public static final String DEFAULT_SDK_VERSION = "";
    public static final String DEFAULT_SECRET = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String app_event_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String app_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String campaign_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String hdid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String id_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long lat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String os_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String rdid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String sdk_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String secret;

    public static final class Builder extends Message.Builder<AppReq, Builder> {
        public String app_event_type;
        public String app_version;
        public String campaign_name;
        public String hdid;
        public String id_type;
        public long lat;
        public String os_version;
        public String rdid;
        public String sdk_version;
        public String secret;

        public Builder() {
        }

        public Builder app_event_type(String r1) {
            this.app_event_type = r1;
            return this;
        }

        public Builder app_version(String r1) {
            this.app_version = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AppReq build() {
            return new AppReq(this.secret, this.app_event_type, this.id_type, Long.valueOf(this.lat), this.app_version, this.sdk_version, this.os_version, this.hdid, this.rdid, this.campaign_name, super.buildUnknownFields());
        }

        public Builder campaign_name(String r1) {
            this.campaign_name = r1;
            return this;
        }

        public Builder hdid(String r1) {
            this.hdid = r1;
            return this;
        }

        public Builder id_type(String r1) {
            this.id_type = r1;
            return this;
        }

        public Builder lat(Long r3) {
            this.lat = r3.longValue();
            return this;
        }

        public Builder os_version(String r1) {
            this.os_version = r1;
            return this;
        }

        public Builder rdid(String r1) {
            this.rdid = r1;
            return this;
        }

        public Builder sdk_version(String r1) {
            this.sdk_version = r1;
            return this;
        }

        public Builder secret(String r1) {
            this.secret = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<AppReq> r0 = ProtoAdapter.newMessageAdapter(AppReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LAT = 0L;
    }

    public AppReq(String r13, String r14, String r15, Long r16, String r17, String r18, String r19, String r20, String r21, String r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, ByteString.EMPTY);
    }

    public AppReq(String r2, String r3, String r4, Long r5, String r6, String r7, String r8, String r9, String r10, String r11, ByteString r12) {
        super(ADAPTER, r12);
        this.secret = r2;
        this.app_event_type = r3;
        this.id_type = r4;
        this.lat = r5;
        this.app_version = r6;
        this.sdk_version = r7;
        this.os_version = r8;
        this.hdid = r9;
        this.rdid = r10;
        this.campaign_name = r11;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AppReq) == true) goto L8;
        return false;
    L8:
        AppReq r6 = (AppReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L31:
        return false;
    L11:
        if (Internal.equals(this.secret, r6.secret) == false) goto L31;
        if (Internal.equals(this.app_event_type, r6.app_event_type) == false) goto L31;
        if (Internal.equals(this.id_type, r6.id_type) == false) goto L31;
        if (Internal.equals(this.lat, r6.lat) == false) goto L31;
        if (Internal.equals(this.app_version, r6.app_version) == false) goto L31;
        if (Internal.equals(this.sdk_version, r6.sdk_version) == false) goto L31;
        if (Internal.equals(this.os_version, r6.os_version) == false) goto L31;
        if (Internal.equals(this.hdid, r6.hdid) == false) goto L31;
        if (Internal.equals(this.rdid, r6.rdid) == false) goto L31;
        if (Internal.equals(this.campaign_name, r6.campaign_name) == false) goto L31;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L45;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.secret;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.app_event_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.id_type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.lat;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.app_version;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.sdk_version;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.os_version;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.hdid;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.rdid;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.campaign_name;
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
        r0.secret = this.secret;
        r0.app_event_type = this.app_event_type;
        r0.id_type = this.id_type;
        r0.lat = this.lat.longValue();
        r0.app_version = this.app_version;
        r0.sdk_version = this.sdk_version;
        r0.os_version = this.os_version;
        r0.hdid = this.hdid;
        r0.rdid = this.rdid;
        r0.campaign_name = this.campaign_name;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
