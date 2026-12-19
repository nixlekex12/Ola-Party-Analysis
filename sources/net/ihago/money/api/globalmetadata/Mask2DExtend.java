package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Mask2DExtend extends AndroidMessage<Mask2DExtend, Builder> {
    public static final ProtoAdapter<Mask2DExtend> ADAPTER = null;
    public static final Parcelable.Creator<Mask2DExtend> CREATOR = null;
    public static final String DEFAULT_DYNAMIC_THUMBNAIL_URL = "";
    public static final Long DEFAULT_ID = null;
    public static final String DEFAULT_MD5 = "";
    public static final String DEFAULT_SDK_VERSION = "";
    public static final Long DEFAULT_STATUS = null;
    public static final String DEFAULT_URL_ZIP = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String dynamic_thumbnail_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String md5;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String sdk_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String url_zip;

    public static final class Builder extends Message.Builder<Mask2DExtend, Builder> {
        public String dynamic_thumbnail_url;
        public long id;
        public String md5;
        public String sdk_version;
        public long status;
        public String url_zip;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Mask2DExtend build() {
            return new Mask2DExtend(Long.valueOf(this.id), this.url_zip, this.dynamic_thumbnail_url, this.sdk_version, Long.valueOf(this.status), this.md5, super.buildUnknownFields());
        }

        public Builder dynamic_thumbnail_url(String r1) {
            this.dynamic_thumbnail_url = r1;
            return this;
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder md5(String r1) {
            this.md5 = r1;
            return this;
        }

        public Builder sdk_version(String r1) {
            this.sdk_version = r1;
            return this;
        }

        public Builder status(Long r3) {
            this.status = r3.longValue();
            return this;
        }

        public Builder url_zip(String r1) {
            this.url_zip = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Mask2DExtend> r0 = ProtoAdapter.newMessageAdapter(Mask2DExtend.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_STATUS = 0L;
    }

    public Mask2DExtend(Long r9, String r10, String r11, String r12, Long r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public Mask2DExtend(Long r2, String r3, String r4, String r5, Long r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.id = r2;
        this.url_zip = r3;
        this.dynamic_thumbnail_url = r4;
        this.sdk_version = r5;
        this.status = r6;
        this.md5 = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Mask2DExtend) == true) goto L8;
        return false;
    L8:
        Mask2DExtend r6 = (Mask2DExtend) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L23;
        if (Internal.equals(this.url_zip, r6.url_zip) == false) goto L23;
        if (Internal.equals(this.dynamic_thumbnail_url, r6.dynamic_thumbnail_url) == false) goto L23;
        if (Internal.equals(this.sdk_version, r6.sdk_version) == false) goto L23;
        if (Internal.equals(this.status, r6.status) == false) goto L23;
        if (Internal.equals(this.md5, r6.md5) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.url_zip;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.dynamic_thumbnail_url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.sdk_version;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.status;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.md5;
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
        r0.id = this.id.longValue();
        r0.url_zip = this.url_zip;
        r0.dynamic_thumbnail_url = this.dynamic_thumbnail_url;
        r0.sdk_version = this.sdk_version;
        r0.status = this.status.longValue();
        r0.md5 = this.md5;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
