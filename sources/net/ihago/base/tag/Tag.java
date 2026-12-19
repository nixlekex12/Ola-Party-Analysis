package net.ihago.base.tag;

import android.os.Parcelable;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.List;
import okio.ByteString;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
public final class Tag extends AndroidMessage<Tag, Builder> {
    public static final ProtoAdapter<Tag> ADAPTER = null;
    public static final Parcelable.Creator<Tag> CREATOR = null;
    public static final Boolean DEFAULT_ABLE_SHARE = null;
    public static final String DEFAULT_ACTIVITY_JUMP_URL = "";
    public static final String DEFAULT_ACTIVITY_TEMPLATE_ID = "";
    public static final String DEFAULT_ACTIVITY_TEMPLATE_NAME = "";
    public static final String DEFAULT_ACT_IMG = "";
    public static final String DEFAULT_AID = "";
    public static final ByteString DEFAULT_BLUR_THUMB = null;
    public static final String DEFAULT_CREATE_POST_ICON = "";
    public static final Long DEFAULT_CREATOR = null;
    public static final Boolean DEFAULT_DEFAULT_ = null;
    public static final String DEFAULT_DESC = "";
    public static final Long DEFAULT_FANS_NUM = null;
    public static final String DEFAULT_GID = "";
    public static final String DEFAULT_HAGO_TV_NAME = "";
    public static final Boolean DEFAULT_HOT = null;
    public static final String DEFAULT_ICON = "";
    public static final String DEFAULT_IMAGE = "";
    public static final Boolean DEFAULT_IS_FEED_SHOW = null;
    public static final Boolean DEFAULT_IS_FOLLOWED = null;
    public static final Boolean DEFAULT_IS_HAGO_TV = null;
    public static final String DEFAULT_JUMP_URL = "";
    public static final Long DEFAULT_MODE = null;
    public static final Integer DEFAULT_NEW_POST = null;
    public static final Boolean DEFAULT_OPERATIONALTAG = null;
    public static final Integer DEFAULT_PASS = null;
    public static final Integer DEFAULT_STATUS = null;
    public static final String DEFAULT_TEXT = "";
    public static final String DEFAULT_TID = "";
    public static final String DEFAULT_TOPIC_ID = "";
    public static final Long DEFAULT_TOTAL_POST = null;
    public static final Integer DEFAULT_TYPE = null;
    public static final String DEFAULT_UNIVERSAL_JUMP_URL = "";
    public static final Integer DEFAULT_USE_COUNT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 35)
    public final Boolean able_share;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = AvailableCode.ERROR_ON_ACTIVITY_RESULT)
    public final String act_img;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 71)
    public final String activity_jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 69)
    public final String activity_template_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = ModuleDescriptor.MODULE_VERSION)
    public final String activity_template_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 23)
    public final String aid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", tag = 13)
    public final ByteString blur_thumb;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String create_post_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 50)
    public final Long creator;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 21)
    public final Boolean default_;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String desc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = TJ.FLAG_FORCESSE2)
    public final Long fans_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 30)
    public final String gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 60)
    public final String hago_tv_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 80)
    public final Boolean hot;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 24)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 85)
    public final Boolean is_feed_show;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 34)
    public final Boolean is_followed;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 59)
    public final Boolean is_hago_tv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = AvailableCode.ERROR_NO_ACTIVITY)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 54)
    public final List<Long> label_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 51)
    public final Long mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final Integer new_post;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Boolean operationalTag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = AvailableCode.HMS_IS_SPOOF)
    public final Integer pass;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 52)
    public final List<String> special_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 20)
    public final Integer status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String tid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String topic_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 33)
    public final Long total_post;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = AvailableCode.APP_IS_BACKGROUND_OR_LOCKED)
    public final Integer type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 53)
    public final String universal_jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = AvailableCode.USER_IGNORE_PREVIOUS_POPUP)
    public final Integer use_count;

    public static final class Builder extends Message.Builder<Tag, Builder> {
        public boolean able_share;
        public String act_img;
        public String activity_jump_url;
        public String activity_template_id;
        public String activity_template_name;
        public String aid;
        public ByteString blur_thumb;
        public String create_post_icon;
        public long creator;
        public boolean default_;
        public String desc;
        public long fans_num;
        public String gid;
        public String hago_tv_name;
        public boolean hot;
        public String icon;
        public String image;
        public boolean is_feed_show;
        public boolean is_followed;
        public boolean is_hago_tv;
        public String jump_url;
        public List<Long> label_ids;
        public long mode;
        public int new_post;
        public boolean operationalTag;
        public int pass;
        public List<String> special_ids;
        public int status;
        public String text;
        public String tid;
        public String topic_id;
        public long total_post;
        public int type;
        public String universal_jump_url;
        public int use_count;

        public Builder() {
            this.special_ids = Internal.newMutableList();
            this.label_ids = Internal.newMutableList();
        }

        public Builder able_share(Boolean r1) {
            this.able_share = r1.booleanValue();
            return this;
        }

        public Builder act_img(String r1) {
            this.act_img = r1;
            return this;
        }

        public Builder activity_jump_url(String r1) {
            this.activity_jump_url = r1;
            return this;
        }

        public Builder activity_template_id(String r1) {
            this.activity_template_id = r1;
            return this;
        }

        public Builder activity_template_name(String r1) {
            this.activity_template_name = r1;
            return this;
        }

        public Builder aid(String r1) {
            this.aid = r1;
            return this;
        }

        public Builder blur_thumb(ByteString r1) {
            this.blur_thumb = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Tag build() {
            return new Tag(this, super.buildUnknownFields());
        }

        public Builder create_post_icon(String r1) {
            this.create_post_icon = r1;
            return this;
        }

        public Builder creator(Long r3) {
            this.creator = r3.longValue();
            return this;
        }

        public Builder default_(Boolean r1) {
            this.default_ = r1.booleanValue();
            return this;
        }

        public Builder desc(String r1) {
            this.desc = r1;
            return this;
        }

        public Builder fans_num(Long r3) {
            this.fans_num = r3.longValue();
            return this;
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder hago_tv_name(String r1) {
            this.hago_tv_name = r1;
            return this;
        }

        public Builder hot(Boolean r1) {
            this.hot = r1.booleanValue();
            return this;
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder image(String r1) {
            this.image = r1;
            return this;
        }

        public Builder is_feed_show(Boolean r1) {
            this.is_feed_show = r1.booleanValue();
            return this;
        }

        public Builder is_followed(Boolean r1) {
            this.is_followed = r1.booleanValue();
            return this;
        }

        public Builder is_hago_tv(Boolean r1) {
            this.is_hago_tv = r1.booleanValue();
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder label_ids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.label_ids = r1;
            return this;
        }

        public Builder mode(Long r3) {
            this.mode = r3.longValue();
            return this;
        }

        public Builder new_post(Integer r1) {
            this.new_post = r1.intValue();
            return this;
        }

        public Builder operationalTag(Boolean r1) {
            this.operationalTag = r1.booleanValue();
            return this;
        }

        public Builder pass(Integer r1) {
            this.pass = r1.intValue();
            return this;
        }

        public Builder special_ids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.special_ids = r1;
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }

        public Builder text(String r1) {
            this.text = r1;
            return this;
        }

        public Builder tid(String r1) {
            this.tid = r1;
            return this;
        }

        public Builder topic_id(String r1) {
            this.topic_id = r1;
            return this;
        }

        public Builder total_post(Long r3) {
            this.total_post = r3.longValue();
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }

        public Builder universal_jump_url(String r1) {
            this.universal_jump_url = r1;
            return this;
        }

        public Builder use_count(Integer r1) {
            this.use_count = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<Tag> r0 = ProtoAdapter.newMessageAdapter(Tag.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_BLUR_THUMB = ByteString.EMPTY;
        DEFAULT_STATUS = 0;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_DEFAULT_ = r1;
        DEFAULT_OPERATIONALTAG = r1;
        DEFAULT_USE_COUNT = 0;
        DEFAULT_TYPE = 0;
        DEFAULT_PASS = 0;
        DEFAULT_NEW_POST = 0;
        DEFAULT_FANS_NUM = 0L;
        DEFAULT_TOTAL_POST = 0L;
        DEFAULT_IS_FOLLOWED = r1;
        DEFAULT_ABLE_SHARE = r1;
        DEFAULT_CREATOR = 0L;
        DEFAULT_MODE = 0L;
        DEFAULT_IS_HAGO_TV = r1;
        DEFAULT_HOT = r1;
        DEFAULT_IS_FEED_SHOW = r1;
    }

    public Tag(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.tid = r3.tid;
        this.topic_id = r3.topic_id;
        this.text = r3.text;
        this.image = r3.image;
        this.desc = r3.desc;
        this.blur_thumb = r3.blur_thumb;
        this.create_post_icon = r3.create_post_icon;
        this.status = Integer.valueOf(r3.status);
        this.default_ = Boolean.valueOf(r3.default_);
        this.operationalTag = Boolean.valueOf(r3.operationalTag);
        this.aid = r3.aid;
        this.icon = r3.icon;
        this.act_img = r3.act_img;
        this.jump_url = r3.jump_url;
        this.use_count = Integer.valueOf(r3.use_count);
        this.type = Integer.valueOf(r3.type);
        this.pass = Integer.valueOf(r3.pass);
        this.gid = r3.gid;
        this.new_post = Integer.valueOf(r3.new_post);
        this.fans_num = Long.valueOf(r3.fans_num);
        this.total_post = Long.valueOf(r3.total_post);
        this.is_followed = Boolean.valueOf(r3.is_followed);
        this.able_share = Boolean.valueOf(r3.able_share);
        this.creator = Long.valueOf(r3.creator);
        this.mode = Long.valueOf(r3.mode);
        this.special_ids = Internal.immutableCopyOf("special_ids", r3.special_ids);
        this.universal_jump_url = r3.universal_jump_url;
        this.label_ids = Internal.immutableCopyOf("label_ids", r3.label_ids);
        this.is_hago_tv = Boolean.valueOf(r3.is_hago_tv);
        this.hago_tv_name = r3.hago_tv_name;
        this.activity_template_id = r3.activity_template_id;
        this.activity_template_name = r3.activity_template_name;
        this.activity_jump_url = r3.activity_jump_url;
        this.hot = Boolean.valueOf(r3.hot);
        this.is_feed_show = Boolean.valueOf(r3.is_feed_show);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Tag) == true) goto L8;
        return false;
    L8:
        Tag r6 = (Tag) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L81:
        return false;
    L11:
        if (Internal.equals(this.tid, r6.tid) == false) goto L81;
        if (Internal.equals(this.topic_id, r6.topic_id) == false) goto L81;
        if (Internal.equals(this.text, r6.text) == false) goto L81;
        if (Internal.equals(this.image, r6.image) == false) goto L81;
        if (Internal.equals(this.desc, r6.desc) == false) goto L81;
        if (Internal.equals(this.blur_thumb, r6.blur_thumb) == false) goto L81;
        if (Internal.equals(this.create_post_icon, r6.create_post_icon) == false) goto L81;
        if (Internal.equals(this.status, r6.status) == false) goto L81;
        if (Internal.equals(this.default_, r6.default_) == false) goto L81;
        if (Internal.equals(this.operationalTag, r6.operationalTag) == false) goto L81;
        if (Internal.equals(this.aid, r6.aid) == false) goto L81;
        if (Internal.equals(this.icon, r6.icon) == false) goto L81;
        if (Internal.equals(this.act_img, r6.act_img) == false) goto L81;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L81;
        if (Internal.equals(this.use_count, r6.use_count) == false) goto L81;
        if (Internal.equals(this.type, r6.type) == false) goto L81;
        if (Internal.equals(this.pass, r6.pass) == false) goto L81;
        if (Internal.equals(this.gid, r6.gid) == false) goto L81;
        if (Internal.equals(this.new_post, r6.new_post) == false) goto L81;
        if (Internal.equals(this.fans_num, r6.fans_num) == false) goto L81;
        if (Internal.equals(this.total_post, r6.total_post) == false) goto L81;
        if (Internal.equals(this.is_followed, r6.is_followed) == false) goto L81;
        if (Internal.equals(this.able_share, r6.able_share) == false) goto L81;
        if (Internal.equals(this.creator, r6.creator) == false) goto L81;
        if (Internal.equals(this.mode, r6.mode) == false) goto L81;
        if (this.special_ids.equals(r6.special_ids) == false) goto L81;
        if (Internal.equals(this.universal_jump_url, r6.universal_jump_url) == false) goto L81;
        if (this.label_ids.equals(r6.label_ids) == false) goto L81;
        if (Internal.equals(this.is_hago_tv, r6.is_hago_tv) == false) goto L81;
        if (Internal.equals(this.hago_tv_name, r6.hago_tv_name) == false) goto L81;
        if (Internal.equals(this.activity_template_id, r6.activity_template_id) == false) goto L81;
        if (Internal.equals(this.activity_template_name, r6.activity_template_name) == false) goto L81;
        if (Internal.equals(this.activity_jump_url, r6.activity_jump_url) == false) goto L81;
        if (Internal.equals(this.hot, r6.hot) == false) goto L81;
        if (Internal.equals(this.is_feed_show, r6.is_feed_show) == false) goto L81;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L137;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.tid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.topic_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.text;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.image;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.desc;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        ByteString r18 = this.blur_thumb;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.create_post_icon;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.status;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Boolean r27 = this.default_;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Boolean r30 = this.operationalTag;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.aid;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.icon;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        String r39 = this.act_img;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        String r42 = this.jump_url;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        Integer r45 = this.use_count;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        Integer r48 = this.type;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        Integer r51 = this.pass;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        String r54 = this.gid;
        if (r54 == null) goto L75;
        int r55 = r54.hashCode();
    L76:
        int r56 = (r53 + r55) * 37;
        Integer r57 = this.new_post;
        if (r57 == null) goto L79;
        int r58 = r57.hashCode();
    L80:
        int r59 = (r56 + r58) * 37;
        Long r60 = this.fans_num;
        if (r60 == null) goto L83;
        int r61 = r60.hashCode();
    L84:
        int r62 = (r59 + r61) * 37;
        Long r63 = this.total_post;
        if (r63 == null) goto L87;
        int r64 = r63.hashCode();
    L88:
        int r65 = (r62 + r64) * 37;
        Boolean r66 = this.is_followed;
        if (r66 == null) goto L91;
        int r67 = r66.hashCode();
    L92:
        int r68 = (r65 + r67) * 37;
        Boolean r69 = this.able_share;
        if (r69 == null) goto L95;
        int r70 = r69.hashCode();
    L96:
        int r71 = (r68 + r70) * 37;
        Long r72 = this.creator;
        if (r72 == null) goto L99;
        int r73 = r72.hashCode();
    L100:
        int r74 = (r71 + r73) * 37;
        Long r75 = this.mode;
        if (r75 == null) goto L103;
        int r76 = r75.hashCode();
    L104:
        int r77 = (((r74 + r76) * 37) + this.special_ids.hashCode()) * 37;
        String r78 = this.universal_jump_url;
        if (r78 == null) goto L107;
        int r79 = r78.hashCode();
    L108:
        int r80 = (((r77 + r79) * 37) + this.label_ids.hashCode()) * 37;
        Boolean r81 = this.is_hago_tv;
        if (r81 == null) goto L111;
        int r82 = r81.hashCode();
    L112:
        int r83 = (r80 + r82) * 37;
        String r84 = this.hago_tv_name;
        if (r84 == null) goto L115;
        int r85 = r84.hashCode();
    L116:
        int r86 = (r83 + r85) * 37;
        String r87 = this.activity_template_id;
        if (r87 == null) goto L119;
        int r88 = r87.hashCode();
    L120:
        int r89 = (r86 + r88) * 37;
        String r90 = this.activity_template_name;
        if (r90 == null) goto L123;
        int r91 = r90.hashCode();
    L124:
        int r92 = (r89 + r91) * 37;
        String r93 = this.activity_jump_url;
        if (r93 == null) goto L127;
        int r94 = r93.hashCode();
    L128:
        int r95 = (r92 + r94) * 37;
        Boolean r96 = this.hot;
        if (r96 == null) goto L131;
        int r97 = r96.hashCode();
    L132:
        int r98 = (r95 + r97) * 37;
        Boolean r99 = this.is_feed_show;
        if (r99 == null) goto L135;
        r3 = r99.hashCode();
    L135:
        int r100 = r98 + r3;
        this.hashCode = r100;
        return r100;
    L131:
        r97 = 0;
        goto L132
    L127:
        r94 = 0;
        goto L128
    L123:
        r91 = 0;
        goto L124
    L119:
        r88 = 0;
        goto L120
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
    L137:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.tid = this.tid;
        r0.topic_id = this.topic_id;
        r0.text = this.text;
        r0.image = this.image;
        r0.desc = this.desc;
        r0.blur_thumb = this.blur_thumb;
        r0.create_post_icon = this.create_post_icon;
        r0.status = this.status.intValue();
        r0.default_ = this.default_.booleanValue();
        r0.operationalTag = this.operationalTag.booleanValue();
        r0.aid = this.aid;
        r0.icon = this.icon;
        r0.act_img = this.act_img;
        r0.jump_url = this.jump_url;
        r0.use_count = this.use_count.intValue();
        r0.type = this.type.intValue();
        r0.pass = this.pass.intValue();
        r0.gid = this.gid;
        r0.new_post = this.new_post.intValue();
        r0.fans_num = this.fans_num.longValue();
        r0.total_post = this.total_post.longValue();
        r0.is_followed = this.is_followed.booleanValue();
        r0.able_share = this.able_share.booleanValue();
        r0.creator = this.creator.longValue();
        r0.mode = this.mode.longValue();
        r0.special_ids = Internal.copyOf(this.special_ids);
        r0.universal_jump_url = this.universal_jump_url;
        r0.label_ids = Internal.copyOf(this.label_ids);
        r0.is_hago_tv = this.is_hago_tv.booleanValue();
        r0.hago_tv_name = this.hago_tv_name;
        r0.activity_template_id = this.activity_template_id;
        r0.activity_template_name = this.activity_template_name;
        r0.activity_jump_url = this.activity_jump_url;
        r0.hot = this.hot.booleanValue();
        r0.is_feed_show = this.is_feed_show.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
