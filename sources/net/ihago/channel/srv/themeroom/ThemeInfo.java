package net.ihago.channel.srv.themeroom;

import android.os.Parcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes11.dex */
public final class ThemeInfo extends AndroidMessage<ThemeInfo, Builder> {
    public static final ProtoAdapter<ThemeInfo> ADAPTER = null;
    public static final Parcelable.Creator<ThemeInfo> CREATOR = null;
    public static final String DEFAULT_ADD_CNT_ACT_URL = "";
    public static final String DEFAULT_EMOJI_PREVIEW_URL = "";
    public static final String DEFAULT_ENTRANCE_URL = "";
    public static final String DEFAULT_GIFT_PREVIEW_URL = "";
    public static final String DEFAULT_JUMP_URL = "";
    public static final String DEFAULT_LOW_UPGRADE_URL = "";
    public static final String DEFAULT_MIC_BORDER = "";
    public static final String DEFAULT_MIC_BORDER_PREVIEW = "";
    public static final String DEFAULT_NAME = "";
    public static final String DEFAULT_NO_OPEN_TIP = "";
    public static final String DEFAULT_OPEN_TIP = "";
    public static final Integer DEFAULT_THEME_ID = null;
    public static final Integer DEFAULT_THEME_TYPE = null;
    public static final String DEFAULT_UPGRADE_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String add_cnt_act_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 4)
    public final List<String> bg_sounds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 10)
    public final List<String> emoji_imgs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String emoji_preview_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String entrance_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 9)
    public final List<Long> gift_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String gift_preview_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String low_upgrade_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final String mic_border;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = TJ.FLAG_FORCESSE2)
    public final String mic_border_preview;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String no_open_tip;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String open_tip;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer theme_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 21)
    public final Integer theme_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String upgrade_url;

    public static final class Builder extends Message.Builder<ThemeInfo, Builder> {
        public String add_cnt_act_url;
        public List<String> bg_sounds;
        public List<String> emoji_imgs;
        public String emoji_preview_url;
        public String entrance_url;
        public List<Long> gift_ids;
        public String gift_preview_url;
        public String jump_url;
        public String low_upgrade_url;
        public String mic_border;
        public String mic_border_preview;
        public String name;
        public String no_open_tip;
        public String open_tip;
        public int theme_id;
        public int theme_type;
        public String upgrade_url;

        public Builder() {
            this.bg_sounds = Internal.newMutableList();
            this.gift_ids = Internal.newMutableList();
            this.emoji_imgs = Internal.newMutableList();
        }

        public Builder add_cnt_act_url(String r1) {
            this.add_cnt_act_url = r1;
            return this;
        }

        public Builder bg_sounds(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.bg_sounds = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ThemeInfo build() {
            return new ThemeInfo(this, super.buildUnknownFields());
        }

        public Builder emoji_imgs(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.emoji_imgs = r1;
            return this;
        }

        public Builder emoji_preview_url(String r1) {
            this.emoji_preview_url = r1;
            return this;
        }

        public Builder entrance_url(String r1) {
            this.entrance_url = r1;
            return this;
        }

        public Builder gift_ids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.gift_ids = r1;
            return this;
        }

        public Builder gift_preview_url(String r1) {
            this.gift_preview_url = r1;
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder low_upgrade_url(String r1) {
            this.low_upgrade_url = r1;
            return this;
        }

        public Builder mic_border(String r1) {
            this.mic_border = r1;
            return this;
        }

        public Builder mic_border_preview(String r1) {
            this.mic_border_preview = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder no_open_tip(String r1) {
            this.no_open_tip = r1;
            return this;
        }

        public Builder open_tip(String r1) {
            this.open_tip = r1;
            return this;
        }

        public Builder theme_id(Integer r1) {
            this.theme_id = r1.intValue();
            return this;
        }

        public Builder theme_type(Integer r1) {
            this.theme_type = r1.intValue();
            return this;
        }

        public Builder upgrade_url(String r1) {
            this.upgrade_url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ThemeInfo> r0 = ProtoAdapter.newMessageAdapter(ThemeInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_THEME_ID = 0;
        DEFAULT_THEME_TYPE = 0;
    }

    public ThemeInfo(Builder r2, ByteString r3) {
        super(ADAPTER, r3);
        this.theme_id = Integer.valueOf(r2.theme_id);
        this.name = r2.name;
        this.add_cnt_act_url = r2.add_cnt_act_url;
        this.bg_sounds = Internal.immutableCopyOf("bg_sounds", r2.bg_sounds);
        this.no_open_tip = r2.no_open_tip;
        this.open_tip = r2.open_tip;
        this.upgrade_url = r2.upgrade_url;
        this.low_upgrade_url = r2.low_upgrade_url;
        this.gift_ids = Internal.immutableCopyOf("gift_ids", r2.gift_ids);
        this.emoji_imgs = Internal.immutableCopyOf("emoji_imgs", r2.emoji_imgs);
        this.gift_preview_url = r2.gift_preview_url;
        this.emoji_preview_url = r2.emoji_preview_url;
        this.entrance_url = r2.entrance_url;
        this.jump_url = r2.jump_url;
        this.theme_type = Integer.valueOf(r2.theme_type);
        this.mic_border = r2.mic_border;
        this.mic_border_preview = r2.mic_border_preview;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ThemeInfo) == true) goto L8;
        return false;
    L8:
        ThemeInfo r6 = (ThemeInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L45:
        return false;
    L11:
        if (Internal.equals(this.theme_id, r6.theme_id) == false) goto L45;
        if (Internal.equals(this.name, r6.name) == false) goto L45;
        if (Internal.equals(this.add_cnt_act_url, r6.add_cnt_act_url) == false) goto L45;
        if (this.bg_sounds.equals(r6.bg_sounds) == false) goto L45;
        if (Internal.equals(this.no_open_tip, r6.no_open_tip) == false) goto L45;
        if (Internal.equals(this.open_tip, r6.open_tip) == false) goto L45;
        if (Internal.equals(this.upgrade_url, r6.upgrade_url) == false) goto L45;
        if (Internal.equals(this.low_upgrade_url, r6.low_upgrade_url) == false) goto L45;
        if (this.gift_ids.equals(r6.gift_ids) == false) goto L45;
        if (this.emoji_imgs.equals(r6.emoji_imgs) == false) goto L45;
        if (Internal.equals(this.gift_preview_url, r6.gift_preview_url) == false) goto L45;
        if (Internal.equals(this.emoji_preview_url, r6.emoji_preview_url) == false) goto L45;
        if (Internal.equals(this.entrance_url, r6.entrance_url) == false) goto L45;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L45;
        if (Internal.equals(this.theme_type, r6.theme_type) == false) goto L45;
        if (Internal.equals(this.mic_border, r6.mic_border) == false) goto L45;
        if (Internal.equals(this.mic_border_preview, r6.mic_border_preview) == false) goto L45;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L61;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.theme_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.add_cnt_act_url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.bg_sounds.hashCode()) * 37;
        String r12 = this.no_open_tip;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.open_tip;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.upgrade_url;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.low_upgrade_url;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (((((r20 + r22) * 37) + this.gift_ids.hashCode()) * 37) + this.emoji_imgs.hashCode()) * 37;
        String r24 = this.gift_preview_url;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.emoji_preview_url;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.entrance_url;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.jump_url;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Integer r36 = this.theme_type;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        String r39 = this.mic_border;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        String r42 = this.mic_border_preview;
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
        r0.theme_id = this.theme_id.intValue();
        r0.name = this.name;
        r0.add_cnt_act_url = this.add_cnt_act_url;
        r0.bg_sounds = Internal.copyOf(this.bg_sounds);
        r0.no_open_tip = this.no_open_tip;
        r0.open_tip = this.open_tip;
        r0.upgrade_url = this.upgrade_url;
        r0.low_upgrade_url = this.low_upgrade_url;
        r0.gift_ids = Internal.copyOf(this.gift_ids);
        r0.emoji_imgs = Internal.copyOf(this.emoji_imgs);
        r0.gift_preview_url = this.gift_preview_url;
        r0.emoji_preview_url = this.emoji_preview_url;
        r0.entrance_url = this.entrance_url;
        r0.jump_url = this.jump_url;
        r0.theme_type = this.theme_type.intValue();
        r0.mic_border = this.mic_border;
        r0.mic_border_preview = this.mic_border_preview;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
