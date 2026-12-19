package net.ihago.money.api.inshow;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class InshowConf extends AndroidMessage<InshowConf, Builder> {
    public static final ProtoAdapter<InshowConf> ADAPTER = null;
    public static final Parcelable.Creator<InshowConf> CREATOR = null;
    public static final String DEFAULT_BACKGROUND_URL = "";
    public static final String DEFAULT_BACKUP_URL = "";
    public static final ExpireType DEFAULT_EXPIRE_TYPE = null;
    public static final Integer DEFAULT_HEIGHT = null;
    public static final Integer DEFAULT_ID = null;
    public static final InshowType DEFAULT_INSHOW_TYPE = null;
    public static final String DEFAULT_MIRROR_URL = "";
    public static final Boolean DEFAULT_SHAKE = null;
    public static final ShowType DEFAULT_SHOW_TYPE = null;
    public static final String DEFAULT_URI = "";
    public static final String DEFAULT_URL = "";
    public static final String DEFAULT_URL_H5 = "";
    public static final Integer DEFAULT_VALID_SECS = null;
    public static final Integer DEFAULT_WIDTH = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _expire_type_value;
    private int _inshow_type_value;
    private int _show_type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String background_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String backup_url;

    @WireField(adapter = "net.ihago.money.api.inshow.ExpireType#ADAPTER", tag = 8)
    public final ExpireType expire_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer height;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer id;

    @WireField(adapter = "net.ihago.money.api.inshow.InshowType#ADAPTER", tag = 2)
    public final InshowType inshow_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String mirror_url;

    @WireField(adapter = "net.ihago.money.api.inshow.InShowResourceUrl#ADAPTER", label = WireField.Label.REPEATED, tag = 14)
    public final List<InShowResourceUrl> resource_urls;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 15)
    public final Boolean shake;

    @WireField(adapter = "net.ihago.money.api.inshow.ShowType#ADAPTER", tag = 9)
    public final ShowType show_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String uri;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String url_h5;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer valid_secs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer width;

    public static final class Builder extends Message.Builder<InshowConf, Builder> {
        private int _expire_type_value;
        private int _inshow_type_value;
        private int _show_type_value;
        public String background_url;
        public String backup_url;
        public ExpireType expire_type;
        public int height;
        public int id;
        public InshowType inshow_type;
        public String mirror_url;
        public List<InShowResourceUrl> resource_urls;
        public boolean shake;
        public ShowType show_type;
        public String uri;
        public String url;
        public String url_h5;
        public int valid_secs;
        public int width;

        public Builder() {
            this.resource_urls = Internal.newMutableList();
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._inshow_type_value = r1;
            return r1;
        }

        static /* synthetic */ int access$102(Builder r0, int r1) {
            r0._expire_type_value = r1;
            return r1;
        }

        static /* synthetic */ int access$202(Builder r0, int r1) {
            r0._show_type_value = r1;
            return r1;
        }

        public Builder background_url(String r1) {
            this.background_url = r1;
            return this;
        }

        public Builder backup_url(String r1) {
            this.backup_url = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public InshowConf build() {
            return new InshowConf(Integer.valueOf(this.id), this.inshow_type, this._inshow_type_value, Integer.valueOf(this.valid_secs), this.url, Integer.valueOf(this.height), Integer.valueOf(this.width), this.uri, this.expire_type, this._expire_type_value, this.show_type, this._show_type_value, this.mirror_url, this.backup_url, this.background_url, this.url_h5, this.resource_urls, Boolean.valueOf(this.shake), super.buildUnknownFields());
        }

        public Builder expire_type(ExpireType r2) {
            this.expire_type = r2;
            if (r2 == ExpireType.UNRECOGNIZED) goto L5;
            this._expire_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder height(Integer r1) {
            this.height = r1.intValue();
            return this;
        }

        public Builder id(Integer r1) {
            this.id = r1.intValue();
            return this;
        }

        public Builder inshow_type(InshowType r2) {
            this.inshow_type = r2;
            if (r2 == InshowType.UNRECOGNIZED) goto L5;
            this._inshow_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder mirror_url(String r1) {
            this.mirror_url = r1;
            return this;
        }

        public Builder resource_urls(List<InShowResourceUrl> r1) {
            Internal.checkElementsNotNull(r1);
            this.resource_urls = r1;
            return this;
        }

        public Builder shake(Boolean r1) {
            this.shake = r1.booleanValue();
            return this;
        }

        public Builder show_type(ShowType r2) {
            this.show_type = r2;
            if (r2 == ShowType.UNRECOGNIZED) goto L5;
            this._show_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder uri(String r1) {
            this.uri = r1;
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }

        public Builder url_h5(String r1) {
            this.url_h5 = r1;
            return this;
        }

        public Builder valid_secs(Integer r1) {
            this.valid_secs = r1.intValue();
            return this;
        }

        public Builder width(Integer r1) {
            this.width = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<InshowConf> r0 = ProtoAdapter.newMessageAdapter(InshowConf.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0;
        DEFAULT_INSHOW_TYPE = InshowType.NONE;
        DEFAULT_VALID_SECS = 0;
        DEFAULT_HEIGHT = 0;
        DEFAULT_WIDTH = 0;
        DEFAULT_EXPIRE_TYPE = ExpireType.ExpireTypeNone;
        DEFAULT_SHOW_TYPE = ShowType.ShowTypeNone;
        DEFAULT_SHAKE = Boolean.FALSE;
    }

    public InshowConf(Integer r21, InshowType r22, int r23, Integer r24, String r25, Integer r26, Integer r27, String r28, ExpireType r29, int r30, ShowType r31, int r32, String r33, String r34, String r35, String r36, List<InShowResourceUrl> r37, Boolean r38) {
        this(r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, ByteString.EMPTY);
    }

    public InshowConf(Integer r4, InshowType r5, int r6, Integer r7, String r8, Integer r9, Integer r10, String r11, ExpireType r12, int r13, ShowType r14, int r15, String r16, String r17, String r18, String r19, List<InShowResourceUrl> r20, Boolean r21, ByteString r22) {
        super(ADAPTER, r22);
        this._inshow_type_value = DEFAULT_INSHOW_TYPE.getValue();
        this._expire_type_value = DEFAULT_EXPIRE_TYPE.getValue();
        DEFAULT_SHOW_TYPE.getValue();
        this.id = r4;
        this.inshow_type = r5;
        this._inshow_type_value = r6;
        this.valid_secs = r7;
        this.url = r8;
        this.height = r9;
        this.width = r10;
        this.uri = r11;
        this.expire_type = r12;
        this._expire_type_value = r13;
        this.show_type = r14;
        this._show_type_value = r15;
        this.mirror_url = r16;
        this.backup_url = r17;
        this.background_url = r18;
        this.url_h5 = r19;
        this.resource_urls = Internal.immutableCopyOf("resource_urls", r20);
        this.shake = r21;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof InshowConf) == true) goto L8;
        return false;
    L8:
        InshowConf r6 = (InshowConf) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L47:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L47;
        if (Internal.equals(this.inshow_type, r6.inshow_type) == false) goto L47;
        if (Internal.equals(Integer.valueOf(this._inshow_type_value), Integer.valueOf(r6._inshow_type_value)) == false) goto L47;
        if (Internal.equals(this.valid_secs, r6.valid_secs) == false) goto L47;
        if (Internal.equals(this.url, r6.url) == false) goto L47;
        if (Internal.equals(this.height, r6.height) == false) goto L47;
        if (Internal.equals(this.width, r6.width) == false) goto L47;
        if (Internal.equals(this.uri, r6.uri) == false) goto L47;
        if (Internal.equals(this.expire_type, r6.expire_type) == false) goto L47;
        if (Internal.equals(Integer.valueOf(this._expire_type_value), Integer.valueOf(r6._expire_type_value)) == false) goto L47;
        if (Internal.equals(this.show_type, r6.show_type) == false) goto L47;
        if (Internal.equals(Integer.valueOf(this._show_type_value), Integer.valueOf(r6._show_type_value)) == false) goto L47;
        if (Internal.equals(this.mirror_url, r6.mirror_url) == false) goto L47;
        if (Internal.equals(this.backup_url, r6.backup_url) == false) goto L47;
        if (Internal.equals(this.background_url, r6.background_url) == false) goto L47;
        if (Internal.equals(this.url_h5, r6.url_h5) == false) goto L47;
        if (this.resource_urls.equals(r6.resource_urls) == false) goto L47;
        if (Internal.equals(this.shake, r6.shake) == false) goto L47;
        return true;
    }

    public final int getExpire_typeValue() {
        return this._expire_type_value;
    }

    public final int getInshow_typeValue() {
        return this._inshow_type_value;
    }

    public final int getShow_typeValue() {
        return this._show_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L61;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        InshowType r6 = this.inshow_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._inshow_type_value) * 37;
        Integer r9 = this.valid_secs;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.height;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.width;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.uri;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        ExpireType r24 = this.expire_type;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (((r23 + r25) * 37) + this._expire_type_value) * 37;
        ShowType r27 = this.show_type;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (((r26 + r28) * 37) + this._show_type_value) * 37;
        String r30 = this.mirror_url;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.backup_url;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.background_url;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        String r39 = this.url_h5;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (((r38 + r40) * 37) + this.resource_urls.hashCode()) * 37;
        Boolean r42 = this.shake;
        if (r42 == null) goto L59;
        r3 = r42.hashCode();
    L59:
        int r43 = r41 + r3;
        this.hashCode = r43;
        return r43;
    L55:
        r40 = 0;
        goto L56
    L51:
        r37 = 0;
        goto L52
    L47:
        r34 = 0;
        goto L48
    L43:
        r31 = 0;
        goto L44
    L39:
        r28 = 0;
        goto L40
    L35:
        r25 = 0;
        goto L36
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
    L61:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.id = this.id.intValue();
        r0.inshow_type = this.inshow_type;
        Builder.access$002(r0, this._inshow_type_value);
        r0.valid_secs = this.valid_secs.intValue();
        r0.url = this.url;
        r0.height = this.height.intValue();
        r0.width = this.width.intValue();
        r0.uri = this.uri;
        r0.expire_type = this.expire_type;
        Builder.access$102(r0, this._expire_type_value);
        r0.show_type = this.show_type;
        Builder.access$202(r0, this._show_type_value);
        r0.mirror_url = this.mirror_url;
        r0.backup_url = this.backup_url;
        r0.background_url = this.background_url;
        r0.url_h5 = this.url_h5;
        r0.resource_urls = Internal.copyOf(this.resource_urls);
        r0.shake = this.shake.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
