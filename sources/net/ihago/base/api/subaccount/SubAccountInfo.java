package net.ihago.base.api.subaccount;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class SubAccountInfo extends AndroidMessage<SubAccountInfo, Builder> {
    public static final ProtoAdapter<SubAccountInfo> ADAPTER = null;
    public static final Parcelable.Creator<SubAccountInfo> CREATOR = null;
    public static final String DEFAULT_BULLETIN = "";
    public static final Long DEFAULT_CREATED_TIME = null;
    public static final String DEFAULT_ICON_URL = "";
    public static final String DEFAULT_NAME = "";
    public static final String DEFAULT_OWNER_ID = "";
    public static final Integer DEFAULT_STATUS = null;
    public static final String DEFAULT_SUB_ACCOUNT_ID = "";
    public static final Integer DEFAULT_SUB_ACCOUNT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String bulletin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long created_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String icon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String owner_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 50)
    public final Integer status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String sub_account_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer sub_account_type;

    public static final class Builder extends Message.Builder<SubAccountInfo, Builder> {
        public String bulletin;
        public long created_time;
        public String icon_url;
        public String name;
        public String owner_id;
        public int status;
        public String sub_account_id;
        public int sub_account_type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SubAccountInfo build() {
            return new SubAccountInfo(this.sub_account_id, Integer.valueOf(this.sub_account_type), this.owner_id, this.name, this.bulletin, this.icon_url, Long.valueOf(this.created_time), Integer.valueOf(this.status), super.buildUnknownFields());
        }

        public Builder bulletin(String r1) {
            this.bulletin = r1;
            return this;
        }

        public Builder created_time(Long r3) {
            this.created_time = r3.longValue();
            return this;
        }

        public Builder icon_url(String r1) {
            this.icon_url = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder owner_id(String r1) {
            this.owner_id = r1;
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }

        public Builder sub_account_id(String r1) {
            this.sub_account_id = r1;
            return this;
        }

        public Builder sub_account_type(Integer r1) {
            this.sub_account_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SubAccountInfo> r0 = ProtoAdapter.newMessageAdapter(SubAccountInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SUB_ACCOUNT_TYPE = 0;
        DEFAULT_CREATED_TIME = 0L;
        DEFAULT_STATUS = 0;
    }

    public SubAccountInfo(String r11, Integer r12, String r13, String r14, String r15, String r16, Long r17, Integer r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public SubAccountInfo(String r2, Integer r3, String r4, String r5, String r6, String r7, Long r8, Integer r9, ByteString r10) {
        super(ADAPTER, r10);
        this.sub_account_id = r2;
        this.sub_account_type = r3;
        this.owner_id = r4;
        this.name = r5;
        this.bulletin = r6;
        this.icon_url = r7;
        this.created_time = r8;
        this.status = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SubAccountInfo) == true) goto L8;
        return false;
    L8:
        SubAccountInfo r6 = (SubAccountInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.sub_account_id, r6.sub_account_id) == false) goto L27;
        if (Internal.equals(this.sub_account_type, r6.sub_account_type) == false) goto L27;
        if (Internal.equals(this.owner_id, r6.owner_id) == false) goto L27;
        if (Internal.equals(this.name, r6.name) == false) goto L27;
        if (Internal.equals(this.bulletin, r6.bulletin) == false) goto L27;
        if (Internal.equals(this.icon_url, r6.icon_url) == false) goto L27;
        if (Internal.equals(this.created_time, r6.created_time) == false) goto L27;
        if (Internal.equals(this.status, r6.status) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.sub_account_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.sub_account_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.owner_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.name;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.bulletin;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.icon_url;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.created_time;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.status;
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
        r0.sub_account_id = this.sub_account_id;
        r0.sub_account_type = this.sub_account_type.intValue();
        r0.owner_id = this.owner_id;
        r0.name = this.name;
        r0.bulletin = this.bulletin;
        r0.icon_url = this.icon_url;
        r0.created_time = this.created_time.longValue();
        r0.status = this.status.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
