package com.yy.hiyo.bbs.bussiness.discoverpeople.discovertab.share;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.s0;
import com.yy.hiyo.bbs.base.q;
import com.yy.hiyo.bbs.base.service.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.srv.strategy.AlbumInfo;
import net.ihago.base.srv.strategy.DiscoverUser;
import net.ihago.base.srv.strategy.EDiscoverType;
import net.ihago.bbs.srv.entity.PostSection;
import net.ihago.bbs.srv.entity.PostType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class a implements com.yy.base.datamapper.b<DiscoverUser, com.yy.hiyo.bbs.bussiness.discovery.bean.b> {
    public a() {
    }

    @Override // com.yy.base.datamapper.b
    public /* bridge */ /* synthetic */ boolean a(DiscoverUser r1) {
        return c(r1);
    }

    @Override // com.yy.base.datamapper.b
    public /* bridge */ /* synthetic */ com.yy.hiyo.bbs.bussiness.discovery.bean.b b(DiscoverUser r1, Object[] r2) {
        return d(r1, r2);
    }

    public boolean c(@NotNull DiscoverUser r2) {
        Intrinsics.checkNotNullParameter(r2, "input");
        List<AlbumInfo> r3 = r2.medias;
        if (r3 != null) goto L5;
    L8:
        boolean r4 = true;
    L10:
        return !r4;
    L5:
        if (r3.isEmpty() == true) goto L8;
        r4 = false;
        goto L10
    }

    @NotNull
    public com.yy.hiyo.bbs.bussiness.discovery.bean.b d(@NotNull DiscoverUser r17, @NotNull Object... r18) {
        Intrinsics.checkNotNullParameter(r17, "input");
        Intrinsics.checkNotNullParameter(r18, "params");
        List<AlbumInfo> r2 = r17.medias;
        Intrinsics.checkNotNullExpressionValue(r2, "input.medias");
        ArrayList r5 = new ArrayList();
        Iterator<T> r3 = r2.iterator();
    L3:
        BasePostInfo r4 = null;
        if (r3.hasNext() == false) goto L11;
        AlbumInfo r6 = (AlbumInfo) r3.next();
        q r7 = q.a;
        ArrayList r8 = r.g(new PostSection[]{r6.media});
        int r9 = PostType.POST_TYPE_ROOT.getValue();
        String r10 = r6.post_id;
        Intrinsics.checkNotNullExpressionValue(r10, "it.post_id");
        BasePostInfo r11 = r7.h(r8, r9, r10);
        if (r11 == null) goto L9;
        r11.setPostId(r6.post_id);
        r11.setRootId(r6.post_id);
        r4 = r11;
    L9:
        if (r4 == null) goto L3;
        r5.add(r4);
        goto L3
    L11:
        Long r12 = r17.type;
        long r13 = EDiscoverType.DiscoverSelfieTag.getValue();
        if (r12 != null) goto L15;
    L19:
        s0 r14 = null;
    L20:
        Object r15 = r18[3];
        Intrinsics.f(r15, "null cannot be cast to non-null type com.yy.appbase.kvo.UserInfoKS");
        UserInfoKS r16 = (UserInfoKS) r15;
        String r19 = r17.reason;
        if (r19 != null) goto L23;
        String r20 = "";
    L24:
        String r21 = r17.distance_str;
        if (r21 != null) goto L27;
        String r22 = "";
    L28:
        Boolean r23 = r17.online;
        if (r23 != null) goto L31;
        boolean r110 = false;
    L32:
        Long r24 = r17.type;
        Intrinsics.checkNotNullExpressionValue(r24, "input.type");
        long r111 = r24.longValue();
        Object r1 = r18[0];
        Intrinsics.f(r1, "null cannot be cast to non-null type kotlin.String");
        Long r0 = r17.offline_at;
        Intrinsics.checkNotNullExpressionValue(r0, "input.offline_at");
        return new com.yy.hiyo.bbs.bussiness.discovery.bean.b(r5, r16, r20, r22, r110, r111, (String) r1, r14, r0.longValue());
    L31:
        r110 = r23.booleanValue();
        goto L32
    L27:
        r22 = r21;
        goto L28
    L23:
        r20 = r19;
        goto L24
    L15:
        if (r12.longValue() != r13) goto L19;
        com.yy.hiyo.bbs.base.bean.b r25 = ((g) ServiceManagerProxy.getService(g.class)).w1().f();
        if (r25 == null) goto L19;
        r14 = r25.n();
        goto L20
    }
}
