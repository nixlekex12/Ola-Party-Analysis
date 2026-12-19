package com.yy.hiyo.gamelist.home.adapter.item.favourite;

import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.data.parse.j0;
import com.yy.hiyo.gamelist.home.data.t;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import net.ihago.rec.srv.home.Tab;
import net.ihago.rec.srv.home.TabStatic;
import net.ihago.rec.srv.home.TabUIType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class FavoriteModuleParser extends com.yy.hiyo.gamelist.home.data.parse.a {

    @NotNull
    private final kotlin.j b;

    @NotNull
    private final kotlin.j c;

    public FavoriteModuleParser(@NotNull j0 r2) {
        Intrinsics.checkNotNullParameter(r2, "mainParser");
        super(r2);
        this.b = k.b(new FavoriteModuleParser$mFavouriteModuleData$2(this));
        this.c = k.b(FavoriteModuleParser$mFavouriteDataCenter$2.INSTANCE);
    }

    public static final /* synthetic */ FavouriteDataCenter e(FavoriteModuleParser r0) {
        return r0.f();
    }

    private final FavouriteDataCenter f() {
        return (FavouriteDataCenter) this.c.getValue();
    }

    private final FavoriteModuleData g() {
        return (FavoriteModuleData) this.b.getValue();
    }

    private final AModuleData h(TabStatic r3, Tab r4) {
        d().b(g(), r3, r4);
        return g();
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    @Nullable
    public AModuleData b(@NotNull Map<Long, t> r2, @NotNull TabStatic r3, @NotNull Tab r4) {
        Intrinsics.checkNotNullParameter(r2, "gameStaticMap");
        Intrinsics.checkNotNullParameter(r3, "tabStatic");
        Intrinsics.checkNotNullParameter(r4, "tab");
        return h(r3, r4);
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    public boolean c(@NotNull Tab r2, @NotNull TabStatic r3) {
        Intrinsics.checkNotNullParameter(r2, "tab");
        Intrinsics.checkNotNullParameter(r3, "tabStatic");
        if (((int) r3.UIType.longValue()) != TabUIType.TabUITypeUsualGame.getValue()) goto L5;
        return true;
    L5:
        return false;
    }
}
