package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class NewUgcTagAndPostReq extends AndroidMessage<NewUgcTagAndPostReq, Builder> {
    public static final ProtoAdapter<NewUgcTagAndPostReq> ADAPTER = null;
    public static final Parcelable.Creator<NewUgcTagAndPostReq> CREATOR = null;
    public static final String DEFAULT_COUNTRYCODE = "";
    public static final String DEFAULT_IMAGE = "";
    public static final String DEFAULT_NAMESPACE = "";
    public static final String DEFAULT_POSTTEXT = "";
    public static final String DEFAULT_TAGNAME = "";
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String CountryCode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String Image;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String namespace;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String postText;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String tagName;

    public static final class Builder extends Message.Builder<NewUgcTagAndPostReq, Builder> {
        public String CountryCode;
        public String Image;
        public String namespace;
        public String postText;
        public String tagName;

        public Builder() {
        }

        public Builder CountryCode(String r1) {
            this.CountryCode = r1;
            return this;
        }

        public Builder Image(String r1) {
            this.Image = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NewUgcTagAndPostReq build() {
            return new NewUgcTagAndPostReq(this.tagName, this.Image, this.postText, this.CountryCode, this.namespace, super.buildUnknownFields());
        }

        public Builder namespace(String r1) {
            this.namespace = r1;
            return this;
        }

        public Builder postText(String r1) {
            this.postText = r1;
            return this;
        }

        public Builder tagName(String r1) {
            this.tagName = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<NewUgcTagAndPostReq> r0 = ProtoAdapter.newMessageAdapter(NewUgcTagAndPostReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public NewUgcTagAndPostReq(String r8, String r9, String r10, String r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public NewUgcTagAndPostReq(String r2, String r3, String r4, String r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.tagName = r2;
        this.Image = r3;
        this.postText = r4;
        this.CountryCode = r5;
        this.namespace = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NewUgcTagAndPostReq) == true) goto L8;
        return false;
    L8:
        NewUgcTagAndPostReq r6 = (NewUgcTagAndPostReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.tagName, r6.tagName) == false) goto L21;
        if (Internal.equals(this.Image, r6.Image) == false) goto L21;
        if (Internal.equals(this.postText, r6.postText) == false) goto L21;
        if (Internal.equals(this.CountryCode, r6.CountryCode) == false) goto L21;
        if (Internal.equals(this.namespace, r6.namespace) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.tagName;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.Image;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.postText;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.CountryCode;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.namespace;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.tagName = this.tagName;
        r0.Image = this.Image;
        r0.postText = this.postText;
        r0.CountryCode = this.CountryCode;
        r0.namespace = this.namespace;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
