package com.duowan.hago.virtualscene.list.module;

import android.content.Context;
import android.util.AttributeSet;
import com.duowan.hago.virtualscene.list.module.view.VirtualSceneListView;
import com.duowan.hago.virtualscenelist.base.bean.VirtualSceneListItemInfo;
import com.duowan.hago.virtualscenelist.base.data.VirtualSceneListData;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.framework.core.m;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.theme3d.GetThemesRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class d implements com.duowan.hago.virtualscenelist.base.d {

    public static final class a implements com.yy.appbase.callback.b<GetThemesRes> {
        final /* synthetic */ com.duowan.hago.virtualscenelist.base.b a;
        final /* synthetic */ d b;
        final /* synthetic */ String c;

        a(com.duowan.hago.virtualscenelist.base.b r1, d r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetThemesRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            com.duowan.hago.virtualscenelist.base.b r4 = this.a;
            if (r4 == null) goto L6;
            r4.a(this.b.ue(this.c));
            return;
        }

        public void a(@Nullable GetThemesRes r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            com.duowan.hago.virtualscenelist.base.b r4 = this.a;
            if (r4 == null) goto L6;
            r4.a(this.b.ue(this.c));
            return;
        }
    }

    public d(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
    }

    @Override // com.duowan.hago.virtualscenelist.base.d
    public void Se(@NotNull String r8, @Nullable com.duowan.hago.virtualscenelist.base.b r9) {
        Intrinsics.checkNotNullParameter(r8, "sceneId");
        if ((!((com.duowan.hago.virtualscenelist.base.c) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.c.class)).a().getListInfo().isEmpty()) == false) goto L6;
        if (r9 == null) goto L8;
        r9.a(ue(r8));
        return;
    L8:
        return;
    L6:
        com.duowan.hago.virtualscenelist.base.c.a.a((com.duowan.hago.virtualscenelist.base.c) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.c.class), new a(r9, this, r8), r8, false, 4, null);
    }

    @Override // com.duowan.hago.virtualscenelist.base.d
    @NotNull
    public com.duowan.hago.virtualscenelist.base.data.a WK(@NotNull Context r17, @NotNull com.duowan.hago.virtualscenelist.base.bean.a r18) {
        Intrinsics.checkNotNullParameter(r17, "context");
        Intrinsics.checkNotNullParameter(r18, "createParam");
        com.duowan.hago.virtualscenelist.base.c.a.a((com.duowan.hago.virtualscenelist.base.c) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.c.class), null, r18.c(), r18.d(), 1, null);
        AttributeSet r4 = null;
        VirtualSceneListView r1 = new VirtualSceneListView(r17, r4, ((com.duowan.hago.virtualscenelist.base.c) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.c.class)).a(), r18.g(), 2, null);
        r1.setMCallback(r18.a());
        r1.setBSwitchCheck(r18.h());
        r1.setChannelId(r18.b());
        r1.setMFromSource(r18.e());
        r1.z3(r18.f());
        return r1;
    }

    @Override // com.duowan.hago.virtualscenelist.base.d
    public void oa(@Nullable String r8, boolean r9) {
        com.duowan.hago.virtualscenelist.base.c.a.a((com.duowan.hago.virtualscenelist.base.c) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.c.class), null, r8, r9, 1, null);
    }

    @Override // com.duowan.hago.virtualscenelist.base.d
    @NotNull
    public VirtualSceneListData qu() {
        return ((com.duowan.hago.virtualscenelist.base.c) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.c.class)).a();
    }

    @Override // com.duowan.hago.virtualscenelist.base.d
    public void r4(@NotNull com.duowan.hago.virtualscenelist.base.bean.b r2) {
        Intrinsics.checkNotNullParameter(r2, "options");
        ScenePurchaseUtils.a.d(r2);
    }

    @Override // com.duowan.hago.virtualscenelist.base.d
    @Nullable
    public VirtualSceneListItemInfo ue(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "gid");
        Iterator<T> r0 = ((com.duowan.hago.virtualscenelist.base.c) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.c.class)).a().getListInfo().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Object r1 = r0.next();
        if (Intrinsics.c(((VirtualSceneListItemInfo) r1).getThemeInfo().getTheme_id(), r4) == false) goto L4;
    L10:
        return (VirtualSceneListItemInfo) r1;
    L8:
        r1 = null;
        goto L10
    }
}
