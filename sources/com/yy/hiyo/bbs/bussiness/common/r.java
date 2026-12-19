package com.yy.hiyo.bbs.bussiness.common;

import biz.CInfo;
import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.BbsTagEditCacheDBBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiyo.bbs.base.bean.ActivityBean;
import com.yy.hiyo.bbs.base.bean.DiscoverUserSource;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.a1;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.PostImage;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.bbs.bussiness.tag.bean.ChannelsModuleBean;
import common.Page;
import ikxd.apigateway.FriendListType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.tag.Tag;
import net.ihago.base.tag.Topic;
import net.ihago.bbs.srv.entity.PostSecType;
import net.ihago.bbs.srv.game.UserData;
import net.ihago.bbs.srv.mgr.Activity;
import net.ihago.bbs.srv.mgr.AlbumInfo;
import net.ihago.bbs.srv.mgr.Channel;
import net.ihago.bbs.srv.mgr.ChannelTab;
import net.ihago.bbs.srv.mgr.CityTab;
import net.ihago.bbs.srv.mgr.CityUser;
import net.ihago.bbs.srv.mgr.DiscoverPeopleTab;
import net.ihago.bbs.srv.mgr.DiscoverUser;
import net.ihago.bbs.srv.mgr.GameTab;
import net.ihago.bbs.srv.mgr.HagoTvTab;
import net.ihago.bbs.srv.mgr.KTVData;
import net.ihago.bbs.srv.mgr.LiveTab;
import net.ihago.bbs.srv.mgr.NewUserTab;
import net.ihago.bbs.srv.mgr.PostInfo;
import net.ihago.bbs.srv.mgr.TagTab;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pageitem.Banner;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class r {

    @NotNull
    public static final r a = null;

    static {
        a = new r();
    }

    private r() {
    }

    public static /* synthetic */ void a(ChannelsModuleBean r0) {
        m(r0);
    }

    private final com.yy.hiyo.bbs.base.bean.e f(DiscoverUser r9, String r10, String r11) {
        com.yy.hiyo.bbs.base.bean.e r0 = new com.yy.hiyo.bbs.base.bean.e();
        List<AlbumInfo> r1 = r9.list;
        if (r1 == null) goto L46;
        Intrinsics.checkNotNullExpressionValue(r1, "list");
        Iterator<T> r2 = r1.iterator();
    L6:
        if (r2.hasNext() == false) goto L46;
        AlbumInfo r3 = (AlbumInfo) r2.next();
        Integer r4 = r3.media.type;
        int r5 = PostSecType.POST_SEC_TYPE_IMAGES.getValue();
        boolean r6 = false;
        if (r4 == null) goto L34;
        if (r4.intValue() != r5) goto L34;
        String r7 = r3.media.content;
        if (r7 != null) goto L15;
    L18:
        boolean r8 = true;
    L19:
        if (r8 == true) goto L6;
        List r12 = com.yy.hiyo.bbs.base.q.a.p(r3.media.content, PostImage.class);
        if (r12 == null) goto L6;
        Iterator r13 = r12.iterator();
    L24:
        if (r13.hasNext() == false) goto L6;
        PostImage r14 = (PostImage) r13.next();
        String r15 = r14.getMUrl();
        if (r15 != null) goto L28;
    L31:
        boolean r16 = true;
    L32:
        if (r16 == true) goto L24;
        List<String> r17 = r0.a();
        String r18 = r14.getMUrl();
        Intrinsics.e(r18);
        r17.add(r18);
        goto L24
    L28:
        if (r15.length() == 0) goto L31;
        r16 = false;
        goto L32
    L15:
        if (r7.length() == 0) goto L18;
        r8 = false;
    L34:
        int r19 = PostSecType.POST_SEC_TYPE_VEDIO.getValue();
        if (r4 == null) goto L6;
        if (r4.intValue() != r19) goto L6;
        Object r20 = com.yy.base.utils.json.a.l(r3.media.content, VideoSectionInfo.class);
        Intrinsics.f(r20, "null cannot be cast to non-null type com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo");
        VideoSectionInfo r21 = (VideoSectionInfo) r20;
        String r22 = r21.getMSnap();
        if (r22 != null) goto L42;
    L43:
        r6 = true;
    L44:
        if (r6 == true) goto L6;
        List<String> r23 = r0.a();
        String r24 = r21.getMSnap();
        Intrinsics.e(r24);
        r23.add(r24);
        goto L6
    L42:
        if (r22.length() != 0) goto L44;
    L46:
        UserInfo r25 = r9.user;
        if (r25 == null) goto L53;
        Intrinsics.checkNotNullExpressionValue(r25, "user");
        String r26 = r25.avatar;
        Intrinsics.checkNotNullExpressionValue(r26, "it.avatar");
        r0.i(r26);
        Long r27 = r25.uid;
        Intrinsics.checkNotNullExpressionValue(r27, "it.uid");
        r0.m(r27.longValue());
        String r28 = r25.nick;
        Intrinsics.checkNotNullExpressionValue(r28, "it.nick");
        r0.k(r28);
        r r29 = a;
        String r30 = r25.ext.get("discover_type");
        if (r30 == null) goto L51;
        int r31 = Integer.parseInt(r30);
    L52:
        r0.l(r29.x(r31));
        r0.j(r10);
        r0.h(r11);
        goto L53
    L51:
        r31 = -1;
    L53:
        return r0;
    }

    private static final void m(ChannelsModuleBean r1) {
        Intrinsics.checkNotNullParameter(r1, "$this_apply");
        r1.h();
    }

    private final com.yy.hiyo.bbs.bussiness.tag.bean.k n(CityUser r7, String r8, String r9) {
        com.yy.hiyo.bbs.bussiness.tag.bean.k r0 = new com.yy.hiyo.bbs.bussiness.tag.bean.k();
        r0.l(r9);
        r0.s(2);
        r0.r(com.yy.location.d.d());
        r0.j(r8);
        String r10 = r7.distance;
        Intrinsics.checkNotNullExpressionValue(r10, "from.distance");
        r0.m(r10);
        Boolean r11 = r7.online;
        Intrinsics.checkNotNullExpressionValue(r11, "from.online");
        r0.q(r11.booleanValue());
        Boolean r12 = r7.on_mic;
        Intrinsics.checkNotNullExpressionValue(r12, "from.on_mic");
        r0.p(r12.booleanValue());
        String r13 = r7.cid;
        Intrinsics.checkNotNullExpressionValue(r13, "from.cid");
        r0.k(r13);
        List<AlbumInfo> r14 = r7.album;
        if (r14 == null) goto L46;
        Intrinsics.checkNotNullExpressionValue(r14, "album");
        Iterator<T> r15 = r14.iterator();
    L6:
        if (r15.hasNext() == false) goto L46;
        AlbumInfo r16 = (AlbumInfo) r15.next();
        Integer r1 = r16.media.type;
        int r2 = PostSecType.POST_SEC_TYPE_IMAGES.getValue();
        boolean r3 = false;
        if (r1 == null) goto L34;
        if (r1.intValue() != r2) goto L34;
        String r4 = r16.media.content;
        if (r4 != null) goto L15;
    L18:
        boolean r5 = true;
    L19:
        if (r5 == true) goto L6;
        List r17 = com.yy.hiyo.bbs.base.q.a.p(r16.media.content, PostImage.class);
        if (r17 == null) goto L6;
        Iterator r18 = r17.iterator();
    L24:
        if (r18.hasNext() == false) goto L6;
        PostImage r6 = (PostImage) r18.next();
        String r19 = r6.getMUrl();
        if (r19 != null) goto L28;
    L31:
        boolean r20 = true;
    L32:
        if (r20 == true) goto L24;
        List<String> r21 = r0.a();
        String r22 = r6.getMUrl();
        Intrinsics.e(r22);
        r21.add(r22);
        goto L24
    L28:
        if (r19.length() == 0) goto L31;
        r20 = false;
        goto L32
    L15:
        if (r4.length() == 0) goto L18;
        r5 = false;
    L34:
        int r23 = PostSecType.POST_SEC_TYPE_VEDIO.getValue();
        if (r1 == null) goto L6;
        if (r1.intValue() != r23) goto L6;
        Object r24 = com.yy.base.utils.json.a.l(r16.media.content, VideoSectionInfo.class);
        Intrinsics.f(r24, "null cannot be cast to non-null type com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo");
        VideoSectionInfo r25 = (VideoSectionInfo) r24;
        String r26 = r25.getMSnap();
        if (r26 != null) goto L42;
    L43:
        r3 = true;
    L44:
        if (r3 == true) goto L6;
        List<String> r27 = r0.a();
        String r28 = r25.getMSnap();
        Intrinsics.e(r28);
        r27.add(r28);
        goto L6
    L42:
        if (r26.length() != 0) goto L44;
    L46:
        UserInfo r29 = r7.user;
        if (r29 == null) goto L49;
        Intrinsics.checkNotNullExpressionValue(r29, "user");
        String r30 = r29.avatar;
        Intrinsics.checkNotNullExpressionValue(r30, "it.avatar");
        r0.n(r30);
        Long r31 = r29.uid;
        Intrinsics.checkNotNullExpressionValue(r31, "it.uid");
        r0.t(r31.longValue());
        String r32 = r29.nick;
        Intrinsics.checkNotNullExpressionValue(r32, "it.nick");
        r0.o(r32);
    L49:
        return r0;
    }

    private final com.yy.appbase.recommend.bean.k o(KTVData r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        com.yy.appbase.recommend.bean.k r0 = new com.yy.appbase.recommend.bean.k();
        Long r1 = r4.rank;
        Intrinsics.checkNotNullExpressionValue(r1, "data.rank");
        r0.c(r1.longValue());
        String r2 = r4.song_id;
        Intrinsics.checkNotNullExpressionValue(r2, "data.song_id");
        r0.d(r2);
        String r5 = r4.song_name;
        Intrinsics.checkNotNullExpressionValue(r5, "data.song_name");
        r0.e(r5);
        return r0;
    }

    public static /* synthetic */ TagBean t(r r0, Tag r1, String r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = "";
    L6:
        return r0.s(r1, r2);
    }

    public static /* synthetic */ com.yy.hiyo.bbs.bussiness.tag.bean.y v(r r0, TagTab r1, String r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = "";
    L6:
        return r0.u(r1, r2);
    }

    private final int x(int r2) {
        if (r2 != FriendListType.EFB.getValue()) goto L6;
        return 1;
    L6:
        if (r2 != FriendListType.ENearby.getValue()) goto L9;
        return 2;
    L9:
        if (r2 != FriendListType.ELike.getValue()) goto L11;
        return 4;
    L11:
        return 3;
    }

    @NotNull
    public final com.yy.hiyo.bbs.bussiness.tag.bean.b b(@NotNull GameTab r18, @NotNull String r19) {
        Intrinsics.checkNotNullParameter(r18, RemoteMessageConst.FROM);
        Intrinsics.checkNotNullParameter(r19, "token");
        ArrayList r15 = new ArrayList();
        List<UserData> r1 = r18.users;
        if (r1 == null) goto L8;
        Iterator<T> r16 = r1.iterator();
    L6:
        if (r16.hasNext() == false) goto L8;
        UserData r2 = (UserData) r16.next();
        Long r3 = r2.uid;
        Intrinsics.checkNotNullExpressionValue(r3, "it.uid");
        long r4 = r3.longValue();
        String r5 = r2.nick;
        Intrinsics.checkNotNullExpressionValue(r5, "it.nick");
        String r6 = r2.avatar;
        Intrinsics.checkNotNullExpressionValue(r6, "it.avatar");
        Long r7 = r2.score;
        Intrinsics.checkNotNullExpressionValue(r7, "it.score");
        long r8 = r7.longValue();
        Long r9 = r2.pk_num;
        Intrinsics.checkNotNullExpressionValue(r9, "it.pk_num");
        long r10 = r9.longValue();
        Integer r11 = r2.stars;
        Intrinsics.checkNotNullExpressionValue(r11, "it.stars");
        int r12 = r11.intValue();
        String r13 = r2.jump_link;
        Intrinsics.checkNotNullExpressionValue(r13, "it.jump_link");
        String r14 = r18.title;
        Intrinsics.checkNotNullExpressionValue(r14, "from\n                .title");
        r15.add(new com.yy.hiyo.bbs.bussiness.tag.bean.a(r4, r5, r6, r8, r10, r12, r13, r14, r19));
    L8:
        List<Tag> r17 = r18.tags;
        if (r17 == null) goto L13;
        Intrinsics.checkNotNullExpressionValue(r17, "from.tags");
        if ((!r17.isEmpty()) == false) goto L13;
        String r20 = r18.title;
        Intrinsics.checkNotNullExpressionValue(r20, "from.title");
        return new com.yy.hiyo.bbs.bussiness.tag.bean.b(r20, r15, r18.tags.get(0), r19);
    L13:
        String r21 = r18.title;
        Intrinsics.checkNotNullExpressionValue(r21, "from.title");
        return new com.yy.hiyo.bbs.bussiness.tag.bean.b(r21, r15, null, r19, 4, null);
    }

    @Nullable
    public final ActivityBean c(@Nullable Activity r5) {
        if (r5 != null) goto L7;
        com.yy.base.logger.m.l("TagActivity", "tag null", new Object[0]);
        return null;
    L7:
        if (com.yy.base.utils.r.e(r5.name) == false) goto L9;
    L15:
        com.yy.base.logger.m.l("TagActivity", "tag params null", new Object[0]);
        return null;
    L9:
        if (com.yy.base.utils.r.e(r5.id) == true) goto L15;
        if (com.yy.base.utils.r.e(r5.url) == true) goto L15;
        ActivityBean.a r0 = ActivityBean.Companion.a();
        String r1 = r5.id;
        Intrinsics.checkNotNullExpressionValue(r1, "from.id");
        ActivityBean.a r2 = r0.a(r1);
        String r3 = r5.name;
        Intrinsics.checkNotNullExpressionValue(r3, "from.name");
        ActivityBean.a r4 = r2.b(r3);
        Integer r6 = r5.user_count;
        Intrinsics.checkNotNullExpressionValue(r6, "from.user_count");
        ActivityBean.a r7 = r4.d(r6.intValue());
        String r8 = r5.url;
        Intrinsics.checkNotNullExpressionValue(r8, "from.url");
        return r7.i(r8).c();
    }

    @NotNull
    public final com.yy.appbase.recommend.bean.b d(@NotNull Banner r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.FROM);
        String r1 = r4.bid;
        Intrinsics.checkNotNullExpressionValue(r1, "from.bid");
        com.yy.appbase.recommend.bean.b r0 = new com.yy.appbase.recommend.bean.b(r1);
        String r2 = r4.image;
        Intrinsics.checkNotNullExpressionValue(r2, "from.image");
        r0.g(r2);
        String r3 = r4.jump;
        Intrinsics.checkNotNullExpressionValue(r3, "from.jump");
        r0.f(r3);
        Long r5 = r4.begin;
        Intrinsics.checkNotNullExpressionValue(r5, "from.begin");
        r0.d(r5.longValue());
        Long r6 = r4.end;
        Intrinsics.checkNotNullExpressionValue(r6, "from.end");
        r0.e(r6.longValue());
        return r0;
    }

    @NotNull
    public final com.yy.hiyo.bbs.bussiness.tag.bean.d e(@NotNull List<Banner> r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.FROM);
        com.yy.hiyo.bbs.bussiness.tag.bean.d r0 = new com.yy.hiyo.bbs.bussiness.tag.bean.d();
        Iterator<T> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        Banner r1 = (Banner) r6.next();
        r0.a().add(a.d(r1));
        goto L4
    L6:
        return r0;
    }

    @NotNull
    public final com.yy.hiyo.bbs.base.bean.f g(@NotNull DiscoverPeopleTab r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.FROM);
        Intrinsics.checkNotNullParameter(r9, "token");
        com.yy.hiyo.bbs.base.bean.f r0 = new com.yy.hiyo.bbs.base.bean.f();
        String r1 = r8.title;
        Intrinsics.checkNotNullExpressionValue(r1, "from.title");
        r0.l(r1);
        r0.h(r9);
        List<DiscoverUser> r10 = r8.users;
        if (r10 == null) goto L8;
        Intrinsics.checkNotNullExpressionValue(r10, "users");
        Iterator<T> r11 = r10.iterator();
    L6:
        if (r11.hasNext() == false) goto L8;
        DiscoverUser r2 = (DiscoverUser) r11.next();
        List<com.yy.hiyo.bbs.base.bean.e> r3 = r0.g();
        r r4 = a;
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        String r5 = r8.title;
        Intrinsics.checkNotNullExpressionValue(r5, "from.title");
        r3.add(r4.f(r2, r5, r0.a()));
    L8:
        r0.k(DiscoverUserSource.SQUARE);
        return r0;
    }

    @NotNull
    public final com.yy.hiyo.bbs.bussiness.tag.bean.f h(@NotNull CityTab r9, @NotNull String r10) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.FROM);
        Intrinsics.checkNotNullParameter(r10, "token");
        com.yy.hiyo.bbs.bussiness.tag.bean.f r0 = new com.yy.hiyo.bbs.bussiness.tag.bean.f();
        String r1 = r9.city;
        Intrinsics.checkNotNullExpressionValue(r1, "from.city");
        r0.h(r1);
        r0.j(com.yy.location.d.d());
        r0.g(r10);
        r0.i(3);
        List<CityUser> r2 = r9.city_users;
        Intrinsics.checkNotNullExpressionValue(r2, "from.city_users");
        Iterator<T> r3 = r2.iterator();
        int r4 = 0;
    L4:
        if (r3.hasNext() == false) goto L9;
        Object r5 = r3.next();
        int r6 = r4 + 1;
        if (r4 >= 0) goto L8;
        kotlin.collections.r.v();
    L8:
        CityUser r7 = (CityUser) r5;
        List<com.yy.hiyo.bbs.bussiness.tag.bean.k> r8 = r0.c();
        r r11 = a;
        Intrinsics.checkNotNullExpressionValue(r7, "cityUser");
        String r12 = r9.city;
        Intrinsics.checkNotNullExpressionValue(r12, "from.city");
        r8.add(r11.n(r7, r10, r12));
        r4 = r6;
        goto L4
    L9:
        Long r13 = r9.misc;
        Intrinsics.checkNotNullExpressionValue(r13, "from.misc");
        r0.k(r13.longValue());
        return r0;
    }

    @NotNull
    public final com.yy.hiyo.bbs.bussiness.tag.bean.h i(@NotNull LiveTab r13) {
        Intrinsics.checkNotNullParameter(r13, RemoteMessageConst.FROM);
        com.yy.base.logger.m.l("DataBeanFactory", "bbs recommend live bean", new Object[0]);
        UserInfo r0 = r13.user;
        Long r1 = r0.uid;
        String r6 = r0.nick;
        String r5 = r0.avatar;
        Channel r14 = r13.channel;
        CInfo r2 = r14.cinfo;
        String r7 = r2.cid;
        Long r3 = r14.onlines;
        String r10 = r2.room_avatar;
        String r11 = r14.middleware_info;
        Intrinsics.checkNotNullExpressionValue(r1, "uid");
        long r4 = r1.longValue();
        Intrinsics.checkNotNullExpressionValue(r5, "avatar");
        Intrinsics.checkNotNullExpressionValue(r6, "nick");
        Intrinsics.checkNotNullExpressionValue(r7, "cid");
        Intrinsics.checkNotNullExpressionValue(r3, "onlines");
        long r8 = r3.longValue();
        Intrinsics.checkNotNullExpressionValue(r10, "room_avatar");
        Intrinsics.checkNotNullExpressionValue(r11, "middleware_info");
        return new com.yy.hiyo.bbs.bussiness.tag.bean.h(r4, r5, r6, r7, r8, r10, r11);
    }

    @NotNull
    public final com.yy.hiyo.bbs.bussiness.tag.bean.e j(@NotNull List<HagoTvTab> r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.FROM);
        Intrinsics.checkNotNullParameter(r7, "token");
        com.yy.base.logger.m.l("DataBeanFactory", "hagotv size: " + Integer.valueOf(r6.size()), new Object[0]);
        com.yy.hiyo.bbs.bussiness.tag.bean.e r0 = new com.yy.hiyo.bbs.bussiness.tag.bean.e();
        r0.b(r7);
        Iterator<T> r8 = r6.iterator();
    L4:
        if (r8.hasNext() == false) goto L12;
        HagoTvTab r2 = (HagoTvTab) r8.next();
        List<PostInfo> r3 = r2.posts;
        if (r3 == null) goto L4;
        if (r3.size() <= 0) goto L4;
        com.yy.hiyo.bbs.base.q r4 = com.yy.hiyo.bbs.base.q.a;
        PostInfo r5 = r2.posts.get(0);
        Intrinsics.checkNotNullExpressionValue(r5, "it.posts[0]");
        BasePostInfo r9 = r4.f(r5, r7);
        if (r9 == null) goto L4;
        r0.a().add(r9);
        goto L4
    L12:
        return r0;
    }

    @NotNull
    public final com.yy.hiyo.bbs.bussiness.tag.bean.i k(@NotNull Channel r5, @Nullable UserInfoKS r6) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.FROM);
        String r1 = r5.cinfo.cid;
        Intrinsics.checkNotNullExpressionValue(r1, "from.cinfo.cid");
        com.yy.hiyo.bbs.bussiness.tag.bean.i r0 = new com.yy.hiyo.bbs.bussiness.tag.bean.i(r1);
        String r2 = r5.cinfo.name;
        Intrinsics.checkNotNullExpressionValue(r2, "from.cinfo.name");
        r0.setName(r2);
        Long r3 = r5.onlines;
        Intrinsics.checkNotNullExpressionValue(r3, "from.onlines");
        r0.setPlayerNum(r3.longValue());
        Long r4 = r5.cinfo.creator;
        Intrinsics.checkNotNullExpressionValue(r4, "from.cinfo.creator");
        r0.setOwnerUid(r4.longValue());
        String r7 = r5.cinfo.avatar;
        Intrinsics.checkNotNullExpressionValue(r7, "from.cinfo.avatar");
        r0.setChannelAvatar(r7);
        Long r8 = r5.top_onlines;
        Intrinsics.checkNotNullExpressionValue(r8, "from.top_onlines");
        r0.setChannelOnlineCount(r8.longValue());
        r0.setKtvData(a.o(r5.ktv_data));
        CInfo r9 = r5.cinfo;
        boolean r10 = true;
        if (r9 == null) goto L12;
        List<Tag> r11 = r9.tags;
        if (r11 == null) goto L12;
        if (r11.isEmpty() == false) goto L9;
        boolean r12 = true;
    L10:
        if (r12 == true) goto L12;
    L13:
        if (r10 == false) goto L15;
        String r13 = r5.cinfo.tags.get(0).tid;
        Intrinsics.checkNotNullExpressionValue(r13, "from.cinfo.tags[0].tid");
        r0.setTagId(r13);
    L15:
        List<UserInfo> r14 = r5.users;
        if (r14 == null) goto L21;
        Intrinsics.checkNotNullExpressionValue(r14, "users");
        Iterator<T> r15 = r14.iterator();
    L19:
        if (r15.hasNext() == false) goto L21;
        UserInfo r16 = (UserInfo) r15.next();
        List<String> r17 = r0.getAvatarList();
        String r18 = r16.avatar;
        Intrinsics.checkNotNullExpressionValue(r18, "it.avatar");
        r17.add(r18);
    L21:
        if (r6 == null) goto L23;
        a.y(r0, r6);
    L23:
        return r0;
    L9:
        r12 = false;
    L12:
        r10 = false;
        goto L13
    }

    @NotNull
    public final ChannelsModuleBean l(@NotNull ChannelTab r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.FROM);
        final ChannelsModuleBean r0 = new ChannelsModuleBean();
        String r1 = r8.tab.icon;
        Intrinsics.checkNotNullExpressionValue(r1, "from.tab.icon");
        r0.j(r1);
        String r2 = r8.tab.title;
        Intrinsics.checkNotNullExpressionValue(r2, "from.tab.title");
        r0.k(r2);
        Boolean r3 = r8.tab.more;
        Intrinsics.checkNotNullExpressionValue(r3, "from.tab.more");
        r0.i(r3.booleanValue());
        String r4 = r8.tag_id;
        Intrinsics.checkNotNullExpressionValue(r4, "from.tag_id");
        r0.l(r4);
        List<Channel> r9 = r8.channels;
        Intrinsics.checkNotNullExpressionValue(r9, "from.channels");
        Iterator<T> r10 = r9.iterator();
        int r5 = 0;
    L4:
        if (r10.hasNext() == false) goto L9;
        Object r6 = r10.next();
        int r7 = r5 + 1;
        if (r5 >= 0) goto L8;
        kotlin.collections.r.v();
    L8:
        Channel r11 = (Channel) r6;
        List<com.yy.hiyo.bbs.bussiness.tag.bean.i> r12 = r0.b();
        r r13 = a;
        Intrinsics.checkNotNullExpressionValue(r11, "channel");
        com.yy.hiyo.bbs.bussiness.tag.bean.i r14 = r13.k(r11, null);
        r14.setColor(com.yy.appbase.recommend.data.a.a.d(r5));
        r12.add(r14);
        r5 = r7;
        goto L4
    L9:
        com.yy.base.taskexecutor.u.W(new q(r0));
        return r0;
    }

    @NotNull
    public final com.yy.hiyo.bbs.bussiness.tag.bean.g p(@NotNull NewUserTab r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.FROM);
        Intrinsics.checkNotNullParameter(r4, "token");
        com.yy.hiyo.bbs.bussiness.tag.bean.g r0 = new com.yy.hiyo.bbs.bussiness.tag.bean.g();
        String r5 = r3.title;
        Intrinsics.checkNotNullExpressionValue(r5, "from.title");
        r0.b(r5);
        r0.a(r4);
        return r0;
    }

    @NotNull
    public final com.yy.hiyo.bbs.bussiness.tag.bean.t q(@NotNull List<Banner> r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.FROM);
        com.yy.hiyo.bbs.bussiness.tag.bean.t r0 = new com.yy.hiyo.bbs.bussiness.tag.bean.t();
        Iterator<T> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        Banner r1 = (Banner) r6.next();
        r0.a().add(a.d(r1));
        goto L4
    L6:
        return r0;
    }

    @NotNull
    public final com.yy.hiyo.bbs.bussiness.tag.bean.v r(@NotNull Page r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.FROM);
        com.yy.hiyo.bbs.bussiness.tag.bean.v r0 = new com.yy.hiyo.bbs.bussiness.tag.bean.v();
        Long r1 = r4.snap;
        Intrinsics.checkNotNullExpressionValue(r1, "from.snap");
        r0.h(r1.longValue());
        Long r2 = r4.offset;
        Intrinsics.checkNotNullExpressionValue(r2, "from.offset");
        r0.g(r2.longValue());
        Long r5 = r4.total;
        Intrinsics.checkNotNullExpressionValue(r5, "from.total");
        r0.i(r5.longValue());
        return r0;
    }

    @NotNull
    public final TagBean s(@NotNull Tag r9, @NotNull String r10) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.FROM);
        Intrinsics.checkNotNullParameter(r10, "token");
        String r0 = r9.desc;
        String r1 = r9.image;
        Long r2 = r9.creator;
        long r3 = com.yy.appbase.account.b.n();
        if (r2 != null) goto L6;
    L18:
        ArrayList r4 = new ArrayList();
        List<String> r5 = r9.special_ids;
        if (r5 == null) goto L21;
        r4.addAll(r5);
    L21:
        TagBean.a r6 = TagBean.Companion.a();
        String r7 = r9.tid;
        Intrinsics.checkNotNullExpressionValue(r7, "from.tid");
        TagBean.a r8 = r6.Y(r7);
        Boolean r11 = r9.default_;
        Intrinsics.checkNotNullExpressionValue(r11, "from.default_");
        TagBean.a r12 = r8.f(r11.booleanValue());
        Intrinsics.checkNotNullExpressionValue(r0, "desc");
        TagBean.a r13 = r12.l(r0);
        Intrinsics.checkNotNullExpressionValue(r1, "cover");
        TagBean.a r14 = r13.Z(r1);
        String r15 = r9.text;
        Intrinsics.checkNotNullExpressionValue(r15, "from.text");
        TagBean.a r16 = r14.o0(r15);
        String r17 = r9.topic_id;
        Intrinsics.checkNotNullExpressionValue(r17, "from.topic_id");
        TagBean.a r18 = r16.q0(r17);
        Integer r19 = r9.status;
        Intrinsics.checkNotNullExpressionValue(r19, "from.status");
        TagBean.a r20 = r18.n0(r19.intValue());
        Boolean r21 = r9.operationalTag;
        Intrinsics.checkNotNullExpressionValue(r21, "from.operationalTag");
        TagBean.a r22 = r20.d0(r21.booleanValue());
        Boolean r23 = r9.operationalTag;
        Intrinsics.checkNotNullExpressionValue(r23, "from.operationalTag");
        TagBean.a r24 = r22.j0(r23.booleanValue());
        String r25 = r9.aid;
        Intrinsics.checkNotNullExpressionValue(r25, "from.aid");
        TagBean.a r26 = r24.e(r25);
        String r27 = r9.icon;
        Intrinsics.checkNotNullExpressionValue(r27, "from.icon");
        TagBean.a r28 = r26.X(r27);
        String r29 = r9.act_img;
        Intrinsics.checkNotNullExpressionValue(r29, "from.act_img");
        TagBean.a r30 = r28.a(r29);
        String r31 = r9.jump_url;
        Intrinsics.checkNotNullExpressionValue(r31, "from.jump_url");
        TagBean.a r32 = r30.g0(r31);
        Integer r33 = r9.use_count;
        Intrinsics.checkNotNullExpressionValue(r33, "from.use_count");
        TagBean.a r34 = r32.v0(r33.intValue());
        Integer r35 = r9.type;
        Intrinsics.checkNotNullExpressionValue(r35, "from.type");
        TagBean.a r36 = r34.t0(r35.intValue());
        Long r37 = r9.creator;
        Intrinsics.checkNotNullExpressionValue(r37, "from.creator");
        TagBean.a r38 = r36.k(r37.longValue());
        Integer r39 = r9.new_post;
        Intrinsics.checkNotNullExpressionValue(r39, "from.new_post");
        TagBean.a r40 = r38.i0(r39.intValue());
        Long r41 = r9.fans_num;
        Intrinsics.checkNotNullExpressionValue(r41, "from.fans_num");
        TagBean.a r42 = r40.m(r41.longValue());
        Long r43 = r9.total_post;
        Intrinsics.checkNotNullExpressionValue(r43, "from.total_post");
        TagBean.a r44 = r42.r0(r43.longValue());
        Boolean r45 = r9.is_followed;
        Intrinsics.checkNotNullExpressionValue(r45, "from.is_followed");
        TagBean.a r46 = r44.c0(r45.booleanValue());
        Boolean r47 = r9.able_share;
        Intrinsics.checkNotNullExpressionValue(r47, "from.able_share");
        TagBean.a r48 = r46.i(r47.booleanValue());
        Integer r49 = r9.pass;
        Intrinsics.checkNotNullExpressionValue(r49, "from.pass");
        TagBean.a r50 = r48.k0(r49.intValue());
        String r51 = r9.gid;
        Intrinsics.checkNotNullExpressionValue(r51, "from.gid");
        TagBean.a r52 = r50.V(r51);
        Long r53 = r9.mode;
        Intrinsics.checkNotNullExpressionValue(r53, "from.mode");
        TagBean.a r54 = r52.h0(r53.longValue()).m0(r4);
        String r55 = r9.universal_jump_url;
        Intrinsics.checkNotNullExpressionValue(r55, "from.universal_jump_url");
        TagBean.a r110 = r54.u0(r55).p0(r10);
        String r56 = r9.activity_jump_url;
        Intrinsics.checkNotNullExpressionValue(r56, "from.activity_jump_url");
        TagBean.a r111 = r110.c(r56);
        String r57 = r9.activity_template_name;
        Intrinsics.checkNotNullExpressionValue(r57, "from.activity_template_name");
        TagBean.a r112 = r111.d(r57);
        String r58 = r9.activity_template_id;
        Intrinsics.checkNotNullExpressionValue(r58, "from.activity_template_id");
        TagBean.a r113 = r112.b(r58);
        ByteString r59 = r9.blur_thumb;
        if (r59 == null) goto L24;
        byte[] r60 = r59.toByteArray();
    L25:
        TagBean.a r114 = r113.g(r60);
        String r61 = r9.create_post_icon;
        Intrinsics.checkNotNullExpressionValue(r61, "from.create_post_icon");
        TagBean.a r115 = r114.j(r61);
        Boolean r62 = r9.hot;
        Intrinsics.checkNotNullExpressionValue(r62, "from.hot");
        TagBean.a r116 = r115.W(r62.booleanValue());
        Boolean r63 = r9.is_feed_show;
        Intrinsics.checkNotNullExpressionValue(r63, "from.is_feed_show");
        return r116.b0(r63.booleanValue()).h();
    L24:
        r60 = null;
        goto L25
    L6:
        if (r2.longValue() != r3) goto L18;
        com.yy.hiyo.bbs.base.service.a r64 = com.yy.hiyo.bbs.base.service.a.a;
        String r65 = r9.tid;
        Intrinsics.checkNotNullExpressionValue(r65, "from.tid");
        BbsTagEditCacheDBBean r66 = r64.a(r65);
        if (r66 == null) goto L13;
        String r67 = r66.getTagDesc();
        if (r67 == null) goto L13;
        r0 = r67;
    L13:
        if (r66 == null) goto L18;
        String r68 = r66.getTagCover();
        if (r68 == null) goto L18;
        r1 = r68;
        goto L18
    }

    @NotNull
    public final com.yy.hiyo.bbs.bussiness.tag.bean.y u(@NotNull TagTab r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.FROM);
        Intrinsics.checkNotNullParameter(r6, "token");
        ArrayList r0 = new ArrayList();
        List<Tag> r7 = r5.tags;
        Intrinsics.checkNotNullExpressionValue(r7, "from.tags");
        Iterator<T> r8 = r7.iterator();
    L4:
        if (r8.hasNext() == false) goto L7;
        Tag r1 = (Tag) r8.next();
        r r2 = a;
        Intrinsics.checkNotNullExpressionValue(r1, "it");
        r0.add(r2.s(r1, r6));
        goto L4
    L7:
        return new com.yy.hiyo.bbs.bussiness.tag.bean.y(r0, r6);
    }

    @NotNull
    public final a1 w(@NotNull Topic r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.FROM);
        String r1 = r6.tid;
        Intrinsics.checkNotNullExpressionValue(r1, "from.tid");
        String r2 = r6.text;
        Intrinsics.checkNotNullExpressionValue(r2, "from.text");
        String r3 = r6.image;
        Intrinsics.checkNotNullExpressionValue(r3, "from.image");
        Integer r7 = r6.status;
        Intrinsics.checkNotNullExpressionValue(r7, "from.status");
        return new a1(r1, r2, r3, r7.intValue());
    }

    public final void y(@NotNull com.yy.hiyo.bbs.bussiness.tag.bean.i r3, @NotNull UserInfoKS r4) {
        Intrinsics.checkNotNullParameter(r3, "channel");
        Intrinsics.checkNotNullParameter(r4, "userInfo");
        String r0 = r4.nick;
        Intrinsics.checkNotNullExpressionValue(r0, "userInfo.nick");
        r3.setOwnerNick(r0);
        String r5 = r4.avatar;
        Intrinsics.checkNotNullExpressionValue(r5, "userInfo.avatar");
        r3.setOwnerAvatar(r5);
    }
}
