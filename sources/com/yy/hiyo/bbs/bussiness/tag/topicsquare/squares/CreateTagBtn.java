package com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class CreateTagBtn extends YYFrameLayout {

    @NotNull
    private final com.yy.hiyo.bbs.databinding.m a;
    private boolean b;

    @Nullable
    private RecyclerView c;

    @NotNull
    private final a d;

    @SourceDebugExtension
    public static final class a extends RecyclerView.q {
        final /* synthetic */ CreateTagBtn a;

        a(CreateTagBtn r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(@NotNull RecyclerView r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            super.onScrolled(r2, r3, r4);
            if (this.a.getVisibility() != 0) goto L5;
            boolean r5 = true;
        L6:
            if (r5 == false) goto L16;
            if (r4 < 0) goto L9;
            if (r4 > 0) goto L13;
            return;
        L13:
            if (CreateTagBtn.hc(this.a) == false) goto L20;
            CreateTagBtn.jc(this.a, false);
            CreateTagBtn.lc(this.a);
            return;
        L20:
            return;
        L9:
            if (CreateTagBtn.hc(this.a) == true) goto L17;
            CreateTagBtn.jc(this.a, true);
            CreateTagBtn.mc(this.a);
            return;
        L17:
            return;
        L16:
            return;
        L5:
            r5 = false;
            goto L6
        }
    }

    @JvmOverloads
    public CreateTagBtn(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public CreateTagBtn(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.bbs.databinding.m r8 = com.yy.hiyo.bbs.databinding.m.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Bbs…teTagBtnBinding::inflate)");
        this.a = r8;
        this.b = true;
        this.d = new a(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.yy.hiyo.bbs.databinding.m.b(r9, this);
        goto L7
    }

    public /* synthetic */ CreateTagBtn(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.databinding.m gc(CreateTagBtn r0) {
        return r0.a;
    }

    public static final /* synthetic */ boolean hc(CreateTagBtn r0) {
        return r0.b;
    }

    public static final /* synthetic */ void jc(CreateTagBtn r0, boolean r1) {
        r0.b = r1;
    }

    public static final /* synthetic */ void lc(CreateTagBtn r0) {
        r0.qc();
    }

    public static final /* synthetic */ void mc(CreateTagBtn r0) {
        r0.uc();
    }

    private final void qc() {
        ViewCompat.e(this).b(0.0f).q(getMeasuredHeight()).o();
    }

    private final void uc() {
        ViewCompat.e(this).b(1.0f).q(0.0f).o();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void pc(@NotNull LiveData<Boolean> r5, @NotNull LiveData<Integer> r6) {
        Intrinsics.checkNotNullParameter(r5, "isVisible");
        Intrinsics.checkNotNullParameter(r6, "ticket");
        com.yy.hiyo.mvp.base.x.a r0 = com.yy.hiyo.mvp.base.x.c;
        r5.j(r0.a(this), new com.yy.hiyo.mvp.base.a.h(new CreateTagBtn$setData$$inlined$observe$1(this)));
        r6.j(r0.a(this), new com.yy.hiyo.mvp.base.a.h(new CreateTagBtn$setData$$inlined$observe$2(this)));
    }

    public final void setCurrentRecyclerView(@NotNull RecyclerView r3) {
        Intrinsics.checkNotNullParameter(r3, "update");
        RecyclerView r0 = this.c;
        if (r0 == null) goto L5;
        r0.removeOnScrollListener(this.d);
    L5:
        r3.removeOnScrollListener(this.d);
        r3.addOnScrollListener(this.d);
        this.c = r3;
    }
}
