package net.ihago.base.srv.iplocation;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class IPInfo extends AndroidMessage<IPInfo, Builder> {
    public static final ProtoAdapter<IPInfo> ADAPTER = null;
    public static final Parcelable.Creator<IPInfo> CREATOR = null;
    public static final String DEFAULT_CITY = "";
    public static final String DEFAULT_COUNTRY_CODE = "";
    public static final String DEFAULT_COUNTRY_NAME = "";
    public static final String DEFAULT_IP = "";
    public static final String DEFAULT_LATWGS = "";
    public static final String DEFAULT_LNGWGS = "";
    public static final String DEFAULT_PROVINCE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String city;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String country_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String country_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String ip;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String latwgs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String lngwgs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String province;

    public static final class Builder extends Message.Builder<IPInfo, Builder> {
        public String city;
        public String country_code;
        public String country_name;
        public String ip;
        public String latwgs;
        public String lngwgs;
        public String province;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public IPInfo build() {
            return new IPInfo(this.ip, this.country_code, this.country_name, this.province, this.city, this.lngwgs, this.latwgs, super.buildUnknownFields());
        }

        public Builder city(String r1) {
            this.city = r1;
            return this;
        }

        public Builder country_code(String r1) {
            this.country_code = r1;
            return this;
        }

        public Builder country_name(String r1) {
            this.country_name = r1;
            return this;
        }

        public Builder ip(String r1) {
            this.ip = r1;
            return this;
        }

        public Builder latwgs(String r1) {
            this.latwgs = r1;
            return this;
        }

        public Builder lngwgs(String r1) {
            this.lngwgs = r1;
            return this;
        }

        public Builder province(String r1) {
            this.province = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<IPInfo> r0 = ProtoAdapter.newMessageAdapter(IPInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public IPInfo(String r10, String r11, String r12, String r13, String r14, String r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public IPInfo(String r2, String r3, String r4, String r5, String r6, String r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        this.ip = r2;
        this.country_code = r3;
        this.country_name = r4;
        this.province = r5;
        this.city = r6;
        this.lngwgs = r7;
        this.latwgs = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof IPInfo) == true) goto L8;
        return false;
    L8:
        IPInfo r6 = (IPInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.ip, r6.ip) == false) goto L25;
        if (Internal.equals(this.country_code, r6.country_code) == false) goto L25;
        if (Internal.equals(this.country_name, r6.country_name) == false) goto L25;
        if (Internal.equals(this.province, r6.province) == false) goto L25;
        if (Internal.equals(this.city, r6.city) == false) goto L25;
        if (Internal.equals(this.lngwgs, r6.lngwgs) == false) goto L25;
        if (Internal.equals(this.latwgs, r6.latwgs) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.ip;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.country_code;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.country_name;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.province;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.city;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.lngwgs;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.latwgs;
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
        r0.ip = this.ip;
        r0.country_code = this.country_code;
        r0.country_name = this.country_name;
        r0.province = this.province;
        r0.city = this.city;
        r0.lngwgs = this.lngwgs;
        r0.latwgs = this.latwgs;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
