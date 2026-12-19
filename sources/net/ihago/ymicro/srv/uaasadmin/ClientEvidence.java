package net.ihago.ymicro.srv.uaasadmin;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ClientEvidence extends AndroidMessage<ClientEvidence, Builder> {
    public static final ProtoAdapter<ClientEvidence> ADAPTER = null;
    public static final Parcelable.Creator<ClientEvidence> CREATOR = null;
    public static final String DEFAULT_OLD_COUNTRY_CODE = "";
    public static final String DEFAULT_OLD_LOGIN_CITY = "";
    public static final String DEFAULT_OLD_MOBILE = "";
    public static final String DEFAULT_OLD_MOBILE_TYPE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String old_country_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String old_login_city;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String old_mobile;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String old_mobile_type;

    @WireField(adapter = "net.ihago.ymicro.srv.uaasadmin.Receipt#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<Receipt> receipts;

    public static final class Builder extends Message.Builder<ClientEvidence, Builder> {
        public String old_country_code;
        public String old_login_city;
        public String old_mobile;
        public String old_mobile_type;
        public List<Receipt> receipts;

        public Builder() {
            this.receipts = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ClientEvidence build() {
            return new ClientEvidence(this.receipts, this.old_mobile, this.old_country_code, this.old_login_city, this.old_mobile_type, super.buildUnknownFields());
        }

        public Builder old_country_code(String r1) {
            this.old_country_code = r1;
            return this;
        }

        public Builder old_login_city(String r1) {
            this.old_login_city = r1;
            return this;
        }

        public Builder old_mobile(String r1) {
            this.old_mobile = r1;
            return this;
        }

        public Builder old_mobile_type(String r1) {
            this.old_mobile_type = r1;
            return this;
        }

        public Builder receipts(List<Receipt> r1) {
            Internal.checkElementsNotNull(r1);
            this.receipts = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ClientEvidence> r0 = ProtoAdapter.newMessageAdapter(ClientEvidence.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ClientEvidence(List<Receipt> r8, String r9, String r10, String r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public ClientEvidence(List<Receipt> r2, String r3, String r4, String r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.receipts = Internal.immutableCopyOf("receipts", r2);
        this.old_mobile = r3;
        this.old_country_code = r4;
        this.old_login_city = r5;
        this.old_mobile_type = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ClientEvidence) == true) goto L8;
        return false;
    L8:
        ClientEvidence r6 = (ClientEvidence) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (this.receipts.equals(r6.receipts) == false) goto L21;
        if (Internal.equals(this.old_mobile, r6.old_mobile) == false) goto L21;
        if (Internal.equals(this.old_country_code, r6.old_country_code) == false) goto L21;
        if (Internal.equals(this.old_login_city, r6.old_login_city) == false) goto L21;
        if (Internal.equals(this.old_mobile_type, r6.old_mobile_type) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = ((unknownFields().hashCode() * 37) + this.receipts.hashCode()) * 37;
        String r2 = this.old_mobile;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.old_country_code;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.old_login_city;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.old_mobile_type;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.receipts = Internal.copyOf(this.receipts);
        r0.old_mobile = this.old_mobile;
        r0.old_country_code = this.old_country_code;
        r0.old_login_city = this.old_login_city;
        r0.old_mobile_type = this.old_mobile_type;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
