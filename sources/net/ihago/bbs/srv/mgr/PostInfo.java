package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import biz.PluginInfo;
import com.alibaba.sdk.android.oss_android_sdk.BuildConfig;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import net.ihago.bbs.srv.entity.Post;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class PostInfo extends AndroidMessage<PostInfo, Builder> {
    public static final ProtoAdapter<PostInfo> ADAPTER = null;
    public static final Parcelable.Creator<PostInfo> CREATOR = null;
    public static final Boolean DEFAULT_ABLE_SHARE = null;
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_DISTANCE = "";
    public static final Boolean DEFAULT_IS_TOP_COMMENT = null;
    public static final Boolean DEFAULT_LIKED = null;
    public static final Long DEFAULT_LIKE_COUNT = null;
    public static final Integer DEFAULT_POST_TYPE = null;
    public static final String DEFAULT_RECC_REASON = "";
    public static final Long DEFAULT_REPLY_COUNT = null;
    public static final String DEFAULT_VIEW_COUNT = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 60)
    public final Boolean able_share;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.ChannelAct#ADAPTER", tag = 91)
    public final ChannelAct channel_act;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.ChannelShare#ADAPTER", tag = 101)
    public final ChannelShare channel_share;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 53)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 52)
    public final String distance;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.ExtraData#ADAPTER", tag = 54)
    public final ExtraData extra_data;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.ExtraUserData#ADAPTER", tag = 55)
    public final ExtraUserData extra_user_data;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.FamilyGroup#ADAPTER", tag = 90)
    public final FamilyGroup family;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.GameBanner#ADAPTER", tag = 57)
    public final GameBanner game_banner;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 81)
    public final Boolean is_top_comment;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.KTVData#ADAPTER", tag = 56)
    public final KTVData ktv_data;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 41)
    public final Long like_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 48)
    public final Boolean liked;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.LikeItem#ADAPTER", label = WireField.Label.REPEATED, tag = 58)
    public final List<LikeItem> liked_items;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.OperationDetail#ADAPTER", tag = 100)
    public final OperationDetail operation_detail;

    @WireField(adapter = "biz.PluginInfo#ADAPTER", tag = ModuleDescriptor.MODULE_VERSION)
    public final PluginInfo plugin_info;

    @WireField(adapter = "net.ihago.bbs.srv.entity.Post#ADAPTER", tag = 1)
    public final Post post;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 51)
    public final Integer post_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String recc_reason;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = BuildConfig.VERSION_CODE)
    public final Long reply_count;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.PostInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 50)
    public final List<PostInfo> replys;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.PostInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 80)
    public final List<PostInfo> top_comments;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 42)
    public final String view_count;

    public static final class Builder extends Message.Builder<PostInfo, Builder> {
        public boolean able_share;
        public ChannelAct channel_act;
        public ChannelShare channel_share;
        public String cid;
        public String distance;
        public ExtraData extra_data;
        public ExtraUserData extra_user_data;
        public FamilyGroup family;
        public GameBanner game_banner;
        public boolean is_top_comment;
        public KTVData ktv_data;
        public long like_count;
        public boolean liked;
        public List<LikeItem> liked_items;
        public OperationDetail operation_detail;
        public PluginInfo plugin_info;
        public Post post;
        public int post_type;
        public String recc_reason;
        public long reply_count;
        public List<PostInfo> replys;
        public List<PostInfo> top_comments;
        public String view_count;

        public Builder() {
            this.replys = Internal.newMutableList();
            this.liked_items = Internal.newMutableList();
            this.top_comments = Internal.newMutableList();
        }

        public Builder able_share(Boolean r1) {
            this.able_share = r1.booleanValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PostInfo build() {
            return new PostInfo(this, super.buildUnknownFields());
        }

        public Builder channel_act(ChannelAct r1) {
            this.channel_act = r1;
            return this;
        }

        public Builder channel_share(ChannelShare r1) {
            this.channel_share = r1;
            return this;
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder distance(String r1) {
            this.distance = r1;
            return this;
        }

        public Builder extra_data(ExtraData r1) {
            this.extra_data = r1;
            return this;
        }

        public Builder extra_user_data(ExtraUserData r1) {
            this.extra_user_data = r1;
            return this;
        }

        public Builder family(FamilyGroup r1) {
            this.family = r1;
            return this;
        }

        public Builder game_banner(GameBanner r1) {
            this.game_banner = r1;
            return this;
        }

        public Builder is_top_comment(Boolean r1) {
            this.is_top_comment = r1.booleanValue();
            return this;
        }

        public Builder ktv_data(KTVData r1) {
            this.ktv_data = r1;
            return this;
        }

        public Builder like_count(Long r3) {
            this.like_count = r3.longValue();
            return this;
        }

        public Builder liked(Boolean r1) {
            this.liked = r1.booleanValue();
            return this;
        }

        public Builder liked_items(List<LikeItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.liked_items = r1;
            return this;
        }

        public Builder operation_detail(OperationDetail r1) {
            this.operation_detail = r1;
            return this;
        }

        public Builder plugin_info(PluginInfo r1) {
            this.plugin_info = r1;
            return this;
        }

        public Builder post(Post r1) {
            this.post = r1;
            return this;
        }

        public Builder post_type(Integer r1) {
            this.post_type = r1.intValue();
            return this;
        }

        public Builder recc_reason(String r1) {
            this.recc_reason = r1;
            return this;
        }

        public Builder reply_count(Long r3) {
            this.reply_count = r3.longValue();
            return this;
        }

        public Builder replys(List<PostInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.replys = r1;
            return this;
        }

        public Builder top_comments(List<PostInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.top_comments = r1;
            return this;
        }

        public Builder view_count(String r1) {
            this.view_count = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PostInfo> r0 = ProtoAdapter.newMessageAdapter(PostInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_REPLY_COUNT = 0L;
        DEFAULT_LIKE_COUNT = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_LIKED = r1;
        DEFAULT_POST_TYPE = 0;
        DEFAULT_ABLE_SHARE = r1;
        DEFAULT_IS_TOP_COMMENT = r1;
    }

    public PostInfo(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.post = r3.post;
        this.recc_reason = r3.recc_reason;
        this.reply_count = Long.valueOf(r3.reply_count);
        this.like_count = Long.valueOf(r3.like_count);
        this.view_count = r3.view_count;
        this.liked = Boolean.valueOf(r3.liked);
        this.replys = Internal.immutableCopyOf("replys", r3.replys);
        this.post_type = Integer.valueOf(r3.post_type);
        this.distance = r3.distance;
        this.cid = r3.cid;
        this.extra_data = r3.extra_data;
        this.extra_user_data = r3.extra_user_data;
        this.ktv_data = r3.ktv_data;
        this.game_banner = r3.game_banner;
        this.liked_items = Internal.immutableCopyOf("liked_items", r3.liked_items);
        this.able_share = Boolean.valueOf(r3.able_share);
        this.plugin_info = r3.plugin_info;
        this.top_comments = Internal.immutableCopyOf("top_comments", r3.top_comments);
        this.is_top_comment = Boolean.valueOf(r3.is_top_comment);
        this.family = r3.family;
        this.channel_act = r3.channel_act;
        this.operation_detail = r3.operation_detail;
        this.channel_share = r3.channel_share;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PostInfo) == true) goto L8;
        return false;
    L8:
        PostInfo r6 = (PostInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L57:
        return false;
    L11:
        if (Internal.equals(this.post, r6.post) == false) goto L57;
        if (Internal.equals(this.recc_reason, r6.recc_reason) == false) goto L57;
        if (Internal.equals(this.reply_count, r6.reply_count) == false) goto L57;
        if (Internal.equals(this.like_count, r6.like_count) == false) goto L57;
        if (Internal.equals(this.view_count, r6.view_count) == false) goto L57;
        if (Internal.equals(this.liked, r6.liked) == false) goto L57;
        if (this.replys.equals(r6.replys) == false) goto L57;
        if (Internal.equals(this.post_type, r6.post_type) == false) goto L57;
        if (Internal.equals(this.distance, r6.distance) == false) goto L57;
        if (Internal.equals(this.cid, r6.cid) == false) goto L57;
        if (Internal.equals(this.extra_data, r6.extra_data) == false) goto L57;
        if (Internal.equals(this.extra_user_data, r6.extra_user_data) == false) goto L57;
        if (Internal.equals(this.ktv_data, r6.ktv_data) == false) goto L57;
        if (Internal.equals(this.game_banner, r6.game_banner) == false) goto L57;
        if (this.liked_items.equals(r6.liked_items) == false) goto L57;
        if (Internal.equals(this.able_share, r6.able_share) == false) goto L57;
        if (Internal.equals(this.plugin_info, r6.plugin_info) == false) goto L57;
        if (this.top_comments.equals(r6.top_comments) == false) goto L57;
        if (Internal.equals(this.is_top_comment, r6.is_top_comment) == false) goto L57;
        if (Internal.equals(this.family, r6.family) == false) goto L57;
        if (Internal.equals(this.channel_act, r6.channel_act) == false) goto L57;
        if (Internal.equals(this.operation_detail, r6.operation_detail) == false) goto L57;
        if (Internal.equals(this.channel_share, r6.channel_share) == false) goto L57;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L85;
        int r1 = unknownFields().hashCode() * 37;
        Post r2 = this.post;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.recc_reason;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.reply_count;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.like_count;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.view_count;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Boolean r18 = this.liked;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (((r17 + r19) * 37) + this.replys.hashCode()) * 37;
        Integer r21 = this.post_type;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.distance;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.cid;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        ExtraData r30 = this.extra_data;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        ExtraUserData r33 = this.extra_user_data;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        KTVData r36 = this.ktv_data;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        GameBanner r39 = this.game_banner;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (((r38 + r40) * 37) + this.liked_items.hashCode()) * 37;
        Boolean r42 = this.able_share;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        PluginInfo r45 = this.plugin_info;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (((r44 + r46) * 37) + this.top_comments.hashCode()) * 37;
        Boolean r48 = this.is_top_comment;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        FamilyGroup r51 = this.family;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        ChannelAct r54 = this.channel_act;
        if (r54 == null) goto L75;
        int r55 = r54.hashCode();
    L76:
        int r56 = (r53 + r55) * 37;
        OperationDetail r57 = this.operation_detail;
        if (r57 == null) goto L79;
        int r58 = r57.hashCode();
    L80:
        int r59 = (r56 + r58) * 37;
        ChannelShare r60 = this.channel_share;
        if (r60 == null) goto L83;
        r3 = r60.hashCode();
    L83:
        int r61 = r59 + r3;
        this.hashCode = r61;
        return r61;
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
    L85:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.post = this.post;
        r0.recc_reason = this.recc_reason;
        r0.reply_count = this.reply_count.longValue();
        r0.like_count = this.like_count.longValue();
        r0.view_count = this.view_count;
        r0.liked = this.liked.booleanValue();
        r0.replys = Internal.copyOf(this.replys);
        r0.post_type = this.post_type.intValue();
        r0.distance = this.distance;
        r0.cid = this.cid;
        r0.extra_data = this.extra_data;
        r0.extra_user_data = this.extra_user_data;
        r0.ktv_data = this.ktv_data;
        r0.game_banner = this.game_banner;
        r0.liked_items = Internal.copyOf(this.liked_items);
        r0.able_share = this.able_share.booleanValue();
        r0.plugin_info = this.plugin_info;
        r0.top_comments = Internal.copyOf(this.top_comments);
        r0.is_top_comment = this.is_top_comment.booleanValue();
        r0.family = this.family;
        r0.channel_act = this.channel_act;
        r0.operation_detail = this.operation_detail;
        r0.channel_share = this.channel_share;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
