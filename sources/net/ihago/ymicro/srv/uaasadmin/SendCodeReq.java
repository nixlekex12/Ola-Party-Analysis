package net.ihago.ymicro.srv.uaasadmin;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SendCodeReq extends AndroidMessage<SendCodeReq, Builder> {
    public static final ProtoAdapter<SendCodeReq> ADAPTER = null;
    public static final Parcelable.Creator<SendCodeReq> CREATOR = null;
    public static final String DEFAULT_ORDER_NO = "";
    public static final String DEFAULT_VERIFY_ID = "";
    public static final Boolean DEFAULT_WHATSAPP_INSTALLED = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String order_no;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String verify_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean whatsapp_installed;

    public static final class Builder extends Message.Builder<SendCodeReq, Builder> {
        public String order_no;
        public String verify_id;
        public boolean whatsapp_installed;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SendCodeReq build() {
            return new SendCodeReq(this.order_no, this.verify_id, Boolean.valueOf(this.whatsapp_installed), super.buildUnknownFields());
        }

        public Builder order_no(String r1) {
            this.order_no = r1;
            return this;
        }

        public Builder verify_id(String r1) {
            this.verify_id = r1;
            return this;
        }

        public Builder whatsapp_installed(Boolean r1) {
            this.whatsapp_installed = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SendCodeReq> r0 = ProtoAdapter.newMessageAdapter(SendCodeReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_WHATSAPP_INSTALLED = Boolean.FALSE;
    }

    public SendCodeReq(String r2, String r3, Boolean r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public SendCodeReq(String r2, String r3, Boolean r4, ByteString r5) {
        super(ADAPTER, r5);
        this.order_no = r2;
        this.verify_id = r3;
        this.whatsapp_installed = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SendCodeReq) == true) goto L8;
        return false;
    L8:
        SendCodeReq r6 = (SendCodeReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.order_no, r6.order_no) == false) goto L17;
        if (Internal.equals(this.verify_id, r6.verify_id) == false) goto L17;
        if (Internal.equals(this.whatsapp_installed, r6.whatsapp_installed) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.order_no;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.verify_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.whatsapp_installed;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.order_no = this.order_no;
        r0.verify_id = this.verify_id;
        r0.whatsapp_installed = this.whatsapp_installed.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
