package com.yy.hiyo.user.interest.ui;

import android.content.Context;
import android.os.Message;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.user.interest.InterestLabelModuleData;
import com.yy.hiyo.user.interest.InterestLabelSP;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class GamePreferSettingController extends k implements GamePreferSettingWindow.a {

    @Nullable
    private GamePreferSettingWindow a;

    @NotNull
    private List<com.yy.hiyo.user.interest.b> b;

    @NotNull
    private List<com.yy.hiyo.user.interest.b> c;

    @NotNull
    private List<com.yy.hiyo.user.interest.b> d;

    @NotNull
    private final j f;

    @NotNull
    private final j g;

    public static final class a implements com.yy.hiyo.user.interest.callback.c {
        final /* synthetic */ GamePreferSettingController a;

        a(GamePreferSettingController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.user.interest.callback.c
        public void onError(int r1, @Nullable String r2) {
            GamePreferSettingWindow r3 = GamePreferSettingController.uO(this.a);
            if (r3 == null) goto L5;
            r3.hideLoading();
        L5:
            ToastUtils.l(GamePreferSettingController.tO(this.a), R.string.network_error);
        }

        @Override // com.yy.hiyo.user.interest.callback.c
        public void onSuccess() {
            this.a.closeWindow(false);
            GamePreferSettingController.vO(this.a).tf(null);
        }
    }

    public GamePreferSettingController(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.f = kotlin.k.b(GamePreferSettingController$mInterestLabelService$2.INSTANCE);
        this.g = kotlin.k.b(new GamePreferSettingController$mBinder$2(this));
        z.i().p(com.yy.framework.core.e.r, this);
    }

    public static final /* synthetic */ Context tO(GamePreferSettingController r0) {
        return r0.mContext;
    }

    public static final /* synthetic */ GamePreferSettingWindow uO(GamePreferSettingController r0) {
        return r0.a;
    }

    public static final /* synthetic */ com.yy.hiyo.user.interest.a vO(GamePreferSettingController r0) {
        return r0.xO();
    }

    private final com.yy.base.event.kvo.helper.a wO() {
        return (com.yy.base.event.kvo.helper.a) this.g.getValue();
    }

    private final com.yy.hiyo.user.interest.a xO() {
        return (com.yy.hiyo.user.interest.a) this.f.getValue();
    }

    private final void yO() {
        this.b.clear();
        this.c.clear();
        this.d.clear();
    }

    private final void zO() {
        ArrayList r0 = new ArrayList();
        this.c.clear();
        String r2 = x0.k(R.string.subtitle_game_prefer_setting_your_favorite);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.subti…er_setting_your_favorite)");
        r0.add(new com.yy.hiyo.user.interest.b("", "", r2));
        if (r.f(this.b) == true) goto L5;
        r0.addAll(this.b);
    L5:
        ArrayList r1 = new ArrayList();
        r1.addAll(this.d);
        Iterator r3 = r1.iterator();
    L7:
        if (r3.hasNext() == false) goto L15;
        com.yy.hiyo.user.interest.b r4 = (com.yy.hiyo.user.interest.b) r3.next();
        Iterator<T> r5 = this.b.iterator();
    L10:
        if (r5.hasNext() == false) goto L7;
        if (p1.k(((com.yy.hiyo.user.interest.b) r5.next()).b(), r4.b()) == false) goto L10;
        r3.remove();
        goto L7
    L15:
        if (r.f(r1) == true) goto L17;
        this.c.addAll(r1);
        String r6 = x0.k(R.string.subtitle_game_prefer_setting_choose);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.subti…me_prefer_setting_choose)");
        r0.add(new com.yy.hiyo.user.interest.b("", "", r6));
        r0.addAll(this.c);
    L17:
        GamePreferSettingWindow r7 = this.a;
        if (r7 == null) goto L27;
        r7.Tc(r0);
        return;
    }

    @Override // com.yy.hiyo.user.interest.ui.GamePreferSettingWindow.a
    @NotNull
    public List<com.yy.hiyo.user.interest.b> Wl() {
        return this.b;
    }

    @Override // com.yy.hiyo.user.interest.ui.GamePreferSettingWindow.a
    @NotNull
    public List<com.yy.hiyo.user.interest.b> Wq() {
        return this.c;
    }

    @Override // com.yy.hiyo.user.interest.ui.GamePreferSettingWindow.a
    public void closeWindow(boolean r3) {
        if (r3 == false) goto L5;
    L7:
        this.mWindowMgr.p(true, this.a);
        yO();
        return;
    L5:
        if (InterestLabelSP.a.a() == true) goto L7;
        com.yy.hiyo.newhome.v5.d.a.e((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class), null, 1, null);
        sendMessage(com.yy.framework.core.d.HOME_PAGE_SCROLL_TO_INTEREST_LABEL);
        goto L7
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r3) {
        if (r3 == null) goto L5;
        Integer r4 = Integer.valueOf(r3.what);
    L6:
        int r1 = com.yy.hiyo.user.base.e.f996J;
        if (r4 != null) goto L10;
        return;
    L10:
        if (r4.intValue() == r1) goto L12;
        return;
    L12:
        if (this.a != null) goto L14;
        xO().tf(null);
        xO().wC(null);
    L14:
        Context r0 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r0, "mContext");
        GamePreferSettingWindow r5 = new GamePreferSettingWindow(r0, this);
        this.a = r5;
        this.mWindowMgr.r(r5, true);
        return;
    L5:
        r4 = null;
        goto L6
    }

    @Override // com.yy.hiyo.user.interest.ui.GamePreferSettingWindow.a
    public void m0(@NotNull List<String> r4) {
        Intrinsics.checkNotNullParameter(r4, "labels");
        GamePreferSettingWindow r0 = this.a;
        if (r0 == null) goto L5;
        r0.showLoading();
    L5:
        xO().Od(r4, new a(this));
        StringBuffer r1 = new StringBuffer();
        Iterator<T> r5 = r4.iterator();
    L7:
        if (r5.hasNext() == false) goto L9;
        r1.append((String) r5.next());
        r1.append(",");
        goto L7
    L9:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023807").p("function_id", "settings_game_prefer_save_but_click").p("label_id", r1.toString()));
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@Nullable y r3) {
        boolean r0 = false;
        if (r3 != null) goto L5;
    L7:
        if (r0 == false) goto L10;
        yO();
        this.a = null;
        return;
    L10:
        return;
    L5:
        if (r3.a != com.yy.framework.core.e.r) goto L7;
        r0 = true;
        goto L7
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(@Nullable AbstractWindow r2) {
        super.onWindowAttach(r2);
        wO().d(xO().a());
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        wO().a();
        if (Intrinsics.c(this.a, r2) == false) goto L6;
        this.a = null;
        return;
    }

    @KvoMethodAnnotation(name = "allInterestLabels", sourceClass = InterestLabelModuleData.class)
    public final void updateAllInterestLabels(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        com.yy.base.event.kvo.list.a r3 = (com.yy.base.event.kvo.list.a) r2.o();
        if (r3 != null) goto L5;
        return;
    L5:
        if (r.f(r3) == true) goto L7;
        this.d.clear();
        this.d.addAll(r3);
    L7:
        zO();
    }

    @KvoMethodAnnotation(name = "userInterestLabels", sourceClass = InterestLabelModuleData.class)
    public final void updateUserInterestLabels(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        com.yy.base.event.kvo.list.a r3 = (com.yy.base.event.kvo.list.a) r2.o();
        if (r3 == null) goto L9;
        this.b.clear();
        if (r.f(r3) == true) goto L7;
        this.b.addAll(r3);
    L7:
        zO();
        return;
    }
}
