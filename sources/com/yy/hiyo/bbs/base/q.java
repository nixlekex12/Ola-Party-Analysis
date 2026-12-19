package com.yy.hiyo.bbs.base;

import androidx.annotation.WorkerThread;
import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.g0;
import com.yy.base.utils.p1;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.o0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommentReplyPostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommentReplyReplyPostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommentTextPostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.PostDetailNotVideoTypeItemInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.PostDetailVideoTypeItemInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.UnknowPostInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.KtvSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.PostImage;
import com.yy.hiyo.bbs.base.bean.sectioninfo.TextSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import java.lang.reflect.GenericDeclaration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.tag.Tag;
import net.ihago.bbs.srv.entity.Post;
import net.ihago.bbs.srv.entity.PostSecType;
import net.ihago.bbs.srv.entity.PostSection;
import net.ihago.bbs.srv.entity.PostType;
import net.ihago.bbs.srv.mgr.AlbumInfo;
import net.ihago.bbs.srv.mgr.ChannelShare;
import net.ihago.bbs.srv.mgr.ExtraData;
import net.ihago.bbs.srv.mgr.ExtraUserData;
import net.ihago.bbs.srv.mgr.FamilyGroup;
import net.ihago.bbs.srv.mgr.KTVData;
import net.ihago.bbs.srv.mgr.LikeItem;
import net.ihago.bbs.srv.mgr.OperationDetail;
import net.ihago.bbs.srv.mgr.PostInfo;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@WorkerThread
@SourceDebugExtension
public final class q {

    @NotNull
    public static final q a = null;

    static {
        a = new q();
    }

    private q() {
    }

    private final void a() {
        if (com.yy.base.env.l.E() == true) goto L5;
        return;
    L5:
        if (com.yy.base.taskexecutor.u.O() == false) goto L9;
        com.yy.base.logger.m.d("BbsPostInfoFactory", "post 数据很大，需要在 子线程解析数据", new Object[0]);
        return;
    }

    private final BasePostInfo c(HashMap<Integer, com.yy.hiyo.bbs.base.bean.sectioninfo.b> r12, int r13) {
        com.yy.hiyo.bbs.base.bean.sectioninfo.b r0 = r12.get(1);
        com.yy.hiyo.bbs.base.bean.sectioninfo.c r2 = null;
        if (r0 == null) goto L5;
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.bbs.base.bean.sectioninfo.TextSectionInfo");
        TextSectionInfo r4 = (TextSectionInfo) r0;
    L6:
        com.yy.hiyo.bbs.base.bean.sectioninfo.b r1 = r12.get(2);
        if (r1 == null) goto L9;
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.bbs.base.bean.sectioninfo.ImageSectionInfo");
        com.yy.hiyo.bbs.base.bean.sectioninfo.m r6 = (com.yy.hiyo.bbs.base.bean.sectioninfo.m) r1;
    L10:
        com.yy.hiyo.bbs.base.bean.sectioninfo.b r3 = r12.get(3);
        if (r3 == null) goto L13;
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo");
        VideoSectionInfo r5 = (VideoSectionInfo) r3;
    L14:
        com.yy.hiyo.bbs.base.bean.sectioninfo.b r7 = r12.get(5);
        if (r7 == null) goto L17;
        Intrinsics.f(r7, "null cannot be cast to non-null type com.yy.hiyo.bbs.base.bean.sectioninfo.KtvSectionInfo");
        KtvSectionInfo r8 = (KtvSectionInfo) r7;
    L18:
        com.yy.hiyo.bbs.base.bean.sectioninfo.b r9 = r12.get(7);
        if (r9 == null) goto L21;
        Intrinsics.f(r9, "null cannot be cast to non-null type com.yy.hiyo.bbs.base.bean.sectioninfo.BannerSectionInfo");
        com.yy.hiyo.bbs.base.bean.sectioninfo.a r10 = (com.yy.hiyo.bbs.base.bean.sectioninfo.a) r9;
    L22:
        com.yy.hiyo.bbs.base.bean.sectioninfo.b r11 = r12.get(8);
        if (r11 == null) goto L25;
        Intrinsics.f(r11, "null cannot be cast to non-null type com.yy.hiyo.bbs.base.bean.sectioninfo.FamilyPartySectionInfo");
        com.yy.hiyo.bbs.base.bean.sectioninfo.d r14 = (com.yy.hiyo.bbs.base.bean.sectioninfo.d) r11;
    L26:
        com.yy.hiyo.bbs.base.bean.sectioninfo.b r15 = r12.get(9);
        if (r15 == null) goto L29;
        Intrinsics.f(r15, "null cannot be cast to non-null type com.yy.hiyo.bbs.base.bean.sectioninfo.ChannelPartySectionInfo");
        r2 = (com.yy.hiyo.bbs.base.bean.sectioninfo.c) r15;
    L29:
        com.yy.hiyo.bbs.base.bean.sectioninfo.c r16 = r2;
        if (r13 != PostType.POST_TYPE_COMMENT.getValue()) goto L34;
        return new CommentTextPostInfo(r4);
    L34:
        if (r13 != PostType.POST_TYPE_REPLY.getValue()) goto L38;
        return new CommentReplyPostInfo(r4);
    L38:
        if (r13 == PostType.POST_TYPE_REPLY_REPLY.getValue()) goto L40;
        if (r5 == null) goto L44;
        return new PostDetailVideoTypeItemInfo(r4, r5, r6, r8, r10, r14, r16);
    L44:
        return new PostDetailNotVideoTypeItemInfo(r4, r5, r6, r8, r10, r14, r16);
    L40:
        return new CommentReplyReplyPostInfo(r4);
    L25:
        r14 = null;
        goto L26
    L21:
        r10 = null;
        goto L22
    L17:
        r8 = null;
        goto L18
    L13:
        r5 = null;
        goto L14
    L9:
        r6 = null;
        goto L10
    L5:
        r4 = null;
        goto L6
    }

    private final BasePostInfo d(Post r8, int r9) {
        List<PostSection> r0 = r8.sections;
        Intrinsics.checkNotNullExpressionValue(r0, "bbsPost.sections");
        String r1 = r8.post_id;
        Intrinsics.checkNotNullExpressionValue(r1, "bbsPost.post_id");
        BasePostInfo r10 = h(r0, r9, r1);
        r10.setPostId(r8.post_id);
        r10.setRootId(r8.root_id);
        r10.setParentId(r8.parent_id);
        Integer r2 = r8.verify_status;
        Intrinsics.checkNotNullExpressionValue(r2, "bbsPost.verify_status");
        r10.setVerifyStatus(r2.intValue());
        r10.setCreatorUid(r8.creator_userinfo.uid);
        r10.setCreatorNick(r8.creator_userinfo.nick);
        r10.setCreatorAvatar(r8.creator_userinfo.avatar);
        r10.setCreatorBirthday(r8.creator_userinfo.birthday);
        r10.setCreatorSex(Integer.valueOf((int) r8.creator_userinfo.sex.longValue()));
        r10.setCreatorCountry(r8.creator_userinfo.country);
        r10.setCreatorLastLoginTime(r8.creator_userinfo.last_login_time);
        Map<String, String> r3 = r8.creator_userinfo.ext;
        boolean r4 = true;
        if (r3 != null) goto L5;
    L7:
        boolean r5 = false;
    L8:
        if (r5 == false) goto L10;
        r10.setCreatorVip(r8.creator_userinfo.ext.get("vip"));
    L10:
        Map<String, String> r6 = r8.creator_userinfo.ext;
        if (r6 != null) goto L13;
    L15:
        r4 = false;
    L17:
        if (r4 == false) goto L23;
        String r7 = r8.creator_userinfo.ext.get("tag_board");
        if (r7 == null) goto L21;
        Integer r11 = Integer.valueOf(Integer.parseInt(r7));
    L22:
        r10.setCreatorTagBoardRank(r11);
        goto L23
    L21:
        r11 = null;
    L23:
        ArrayList<TagBean> r12 = new ArrayList(r8.tags.size());
        List<Tag> r13 = r8.tags;
        Intrinsics.checkNotNullExpressionValue(r13, "bbsPost.tags");
        Iterator<T> r14 = r13.iterator();
    L25:
        if (r14.hasNext() == false) goto L31;
        Tag r15 = (Tag) r14.next();
        TagBean.a r16 = TagBean.Companion.a();
        String r17 = r15.tid;
        Intrinsics.checkNotNullExpressionValue(r17, "tag.tid");
        TagBean.a r18 = r16.Y(r17);
        Boolean r19 = r15.default_;
        Intrinsics.checkNotNullExpressionValue(r19, "tag.default_");
        TagBean.a r20 = r18.f(r19.booleanValue());
        String r21 = r15.text;
        Intrinsics.checkNotNullExpressionValue(r21, "tag.text");
        TagBean.a r22 = r20.o0(r21);
        String r23 = r15.desc;
        Intrinsics.checkNotNullExpressionValue(r23, "tag.desc");
        TagBean.a r24 = r22.l(r23);
        String r25 = r15.image;
        Intrinsics.checkNotNullExpressionValue(r25, "tag.image");
        TagBean.a r26 = r24.Z(r25);
        String r27 = r15.topic_id;
        Intrinsics.checkNotNullExpressionValue(r27, "tag.topic_id");
        TagBean.a r28 = r26.q0(r27);
        Boolean r29 = r15.operationalTag;
        Intrinsics.checkNotNullExpressionValue(r29, "tag.operationalTag");
        TagBean.a r30 = r28.j0(r29.booleanValue());
        String r31 = r15.aid;
        Intrinsics.checkNotNullExpressionValue(r31, "tag.aid");
        TagBean.a r32 = r30.e(r31);
        String r33 = r15.icon;
        Intrinsics.checkNotNullExpressionValue(r33, "tag.icon");
        TagBean.a r34 = r32.X(r33);
        String r35 = r15.act_img;
        Intrinsics.checkNotNullExpressionValue(r35, "tag.act_img");
        TagBean.a r36 = r34.a(r35);
        String r37 = r15.gid;
        Intrinsics.checkNotNullExpressionValue(r37, "tag.gid");
        TagBean.a r38 = r36.V(r37);
        String r39 = r15.jump_url;
        Intrinsics.checkNotNullExpressionValue(r39, "tag.jump_url");
        TagBean.a r40 = r38.g0(r39);
        Integer r41 = r15.type;
        Intrinsics.checkNotNullExpressionValue(r41, "tag.type");
        TagBean.a r42 = r40.t0(r41.intValue());
        Long r43 = r15.mode;
        Intrinsics.checkNotNullExpressionValue(r43, "tag.mode");
        TagBean.a r44 = r42.h0(r43.longValue());
        ByteString r45 = r15.blur_thumb;
        if (r45 == null) goto L29;
        byte[] r46 = r45.toByteArray();
    L30:
        TagBean.a r47 = r44.g(r46);
        Boolean r48 = r15.is_followed;
        Intrinsics.checkNotNullExpressionValue(r48, "tag.is_followed");
        TagBean.a r49 = r47.c0(r48.booleanValue());
        String r50 = r15.hago_tv_name;
        Intrinsics.checkNotNullExpressionValue(r50, "tag.hago_tv_name");
        TagBean.a r51 = r49.s0(r50);
        String r52 = r15.activity_template_id;
        Intrinsics.checkNotNullExpressionValue(r52, "tag.activity_template_id");
        TagBean.a r53 = r51.b(r52);
        String r54 = r15.activity_template_name;
        Intrinsics.checkNotNullExpressionValue(r54, "tag.activity_template_name");
        TagBean.a r55 = r53.d(r54);
        String r56 = r15.activity_jump_url;
        Intrinsics.checkNotNullExpressionValue(r56, "tag.activity_jump_url");
        TagBean.a r57 = r55.c(r56);
        Boolean r58 = r15.is_feed_show;
        Intrinsics.checkNotNullExpressionValue(r58, "tag.is_feed_show");
        r12.add(r57.b0(r58.booleanValue()).h());
        goto L25
    L29:
        r46 = null;
        goto L30
    L31:
        r10.setMTags(r12);
        r10.setTitle(r8.title);
        r10.setExistStatus(r8.status);
        r10.setLongitude(r8.lng);
        r10.setLatitude(r8.lat);
        r10.setLocation(r8.location);
        r10.setCreateTime(r8.created_time);
        r10.setModifyTime(r8.modify_time);
        Integer r59 = r8.visibility;
        Intrinsics.checkNotNullExpressionValue(r59, "bbsPost.visibility");
        r10.setVisibility(r59.intValue());
        if ((r10 instanceof CommentReplyPostInfo) == false) goto L34;
        CommentReplyPostInfo r60 = (CommentReplyPostInfo) r10;
        Long r61 = r8.reply_at_userinfo.uid;
        Intrinsics.checkNotNullExpressionValue(r61, "bbsPost.reply_at_userinfo.uid");
        r60.replyUid = r61.longValue();
        r60.replyNick = r8.reply_at_userinfo.nick;
    L34:
        r10.setActivityId(CommonExtensionsKt.A(r8.namespace));
        r10.setSource(r8.source);
        q r62 = a;
        UserInfo r63 = r8.creator_userinfo;
        Intrinsics.checkNotNullExpressionValue(r63, "bbsPost.creator_userinfo");
        r10.setMCertificationIcon(r62.i(r63));
        UserInfo r64 = r8.creator_userinfo;
        Intrinsics.checkNotNullExpressionValue(r64, "bbsPost.creator_userinfo");
        r10.setMCertificationName(r62.k(r64));
        UserInfo r65 = r8.creator_userinfo;
        Intrinsics.checkNotNullExpressionValue(r65, "bbsPost.creator_userinfo");
        r10.setMCertificationJump(r62.j(r65));
        r10.setFamilyCid(r8.cid);
        String r66 = r8.channel_share_cid;
        Intrinsics.checkNotNullExpressionValue(r66, "bbsPost.channel_share_cid");
        r10.setShareChannelId(r66);
        Boolean r67 = r8.is_channel_show_off;
        Intrinsics.checkNotNullExpressionValue(r67, "bbsPost.is_channel_show_off");
        r10.setShareChannelShowOff(r67.booleanValue());
        return r10;
    L13:
        if (r6.containsKey("tag_board") != true) goto L15;
    L5:
        if (r3.containsKey("vip") != true) goto L7;
        r5 = true;
        goto L8
    }

    private final String i(UserInfo r3) {
        List<String> r0 = r3.certifications;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        return null;
    L11:
        return com.yy.base.utils.json.a.f(r3.certifications.get(0)).optString(RemoteMessageConst.Notification.ICON);
    L5:
        if (r0.isEmpty() == true) goto L8;
        r1 = false;
        goto L9
    }

    private final String j(UserInfo r3) {
        List<String> r0 = r3.certifications;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        return null;
    L11:
        return com.yy.base.utils.json.a.f(r3.certifications.get(0)).optString("jump_url");
    L5:
        if (r0.isEmpty() == true) goto L8;
        r1 = false;
        goto L9
    }

    private final String k(UserInfo r3) {
        List<String> r0 = r3.certifications;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        return null;
    L11:
        return com.yy.base.utils.json.a.f(r3.certifications.get(0)).optString("title");
    L5:
        if (r0.isEmpty() == true) goto L8;
        r1 = false;
        goto L9
    }

    private final ArrayList<String> l(OperationDetail r3) {
        ArrayList<String> r0 = new ArrayList();
        List<String> r4 = r3.first_category;
        Intrinsics.checkNotNullExpressionValue(r4, "operation_detail.first_category");
        Iterator<T> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r0.add((String) r5.next());
        goto L4
    L6:
        return r0;
    }

    private final com.yy.appbase.recommend.bean.k m(KTVData r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        com.yy.appbase.recommend.bean.k r0 = new com.yy.appbase.recommend.bean.k();
        String r1 = r4.song_name;
        Intrinsics.checkNotNullExpressionValue(r1, "ktv_data.song_name");
        r0.e(r1);
        String r2 = r4.song_id;
        Intrinsics.checkNotNullExpressionValue(r2, "ktv_data.song_id");
        r0.d(r2);
        Long r5 = r4.rank;
        Intrinsics.checkNotNullExpressionValue(r5, "ktv_data.rank");
        r0.c(r5.longValue());
        return r0;
    }

    private final RelationInfo n(long r3) {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        com.yy.hiyo.relation.base.a r1 = (com.yy.hiyo.relation.base.a) r0.U(com.yy.hiyo.relation.base.a.class);
        if (r1 == null) goto L7;
        return r1.zE(r3);
    L7:
        return null;
    }

    private final ArrayList<String> o(OperationDetail r3) {
        ArrayList<String> r0 = new ArrayList();
        List<String> r4 = r3.second_category;
        Intrinsics.checkNotNullExpressionValue(r4, "operation_detail.second_category");
        Iterator<T> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r0.add((String) r5.next());
        goto L4
    L6:
        return r0;
    }

    private final <T> T q(String r3, Class<T> r4) {
        return (T) com.yy.base.utils.json.a.j(r3, r4);
    L4:
        e = move-exception;
        com.yy.base.logger.m.c("BbsPostInfoFactory", "fromJson json: %s", e, new Object[]{r3});
        return null;
    }

    @WorkerThread
    @NotNull
    public final BasePostInfo b(@NotNull o0 r6) {
        Intrinsics.checkNotNullParameter(r6, "publishData");
        a();
        BasePostInfo r0 = c(r6.l(), 1);
        r0.setPostType(1);
        r0.setPublishStatus(1);
        r0.setLocation(r6.i());
        r0.setLongitude(Float.valueOf(r6.h()));
        r0.setLatitude(Float.valueOf(r6.g()));
        r0.setVisibility(r6.k());
        r0.setMTags(r6.o());
        r0.setCreatorUid(Long.valueOf(com.yy.appbase.account.b.n()));
        c0 r7 = ServiceManagerProxy.d();
        if (r7 == null) goto L7;
        g0 r8 = (g0) r7.U(g0.class);
        if (r8 == null) goto L7;
        Long r1 = r0.getCreatorUid();
        Intrinsics.e(r1);
        UserInfoKS r9 = r8.u3(r1.longValue());
    L8:
        if (r9 == null) goto L10;
        r0.setCreatorAvatar(r9.avatar);
        r0.setCreatorNick(r9.nick);
        r0.setCreatorBirthday(r9.birthday);
        r0.setCreatorSex(Integer.valueOf(r9.sex));
        r0.setCreatorCountry(r9.country);
    L10:
        long r2 = System.currentTimeMillis() / ((long) 1000);
        r0.setCreateTime(Long.valueOf(r2));
        r0.setModifyTime(Long.valueOf(r2));
        return r0;
    L7:
        r9 = null;
        goto L8
    }

    @WorkerThread
    @NotNull
    public final BasePostInfo e(@NotNull PostInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "bbsPostInfo");
        return f(r2, "");
    }

    @WorkerThread
    @NotNull
    public final BasePostInfo f(@NotNull PostInfo r21, @NotNull String r22) {
        Intrinsics.checkNotNullParameter(r21, "bbsPostInfo");
        Intrinsics.checkNotNullParameter(r22, "token");
        a();
        Post r2 = r21.post;
        Intrinsics.checkNotNullExpressionValue(r2, "bbsPostInfo.post");
        Integer r3 = r21.post_type;
        Intrinsics.checkNotNullExpressionValue(r3, "bbsPostInfo.post_type");
        BasePostInfo r4 = d(r2, r3.intValue());
        r4.setPostType(r21.post_type);
        r4.setReplyCnt(r21.reply_count);
        r4.setLikeCnt(r21.like_count);
        List<LikeItem> r5 = r21.liked_items;
        if (r5 != null) goto L5;
    L8:
        boolean r6 = true;
    L9:
        if (r6 == true) goto L11;
        r4.setLikedUsers(((g0) ServiceManagerProxy.getService(g0.class)).K8(r21.liked_items));
    L11:
        r4.setViewCnt(r21.view_count);
        Boolean r7 = r21.liked;
        Intrinsics.checkNotNullExpressionValue(r7, "bbsPostInfo.liked");
        r4.setLiked(r7.booleanValue());
        r4.setDistance(r21.distance);
        Long r8 = r4.getCreatorUid();
        if (r8 == null) goto L14;
        long r9 = r8.longValue();
        r4.setRelation(a.n(r9));
    L14:
        r4.setCid(r21.cid);
        r4.setPluginInfo(r21.plugin_info);
        r4.setReplys(new ArrayList());
        List<PostInfo> r10 = r21.replys;
        if (r10 == null) goto L20;
        Intrinsics.checkNotNullExpressionValue(r10, "replys");
        Iterator<T> r11 = r10.iterator();
    L18:
        if (r11.hasNext() == false) goto L20;
        PostInfo r12 = (PostInfo) r11.next();
        q r13 = a;
        Intrinsics.checkNotNullExpressionValue(r12, "it");
        BasePostInfo r14 = r13.e(r12);
        ArrayList<BasePostInfo> r15 = r4.getReplys();
        Intrinsics.e(r15);
        r15.add(r14);
    L20:
        ExtraData r16 = r21.extra_data;
        if (r16 == null) goto L31;
        Intrinsics.checkNotNullExpressionValue(r16, "extra_data");
        String r17 = r16.img_url;
        if (r17 != null) goto L25;
        String r18 = "";
    L26:
        String r19 = r16.text;
        if (r19 != null) goto L29;
        String r110 = "";
    L30:
        Boolean r20 = r16.top_post;
        Intrinsics.checkNotNullExpressionValue(r20, "extraData.top_post");
        boolean r111 = r20.booleanValue();
        Boolean r23 = r16.channel_top_post;
        Intrinsics.checkNotNullExpressionValue(r23, "extraData.channel_top_post");
        boolean r112 = r23.booleanValue();
        Boolean r24 = r16.channel_top_digest;
        Intrinsics.checkNotNullExpressionValue(r24, "extraData.channel_top_digest");
        boolean r113 = r24.booleanValue();
        Boolean r25 = r16.tag_top_digest;
        Intrinsics.checkNotNullExpressionValue(r25, "extraData.tag_top_digest");
        String r26 = r18;
        String r114 = r110;
        r4.setExtData(new BasePostInfo.b(r26, r114, r111, r112, r113, r25.booleanValue()));
        goto L31
    L29:
        Intrinsics.checkNotNullExpressionValue(r19, "extraData.text ?: \"\"");
        r110 = r19;
        goto L30
    L25:
        Intrinsics.checkNotNullExpressionValue(r17, "extraData.img_url ?: \"\"");
        r18 = r17;
    L31:
        ExtraUserData r27 = r21.extra_user_data;
        if (r27 == null) goto L34;
        Intrinsics.checkNotNullExpressionValue(r27, "extra_user_data");
        Boolean r28 = r27.is_musician;
        Intrinsics.checkNotNullExpressionValue(r28, "extraUserData.is_musician");
        boolean r29 = r28.booleanValue();
        Long r30 = r27.music_count;
        Intrinsics.checkNotNullExpressionValue(r30, "extraUserData.music_count");
        long r115 = r30.longValue();
        Long r31 = r27.like_count;
        Intrinsics.checkNotNullExpressionValue(r31, "extraUserData.like_count");
        long r116 = r31.longValue();
        Boolean r32 = r27.online_status;
        Intrinsics.checkNotNullExpressionValue(r32, "extraUserData.online_status");
        r4.setExtUserData(new BasePostInfo.a(r29, r115, r116, r32.booleanValue()));
    L34:
        KTVData r33 = r21.ktv_data;
        if (r33 == null) goto L37;
        Intrinsics.checkNotNullExpressionValue(r33, "ktv_data");
        r4.setKtvData(a.m(r33));
    L37:
        OperationDetail r34 = r21.operation_detail;
        if (r34 != null) goto L40;
    L42:
        boolean r35 = false;
    L43:
        if (r35 == false) goto L47;
        OperationDetail r36 = r21.operation_detail;
        if (r36 == null) goto L47;
        Intrinsics.checkNotNullExpressionValue(r36, "operation_detail");
        Integer r37 = r36.source;
        Intrinsics.checkNotNullExpressionValue(r37, "operation_detail.source");
        int r38 = r37.intValue();
        Long r39 = r36.mark_time;
        Intrinsics.checkNotNullExpressionValue(r39, "operation_detail.mark_time");
        long r117 = r39.longValue();
        String r118 = r36.tonality;
        Intrinsics.checkNotNullExpressionValue(r118, "operation_detail.tonality");
        q r40 = a;
        ArrayList<String> r119 = r40.l(r36);
        ArrayList<String> r120 = r40.o(r36);
        String r121 = r36.distribution_status;
        Intrinsics.checkNotNullExpressionValue(r121, "operation_detail.distribution_status");
        Boolean r41 = r36.is_white_user;
        Intrinsics.checkNotNullExpressionValue(r41, "operation_detail.is_white_user");
        r4.setOptDetail(new BasePostInfo.d(r38, r117, r118, r119, r120, r121, r41.booleanValue()));
    L47:
        r4.setToken(r22);
        Boolean r1 = r21.is_top_comment;
        if (r1 != null) goto L50;
        boolean r42 = false;
    L51:
        r4.setQualityComment(r42);
        List<PostInfo> r43 = r21.top_comments;
        if (r43 == null) goto L57;
        Intrinsics.checkNotNullExpressionValue(r43, "top_comments");
        List<? extends BasePostInfo> r44 = new ArrayList();
        Iterator<T> r45 = r43.iterator();
    L55:
        if (r45.hasNext() == false) goto L58;
        PostInfo r46 = (PostInfo) r45.next();
        ArrayList r47 = new ArrayList();
        q r48 = a;
        Intrinsics.checkNotNullExpressionValue(r46, "postInfo");
        r47.add(r48.e(r46));
        r.A(r44, r47);
    L58:
        r4.setQualityComments(r44);
        if (p1.G(r4.getFamilyCid()) == false) goto L74;
        FamilyGroup r49 = r21.family;
        if (r49 == null) goto L74;
        Intrinsics.checkNotNullExpressionValue(r49, "family");
        if (p1.E(r49.name) == true) goto L74;
        if (r49.users.size() <= 3) goto L68;
        List<UserInfo> r50 = r49.users.subList(0, 3);
    L69:
        ArrayList r122 = new ArrayList();
        Intrinsics.checkNotNullExpressionValue(r50, "users");
        Iterator<T> r51 = r50.iterator();
    L71:
        if (r51.hasNext() == false) goto L73;
        String r52 = ((UserInfo) r51.next()).avatar;
        Intrinsics.checkNotNullExpressionValue(r52, "info.avatar");
        r122.add(r52);
        goto L71
    L73:
        String r53 = r49.avatar;
        Intrinsics.checkNotNullExpressionValue(r53, "family.avatar");
        String r54 = r49.name;
        Intrinsics.checkNotNullExpressionValue(r54, "family.name");
        String r55 = r49.text;
        Intrinsics.checkNotNullExpressionValue(r55, "family.text");
        Long r56 = r49.members;
        Intrinsics.checkNotNullExpressionValue(r56, "family.members");
        r4.setFamilyGroupData(new BasePostInfo.c(r53, r54, r55, r122, r56.longValue()));
        goto L74
    L68:
        r50 = r49.users;
    L74:
        r4.setChannelAct(r21.channel_act);
        ChannelShare r57 = r21.channel_share;
        Long r58 = r57.owner;
        if (r58 != null) goto L78;
    L79:
        String r59 = r57.channel_name;
        Intrinsics.checkNotNullExpressionValue(r59, "channelShare.channel_name");
        List<Long> r60 = r57.uids;
        Intrinsics.checkNotNullExpressionValue(r60, "channelShare.uids");
        Boolean r0 = r21.post.is_channel_show_off;
        Intrinsics.checkNotNullExpressionValue(r0, "bbsPostInfo.post.is_channel_show_off");
        int r61 = !r0.booleanValue() ? 1 : 0;
        int r123 = (int) r57.online_num.longValue();
        Integer r62 = r57.plugin_type;
        Intrinsics.checkNotNullExpressionValue(r62, "channelShare.plugin_type");
        int r124 = r62.intValue();
        String r125 = r57.plugin_pid;
        Intrinsics.checkNotNullExpressionValue(r125, "channelShare.plugin_pid");
        String r126 = r57.cover;
        Intrinsics.checkNotNullExpressionValue(r126, "channelShare.cover");
        String r127 = r57.song_name;
        Intrinsics.checkNotNullExpressionValue(r127, "channelShare.song_name");
        String r128 = r57.song_nick;
        Intrinsics.checkNotNullExpressionValue(r128, "channelShare.song_nick");
        String r63 = r57.stream_info;
        Intrinsics.checkNotNullExpressionValue(r63, "channelShare.stream_info");
        Long r64 = r57.owner;
        Intrinsics.checkNotNullExpressionValue(r64, "channelShare.owner");
        long r129 = r64.longValue();
        Boolean r65 = r57.is_carousel;
        Intrinsics.checkNotNullExpressionValue(r65, "channelShare.is_carousel");
        r4.setSharedChannel(new BasePostInfo.e(r59, r60, r61, r123, r124, r125, r126, r127, r128, r63, r129, r65.booleanValue()));
    L80:
        return r4;
    L78:
        if (r58.longValue() == 0) goto L80;
    L57:
        r44 = r.m();
        goto L58
    L50:
        Intrinsics.checkNotNullExpressionValue(r1, "bbsPostInfo.is_top_comment ?: false");
        r42 = r1.booleanValue();
        goto L51
    L40:
        if (r34.__isDefaultInstance() == true) goto L42;
        r35 = true;
        goto L43
    L5:
        if (r5.isEmpty() == true) goto L8;
        r6 = false;
        goto L9
    }

    @WorkerThread
    @NotNull
    public final BasePostInfo g(@NotNull PostInfo r2, @Nullable List<AlbumInfo> r3) {
        Intrinsics.checkNotNullParameter(r2, "info");
        BasePostInfo r4 = f(r2, "");
        r4.setAlbumList(r3);
        return r4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v15, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v21, types: [T, com.yy.hiyo.bbs.base.bean.sectioninfo.m] */
    @NotNull
    public final BasePostInfo h(@NotNull List<PostSection> r9, int r10, @NotNull String r11) {
        Intrinsics.checkNotNullParameter(r9, "sectionList");
        Intrinsics.checkNotNullParameter(r11, "postId");
        HashMap<Integer, com.yy.hiyo.bbs.base.bean.sectioninfo.b> r0 = new HashMap(r9.size());
        Iterator<T> r12 = r9.iterator();
    L4:
        if (r12.hasNext() == false) goto L73;
        PostSection r1 = (PostSection) r12.next();
        Ref$ObjectRef r2 = new Ref$ObjectRef();
        Integer r3 = r1.type;
        int r4 = PostSecType.POST_SEC_TYPE_TEXT.getValue();
        int r6 = 1;
        if (r3 != null) goto L9;
    L12:
        int r5 = PostSecType.POST_SEC_TYPE_IMAGES.getValue();
        if (r3 != null) goto L16;
    L28:
        int r7 = PostSecType.POST_SEC_TYPE_VEDIO.getValue();
        if (r3 != null) goto L32;
    L40:
        int r8 = PostSecType.POST_SEC_TYPE_SHARE.getValue();
        if (r3 != null) goto L44;
    L46:
        int r13 = PostSecType.POST_SEC_TYPE_BANNER.getValue();
        if (r3 != null) goto L50;
    L52:
        int r14 = PostSecType.POST_SEC_FAMILY_PARTY.getValue();
        if (r3 != null) goto L56;
    L58:
        int r15 = PostSecType.POST_SEC_CHANNEL_ACT.getValue();
        if (r3 == null) goto L71;
        if (r3.intValue() != r15) goto L71;
        r6 = 9;
        q r16 = a;
        String r17 = r1.content;
        GenericDeclaration r18 = com.yy.hiyo.bbs.base.bean.sectioninfo.c.class;
    L11:
        r2.element = r16.q(r17, r18);
    L64:
        com.yy.hiyo.bbs.base.bean.sectioninfo.b r19 = (com.yy.hiyo.bbs.base.bean.sectioninfo.b) r2.element;
        if (r19 == null) goto L4;
        if (r0.get(Integer.valueOf(r6)) == null) goto L69;
        com.yy.base.logger.m.d("BbsPostInfoFactory", "find duplicate section, type: " + r6 + ", postId: " + r11, new Object[0]);
    L69:
        r0.put(Integer.valueOf(r6), r19);
    L71:
        return new UnknowPostInfo(new TextSectionInfo());
    L56:
        if (r3.intValue() != r14) goto L58;
        r6 = 8;
        r16 = a;
        r17 = r1.content;
        r18 = com.yy.hiyo.bbs.base.bean.sectioninfo.d.class;
        goto L11
    L50:
        if (r3.intValue() != r13) goto L52;
        r6 = 7;
        r16 = a;
        r17 = r1.content;
        r18 = com.yy.hiyo.bbs.base.bean.sectioninfo.a.class;
        goto L11
    L44:
        if (r3.intValue() != r8) goto L46;
        r6 = 5;
        r16 = a;
        r17 = r1.content;
        r18 = KtvSectionInfo.class;
        goto L11
    L32:
        if (r3.intValue() != r7) goto L40;
        r6 = 3;
        VideoSectionInfo r20 = (VideoSectionInfo) a.q(r1.content, VideoSectionInfo.class);
        if (r20 == null) goto L38;
        ByteString r21 = r1.blur_thumb;
        T r22 = r20;
        if (r21 == null) goto L39;
        r20.setMBlurSnap(r21.toByteArray());
        r22 = r20;
    L39:
        r2.element = r22;
        goto L64
    L38:
        r22 = 0;
        goto L39
    L16:
        if (r3.intValue() != r5) goto L28;
        String r23 = r1.content;
        if (r23 != null) goto L20;
    L23:
        if (r6 != 0) goto L27;
        List r24 = a.p(r1.content, PostImage.class);
        if (r24 == null) goto L27;
        ?? r25 = new com.yy.hiyo.bbs.base.bean.sectioninfo.m();
        r25.d(new ArrayList(r24));
        r2.element = r25;
    L27:
        r6 = 2;
        goto L64
    L20:
        if (r23.length() == 0) goto L23;
        r6 = 0;
        goto L23
    L9:
        if (r3.intValue() != r4) goto L12;
        r16 = a;
        r17 = r1.content;
        r18 = TextSectionInfo.class;
        goto L11
    L73:
        return c(r0, r10);
    }

    @Nullable
    public final <T> List<T> p(@Nullable String r2, @NotNull Class<T> r3) {
        Intrinsics.checkNotNullParameter(r3, "typeClass");
        return com.yy.base.utils.json.a.i(r2, r3);
    L5:
        return null;
    }
}
