package com.yy.hiyo.bbs.me;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.jb;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class p extends YYRelativeLayout {

    @NotNull
    public static final a c = null;
    private final int a;

    @NotNull
    private final YYLinearLayout b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements ViewPager.OnPageChangeListener {
        final /* synthetic */ MeEntranceView a;

        b(MeEntranceView r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r2) {
            this.a.pc(r2);
        }
    }

    static {
        c = new a(null);
    }

    public p(@NotNull Context r9, int r10) {
        Intrinsics.checkNotNullParameter(r9, "context");
        super(r9);
        this.a = r10;
        View.inflate(r9, R.layout.page_me_square, this);
        findViewById(R.id.pms_back).setOnClickListener(new o());
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.SHOW_SQUARE_NEARBY_CONFIG);
        if ((r0 instanceof jb) == false) goto L5;
        jb r1 = (jb) r0;
    L7:
        if (r1 != null) goto L9;
        com.yy.base.logger.m.d("MeSquarePage", "configData is null", new Object[0]);
    L9:
        boolean r3 = true;
        if (r1 != null) goto L12;
    L14:
        boolean r2 = false;
    L15:
        UserInfoKS r4 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r4, "getService(IUserInfoServ…nfo(AccountUtil.getUid())");
        int r5 = com.yy.base.utils.m.e(r4.birthday);
        if (Intrinsics.c("US", r4.country) == false) goto L18;
    L23:
        boolean r6 = true;
    L24:
        if (r6 == true) goto L26;
    L27:
        if (r6 == false) goto L29;
    L31:
        r3 = false;
    L32:
        com.yy.base.logger.m.l("MeSquarePage", "showNearBy: " + r2 + ", isAgeLegal: " + r3, new Object[0]);
        View r7 = findViewById(R.id.pms_container);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.pms_container)");
        YYLinearLayout r8 = (YYLinearLayout) r7;
        this.b = r8;
        MeEntranceView r11 = (MeEntranceView) findViewById(R.id.pms_publish);
        if (r2 == false) goto L36;
        if (r3 == false) goto L36;
        NewMeSquareTabView r12 = new NewMeSquareTabView(r9);
        r12.getMViewPager().addOnPageChangeListener(new b(r11));
        r8.addView(r12, new RelativeLayout.LayoutParams(-1, -1));
        r12.getMViewPager().setCurrentItem(r10);
        return;
    L36:
        r8.addView(new MeSquareTabViewV3(r9), new RelativeLayout.LayoutParams(-1, -1));
        return;
    L29:
        if (r5 < 16) goto L31;
    L26:
        if (r5 >= 18) goto L32;
    L18:
        if (Intrinsics.c("BR", r4.country) == true) goto L23;
        if (Intrinsics.c("ES", r4.country) == true) goto L23;
        r6 = false;
        goto L24
    L12:
        if (r1.a() != true) goto L14;
        r2 = true;
        goto L15
    L5:
        r1 = null;
        goto L7
    }

    public static /* synthetic */ void S(View r0) {
        T(r0);
    }

    private static final void T(View r1) {
        com.yy.framework.core.v.r().a(com.yy.framework.core.d.CLOSE_ME_SQUARE_PAGE);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void onHide() {
        View r0 = this.b.getChildAt(1);
        if ((r0 instanceof NewMeSquareTabView) == false) goto L6;
        ((NewMeSquareTabView) r0).onPageHide();
    L6:
        if ((r0 instanceof MeSquareTabViewV3) == false) goto L9;
        ((MeSquareTabViewV3) r0).onPageHide();
        return;
    }

    public final void onShow() {
        View r0 = this.b.getChildAt(1);
        if ((r0 instanceof NewMeSquareTabView) == false) goto L6;
        ((NewMeSquareTabView) r0).onPageShow();
    L6:
        if ((r0 instanceof MeSquareTabViewV3) == false) goto L9;
        ((MeSquareTabViewV3) r0).onPageShow();
        return;
    }
}
