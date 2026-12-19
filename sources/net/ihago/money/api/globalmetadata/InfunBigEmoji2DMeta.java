package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class InfunBigEmoji2DMeta extends AndroidMessage<InfunBigEmoji2DMeta, Builder> {
    public static final ProtoAdapter<InfunBigEmoji2DMeta> ADAPTER = null;
    public static final Parcelable.Creator<InfunBigEmoji2DMeta> CREATOR = null;
    public static final String DEFAULT_SVGA_FILE_NAME = "";
    public static final String DEFAULT_SVGA_MD5 = "";
    public static final String DEFAULT_SVGA_MD5_ORI = "";
    public static final String DEFAULT_SVGA_URL = "";
    public static final String DEFAULT_SVGA_URL_ORI = "";
    public static final String DEFAULT_THUMBNAIL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String svga_file_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String svga_md5;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String svga_md5_ori;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String svga_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String svga_url_ori;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String thumbnail;

    public static final class Builder extends Message.Builder<InfunBigEmoji2DMeta, Builder> {
        public String svga_file_name;
        public String svga_md5;
        public String svga_md5_ori;
        public String svga_url;
        public String svga_url_ori;
        public String thumbnail;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public InfunBigEmoji2DMeta build() {
            return new InfunBigEmoji2DMeta(this.svga_url, this.svga_md5, this.svga_file_name, this.thumbnail, this.svga_url_ori, this.svga_md5_ori, super.buildUnknownFields());
        }

        public Builder svga_file_name(String r1) {
            this.svga_file_name = r1;
            return this;
        }

        public Builder svga_md5(String r1) {
            this.svga_md5 = r1;
            return this;
        }

        public Builder svga_md5_ori(String r1) {
            this.svga_md5_ori = r1;
            return this;
        }

        public Builder svga_url(String r1) {
            this.svga_url = r1;
            return this;
        }

        public Builder svga_url_ori(String r1) {
            this.svga_url_ori = r1;
            return this;
        }

        public Builder thumbnail(String r1) {
            this.thumbnail = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<InfunBigEmoji2DMeta> r0 = ProtoAdapter.newMessageAdapter(InfunBigEmoji2DMeta.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public InfunBigEmoji2DMeta(String r9, String r10, String r11, String r12, String r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public InfunBigEmoji2DMeta(String r2, String r3, String r4, String r5, String r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.svga_url = r2;
        this.svga_md5 = r3;
        this.svga_file_name = r4;
        this.thumbnail = r5;
        this.svga_url_ori = r6;
        this.svga_md5_ori = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof InfunBigEmoji2DMeta) == true) goto L8;
        return false;
    L8:
        InfunBigEmoji2DMeta r6 = (InfunBigEmoji2DMeta) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.svga_url, r6.svga_url) == false) goto L23;
        if (Internal.equals(this.svga_md5, r6.svga_md5) == false) goto L23;
        if (Internal.equals(this.svga_file_name, r6.svga_file_name) == false) goto L23;
        if (Internal.equals(this.thumbnail, r6.thumbnail) == false) goto L23;
        if (Internal.equals(this.svga_url_ori, r6.svga_url_ori) == false) goto L23;
        if (Internal.equals(this.svga_md5_ori, r6.svga_md5_ori) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.svga_url;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.svga_md5;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.svga_file_name;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.thumbnail;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.svga_url_ori;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.svga_md5_ori;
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
        r0.svga_url = this.svga_url;
        r0.svga_md5 = this.svga_md5;
        r0.svga_file_name = this.svga_file_name;
        r0.thumbnail = this.thumbnail;
        r0.svga_url_ori = this.svga_url_ori;
        r0.svga_md5_ori = this.svga_md5_ori;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
