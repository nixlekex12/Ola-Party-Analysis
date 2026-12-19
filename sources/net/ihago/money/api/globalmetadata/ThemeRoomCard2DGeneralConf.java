package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.huawei.hms.api.ConnectionResult;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ThemeRoomCard2DGeneralConf extends AndroidMessage<ThemeRoomCard2DGeneralConf, Builder> {
    public static final ProtoAdapter<ThemeRoomCard2DGeneralConf> ADAPTER = null;
    public static final Parcelable.Creator<ThemeRoomCard2DGeneralConf> CREATOR = null;
    public static final String DEFAULT_ADD_CNT_ACT_URL = "";
    public static final String DEFAULT_BG_COLOR = "";
    public static final String DEFAULT_BUTTON_BG_COLOR = "";
    public static final String DEFAULT_BUTTON_TEXT_COLOR = "";
    public static final String DEFAULT_EMOJI_PREVIEW_URL = "";
    public static final Long DEFAULT_EMOJI_TASK_DIAMOND = null;
    public static final String DEFAULT_FONT_COLOR = "";
    public static final String DEFAULT_GIFT_PREVIEW_URL = "";
    public static final String DEFAULT_ICON_URL = "";
    public static final String DEFAULT_JUMP_URL = "";
    public static final String DEFAULT_LOW_UPGRADE_URL = "";
    public static final String DEFAULT_MIC_FRAME_URL = "";
    public static final String DEFAULT_UPGRADE_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String add_cnt_act_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String bg_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 4)
    public final List<String> bg_sounds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final Map<String, String> button;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 17)
    public final String button_bg_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 18)
    public final String button_text_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final Map<String, String> desc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 7)
    public final List<Long> emoji_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String emoji_preview_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long emoji_task_diamond;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 16)
    public final String font_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 10)
    public final List<Long> gift_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String gift_preview_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final String icon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 20)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String low_upgrade_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 21)
    public final List<Long> mic_frame_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final String mic_frame_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final Map<String, String> no_open_tip;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final Map<String, String> open_tip;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final Map<String, String> title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String upgrade_url;

    public static final class Builder extends Message.Builder<ThemeRoomCard2DGeneralConf, Builder> {
        public String add_cnt_act_url;
        public String bg_color;
        public List<String> bg_sounds;
        public Map<String, String> button;
        public String button_bg_color;
        public String button_text_color;
        public Map<String, String> desc;
        public List<Long> emoji_ids;
        public String emoji_preview_url;
        public long emoji_task_diamond;
        public String font_color;
        public List<Long> gift_ids;
        public String gift_preview_url;
        public String icon_url;
        public String jump_url;
        public String low_upgrade_url;
        public List<Long> mic_frame_ids;
        public String mic_frame_url;
        public Map<String, String> no_open_tip;
        public Map<String, String> open_tip;
        public Map<String, String> title;
        public String upgrade_url;

        public Builder() {
            this.no_open_tip = Internal.newMutableMap();
            this.open_tip = Internal.newMutableMap();
            this.bg_sounds = Internal.newMutableList();
            this.emoji_ids = Internal.newMutableList();
            this.gift_ids = Internal.newMutableList();
            this.title = Internal.newMutableMap();
            this.desc = Internal.newMutableMap();
            this.button = Internal.newMutableMap();
            this.mic_frame_ids = Internal.newMutableList();
        }

        public Builder add_cnt_act_url(String r1) {
            this.add_cnt_act_url = r1;
            return this;
        }

        public Builder bg_color(String r1) {
            this.bg_color = r1;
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
        public ThemeRoomCard2DGeneralConf build() {
            return new ThemeRoomCard2DGeneralConf(this, super.buildUnknownFields());
        }

        public Builder button(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.button = r1;
            return this;
        }

        public Builder button_bg_color(String r1) {
            this.button_bg_color = r1;
            return this;
        }

        public Builder button_text_color(String r1) {
            this.button_text_color = r1;
            return this;
        }

        public Builder desc(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.desc = r1;
            return this;
        }

        public Builder emoji_ids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.emoji_ids = r1;
            return this;
        }

        public Builder emoji_preview_url(String r1) {
            this.emoji_preview_url = r1;
            return this;
        }

        public Builder emoji_task_diamond(Long r3) {
            this.emoji_task_diamond = r3.longValue();
            return this;
        }

        public Builder font_color(String r1) {
            this.font_color = r1;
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

        public Builder icon_url(String r1) {
            this.icon_url = r1;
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

        public Builder mic_frame_ids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.mic_frame_ids = r1;
            return this;
        }

        public Builder mic_frame_url(String r1) {
            this.mic_frame_url = r1;
            return this;
        }

        public Builder no_open_tip(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.no_open_tip = r1;
            return this;
        }

        public Builder open_tip(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.open_tip = r1;
            return this;
        }

        public Builder title(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.title = r1;
            return this;
        }

        public Builder upgrade_url(String r1) {
            this.upgrade_url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ThemeRoomCard2DGeneralConf> r0 = ProtoAdapter.newMessageAdapter(ThemeRoomCard2DGeneralConf.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_EMOJI_TASK_DIAMOND = 0L;
    }

    public ThemeRoomCard2DGeneralConf(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.add_cnt_act_url = r3.add_cnt_act_url;
        this.no_open_tip = Internal.immutableCopyOf("no_open_tip", r3.no_open_tip);
        this.open_tip = Internal.immutableCopyOf("open_tip", r3.open_tip);
        this.bg_sounds = Internal.immutableCopyOf("bg_sounds", r3.bg_sounds);
        this.upgrade_url = r3.upgrade_url;
        this.low_upgrade_url = r3.low_upgrade_url;
        this.emoji_ids = Internal.immutableCopyOf("emoji_ids", r3.emoji_ids);
        this.emoji_preview_url = r3.emoji_preview_url;
        this.emoji_task_diamond = Long.valueOf(r3.emoji_task_diamond);
        this.gift_ids = Internal.immutableCopyOf("gift_ids", r3.gift_ids);
        this.gift_preview_url = r3.gift_preview_url;
        this.title = Internal.immutableCopyOf("title", r3.title);
        this.desc = Internal.immutableCopyOf("desc", r3.desc);
        this.button = Internal.immutableCopyOf("button", r3.button);
        this.bg_color = r3.bg_color;
        this.font_color = r3.font_color;
        this.button_bg_color = r3.button_bg_color;
        this.button_text_color = r3.button_text_color;
        this.icon_url = r3.icon_url;
        this.jump_url = r3.jump_url;
        this.mic_frame_ids = Internal.immutableCopyOf("mic_frame_ids", r3.mic_frame_ids);
        this.mic_frame_url = r3.mic_frame_url;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ThemeRoomCard2DGeneralConf) == true) goto L8;
        return false;
    L8:
        ThemeRoomCard2DGeneralConf r6 = (ThemeRoomCard2DGeneralConf) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L55:
        return false;
    L11:
        if (Internal.equals(this.add_cnt_act_url, r6.add_cnt_act_url) == false) goto L55;
        if (this.no_open_tip.equals(r6.no_open_tip) == false) goto L55;
        if (this.open_tip.equals(r6.open_tip) == false) goto L55;
        if (this.bg_sounds.equals(r6.bg_sounds) == false) goto L55;
        if (Internal.equals(this.upgrade_url, r6.upgrade_url) == false) goto L55;
        if (Internal.equals(this.low_upgrade_url, r6.low_upgrade_url) == false) goto L55;
        if (this.emoji_ids.equals(r6.emoji_ids) == false) goto L55;
        if (Internal.equals(this.emoji_preview_url, r6.emoji_preview_url) == false) goto L55;
        if (Internal.equals(this.emoji_task_diamond, r6.emoji_task_diamond) == false) goto L55;
        if (this.gift_ids.equals(r6.gift_ids) == false) goto L55;
        if (Internal.equals(this.gift_preview_url, r6.gift_preview_url) == false) goto L55;
        if (this.title.equals(r6.title) == false) goto L55;
        if (this.desc.equals(r6.desc) == false) goto L55;
        if (this.button.equals(r6.button) == false) goto L55;
        if (Internal.equals(this.bg_color, r6.bg_color) == false) goto L55;
        if (Internal.equals(this.font_color, r6.font_color) == false) goto L55;
        if (Internal.equals(this.button_bg_color, r6.button_bg_color) == false) goto L55;
        if (Internal.equals(this.button_text_color, r6.button_text_color) == false) goto L55;
        if (Internal.equals(this.icon_url, r6.icon_url) == false) goto L55;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L55;
        if (this.mic_frame_ids.equals(r6.mic_frame_ids) == false) goto L55;
        if (Internal.equals(this.mic_frame_url, r6.mic_frame_url) == false) goto L55;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L57;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.add_cnt_act_url;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((((((r1 + r4) * 37) + this.no_open_tip.hashCode()) * 37) + this.open_tip.hashCode()) * 37) + this.bg_sounds.hashCode()) * 37;
        String r6 = this.upgrade_url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.low_upgrade_url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.emoji_ids.hashCode()) * 37;
        String r12 = this.emoji_preview_url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.emoji_task_diamond;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this.gift_ids.hashCode()) * 37;
        String r18 = this.gift_preview_url;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (((((((r17 + r19) * 37) + this.title.hashCode()) * 37) + this.desc.hashCode()) * 37) + this.button.hashCode()) * 37;
        String r21 = this.bg_color;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.font_color;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.button_bg_color;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.button_text_color;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.icon_url;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.jump_url;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (((r35 + r37) * 37) + this.mic_frame_ids.hashCode()) * 37;
        String r39 = this.mic_frame_url;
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
        r0.add_cnt_act_url = this.add_cnt_act_url;
        r0.no_open_tip = Internal.copyOf(this.no_open_tip);
        r0.open_tip = Internal.copyOf(this.open_tip);
        r0.bg_sounds = Internal.copyOf(this.bg_sounds);
        r0.upgrade_url = this.upgrade_url;
        r0.low_upgrade_url = this.low_upgrade_url;
        r0.emoji_ids = Internal.copyOf(this.emoji_ids);
        r0.emoji_preview_url = this.emoji_preview_url;
        r0.emoji_task_diamond = this.emoji_task_diamond.longValue();
        r0.gift_ids = Internal.copyOf(this.gift_ids);
        r0.gift_preview_url = this.gift_preview_url;
        r0.title = Internal.copyOf(this.title);
        r0.desc = Internal.copyOf(this.desc);
        r0.button = Internal.copyOf(this.button);
        r0.bg_color = this.bg_color;
        r0.font_color = this.font_color;
        r0.button_bg_color = this.button_bg_color;
        r0.button_text_color = this.button_text_color;
        r0.icon_url = this.icon_url;
        r0.jump_url = this.jump_url;
        r0.mic_frame_ids = Internal.copyOf(this.mic_frame_ids);
        r0.mic_frame_url = this.mic_frame_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
