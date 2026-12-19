package net.ihago.money.api.aipack;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetPackInfoReq extends AndroidMessage<GetPackInfoReq, Builder> {
    public static final ProtoAdapter<GetPackInfoReq> ADAPTER = null;
    public static final Parcelable.Creator<GetPackInfoReq> CREATOR = null;
    public static final String DEFAULT_APP_NAME = "";
    public static final String DEFAULT_APP_VER = "";
    public static final String DEFAULT_CHANNEL_ID = "";
    public static final String DEFAULT_COUNTRY = "";
    public static final Integer DEFAULT_GROUP_ID = null;
    public static final String DEFAULT_LANG = "";
    public static final String DEFAULT_OS_TYPE = "";
    public static final Long DEFAULT_SEQUENCE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String app_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String app_ver;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String channel_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String country;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer group_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String lang;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String os_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long sequence;

    public static final class Builder extends Message.Builder<GetPackInfoReq, Builder> {
        public String app_name;
        public String app_ver;
        public String channel_id;
        public String country;
        public int group_id;
        public String lang;
        public String os_type;
        public long sequence;

        public Builder() {
        }

        public Builder app_name(String r1) {
            this.app_name = r1;
            return this;
        }

        public Builder app_ver(String r1) {
            this.app_ver = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPackInfoReq build() {
            return new GetPackInfoReq(Long.valueOf(this.sequence), this.os_type, this.app_ver, this.country, this.lang, this.channel_id, this.app_name, Integer.valueOf(this.group_id), super.buildUnknownFields());
        }

        public Builder channel_id(String r1) {
            this.channel_id = r1;
            return this;
        }

        public Builder country(String r1) {
            this.country = r1;
            return this;
        }

        public Builder group_id(Integer r1) {
            this.group_id = r1.intValue();
            return this;
        }

        public Builder lang(String r1) {
            this.lang = r1;
            return this;
        }

        public Builder os_type(String r1) {
            this.os_type = r1;
            return this;
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetPackInfoReq> r0 = ProtoAdapter.newMessageAdapter(GetPackInfoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
        DEFAULT_GROUP_ID = 0;
    }

    public GetPackInfoReq(Long r11, String r12, String r13, String r14, String r15, String r16, String r17, Integer r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public GetPackInfoReq(Long r2, String r3, String r4, String r5, String r6, String r7, String r8, Integer r9, ByteString r10) {
        super(ADAPTER, r10);
        this.sequence = r2;
        this.os_type = r3;
        this.app_ver = r4;
        this.country = r5;
        this.lang = r6;
        this.channel_id = r7;
        this.app_name = r8;
        this.group_id = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPackInfoReq) == true) goto L8;
        return false;
    L8:
        GetPackInfoReq r6 = (GetPackInfoReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L27;
        if (Internal.equals(this.os_type, r6.os_type) == false) goto L27;
        if (Internal.equals(this.app_ver, r6.app_ver) == false) goto L27;
        if (Internal.equals(this.country, r6.country) == false) goto L27;
        if (Internal.equals(this.lang, r6.lang) == false) goto L27;
        if (Internal.equals(this.channel_id, r6.channel_id) == false) goto L27;
        if (Internal.equals(this.app_name, r6.app_name) == false) goto L27;
        if (Internal.equals(this.group_id, r6.group_id) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.sequence;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.os_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.app_ver;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.country;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.lang;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.channel_id;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.app_name;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.group_id;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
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
    L37:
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
        r0.os_type = this.os_type;
        r0.app_ver = this.app_ver;
        r0.country = this.country;
        r0.lang = this.lang;
        r0.channel_id = this.channel_id;
        r0.app_name = this.app_name;
        r0.group_id = this.group_id.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
