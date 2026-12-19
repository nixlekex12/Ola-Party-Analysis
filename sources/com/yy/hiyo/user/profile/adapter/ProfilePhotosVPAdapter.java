package com.yy.hiyo.user.profile.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.request.target.k;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.m;
import com.yy.appbase.unifyconfig.config.lb;
import com.yy.base.imageloader.o;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.user.profile.ProfileSoloShowImgPresenter;
import com.yy.hiyo.user.profile.adapter.photoview.DressGuideContainer;
import com.yy.hiyo.user.profile.adapter.photoview.EmptyPhotoContainer;
import com.yy.hiyo.user.profile.soloshow.SoloShowContainer;
import com.yy.hiyo.user.profile.soloshow.p;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ProfilePhotosVPAdapter extends PagerAdapter {

    @NotNull
    public static final a x = null;
    private final long h;

    @NotNull
    private final DefaultWindow i;

    @Nullable
    private final m j;
    private boolean k;

    @NotNull
    private final List<com.yy.hiyo.user.profile.adapter.photoview.b> l;

    @Nullable
    private d m;
    private int n;
    private int o;
    private boolean p;
    private boolean q;
    private long r;

    @NotNull
    private final ProfileSoloShowImgPresenter s;

    @NotNull
    private final j t;

    @NotNull
    private final j u;

    @DrawableRes
    private int v;

    @Nullable
    private c w;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    private static final class b extends RecycleImageView {

        @Nullable
        private String m;

        public b(@Nullable Context r1, @Nullable String r2) {
            super(r1);
            this.m = r2;
        }

        @Nullable
        public final String n() {
            return this.m;
        }

        public final void o(@Nullable String r1) {
            this.m = r1;
        }
    }

    public interface c {
        void a();
    }

    public interface d {
        void a(@Nullable View r1, @NotNull com.yy.hiyo.user.profile.soloshow.c r2);

        void b();
    }

    public static final class e implements com.bumptech.glide.request.h<Drawable> {
        final /* synthetic */ ProfilePhotosVPAdapter a;

        e(ProfilePhotosVPAdapter r1) {
            this.a = r1;
        }

        public boolean a(@NotNull Drawable r1, @NotNull Object r2, @NotNull k<Drawable> r3, @NotNull DataSource r4, boolean r5) {
            Intrinsics.checkNotNullParameter(r1, "resource");
            Intrinsics.checkNotNullParameter(r2, "model");
            Intrinsics.checkNotNullParameter(r3, "target");
            Intrinsics.checkNotNullParameter(r4, "dataSource");
            if (ProfilePhotosVPAdapter.g(this.a) == null) goto L7;
            c r6 = ProfilePhotosVPAdapter.g(this.a);
            Intrinsics.e(r6);
            r6.a();
            return false;
        L7:
            return false;
        }

        @Override // com.bumptech.glide.request.h
        public /* synthetic */ boolean c(Drawable r1, Object r2, k<Drawable> r3, DataSource r4, boolean r5, s r6) {
            return com.bumptech.glide.request.g.b(this, r1, r2, r3, r4, r5, r6);
        }

        @Override // com.bumptech.glide.request.h
        public boolean f(@Nullable GlideException r1, @NotNull Object r2, @NotNull k<Drawable> r3, boolean r4) {
            Intrinsics.checkNotNullParameter(r2, "model");
            Intrinsics.checkNotNullParameter(r3, "target");
            return false;
        }

        @Override // com.bumptech.glide.request.h
        public /* bridge */ /* synthetic */ boolean j(Drawable r1, Object r2, k<Drawable> r3, DataSource r4, boolean r5) {
            return a(r1, r2, r3, r4, r5);
        }
    }

    static {
        x = new a(null);
    }

    public ProfilePhotosVPAdapter(@NotNull List<? extends com.yy.hiyo.user.profile.soloshow.c> r2, long r3, @NotNull DefaultWindow r5, @Nullable m r6) {
        Intrinsics.checkNotNullParameter(r2, "urls");
        Intrinsics.checkNotNullParameter(r5, "window");
        this.h = r3;
        this.i = r5;
        this.j = r6;
        this.l = new ArrayList();
        this.p = true;
        this.t = kotlin.k.b(ProfilePhotosVPAdapter$gid$2.INSTANCE);
        this.u = kotlin.k.b(ProfilePhotosVPAdapter$dressService$2.INSTANCE);
        this.s = new ProfileSoloShowImgPresenter();
        r(r2);
        this.v = R.drawable.img_user_profile_no_album;
    }

    private final String A(String r2) {
        return r2 + x1.s(75);
    }

    private final void B(b r4, String r5) {
        r4.o(r5);
        com.bumptech.glide.c.y(r4).w(r5).a0(this.v).R0(com.bumptech.glide.c.y(r4).w(A(r5)).Y(w0.d(75.0f))).Z(o.s(this.n, true), o.s(this.o, true)).F0(new e(this)).D0(r4);
    }

    public static /* synthetic */ void b(ProfilePhotosVPAdapter r0, com.duowan.hiyo.dress.base.bean.j r1) {
        y(r0, r1);
    }

    public static /* synthetic */ void c(ProfilePhotosVPAdapter r0, Boolean r1) {
        o(r0, r1);
    }

    public static /* synthetic */ void d(ProfilePhotosVPAdapter r0, View r1) {
        k(r0, r1);
    }

    public static /* synthetic */ void e(ProfilePhotosVPAdapter r0, com.yy.hiyo.user.profile.adapter.photoview.b r1, View r2) {
        j(r0, r1, r2);
    }

    public static /* synthetic */ void f(ProfilePhotosVPAdapter r0, Boolean r1) {
        m(r0, r1);
    }

    public static final /* synthetic */ c g(ProfilePhotosVPAdapter r0) {
        return r0.w;
    }

    private final boolean h(ViewGroup r5, View r6) {
        int r0 = r5.getChildCount();
        if (r0 <= 0) goto L11;
        int r2 = 0;
    L5:
        if (r2 >= r0) goto L11;
        if (r5.getChildAt(r2) == r6) goto L8;
        r2 = r2 + 1;
        goto L5
    L8:
        return true;
    L11:
        return false;
    }

    private final com.duowan.hiyo.dress.base.b i() {
        return (com.duowan.hiyo.dress.base.b) this.u.getValue();
    }

    private static final void j(ProfilePhotosVPAdapter r1, com.yy.hiyo.user.profile.adapter.photoview.b r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$viewItem");
        d r4 = r1.m;
        if (r4 == null) goto L6;
        r4.a(r3, r2.b());
        return;
    }

    private static final void k(ProfilePhotosVPAdapter r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        d r2 = r0.m;
        if (r2 == null) goto L6;
        r2.b();
        return;
    }

    private static final void m(ProfilePhotosVPAdapter r0, Boolean r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.s.i();
    }

    private static final void o(ProfilePhotosVPAdapter r0, Boolean r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.s.i();
    }

    private final void x() {
        if (this.q == false) goto L5;
        w();
        return;
    L5:
        i().ht(this.h, new h(this));
    }

    private static final void y(ProfilePhotosVPAdapter r4, com.duowan.hiyo.dress.base.bean.j r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r5 == null) goto L9;
        List<com.duowan.hiyo.dress.base.bean.a> r2 = r5.a();
        if (r2 == null) goto L9;
        if ((!r2.isEmpty()) != true) goto L9;
        boolean r3 = true;
    L10:
        if (r3 == false) goto L12;
        long r6 = r5.a().get(0).a().getIdKey().b();
    L13:
        r4.r = r6;
        r4.q = true;
        r4.w();
        return;
    L12:
        r6 = 0;
    L9:
        r3 = false;
        goto L10
    }

    private final void z(SoloShowContainer r5) {
        this.s.h(this.i, this.h, r5);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NotNull ViewGroup r3, int r4, @NotNull Object r5) {
        Intrinsics.checkNotNullParameter(r3, "container");
        Intrinsics.checkNotNullParameter(r5, "object");
        if ((r5 instanceof View) == true) goto L5;
        return;
    L5:
        if (r4 == 0) goto L7;
    L8:
        com.yy.base.logger.m.l("ProfilePhotosVPAdapter", "destroyItem removeView", new Object[0]);
        ((ViewPager) r3).removeView((View) r5);
    L9:
        ((View) r5).setTag(null);
        return;
    L7:
        if (r3.getChildAt(0) == r5) goto L9;
        goto L8
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.l.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(@NotNull Object r2) {
        Intrinsics.checkNotNullParameter(r2, "object");
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup r9, int r10) {
        Intrinsics.checkNotNullParameter(r9, "container");
        final com.yy.hiyo.user.profile.adapter.photoview.b r0 = this.l.get(r10);
        Object r3 = null;
        if ((r0.b() instanceof com.yy.hiyo.user.profile.soloshow.d) == true) goto L5;
    L7:
        String r1 = null;
    L9:
        if (r0.a() != null) goto L23;
        com.yy.hiyo.user.profile.soloshow.c r4 = r0.b();
        if ((r4 instanceof com.yy.hiyo.user.profile.soloshow.d) == false) goto L15;
        b r5 = new b(r9.getContext(), ((com.yy.hiyo.user.profile.soloshow.d) r0.b()).a());
        r5.setScaleType(ImageView.ScaleType.CENTER_CROP);
        View r6 = r5;
    L13:
        r0.c(r6);
        goto L23
    L15:
        if ((r4 instanceof com.yy.hiyo.user.profile.soloshow.b) == false) goto L18;
        Context r7 = r9.getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "container.context");
        EmptyPhotoContainer r8 = new EmptyPhotoContainer(r7);
        r8.hc(this.h, this.j);
        r6 = r8;
        goto L13
    L18:
        if ((r4 instanceof p) == false) goto L21;
        Context r11 = r9.getContext();
        Intrinsics.checkNotNullExpressionValue(r11, "container.context");
        r6 = new SoloShowContainer(r11);
        goto L13
    L21:
        if ((r4 instanceof com.yy.hiyo.user.profile.soloshow.a) == false) goto L23;
        Context r12 = r9.getContext();
        Intrinsics.checkNotNullExpressionValue(r12, "container.context");
        r6 = new DressGuideContainer(r12);
    L23:
        View r13 = r0.a();
        if (r13 == null) goto L27;
        r3 = r13.getTag();
    L27:
        if ((r3 instanceof Integer) == false) goto L42;
        if (Intrinsics.c(r13.getTag(), Integer.valueOf(r10)) == false) goto L42;
        if (h(r9, r13) == true) goto L34;
        r9.addView(r13);
    L34:
        if ((r0.b() instanceof com.yy.hiyo.user.profile.soloshow.d) == true) goto L36;
    L40:
        return r13;
    L36:
        if (p1.k(r1, ((com.yy.hiyo.user.profile.soloshow.d) r0.b()).a()) == true) goto L40;
        if ((r13 instanceof b) == false) goto L40;
        B((b) r13, ((com.yy.hiyo.user.profile.soloshow.d) r0.b()).a());
    L42:
        if (this.p == false) goto L67;
        if (r10 != 0) goto L69;
        if (r13 == null) goto L48;
        r13.setTag(Integer.valueOf(r10));
    L48:
        if ((r0.b() instanceof com.yy.hiyo.user.profile.soloshow.d) == false) goto L59;
        com.yy.base.logger.m.l("ProfilePhotosVPAdapter", "instantiateItem load MyRecycleImageView:" + r0.a() + ' ', new Object[0]);
        String r14 = ((com.yy.hiyo.user.profile.soloshow.d) r0.b()).a();
        if (p1.k(r1, r14) == true) goto L56;
        if (p1.G(r1) == false) goto L54;
        com.yy.base.logger.m.l("ProfilePhotosVPAdapter", "加载第一张图片，出现多次加载 %s new %s", new Object[]{r1, r14});
        goto L56
    L54:
        com.yy.base.logger.m.l("ProfilePhotosVPAdapter", "加载第一张图片，%s", new Object[]{r14});
    L56:
        if ((r13 instanceof b) == false) goto L64;
        B((b) r13, r14);
    L64:
        if ((r0.b() instanceof p) == false) goto L69;
        x();
        goto L69
    L59:
        if ((r0.b() instanceof p) == false) goto L64;
        com.yy.base.logger.m.l("ProfilePhotosVPAdapter", "instantiateItem startSoloShow:" + r0.a() + ' ', new Object[0]);
        if ((r0.a() instanceof SoloShowContainer) == false) goto L64;
        View r15 = r0.a();
        Intrinsics.f(r15, "null cannot be cast to non-null type com.yy.hiyo.user.profile.soloshow.SoloShowContainer");
        z((SoloShowContainer) r15);
    L69:
        if (r13 != null) goto L71;
    L73:
        if (r13 == null) goto L76;
        r13.setOnClickListener(new com.yy.hiyo.user.profile.adapter.d(this, r0));
    L76:
        if ((r13 instanceof SoloShowContainer) == false) goto L78;
        ((SoloShowContainer) r13).getCreateRoomView().setOnClickListener(new com.yy.hiyo.user.profile.adapter.e(this));
    L78:
        Intrinsics.e(r13);
        return r13;
    L71:
        if (h(r9, r13) == true) goto L73;
        r9.addView(r13);
        goto L73
    L67:
        if ((r0.b() instanceof com.yy.hiyo.user.profile.soloshow.d) == false) goto L69;
        Intrinsics.f(r13, "null cannot be cast to non-null type com.yy.hiyo.user.profile.adapter.ProfilePhotosVPAdapter.MyRecycleImageView");
        com.yy.base.imageloader.g.s0((b) r13, ((com.yy.hiyo.user.profile.soloshow.d) r0.b()).a()).p(this.v).y(o.s(this.n, true), o.s(this.o, true)).m();
        goto L69
    L5:
        if ((r0.a() instanceof b) == false) goto L7;
        View r2 = r0.a();
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.hiyo.user.profile.adapter.ProfilePhotosVPAdapter.MyRecycleImageView");
        r1 = ((b) r2).n();
        goto L9
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        Intrinsics.checkNotNullParameter(r3, "o");
        if (r2 != r3) goto L5;
        return true;
    L5:
        return false;
    }

    public final void l() {
        this.s.d(new f(this));
    }

    public final void n() {
        com.yy.base.logger.m.l("ProfilePhotosVPAdapter", "onDestroy", new Object[0]);
        this.s.d(new g(this));
    }

    public final void onPageScrolled(int r1, float r2, int r3) {
        if (r2 <= 0.0f) goto L6;
        this.p = false;
        return;
    }

    public final void onPageSelected(int r6) {
        this.p = false;
        if (r.t(this.l) <= r6) goto L21;
        com.yy.hiyo.user.profile.adapter.photoview.b r0 = this.l.get(r6);
        View r1 = r0.a();
        if ((r0.b() instanceof p) == false) goto L7;
        x();
    L7:
        if (r1 != null) goto L9;
        return;
    L9:
        if (r1.getTag() == null) goto L11;
        return;
    L11:
        if ((r0.b() instanceof com.yy.hiyo.user.profile.soloshow.d) == false) goto L16;
        if ((r1 instanceof b) == false) goto L16;
        ImageView r2 = (ImageView) r1;
        b r3 = (b) r1;
        com.yy.base.imageloader.g.s0(r2, r3.n()).t(true).p(this.v).y(o.s(this.n, true), o.s(this.o, true)).m();
        r3.setTag(Integer.valueOf(r6));
        return;
    L16:
        if ((r0.b() instanceof p) == true) goto L18;
        return;
    L18:
        if ((r1 instanceof SoloShowContainer) == false) goto L26;
        z((SoloShowContainer) r1);
        return;
    L26:
        return;
    }

    public final void p() {
        if (com.yy.hiyo.game.framework.engine.d.h(((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).kO()) != 1) goto L5;
        boolean r0 = true;
    L6:
        List<com.yy.hiyo.user.profile.adapter.photoview.b> r3 = this.l;
        ArrayList r4 = new ArrayList();
        Iterator<T> r5 = r3.iterator();
    L8:
        if (r5.hasNext() == false) goto L13;
        Object r6 = r5.next();
        if ((((com.yy.hiyo.user.profile.adapter.photoview.b) r6).b() instanceof p) == false) goto L8;
        r4.add(r6);
        goto L8
    L13:
        if ((!r4.isEmpty()) == true) goto L15;
    L17:
        boolean r7 = false;
    L18:
        com.yy.base.logger.m.l("ProfilePhotosVPAdapter", "onHide beHided:" + this.k + " phoneType:" + com.yy.base.g.e + " has:" + r7 + " useUnitySingleProcess:" + r0, new Object[0]);
        if (lb.b.h() == true) goto L21;
        if (r0 == true) goto L21;
        return;
    L21:
        if (r7 == false) goto L30;
        com.yy.base.logger.m.l("ProfilePhotosVPAdapter", "命中低性能手机 或使用单进程 界面隐藏退出游戏", new Object[0]);
        this.k = true;
        this.s.d(null);
        return;
    L30:
        return;
    L15:
        if (((com.yy.hiyo.user.profile.adapter.photoview.b) r4.get(0)).a() == null) goto L17;
        r7 = true;
        goto L18
    L5:
        r0 = false;
        goto L6
    }

    public final void q() {
        com.yy.base.logger.m.l("ProfilePhotosVPAdapter", "onShow beHided:" + this.k, new Object[0]);
        if (this.k == false) goto L5;
        this.s.f();
    L5:
        this.k = false;
    }

    public final void r(@NotNull List<? extends com.yy.hiyo.user.profile.soloshow.c> r5) {
        Intrinsics.checkNotNullParameter(r5, "urls");
        this.l.clear();
        List<com.yy.hiyo.user.profile.adapter.photoview.b> r0 = this.l;
        ArrayList r1 = new ArrayList(kotlin.collections.r.w(r5, 10));
        Iterator<T> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        r1.add(new com.yy.hiyo.user.profile.adapter.photoview.b((com.yy.hiyo.user.profile.soloshow.c) r6.next()));
        goto L4
    L6:
        r0.addAll(r1);
        notifyDataSetChanged();
    }

    public final void s(@Nullable c r1) {
        this.w = r1;
    }

    public final void t(@Nullable d r1) {
        this.m = r1;
    }

    public final void u(int r1, int r2) {
        this.n = r1;
        this.o = r2;
    }

    public final void v(@DrawableRes int r1) {
        this.v = r1;
    }

    public final void w() {
        com.yy.yylite.commonbase.hiido.a r1 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "person_image_show").p("other_uid", String.valueOf(this.h));
        String r4 = "0";
        String r10 = "1";
        if (this.r != 0) goto L5;
        String r6 = "0";
    L6:
        com.yy.yylite.commonbase.hiido.a r2 = r1.p("if_soloshow", r6).p("soloshow_id", String.valueOf(this.r));
        if (com.yy.appbase.account.b.n() != this.h) goto L9;
        String r12 = "1";
    L10:
        i.O(r2.p("subject_object", r12));
        com.yy.yylite.commonbase.hiido.a r3 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "space_ride_expose").p("other_uid", String.valueOf(this.h));
        if (this.r == 0) goto L13;
        r4 = "1";
    L13:
        com.yy.yylite.commonbase.hiido.a r5 = r3.p("if_soloshow", r4).p("soloshow_page_source", "1");
        if (com.yy.appbase.account.b.n() == this.h) goto L17;
        r10 = "2";
    L17:
        i.O(r5.p("subject_object", r10).p("soloshow_id", String.valueOf(this.r)).p("group_type", "2"));
        return;
    L9:
        r12 = "2";
        goto L10
    L5:
        r6 = "1";
        goto L6
    }
}
