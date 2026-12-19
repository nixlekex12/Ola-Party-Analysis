package com.yy.hiyo.bbs.home.mapper;

import biz.CInfo;
import biz.PluginInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.datamapper.d;
import com.yy.hiyo.bbs.base.bean.k;
import com.yy.hiyo.bbs.base.bean.l;
import com.yy.hiyo.bbs.base.bean.m;
import com.yy.hiyo.bbs.base.bean.n;
import com.yy.hiyo.bbs.base.bean.o;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import net.ihago.bbs.srv.entity.PostSection;
import net.ihago.bbs.srv.entity.PostType;
import net.ihago.bbs.srv.mgr.AlbumInfo;
import net.ihago.bbs.srv.mgr.Channel;
import net.ihago.bbs.srv.mgr.DiscoverUser;
import org.jetbrains.annotations.NotNull;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements d<DiscoverUser, o> {

    @NotNull
    private String a;
    private boolean b;

    public b() {
        this.a = "";
    }

    private final k e(UserInfoKS r13, DiscoverUser r14) {
        ArrayList r1 = new ArrayList();
        Iterator<AlbumInfo> r0 = r14.list.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        AlbumInfo r2 = r0.next();
        q r3 = q.a;
        ArrayList r4 = r.g(new PostSection[]{r2.media});
        int r5 = PostType.POST_TYPE_ROOT.getValue();
        String r6 = r2.post_id;
        Intrinsics.checkNotNullExpressionValue(r6, "album.post_id");
        BasePostInfo r7 = r3.h(r4, r5, r6);
        if (r7 == null) goto L4;
        r7.setPostId(r2.post_id);
        r7.setRootId(r2.post_id);
        r1.add(r7);
        goto L4
    L9:
        String r8 = r14.reason;
        Intrinsics.checkNotNullExpressionValue(r8, "input.reason");
        Long r15 = r14.type;
        Intrinsics.checkNotNullExpressionValue(r15, "input.type");
        return new k(r1, r13, r8, r15.longValue(), this.a, this.b, false, 64, null);
    }

    @Override // com.yy.base.datamapper.d
    public /* bridge */ /* synthetic */ o a(DiscoverUser r1) {
        return b(r1);
    }

    @NotNull
    public o b(@NotNull DiscoverUser r15) {
        Intrinsics.checkNotNullParameter(r15, "input");
        UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).QD(r15);
        Intrinsics.checkNotNullExpressionValue(r0, "getService(IUserInfoServ…).fromDiscoverUser(input)");
        Channel r1 = r15.channel;
        String r2 = null;
        if (r1 == null) goto L7;
        CInfo r3 = r1.cinfo;
        if (r3 == null) goto L7;
        String r4 = r3.cid;
    L8:
        String r5 = "";
        if (r4 != null) goto L11;
        String r6 = "";
    L12:
        List<AlbumInfo> r7 = r15.list;
        boolean r8 = false;
        if (r7 != null) goto L15;
    L18:
        boolean r9 = true;
    L19:
        if (r9 == true) goto L22;
        return e(r0, r15);
    L22:
        if ((!h.C(r6)) == false) goto L44;
        Channel r10 = r15.channel;
        if (r10 == null) goto L33;
        PluginInfo r11 = r10.plugin_info;
        if (r11 == null) goto L33;
        Integer r12 = r11.type;
        if (r12 == null) goto L33;
        if (r12.intValue() != 14) goto L33;
        r8 = true;
    L33:
        if (r8 == false) goto L43;
        Channel r13 = r15.channel;
        if (r13 == null) goto L39;
        CInfo r14 = r13.cinfo;
        if (r14 == null) goto L39;
        r2 = r14.room_avatar;
    L39:
        if (r2 == null) goto L42;
        r5 = r2;
    L42:
        String r16 = r15.reason;
        Intrinsics.checkNotNullExpressionValue(r16, "input.reason");
        Long r17 = r15.type;
        Intrinsics.checkNotNullExpressionValue(r17, "input.type");
        return new l(r6, r5, r0, r16, r17.longValue(), this.a, this.b, false, TJ.FLAG_FORCESSE3, null);
    L43:
        String r18 = r15.reason;
        Intrinsics.checkNotNullExpressionValue(r18, "input.reason");
        Long r19 = r15.type;
        Intrinsics.checkNotNullExpressionValue(r19, "input.type");
        return new n(r6, r0, r18, r19.longValue(), this.a, this.b, false, 64, null);
    L44:
        String r20 = r15.reason;
        Intrinsics.checkNotNullExpressionValue(r20, "input.reason");
        Long r110 = r15.type;
        Intrinsics.checkNotNullExpressionValue(r110, "input.type");
        return new m(r0, r20, r110.longValue(), this.a, this.b, false, 32, null);
    L15:
        if (r7.isEmpty() == true) goto L18;
        r9 = false;
        goto L19
    L11:
        r6 = r4;
    L7:
        r4 = null;
        goto L8
    }

    public final void c(boolean r1) {
        this.b = r1;
    }

    public final void d(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }
}
