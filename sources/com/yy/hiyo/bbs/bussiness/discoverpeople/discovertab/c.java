package com.yy.hiyo.bbs.bussiness.discoverpeople.discovertab;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.q;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.srv.strategy.EDiscoverType;
import net.ihago.bbs.srv.entity.PostSection;
import net.ihago.bbs.srv.entity.PostType;
import net.ihago.bbs.srv.mgr.AlbumInfo;
import net.ihago.bbs.srv.mgr.DiscoverUser;
import net.ihago.bbs.srv.mgr.GameInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class c implements com.yy.base.datamapper.b<DiscoverUser, com.yy.hiyo.bbs.bussiness.discovery.bean.h> {
    public c() {
    }

    @Override // com.yy.base.datamapper.b
    public /* bridge */ /* synthetic */ boolean a(DiscoverUser r1) {
        return c(r1);
    }

    @Override // com.yy.base.datamapper.b
    public /* bridge */ /* synthetic */ com.yy.hiyo.bbs.bussiness.discovery.bean.h b(DiscoverUser r1, Object[] r2) {
        return d(r1, r2);
    }

    public boolean c(@NotNull DiscoverUser r8) {
        Intrinsics.checkNotNullParameter(r8, "input");
        Long r0 = r8.type;
        long r1 = EDiscoverType.DiscoverGangUp.getValue();
        if (r0 != null) goto L6;
    L24:
        return false;
    L6:
        if (r0.longValue() != r1) goto L24;
        String r2 = r8.channel.cinfo.cid;
        if (r2 != null) goto L10;
    L13:
        boolean r3 = true;
    L14:
        if (r3 == true) goto L24;
        String r9 = r8.game.gid;
        if (r9 != null) goto L18;
    L21:
        boolean r10 = true;
    L22:
        if (r10 == true) goto L24;
        return true;
    L18:
        if (kotlin.text.h.C(r9) == true) goto L21;
        r10 = false;
        goto L22
    L10:
        if (kotlin.text.h.C(r2) == true) goto L13;
        r3 = false;
        goto L14
    }

    @NotNull
    public com.yy.hiyo.bbs.bussiness.discovery.bean.h d(@NotNull DiscoverUser r18, @NotNull Object... r19) {
        Intrinsics.checkNotNullParameter(r18, "input");
        Intrinsics.checkNotNullParameter(r19, "params");
        List<AlbumInfo> r2 = r18.list;
        Intrinsics.checkNotNullExpressionValue(r2, "input.list");
        ArrayList r15 = new ArrayList();
        Iterator<T> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L11;
        AlbumInfo r4 = (AlbumInfo) r3.next();
        q r6 = q.a;
        ArrayList r5 = r.g(new PostSection[]{r4.media});
        int r7 = PostType.POST_TYPE_ROOT.getValue();
        String r8 = r4.post_id;
        Intrinsics.checkNotNullExpressionValue(r8, "it.post_id");
        BasePostInfo r9 = r6.h(r5, r7, r8);
        if (r9 != null) goto L8;
        r9 = null;
    L9:
        if (r9 == null) goto L4;
        r15.add(r9);
        goto L4
    L8:
        r9.setPostId(r4.post_id);
        r9.setRootId(r4.post_id);
        goto L9
    L11:
        Object r10 = r19[1];
        Intrinsics.f(r10, "null cannot be cast to non-null type com.yy.hiyo.channel.base.bean.ChannelDetailInfo");
        ChannelDetailInfo r11 = (ChannelDetailInfo) r10;
        Object r12 = r19[3];
        Intrinsics.f(r12, "null cannot be cast to non-null type com.yy.appbase.kvo.UserInfoKS");
        UserInfoKS r13 = (UserInfoKS) r12;
        String r14 = r18.reason;
        if (r14 != null) goto L14;
        String r16 = "";
    L15:
        String r17 = r18.distance;
        if (r17 != null) goto L18;
        String r20 = "";
    L19:
        Boolean r21 = r18.online;
        if (r21 != null) goto L22;
        boolean r110 = false;
    L23:
        Long r22 = r18.type;
        Intrinsics.checkNotNullExpressionValue(r22, "input.type");
        long r111 = r22.longValue();
        Object r1 = r19[0];
        Intrinsics.f(r1, "null cannot be cast to non-null type kotlin.String");
        String r23 = (String) r1;
        Long r24 = r18.offline_at;
        Intrinsics.checkNotNullExpressionValue(r24, "input.offline_at");
        long r112 = r24.longValue();
        GameInfo r0 = r18.game;
        String r25 = r0.icon;
        if (r25 != null) goto L26;
        r25 = "";
        String r113 = r25;
    L27:
        String r26 = r0.desc;
        if (r26 != null) goto L30;
        r26 = r113;
    L30:
        String r27 = r0.im;
        if (r27 != null) goto L34;
        r27 = r113;
    L34:
        return new com.yy.hiyo.bbs.bussiness.discovery.bean.h(r11, r13, r16, r20, r110, r111, r23, r112, r15, new com.yy.hiyo.bbs.bussiness.discovery.bean.g(r25, r26, r27));
    L26:
        r113 = "";
        goto L27
    L22:
        r110 = r21.booleanValue();
        goto L23
    L18:
        r20 = r17;
        goto L19
    L14:
        r16 = r14;
        goto L15
    }
}
