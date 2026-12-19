package com.yy.hiyo.bbs.bussiness.post.postdetail;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.bbs.databinding.z0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class f extends YYConstraintLayout {

    @NotNull
    private final List<com.yy.hiyo.bbs.bussiness.post.postdetail.bean.c> d;
    private final int f;

    @Nullable
    private final b g;

    @NotNull
    private final d h;

    @NotNull
    private final z0 i;
    private int j;

    public static final class a implements ViewPager.OnPageChangeListener {
        final /* synthetic */ f a;

        a(f r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r4) {
            boolean r0 = false;
            if (r4 >= 0) goto L5;
        L7:
            if (r0 == false) goto L13;
            int r1 = f.t3(this.a);
            f.z3(this.a, r4);
            b r2 = f.u3(this.a);
            if (r2 == null) goto L11;
            r2.a7((com.yy.hiyo.bbs.bussiness.post.postdetail.bean.c) f.v3(this.a).get(r4));
        L11:
            f.w3(this.a, r1);
            f r5 = this.a;
            f.y3(r5, f.t3(r5));
            return;
        L13:
            return;
        L5:
            if (r4 >= f.v3(this.a).size()) goto L7;
            r0 = true;
            goto L7
        }
    }

    public interface b {
        void a7(@NotNull com.yy.hiyo.bbs.bussiness.post.postdetail.bean.c r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f(@NotNull Context r4, @NotNull List<? extends com.yy.hiyo.bbs.bussiness.post.postdetail.bean.c> r5, int r6, @Nullable b r7) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "tabs");
        super(r4);
        this.d = r5;
        this.f = r6;
        this.g = r7;
        this.h = new d(r5);
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        z0 r10 = z0.b(r9, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Lay…dCommentBinding::inflate)");
        this.i = r10;
        this.j = -1;
        r10.f.setAdapter(this.h);
        r10.c.setViewPager(r10.f);
        r10.c.r();
        if (this.f <= 0) goto L16;
        int r11 = this.d.size();
        int r12 = this.f;
        if (r12 < 0) goto L13;
        if (r12 >= r11) goto L13;
        boolean r13 = true;
    L14:
        if (r13 == false) goto L16;
        r10.c.v(r12, false);
        this.j = this.f;
        u.W(new e(this));
    L13:
        r13 = false;
    L16:
        r10.f.addOnPageChangeListener(new a(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r14 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r14, "from(context)");
        r10 = z0.b(r14, this);
        goto L7
    }

    private final void C3(int r3) {
        boolean r0 = false;
        if (r3 >= 0) goto L5;
    L7:
        if (r0 == false) goto L10;
        this.d.get(r3).b().onPageHide();
        return;
    L10:
        return;
    L5:
        if (r3 >= this.d.size()) goto L7;
        r0 = true;
        goto L7
    }

    private final void D3(int r3) {
        boolean r0 = false;
        if (r3 >= 0) goto L5;
    L7:
        if (r0 == false) goto L10;
        this.d.get(r3).b().onPageShow();
        return;
    L10:
        return;
    L5:
        if (r3 >= this.d.size()) goto L7;
        r0 = true;
        goto L7
    }

    public static /* synthetic */ void r3(f r0) {
        s3(r0);
    }

    private static final void s3(f r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.D3(r1.f);
    }

    public static final /* synthetic */ int t3(f r0) {
        return r0.j;
    }

    public static final /* synthetic */ b u3(f r0) {
        return r0.g;
    }

    public static final /* synthetic */ List v3(f r0) {
        return r0.d;
    }

    public static final /* synthetic */ void w3(f r0, int r1) {
        r0.C3(r1);
    }

    public static final /* synthetic */ void y3(f r0, int r1) {
        r0.D3(r1);
    }

    public static final /* synthetic */ void z3(f r0, int r1) {
        r0.j = r1;
    }

    public final void B3(@NotNull com.yy.hiyo.bbs.bussiness.post.postdetail.bean.c r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "tab");
        int r5 = this.d.indexOf(r3);
        if (r5 >= 0) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == true) goto L10;
        return;
    L10:
        if (r5 == this.i.c.getCurrentTab()) goto L12;
        this.i.c.v(r5, r4);
    L12:
        RecyclerView r6 = this.d.get(r5).b().getRecyclerView();
        if (r6 == null) goto L17;
        r6.scrollToPosition(0);
        return;
    L17:
        return;
    L5:
        if (r5 >= this.d.size()) goto L7;
        r1 = true;
        goto L8
    }

    public final void H3(@Nullable com.yy.hiyo.bbs.bussiness.post.postdetail.bean.c r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        int r0 = this.d.indexOf(r4);
        boolean r1 = false;
        if (r0 >= 0) goto L7;
    L9:
        if (r1 == false) goto L15;
        TextView r2 = this.i.c.m(r0);
        if (r2 == null) goto L16;
        r2.setText(r4.a());
        return;
    L16:
        return;
    L15:
        return;
    L7:
        if (r0 >= this.d.size()) goto L9;
        r1 = true;
        goto L9
    }

    @NotNull
    public final View getCloseView() {
        YYImageView r0 = this.i.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.close");
        return r0;
    }

    @Nullable
    public final RecyclerView getCurrRecyclerView() {
        int r0 = this.i.f.getCurrentItem();
        boolean r1 = false;
        if (r0 >= 0) goto L5;
    L7:
        if (r1 == true) goto L9;
        return null;
    L9:
        return this.d.get(r0).b().getRecyclerView();
    L5:
        if (r0 >= this.d.size()) goto L7;
        r1 = true;
        goto L7
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setTabLayoutVisibility(boolean r2) {
        if (r2 == false) goto L4;
        SlidingTabLayout r3 = this.i.c;
        int r0 = 0;
    L5:
        r3.setVisibility(r0);
        return;
    L4:
        r3 = this.i.c;
        r0 = 8;
        goto L5
    }
}
