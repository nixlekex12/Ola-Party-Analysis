package net.ihago.google.api.conversion;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GoogleConversionResp extends AndroidMessage<GoogleConversionResp, Builder> {
    public static final ProtoAdapter<GoogleConversionResp> ADAPTER = null;
    public static final Parcelable.Creator<GoogleConversionResp> CREATOR = null;
    public static final String DEFAULT_CAMPAIGN_ID = "";
    public static final String DEFAULT_CAMPAIGN_NAME = "";
    public static final String DEFAULT_CODE = "";
    public static final String DEFAULT_DEEPLINK = "";
    public static final String DEFAULT_MEDIA_SOURCE = "";
    public static final String DEFAULT_NETWORK_SUBTYPE = "";
    public static final String DEFAULT_NETWORK_TYPE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String campaign_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String campaign_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String deeplink;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public final List<String> errors;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 9)
    public final List<String> list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String media_source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String network_subtype;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String network_type;

    public static final class Builder extends Message.Builder<GoogleConversionResp, Builder> {
        public String campaign_id;
        public String campaign_name;
        public String code;
        public String deeplink;
        public List<String> errors;
        public List<String> list;
        public String media_source;
        public String network_subtype;
        public String network_type;

        public Builder() {
            this.errors = Internal.newMutableList();
            this.list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GoogleConversionResp build() {
            return new GoogleConversionResp(this.code, this.errors, this.deeplink, this.network_type, this.network_subtype, this.campaign_id, this.media_source, this.list, this.campaign_name, super.buildUnknownFields());
        }

        public Builder campaign_id(String r1) {
            this.campaign_id = r1;
            return this;
        }

        public Builder campaign_name(String r1) {
            this.campaign_name = r1;
            return this;
        }

        public Builder code(String r1) {
            this.code = r1;
            return this;
        }

        public Builder deeplink(String r1) {
            this.deeplink = r1;
            return this;
        }

        public Builder errors(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.errors = r1;
            return this;
        }

        public Builder list(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.list = r1;
            return this;
        }

        public Builder media_source(String r1) {
            this.media_source = r1;
            return this;
        }

        public Builder network_subtype(String r1) {
            this.network_subtype = r1;
            return this;
        }

        public Builder network_type(String r1) {
            this.network_type = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GoogleConversionResp> r0 = ProtoAdapter.newMessageAdapter(GoogleConversionResp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GoogleConversionResp(String r12, List<String> r13, String r14, String r15, String r16, String r17, String r18, List<String> r19, String r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public GoogleConversionResp(String r2, List<String> r3, String r4, String r5, String r6, String r7, String r8, List<String> r9, String r10, ByteString r11) {
        super(ADAPTER, r11);
        this.code = r2;
        this.errors = Internal.immutableCopyOf("errors", r3);
        this.deeplink = r4;
        this.network_type = r5;
        this.network_subtype = r6;
        this.campaign_id = r7;
        this.media_source = r8;
        this.list = Internal.immutableCopyOf("list", r9);
        this.campaign_name = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GoogleConversionResp) == true) goto L8;
        return false;
    L8:
        GoogleConversionResp r6 = (GoogleConversionResp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.code, r6.code) == false) goto L29;
        if (this.errors.equals(r6.errors) == false) goto L29;
        if (Internal.equals(this.deeplink, r6.deeplink) == false) goto L29;
        if (Internal.equals(this.network_type, r6.network_type) == false) goto L29;
        if (Internal.equals(this.network_subtype, r6.network_subtype) == false) goto L29;
        if (Internal.equals(this.campaign_id, r6.campaign_id) == false) goto L29;
        if (Internal.equals(this.media_source, r6.media_source) == false) goto L29;
        if (this.list.equals(r6.list) == false) goto L29;
        if (Internal.equals(this.campaign_name, r6.campaign_name) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.code;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.errors.hashCode()) * 37;
        String r6 = this.deeplink;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.network_type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.network_subtype;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.campaign_id;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.media_source;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (((r17 + r19) * 37) + this.list.hashCode()) * 37;
        String r21 = this.campaign_name;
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
        r0.code = this.code;
        r0.errors = Internal.copyOf(this.errors);
        r0.deeplink = this.deeplink;
        r0.network_type = this.network_type;
        r0.network_subtype = this.network_subtype;
        r0.campaign_id = this.campaign_id;
        r0.media_source = this.media_source;
        r0.list = Internal.copyOf(this.list);
        r0.campaign_name = this.campaign_name;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
