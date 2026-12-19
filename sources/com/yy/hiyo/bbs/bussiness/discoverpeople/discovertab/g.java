package com.yy.hiyo.bbs.bussiness.discoverpeople.discovertab;

import biz.UserInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.q;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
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
public final class g implements com.yy.base.datamapper.b<DiscoverUser, com.yy.hiyo.bbs.bussiness.discovery.bean.c> {
    public g() {
    }

    @Override // com.yy.base.datamapper.b
    public /* bridge */ /* synthetic */ boolean a(DiscoverUser r1) {
        return c(r1);
    }

    @Override // com.yy.base.datamapper.b
    public /* bridge */ /* synthetic */ com.yy.hiyo.bbs.bussiness.discovery.bean.c b(DiscoverUser r1, Object[] r2) {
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
    L15:
        return true;
    L14:
        if (r5.intValue() != 14) goto L15;
        return false;
    L17:
        return false;
    L5:
        if (kotlin.text.h.C(r0) == true) goto L8;
        r1 = false;
        goto L9
    }

    @NotNull
    public com.yy.hiyo.bbs.bussiness.discovery.bean.c d(@NotNull DiscoverUser r20, @NotNull Object... r21) {
        Intrinsics.checkNotNullParameter(r20, "input");
        Intrinsics.checkNotNullParameter(r21, "params");
        Integer r2 = r20.channel.plugin_info.type;
        if (r2 != null) goto L5;
        int r3 = -1;
    L6:
        String r4 = r20.channel.plugin_info.pid;
        if (r4 != null) goto L9;
        r4 = "";
    L9:
        ChannelPluginData r5 = new ChannelPluginData(r3, r4);
        List<UserInfo> r6 = r20.channel.users;
        Intrinsics.checkNotNullExpressionValue(r6, "input.channel.users");
        ArrayList r7 = new ArrayList();
        Iterator<T> r8 = r6.iterator();
    L10:
        boolean r9 = true;
        if (r8.hasNext() == false) goto L18;
        Object r10 = r8.next();
        Long r11 = ((UserInfo) r10).uid;
        Intrinsics.checkNotNullExpressionValue(r11, "it.uid");
        if (r11.longValue() > 0) goto L16;
        r9 = false;
    L16:
        if (r9 == false) goto L10;
        r7.add(r10);
        goto L10
    L18:
        ArrayList r13 = new ArrayList(r.w(r7, 10));
        Iterator r12 = r7.iterator();
    L20:
        if (r12.hasNext() == false) goto L25;
        String r14 = ((UserInfo) r12.next()).avatar;
        if (r14 != null) goto L24;
        r14 = "";
    L24:
        r13.add(r14);
        goto L20
    L25:
        List<AlbumInfo> r15 = r20.list;
        Intrinsics.checkNotNullExpressionValue(r15, "input.list");
        ArrayList r16 = new ArrayList();
        Iterator<T> r17 = r15.iterator();
    L27:
        if (r17.hasNext() == false) goto L34;
        AlbumInfo r18 = (AlbumInfo) r17.next();
        q r19 = q.a;
        ArrayList r22 = r.g(new PostSection[]{r18.media});
        int r110 = PostType.POST_TYPE_ROOT.getValue();
        String r111 = r18.post_id;
        Intrinsics.checkNotNullExpressionValue(r111, "it.post_id");
        BasePostInfo r23 = r19.h(r22, r110, r111);
        if (r23 != null) goto L31;
        r23 = null;
    L32:
        if (r23 == null) goto L27;
        r16.add(r23);
        goto L27
    L31:
        r23.setPostId(r18.post_id);
        r23.setRootId(r18.post_id);
        goto L32
    L34:
        Object r24 = r21[1];
        Intrinsics.f(r24, "null cannot be cast to non-null type com.yy.hiyo.channel.base.bean.ChannelDetailInfo");
        ChannelDetailInfo r25 = (ChannelDetailInfo) r24;
        Object r26 = r21[3];
        Intrinsics.f(r26, "null cannot be cast to non-null type com.yy.appbase.kvo.UserInfoKS");
        UserInfoKS r27 = (UserInfoKS) r26;
        String r28 = r20.reason;
        if (r28 != null) goto L37;
        String r29 = "";
    L38:
        String r30 = r20.distance;
        if (r30 != null) goto L41;
        String r112 = "";
    L42:
        Boolean r31 = r20.online;
        if (r31 != null) goto L45;
        boolean r113 = false;
    L46:
        Long r32 = r20.type;
        Intrinsics.checkNotNullExpressionValue(r32, "input.type");
        long r114 = r32.longValue();
        Object r1 = r21[0];
        Intrinsics.f(r1, "null cannot be cast to non-null type kotlin.String");
        String r115 = (String) r1;
        Long r33 = r20.offline_at;
        Intrinsics.checkNotNullExpressionValue(r33, "input.offline_at");
        long r116 = r33.longValue();
        String r0 = r20.game.icon;
        if (r0 != null) goto L50;
        r0 = "";
    L50:
        return new com.yy.hiyo.bbs.bussiness.discovery.bean.c(r25, r5, r27, r29, r112, r113, r114, r115, r13, r116, r16, r0);
    L45:
        r113 = r31.booleanValue();
        goto L46
    L41:
        r112 = r30;
        goto L42
    L37:
        r29 = r28;
        goto L38
    L5:
        r3 = r2.intValue();
        goto L6
    }
}
