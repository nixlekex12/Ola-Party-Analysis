package net.ihago.ymicro.srv.uaasadmin;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Customer extends AndroidMessage<Customer, Builder> {
    public static final ProtoAdapter<Customer> ADAPTER = null;
    public static final Parcelable.Creator<Customer> CREATOR = null;
    public static final String DEFAULT_APPNAME = "";
    public static final String DEFAULT_EMAIL = "";
    public static final String DEFAULT_LOGIC_DEPLOY_REGION = "";
    public static final String DEFAULT_REGISTER_COUNTRY = "";
    public static final Long DEFAULT_UID = null;
    public static final Long DEFAULT_VID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String appname;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String email;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String logic_deploy_region;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String register_country;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long vid;

    public static final class Builder extends Message.Builder<Customer, Builder> {
        public String appname;
        public String email;
        public String logic_deploy_region;
        public String register_country;
        public long uid;
        public long vid;

        public Builder() {
        }

        public Builder appname(String r1) {
            this.appname = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Customer build() {
            return new Customer(Long.valueOf(this.vid), this.logic_deploy_region, this.register_country, this.appname, this.email, Long.valueOf(this.uid), super.buildUnknownFields());
        }

        public Builder email(String r1) {
            this.email = r1;
            return this;
        }

        public Builder logic_deploy_region(String r1) {
            this.logic_deploy_region = r1;
            return this;
        }

        public Builder register_country(String r1) {
            this.register_country = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder vid(Long r3) {
            this.vid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<Customer> r0 = ProtoAdapter.newMessageAdapter(Customer.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_VID = 0L;
        DEFAULT_UID = 0L;
    }

    public Customer(Long r9, String r10, String r11, String r12, String r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public Customer(Long r2, String r3, String r4, String r5, String r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.vid = r2;
        this.logic_deploy_region = r3;
        this.register_country = r4;
        this.appname = r5;
        this.email = r6;
        this.uid = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Customer) == true) goto L8;
        return false;
    L8:
        Customer r6 = (Customer) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.vid, r6.vid) == false) goto L23;
        if (Internal.equals(this.logic_deploy_region, r6.logic_deploy_region) == false) goto L23;
        if (Internal.equals(this.register_country, r6.register_country) == false) goto L23;
        if (Internal.equals(this.appname, r6.appname) == false) goto L23;
        if (Internal.equals(this.email, r6.email) == false) goto L23;
        if (Internal.equals(this.uid, r6.uid) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.vid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.logic_deploy_region;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.register_country;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.appname;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.email;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.uid;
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
        r0.vid = this.vid.longValue();
        r0.logic_deploy_region = this.logic_deploy_region;
        r0.register_country = this.register_country;
        r0.appname = this.appname;
        r0.email = this.email;
        r0.uid = this.uid.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
