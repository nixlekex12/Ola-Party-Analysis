package com.yy.hiyo.bbs.bussiness.tag.tagdetail;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.GetTagPageRes;
import net.ihago.bbs.srv.mgr.GroupInfo;
import net.ihago.bbs.srv.mgr.ItemType;
import net.ihago.bbs.srv.mgr.PageItem;
import net.ihago.bbs.srv.mgr.PostInfo;
import net.ihago.bbs.srv.mgr.TagTab;
import net.ihago.room.api.rrec.RoomTabItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pageitem.Banner;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class k {

    @NotNull
    public static final k a = null;

    static {
        a = new k();
    }

    private k() {
    }

    private final com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.bean.b a(RoomTabItem r3) {
        return new com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.bean.b(com.yy.hiyo.channel.base.utils.b.a.c(r3));
    }

    public static /* synthetic */ List c(k r6, GetTagPageRes r7, CopyOnWriteArrayList r8, TagBean r9, String r10, BasePostInfo r11, int r12, Object r13) {
        if ((r12 & 16) == 0) goto L6;
        r11 = null;
    L6:
        return r6.b(r7, r8, r9, r10, r11);
    }

    private final List<com.yy.hiyo.bbs.base.bean.e0> d(BasePostInfo r8, List<com.yy.hiyo.bbs.base.bean.e0> r9) {
        if (r9.isEmpty() == false) goto L5;
        return r9;
    L5:
        String r0 = r8.getPostId();
        if (r0 != null) goto L8;
    L11:
        boolean r3 = true;
    L12:
        if (r3 == false) goto L14;
        return r9;
    L14:
        Iterator<T> r4 = r9.iterator();
    L16:
        if (r4.hasNext() == false) goto L25;
        Object r5 = r4.next();
        com.yy.hiyo.bbs.base.bean.e0 r6 = (com.yy.hiyo.bbs.base.bean.e0) r5;
        if ((r6 instanceof BasePostInfo) == true) goto L20;
    L22:
        boolean r7 = false;
    L23:
        if (r7 == false) goto L16;
    L26:
        com.yy.hiyo.bbs.base.bean.e0 r10 = (com.yy.hiyo.bbs.base.bean.e0) r5;
        if (r10 == null) goto L29;
        r9.remove(r10);
    L29:
        r9.add(0, r8);
        return r9;
    L20:
        if (Intrinsics.c(((BasePostInfo) r6).getPostId(), r0) == false) goto L22;
        r7 = true;
        goto L23
    L25:
        r5 = null;
        goto L26
    L8:
        if (kotlin.text.h.C(r0) == true) goto L11;
        r3 = false;
        goto L12
    }

    @NotNull
    public final List<com.yy.hiyo.bbs.base.bean.e0> b(@NotNull GetTagPageRes r10, @NotNull CopyOnWriteArrayList<BasePostInfo> r11, @Nullable TagBean r12, @NotNull String r13, @Nullable BasePostInfo r14) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r11, "postDataList");
        Intrinsics.checkNotNullParameter(r13, "curTagId");
        List<com.yy.hiyo.bbs.base.bean.e0> r15 = new ArrayList();
        ArrayList r16 = new ArrayList();
        Iterator<PageItem> r0 = r10.items.iterator();
    L4:
        if (r0.hasNext() == false) goto L61;
        PageItem r1 = r0.next();
        Integer r2 = r1.type;
        int r3 = ItemType.ITEM_TYPE_POST.getValue();
        Object r4 = null;
        if (r2 == null) goto L33;
        if (r2.intValue() != r3) goto L33;
        com.yy.hiyo.bbs.base.q r5 = com.yy.hiyo.bbs.base.q.a;
        PostInfo r6 = r1.post;
        Intrinsics.checkNotNullExpressionValue(r6, "item.post");
        String r7 = r10.token;
        if (r7 != null) goto L13;
        r7 = "";
    L13:
        BasePostInfo r8 = r5.f(r6, r7);
        if (r8 == null) goto L4;
        Iterator r9 = r11.iterator();
    L17:
        if (r9.hasNext() == false) goto L31;
        Object r17 = r9.next();
        BasePostInfo r18 = (BasePostInfo) r17;
        String r19 = r18.getPostId();
        boolean r20 = false;
        if (r19 != null) goto L21;
    L24:
        boolean r21 = true;
    L25:
        if (r21 == true) goto L29;
        if (Intrinsics.c(r18.getPostId(), r8.getPostId()) == false) goto L29;
        r20 = true;
    L29:
        if (r20 == false) goto L17;
        r4 = r17;
        goto L31
    L21:
        if (r19.length() == 0) goto L24;
        r21 = false;
    L31:
        if (r4 != null) goto L4;
        r15.add(r8);
        r16.add(r8);
    L33:
        int r22 = ItemType.ITEM_TYPE_BANNER.getValue();
        if (r2 != null) goto L37;
    L40:
        int r23 = ItemType.ITEM_TYPE_CHANNEL_TAB.getValue();
        if (r2 == null) goto L45;
        if (r2.intValue() == r23) goto L4;
    L45:
        int r24 = ItemType.ITEM_TYPE_TAG_TAB.getValue();
        if (r2 != null) goto L49;
    L51:
        int r25 = ItemType.ITEM_TYPE_GROUP.getValue();
        if (r2 == null) goto L4;
        if (r2.intValue() != r25) goto L4;
        GroupInfo r26 = r1.group;
        if (r26 == null) goto L4;
        RoomTabItem r27 = r26.tab;
        if (r27 == null) goto L4;
        com.yy.hiyo.bbs.base.bean.e0 r28 = a.a(r27);
    L39:
        r15.add(r28);
        goto L4
    L49:
        if (r2.intValue() != r24) goto L51;
        com.yy.hiyo.bbs.bussiness.common.r r29 = com.yy.hiyo.bbs.bussiness.common.r.a;
        TagTab r30 = r1.tag_tab;
        Intrinsics.checkNotNullExpressionValue(r30, "item.tag_tab");
        r28 = com.yy.hiyo.bbs.bussiness.common.r.v(r29, r30, null, 2, null);
        goto L39
    L37:
        if (r2.intValue() != r22) goto L40;
        com.yy.hiyo.bbs.bussiness.common.r r31 = com.yy.hiyo.bbs.bussiness.common.r.a;
        List<Banner> r32 = r1.banner;
        Intrinsics.checkNotNullExpressionValue(r32, "item.banner");
        r28 = r31.e(r32);
        goto L39
    L61:
        r11.addAll(r16);
        if (r14 != null) goto L64;
        return r15;
    L64:
        return d(r14, r15);
    }

    @NotNull
    public final List<com.yy.appbase.recommend.bean.d> e(@NotNull List<? extends com.yy.hiyo.bbs.base.bean.e0> r4) {
        Intrinsics.checkNotNullParameter(r4, "fromList");
        ArrayList r0 = new ArrayList();
        Iterator<T> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        com.yy.hiyo.bbs.base.bean.e0 r1 = (com.yy.hiyo.bbs.base.bean.e0) r5.next();
        if ((r1 instanceof com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.bean.b) == false) goto L4;
        r0.add(((com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.bean.b) r1).a());
        goto L4
    L8:
        return r0;
    }
}
