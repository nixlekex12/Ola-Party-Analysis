package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.api.ConnectionResult;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RoomBgPic2DExtend extends AndroidMessage<RoomBgPic2DExtend, Builder> {
    public static final ProtoAdapter<RoomBgPic2DExtend> ADAPTER = null;
    public static final Parcelable.Creator<RoomBgPic2DExtend> CREATOR = null;
    public static final Long DEFAULT_AVATAR_OFFSET_X = null;
    public static final Long DEFAULT_AVATAR_OFFSET_Y = null;
    public static final String DEFAULT_DISPLAY_ANCHOR_SVGA_URL = "";
    public static final String DEFAULT_DISPLAY_AVATAR_PIC_URL = "";
    public static final Long DEFAULT_DISPLAY_AVATAR_SIZE = null;
    public static final String DEFAULT_DISPLAY_NICKNAME_COLOR = "";
    public static final String DEFAULT_DISPLAY_NICKNAME_PIC_URL = "";
    public static final Long DEFAULT_DISPLAY_NICKNAME_SIZE = null;
    public static final String DEFAULT_DISPLAY_TEXT_COLOR = "";
    public static final String DEFAULT_DISPLAY_TEXT_PIC_URL = "";
    public static final Long DEFAULT_DISPLAY_TEXT_SIZE = null;
    public static final RoomBgPic2DDisplayType DEFAULT_DISPLAY_TYPE = null;
    public static final String DEFAULT_MP4_MD5 = "";
    public static final String DEFAULT_MP4_URL = "";
    public static final String DEFAULT_NEW_MP4_MD5 = "";
    public static final String DEFAULT_NEW_MP4_URL = "";
    public static final String DEFAULT_NEW_WEBP_MD5 = "";
    public static final String DEFAULT_NEW_WEBP_URL = "";
    public static final Long DEFAULT_NICKNAME_OFFSET_X = null;
    public static final Long DEFAULT_NICKNAME_OFFSET_Y = null;
    public static final String DEFAULT_PREVIEW_URL = "";
    public static final ResourceType DEFAULT_RESOURCE_TYPE = null;
    public static final String DEFAULT_SVGA_URL = "";
    public static final Long DEFAULT_TEXT_OFFSET_X = null;
    public static final Long DEFAULT_TEXT_OFFSET_Y = null;
    public static final RoomBgPic2DTheme DEFAULT_THEME = null;
    public static final String DEFAULT_TITLE_COLOR = "";
    public static final String DEFAULT_WEBP_MD5 = "";
    public static final String DEFAULT_WEBP_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _display_type_value;
    private int _resource_type_value;
    private int _theme_value;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.RoomBgPic2DAppStyle#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<RoomBgPic2DAppStyle> app_styles;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = AvailableCode.ERROR_NO_ACTIVITY)
    public final Long avatar_offset_x;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = AvailableCode.USER_IGNORE_PREVIOUS_POPUP)
    public final Long avatar_offset_y;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 17)
    public final String display_anchor_svga_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final String display_avatar_pic_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = AvailableCode.ERROR_ON_ACTIVITY_RESULT)
    public final Long display_avatar_size;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.RoomBgPic2DDisplayElem#ADAPTER", label = WireField.Label.REPEATED, tag = 16)
    public final List<RoomBgPic2DDisplayElem> display_elements;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final String display_nickname_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 23)
    public final String display_nickname_pic_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 18)
    public final Long display_nickname_size;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 21)
    public final String display_text_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 24)
    public final String display_text_pic_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 20)
    public final Long display_text_size;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.RoomBgPic2DDisplayType#ADAPTER", tag = 15)
    public final RoomBgPic2DDisplayType display_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String mp4_md5;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String mp4_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String new_mp4_md5;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String new_mp4_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String new_webp_md5;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String new_webp_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = AvailableCode.APP_IS_BACKGROUND_OR_LOCKED)
    public final Long nickname_offset_x;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = AvailableCode.HMS_IS_SPOOF)
    public final Long nickname_offset_y;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String preview_url;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.ResourceType#ADAPTER", tag = 4)
    public final ResourceType resource_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String svga_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 30)
    public final Long text_offset_x;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final Long text_offset_y;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.RoomBgPic2DTheme#ADAPTER", tag = 3)
    public final RoomBgPic2DTheme theme;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String title_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String webp_md5;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String webp_url;

    public static final class Builder extends Message.Builder<RoomBgPic2DExtend, Builder> {
        private int _display_type_value;
        private int _resource_type_value;
        private int _theme_value;
        public List<RoomBgPic2DAppStyle> app_styles;
        public long avatar_offset_x;
        public long avatar_offset_y;
        public String display_anchor_svga_url;
        public String display_avatar_pic_url;
        public long display_avatar_size;
        public List<RoomBgPic2DDisplayElem> display_elements;
        public String display_nickname_color;
        public String display_nickname_pic_url;
        public long display_nickname_size;
        public String display_text_color;
        public String display_text_pic_url;
        public long display_text_size;
        public RoomBgPic2DDisplayType display_type;
        public String mp4_md5;
        public String mp4_url;
        public String new_mp4_md5;
        public String new_mp4_url;
        public String new_webp_md5;
        public String new_webp_url;
        public long nickname_offset_x;
        public long nickname_offset_y;
        public String preview_url;
        public ResourceType resource_type;
        public String svga_url;
        public long text_offset_x;
        public long text_offset_y;
        public RoomBgPic2DTheme theme;
        public String title_color;
        public String webp_md5;
        public String webp_url;

        public Builder() {
            this.app_styles = Internal.newMutableList();
            this.display_elements = Internal.newMutableList();
        }

        static /* synthetic */ int access$000(Builder r0) {
            return r0._theme_value;
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._theme_value = r1;
            return r1;
        }

        static /* synthetic */ int access$100(Builder r0) {
            return r0._resource_type_value;
        }

        static /* synthetic */ int access$102(Builder r0, int r1) {
            r0._resource_type_value = r1;
            return r1;
        }

        static /* synthetic */ int access$200(Builder r0) {
            return r0._display_type_value;
        }

        static /* synthetic */ int access$202(Builder r0, int r1) {
            r0._display_type_value = r1;
            return r1;
        }

        public Builder app_styles(List<RoomBgPic2DAppStyle> r1) {
            Internal.checkElementsNotNull(r1);
            this.app_styles = r1;
            return this;
        }

        public Builder avatar_offset_x(Long r3) {
            this.avatar_offset_x = r3.longValue();
            return this;
        }

        public Builder avatar_offset_y(Long r3) {
            this.avatar_offset_y = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RoomBgPic2DExtend build() {
            return new RoomBgPic2DExtend(this, super.buildUnknownFields());
        }

        public Builder display_anchor_svga_url(String r1) {
            this.display_anchor_svga_url = r1;
            return this;
        }

        public Builder display_avatar_pic_url(String r1) {
            this.display_avatar_pic_url = r1;
            return this;
        }

        public Builder display_avatar_size(Long r3) {
            this.display_avatar_size = r3.longValue();
            return this;
        }

        public Builder display_elements(List<RoomBgPic2DDisplayElem> r1) {
            Internal.checkElementsNotNull(r1);
            this.display_elements = r1;
            return this;
        }

        public Builder display_nickname_color(String r1) {
            this.display_nickname_color = r1;
            return this;
        }

        public Builder display_nickname_pic_url(String r1) {
            this.display_nickname_pic_url = r1;
            return this;
        }

        public Builder display_nickname_size(Long r3) {
            this.display_nickname_size = r3.longValue();
            return this;
        }

        public Builder display_text_color(String r1) {
            this.display_text_color = r1;
            return this;
        }

        public Builder display_text_pic_url(String r1) {
            this.display_text_pic_url = r1;
            return this;
        }

        public Builder display_text_size(Long r3) {
            this.display_text_size = r3.longValue();
            return this;
        }

        public Builder display_type(RoomBgPic2DDisplayType r2) {
            this.display_type = r2;
            if (r2 == RoomBgPic2DDisplayType.UNRECOGNIZED) goto L5;
            this._display_type_value = r2.getValue();
        L5:
            return this;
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

        public Builder nickname_offset_x(Long r3) {
            this.nickname_offset_x = r3.longValue();
            return this;
        }

        public Builder nickname_offset_y(Long r3) {
            this.nickname_offset_y = r3.longValue();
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

        public Builder text_offset_x(Long r3) {
            this.text_offset_x = r3.longValue();
            return this;
        }

        public Builder text_offset_y(Long r3) {
            this.text_offset_y = r3.longValue();
            return this;
        }

        public Builder theme(RoomBgPic2DTheme r2) {
            this.theme = r2;
            if (r2 == RoomBgPic2DTheme.UNRECOGNIZED) goto L5;
            this._theme_value = r2.getValue();
        L5:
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
        ProtoAdapter<RoomBgPic2DExtend> r0 = ProtoAdapter.newMessageAdapter(RoomBgPic2DExtend.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_THEME = RoomBgPic2DTheme.RoomBgPic2DThemeNormal;
        DEFAULT_RESOURCE_TYPE = ResourceType.ResourceTypeNone;
        DEFAULT_DISPLAY_TYPE = RoomBgPic2DDisplayType.RoomBgPic2DDisplayTypeNormal;
        DEFAULT_DISPLAY_NICKNAME_SIZE = 0L;
        DEFAULT_DISPLAY_TEXT_SIZE = 0L;
        DEFAULT_DISPLAY_AVATAR_SIZE = 0L;
        DEFAULT_AVATAR_OFFSET_X = 0L;
        DEFAULT_AVATAR_OFFSET_Y = 0L;
        DEFAULT_NICKNAME_OFFSET_X = 0L;
        DEFAULT_NICKNAME_OFFSET_Y = 0L;
        DEFAULT_TEXT_OFFSET_X = 0L;
        DEFAULT_TEXT_OFFSET_Y = 0L;
    }

    public RoomBgPic2DExtend(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this._theme_value = DEFAULT_THEME.getValue();
        this._resource_type_value = DEFAULT_RESOURCE_TYPE.getValue();
        this._display_type_value = DEFAULT_DISPLAY_TYPE.getValue();
        this.title_color = r3.title_color;
        this.preview_url = r3.preview_url;
        this.theme = r3.theme;
        this._theme_value = Builder.access$000(r3);
        this.resource_type = r3.resource_type;
        this._resource_type_value = Builder.access$100(r3);
        this.svga_url = r3.svga_url;
        this.mp4_url = r3.mp4_url;
        this.mp4_md5 = r3.mp4_md5;
        this.webp_url = r3.webp_url;
        this.webp_md5 = r3.webp_md5;
        this.app_styles = Internal.immutableCopyOf("app_styles", r3.app_styles);
        this.new_mp4_url = r3.new_mp4_url;
        this.new_mp4_md5 = r3.new_mp4_md5;
        this.new_webp_url = r3.new_webp_url;
        this.new_webp_md5 = r3.new_webp_md5;
        this.display_type = r3.display_type;
        this._display_type_value = Builder.access$200(r3);
        this.display_elements = Internal.immutableCopyOf("display_elements", r3.display_elements);
        this.display_anchor_svga_url = r3.display_anchor_svga_url;
        this.display_nickname_size = Long.valueOf(r3.display_nickname_size);
        this.display_nickname_color = r3.display_nickname_color;
        this.display_text_size = Long.valueOf(r3.display_text_size);
        this.display_text_color = r3.display_text_color;
        this.display_avatar_pic_url = r3.display_avatar_pic_url;
        this.display_nickname_pic_url = r3.display_nickname_pic_url;
        this.display_text_pic_url = r3.display_text_pic_url;
        this.display_avatar_size = Long.valueOf(r3.display_avatar_size);
        this.avatar_offset_x = Long.valueOf(r3.avatar_offset_x);
        this.avatar_offset_y = Long.valueOf(r3.avatar_offset_y);
        this.nickname_offset_x = Long.valueOf(r3.nickname_offset_x);
        this.nickname_offset_y = Long.valueOf(r3.nickname_offset_y);
        this.text_offset_x = Long.valueOf(r3.text_offset_x);
        this.text_offset_y = Long.valueOf(r3.text_offset_y);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomBgPic2DExtend) == true) goto L8;
        return false;
    L8:
        RoomBgPic2DExtend r6 = (RoomBgPic2DExtend) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L79:
        return false;
    L11:
        if (Internal.equals(this.title_color, r6.title_color) == false) goto L79;
        if (Internal.equals(this.preview_url, r6.preview_url) == false) goto L79;
        if (Internal.equals(this.theme, r6.theme) == false) goto L79;
        if (Internal.equals(Integer.valueOf(this._theme_value), Integer.valueOf(r6._theme_value)) == false) goto L79;
        if (Internal.equals(this.resource_type, r6.resource_type) == false) goto L79;
        if (Internal.equals(Integer.valueOf(this._resource_type_value), Integer.valueOf(r6._resource_type_value)) == false) goto L79;
        if (Internal.equals(this.svga_url, r6.svga_url) == false) goto L79;
        if (Internal.equals(this.mp4_url, r6.mp4_url) == false) goto L79;
        if (Internal.equals(this.mp4_md5, r6.mp4_md5) == false) goto L79;
        if (Internal.equals(this.webp_url, r6.webp_url) == false) goto L79;
        if (Internal.equals(this.webp_md5, r6.webp_md5) == false) goto L79;
        if (this.app_styles.equals(r6.app_styles) == false) goto L79;
        if (Internal.equals(this.new_mp4_url, r6.new_mp4_url) == false) goto L79;
        if (Internal.equals(this.new_mp4_md5, r6.new_mp4_md5) == false) goto L79;
        if (Internal.equals(this.new_webp_url, r6.new_webp_url) == false) goto L79;
        if (Internal.equals(this.new_webp_md5, r6.new_webp_md5) == false) goto L79;
        if (Internal.equals(this.display_type, r6.display_type) == false) goto L79;
        if (Internal.equals(Integer.valueOf(this._display_type_value), Integer.valueOf(r6._display_type_value)) == false) goto L79;
        if (this.display_elements.equals(r6.display_elements) == false) goto L79;
        if (Internal.equals(this.display_anchor_svga_url, r6.display_anchor_svga_url) == false) goto L79;
        if (Internal.equals(this.display_nickname_size, r6.display_nickname_size) == false) goto L79;
        if (Internal.equals(this.display_nickname_color, r6.display_nickname_color) == false) goto L79;
        if (Internal.equals(this.display_text_size, r6.display_text_size) == false) goto L79;
        if (Internal.equals(this.display_text_color, r6.display_text_color) == false) goto L79;
        if (Internal.equals(this.display_avatar_pic_url, r6.display_avatar_pic_url) == false) goto L79;
        if (Internal.equals(this.display_nickname_pic_url, r6.display_nickname_pic_url) == false) goto L79;
        if (Internal.equals(this.display_text_pic_url, r6.display_text_pic_url) == false) goto L79;
        if (Internal.equals(this.display_avatar_size, r6.display_avatar_size) == false) goto L79;
        if (Internal.equals(this.avatar_offset_x, r6.avatar_offset_x) == false) goto L79;
        if (Internal.equals(this.avatar_offset_y, r6.avatar_offset_y) == false) goto L79;
        if (Internal.equals(this.nickname_offset_x, r6.nickname_offset_x) == false) goto L79;
        if (Internal.equals(this.nickname_offset_y, r6.nickname_offset_y) == false) goto L79;
        if (Internal.equals(this.text_offset_x, r6.text_offset_x) == false) goto L79;
        if (Internal.equals(this.text_offset_y, r6.text_offset_y) == false) goto L79;
        return true;
    }

    public final int getDisplay_typeValue() {
        return this._display_type_value;
    }

    public final int getResource_typeValue() {
        return this._resource_type_value;
    }

    public final int getThemeValue() {
        return this._theme_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L121;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.title_color;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.preview_url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        RoomBgPic2DTheme r9 = this.theme;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this._theme_value) * 37;
        ResourceType r12 = this.resource_type;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this._resource_type_value) * 37;
        String r15 = this.svga_url;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.mp4_url;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.mp4_md5;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.webp_url;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.webp_md5;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (((r26 + r28) * 37) + this.app_styles.hashCode()) * 37;
        String r30 = this.new_mp4_url;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.new_mp4_md5;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.new_webp_url;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        String r39 = this.new_webp_md5;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        RoomBgPic2DDisplayType r42 = this.display_type;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (((((r41 + r43) * 37) + this._display_type_value) * 37) + this.display_elements.hashCode()) * 37;
        String r45 = this.display_anchor_svga_url;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        Long r48 = this.display_nickname_size;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        String r51 = this.display_nickname_color;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        Long r54 = this.display_text_size;
        if (r54 == null) goto L75;
        int r55 = r54.hashCode();
    L76:
        int r56 = (r53 + r55) * 37;
        String r57 = this.display_text_color;
        if (r57 == null) goto L79;
        int r58 = r57.hashCode();
    L80:
        int r59 = (r56 + r58) * 37;
        String r60 = this.display_avatar_pic_url;
        if (r60 == null) goto L83;
        int r61 = r60.hashCode();
    L84:
        int r62 = (r59 + r61) * 37;
        String r63 = this.display_nickname_pic_url;
        if (r63 == null) goto L87;
        int r64 = r63.hashCode();
    L88:
        int r65 = (r62 + r64) * 37;
        String r66 = this.display_text_pic_url;
        if (r66 == null) goto L91;
        int r67 = r66.hashCode();
    L92:
        int r68 = (r65 + r67) * 37;
        Long r69 = this.display_avatar_size;
        if (r69 == null) goto L95;
        int r70 = r69.hashCode();
    L96:
        int r71 = (r68 + r70) * 37;
        Long r72 = this.avatar_offset_x;
        if (r72 == null) goto L99;
        int r73 = r72.hashCode();
    L100:
        int r74 = (r71 + r73) * 37;
        Long r75 = this.avatar_offset_y;
        if (r75 == null) goto L103;
        int r76 = r75.hashCode();
    L104:
        int r77 = (r74 + r76) * 37;
        Long r78 = this.nickname_offset_x;
        if (r78 == null) goto L107;
        int r79 = r78.hashCode();
    L108:
        int r80 = (r77 + r79) * 37;
        Long r81 = this.nickname_offset_y;
        if (r81 == null) goto L111;
        int r82 = r81.hashCode();
    L112:
        int r83 = (r80 + r82) * 37;
        Long r84 = this.text_offset_x;
        if (r84 == null) goto L115;
        int r85 = r84.hashCode();
    L116:
        int r86 = (r83 + r85) * 37;
        Long r87 = this.text_offset_y;
        if (r87 == null) goto L119;
        r3 = r87.hashCode();
    L119:
        int r88 = r86 + r3;
        this.hashCode = r88;
        return r88;
    L115:
        r85 = 0;
        goto L116
    L111:
        r82 = 0;
        goto L112
    L107:
        r79 = 0;
        goto L108
    L103:
        r76 = 0;
        goto L104
    L99:
        r73 = 0;
        goto L100
    L95:
        r70 = 0;
        goto L96
    L91:
        r67 = 0;
        goto L92
    L87:
        r64 = 0;
        goto L88
    L83:
        r61 = 0;
        goto L84
    L79:
        r58 = 0;
        goto L80
    L75:
        r55 = 0;
        goto L76
    L71:
        r52 = 0;
        goto L72
    L67:
        r49 = 0;
        goto L68
    L63:
        r46 = 0;
        goto L64
    L59:
        r43 = 0;
        goto L60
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
    L121:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.title_color = this.title_color;
        r0.preview_url = this.preview_url;
        r0.theme = this.theme;
        Builder.access$002(r0, this._theme_value);
        r0.resource_type = this.resource_type;
        Builder.access$102(r0, this._resource_type_value);
        r0.svga_url = this.svga_url;
        r0.mp4_url = this.mp4_url;
        r0.mp4_md5 = this.mp4_md5;
        r0.webp_url = this.webp_url;
        r0.webp_md5 = this.webp_md5;
        r0.app_styles = Internal.copyOf(this.app_styles);
        r0.new_mp4_url = this.new_mp4_url;
        r0.new_mp4_md5 = this.new_mp4_md5;
        r0.new_webp_url = this.new_webp_url;
        r0.new_webp_md5 = this.new_webp_md5;
        r0.display_type = this.display_type;
        Builder.access$202(r0, this._display_type_value);
        r0.display_elements = Internal.copyOf(this.display_elements);
        r0.display_anchor_svga_url = this.display_anchor_svga_url;
        r0.display_nickname_size = this.display_nickname_size.longValue();
        r0.display_nickname_color = this.display_nickname_color;
        r0.display_text_size = this.display_text_size.longValue();
        r0.display_text_color = this.display_text_color;
        r0.display_avatar_pic_url = this.display_avatar_pic_url;
        r0.display_nickname_pic_url = this.display_nickname_pic_url;
        r0.display_text_pic_url = this.display_text_pic_url;
        r0.display_avatar_size = this.display_avatar_size.longValue();
        r0.avatar_offset_x = this.avatar_offset_x.longValue();
        r0.avatar_offset_y = this.avatar_offset_y.longValue();
        r0.nickname_offset_x = this.nickname_offset_x.longValue();
        r0.nickname_offset_y = this.nickname_offset_y.longValue();
        r0.text_offset_x = this.text_offset_x.longValue();
        r0.text_offset_y = this.text_offset_y.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
