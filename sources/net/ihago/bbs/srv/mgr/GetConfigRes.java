package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.alibaba.sdk.android.oss_android_sdk.BuildConfig;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.api.ConnectionResult;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import common.Result;
import java.util.List;
import net.ihago.base.tag.Tag;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetConfigRes extends AndroidMessage<GetConfigRes, Builder> {
    public static final ProtoAdapter<GetConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetConfigRes> CREATOR = null;
    public static final Long DEFAULT_CHANNEL_SHARE_INTERVAL = null;
    public static final Integer DEFAULT_COMMENT_LEN_LIMIT = null;
    public static final Integer DEFAULT_CREATE_TAG_TICKET = null;
    public static final Integer DEFAULT_DEFAULT_PAGE_TAB = null;
    public static final Boolean DEFAULT_IS_CHANNEL_SHARE_GROUP = null;
    public static final Integer DEFAULT_NEW_CITY_POSTS = null;
    public static final Boolean DEFAULT_OPEN_UGC_TAG = null;
    public static final String DEFAULT_POST_BUTTON_IMAGE = "";
    public static final Boolean DEFAULT_POST_NOTICE = null;
    public static final String DEFAULT_POST_NOTICE_CONTENT = "";
    public static final String DEFAULT_POST_NOTICE_IMAGE = "";
    public static final Integer DEFAULT_POST_NOTICE_LIMIT = null;
    public static final Integer DEFAULT_POST_SUMMARY_LIMIT = null;
    public static final Integer DEFAULT_REPLY_LEN_LIMIT = null;
    public static final Integer DEFAULT_ROOT_LEN_LIMIT = null;
    public static final Integer DEFAULT_ROOT_LINE_NUM_LIMIT = null;
    public static final Integer DEFAULT_SELFIE_TAG_AGE_MAX = null;
    public static final Integer DEFAULT_SELFIE_TAG_AGE_MIN = null;
    public static final Integer DEFAULT_TAG_NAME_LIMIT = null;
    public static final Integer DEFAULT_TAG_TEXT_LIMIT = null;
    public static final String DEFAULT_TOP_COMMENT_ENTRANCE = "";
    public static final String DEFAULT_TOP_COMMENT_JUMP_URL = "";
    public static final String DEFAULT_USER_LOCATION = "";
    public static final Boolean DEFAULT_USE_WRONG_TAG = null;
    public static final Integer DEFAULT_VIDEO_LEN_LIMIT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 116)
    public final Long channel_share_interval;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.CommentConf#ADAPTER", tag = 30)
    public final CommentConf comment_conf;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer comment_len_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 20)
    public final Integer create_tag_ticket;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 101)
    public final Integer default_page_tab;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.GameConf#ADAPTER", tag = 50)
    public final GameConf game_conf;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 115)
    public final Boolean is_channel_share_group;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 61)
    public final Integer new_city_posts;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.NewUserConf#ADAPTER", tag = 41)
    public final NewUserConf new_user_conf;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 23)
    public final Boolean open_ugc_tag;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.PageTabItem#ADAPTER", label = WireField.Label.REPEATED, tag = 110)
    public final List<PageTabItem> page_tab_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final String post_button_image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 15)
    public final Boolean post_notice;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 16)
    public final String post_notice_content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 18)
    public final String post_notice_image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 17)
    public final Integer post_notice_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 14)
    public final Integer post_summary_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer reply_len_limit;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer root_len_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = ModuleDescriptor.MODULE_VERSION)
    public final Integer root_line_num_limit;

    @WireField(adapter = "net.ihago.base.tag.Tag#ADAPTER", tag = 103)
    public final Tag selfie_tag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = LocationRequest.PRIORITY_NO_POWER)
    public final Integer selfie_tag_age_max;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = LocationRequest.PRIORITY_LOW_POWER)
    public final Integer selfie_tag_age_min;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.TagConf#ADAPTER", tag = BuildConfig.VERSION_CODE)
    public final TagConf tag_conf;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 21)
    public final Integer tag_name_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Integer tag_text_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 81)
    public final String top_comment_entrance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 80)
    public final String top_comment_jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY)
    public final Boolean use_wrong_tag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 60)
    public final String user_location;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.VideoInnerPageConf#ADAPTER", label = WireField.Label.REPEATED, tag = 100)
    public final List<VideoInnerPageConf> video_inner_page_conf;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer video_len_limit;

    public static final class Builder extends Message.Builder<GetConfigRes, Builder> {
        public long channel_share_interval;
        public CommentConf comment_conf;
        public int comment_len_limit;
        public int create_tag_ticket;
        public int default_page_tab;
        public GameConf game_conf;
        public boolean is_channel_share_group;
        public int new_city_posts;
        public NewUserConf new_user_conf;
        public boolean open_ugc_tag;
        public List<PageTabItem> page_tab_list;
        public String post_button_image;
        public boolean post_notice;
        public String post_notice_content;
        public String post_notice_image;
        public int post_notice_limit;
        public int post_summary_limit;
        public int reply_len_limit;
        public Result result;
        public int root_len_limit;
        public int root_line_num_limit;
        public Tag selfie_tag;
        public int selfie_tag_age_max;
        public int selfie_tag_age_min;
        public TagConf tag_conf;
        public int tag_name_limit;
        public int tag_text_limit;
        public String top_comment_entrance;
        public String top_comment_jump_url;
        public boolean use_wrong_tag;
        public String user_location;
        public List<VideoInnerPageConf> video_inner_page_conf;
        public int video_len_limit;

        public Builder() {
            this.video_inner_page_conf = Internal.newMutableList();
            this.page_tab_list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetConfigRes build() {
            return new GetConfigRes(this, super.buildUnknownFields());
        }

        public Builder channel_share_interval(Long r3) {
            this.channel_share_interval = r3.longValue();
            return this;
        }

        public Builder comment_conf(CommentConf r1) {
            this.comment_conf = r1;
            return this;
        }

        public Builder comment_len_limit(Integer r1) {
            this.comment_len_limit = r1.intValue();
            return this;
        }

        public Builder create_tag_ticket(Integer r1) {
            this.create_tag_ticket = r1.intValue();
            return this;
        }

        public Builder default_page_tab(Integer r1) {
            this.default_page_tab = r1.intValue();
            return this;
        }

        public Builder game_conf(GameConf r1) {
            this.game_conf = r1;
            return this;
        }

        public Builder is_channel_share_group(Boolean r1) {
            this.is_channel_share_group = r1.booleanValue();
            return this;
        }

        public Builder new_city_posts(Integer r1) {
            this.new_city_posts = r1.intValue();
            return this;
        }

        public Builder new_user_conf(NewUserConf r1) {
            this.new_user_conf = r1;
            return this;
        }

        public Builder open_ugc_tag(Boolean r1) {
            this.open_ugc_tag = r1.booleanValue();
            return this;
        }

        public Builder page_tab_list(List<PageTabItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.page_tab_list = r1;
            return this;
        }

        public Builder post_button_image(String r1) {
            this.post_button_image = r1;
            return this;
        }

        public Builder post_notice(Boolean r1) {
            this.post_notice = r1.booleanValue();
            return this;
        }

        public Builder post_notice_content(String r1) {
            this.post_notice_content = r1;
            return this;
        }

        public Builder post_notice_image(String r1) {
            this.post_notice_image = r1;
            return this;
        }

        public Builder post_notice_limit(Integer r1) {
            this.post_notice_limit = r1.intValue();
            return this;
        }

        public Builder post_summary_limit(Integer r1) {
            this.post_summary_limit = r1.intValue();
            return this;
        }

        public Builder reply_len_limit(Integer r1) {
            this.reply_len_limit = r1.intValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder root_len_limit(Integer r1) {
            this.root_len_limit = r1.intValue();
            return this;
        }

        public Builder root_line_num_limit(Integer r1) {
            this.root_line_num_limit = r1.intValue();
            return this;
        }

        public Builder selfie_tag(Tag r1) {
            this.selfie_tag = r1;
            return this;
        }

        public Builder selfie_tag_age_max(Integer r1) {
            this.selfie_tag_age_max = r1.intValue();
            return this;
        }

        public Builder selfie_tag_age_min(Integer r1) {
            this.selfie_tag_age_min = r1.intValue();
            return this;
        }

        public Builder tag_conf(TagConf r1) {
            this.tag_conf = r1;
            return this;
        }

        public Builder tag_name_limit(Integer r1) {
            this.tag_name_limit = r1.intValue();
            return this;
        }

        public Builder tag_text_limit(Integer r1) {
            this.tag_text_limit = r1.intValue();
            return this;
        }

        public Builder top_comment_entrance(String r1) {
            this.top_comment_entrance = r1;
            return this;
        }

        public Builder top_comment_jump_url(String r1) {
            this.top_comment_jump_url = r1;
            return this;
        }

        public Builder use_wrong_tag(Boolean r1) {
            this.use_wrong_tag = r1.booleanValue();
            return this;
        }

        public Builder user_location(String r1) {
            this.user_location = r1;
            return this;
        }

        public Builder video_inner_page_conf(List<VideoInnerPageConf> r1) {
            Internal.checkElementsNotNull(r1);
            this.video_inner_page_conf = r1;
            return this;
        }

        public Builder video_len_limit(Integer r1) {
            this.video_len_limit = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ROOT_LEN_LIMIT = 0;
        DEFAULT_COMMENT_LEN_LIMIT = 0;
        DEFAULT_REPLY_LEN_LIMIT = 0;
        DEFAULT_VIDEO_LEN_LIMIT = 0;
        DEFAULT_POST_SUMMARY_LIMIT = 0;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_POST_NOTICE = r1;
        DEFAULT_POST_NOTICE_LIMIT = 0;
        DEFAULT_CREATE_TAG_TICKET = 0;
        DEFAULT_TAG_NAME_LIMIT = 0;
        DEFAULT_TAG_TEXT_LIMIT = 0;
        DEFAULT_OPEN_UGC_TAG = r1;
        DEFAULT_NEW_CITY_POSTS = 0;
        DEFAULT_ROOT_LINE_NUM_LIMIT = 0;
        DEFAULT_DEFAULT_PAGE_TAB = 0;
        DEFAULT_USE_WRONG_TAG = r1;
        DEFAULT_SELFIE_TAG_AGE_MIN = 0;
        DEFAULT_SELFIE_TAG_AGE_MAX = 0;
        DEFAULT_IS_CHANNEL_SHARE_GROUP = r1;
        DEFAULT_CHANNEL_SHARE_INTERVAL = 0L;
    }

    public GetConfigRes(Builder r2, ByteString r3) {
        super(ADAPTER, r3);
        this.result = r2.result;
        this.root_len_limit = Integer.valueOf(r2.root_len_limit);
        this.comment_len_limit = Integer.valueOf(r2.comment_len_limit);
        this.reply_len_limit = Integer.valueOf(r2.reply_len_limit);
        this.video_len_limit = Integer.valueOf(r2.video_len_limit);
        this.post_summary_limit = Integer.valueOf(r2.post_summary_limit);
        this.post_notice = Boolean.valueOf(r2.post_notice);
        this.post_notice_content = r2.post_notice_content;
        this.post_notice_limit = Integer.valueOf(r2.post_notice_limit);
        this.post_notice_image = r2.post_notice_image;
        this.post_button_image = r2.post_button_image;
        this.create_tag_ticket = Integer.valueOf(r2.create_tag_ticket);
        this.tag_name_limit = Integer.valueOf(r2.tag_name_limit);
        this.tag_text_limit = Integer.valueOf(r2.tag_text_limit);
        this.open_ugc_tag = Boolean.valueOf(r2.open_ugc_tag);
        this.comment_conf = r2.comment_conf;
        this.tag_conf = r2.tag_conf;
        this.new_user_conf = r2.new_user_conf;
        this.game_conf = r2.game_conf;
        this.user_location = r2.user_location;
        this.new_city_posts = Integer.valueOf(r2.new_city_posts);
        this.root_line_num_limit = Integer.valueOf(r2.root_line_num_limit);
        this.top_comment_jump_url = r2.top_comment_jump_url;
        this.top_comment_entrance = r2.top_comment_entrance;
        this.video_inner_page_conf = Internal.immutableCopyOf("video_inner_page_conf", r2.video_inner_page_conf);
        this.default_page_tab = Integer.valueOf(r2.default_page_tab);
        this.use_wrong_tag = Boolean.valueOf(r2.use_wrong_tag);
        this.selfie_tag = r2.selfie_tag;
        this.selfie_tag_age_min = Integer.valueOf(r2.selfie_tag_age_min);
        this.selfie_tag_age_max = Integer.valueOf(r2.selfie_tag_age_max);
        this.page_tab_list = Internal.immutableCopyOf("page_tab_list", r2.page_tab_list);
        this.is_channel_share_group = Boolean.valueOf(r2.is_channel_share_group);
        this.channel_share_interval = Long.valueOf(r2.channel_share_interval);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetConfigRes) == true) goto L8;
        return false;
    L8:
        GetConfigRes r6 = (GetConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L77:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L77;
        if (Internal.equals(this.root_len_limit, r6.root_len_limit) == false) goto L77;
        if (Internal.equals(this.comment_len_limit, r6.comment_len_limit) == false) goto L77;
        if (Internal.equals(this.reply_len_limit, r6.reply_len_limit) == false) goto L77;
        if (Internal.equals(this.video_len_limit, r6.video_len_limit) == false) goto L77;
        if (Internal.equals(this.post_summary_limit, r6.post_summary_limit) == false) goto L77;
        if (Internal.equals(this.post_notice, r6.post_notice) == false) goto L77;
        if (Internal.equals(this.post_notice_content, r6.post_notice_content) == false) goto L77;
        if (Internal.equals(this.post_notice_limit, r6.post_notice_limit) == false) goto L77;
        if (Internal.equals(this.post_notice_image, r6.post_notice_image) == false) goto L77;
        if (Internal.equals(this.post_button_image, r6.post_button_image) == false) goto L77;
        if (Internal.equals(this.create_tag_ticket, r6.create_tag_ticket) == false) goto L77;
        if (Internal.equals(this.tag_name_limit, r6.tag_name_limit) == false) goto L77;
        if (Internal.equals(this.tag_text_limit, r6.tag_text_limit) == false) goto L77;
        if (Internal.equals(this.open_ugc_tag, r6.open_ugc_tag) == false) goto L77;
        if (Internal.equals(this.comment_conf, r6.comment_conf) == false) goto L77;
        if (Internal.equals(this.tag_conf, r6.tag_conf) == false) goto L77;
        if (Internal.equals(this.new_user_conf, r6.new_user_conf) == false) goto L77;
        if (Internal.equals(this.game_conf, r6.game_conf) == false) goto L77;
        if (Internal.equals(this.user_location, r6.user_location) == false) goto L77;
        if (Internal.equals(this.new_city_posts, r6.new_city_posts) == false) goto L77;
        if (Internal.equals(this.root_line_num_limit, r6.root_line_num_limit) == false) goto L77;
        if (Internal.equals(this.top_comment_jump_url, r6.top_comment_jump_url) == false) goto L77;
        if (Internal.equals(this.top_comment_entrance, r6.top_comment_entrance) == false) goto L77;
        if (this.video_inner_page_conf.equals(r6.video_inner_page_conf) == false) goto L77;
        if (Internal.equals(this.default_page_tab, r6.default_page_tab) == false) goto L77;
        if (Internal.equals(this.use_wrong_tag, r6.use_wrong_tag) == false) goto L77;
        if (Internal.equals(this.selfie_tag, r6.selfie_tag) == false) goto L77;
        if (Internal.equals(this.selfie_tag_age_min, r6.selfie_tag_age_min) == false) goto L77;
        if (Internal.equals(this.selfie_tag_age_max, r6.selfie_tag_age_max) == false) goto L77;
        if (this.page_tab_list.equals(r6.page_tab_list) == false) goto L77;
        if (Internal.equals(this.is_channel_share_group, r6.is_channel_share_group) == false) goto L77;
        if (Internal.equals(this.channel_share_interval, r6.channel_share_interval) == false) goto L77;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L129;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.root_len_limit;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.comment_len_limit;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.reply_len_limit;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.video_len_limit;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.post_summary_limit;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Boolean r21 = this.post_notice;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.post_notice_content;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Integer r27 = this.post_notice_limit;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.post_notice_image;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.post_button_image;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Integer r36 = this.create_tag_ticket;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Integer r39 = this.tag_name_limit;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Integer r42 = this.tag_text_limit;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        Boolean r45 = this.open_ugc_tag;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        CommentConf r48 = this.comment_conf;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        TagConf r51 = this.tag_conf;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        NewUserConf r54 = this.new_user_conf;
        if (r54 == null) goto L75;
        int r55 = r54.hashCode();
    L76:
        int r56 = (r53 + r55) * 37;
        GameConf r57 = this.game_conf;
        if (r57 == null) goto L79;
        int r58 = r57.hashCode();
    L80:
        int r59 = (r56 + r58) * 37;
        String r60 = this.user_location;
        if (r60 == null) goto L83;
        int r61 = r60.hashCode();
    L84:
        int r62 = (r59 + r61) * 37;
        Integer r63 = this.new_city_posts;
        if (r63 == null) goto L87;
        int r64 = r63.hashCode();
    L88:
        int r65 = (r62 + r64) * 37;
        Integer r66 = this.root_line_num_limit;
        if (r66 == null) goto L91;
        int r67 = r66.hashCode();
    L92:
        int r68 = (r65 + r67) * 37;
        String r69 = this.top_comment_jump_url;
        if (r69 == null) goto L95;
        int r70 = r69.hashCode();
    L96:
        int r71 = (r68 + r70) * 37;
        String r72 = this.top_comment_entrance;
        if (r72 == null) goto L99;
        int r73 = r72.hashCode();
    L100:
        int r74 = (((r71 + r73) * 37) + this.video_inner_page_conf.hashCode()) * 37;
        Integer r75 = this.default_page_tab;
        if (r75 == null) goto L103;
        int r76 = r75.hashCode();
    L104:
        int r77 = (r74 + r76) * 37;
        Boolean r78 = this.use_wrong_tag;
        if (r78 == null) goto L107;
        int r79 = r78.hashCode();
    L108:
        int r80 = (r77 + r79) * 37;
        Tag r81 = this.selfie_tag;
        if (r81 == null) goto L111;
        int r82 = r81.hashCode();
    L112:
        int r83 = (r80 + r82) * 37;
        Integer r84 = this.selfie_tag_age_min;
        if (r84 == null) goto L115;
        int r85 = r84.hashCode();
    L116:
        int r86 = (r83 + r85) * 37;
        Integer r87 = this.selfie_tag_age_max;
        if (r87 == null) goto L119;
        int r88 = r87.hashCode();
    L120:
        int r89 = (((r86 + r88) * 37) + this.page_tab_list.hashCode()) * 37;
        Boolean r90 = this.is_channel_share_group;
        if (r90 == null) goto L123;
        int r91 = r90.hashCode();
    L124:
        int r92 = (r89 + r91) * 37;
        Long r93 = this.channel_share_interval;
        if (r93 == null) goto L127;
        r3 = r93.hashCode();
    L127:
        int r94 = r92 + r3;
        this.hashCode = r94;
        return r94;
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
    L129:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.root_len_limit = this.root_len_limit.intValue();
        r0.comment_len_limit = this.comment_len_limit.intValue();
        r0.reply_len_limit = this.reply_len_limit.intValue();
        r0.video_len_limit = this.video_len_limit.intValue();
        r0.post_summary_limit = this.post_summary_limit.intValue();
        r0.post_notice = this.post_notice.booleanValue();
        r0.post_notice_content = this.post_notice_content;
        r0.post_notice_limit = this.post_notice_limit.intValue();
        r0.post_notice_image = this.post_notice_image;
        r0.post_button_image = this.post_button_image;
        r0.create_tag_ticket = this.create_tag_ticket.intValue();
        r0.tag_name_limit = this.tag_name_limit.intValue();
        r0.tag_text_limit = this.tag_text_limit.intValue();
        r0.open_ugc_tag = this.open_ugc_tag.booleanValue();
        r0.comment_conf = this.comment_conf;
        r0.tag_conf = this.tag_conf;
        r0.new_user_conf = this.new_user_conf;
        r0.game_conf = this.game_conf;
        r0.user_location = this.user_location;
        r0.new_city_posts = this.new_city_posts.intValue();
        r0.root_line_num_limit = this.root_line_num_limit.intValue();
        r0.top_comment_jump_url = this.top_comment_jump_url;
        r0.top_comment_entrance = this.top_comment_entrance;
        r0.video_inner_page_conf = Internal.copyOf(this.video_inner_page_conf);
        r0.default_page_tab = this.default_page_tab.intValue();
        r0.use_wrong_tag = this.use_wrong_tag.booleanValue();
        r0.selfie_tag = this.selfie_tag;
        r0.selfie_tag_age_min = this.selfie_tag_age_min.intValue();
        r0.selfie_tag_age_max = this.selfie_tag_age_max.intValue();
        r0.page_tab_list = Internal.copyOf(this.page_tab_list);
        r0.is_channel_share_group = this.is_channel_share_group.booleanValue();
        r0.channel_share_interval = this.channel_share_interval.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
