package com.yy.hiyo.channel.service.party3d;

import com.duowan.hago.virtualscenelist.base.bean.VirtualSceneListItemInfo;
import com.yy.appbase.data.ThemeHistoryDbBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.o;
import com.yy.hiyo.channel.base.service.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ChannelSceneHistoryService implements r {

    @NotNull
    public static final a b = null;

    @NotNull
    private final j a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public ChannelSceneHistoryService() {
        this.a = k.b(ChannelSceneHistoryService$mDbService$2.INSTANCE);
    }

    public static /* synthetic */ void b(com.yy.base.callback.a r0, ArrayList r1) {
        d(r0, r1);
    }

    public static /* synthetic */ void c(com.yy.appbase.data.j r0, List r1, ArrayList r2) {
        f(r0, r1, r2);
    }

    private static final void d(com.yy.base.callback.a r3, ArrayList r4) {
        if (r3 == null) goto L16;
        Intrinsics.checkNotNullExpressionValue(r4, "it");
        ArrayList r0 = new ArrayList();
        Iterator r5 = r4.iterator();
    L5:
        if (r5.hasNext() == false) goto L9;
        Object r1 = r5.next();
        if ((r1 instanceof ThemeHistoryDbBean) == false) goto L5;
        r0.add(r1);
        goto L5
    L9:
        r3.onResponse(r0);
        return;
    }

    private final o e() {
        Object r0 = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-mDbService>(...)");
        return (o) r0;
    }

    private static final void f(com.yy.appbase.data.j r3, List r4, ArrayList r5) {
        Intrinsics.checkNotNullParameter(r3, "$db");
        Intrinsics.checkNotNullParameter(r4, "$themeIds");
        Intrinsics.checkNotNullExpressionValue(r5, "beans");
        ArrayList r0 = new ArrayList();
        Iterator r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L8;
        Object r1 = r6.next();
        if ((r1 instanceof ThemeHistoryDbBean) == false) goto L4;
        r0.add(r1);
        goto L4
    L8:
        ArrayList r7 = new ArrayList();
        Iterator r2 = r0.iterator();
    L10:
        if (r2.hasNext() == false) goto L15;
        Object r8 = r2.next();
        if (r4.contains(((ThemeHistoryDbBean) r8).getThemeId()) == false) goto L10;
        r7.add(r8);
        goto L10
    L15:
        if ((!r7.isEmpty()) == false) goto L28;
        r3.A(r7);
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.r
    public void ng(@NotNull final List<String> r3) {
        Intrinsics.checkNotNullParameter(r3, "themeIds");
        final com.yy.appbase.data.j r0 = e().Pk(ThemeHistoryDbBean.class);
        if (r0 == null) goto L6;
        r0.F(new c(r0, r3));
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.r
    public void tu(@NotNull String r11) {
        Intrinsics.checkNotNullParameter(r11, "themeId");
        com.yy.appbase.data.j r0 = e().Pk(ThemeHistoryDbBean.class);
        if (r0 == null) goto L5;
        r0.U(new ThemeHistoryDbBean(0, r11, System.currentTimeMillis(), 1, null), true);
    L5:
        Iterator<T> r1 = ((com.duowan.hago.virtualscenelist.base.d) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.d.class)).qu().getListInfo().iterator();
    L7:
        if (r1.hasNext() == false) goto L11;
        Object r2 = r1.next();
        if (Intrinsics.c(((VirtualSceneListItemInfo) r2).getThemeInfo().getTheme_id(), r11) == false) goto L7;
    L12:
        VirtualSceneListItemInfo r3 = (VirtualSceneListItemInfo) r2;
        if (r3 == null) goto L20;
        r3.setLastUsedTime(System.currentTimeMillis());
        return;
    L20:
        return;
    L11:
        r2 = null;
        goto L12
    }

    @Override // com.yy.hiyo.channel.base.service.r
    public void u4(@Nullable final com.yy.base.callback.a<List<ThemeHistoryDbBean>> r3) {
        com.yy.appbase.data.j r0 = e().Pk(ThemeHistoryDbBean.class);
        if (r0 == null) goto L5;
        r0.F(new b(r3));
        return;
    L5:
        if (r3 == null) goto L9;
        r3.onResponse(kotlin.collections.r.m());
        return;
    }
}
