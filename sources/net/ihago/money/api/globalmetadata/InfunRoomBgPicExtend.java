package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.alibaba.sdk.android.oss_android_sdk.BuildConfig;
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
public final class InfunRoomBgPicExtend extends AndroidMessage<InfunRoomBgPicExtend, Builder> {
    public static final ProtoAdapter<InfunRoomBgPicExtend> ADAPTER = null;
    public static final Parcelable.Creator<InfunRoomBgPicExtend> CREATOR = null;
    public static final Long DEFAULT_AVATAR_OFFSET_X = null;
    public static final Long DEFAULT_AVATAR_OFFSET_Y = null;
    public static final String DEFAULT_DISPLAY_AVATAR_PIC_URL = "";
    public static final Long DEFAULT_DISPLAY_AVATAR_SIZE = null;
    public static final String DEFAULT_DISPLAY_NICKNAME_COLOR = "";
    public static final String DEFAULT_DISPLAY_NICKNAME_PIC_URL = "";
    public static final Long DEFAULT_DISPLAY_NICKNAME_SIZE = null;
    public static final String DEFAULT_DISPLAY_TEXT_COLOR = "";
    public static final String DEFAULT_DISPLAY_TEXT_PIC_URL = "";
    public static final Long DEFAULT_DISPLAY_TEXT_SIZE = null;
    public static final RoomBgPic2DDisplayType DEFAULT_DISPLAY_TYPE = null;
    public static final Long DEFAULT_NICKNAME_OFFSET_X = null;
    public static final Long DEFAULT_NICKNAME_OFFSET_Y = null;
    public static final ScopeTypeInfun DEFAULT_SCOPE = null;
    public static final Long DEFAULT_TEXT_OFFSET_X = null;
    public static final Long DEFAULT_TEXT_OFFSET_Y = null;
    public static final RoomBgPic2DTheme DEFAULT_THEME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _display_type_value;
    private int _scope_value;
    private int _theme_value;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.RoomBgPic2DAppStyle#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<RoomBgPic2DAppStyle> app_styles;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = AvailableCode.ERROR_NO_ACTIVITY)
    public final Long avatar_offset_x;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = AvailableCode.USER_IGNORE_PREVIOUS_POPUP)
    public final Long avatar_offset_y;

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

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = AvailableCode.APP_IS_BACKGROUND_OR_LOCKED)
    public final Long nickname_offset_x;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = AvailableCode.HMS_IS_SPOOF)
    public final Long nickname_offset_y;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.RoomBgPicTag#ADAPTER", label = WireField.Label.REPEATED, tag = 50)
    public final List<RoomBgPicTag> room_bg_pic_tags;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.ScopeTypeInfun#ADAPTER", tag = BuildConfig.VERSION_CODE)
    public final ScopeTypeInfun scope;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 30)
    public final Long text_offset_x;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final Long text_offset_y;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.RoomBgPic2DTheme#ADAPTER", tag = 3)
    public final RoomBgPic2DTheme theme;

    public static final class Builder extends Message.Builder<InfunRoomBgPicExtend, Builder> {
        private int _display_type_value;
        private int _scope_value;
        private int _theme_value;
        public List<RoomBgPic2DAppStyle> app_styles;
        public long avatar_offset_x;
        public long avatar_offset_y;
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
        public long nickname_offset_x;
        public long nickname_offset_y;
        public List<RoomBgPicTag> room_bg_pic_tags;
        public ScopeTypeInfun scope;
        public long text_offset_x;
        public long text_offset_y;
        public RoomBgPic2DTheme theme;

        public Builder() {
            this.app_styles = Internal.newMutableList();
            this.display_elements = Internal.newMutableList();
            this.room_bg_pic_tags = Internal.newMutableList();
        }

        static /* synthetic */ int access$000(Builder r0) {
            return r0._theme_value;
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._theme_value = r1;
            return r1;
        }

        static /* synthetic */ int access$100(Builder r0) {
            return r0._display_type_value;
        }

        static /* synthetic */ int access$102(Builder r0, int r1) {
            r0._display_type_value = r1;
            return r1;
        }

        static /* synthetic */ int access$200(Builder r0) {
            return r0._scope_value;
        }

        static /* synthetic */ int access$202(Builder r0, int r1) {
            r0._scope_value = r1;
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
        public InfunRoomBgPicExtend build() {
            return new InfunRoomBgPicExtend(this, super.buildUnknownFields());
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

        public Builder nickname_offset_x(Long r3) {
            this.nickname_offset_x = r3.longValue();
            return this;
        }

        public Builder nickname_offset_y(Long r3) {
            this.nickname_offset_y = r3.longValue();
            return this;
        }

        public Builder room_bg_pic_tags(List<RoomBgPicTag> r1) {
            Internal.checkElementsNotNull(r1);
            this.room_bg_pic_tags = r1;
            return this;
        }

        public Builder scope(ScopeTypeInfun r2) {
            this.scope = r2;
            if (r2 == ScopeTypeInfun.UNRECOGNIZED) goto L5;
            this._scope_value = r2.getValue();
        L5:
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
    }

    static {
        ProtoAdapter<InfunRoomBgPicExtend> r0 = ProtoAdapter.newMessageAdapter(InfunRoomBgPicExtend.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_THEME = RoomBgPic2DTheme.RoomBgPic2DThemeNormal;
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
        DEFAULT_SCOPE = ScopeTypeInfun.ScopeTypeInfunNone;
    }

    public InfunRoomBgPicExtend(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this._theme_value = DEFAULT_THEME.getValue();
        this._display_type_value = DEFAULT_DISPLAY_TYPE.getValue();
        this._scope_value = DEFAULT_SCOPE.getValue();
        this.theme = r3.theme;
        this._theme_value = Builder.access$000(r3);
        this.app_styles = Internal.immutableCopyOf("app_styles", r3.app_styles);
        this.display_type = r3.display_type;
        this._display_type_value = Builder.access$100(r3);
        this.display_elements = Internal.immutableCopyOf("display_elements", r3.display_elements);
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
        this.scope = r3.scope;
        this._scope_value = Builder.access$200(r3);
        this.room_bg_pic_tags = Internal.immutableCopyOf("room_bg_pic_tags", r3.room_bg_pic_tags);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof InfunRoomBgPicExtend) == true) goto L8;
        return false;
    L8:
        InfunRoomBgPicExtend r6 = (InfunRoomBgPicExtend) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L57:
        return false;
    L11:
        if (Internal.equals(this.theme, r6.theme) == false) goto L57;
        if (Internal.equals(Integer.valueOf(this._theme_value), Integer.valueOf(r6._theme_value)) == false) goto L57;
        if (this.app_styles.equals(r6.app_styles) == false) goto L57;
        if (Internal.equals(this.display_type, r6.display_type) == false) goto L57;
        if (Internal.equals(Integer.valueOf(this._display_type_value), Integer.valueOf(r6._display_type_value)) == false) goto L57;
        if (this.display_elements.equals(r6.display_elements) == false) goto L57;
        if (Internal.equals(this.display_nickname_size, r6.display_nickname_size) == false) goto L57;
        if (Internal.equals(this.display_nickname_color, r6.display_nickname_color) == false) goto L57;
        if (Internal.equals(this.display_text_size, r6.display_text_size) == false) goto L57;
        if (Internal.equals(this.display_text_color, r6.display_text_color) == false) goto L57;
        if (Internal.equals(this.display_avatar_pic_url, r6.display_avatar_pic_url) == false) goto L57;
        if (Internal.equals(this.display_nickname_pic_url, r6.display_nickname_pic_url) == false) goto L57;
        if (Internal.equals(this.display_text_pic_url, r6.display_text_pic_url) == false) goto L57;
        if (Internal.equals(this.display_avatar_size, r6.display_avatar_size) == false) goto L57;
        if (Internal.equals(this.avatar_offset_x, r6.avatar_offset_x) == false) goto L57;
        if (Internal.equals(this.avatar_offset_y, r6.avatar_offset_y) == false) goto L57;
        if (Internal.equals(this.nickname_offset_x, r6.nickname_offset_x) == false) goto L57;
        if (Internal.equals(this.nickname_offset_y, r6.nickname_offset_y) == false) goto L57;
        if (Internal.equals(this.text_offset_x, r6.text_offset_x) == false) goto L57;
        if (Internal.equals(this.text_offset_y, r6.text_offset_y) == false) goto L57;
        if (Internal.equals(this.scope, r6.scope) == false) goto L57;
        if (Internal.equals(Integer.valueOf(this._scope_value), Integer.valueOf(r6._scope_value)) == false) goto L57;
        if (this.room_bg_pic_tags.equals(r6.room_bg_pic_tags) == false) goto L57;
        return true;
    }

    public final int getDisplay_typeValue() {
        return this._display_type_value;
    }

    public final int getScopeValue() {
        return this._scope_value;
    }

    public final int getThemeValue() {
        return this._theme_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L73;
        int r1 = unknownFields().hashCode() * 37;
        RoomBgPic2DTheme r2 = this.theme;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((((r1 + r4) * 37) + this._theme_value) * 37) + this.app_styles.hashCode()) * 37;
        RoomBgPic2DDisplayType r6 = this.display_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((((r5 + r7) * 37) + this._display_type_value) * 37) + this.display_elements.hashCode()) * 37;
        Long r9 = this.display_nickname_size;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.display_nickname_color;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.display_text_size;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.display_text_color;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.display_avatar_pic_url;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.display_nickname_pic_url;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.display_text_pic_url;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.display_avatar_size;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Long r33 = this.avatar_offset_x;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Long r36 = this.avatar_offset_y;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Long r39 = this.nickname_offset_x;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Long r42 = this.nickname_offset_y;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        Long r45 = this.text_offset_x;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        Long r48 = this.text_offset_y;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        ScopeTypeInfun r51 = this.scope;
        if (r51 == null) goto L71;
        r3 = r51.hashCode();
    L71:
        int r52 = ((((r50 + r3) * 37) + this._scope_value) * 37) + this.room_bg_pic_tags.hashCode();
        this.hashCode = r52;
        return r52;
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
    L73:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.theme = this.theme;
        Builder.access$002(r0, this._theme_value);
        r0.app_styles = Internal.copyOf(this.app_styles);
        r0.display_type = this.display_type;
        Builder.access$102(r0, this._display_type_value);
        r0.display_elements = Internal.copyOf(this.display_elements);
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
        r0.scope = this.scope;
        Builder.access$202(r0, this._scope_value);
        r0.room_bg_pic_tags = Internal.copyOf(this.room_bg_pic_tags);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
