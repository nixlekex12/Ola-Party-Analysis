package net.ihago.bbs.srv.entity;

import android.os.Parcelable;
import biz.UserInfo;
import com.alibaba.sdk.android.oss_android_sdk.BuildConfig;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.List;
import net.ihago.base.tag.Tag;
import okio.ByteString;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
public final class Post extends AndroidMessage<Post, Builder> {
    public static final ProtoAdapter<Post> ADAPTER = null;
    public static final Parcelable.Creator<Post> CREATOR = null;
    public static final String DEFAULT_CHANNEL_SHARE_CID = "";
    public static final String DEFAULT_CID = "";
    public static final Long DEFAULT_CREATED_TIME = null;
    public static final String DEFAULT_EXTEND = "";
    public static final Boolean DEFAULT_IS_CHANNEL_SHOW_OFF = null;
    public static final Boolean DEFAULT_IS_MATCH_TAG = null;
    public static final Float DEFAULT_LAT = null;
    public static final Float DEFAULT_LNG = null;
    public static final String DEFAULT_LOCATION = "";
    public static final Long DEFAULT_MODIFY_TIME = null;
    public static final String DEFAULT_NAMESPACE = "";
    public static final String DEFAULT_PARENT_ID = "";
    public static final String DEFAULT_POST_ID = "";
    public static final Integer DEFAULT_PRODUCE_MODE = null;
    public static final Integer DEFAULT_PUNISH_REASON = null;
    public static final String DEFAULT_ROOT_ID = "";
    public static final Integer DEFAULT_SOURCE = null;
    public static final Integer DEFAULT_SPIDER_SOURCE = null;
    public static final String DEFAULT_SPIDER_VID = "";
    public static final Integer DEFAULT_STATUS = null;
    public static final String DEFAULT_TITLE = "";
    public static final Integer DEFAULT_VERIFY_STATUS = null;
    public static final Integer DEFAULT_VISIBILITY = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 65)
    public final String channel_share_cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 63)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 30)
    public final Long created_time;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 5)
    public final UserInfo creator_userinfo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 50)
    public final String extend;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 64)
    public final Boolean is_channel_show_off;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = BuildConfig.VERSION_CODE)
    public final Boolean is_match_tag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 21)
    public final Float lat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 20)
    public final Float lng;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final String location;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final Long modify_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = TJ.FLAG_FORCESSE2)
    public final String namespace;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String parent_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String post_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 62)
    public final Integer produce_mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 41)
    public final Integer punish_reason;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 6)
    public final UserInfo reply_at_userinfo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String root_id;

    @WireField(adapter = "net.ihago.bbs.srv.entity.PostSection#ADAPTER", label = WireField.Label.REPEATED, tag = 9)
    public final List<PostSection> sections;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 33)
    public final Integer source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 60)
    public final Integer spider_source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 61)
    public final String spider_vid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer status;

    @WireField(adapter = "net.ihago.base.tag.Tag#ADAPTER", label = WireField.Label.REPEATED, tag = 8)
    public final List<Tag> tags;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer verify_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 34)
    public final Integer visibility;

    public static final class Builder extends Message.Builder<Post, Builder> {
        public String channel_share_cid;
        public String cid;
        public long created_time;
        public UserInfo creator_userinfo;
        public String extend;
        public boolean is_channel_show_off;
        public boolean is_match_tag;
        public float lat;
        public float lng;
        public String location;
        public long modify_time;
        public String namespace;
        public String parent_id;
        public String post_id;
        public int produce_mode;
        public int punish_reason;
        public UserInfo reply_at_userinfo;
        public String root_id;
        public List<PostSection> sections;
        public int source;
        public int spider_source;
        public String spider_vid;
        public int status;
        public List<Tag> tags;
        public String title;
        public int verify_status;
        public int visibility;

        public Builder() {
            this.tags = Internal.newMutableList();
            this.sections = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Post build() {
            return new Post(this, super.buildUnknownFields());
        }

        public Builder channel_share_cid(String r1) {
            this.channel_share_cid = r1;
            return this;
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder created_time(Long r3) {
            this.created_time = r3.longValue();
            return this;
        }

        public Builder creator_userinfo(UserInfo r1) {
            this.creator_userinfo = r1;
            return this;
        }

        public Builder extend(String r1) {
            this.extend = r1;
            return this;
        }

        public Builder is_channel_show_off(Boolean r1) {
            this.is_channel_show_off = r1.booleanValue();
            return this;
        }

        public Builder is_match_tag(Boolean r1) {
            this.is_match_tag = r1.booleanValue();
            return this;
        }

        public Builder lat(Float r1) {
            this.lat = r1.floatValue();
            return this;
        }

        public Builder lng(Float r1) {
            this.lng = r1.floatValue();
            return this;
        }

        public Builder location(String r1) {
            this.location = r1;
            return this;
        }

        public Builder modify_time(Long r3) {
            this.modify_time = r3.longValue();
            return this;
        }

        public Builder namespace(String r1) {
            this.namespace = r1;
            return this;
        }

        public Builder parent_id(String r1) {
            this.parent_id = r1;
            return this;
        }

        public Builder post_id(String r1) {
            this.post_id = r1;
            return this;
        }

        public Builder produce_mode(Integer r1) {
            this.produce_mode = r1.intValue();
            return this;
        }

        public Builder punish_reason(Integer r1) {
            this.punish_reason = r1.intValue();
            return this;
        }

        public Builder reply_at_userinfo(UserInfo r1) {
            this.reply_at_userinfo = r1;
            return this;
        }

        public Builder root_id(String r1) {
            this.root_id = r1;
            return this;
        }

        public Builder sections(List<PostSection> r1) {
            Internal.checkElementsNotNull(r1);
            this.sections = r1;
            return this;
        }

        public Builder source(Integer r1) {
            this.source = r1.intValue();
            return this;
        }

        public Builder spider_source(Integer r1) {
            this.spider_source = r1.intValue();
            return this;
        }

        public Builder spider_vid(String r1) {
            this.spider_vid = r1;
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }

        public Builder tags(List<Tag> r1) {
            Internal.checkElementsNotNull(r1);
            this.tags = r1;
            return this;
        }

        public Builder title(String r1) {
            this.title = r1;
            return this;
        }

        public Builder verify_status(Integer r1) {
            this.verify_status = r1.intValue();
            return this;
        }

        public Builder visibility(Integer r1) {
            this.visibility = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<Post> r0 = ProtoAdapter.newMessageAdapter(Post.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_STATUS = 0;
        DEFAULT_VERIFY_STATUS = 0;
        Float r1 = Float.valueOf(0.0f);
        DEFAULT_LNG = r1;
        DEFAULT_LAT = r1;
        DEFAULT_CREATED_TIME = 0L;
        DEFAULT_MODIFY_TIME = 0L;
        DEFAULT_SOURCE = 0;
        DEFAULT_VISIBILITY = 0;
        Boolean r2 = Boolean.FALSE;
        DEFAULT_IS_MATCH_TAG = r2;
        DEFAULT_PUNISH_REASON = 0;
        DEFAULT_SPIDER_SOURCE = 0;
        DEFAULT_PRODUCE_MODE = 0;
        DEFAULT_IS_CHANNEL_SHOW_OFF = r2;
    }

    public Post(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.post_id = r3.post_id;
        this.root_id = r3.root_id;
        this.parent_id = r3.parent_id;
        this.creator_userinfo = r3.creator_userinfo;
        this.reply_at_userinfo = r3.reply_at_userinfo;
        this.title = r3.title;
        this.tags = Internal.immutableCopyOf("tags", r3.tags);
        this.sections = Internal.immutableCopyOf("sections", r3.sections);
        this.status = Integer.valueOf(r3.status);
        this.verify_status = Integer.valueOf(r3.verify_status);
        this.lng = Float.valueOf(r3.lng);
        this.lat = Float.valueOf(r3.lat);
        this.location = r3.location;
        this.created_time = Long.valueOf(r3.created_time);
        this.modify_time = Long.valueOf(r3.modify_time);
        this.namespace = r3.namespace;
        this.source = Integer.valueOf(r3.source);
        this.visibility = Integer.valueOf(r3.visibility);
        this.is_match_tag = Boolean.valueOf(r3.is_match_tag);
        this.punish_reason = Integer.valueOf(r3.punish_reason);
        this.extend = r3.extend;
        this.spider_source = Integer.valueOf(r3.spider_source);
        this.spider_vid = r3.spider_vid;
        this.produce_mode = Integer.valueOf(r3.produce_mode);
        this.cid = r3.cid;
        this.is_channel_show_off = Boolean.valueOf(r3.is_channel_show_off);
        this.channel_share_cid = r3.channel_share_cid;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Post) == true) goto L8;
        return false;
    L8:
        Post r6 = (Post) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L65:
        return false;
    L11:
        if (Internal.equals(this.post_id, r6.post_id) == false) goto L65;
        if (Internal.equals(this.root_id, r6.root_id) == false) goto L65;
        if (Internal.equals(this.parent_id, r6.parent_id) == false) goto L65;
        if (Internal.equals(this.creator_userinfo, r6.creator_userinfo) == false) goto L65;
        if (Internal.equals(this.reply_at_userinfo, r6.reply_at_userinfo) == false) goto L65;
        if (Internal.equals(this.title, r6.title) == false) goto L65;
        if (this.tags.equals(r6.tags) == false) goto L65;
        if (this.sections.equals(r6.sections) == false) goto L65;
        if (Internal.equals(this.status, r6.status) == false) goto L65;
        if (Internal.equals(this.verify_status, r6.verify_status) == false) goto L65;
        if (Internal.equals(this.lng, r6.lng) == false) goto L65;
        if (Internal.equals(this.lat, r6.lat) == false) goto L65;
        if (Internal.equals(this.location, r6.location) == false) goto L65;
        if (Internal.equals(this.created_time, r6.created_time) == false) goto L65;
        if (Internal.equals(this.modify_time, r6.modify_time) == false) goto L65;
        if (Internal.equals(this.namespace, r6.namespace) == false) goto L65;
        if (Internal.equals(this.source, r6.source) == false) goto L65;
        if (Internal.equals(this.visibility, r6.visibility) == false) goto L65;
        if (Internal.equals(this.is_match_tag, r6.is_match_tag) == false) goto L65;
        if (Internal.equals(this.punish_reason, r6.punish_reason) == false) goto L65;
        if (Internal.equals(this.extend, r6.extend) == false) goto L65;
        if (Internal.equals(this.spider_source, r6.spider_source) == false) goto L65;
        if (Internal.equals(this.spider_vid, r6.spider_vid) == false) goto L65;
        if (Internal.equals(this.produce_mode, r6.produce_mode) == false) goto L65;
        if (Internal.equals(this.cid, r6.cid) == false) goto L65;
        if (Internal.equals(this.is_channel_show_off, r6.is_channel_show_off) == false) goto L65;
        if (Internal.equals(this.channel_share_cid, r6.channel_share_cid) == false) goto L65;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L105;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.post_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.root_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.parent_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        UserInfo r12 = this.creator_userinfo;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        UserInfo r15 = this.reply_at_userinfo;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.title;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (((((r17 + r19) * 37) + this.tags.hashCode()) * 37) + this.sections.hashCode()) * 37;
        Integer r21 = this.status;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.verify_status;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Float r27 = this.lng;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Float r30 = this.lat;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.location;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Long r36 = this.created_time;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Long r39 = this.modify_time;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        String r42 = this.namespace;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        Integer r45 = this.source;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        Integer r48 = this.visibility;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        Boolean r51 = this.is_match_tag;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        Integer r54 = this.punish_reason;
        if (r54 == null) goto L75;
        int r55 = r54.hashCode();
    L76:
        int r56 = (r53 + r55) * 37;
        String r57 = this.extend;
        if (r57 == null) goto L79;
        int r58 = r57.hashCode();
    L80:
        int r59 = (r56 + r58) * 37;
        Integer r60 = this.spider_source;
        if (r60 == null) goto L83;
        int r61 = r60.hashCode();
    L84:
        int r62 = (r59 + r61) * 37;
        String r63 = this.spider_vid;
        if (r63 == null) goto L87;
        int r64 = r63.hashCode();
    L88:
        int r65 = (r62 + r64) * 37;
        Integer r66 = this.produce_mode;
        if (r66 == null) goto L91;
        int r67 = r66.hashCode();
    L92:
        int r68 = (r65 + r67) * 37;
        String r69 = this.cid;
        if (r69 == null) goto L95;
        int r70 = r69.hashCode();
    L96:
        int r71 = (r68 + r70) * 37;
        Boolean r72 = this.is_channel_show_off;
        if (r72 == null) goto L99;
        int r73 = r72.hashCode();
    L100:
        int r74 = (r71 + r73) * 37;
        String r75 = this.channel_share_cid;
        if (r75 == null) goto L103;
        r3 = r75.hashCode();
    L103:
        int r76 = r74 + r3;
        this.hashCode = r76;
        return r76;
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
    L105:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.post_id = this.post_id;
        r0.root_id = this.root_id;
        r0.parent_id = this.parent_id;
        r0.creator_userinfo = this.creator_userinfo;
        r0.reply_at_userinfo = this.reply_at_userinfo;
        r0.title = this.title;
        r0.tags = Internal.copyOf(this.tags);
        r0.sections = Internal.copyOf(this.sections);
        r0.status = this.status.intValue();
        r0.verify_status = this.verify_status.intValue();
        r0.lng = this.lng.floatValue();
        r0.lat = this.lat.floatValue();
        r0.location = this.location;
        r0.created_time = this.created_time.longValue();
        r0.modify_time = this.modify_time.longValue();
        r0.namespace = this.namespace;
        r0.source = this.source.intValue();
        r0.visibility = this.visibility.intValue();
        r0.is_match_tag = this.is_match_tag.booleanValue();
        r0.punish_reason = this.punish_reason.intValue();
        r0.extend = this.extend;
        r0.spider_source = this.spider_source.intValue();
        r0.spider_vid = this.spider_vid;
        r0.produce_mode = this.produce_mode.intValue();
        r0.cid = this.cid;
        r0.is_channel_show_off = this.is_channel_show_off.booleanValue();
        r0.channel_share_cid = this.channel_share_cid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
