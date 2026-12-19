package net.ihago.money.api.floatingmsg;

import android.os.Parcelable;
import com.alibaba.sdk.android.oss_android_sdk.BuildConfig;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MsgItem extends AndroidMessage<MsgItem, Builder> {
    public static final ProtoAdapter<MsgItem> ADAPTER = null;
    public static final Parcelable.Creator<MsgItem> CREATOR = null;
    public static final BgColorDirection DEFAULT_BG_COLOR_DIRECTION = null;
    public static final String DEFAULT_BODY = "";
    public static final String DEFAULT_BTN_MSG = "";
    public static final Integer DEFAULT_DISPLAY_SECONDS = null;
    public static final String DEFAULT_EXPAND = "";
    public static final Integer DEFAULT_FROM_ACT_TYPE = null;
    public static final Long DEFAULT_FROM_UID = null;
    public static final Long DEFAULT_GIFT_AMOUNT = null;
    public static final Long DEFAULT_GIFT_ID = null;
    public static final String DEFAULT_HIGHLIGHT_KEYWORD = "";
    public static final String DEFAULT_ICON_URL = "";
    public static final EJumpType DEFAULT_JUMP_TYPE = null;
    public static final String DEFAULT_JUMP_URL = "";
    public static final String DEFAULT_MSG_ID = "";
    public static final Integer DEFAULT_PRIORITY = null;
    public static final Integer DEFAULT_STYLE = null;
    public static final Long DEFAULT_TARGET_UID = null;
    public static final String DEFAULT_TITLE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _bg_color_direction_value;
    private int _jump_type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 12)
    public final List<String> bg_color;

    @WireField(adapter = "net.ihago.money.api.floatingmsg.BgColorDirection#ADAPTER", tag = 13)
    public final BgColorDirection bg_color_direction;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String body;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String btn_msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer display_seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 50)
    public final String expand;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 20)
    public final Integer from_act_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 21)
    public final Long from_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 24)
    public final Long gift_amount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 23)
    public final Long gift_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String highlight_keyword;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = BuildConfig.VERSION_CODE)
    public final List<String> highlight_words;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String icon_url;

    @WireField(adapter = "net.ihago.money.api.floatingmsg.EJumpType#ADAPTER", tag = 9)
    public final EJumpType jump_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 30)
    public final String msg_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer priority;

    @WireField(adapter = "net.ihago.money.api.floatingmsg.ReplaceElement#ADAPTER", label = WireField.Label.REPEATED, tag = 51)
    public final List<ReplaceElement> replace_element_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 52)
    public final Integer style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Long target_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String title;

    public static final class Builder extends Message.Builder<MsgItem, Builder> {
        private int _bg_color_direction_value;
        private int _jump_type_value;
        public List<String> bg_color;
        public BgColorDirection bg_color_direction;
        public String body;
        public String btn_msg;
        public int display_seconds;
        public String expand;
        public int from_act_type;
        public long from_uid;
        public long gift_amount;
        public long gift_id;
        public String highlight_keyword;
        public List<String> highlight_words;
        public String icon_url;
        public EJumpType jump_type;
        public String jump_url;
        public String msg_id;
        public int priority;
        public List<ReplaceElement> replace_element_list;
        public int style;
        public long target_uid;
        public String title;

        public Builder() {
            this.bg_color = Internal.newMutableList();
            this.highlight_words = Internal.newMutableList();
            this.replace_element_list = Internal.newMutableList();
        }

        static /* synthetic */ int access$000(Builder r0) {
            return r0._jump_type_value;
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._jump_type_value = r1;
            return r1;
        }

        static /* synthetic */ int access$100(Builder r0) {
            return r0._bg_color_direction_value;
        }

        static /* synthetic */ int access$102(Builder r0, int r1) {
            r0._bg_color_direction_value = r1;
            return r1;
        }

        public Builder bg_color(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.bg_color = r1;
            return this;
        }

        public Builder bg_color_direction(BgColorDirection r2) {
            this.bg_color_direction = r2;
            if (r2 == BgColorDirection.UNRECOGNIZED) goto L5;
            this._bg_color_direction_value = r2.getValue();
        L5:
            return this;
        }

        public Builder body(String r1) {
            this.body = r1;
            return this;
        }

        public Builder btn_msg(String r1) {
            this.btn_msg = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MsgItem build() {
            return new MsgItem(this, super.buildUnknownFields());
        }

        public Builder display_seconds(Integer r1) {
            this.display_seconds = r1.intValue();
            return this;
        }

        public Builder expand(String r1) {
            this.expand = r1;
            return this;
        }

        public Builder from_act_type(Integer r1) {
            this.from_act_type = r1.intValue();
            return this;
        }

        public Builder from_uid(Long r3) {
            this.from_uid = r3.longValue();
            return this;
        }

        public Builder gift_amount(Long r3) {
            this.gift_amount = r3.longValue();
            return this;
        }

        public Builder gift_id(Long r3) {
            this.gift_id = r3.longValue();
            return this;
        }

        public Builder highlight_keyword(String r1) {
            this.highlight_keyword = r1;
            return this;
        }

        public Builder highlight_words(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.highlight_words = r1;
            return this;
        }

        public Builder icon_url(String r1) {
            this.icon_url = r1;
            return this;
        }

        public Builder jump_type(EJumpType r2) {
            this.jump_type = r2;
            if (r2 == EJumpType.UNRECOGNIZED) goto L5;
            this._jump_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder msg_id(String r1) {
            this.msg_id = r1;
            return this;
        }

        public Builder priority(Integer r1) {
            this.priority = r1.intValue();
            return this;
        }

        public Builder replace_element_list(List<ReplaceElement> r1) {
            Internal.checkElementsNotNull(r1);
            this.replace_element_list = r1;
            return this;
        }

        public Builder style(Integer r1) {
            this.style = r1.intValue();
            return this;
        }

        public Builder target_uid(Long r3) {
            this.target_uid = r3.longValue();
            return this;
        }

        public Builder title(String r1) {
            this.title = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<MsgItem> r0 = ProtoAdapter.newMessageAdapter(MsgItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PRIORITY = 0;
        DEFAULT_JUMP_TYPE = EJumpType.EJumpTypeNewWinH5;
        DEFAULT_DISPLAY_SECONDS = 0;
        DEFAULT_BG_COLOR_DIRECTION = BgColorDirection.BgColorDirectionNone;
        DEFAULT_FROM_ACT_TYPE = 0;
        DEFAULT_FROM_UID = 0L;
        DEFAULT_TARGET_UID = 0L;
        DEFAULT_GIFT_ID = 0L;
        DEFAULT_GIFT_AMOUNT = 0L;
        DEFAULT_STYLE = 0;
    }

    public MsgItem(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this._jump_type_value = DEFAULT_JUMP_TYPE.getValue();
        this._bg_color_direction_value = DEFAULT_BG_COLOR_DIRECTION.getValue();
        this.priority = Integer.valueOf(r3.priority);
        this.title = r3.title;
        this.highlight_keyword = r3.highlight_keyword;
        this.body = r3.body;
        this.icon_url = r3.icon_url;
        this.btn_msg = r3.btn_msg;
        this.jump_type = r3.jump_type;
        this._jump_type_value = Builder.access$000(r3);
        this.jump_url = r3.jump_url;
        this.display_seconds = Integer.valueOf(r3.display_seconds);
        this.bg_color = Internal.immutableCopyOf("bg_color", r3.bg_color);
        this.bg_color_direction = r3.bg_color_direction;
        this._bg_color_direction_value = Builder.access$100(r3);
        this.from_act_type = Integer.valueOf(r3.from_act_type);
        this.from_uid = Long.valueOf(r3.from_uid);
        this.target_uid = Long.valueOf(r3.target_uid);
        this.gift_id = Long.valueOf(r3.gift_id);
        this.gift_amount = Long.valueOf(r3.gift_amount);
        this.msg_id = r3.msg_id;
        this.highlight_words = Internal.immutableCopyOf("highlight_words", r3.highlight_words);
        this.expand = r3.expand;
        this.replace_element_list = Internal.immutableCopyOf("replace_element_list", r3.replace_element_list);
        this.style = Integer.valueOf(r3.style);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MsgItem) == true) goto L8;
        return false;
    L8:
        MsgItem r6 = (MsgItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L57:
        return false;
    L11:
        if (Internal.equals(this.priority, r6.priority) == false) goto L57;
        if (Internal.equals(this.title, r6.title) == false) goto L57;
        if (Internal.equals(this.highlight_keyword, r6.highlight_keyword) == false) goto L57;
        if (Internal.equals(this.body, r6.body) == false) goto L57;
        if (Internal.equals(this.icon_url, r6.icon_url) == false) goto L57;
        if (Internal.equals(this.btn_msg, r6.btn_msg) == false) goto L57;
        if (Internal.equals(this.jump_type, r6.jump_type) == false) goto L57;
        if (Internal.equals(Integer.valueOf(this._jump_type_value), Integer.valueOf(r6._jump_type_value)) == false) goto L57;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L57;
        if (Internal.equals(this.display_seconds, r6.display_seconds) == false) goto L57;
        if (this.bg_color.equals(r6.bg_color) == false) goto L57;
        if (Internal.equals(this.bg_color_direction, r6.bg_color_direction) == false) goto L57;
        if (Internal.equals(Integer.valueOf(this._bg_color_direction_value), Integer.valueOf(r6._bg_color_direction_value)) == false) goto L57;
        if (Internal.equals(this.from_act_type, r6.from_act_type) == false) goto L57;
        if (Internal.equals(this.from_uid, r6.from_uid) == false) goto L57;
        if (Internal.equals(this.target_uid, r6.target_uid) == false) goto L57;
        if (Internal.equals(this.gift_id, r6.gift_id) == false) goto L57;
        if (Internal.equals(this.gift_amount, r6.gift_amount) == false) goto L57;
        if (Internal.equals(this.msg_id, r6.msg_id) == false) goto L57;
        if (this.highlight_words.equals(r6.highlight_words) == false) goto L57;
        if (Internal.equals(this.expand, r6.expand) == false) goto L57;
        if (this.replace_element_list.equals(r6.replace_element_list) == false) goto L57;
        if (Internal.equals(this.style, r6.style) == false) goto L57;
        return true;
    }

    public final int getBg_color_directionValue() {
        return this._bg_color_direction_value;
    }

    public final int getJump_typeValue() {
        return this._jump_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L77;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.priority;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.title;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.highlight_keyword;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.body;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.icon_url;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.btn_msg;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        EJumpType r21 = this.jump_type;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (((r20 + r22) * 37) + this._jump_type_value) * 37;
        String r24 = this.jump_url;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Integer r27 = this.display_seconds;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (((r26 + r28) * 37) + this.bg_color.hashCode()) * 37;
        BgColorDirection r30 = this.bg_color_direction;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (((r29 + r31) * 37) + this._bg_color_direction_value) * 37;
        Integer r33 = this.from_act_type;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Long r36 = this.from_uid;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Long r39 = this.target_uid;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Long r42 = this.gift_id;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        Long r45 = this.gift_amount;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        String r48 = this.msg_id;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (((r47 + r49) * 37) + this.highlight_words.hashCode()) * 37;
        String r51 = this.expand;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (((r50 + r52) * 37) + this.replace_element_list.hashCode()) * 37;
        Integer r54 = this.style;
        if (r54 == null) goto L75;
        r3 = r54.hashCode();
    L75:
        int r55 = r53 + r3;
        this.hashCode = r55;
        return r55;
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
    L77:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.priority = this.priority.intValue();
        r0.title = this.title;
        r0.highlight_keyword = this.highlight_keyword;
        r0.body = this.body;
        r0.icon_url = this.icon_url;
        r0.btn_msg = this.btn_msg;
        r0.jump_type = this.jump_type;
        Builder.access$002(r0, this._jump_type_value);
        r0.jump_url = this.jump_url;
        r0.display_seconds = this.display_seconds.intValue();
        r0.bg_color = Internal.copyOf(this.bg_color);
        r0.bg_color_direction = this.bg_color_direction;
        Builder.access$102(r0, this._bg_color_direction_value);
        r0.from_act_type = this.from_act_type.intValue();
        r0.from_uid = this.from_uid.longValue();
        r0.target_uid = this.target_uid.longValue();
        r0.gift_id = this.gift_id.longValue();
        r0.gift_amount = this.gift_amount.longValue();
        r0.msg_id = this.msg_id;
        r0.highlight_words = Internal.copyOf(this.highlight_words);
        r0.expand = this.expand;
        r0.replace_element_list = Internal.copyOf(this.replace_element_list);
        r0.style = this.style.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
