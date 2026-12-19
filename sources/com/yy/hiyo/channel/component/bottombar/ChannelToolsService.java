package com.yy.hiyo.channel.component.bottombar;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.unifyconfig.config.f2;
import com.yy.appbase.unifyconfig.config.za;
import com.yy.hiyo.channel.base.bean.ChannelToolsBean;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.r1;
import com.yy.hiyo.channel.component.bottombar.toolsItem.items.AudioPkEvent;
import com.yy.hiyo.channel.component.bottombar.toolsItem.items.ChannelActivityEvent;
import com.yy.hiyo.channel.component.bottombar.toolsItem.items.KtvEvent;
import com.yy.hiyo.channel.component.bottombar.toolsItem.items.ThemeRoomEvent;
import com.yy.hiyo.channel.component.bottombar.toolsItem.items.a1;
import com.yy.hiyo.channel.component.bottombar.toolsItem.items.b1;
import com.yy.hiyo.channel.component.bottombar.toolsItem.items.x0;
import com.yy.hiyo.channel.component.bottombar.toolsItem.items.z0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChannelToolsService implements com.yy.hiyo.channel.base.service.t {

    @NotNull
    public static final a d = null;

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final Map<ToolsID, r1> b;

    @NotNull
    private final w0 c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> {
        final /* synthetic */ ChannelToolsService a;
        final /* synthetic */ ArrayList<ToolsID> b;

        b(ChannelToolsService r1, ArrayList<ToolsID> r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@NotNull com.yy.hiyo.channel.base.bean.e r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
            this.a.b(r3, this.b);
        }

        @Override // com.yy.appbase.push.pushhiido.a
        public /* bridge */ /* synthetic */ void onSuccess(com.yy.hiyo.channel.base.bean.e r1) {
            a(r1);
        }
    }

    public static final class c implements com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> {
        final /* synthetic */ int a;
        final /* synthetic */ int b;

        c(int r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@NotNull com.yy.hiyo.channel.base.bean.e r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
            if (r3.f().getId() == this.a) goto L5;
            return;
        L5:
            if (r3.n() != this.b) goto L9;
            r3.a().f(r3);
            return;
        }

        @Override // com.yy.appbase.push.pushhiido.a
        public /* bridge */ /* synthetic */ void onSuccess(com.yy.hiyo.channel.base.bean.e r1) {
            a(r1);
        }
    }

    static {
        d = new a(null);
    }

    public ChannelToolsService() {
        this.a = kotlin.k.b(ChannelToolsService$channelToolsBean$2.INSTANCE);
        this.b = new LinkedHashMap();
        this.c = new w0();
    }

    private final ChannelToolsBean c() {
        return (ChannelToolsBean) this.a.getValue();
    }

    private final int e(ArrayList<ToolsID> r4, ToolsID r5) {
        int r6 = r4.indexOf(r5);
        int r0 = r6;
    L4:
        if ((-1) >= r0) goto L11;
        if (r0 == r6) goto L10;
        ToolsID r1 = r4.get(r0);
        Intrinsics.checkNotNullExpressionValue(r1, "list[i]");
        int r2 = h(r1);
        if (r2 < 0) goto L10;
        return r2;
    L10:
        r0 = r0 - 1;
        goto L4
    L11:
        return -1;
    }

    private final r1 f(ToolsID r2) {
        if (this.b.containsKey(r2) == false) goto L5;
        r1 r3 = this.b.get(r2);
    L7:
        return r3;
    L5:
        r3 = this.b.get(ToolsID.NONE);
        goto L7
    }

    private final int h(ToolsID r4) {
        com.yy.base.event.kvo.list.a<com.yy.hiyo.channel.base.bean.e> r0 = c().getList();
        ListIterator<com.yy.hiyo.channel.base.bean.e> r1 = r0.listIterator(r0.size());
    L4:
        if (r1.hasPrevious() == false) goto L11;
        com.yy.hiyo.channel.base.bean.e r2 = r1.previous();
        if (r2.f() != r4) goto L8;
        boolean r3 = true;
    L9:
        if (r3 == false) goto L4;
    L12:
        com.yy.hiyo.channel.base.bean.e r5 = r2;
        if (r5 != null) goto L15;
        return -1;
    L15:
        return c().getList().indexOf(r5);
    L8:
        r3 = false;
        goto L9
    L11:
        r2 = null;
        goto L12
    }

    private final void i() {
        if ((!this.b.isEmpty()) == false) goto L6;
        com.yy.base.logger.m.l("ChannelToolsService", "initEvent already has init", new Object[0]);
        return;
    L6:
        n(new r1[]{new com.yy.hiyo.channel.component.bottombar.toolsItem.items.d0(), new z0(), new com.yy.hiyo.channel.component.bottombar.toolsItem.items.b(), new com.yy.hiyo.channel.component.bottombar.toolsItem.items.k(), new com.yy.hiyo.channel.component.bottombar.toolsItem.items.h(), new com.yy.hiyo.channel.component.bottombar.toolsItem.items.j0(), new com.yy.hiyo.channel.component.bottombar.toolsItem.items.e0(), new b1(), new com.yy.hiyo.channel.component.bottombar.toolsItem.items.l(), new com.yy.hiyo.channel.component.bottombar.toolsItem.items.m(), new com.yy.hiyo.channel.component.bottombar.toolsItem.items.u0(), new com.yy.hiyo.channel.component.bottombar.toolsItem.items.t(), new com.yy.hiyo.channel.component.bottombar.toolsItem.items.z(), new com.yy.hiyo.channel.component.bottombar.toolsItem.items.f(), new com.yy.hiyo.channel.component.bottombar.toolsItem.items.p0(), new com.yy.hiyo.channel.component.bottombar.toolsItem.items.h0(), new com.yy.hiyo.channel.component.bottombar.toolsItem.items.n0(), new com.yy.hiyo.channel.component.bottombar.toolsItem.items.o(), new com.yy.hiyo.channel.component.bottombar.toolsItem.items.v0(), new com.yy.hiyo.channel.component.bottombar.toolsItem.items.r0(), new com.yy.hiyo.channel.component.bottombar.toolsItem.items.t0(), new x0(), new KtvEvent(), new com.yy.hiyo.channel.component.bottombar.toolsItem.items.a0(), new AudioPkEvent(), new com.yy.hiyo.channel.component.bottombar.toolsItem.items.i(), new com.yy.hiyo.channel.component.bottombar.toolsItem.c(), new com.yy.hiyo.channel.component.bottombar.toolsItem.items.b0(), new com.yy.hiyo.channel.component.bottombar.toolsItem.items.c0(), new com.yy.hiyo.channel.component.bottombar.toolsItem.items.v(), new com.yy.hiyo.channel.component.bottombar.toolsItem.items.u(), new com.yy.hiyo.channel.component.bottombar.toolsItem.items.c(), new com.yy.hiyo.channel.component.bottombar.toolsItem.items.n(), new com.yy.hiyo.channel.component.bottombar.toolsItem.items.q(), new ChannelActivityEvent(), new com.yy.hiyo.channel.component.bottombar.toolsItem.items.p(), new com.yy.hiyo.channel.component.bottombar.toolsItem.items.m0(), new com.yy.hiyo.channel.component.bottombar.toolsItem.items.q0(), new com.yy.hiyo.channel.component.bottombar.toolsItem.items.r(), new ThemeRoomEvent(), new com.yy.hiyo.channel.component.bottombar.toolsItem.items.l0(), new com.yy.hiyo.channel.component.bottombar.toolsItem.items.s0(), new com.yy.hiyo.channel.component.bottombar.toolsItem.items.g0(), new com.yy.hiyo.channel.component.bottombar.toolsItem.items.o0(), new a1(), new com.yy.hiyo.channel.component.bottombar.toolsItem.items.s()});
    }

    private final void l(com.yy.hiyo.channel.base.service.e0 r4, com.yy.hiyo.mvp.base.h r5) {
        c().getList().clear();
        ArrayList<ToolsID> r6 = p(r4);
        Iterator<T> r0 = r6.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        r1 r1 = f((ToolsID) r0.next());
        if (r1 == null) goto L4;
        r1.e(r5, new b(this, r6));
        goto L4
    }

    private final void n(r1... r7) {
        int r0 = r7.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L9;
        r1 r3 = r7[r2];
        ToolsID r4 = r3.c();
        if (this.b.containsKey(r4) == false) goto L7;
        com.yy.base.logger.m.l("ChannelToolsService", "registerTool error, " + r4, new Object[0]);
    L8:
        r2 = r2 + 1;
        goto L3
    L7:
        this.b.put(r4, r3);
        goto L8
    }

    private final ArrayList<ToolsID> p(com.yy.hiyo.channel.base.service.e0 r10) {
        w0 r0 = this.c;
        ChannelPluginData r1 = r10.R2().yf();
        Intrinsics.checkNotNullExpressionValue(r1, "channel.pluginService.curPluginData");
        ArrayList<ToolsID> r11 = r0.a(r1, r10);
        List<za> r2 = f2.d.b();
        if (r2 == null) goto L23;
        Iterator<T> r3 = r2.iterator();
    L6:
        if (r3.hasNext() == false) goto L23;
        za r4 = (za) r3.next();
        Iterator<ToolsID> r5 = r11.iterator();
        int r6 = 0;
    L9:
        if (r5.hasNext() == false) goto L17;
        ToolsID r7 = r5.next();
        if (r4.a() != r7.getId()) goto L13;
        boolean r8 = true;
    L14:
        if (r8 == true) goto L18;
        r6 = r6 + 1;
    L18:
        if (r6 == (-1)) goto L6;
        int r9 = r4.b();
        if (r9 <= (r11.size() - 1)) goto L22;
        r9 = r11.size() - 1;
    L22:
        ToolsID r12 = r11.remove(r6);
        Intrinsics.checkNotNullExpressionValue(r12, "list.removeAt(index)");
        r11.add(r9, r12);
        goto L6
    L13:
        r8 = false;
        goto L14
    L17:
        r6 = -1;
    L23:
        return r11;
    }

    @Override // com.yy.hiyo.channel.base.service.t
    @NotNull
    public ChannelToolsBean K4(@NotNull com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        i();
        c().getList().clear();
        if ((r3 instanceof com.yy.hiyo.channel.cbase.context.c) == false) goto L6;
        com.yy.hiyo.channel.base.service.e0 r0 = ((com.yy.hiyo.channel.cbase.context.c) r3).getChannel();
        Intrinsics.checkNotNullExpressionValue(r0, "mvpContext.channel");
        l(r0, r3);
    L6:
        return c();
    }

    public final void b(@NotNull com.yy.hiyo.channel.base.bean.e r5, @NotNull ArrayList<ToolsID> r6) {
        Intrinsics.checkNotNullParameter(r5, "itemBean");
        Intrinsics.checkNotNullParameter(r6, "list");
        if (r6.contains(r5.f()) == true) goto L6;
        com.yy.base.logger.m.l("ChannelToolsService", "addItemView please register to  sequenceList " + r5.o(), new Object[0]);
        return;
    L6:
        int r0 = d(r5.f(), r5.n());
        if (r0 >= 0) goto L9;
        c().getList().add(e(r6, r5.f()) + 1, r5);
        return;
    L9:
        c().getList().set(r0, r5);
        com.yy.base.logger.m.l("ChannelToolsService", "addItemView already has id " + r5.o(), new Object[0]);
    }

    public int d(@NotNull ToolsID r6, int r7) {
        Intrinsics.checkNotNullParameter(r6, "id");
        Iterator<com.yy.hiyo.channel.base.bean.e> r0 = c().getList().iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L14;
        com.yy.hiyo.channel.base.bean.e r2 = r0.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L8;
        kotlin.collections.r.v();
    L8:
        com.yy.hiyo.channel.base.bean.e r4 = r2;
        if (r4.f() != r6) goto L13;
        if (r4.n() != r7) goto L13;
        return r1;
    L13:
        r1 = r3;
        goto L4
    L14:
        return -1;
    }

    @Override // com.yy.hiyo.channel.base.service.t
    @Nullable
    public com.yy.hiyo.channel.base.bean.e ep(int r5, int r6) {
        Iterator<com.yy.hiyo.channel.base.bean.e> r0 = c().getList().iterator();
    L4:
        if (r0.hasNext() == false) goto L13;
        com.yy.hiyo.channel.base.bean.e r1 = r0.next();
        com.yy.hiyo.channel.base.bean.e r2 = r1;
        if (r2.f().getId() == r5) goto L8;
    L10:
        boolean r3 = false;
    L11:
        if (r3 == false) goto L4;
    L15:
        return r1;
    L8:
        if (r2.l() != r6) goto L10;
        r3 = true;
        goto L11
    L13:
        r1 = null;
        goto L15
    }

    @Override // com.yy.hiyo.channel.base.service.t
    public void nG(int r5, int r6, @NotNull com.yy.hiyo.mvp.base.h r7) {
        Intrinsics.checkNotNullParameter(r7, "mvpContext");
        com.yy.hiyo.channel.base.bean.e r0 = ep(r5, r6);
        if (r0 != null) goto L25;
        i();
        if ((r7 instanceof com.yy.hiyo.channel.cbase.context.c) == false) goto L32;
        com.yy.hiyo.channel.base.service.e0 r1 = ((com.yy.hiyo.channel.cbase.context.c) r7).getChannel();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.channel");
        Iterator<T> r2 = p(r1).iterator();
    L8:
        if (r2.hasNext() == false) goto L15;
        Object r3 = r2.next();
        if (r5 != ((ToolsID) r3).getId()) goto L12;
        boolean r4 = true;
    L13:
        if (r4 == false) goto L8;
    L16:
        ToolsID r8 = (ToolsID) r3;
        if (r8 != null) goto L20;
        com.yy.base.logger.m.l("ChannelToolsService", "toolsId == null id " + r5 + ", subId " + r6, new Object[0]);
        return;
    L20:
        r1 r9 = f(r8);
        if (r9 != null) goto L24;
        com.yy.base.logger.m.l("ChannelToolsService", "itemEvent == null id " + r5 + ", subId " + r6, new Object[0]);
        return;
    L24:
        r9.e(r7, new c(r5, r6));
        return;
    L12:
        r4 = false;
        goto L13
    L15:
        r3 = null;
        goto L16
    L32:
        return;
    L25:
        r0.a().f(r0);
    }

    @Override // com.yy.hiyo.channel.base.service.t
    public void onDestroy() {
        c().getList().clear();
        this.b.clear();
    }
}
