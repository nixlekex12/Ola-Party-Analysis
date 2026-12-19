package com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.databinding.r2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class AddTagGuidePage extends TagSquarePage implements androidx.lifecycle.m {

    @NotNull
    private final r2 a;

    @NotNull
    private final List<k> b;

    @NotNull
    private final me.drakeet.multitype.f c;

    @NotNull
    private final Map<k, TagTabPage> d;

    public static final class a extends BaseItemBinder<k, m> {
        final /* synthetic */ AddTagGuidePage b;
        final /* synthetic */ t c;

        a(AddTagGuidePage r1, t r2) {
            this.b = r1;
            this.c = r2;
        }

        public static /* synthetic */ void q(m r0, AddTagGuidePage r1, t r2, View r3) {
            s(r0, r1, r2, r3);
        }

        private static final void s(m r0, AddTagGuidePage r1, t r2, View r3) {
            Intrinsics.checkNotNullParameter(r0, "$this_apply");
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$presenter");
            int r4 = r0.getAdapterPosition();
            if (r4 != (-1)) goto L5;
            return;
        L5:
            AddTagGuidePage.qc(r1, r2, r4);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        @NotNull
        protected m r(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
            Intrinsics.checkNotNullParameter(r4, "inflater");
            Intrinsics.checkNotNullParameter(r5, "parent");
            View r6 = r4.inflate(R.layout.topic_square_page_tab_layout, r5, false);
            Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…ab_layout, parent, false)");
            final m r0 = new m(r6);
            final AddTagGuidePage r7 = this.b;
            final t r8 = this.c;
            r0.itemView.setOnClickListener(new e(r0, r7, r8));
            return r0;
        }
    }

    @JvmOverloads
    public AddTagGuidePage(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public AddTagGuidePage(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        r2 r8 = r2.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Top…uidePageBinding::inflate)");
        this.a = r8;
        ArrayList r9 = new ArrayList();
        this.b = r9;
        this.c = new me.drakeet.multitype.f(r9);
        this.d = new LinkedHashMap();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r10 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r8 = r2.c(r10, this, true);
        goto L7
    }

    public /* synthetic */ AddTagGuidePage(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private static final void Ac(AddTagGuidePage r17, final t r18, int r19) {
        Iterator<k> r4 = r17.b.iterator();
        int r0 = 0;
    L4:
        if (r4.hasNext() == false) goto L42;
        int r6 = r0 + 1;
        final k r7 = r4.next();
        if (r0 == r19) goto L8;
    L24:
        if (r0 == r19) goto L41;
        if (r7.d() == false) goto L41;
        r7.g(false);
        r17.c.notifyItemChanged(r0);
        TagTabPage r8 = r17.d.get(r7);
        if (r8 == null) goto L41;
        if (r8.getParent() != null) goto L32;
    L40:
        r8.onHide();
        goto L41
    L32:
        if ((r8.getParent() instanceof ViewGroup) == false) goto L40;
        ViewParent r1 = r8.getParent();     // Catch: Exception -> L35
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L35
        ((ViewGroup) r1).removeView(r8);     // Catch: Exception -> L35
    L35:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L40;
        throw e;
    L41:
        r0 = r6;
        goto L4
    L8:
        if (r7.d() == true) goto L24;
        r7.g(true);
        r17.c.notifyItemChanged(r0);
        Map<k, TagTabPage> r2 = r17.d;
        TagTabPage r10 = r2.get(r7);
        if (r10 != null) goto L12;
        Context r12 = r17.getContext();
        Intrinsics.checkNotNullExpressionValue(r12, "context");
        r10 = new TagTabPage(r12, null, 0, 6, null);
        r10.Kc(r18, r7, r18.a5());
        r10.setItemClickListener(new AddTagGuidePage$setPresenter$selectTab$tabPage$1$1$1(r18));
        r10.setOnBannerClick(new AddTagGuidePage$setPresenter$selectTab$tabPage$1$1$2(r18, r7));
        r10.setOnCreateTagClick(new AddTagGuidePage$setPresenter$selectTab$tabPage$1$1$3(r18));
        r10.setOnRetryClick(new AddTagGuidePage$setPresenter$selectTab$tabPage$1$1$4(r18));
        r2.put(r7, r10);
    L12:
        TagTabPage r11 = r10;
        if (r11.getParent() != null) goto L15;
    L23:
        r17.a.g.removeAllViews();
        r17.a.g.addView(r11);
        r11.onShow();
        r18.onPageSelected(r19);
        goto L41
    L15:
        if ((r11.getParent() instanceof ViewGroup) == false) goto L23;
        ViewParent r3 = r11.getParent();     // Catch: Exception -> L18
        Intrinsics.f(r3, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L18
        ((ViewGroup) r3).removeView(r11);     // Catch: Exception -> L18
    L18:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L23;
        throw e;
    }

    public static /* synthetic */ void gc(t r0, View r1) {
        wc(r0, r1);
    }

    public static /* synthetic */ void hc(t r0, AddTagGuidePage r1, View r2) {
        xc(r0, r1, r2);
    }

    public static /* synthetic */ void jc(AddTagGuidePage r0, View r1) {
        uc(r0, r1);
    }

    public static final /* synthetic */ r2 lc(AddTagGuidePage r0) {
        return r0.a;
    }

    public static final /* synthetic */ me.drakeet.multitype.f mc(AddTagGuidePage r0) {
        return r0.c;
    }

    public static final /* synthetic */ List pc(AddTagGuidePage r0) {
        return r0.b;
    }

    public static final /* synthetic */ void qc(AddTagGuidePage r0, t r1, int r2) {
        Ac(r0, r1, r2);
    }

    private static final void uc(AddTagGuidePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Context r2 = r0.getContext();
        Intrinsics.f(r2, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) r2).onBackPressed();
    }

    private static final void wc(t r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$presenter");
        r0.c4();
    }

    private static final void xc(t r2, AddTagGuidePage r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "$presenter");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        TagBean r5 = r2.T2().f();
        if (r5 == null) goto L5;
        String r6 = r5.getMText();
    L7:
        if (com.yy.base.utils.r.e(r6) == false) goto L9;
        String r7 = "1";
    L10:
        TagBean r0 = r2.T2().f();
        if (r0 == null) goto L14;
        String r1 = r0.getMId();
        if (r1 == null) goto L14;
    L15:
        b1.a.o(r7, r1);
        Activity r8 = com.yy.weight.extensions.k.n(r3);
        Intrinsics.e(r8);
        r8.onBackPressed();
        Function0<Unit> r9 = r2.x().d();
        if (r9 == null) goto L19;
        r9.invoke();
        return;
    L19:
        return;
    L14:
        r1 = "";
        goto L15
    L9:
        r7 = "2";
        goto L10
    L5:
        r6 = null;
        goto L7
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares.TagSquarePage, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        YYFrameLayout r0 = this.a.g;
        TagTabPage r2 = null;
        if (r0.getChildCount() <= 0) goto L7;
        View r1 = r0.getChildAt(0);
        if ((r1 instanceof TagTabPage) == false) goto L7;
        r2 = (TagTabPage) r1;
    L7:
        if (r2 == null) goto L10;
        r2.onShow();
        return;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        YYFrameLayout r0 = this.a.g;
        TagTabPage r2 = null;
        if (r0.getChildCount() <= 0) goto L7;
        View r1 = r0.getChildAt(0);
        if ((r1 instanceof TagTabPage) == false) goto L7;
        r2 = (TagTabPage) r1;
    L7:
        if (r2 == null) goto L10;
        r2.onHide();
        return;
    }

    public void setPresenter(@NotNull final t r6) {
        Intrinsics.checkNotNullParameter(r6, "presenter");
        r6.mo770getLifeCycleOwner().getLifecycle().a(this);
        this.a.h.setNavigationOnClickListener(new b(this));
        this.a.c.setOnClickListener(new c(r6));
        this.a.b.setOnClickListener(new d(r6, this));
        this.c.w(k.class, new a(this, r6));
        YYRecyclerView r0 = this.a.f;
        r0.setAdapter(this.c);
        r0.setLayoutManager(new LinearLayoutManager(r0.getContext()));
        LiveData<List<k>> r1 = r6.D8();
        com.yy.hiyo.mvp.base.x.a r2 = com.yy.hiyo.mvp.base.x.c;
        r1.j(r2.a(this), new com.yy.hiyo.mvp.base.a.g(new AddTagGuidePage$setPresenter$$inlined$observe$1(this, r6)));
        r6.T2().j(r2.a(this), new com.yy.hiyo.mvp.base.a.g(new AddTagGuidePage$setPresenter$$inlined$observe$2(this)));
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares.TagSquarePage, com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((t) r1);
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares.TagSquarePage, com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }
}
