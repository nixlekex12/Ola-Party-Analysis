package com.yy.hiyo.tools.revenue.cp.privilege.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.inmobi.commons.core.configs.AdConfig;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.tools.revenue.databinding.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class CpMicEffectPreviewViewpager extends YYConstraintLayout {

    @NotNull
    public static final b g = null;

    @NotNull
    private final w d;

    @NotNull
    private com.yy.hiyo.tools.revenue.cp.privilege.a f;

    public static final class a extends com.yy.hiyo.tools.revenue.cp.privilege.a {
        a() {
        }

        @Override // com.yy.appbase.ui.widget.banner.b
        public void g(int r1, @NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "itemContainer");
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new b(null);
    }

    public CpMicEffectPreviewViewpager(@NotNull Context r4, @NotNull AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attributeSet");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        w r8 = w.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…ViewPageBinding::inflate)");
        this.d = r8;
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -1));
        r8.b.cd(AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);
        r8.b.dd(6);
        r8.b.Nc(true);
        a r9 = new a();
        this.f = r9;
        r8.b.Vc(r9);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r10 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r8 = w.b(r10, this);
        goto L7
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.b.pd();
    }

    public final void setData(@Nullable List<com.yy.hiyo.cp.base.bean.cpmicprivilege.c> r6) {
        ArrayList r0 = new ArrayList();
        if (r6 == null) goto L8;
        Iterator<T> r7 = r6.iterator();
    L6:
        if (r7.hasNext() == false) goto L8;
        r0.add(new com.yy.hiyo.tools.revenue.cp.privilege.data.a(((com.yy.hiyo.cp.base.bean.cpmicprivilege.c) r7.next()).b(), com.yy.hiyo.tools.revenue.a.d.f(), com.yy.hiyo.tools.revenue.a.e.f()));
    L8:
        this.f.m(r0);
        this.d.b.od();
    }
}
