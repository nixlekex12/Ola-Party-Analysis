package com.yy.hiyo.gamelist.home.data;

import android.util.Pair;
import com.yy.base.utils.SystemUtils;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final enum HomeMainModelCenter extends Enum<HomeMainModelCenter> implements com.yy.hiyo.gamelist.base.b {
    private static final /* synthetic */ HomeMainModelCenter[] $VALUES = null;
    public static final HomeMainModelCenter INSTANCE = null;
    private com.yy.hiyo.gamelist.base.ab.a bottomChannel;
    private q mModelImpl;

    static {
        HomeMainModelCenter r0 = new HomeMainModelCenter("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new HomeMainModelCenter[]{r0};
    }

    private HomeMainModelCenter(String r3, int r4) {
        super(r3, r4);
        com.yy.base.logger.m.l("FTHomePage.Data HomeMainModelCenter", "uid %d, country %s, sIsAppStarted %b, sIsServicesInited %b", new Object[]{Long.valueOf(com.yy.appbase.account.b.n()), SystemUtils.e(), Boolean.valueOf(com.yy.base.env.l.O), Boolean.valueOf(com.yy.base.env.l.P)});
        init();
    }

    private void init() {
        this.mModelImpl = new q();
    }

    public static HomeMainModelCenter valueOf(String r1) {
        return (HomeMainModelCenter) Enum.valueOf(HomeMainModelCenter.class, r1);
    }

    public static HomeMainModelCenter[] values() {
        return (HomeMainModelCenter[]) $VALUES.clone();
    }

    public void addHomeDataListener(com.yy.hiyo.gamelist.base.listener.a<? super com.yy.hiyo.gamelist.base.bean.d> r2, boolean r3) {
        this.mModelImpl.y(r2, r3);
    }

    public androidx.lifecycle.t<Boolean> getGameRecommendUpdateLiveData() {
        return this.mModelImpl.L();
    }

    public Pair<List<? extends com.yy.hiyo.gamelist.base.bean.d>, Boolean> getHomeDataLocal() {
        return this.mModelImpl.M();
    }

    public void onHomeWindowHidden() {
        this.mModelImpl.j0();
    }

    public void onHomeWindowShown(boolean r2, boolean r3) {
        this.mModelImpl.k0(r2, r3);
    }

    public void onModuleDeleted(Object r2) {
        this.mModelImpl.l0(r2);
    }

    public void removeHomeDataListener(com.yy.hiyo.gamelist.base.listener.a r2) {
        this.mModelImpl.p0(r2);
    }

    public void requestHomeData() {
        this.mModelImpl.r0();
    }

    public void requestHomeDataWithDeepLink(@NotNull com.yy.hiyo.gamelist.base.bean.b r2) {
        this.mModelImpl.t0(r2);
    }

    @Override // com.yy.hiyo.gamelist.base.b
    public void setDeeplinkId(String r1) {
        com.yy.hiyo.gamelist.home.statistics.i.a(r1);
    }
}
