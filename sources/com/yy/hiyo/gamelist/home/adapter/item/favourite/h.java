package com.yy.hiyo.gamelist.home.adapter.item.favourite;

import android.content.Context;
import android.os.Message;
import com.yy.framework.core.l;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.gamelist.home.adapter.item.favorite.FavoriteDetailData;
import com.yy.hiyo.gamelist.home.adapter.item.favorite.FavoriteItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends l implements FavouriteDataCenter.b {

    @NotNull
    private static final a c = null;

    @Nullable
    private FavouriteGameListWindow a;

    @Nullable
    private FavouriteDataCenter b;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
    }

    public h(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    private final void i9() {
        if (this.a != null) goto L5;
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        this.a = new FavouriteGameListWindow(r1, this);
    L5:
        FavouriteDataCenter r0 = this.b;
        if (r0 == null) goto L8;
        r0.s(0);
    L8:
        this.mWindowMgr.r(this.a, true);
        uO();
    }

    private final void uO() {
        j r0 = j.a;
        FavouriteDataCenter r1 = this.b;
        if (r1 == null) goto L7;
        AModuleData r2 = r1.A();
        if (r2 == null) goto L7;
        String r3 = r2.moduleId;
    L8:
        r0.c(r3);
        return;
    L7:
        r3 = null;
        goto L8
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.favourite.FavouriteDataCenter.b
    public void ML(@NotNull List<FavoriteDetailData> r2, @NotNull List<? extends FavoriteItemData> r3) {
        Intrinsics.checkNotNullParameter(r2, "allList");
        Intrinsics.checkNotNullParameter(r3, "snapshotList");
        FavouriteGameListWindow r4 = this.a;
        if (r4 == null) goto L6;
        r4.Bc(r2);
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r4) {
        super.handleMessage(r4);
        boolean r0 = false;
        if (r4 != null) goto L5;
    L7:
        if (r0 == false) goto L15;
        Object r5 = r4.obj;
        if ((r5 instanceof FavouriteDataCenter) == false) goto L16;
        FavouriteDataCenter r6 = (FavouriteDataCenter) r5;
        this.b = r6;
        if (r6 == null) goto L13;
        r6.p(this);
    L13:
        i9();
        return;
    L16:
        return;
    L15:
        return;
    L5:
        if (r4.what != com.yy.appbase.a.m.d) goto L7;
        r0 = true;
        goto L7
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(@Nullable AbstractWindow r3) {
        super.onWindowAttach(r3);
        StringBuilder r0 = new StringBuilder();
        r0.append("onWindowAttach name: ");
        if (r3 == null) goto L5;
        String r4 = r3.getName();
    L6:
        r0.append(r4);
        com.yy.base.logger.m.b("FavouriteGameListController", r0.toString(), new Object[0]);
        return;
    L5:
        r4 = null;
        goto L6
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r4) {
        super.onWindowDetach(r4);
        StringBuilder r0 = new StringBuilder();
        r0.append("onWindowDetach name: ");
        if (r4 == null) goto L5;
        String r1 = r4.getName();
    L6:
        r0.append(r1);
        com.yy.base.logger.m.b("FavouriteGameListController", r0.toString(), new Object[0]);
        if (Intrinsics.c(this.a, r4) == false) goto L12;
        FavouriteDataCenter r5 = this.b;
        if (r5 == null) goto L13;
        r5.M(this);
        return;
    L13:
        return;
    L12:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final void tO() {
        j r0 = j.a;
        FavouriteDataCenter r1 = this.b;
        if (r1 == null) goto L7;
        AModuleData r2 = r1.A();
        if (r2 == null) goto L7;
        String r3 = r2.moduleId;
    L8:
        r0.a(r3);
        return;
    L7:
        r3 = null;
        goto L8
    }
}
