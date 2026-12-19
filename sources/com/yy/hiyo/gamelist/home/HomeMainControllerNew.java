package com.yy.hiyo.gamelist.home;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.VersionUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.partygame.PartyGameModuleData;
import com.yy.hiyo.gamelist.home.data.HomeMainModelCenter;
import com.yy.hiyo.gamelist.home.ui.HomeMainPageNew;
import com.yy.hiyo.mvp.base.x;
import com.yy.hiyo.newhome.v5.HomeNaviType;
import com.yy.hiyo.newhome.v5.IHomeTabModule;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import net.ihago.rec.srv.home.Item;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Keep
public class HomeMainControllerNew extends f {
    private static final String TAG = "FTHomePage.List HomeMainControllerNew";
    public static final /* synthetic */ int a = 0;
    private boolean hasHomeDataFreshByCache;
    private androidx.lifecycle.u<Boolean> mGameRecommendUpdateListener;
    private com.yy.hiyo.gamelist.base.listener.a mHomeDataChangedListener;
    private final IHomeTabModule.TabStatus tabStatus;

    public static class a {
        static Set<InterfaceC1875a> a;

        /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.HomeMainControllerNew$a$a, reason: collision with other inner class name */
        public interface InterfaceC1875a {
            void a(com.yy.hiyo.gamelist.base.bean.d r1);
        }

        static {
            a = new androidx.collection.b(4);
        }

        public static void a(InterfaceC1875a r1) {
            a.add(r1);
        }

        public static void b() {
            a.clear();
        }

        public static void c(com.yy.hiyo.gamelist.base.bean.d r2) {
            Iterator<InterfaceC1875a> r0 = a.iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            r0.next().a(r2);
            goto L4
        }
    }

    public HomeMainControllerNew(com.yy.framework.core.m r3) {
        super(r3);
        this.tabStatus = new IHomeTabModule.TabStatus(HomeNaviType.GAME, new IHomeTabModule.RedDotData());
        a.b();
    }

    public static /* synthetic */ void AO(HomeMainControllerNew r0, Boolean r1) {
        r0.lambda$initDataListener$2(r1);
    }

    private void initDataListener() {
        if (this.mHomeDataChangedListener != null) goto L6;
        com.yy.hiyo.gamelist.base.listener.a<? super com.yy.hiyo.gamelist.base.bean.d> r0 = new k(this);
        this.mHomeDataChangedListener = r0;
        HomeMainModelCenter.INSTANCE.addHomeDataListener(r0, true);
    L6:
        if (this.mGameRecommendUpdateListener != null) goto L9;
        this.mGameRecommendUpdateListener = new l(this);
    L9:
        if (getMainContainer() == null) goto L12;
        HomeMainModelCenter r1 = HomeMainModelCenter.INSTANCE;
        r1.getGameRecommendUpdateLiveData().o(this.mGameRecommendUpdateListener);
        r1.getGameRecommendUpdateLiveData().j(x.a(getMainContainer().getContainer()), this.mGameRecommendUpdateListener);
        return;
    }

    private /* synthetic */ void lambda$initDataListener$0(List r1, boolean r2) {
        onHomeDataChanged(r1, r2);
    }

    private /* synthetic */ void lambda$initDataListener$1(final List r2, final boolean r3) {
        if (com.yy.base.utils.r.f(r2) == true) goto L15;
        if (r3 == true) goto L10;
        if (this.hasHomeDataFreshByCache == false) goto L10;
        com.yy.base.taskexecutor.u.U(new m(this, r2, r3));
        return;
    L10:
        if (this.hasHomeDataFreshByCache == true) goto L13;
        if (r3 == false) goto L13;
        this.hasHomeDataFreshByCache = true;
    L13:
        onHomeDataChanged(r2, r3);
        return;
    }

    private /* synthetic */ void lambda$initDataListener$2(Boolean r2) {
        if (r2.booleanValue() == false) goto L8;
        String r3 = x0.k(R.string.home_recommend_games_update_tips);
        if (getMainContainer() == null) goto L9;
        getMainContainer().R4(r3);
        return;
    L9:
        return;
    }

    private void quickJoin(String r5, long r6) {
        GameInfo r7 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r5);
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.g.n;
        r0.getData().putInt("activity_type", 2);
        r0.obj = r7;
        EntryInfo r8 = new EntryInfo(FirstEntType.GAME_TAB, String.valueOf(r6), null);
        r0.getData().putParcelable("entry_info", r8);
        v.r().v(r0);
    }

    public static /* synthetic */ void yO(HomeMainControllerNew r0, List r1, boolean r2) {
        r0.lambda$initDataListener$0(r1, r2);
    }

    public static /* synthetic */ void zO(HomeMainControllerNew r0, List r1, boolean r2) {
        r0.lambda$initDataListener$1(r1, r2);
    }

    @Override // com.yy.hiyo.gamelist.home.f
    protected boolean checkMinSupportVersion(com.yy.hiyo.gamelist.base.bean.d r4) {
        if ((r4 instanceof AGameItemData) == false) goto L13;
        AGameItemData r5 = (AGameItemData) r4;
        if (r5.getGid().isEmpty() == true) goto L13;
        GameInfo r0 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r5.getGid());
        if (r0 == null) goto L13;
        if (VersionUtils.i() >= r0.getMinSupportAppVersion()) goto L13;
        showUpdateDialog(getActivity(), r5.title);
        return false;
    L13:
        return true;
    }

    @Override // com.yy.hiyo.gamelist.home.f
    @NotNull
    protected u createPage() {
        return new HomeMainPageNew(this.mContext, this);
    }

    @Override // com.yy.hiyo.gamelist.home.f
    protected s createPageContainer() {
        HomeMainPagerContainer r0 = new HomeMainPagerContainer(this.mContext);
        r0.setMainPage(createPage());
        return r0;
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    @NonNull
    public String currentSubTabId() {
        return "";
    }

    @Override // com.yy.hiyo.gamelist.home.listener.c
    @Nullable
    public Pair<List<? extends com.yy.hiyo.gamelist.base.bean.d>, Boolean> getHomeDataLocal() {
        return HomeMainModelCenter.INSTANCE.getHomeDataLocal();
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    @NonNull
    public IHomeTabModule.TabStatus getTabStatus() {
        return this.tabStatus;
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    @NonNull
    public View getView(@NonNull Context r1) {
        return null;
    }

    @Override // com.yy.hiyo.gamelist.home.f
    protected void initClickRouteList() {
        super.initClickRouteList();
        addClickRoute(new com.yy.hiyo.gamelist.home.route.d().e(this));
        addClickRoute(new com.yy.hiyo.gamelist.home.route.e().e(this));
        addClickRoute(new com.yy.hiyo.gamelist.home.route.m().e(this));
        addClickRoute(new com.yy.hiyo.gamelist.home.route.b().e(this));
        addClickRoute(new com.yy.hiyo.gamelist.home.route.f().e(this));
        addClickRoute(new com.yy.hiyo.gamelist.home.route.g().e(this));
        addClickRoute(new com.yy.hiyo.gamelist.home.route.h().e(this));
        addClickRoute(new com.yy.hiyo.gamelist.home.route.j().e(this));
        addClickRoute(new com.yy.hiyo.gamelist.home.route.k().e(this));
        addClickRoute(new com.yy.hiyo.gamelist.home.route.l().e(this));
        addClickRoute(new com.yy.hiyo.gamelist.home.route.i().e(this));
        addClickRoute(new com.yy.hiyo.gamelist.home.route.c().e(this));
    }

    public void markTabInvisible(@Nullable View r1) {
    }

    public void markTabVisible(@Nullable View r1) {
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    public boolean onBackPress() {
        return false;
    }

    @Override // com.yy.hiyo.gamelist.home.f
    public void onCardClick(com.yy.hiyo.gamelist.base.bean.d r2) {
        super.onCardClick(r2);
        com.yy.hiyo.gamelist.home.statistics.h.f.x(r2);
    }

    @Override // com.yy.hiyo.gamelist.home.f
    protected void onInitPage() {
        com.yy.base.logger.m.l(TAG, "onInitPage", new Object[0]);
    }

    @Override // com.yy.hiyo.gamelist.home.f
    protected void onProcessHotOpen() {
        requestData();
        if (getMainContainer() != null) goto L5;
        return;
    L5:
        if (getMainContainer().getMainPage() == null) goto L9;
        getMainContainer().getMainPage().a(0);
        return;
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    public void onTabClick(boolean r1) {
    }

    @Override // com.yy.hiyo.gamelist.home.f, com.yy.hiyo.newhome.v5.IHomeTabModule
    public void onTabHide(boolean r1) {
        super.onTabHide(r1);
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    public void onTrimMemory() {
    }

    @Override // com.yy.hiyo.gamelist.home.f
    protected void onViewCreated() {
        super.onViewCreated();
        a.a(new n(this));
        initDataListener();
    }

    @Override // com.yy.hiyo.gamelist.home.f
    public void performClick(String r5) {
        com.yy.base.logger.m.l(TAG, "performClick id %s", new Object[]{r5});
        if (getMainContainer() != null) goto L5;
        return;
    L5:
        if (getMainContainer().getMainPage() == null) goto L31;
        Iterator<? super com.yy.hiyo.gamelist.base.bean.d> r0 = getMainContainer().getMainPage().getHomeListData().iterator();
    L9:
        if (r0.hasNext() == false) goto L32;
        com.yy.hiyo.gamelist.base.bean.d r1 = r0.next();
        if ((r1 instanceof AModuleData) == false) goto L9;
        AModuleData r2 = (AModuleData) r1;
        if (com.yy.base.utils.r.f(r2.itemList) == true) goto L9;
        Iterator<AItemData> r3 = r2.itemList.iterator();
    L16:
        if (r3.hasNext() == false) goto L9;
        AItemData r4 = r3.next();
        if (p1.k(r4.itemId, r5) == false) goto L16;
        a.c(r4);
        return;
    L32:
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.f
    public void release() {
        super.release();
        com.yy.base.logger.m.l(TAG, "release", new Object[0]);
        com.yy.hiyo.gamelist.base.listener.a r0 = this.mHomeDataChangedListener;
        if (r0 == null) goto L6;
        HomeMainModelCenter.INSTANCE.removeHomeDataListener(r0);
        this.mHomeDataChangedListener = null;
    L6:
        if (this.mGameRecommendUpdateListener == null) goto L9;
        HomeMainModelCenter.INSTANCE.getGameRecommendUpdateLiveData().o(this.mGameRecommendUpdateListener);
        this.mGameRecommendUpdateListener = null;
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.f, com.yy.hiyo.gamelist.home.listener.c
    public void requestData() {
        com.yy.base.logger.m.l(TAG, "requestData", new Object[0]);
        HomeMainModelCenter.INSTANCE.requestHomeData();
    }

    @Override // com.yy.hiyo.gamelist.home.listener.c
    public void scrollByType(String r7, String r8) {
        com.yy.base.logger.m.l(TAG, "scrollByType tabType:%d scrollByType:%d", new Object[]{r7, r8});
        if (TextUtils.isEmpty(r7) == false) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r8) == false) goto L8;
        return;
    L8:
        if (getMainContainer() != null) goto L10;
        return;
    L10:
        if (getMainContainer().getMainPage() == null) goto L37;
        List<? super com.yy.hiyo.gamelist.base.bean.d> r0 = getMainContainer().getMainPage().getHomeListData();
        int r1 = -1;
        List r9 = Arrays.asList(r8.split(","));
        List r10 = Arrays.asList(r7.split(","));
        Iterator<? super com.yy.hiyo.gamelist.base.bean.d> r2 = r0.iterator();
    L14:
        if (r2.hasNext() == false) goto L22;
        com.yy.hiyo.gamelist.base.bean.d r3 = r2.next();
        if ((r3 instanceof AModuleData) == false) goto L14;
        AModuleData r4 = (AModuleData) r3;
        if (r10.contains(String.valueOf(r4.typeEnum.getValue())) == false) goto L14;
        if (r9.contains(String.valueOf(r4.tabContentType)) == false) goto L14;
        r1 = r0.indexOf(r3);
    L22:
        if (r1 < 0) goto L35;
        getMainContainer().getMainPage().a(r1);
        return;
    L35:
        return;
    }

    public void scrollToPartyGame(long r9, String r11) {
        com.yy.base.logger.m.l(TAG, "scrollToTargetModule moduleId:%d gid:%s", new Object[]{Long.valueOf(r9), r11});
        if (r9 > 0) goto L6;
        return;
    L6:
        if (getMainContainer() != null) goto L8;
        return;
    L8:
        if (getMainContainer().getMainPage() == null) goto L36;
        List<? super com.yy.hiyo.gamelist.base.bean.d> r0 = getMainContainer().getMainPage().getHomeListData();
        int r1 = -1;
        Iterator<? super com.yy.hiyo.gamelist.base.bean.d> r2 = r0.iterator();
    L12:
        if (r2.hasNext() == false) goto L20;
        com.yy.hiyo.gamelist.base.bean.d r3 = r2.next();
        if ((r3 instanceof AModuleData) == false) goto L12;
        AModuleData r4 = (AModuleData) r3;
        if (r4.tabId != r9) goto L12;
        r1 = r0.indexOf(r3);
        if ((r4 instanceof PartyGameModuleData) == false) goto L12;
        ((PartyGameModuleData) r4).setGid(r11);
        goto L12
    L20:
        if (r1 >= 0) goto L22;
    L23:
        quickJoin(r11, r9);
        return;
    L22:
        if (getMainContainer().getMainPage().a(r1) == false) goto L23;
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v5, types: [net.ihago.rec.srv.home.Item] */
    @Override // com.yy.hiyo.gamelist.home.f
    public boolean scrollToTargetGame(String r11) {
        com.yy.base.logger.m.l(TAG, "scrollToTargetPosition gid %s", new Object[]{r11});
        if (com.yy.base.utils.r.e(r11) == false) goto L6;
        return false;
    L6:
        if (getMainContainer() != null) goto L8;
    L37:
        return false;
    L8:
        if (getMainContainer().getMainPage() == null) goto L37;
        List<? super com.yy.hiyo.gamelist.base.bean.d> r1 = getMainContainer().getMainPage().getHomeListData();
        Iterator<? super com.yy.hiyo.gamelist.base.bean.d> r3 = r1.iterator();
    L11:
        int r5 = -1;
        if (r3.hasNext() == false) goto L33;
        com.yy.hiyo.gamelist.base.bean.d r4 = r3.next();
        if ((r4 instanceof AModuleData) == false) goto L11;
        AModuleData r6 = (AModuleData) r4;
        if (com.yy.base.utils.r.f(r6.itemList) == false) goto L17;
        if (com.yy.base.utils.r.f(r6.serverItemList) == true) goto L11;
        Iterator<Item> r7 = r6.serverItemList.iterator();
    L29:
        if (r7.hasNext() == false) goto L11;
        Item r8 = r7.next();
        if (p1.m(r11, r8.ItemID) == false) goto L29;
    L32:
        int r12 = r1.indexOf(r4);
        int r9 = r6.itemList.indexOf(r8);
        r5 = r12;
        int r13 = r9;
    L34:
        if (r5 < 0) goto L37;
        getMainContainer().getMainPage().O0(r5, r13);
        return true;
    L17:
        Iterator<AItemData> r10 = r6.itemList.iterator();
    L19:
        if (r10.hasNext() == false) goto L11;
        r8 = r10.next();
        if ((r8 instanceof AItemData) == false) goto L19;
        if (p1.m(r11, ((AItemData) r8).itemId) == false) goto L19;
    L33:
        r13 = -1;
        goto L34
    }

    @Override // com.yy.hiyo.gamelist.home.listener.c
    public void scrollToTargetModule(long r8) {
        com.yy.base.logger.m.l(TAG, "scrollToTargetModule moduleId:%d", new Object[]{Long.valueOf(r8)});
        if (r8 > 0) goto L6;
        return;
    L6:
        if (getMainContainer() != null) goto L8;
        return;
    L8:
        if (getMainContainer().getMainPage() == null) goto L30;
        List<? super com.yy.hiyo.gamelist.base.bean.d> r0 = getMainContainer().getMainPage().getHomeListData();
        int r1 = -1;
        Iterator<? super com.yy.hiyo.gamelist.base.bean.d> r2 = r0.iterator();
    L12:
        if (r2.hasNext() == false) goto L18;
        com.yy.hiyo.gamelist.base.bean.d r3 = r2.next();
        if ((r3 instanceof AModuleData) == false) goto L12;
        if (((AModuleData) r3).tabId != r8) goto L12;
        r1 = r0.indexOf(r3);
        goto L12
    L18:
        if (r1 < 0) goto L29;
        getMainContainer().getMainPage().a(r1);
        return;
    L29:
        return;
    }
}
