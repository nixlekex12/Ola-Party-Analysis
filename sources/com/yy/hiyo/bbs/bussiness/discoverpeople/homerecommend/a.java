package com.yy.hiyo.bbs.bussiness.discoverpeople.homerecommend;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.hiyo.bbs.base.bean.k;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.entity.PostSection;
import net.ihago.bbs.srv.entity.PostType;
import net.ihago.bbs.srv.mgr.AlbumInfo;
import net.ihago.bbs.srv.mgr.DiscoverUser;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements com.yy.base.datamapper.b<DiscoverUser, k> {
    public a() {
    }

    @Override // com.yy.base.datamapper.b
    public /* bridge */ /* synthetic */ boolean a(DiscoverUser r1) {
        return c(r1);
    }

    @Override // com.yy.base.datamapper.b
    public /* bridge */ /* synthetic */ k b(DiscoverUser r1, Object[] r2) {
        return d(r1, r2);
    }

    public boolean c(@NotNull DiscoverUser r2) {
        Intrinsics.checkNotNullParameter(r2, "input");
        List<AlbumInfo> r3 = r2.list;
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
    public k d(@NotNull DiscoverUser r14, @NotNull Object... r15) {
        Intrinsics.checkNotNullParameter(r14, "input");
        Intrinsics.checkNotNullParameter(r15, "params");
        ArrayList r2 = new ArrayList();
        Iterator<AlbumInfo> r0 = r14.list.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        AlbumInfo r1 = r0.next();
        q r4 = q.a;
        ArrayList r3 = r.g(new PostSection[]{r1.media});
        int r5 = PostType.POST_TYPE_ROOT.getValue();
        String r6 = r1.post_id;
        Intrinsics.checkNotNullExpressionValue(r6, "album.post_id");
        BasePostInfo r7 = r4.h(r3, r5, r6);
        if (r7 == null) goto L4;
        r7.setPostId(r1.post_id);
        r7.setRootId(r1.post_id);
        r2.add(r7);
        goto L4
    L9:
        UserInfoKS r8 = ((g0) ServiceManagerProxy.getService(g0.class)).QD(r14);
        Intrinsics.checkNotNullExpressionValue(r8, "getService(IUserInfoServ…).fromDiscoverUser(input)");
        String r9 = r14.reason;
        if (r9 != null) goto L12;
        r9 = "";
    L12:
        String r10 = r9;
        Long r11 = r14.type;
        Intrinsics.checkNotNullExpressionValue(r11, "input.type");
        long r12 = r11.longValue();
        Object r16 = r15[0];
        Intrinsics.f(r16, "null cannot be cast to non-null type kotlin.String");
        String r13 = (String) r16;
        Boolean r17 = r14.online;
        if (r17 != null) goto L15;
        boolean r18 = false;
    L17:
        return new k(r2, r8, r10, r12, r13, false, r18, 32, null);
    L15:
        r18 = r17.booleanValue();
        goto L17
    }
}
