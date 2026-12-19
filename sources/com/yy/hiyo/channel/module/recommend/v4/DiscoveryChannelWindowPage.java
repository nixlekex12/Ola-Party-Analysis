package com.yy.hiyo.channel.module.recommend.v4;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.hiyo.channel.base.bean.DiscoveryChannelParams;
import com.yy.hiyo.channel.module.recommend.channelhiido.RoomTrack;
import com.yy.hiyo.im.session.base.data.ChatPageModuleData;
import com.yy.weight.image.NiceImageView;
import com.yy.weight.viewpager.YYViewPager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class DiscoveryChannelWindowPage extends CommonStatusLayout implements androidx.lifecycle.m {

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.d a;

    @NotNull
    private final k0 b;

    @Nullable
    private f0 c;

    public static final class a extends ViewPager.SimpleOnPageChangeListener {
        private boolean a;
        final /* synthetic */ DiscoveryChannelWindowPage b;

        a(DiscoveryChannelWindowPage r1) {
            this.b = r1;
            this.a = true;
        }

        @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r2, float r3, int r4) {
            if (this.a == false) goto L6;
            long r5 = DiscoveryChannelWindowPage.pc(this.b).b(r2).d();
            RoomTrack.INSTANCE.reportChannelImGroupThemeTabClick(String.valueOf(r5));
            this.a = false;
            DiscoveryChannelWindowPage.mc(this.b, r2);
            return;
        }

        @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r4) {
            long r0 = DiscoveryChannelWindowPage.pc(this.b).b(r4).d();
            RoomTrack.INSTANCE.reportChannelImGroupThemeTabClick(String.valueOf(r0));
            DiscoveryChannelWindowPage.mc(this.b, r4);
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[DiscoveryChannelWindow.State.values().length];
            r0[DiscoveryChannelWindow.State.LOADING.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[DiscoveryChannelWindow.State.DATA.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[DiscoveryChannelWindow.State.ERROR.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    public DiscoveryChannelWindowPage(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        this(r3, null, 0);
    }

    public DiscoveryChannelWindowPage(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attr");
        this(r2, r3, 0);
    }

    public DiscoveryChannelWindowPage(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.module.recommend.databinding.d r8 = com.yy.hiyo.channel.module.recommend.databinding.d.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Cha…ndowPageBinding::inflate)");
        this.a = r8;
        k0 r9 = new k0();
        this.b = r9;
        YYViewPager r10 = r8.f;
        r10.setAdapter(r9);
        r8.d.setViewPager(r10);
        r10.addOnPageChangeListener(new a(this));
        setRequestCallback(new c0(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r11 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r8 = com.yy.hiyo.channel.module.recommend.databinding.d.b(r11, this);
        goto L7
    }

    public static /* synthetic */ void gc(DiscoveryChannelWindowPage r0, int r1) {
        lc(r0, r1);
    }

    public static /* synthetic */ void hc(DiscoveryChannelWindowPage r0, int r1) {
        uc(r0, r1);
    }

    public static /* synthetic */ void jc(com.yy.appbase.recommend.bean.b r0, View r1) {
        xc(r0, r1);
    }

    private static final void lc(DiscoveryChannelWindowPage r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 != 1) goto L8;
        f0 r3 = r1.c;
        if (r3 == null) goto L9;
        r3.a();
        return;
    L9:
        return;
    }

    public static final /* synthetic */ void mc(DiscoveryChannelWindowPage r0, int r1) {
        r0.qc(r1);
    }

    public static final /* synthetic */ k0 pc(DiscoveryChannelWindowPage r0) {
        return r0.b;
    }

    private final void qc(final int r4) {
        com.yy.base.taskexecutor.u.X(new d0(this, r4), 500);
    }

    private static final void uc(DiscoveryChannelWindowPage r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.im.session.base.service.a r0 = (com.yy.hiyo.im.session.base.service.a) ServiceManagerProxy.getService(com.yy.hiyo.im.session.base.service.a.class);
        DiscoveryChannelPage r1 = null;
        if (r0 == null) goto L7;
        ChatPageModuleData r4 = r0.a();
        if (r4 == null) goto L7;
        Boolean r5 = Boolean.valueOf(r4.isShowingTabGuide());
    L9:
        if (com.yy.appbase.extension.a.a(r5) == false) goto L12;
        return;
    L12:
        if (r2.a.f.getCurrentItem() != r3) goto L19;
        View r6 = r2.b.c(r3);
        if ((r6 instanceof DiscoveryChannelPage) == false) goto L16;
        r1 = (DiscoveryChannelPage) r6;
    L16:
        if (r1 == null) goto L20;
        r1.Ic();
        return;
    L20:
        return;
    L19:
        return;
    L7:
        r5 = null;
        goto L9
    }

    private static final void xc(com.yy.appbase.recommend.bean.b r1, View r2) {
        com.yy.hiyo.channel.module.recommend.v2.common.b.a.k(r1.b());
        RoomTrack.INSTANCE.discoverBannerClick(r1.a());
    }

    public final void Ac(@NotNull List<com.yy.appbase.recommend.bean.j> r5, @NotNull final com.yy.hiyo.mvp.base.h r6, @NotNull final DiscoveryChannelParams r7) {
        Intrinsics.checkNotNullParameter(r5, "groupTabs");
        Intrinsics.checkNotNullParameter(r6, "mvpContext");
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.PARAM);
        ArrayList r0 = new ArrayList();
        Iterator<com.yy.appbase.recommend.bean.j> r8 = r5.iterator();
    L4:
        if (r8.hasNext() == false) goto L6;
        final com.yy.appbase.recommend.bean.j r1 = r8.next();
        r0.add(new l0(r1, kotlin.k.b(new DiscoveryChannelWindowPage$updateGroupTabs$1(r6, r1, r7))));
        goto L4
    L6:
        this.b.d(r0);
        this.a.d.r();
        this.a.d.setCurrentTab(0);
    }

    public final void Bc(@Nullable DiscoveryChannelWindow.State r2) {
        if (r2 == null) goto L15;
        int r3 = b.a[r2.ordinal()];
        if (r3 != 1) goto L6;
        showLoading();
        return;
    L6:
        if (r3 != 2) goto L8;
        showContent();
        return;
    L8:
        if (r3 != 3) goto L18;
        showError();
        return;
    L18:
        return;
    L15:
        throw new IllegalStateException("Required value was null.".toString());
    }

    @Nullable
    public final f0 getCallback() {
        return this.c;
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setCallback(@Nullable f0 r1) {
        this.c = r1;
    }

    public final void wc(@Nullable final com.yy.appbase.recommend.bean.b r5) {
        if (r5 == null) goto L5;
        com.yy.base.imageloader.g.R(this.a.b, r5.c(), R.drawable.icon_default_photo);
        this.a.b.setOnClickListener(new e0(r5));
        NiceImageView r1 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.banner");
        com.yy.weight.extensions.k.Y(r1);
        RoomTrack.INSTANCE.discoverBannerShow(r5.a());
        return;
    L5:
        NiceImageView r6 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.banner");
        com.yy.weight.extensions.k.E(r6);
    }
}
