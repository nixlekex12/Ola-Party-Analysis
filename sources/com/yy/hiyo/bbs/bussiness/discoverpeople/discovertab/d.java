package com.yy.hiyo.bbs.bussiness.discoverpeople.discovertab;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.q;
import com.yy.hiyo.bbs.bussiness.discovery.bean.k;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.entity.PostSection;
import net.ihago.bbs.srv.entity.PostType;
import net.ihago.bbs.srv.mgr.AlbumInfo;
import net.ihago.bbs.srv.mgr.DiscoverUser;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class d implements com.yy.base.datamapper.b<DiscoverUser, k> {
    public d() {
    }

    @Override // com.yy.base.datamapper.b
    public /* bridge */ /* synthetic */ boolean a(DiscoverUser r1) {
        return c(r1);
    }

    @Override // com.yy.base.datamapper.b
    public /* bridge */ /* synthetic */ k b(DiscoverUser r1, Object[] r2) {
        return d(r1, r2);
    }

    public boolean c(@NotNull DiscoverUser r4) {
        Intrinsics.checkNotNullParameter(r4, "input");
        String r0 = r4.channel.cinfo.cid;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L17;
        Integer r5 = r4.channel.plugin_info.type;
        if (r5 != null) goto L14;
        return false;
    L14:
        if (r5.intValue() != 14) goto L18;
        return true;
    L18:
        return false;
    L17:
        return false;
    L5:
        if (kotlin.text.h.C(r0) == true) goto L8;
        r1 = false;
        goto L9
    }

    @NotNull
    public k d(@NotNull DiscoverUser r17, @NotNull Object... r18) {
        Intrinsics.checkNotNullParameter(r17, "input");
        Intrinsics.checkNotNullParameter(r18, "params");
        List<AlbumInfo> r2 = r17.list;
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
        Object r10 = r18[1];
        Intrinsics.f(r10, "null cannot be cast to non-null type com.yy.hiyo.channel.base.bean.ChannelDetailInfo");
        ChannelDetailInfo r11 = (ChannelDetailInfo) r10;
        Object r12 = r18[3];
        Intrinsics.f(r12, "null cannot be cast to non-null type com.yy.appbase.kvo.UserInfoKS");
        UserInfoKS r13 = (UserInfoKS) r12;
        String r14 = r17.reason;
        if (r14 != null) goto L14;
        String r16 = "";
    L15:
        String r19 = r17.distance;
        if (r19 != null) goto L18;
        String r20 = "";
    L19:
        Boolean r21 = r17.online;
        if (r21 != null) goto L22;
        boolean r110 = false;
    L23:
        Long r22 = r17.type;
        Intrinsics.checkNotNullExpressionValue(r22, "input.type");
        long r111 = r22.longValue();
        Object r1 = r18[0];
        Intrinsics.f(r1, "null cannot be cast to non-null type kotlin.String");
        Long r0 = r17.offline_at;
        Intrinsics.checkNotNullExpressionValue(r0, "input.offline_at");
        return new k(r11, r13, r16, r20, r110, r111, (String) r1, r0.longValue(), r15);
    L22:
        r110 = r21.booleanValue();
        goto L23
    L18:
        r20 = r19;
        goto L19
    L14:
        r16 = r14;
        goto L15
    }
}
