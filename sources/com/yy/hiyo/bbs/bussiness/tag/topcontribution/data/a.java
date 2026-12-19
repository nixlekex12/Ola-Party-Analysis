package com.yy.hiyo.bbs.bussiness.tag.topcontribution.data;

import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.bbs.base.bean.sectioninfo.PostImage;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.bbs.base.q;
import com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.b;
import com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.c;
import com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.d;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.entity.PostSecType;
import net.ihago.bbs.srv.mgr.AlbumInfo;
import net.ihago.bbs.srv.mgr.BoardUser;
import net.ihago.bbs.srv.mgr.TagBoard;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    private final b b(BoardUser r12) {
        b r0 = new b();
        List<AlbumInfo> r1 = r12.list;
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
        List r9 = q.a.p(r3.media.content, PostImage.class);
        if (r9 == null) goto L6;
        Iterator r10 = r9.iterator();
    L24:
        if (r10.hasNext() == false) goto L6;
        PostImage r11 = (PostImage) r10.next();
        String r13 = r11.getMUrl();
        if (r13 != null) goto L28;
    L31:
        boolean r14 = true;
    L32:
        if (r14 == true) goto L24;
        List<d> r15 = r0.a();
        String r16 = r3.post_id;
        Intrinsics.checkNotNullExpressionValue(r16, "albumInfo.post_id");
        String r17 = r11.getMUrl();
        Intrinsics.e(r17);
        r15.add(new d(r16, r17));
        goto L24
    L28:
        if (r13.length() == 0) goto L31;
        r14 = false;
        goto L32
    L15:
        if (r7.length() == 0) goto L18;
        r8 = false;
    L34:
        int r18 = PostSecType.POST_SEC_TYPE_VEDIO.getValue();
        if (r4 == null) goto L6;
        if (r4.intValue() != r18) goto L6;
        Object r19 = com.yy.base.utils.json.a.l(r3.media.content, VideoSectionInfo.class);
        Intrinsics.f(r19, "null cannot be cast to non-null type com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo");
        VideoSectionInfo r20 = (VideoSectionInfo) r19;
        String r21 = r20.getMSnap();
        if (r21 != null) goto L42;
    L43:
        r6 = true;
    L44:
        if (r6 == true) goto L6;
        List<d> r22 = r0.a();
        String r23 = r3.post_id;
        Intrinsics.checkNotNullExpressionValue(r23, "albumInfo.post_id");
        String r24 = r20.getMSnap();
        Intrinsics.e(r24);
        r22.add(new d(r23, r24));
        goto L6
    L42:
        if (r21.length() != 0) goto L44;
    L46:
        UserInfo r25 = r12.user;
        if (r25 == null) goto L49;
        Intrinsics.checkNotNullExpressionValue(r25, "user");
        String r26 = r25.avatar;
        Intrinsics.checkNotNullExpressionValue(r26, "it.avatar");
        r0.g(r26);
        Long r27 = r25.uid;
        Intrinsics.checkNotNullExpressionValue(r27, "it.uid");
        r0.k(r27.longValue());
        String r28 = r25.nick;
        Intrinsics.checkNotNullExpressionValue(r28, "it.nick");
        r0.h(r28);
    L49:
        Integer r29 = r12.rank;
        Intrinsics.checkNotNullExpressionValue(r29, "from.rank");
        r0.i(r29.intValue());
        Integer r110 = r12.score;
        Intrinsics.checkNotNullExpressionValue(r110, "from.score");
        r0.j(r110.intValue());
        return r0;
    }

    @NotNull
    public final com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.a a(@NotNull UserInfo r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.FROM);
        com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.a r0 = new com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.a();
        Long r1 = r4.uid;
        Intrinsics.checkNotNullExpressionValue(r1, "from.uid");
        r0.f(r1.longValue());
        String r2 = r4.nick;
        Intrinsics.checkNotNullExpressionValue(r2, "from.nick");
        r0.e(r2);
        String r5 = r4.avatar;
        Intrinsics.checkNotNullExpressionValue(r5, "from.avatar");
        r0.d(r5);
        return r0;
    }

    @NotNull
    public final c c(@NotNull TagBoard r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.FROM);
        c r0 = new c();
        Integer r1 = r6.my_rank;
        Intrinsics.checkNotNullExpressionValue(r1, "from.my_rank");
        r0.e(r1.intValue());
        Integer r2 = r6.delta;
        Intrinsics.checkNotNullExpressionValue(r2, "from.delta");
        r0.d(r2.intValue());
        List<BoardUser> r7 = r6.rank_list;
        if (r7 == null) goto L8;
        Intrinsics.checkNotNullExpressionValue(r7, "rank_list");
        Iterator<T> r8 = r7.iterator();
    L6:
        if (r8.hasNext() == false) goto L8;
        BoardUser r3 = (BoardUser) r8.next();
        List<b> r4 = r0.c();
        a r5 = a;
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        r4.add(r5.b(r3));
    L8:
        return r0;
    }
}
