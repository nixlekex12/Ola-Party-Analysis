package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ThemeRoomCard2DOtherConf extends AndroidMessage<ThemeRoomCard2DOtherConf, Builder> {
    public static final ProtoAdapter<ThemeRoomCard2DOtherConf> ADAPTER = null;
    public static final Parcelable.Creator<ThemeRoomCard2DOtherConf> CREATOR = null;
    public static final String DEFAULT_BG_IMG = "";
    public static final String DEFAULT_BTN_JUMP_URL = "";
    public static final String DEFAULT_COLOR_AFTER = "";
    public static final String DEFAULT_COLOR_BEFORE = "";
    public static final String DEFAULT_ENTRANCE_URL = "";
    public static final String DEFAULT_H5_JUMP_URL = "";
    public static final Long DEFAULT_HOT_TAG_LIMIT = null;
    public static final String DEFAULT_ICON = "";
    public static final Long DEFAULT_NEW_OPEN_LIMIT = null;
    public static final String DEFAULT_OPEN_THEME_AVATAR = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 55)
    public final String bg_img;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 51)
    public final String btn_jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 57)
    public final String color_after;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 56)
    public final String color_before;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 52)
    public final String entrance_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 53)
    public final String h5_jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 59)
    public final Long hot_tag_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 54)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 58)
    public final Long new_open_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 50)
    public final String open_theme_avatar;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.ThemeRoomCard2DOtherConf$multiLanguage#ADAPTER", tag = 61)
    public final multiLanguage open_theme_btn;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.ThemeRoomCard2DOtherConf$multiLanguage#ADAPTER", tag = 60)
    public final multiLanguage open_theme_content;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.ThemeRoomCard2DOtherConf$multiLanguage#ADAPTER", tag = 62)
    public final multiLanguage toast_no_count;

    public static final class Builder extends Message.Builder<ThemeRoomCard2DOtherConf, Builder> {
        public String bg_img;
        public String btn_jump_url;
        public String color_after;
        public String color_before;
        public String entrance_url;
        public String h5_jump_url;
        public long hot_tag_limit;
        public String icon;
        public long new_open_limit;
        public String open_theme_avatar;
        public multiLanguage open_theme_btn;
        public multiLanguage open_theme_content;
        public multiLanguage toast_no_count;

        public Builder() {
        }

        public Builder bg_img(String r1) {
            this.bg_img = r1;
            return this;
        }

        public Builder btn_jump_url(String r1) {
            this.btn_jump_url = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ThemeRoomCard2DOtherConf build() {
            return new ThemeRoomCard2DOtherConf(this.open_theme_avatar, this.btn_jump_url, this.entrance_url, this.h5_jump_url, this.icon, this.bg_img, this.color_before, this.color_after, Long.valueOf(this.new_open_limit), Long.valueOf(this.hot_tag_limit), this.open_theme_content, this.open_theme_btn, this.toast_no_count, super.buildUnknownFields());
        }

        public Builder color_after(String r1) {
            this.color_after = r1;
            return this;
        }

        public Builder color_before(String r1) {
            this.color_before = r1;
            return this;
        }

        public Builder entrance_url(String r1) {
            this.entrance_url = r1;
            return this;
        }

        public Builder h5_jump_url(String r1) {
            this.h5_jump_url = r1;
            return this;
        }

        public Builder hot_tag_limit(Long r3) {
            this.hot_tag_limit = r3.longValue();
            return this;
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder new_open_limit(Long r3) {
            this.new_open_limit = r3.longValue();
            return this;
        }

        public Builder open_theme_avatar(String r1) {
            this.open_theme_avatar = r1;
            return this;
        }

        public Builder open_theme_btn(multiLanguage r1) {
            this.open_theme_btn = r1;
            return this;
        }

        public Builder open_theme_content(multiLanguage r1) {
            this.open_theme_content = r1;
            return this;
        }

        public Builder toast_no_count(multiLanguage r1) {
            this.toast_no_count = r1;
            return this;
        }
    }

    public static final class multiLanguage extends AndroidMessage<multiLanguage, Builder> {
        public static final ProtoAdapter<multiLanguage> ADAPTER = null;
        public static final Parcelable.Creator<multiLanguage> CREATOR = null;
        public static final String DEFAULT_NAME = "";
        private static final long serialVersionUID = 0;
        private boolean __isDefaultInstance;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
        public final Map<String, String> lan_texts;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
        public final String name;

        public static final class Builder extends Message.Builder<multiLanguage, Builder> {
            public Map<String, String> lan_texts;
            public String name;

            public Builder() {
                this.lan_texts = Internal.newMutableMap();
            }

            @Override // com.squareup.wire.Message.Builder
            public /* bridge */ /* synthetic */ Message build() {
                return build();
            }

            @Override // com.squareup.wire.Message.Builder
            public multiLanguage build() {
                return new multiLanguage(this.name, this.lan_texts, super.buildUnknownFields());
            }

            public Builder lan_texts(Map<String, String> r1) {
                Internal.checkElementsNotNull(r1);
                this.lan_texts = r1;
                return this;
            }

            public Builder name(String r1) {
                this.name = r1;
                return this;
            }
        }

        static {
            ProtoAdapter<multiLanguage> r0 = ProtoAdapter.newMessageAdapter(multiLanguage.class);
            ADAPTER = r0;
            CREATOR = AndroidMessage.newCreator(r0);
        }

        public multiLanguage(String r2, Map<String, String> r3) {
            this(r2, r3, ByteString.EMPTY);
        }

        public multiLanguage(String r2, Map<String, String> r3, ByteString r4) {
            super(ADAPTER, r4);
            this.name = r2;
            this.lan_texts = Internal.immutableCopyOf("lan_texts", r3);
        }

        public final boolean __isDefaultInstance() {
            return this.__isDefaultInstance;
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof multiLanguage) == true) goto L8;
            return false;
        L8:
            multiLanguage r6 = (multiLanguage) r5;
            if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
        L15:
            return false;
        L11:
            if (Internal.equals(this.name, r6.name) == false) goto L15;
            if (this.lan_texts.equals(r6.lan_texts) == false) goto L15;
            return true;
        }

        public int hashCode() {
            int r0 = this.hashCode;
            if (r0 != 0) goto L10;
            int r1 = unknownFields().hashCode() * 37;
            String r2 = this.name;
            if (r2 == null) goto L7;
            int r3 = r2.hashCode();
        L8:
            int r4 = ((r1 + r3) * 37) + this.lan_texts.hashCode();
            this.hashCode = r4;
            return r4;
        L7:
            r3 = 0;
            goto L8
        L10:
            return r0;
        }

        @Override // com.squareup.wire.Message
        public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
            return newBuilder();
        }

        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder r0 = new Builder();
            r0.name = this.name;
            r0.lan_texts = Internal.copyOf(this.lan_texts);
            r0.addUnknownFields(unknownFields());
            return r0;
        }
    }

    static {
        ProtoAdapter<ThemeRoomCard2DOtherConf> r0 = ProtoAdapter.newMessageAdapter(ThemeRoomCard2DOtherConf.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_NEW_OPEN_LIMIT = 0L;
        DEFAULT_HOT_TAG_LIMIT = 0L;
    }

    public ThemeRoomCard2DOtherConf(String r16, String r17, String r18, String r19, String r20, String r21, String r22, String r23, Long r24, Long r25, multiLanguage r26, multiLanguage r27, multiLanguage r28) {
        this(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, ByteString.EMPTY);
    }

    public ThemeRoomCard2DOtherConf(String r2, String r3, String r4, String r5, String r6, String r7, String r8, String r9, Long r10, Long r11, multiLanguage r12, multiLanguage r13, multiLanguage r14, ByteString r15) {
        super(ADAPTER, r15);
        this.open_theme_avatar = r2;
        this.btn_jump_url = r3;
        this.entrance_url = r4;
        this.h5_jump_url = r5;
        this.icon = r6;
        this.bg_img = r7;
        this.color_before = r8;
        this.color_after = r9;
        this.new_open_limit = r10;
        this.hot_tag_limit = r11;
        this.open_theme_content = r12;
        this.open_theme_btn = r13;
        this.toast_no_count = r14;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ThemeRoomCard2DOtherConf) == true) goto L8;
        return false;
    L8:
        ThemeRoomCard2DOtherConf r6 = (ThemeRoomCard2DOtherConf) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L37:
        return false;
    L11:
        if (Internal.equals(this.open_theme_avatar, r6.open_theme_avatar) == false) goto L37;
        if (Internal.equals(this.btn_jump_url, r6.btn_jump_url) == false) goto L37;
        if (Internal.equals(this.entrance_url, r6.entrance_url) == false) goto L37;
        if (Internal.equals(this.h5_jump_url, r6.h5_jump_url) == false) goto L37;
        if (Internal.equals(this.icon, r6.icon) == false) goto L37;
        if (Internal.equals(this.bg_img, r6.bg_img) == false) goto L37;
        if (Internal.equals(this.color_before, r6.color_before) == false) goto L37;
        if (Internal.equals(this.color_after, r6.color_after) == false) goto L37;
        if (Internal.equals(this.new_open_limit, r6.new_open_limit) == false) goto L37;
        if (Internal.equals(this.hot_tag_limit, r6.hot_tag_limit) == false) goto L37;
        if (Internal.equals(this.open_theme_content, r6.open_theme_content) == false) goto L37;
        if (Internal.equals(this.open_theme_btn, r6.open_theme_btn) == false) goto L37;
        if (Internal.equals(this.toast_no_count, r6.toast_no_count) == false) goto L37;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L57;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.open_theme_avatar;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.btn_jump_url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.entrance_url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.h5_jump_url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.icon;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.bg_img;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.color_before;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.color_after;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.new_open_limit;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.hot_tag_limit;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        multiLanguage r33 = this.open_theme_content;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        multiLanguage r36 = this.open_theme_btn;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        multiLanguage r39 = this.toast_no_count;
        if (r39 == null) goto L55;
        r3 = r39.hashCode();
    L55:
        int r40 = r38 + r3;
        this.hashCode = r40;
        return r40;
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
    L57:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.open_theme_avatar = this.open_theme_avatar;
        r0.btn_jump_url = this.btn_jump_url;
        r0.entrance_url = this.entrance_url;
        r0.h5_jump_url = this.h5_jump_url;
        r0.icon = this.icon;
        r0.bg_img = this.bg_img;
        r0.color_before = this.color_before;
        r0.color_after = this.color_after;
        r0.new_open_limit = this.new_open_limit.longValue();
        r0.hot_tag_limit = this.hot_tag_limit.longValue();
        r0.open_theme_content = this.open_theme_content;
        r0.open_theme_btn = this.open_theme_btn;
        r0.toast_no_count = this.toast_no_count;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
