package com.yy.hiyo.channel.creator.page;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.utils.d1;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.creator.adapter.CreateRoomPageAdapter;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.ShowPageTab;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class y extends CommonStatusLayout implements ViewPager.OnPageChangeListener {

    @NotNull
    public static final a g = null;

    @NotNull
    private static final String h = null;

    @NotNull
    private final FragmentActivity a;

    @NotNull
    private final com.yy.hiyo.channel.creator.p b;

    @NotNull
    private final com.yy.hiyo.channel.creator.databinding.h c;

    @NotNull
    private CreateRoomPageAdapter d;
    private boolean f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new a(null);
        h = "CreateBasePage";
    }

    public y(@NotNull FragmentActivity r4, @NotNull com.yy.hiyo.channel.creator.p r5) {
        Intrinsics.checkNotNullParameter(r4, "mContext");
        Intrinsics.checkNotNullParameter(r5, "uiCallback");
        super(r4);
        this.a = r4;
        this.b = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.creator.databinding.h r7 = com.yy.hiyo.channel.creator.databinding.h.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…omCreateBinding::inflate)");
        this.c = r7;
        this.d = new CreateRoomPageAdapter(this.a, this.b);
        lc();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.channel.creator.databinding.h.c(r8, this, true);
        goto L7
    }

    public static /* synthetic */ void gc(y r0) {
        mc(r0);
    }

    public static /* synthetic */ void hc(y r0, int r1) {
        uc(r0, r1);
    }

    private final boolean jc() {
        boolean r1 = false;
        if (d1.l("key_show_ktv_3d_create_guide", 0) != 2) goto L5;
        return false;
    L5:
        String r2 = d1.o("key_last_create_party_channel_info");
        if (TextUtils.isEmpty(r2) == false) goto L8;
    L12:
        return r1;
    L8:
        if (11 != ((com.yy.hiyo.channel.base.bean.r0) com.yy.base.utils.json.a.j(r2, com.yy.hiyo.channel.base.bean.r0.class)).b()) goto L10;
        r1 = true;
    L10:
        if (r1 == false) goto L12;
        d1.w("key_show_ktv_3d_create_guide", 1);
        goto L12
    }

    private final void lc() {
        int r1 = 0;
        com.yy.base.logger.m.l(h, "createView", new Object[0]);
        this.c.c.setAdapter(this.d);
        int r2 = 3;
        this.c.c.setOffscreenPageLimit(3);
        this.c.c.addOnPageChangeListener(this);
        com.yy.hiyo.channel.creator.databinding.h r0 = this.c;
        r0.b.setViewPager(r0.c);
        int r4 = 7;
        if (this.b.pI() <= 0) goto L16;
        int r3 = this.b.pI();
        if (r3 == 1) goto L15;
        if (r3 == 2) goto L14;
        if (r3 != 3) goto L9;
    L32:
        r4 = r2;
    L33:
        Iterator<T> r5 = this.d.b().iterator();
        int r7 = 0;
        int r8 = 0;
    L35:
        if (r5.hasNext() == false) goto L45;
        Object r9 = r5.next();
        int r10 = r8 + 1;
        if (r8 >= 0) goto L39;
        kotlin.collections.r.v();
    L39:
        com.yy.hiyo.channel.creator.bean.f r11 = (com.yy.hiyo.channel.creator.bean.f) r9;
        if (r3 == (-1)) goto L44;
        if (r4 != r11.b()) goto L44;
        r7 = r8;
    L44:
        r8 = r10;
        goto L35
    L45:
        this.c.b.setCurrentTab(r7);
        this.c.b.r();
        if (this.d.getCount() < 2) goto L48;
        this.c.c.q(true);
        SlidingTabLayout r6 = this.c.b;
    L49:
        r6.setVisibility(r1);
        this.c.b.post(new x(this));
        return;
    L48:
        this.c.c.q(false);
        r6 = this.c.b;
        r1 = 4;
        goto L49
    L9:
        if (r3 == 5) goto L15;
        if (r3 == 6) goto L15;
        if (r3 == 7) goto L13;
        r2 = -1;
        goto L32
    L13:
        r2 = 7;
        goto L32
    L14:
        r2 = 2;
    L15:
        r2 = 6;
        goto L32
    L16:
        r3 = d1.l("key_last_create_channel_belong_tab_type", -1);
        if (r3 != ShowPageTab.SPT_VOICE.getValue()) goto L20;
    L18:
        r2 = 6;
    L27:
        if (r2 != 6) goto L32;
        if (jc() == false) goto L32;
        if (r3 != (-1)) goto L33;
        r3 = 0;
        goto L33
    L20:
        if (r3 != ShowPageTab.SPT_3D_PARTY.getValue()) goto L23;
        r2 = 7;
        goto L27
    L23:
        if (r3 != ShowPageTab.SPT_MULTI_VIDEO.getValue()) goto L26;
        r2 = 2;
        goto L27
    L26:
        if (r3 != ShowPageTab.SPT_LIVE.getValue()) goto L18;
        goto L18
    }

    private static final void mc(y r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.wc(r1.c.b.getCurrentTab());
        com.yy.hiyo.channel.creator.adapter.a r2 = r1.d.d(r1.c.b.getCurrentTab());
        if (r2 == null) goto L6;
        r2.p3(false);
        return;
    }

    private static final void uc(y r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        int r3 = r1.d.c(r2);
        r1.c.b.setCurrentTab(r3);
    }

    public final void K4() {
        com.yy.base.logger.m.l(h, "hidePage currentTab:" + this.c.b.getCurrentTab(), new Object[0]);
        com.yy.hiyo.channel.creator.adapter.a r0 = this.d.d(this.c.b.getCurrentTab());
        if (r0 == null) goto L6;
        r0.K4();
        return;
    }

    public final void T5() {
        com.yy.base.logger.m.l(h, "showPage currentTab:" + this.c.b.getCurrentTab(), new Object[0]);
        com.yy.hiyo.channel.creator.adapter.a r0 = this.d.d(this.c.b.getCurrentTab());
        if (r0 == null) goto L6;
        r0.T5();
        return;
    }

    @Nullable
    public final com.yy.hiyo.channel.creator.adapter.a getCurrentPage() {
        return pc(this.c.c.getCurrentItem());
    }

    public final int getCurrentPosition() {
        return this.c.c.getCurrentItem();
    }

    public final boolean getMScrollStateHasDragging() {
        return this.f;
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int r2) {
        if (r2 != 0) goto L4;
        this.f = false;
        return;
    L4:
        if (r2 != 1) goto L10;
        this.f = true;
        return;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int r1, float r2, int r3) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int r6) {
        com.yy.hiyo.channel.creator.adapter.a r0 = this.d.d(r6);
        if (r0 != null) goto L5;
    L18:
        List<com.yy.hiyo.channel.creator.bean.f> r1 = this.d.b();
        if (r1 == null) goto L35;
        int r2 = 0;
        Iterator<T> r3 = r1.iterator();
    L22:
        if (r3.hasNext() == false) goto L35;
        Object r4 = r3.next();
        int r5 = r2 + 1;
        if (r2 >= 0) goto L26;
        kotlin.collections.r.v();
    L26:
        com.yy.hiyo.channel.creator.bean.f r7 = (com.yy.hiyo.channel.creator.bean.f) r4;
        CreateRoomPageAdapter r8 = this.d;
        if (r2 != r6) goto L31;
        com.yy.hiyo.channel.creator.adapter.a r9 = r8.d(r2);
        if (r9 == null) goto L34;
        r9.p3(!this.f);
    L34:
        r2 = r5;
        goto L22
    L31:
        com.yy.hiyo.channel.creator.adapter.a r10 = r8.d(r2);
        if (r10 == null) goto L34;
        r10.Jb();
    L35:
        wc(r6);
        return;
    L5:
        if (this.b.L() != 0) goto L7;
        String r11 = "";
    L9:
        if (r0.getType() != 1) goto L13;
        RoomTrack r12 = RoomTrack.INSTANCE;
        String r13 = "1";
    L11:
        r12.reportVoiceTypeClick(r13, r11);
        goto L18
    L13:
        if (r0.getType() != 2) goto L16;
        r12 = RoomTrack.INSTANCE;
        r13 = "2";
        goto L11
    L16:
        if (r0.getType() != 3) goto L18;
        r12 = RoomTrack.INSTANCE;
        r13 = "3";
        goto L11
    L7:
        r11 = String.valueOf(this.b.L());
        goto L9
    }

    @Nullable
    public final com.yy.hiyo.channel.creator.adapter.a pc(int r2) {
        return this.d.d(r2);
    }

    @Nullable
    public final com.yy.hiyo.channel.creator.adapter.a qc(int r2) {
        return this.d.e(r2);
    }

    public final void setCurrentTab(final int r4) {
        com.yy.base.taskexecutor.u.X(new w(this, r4), 300);
    }

    public final void setMScrollStateHasDragging(boolean r1) {
        this.f = r1;
    }

    public final void wc(int r5) {
        int r2 = 0;
        com.yy.base.logger.m.l(h, "switchPageShow position:" + r5, new Object[0]);
        int r0 = this.d.getCount();
    L3:
        if (r2 >= r0) goto L9;
        if (r2 == r5) goto L8;
        com.yy.hiyo.channel.creator.adapter.a r1 = this.d.d(r2);
        if (r1 == null) goto L8;
        r1.K4();
    L8:
        r2 = r2 + 1;
        goto L3
    L9:
        com.yy.hiyo.channel.creator.adapter.a r6 = this.d.d(r5);
        if (r6 == null) goto L17;
        r6.T5();
        return;
    }
}
