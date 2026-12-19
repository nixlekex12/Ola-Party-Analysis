package com.yy.hiyo.channel.component.act;

import android.content.Context;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.plugins.family.base.n;
import com.yy.hiyo.channel.plugins.family.base.q;
import com.yy.hiyo.wallet.base.action.RoomActivityAction;
import com.yy.hiyo.wallet.base.action.RoomActivityActionList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class c extends com.yy.appbase.ui.widget.banner.b<com.yy.hiyo.channel.component.act.rightbanner.ui.d> {

    @NotNull
    private final com.yy.hiyo.channel.component.act.rightbanner.b b;

    @NotNull
    private final String c;

    @Nullable
    private RoomActivityActionList d;

    @Nullable
    private com.yy.hiyo.channel.component.act.rightbanner.ui.d e;

    @NotNull
    private final ArrayList<Long> f;

    @NotNull
    private final ArrayList<com.yy.hiyo.channel.component.act.rightbanner.ui.d> g;

    @NotNull
    private final int[] h;

    public c(@NotNull com.yy.hiyo.channel.component.act.rightbanner.b r2) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        this.b = r2;
        this.c = "ActivityBannerActionAdapter";
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new int[]{R.id.debug_action_item_id_1, R.id.debug_action_item_id_2, R.id.debug_action_item_id_3, R.id.debug_action_item_id_4, R.id.debug_action_item_id_5, R.id.debug_action_item_id_6, R.id.debug_action_item_id_7, R.id.debug_action_item_id_8, R.id.debug_action_item_id_9, R.id.debug_action_item_id_10};
    }

    @Override // com.yy.appbase.ui.widget.banner.b
    public /* bridge */ /* synthetic */ View b(Context r1, int r2) {
        return j(r1, r2);
    }

    @Override // com.yy.appbase.ui.widget.banner.b
    public int d() {
        RoomActivityActionList r0 = this.d;
        if (r0 == null) goto L7;
        CopyOnWriteArrayList<RoomActivityAction> r1 = r0.list;
        if (r1 == null) goto L7;
        return r1.size();
    L7:
        return 0;
    }

    @Override // com.yy.appbase.ui.widget.banner.b
    public /* bridge */ /* synthetic */ void e(int r1, View r2) {
        m(r1, (com.yy.hiyo.channel.component.act.rightbanner.ui.d) r2);
    }

    @Override // com.yy.appbase.ui.widget.banner.b
    public void g(int r2, @NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemContainer");
        if (r2 >= 0) goto L5;
        return;
    L5:
        if (r2 >= this.g.size()) goto L9;
        this.b.Ub(this.g.get(r2).getData());
        return;
    }

    @Override // com.yy.appbase.ui.widget.banner.b
    public /* bridge */ /* synthetic */ void i(int r1, View r2) {
        n(r1, (com.yy.hiyo.channel.component.act.rightbanner.ui.d) r2);
    }

    @Nullable
    public com.yy.hiyo.channel.component.act.rightbanner.ui.d j(@NotNull Context r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        RoomActivityActionList r0 = this.d;
        if (r0 == null) goto L7;
        CopyOnWriteArrayList<RoomActivityAction> r1 = r0.list;
        if (r1 == null) goto L7;
        RoomActivityAction r2 = r1.get(r6);
    L8:
        if (r2 != null) goto L10;
        return null;
    L10:
        com.yy.hiyo.channel.component.act.rightbanner.viewmanager.a r3 = this.b.x9(r2.pictureType);
        if (r3 == null) goto L19;
        com.yy.hiyo.channel.component.act.rightbanner.ui.d r7 = r3.a(r5, r2);
        Intrinsics.checkNotNullExpressionValue(r7, "baseViewManager.getView(context, activityAction)");
        if (g.f == false) goto L17;
        int[] r4 = this.h;
        if (r6 >= r4.length) goto L17;
        r7.setId(r4[r6]);
    L17:
        this.g.add(r7);
        return r7;
    L19:
        return null;
    L7:
        r2 = null;
        goto L8
    }

    public final void k() {
        this.g.clear();
        this.e = null;
    }

    @Nullable
    public final com.yy.hiyo.channel.component.act.rightbanner.ui.d l() {
        return this.e;
    }

    public void m(int r1, @NotNull com.yy.hiyo.channel.component.act.rightbanner.ui.d r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        if ((r2 instanceof com.yy.hiyo.channel.component.act.rightbanner.ui.a) == false) goto L6;
        ((com.yy.hiyo.channel.component.act.rightbanner.ui.a) r2).onPause();
        return;
    }

    public void n(int r10, @NotNull com.yy.hiyo.channel.component.act.rightbanner.ui.d r11) {
        Intrinsics.checkNotNullParameter(r11, "itemView");
        this.e = r11;
        if ((r11 instanceof com.yy.hiyo.channel.component.act.rightbanner.ui.a) == false) goto L5;
        ((com.yy.hiyo.channel.component.act.rightbanner.ui.a) r11).onResume();
    L5:
        m.l(this.c, "onBannerShow position %s", new Object[]{Integer.valueOf(r10)});
        if (this.b.Id() != null) goto L8;
        return;
    L8:
        if (this.b.Id().f() == null) goto L43;
        RoomActivityActionList r12 = this.b.Id().f();
        Intrinsics.e(r12);
        if (r.t(r12.list) <= r10) goto L44;
        RoomActivityActionList r13 = this.b.Id().f();
        Intrinsics.e(r13);
        RoomActivityAction r14 = r13.list.get(r10);
        this.b.p2(r10, r14);
        if (r14 != null) goto L14;
        return;
    L14:
        if (this.b.ve() == false) goto L16;
        return;
    L16:
        if (g.t == true) goto L18;
        return;
    L18:
        if (this.f.contains(Long.valueOf(r14.id)) == true) goto L48;
        j r15 = ((l) ServiceManagerProxy.getService(l.class)).tm(this.b.getRoomId());
        if (r15 == null) goto L49;
        y r16 = r15.x();
        if (r16 == null) goto L50;
        ChannelDetailInfo r17 = r16.a1();
        if (r17 == null) goto L51;
        ChannelInfo r18 = r17.baseInfo;
        if (r18 == null) goto L52;
        q r19 = ((n) ServiceManagerProxy.getService(n.class)).Cc(r18.ownerUid);
        Boolean r1 = null;
        if (r19 == null) goto L30;
        Boolean r110 = Boolean.valueOf(r19.f());
    L31:
        boolean r7 = com.yy.appbase.extension.a.a(r110);
        j r111 = ((l) ServiceManagerProxy.getService(l.class)).tm(this.b.getRoomId());
        if (r111 == null) goto L40;
        y r112 = r111.x();
        if (r112 == null) goto L40;
        ChannelDetailInfo r113 = r112.a1();
        if (r113 == null) goto L40;
        ChannelInfo r114 = r113.baseInfo;
        if (r114 == null) goto L40;
        r1 = Boolean.valueOf(r114.isFamily());
    L40:
        RoomTrack.INSTANCE.roomRightBottomActShow(this.b.getRoomId(), r14.id, r14.linkUrl, r7, com.yy.appbase.extension.a.a(r1));
        this.f.add(Long.valueOf(r14.id));
        return;
    L30:
        r110 = null;
        goto L31
    L52:
        return;
    L51:
        return;
    L50:
        return;
    L49:
        return;
    L48:
        return;
    L44:
        return;
    }

    public final void o(@Nullable RoomActivityActionList r3) {
        if (Intrinsics.c(this.d, r3) == true) goto L14;
        RoomActivityActionList r0 = this.d;
        CopyOnWriteArrayList<RoomActivityAction> r1 = null;
        if (r0 == null) goto L7;
        CopyOnWriteArrayList<RoomActivityAction> r2 = r0.list;
    L8:
        if (r3 == null) goto L11;
        r1 = r3.list;
    L11:
        if (Intrinsics.c(r2, r1) == true) goto L15;
        this.d = r3;
        this.g.clear();
        f();
        return;
    L15:
        return;
    L7:
        r2 = null;
        goto L8
    }

    public final void p() {
        if ((!this.g.isEmpty()) == false) goto L8;
        Iterator<com.yy.hiyo.channel.component.act.rightbanner.ui.d> r0 = this.g.iterator();
    L6:
        if (r0.hasNext() == false) goto L10;
        r0.next().lc();
        goto L6
    L10:
        return;
    }
}
