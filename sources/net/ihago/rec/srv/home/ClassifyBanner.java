package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ClassifyBanner extends AndroidMessage<ClassifyBanner, Builder> {
    public static final ProtoAdapter<ClassifyBanner> ADAPTER = null;
    public static final Parcelable.Creator<ClassifyBanner> CREATOR = null;
    public static final String DEFAULT_ACTSVGA = "";
    public static final String DEFAULT_BCOLOR = "";
    public static final String DEFAULT_BDESC = "";
    public static final Long DEFAULT_FLAGS = null;
    public static final String DEFAULT_FLAGSURL = "";
    public static final String DEFAULT_GID = "";
    public static final String DEFAULT_JUMPURI = "";
    public static final ClassifyBannerShowType DEFAULT_NET_IHAGO_REC_SRV_HOME_BANNERSHOWTYPE = null;
    public static final Long DEFAULT_SHOWTYPE = null;
    public static final String DEFAULT_TITLE = "";
    public static final String DEFAULT_URL = "";
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String ActSVGA;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String BColor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String BDesc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long Flags;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String FlagsURL;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String GID;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String JumpUri;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long ShowType;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String Title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String URL;
    private boolean __isDefaultInstance;
    private int _net_ihago_rec_srv_home_BannerShowType_value;

    @WireField(adapter = "net.ihago.rec.srv.home.ClassifyBannerShowType#ADAPTER", tag = 9)
    public final ClassifyBannerShowType net_ihago_rec_srv_home_BannerShowType;

    public static final class Builder extends Message.Builder<ClassifyBanner, Builder> {
        public String ActSVGA;
        public String BColor;
        public String BDesc;
        public long Flags;
        public String FlagsURL;
        public String GID;
        public String JumpUri;
        public long ShowType;
        public String Title;
        public String URL;
        private int _net_ihago_rec_srv_home_BannerShowType_value;
        public ClassifyBannerShowType net_ihago_rec_srv_home_BannerShowType;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._net_ihago_rec_srv_home_BannerShowType_value = r1;
            return r1;
        }

        public Builder ActSVGA(String r1) {
            this.ActSVGA = r1;
            return this;
        }

        public Builder BColor(String r1) {
            this.BColor = r1;
            return this;
        }

        public Builder BDesc(String r1) {
            this.BDesc = r1;
            return this;
        }

        public Builder Flags(Long r3) {
            this.Flags = r3.longValue();
            return this;
        }

        public Builder FlagsURL(String r1) {
            this.FlagsURL = r1;
            return this;
        }

        public Builder GID(String r1) {
            this.GID = r1;
            return this;
        }

        public Builder JumpUri(String r1) {
            this.JumpUri = r1;
            return this;
        }

        public Builder ShowType(Long r3) {
            this.ShowType = r3.longValue();
            return this;
        }

        public Builder Title(String r1) {
            this.Title = r1;
            return this;
        }

        public Builder URL(String r1) {
            this.URL = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ClassifyBanner build() {
            return new ClassifyBanner(this.GID, this.Title, this.BColor, this.BDesc, this.URL, Long.valueOf(this.ShowType), this.JumpUri, this.ActSVGA, this.net_ihago_rec_srv_home_BannerShowType, this._net_ihago_rec_srv_home_BannerShowType_value, Long.valueOf(this.Flags), this.FlagsURL, super.buildUnknownFields());
        }

        public Builder net_ihago_rec_srv_home_BannerShowType(ClassifyBannerShowType r2) {
            this.net_ihago_rec_srv_home_BannerShowType = r2;
            if (r2 == ClassifyBannerShowType.UNRECOGNIZED) goto L5;
            this._net_ihago_rec_srv_home_BannerShowType_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<ClassifyBanner> r0 = ProtoAdapter.newMessageAdapter(ClassifyBanner.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SHOWTYPE = 0L;
        DEFAULT_NET_IHAGO_REC_SRV_HOME_BANNERSHOWTYPE = ClassifyBannerShowType.NoneShowType;
        DEFAULT_FLAGS = 0L;
    }

    public ClassifyBanner(String r15, String r16, String r17, String r18, String r19, Long r20, String r21, String r22, ClassifyBannerShowType r23, int r24, Long r25, String r26) {
        this(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, ByteString.EMPTY);
    }

    public ClassifyBanner(String r2, String r3, String r4, String r5, String r6, Long r7, String r8, String r9, ClassifyBannerShowType r10, int r11, Long r12, String r13, ByteString r14) {
        super(ADAPTER, r14);
        DEFAULT_NET_IHAGO_REC_SRV_HOME_BANNERSHOWTYPE.getValue();
        this.GID = r2;
        this.Title = r3;
        this.BColor = r4;
        this.BDesc = r5;
        this.URL = r6;
        this.ShowType = r7;
        this.JumpUri = r8;
        this.ActSVGA = r9;
        this.net_ihago_rec_srv_home_BannerShowType = r10;
        this._net_ihago_rec_srv_home_BannerShowType_value = r11;
        this.Flags = r12;
        this.FlagsURL = r13;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ClassifyBanner) == true) goto L8;
        return false;
    L8:
        ClassifyBanner r6 = (ClassifyBanner) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L35:
        return false;
    L11:
        if (Internal.equals(this.GID, r6.GID) == false) goto L35;
        if (Internal.equals(this.Title, r6.Title) == false) goto L35;
        if (Internal.equals(this.BColor, r6.BColor) == false) goto L35;
        if (Internal.equals(this.BDesc, r6.BDesc) == false) goto L35;
        if (Internal.equals(this.URL, r6.URL) == false) goto L35;
        if (Internal.equals(this.ShowType, r6.ShowType) == false) goto L35;
        if (Internal.equals(this.JumpUri, r6.JumpUri) == false) goto L35;
        if (Internal.equals(this.ActSVGA, r6.ActSVGA) == false) goto L35;
        if (Internal.equals(this.net_ihago_rec_srv_home_BannerShowType, r6.net_ihago_rec_srv_home_BannerShowType) == false) goto L35;
        if (Internal.equals(Integer.valueOf(this._net_ihago_rec_srv_home_BannerShowType_value), Integer.valueOf(r6._net_ihago_rec_srv_home_BannerShowType_value)) == false) goto L35;
        if (Internal.equals(this.Flags, r6.Flags) == false) goto L35;
        if (Internal.equals(this.FlagsURL, r6.FlagsURL) == false) goto L35;
        return true;
    }

    public final int getNet_ihago_rec_srv_home_BannerShowTypeValue() {
        return this._net_ihago_rec_srv_home_BannerShowType_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L49;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.GID;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.Title;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.BColor;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.BDesc;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.URL;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.ShowType;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.JumpUri;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.ActSVGA;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        ClassifyBannerShowType r27 = this.net_ihago_rec_srv_home_BannerShowType;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (((r26 + r28) * 37) + this._net_ihago_rec_srv_home_BannerShowType_value) * 37;
        Long r30 = this.Flags;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.FlagsURL;
        if (r33 == null) goto L47;
        r3 = r33.hashCode();
    L47:
        int r34 = r32 + r3;
        this.hashCode = r34;
        return r34;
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
    L49:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.GID = this.GID;
        r0.Title = this.Title;
        r0.BColor = this.BColor;
        r0.BDesc = this.BDesc;
        r0.URL = this.URL;
        r0.ShowType = this.ShowType.longValue();
        r0.JumpUri = this.JumpUri;
        r0.ActSVGA = this.ActSVGA;
        r0.net_ihago_rec_srv_home_BannerShowType = this.net_ihago_rec_srv_home_BannerShowType;
        Builder.access$002(r0, this._net_ihago_rec_srv_home_BannerShowType_value);
        r0.Flags = this.Flags.longValue();
        r0.FlagsURL = this.FlagsURL;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
