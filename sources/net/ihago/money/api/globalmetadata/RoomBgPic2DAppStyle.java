package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RoomBgPic2DAppStyle extends AndroidMessage<RoomBgPic2DAppStyle, Builder> {
    public static final ProtoAdapter<RoomBgPic2DAppStyle> ADAPTER = null;
    public static final Parcelable.Creator<RoomBgPic2DAppStyle> CREATOR = null;
    public static final String DEFAULT_APP_NAME = "";
    public static final String DEFAULT_BG_URL = "";
    public static final String DEFAULT_MP4_MD5 = "";
    public static final String DEFAULT_MP4_URL = "";
    public static final String DEFAULT_NEW_MP4_MD5 = "";
    public static final String DEFAULT_NEW_MP4_URL = "";
    public static final String DEFAULT_NEW_WEBP_MD5 = "";
    public static final String DEFAULT_NEW_WEBP_URL = "";
    public static final String DEFAULT_PREVIEW_URL = "";
    public static final ResourceType DEFAULT_RESOURCE_TYPE = null;
    public static final String DEFAULT_SVGA_URL = "";
    public static final String DEFAULT_TITLE_COLOR = "";
    public static final String DEFAULT_WEBP_MD5 = "";
    public static final String DEFAULT_WEBP_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _resource_type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String app_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String bg_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String mp4_md5;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String mp4_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String new_mp4_md5;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String new_mp4_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String new_webp_md5;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String new_webp_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String preview_url;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.ResourceType#ADAPTER", tag = 5)
    public final ResourceType resource_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String svga_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String title_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String webp_md5;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String webp_url;

    public static final class Builder extends Message.Builder<RoomBgPic2DAppStyle, Builder> {
        private int _resource_type_value;
        public String app_name;
        public String bg_url;
        public String mp4_md5;
        public String mp4_url;
        public String new_mp4_md5;
        public String new_mp4_url;
        public String new_webp_md5;
        public String new_webp_url;
        public String preview_url;
        public ResourceType resource_type;
        public String svga_url;
        public String title_color;
        public String webp_md5;
        public String webp_url;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._resource_type_value = r1;
            return r1;
        }

        public Builder app_name(String r1) {
            this.app_name = r1;
            return this;
        }

        public Builder bg_url(String r1) {
            this.bg_url = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RoomBgPic2DAppStyle build() {
            return new RoomBgPic2DAppStyle(this.app_name, this.bg_url, this.title_color, this.preview_url, this.resource_type, this._resource_type_value, this.svga_url, this.mp4_url, this.mp4_md5, this.webp_url, this.webp_md5, this.new_mp4_url, this.new_mp4_md5, this.new_webp_url, this.new_webp_md5, super.buildUnknownFields());
        }

        public Builder mp4_md5(String r1) {
            this.mp4_md5 = r1;
            return this;
        }

        public Builder mp4_url(String r1) {
            this.mp4_url = r1;
            return this;
        }

        public Builder new_mp4_md5(String r1) {
            this.new_mp4_md5 = r1;
            return this;
        }

        public Builder new_mp4_url(String r1) {
            this.new_mp4_url = r1;
            return this;
        }

        public Builder new_webp_md5(String r1) {
            this.new_webp_md5 = r1;
            return this;
        }

        public Builder new_webp_url(String r1) {
            this.new_webp_url = r1;
            return this;
        }

        public Builder preview_url(String r1) {
            this.preview_url = r1;
            return this;
        }

        public Builder resource_type(ResourceType r2) {
            this.resource_type = r2;
            if (r2 == ResourceType.UNRECOGNIZED) goto L5;
            this._resource_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder svga_url(String r1) {
            this.svga_url = r1;
            return this;
        }

        public Builder title_color(String r1) {
            this.title_color = r1;
            return this;
        }

        public Builder webp_md5(String r1) {
            this.webp_md5 = r1;
            return this;
        }

        public Builder webp_url(String r1) {
            this.webp_url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RoomBgPic2DAppStyle> r0 = ProtoAdapter.newMessageAdapter(RoomBgPic2DAppStyle.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RESOURCE_TYPE = ResourceType.ResourceTypeNone;
    }

    public RoomBgPic2DAppStyle(String r18, String r19, String r20, String r21, ResourceType r22, int r23, String r24, String r25, String r26, String r27, String r28, String r29, String r30, String r31, String r32) {
        this(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, ByteString.EMPTY);
    }

    public RoomBgPic2DAppStyle(String r4, String r5, String r6, String r7, ResourceType r8, int r9, String r10, String r11, String r12, String r13, String r14, String r15, String r16, String r17, String r18, ByteString r19) {
        super(ADAPTER, r19);
        DEFAULT_RESOURCE_TYPE.getValue();
        this.app_name = r4;
        this.bg_url = r5;
        this.title_color = r6;
        this.preview_url = r7;
        this.resource_type = r8;
        this._resource_type_value = r9;
        this.svga_url = r10;
        this.mp4_url = r11;
        this.mp4_md5 = r12;
        this.webp_url = r13;
        this.webp_md5 = r14;
        this.new_mp4_url = r15;
        this.new_mp4_md5 = r16;
        this.new_webp_url = r17;
        this.new_webp_md5 = r18;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomBgPic2DAppStyle) == true) goto L8;
        return false;
    L8:
        RoomBgPic2DAppStyle r6 = (RoomBgPic2DAppStyle) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L41:
        return false;
    L11:
        if (Internal.equals(this.app_name, r6.app_name) == false) goto L41;
        if (Internal.equals(this.bg_url, r6.bg_url) == false) goto L41;
        if (Internal.equals(this.title_color, r6.title_color) == false) goto L41;
        if (Internal.equals(this.preview_url, r6.preview_url) == false) goto L41;
        if (Internal.equals(this.resource_type, r6.resource_type) == false) goto L41;
        if (Internal.equals(Integer.valueOf(this._resource_type_value), Integer.valueOf(r6._resource_type_value)) == false) goto L41;
        if (Internal.equals(this.svga_url, r6.svga_url) == false) goto L41;
        if (Internal.equals(this.mp4_url, r6.mp4_url) == false) goto L41;
        if (Internal.equals(this.mp4_md5, r6.mp4_md5) == false) goto L41;
        if (Internal.equals(this.webp_url, r6.webp_url) == false) goto L41;
        if (Internal.equals(this.webp_md5, r6.webp_md5) == false) goto L41;
        if (Internal.equals(this.new_mp4_url, r6.new_mp4_url) == false) goto L41;
        if (Internal.equals(this.new_mp4_md5, r6.new_mp4_md5) == false) goto L41;
        if (Internal.equals(this.new_webp_url, r6.new_webp_url) == false) goto L41;
        if (Internal.equals(this.new_webp_md5, r6.new_webp_md5) == false) goto L41;
        return true;
    }

    public final int getResource_typeValue() {
        return this._resource_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L61;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.app_name;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.bg_url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.title_color;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.preview_url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        ResourceType r15 = this.resource_type;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this._resource_type_value) * 37;
        String r18 = this.svga_url;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.mp4_url;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.mp4_md5;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.webp_url;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.webp_md5;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.new_mp4_url;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.new_mp4_md5;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        String r39 = this.new_webp_url;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        String r42 = this.new_webp_md5;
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
        r0.app_name = this.app_name;
        r0.bg_url = this.bg_url;
        r0.title_color = this.title_color;
        r0.preview_url = this.preview_url;
        r0.resource_type = this.resource_type;
        Builder.access$002(r0, this._resource_type_value);
        r0.svga_url = this.svga_url;
        r0.mp4_url = this.mp4_url;
        r0.mp4_md5 = this.mp4_md5;
        r0.webp_url = this.webp_url;
        r0.webp_md5 = this.webp_md5;
        r0.new_mp4_url = this.new_mp4_url;
        r0.new_mp4_md5 = this.new_mp4_md5;
        r0.new_webp_url = this.new_webp_url;
        r0.new_webp_md5 = this.new_webp_md5;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
