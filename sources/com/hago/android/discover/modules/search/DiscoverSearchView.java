package com.hago.android.discover.modules.search;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.hago.android.discover.databinding.b0;
import com.hago.android.discover.o;
import com.hgrouter.service.b;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.framework.core.v;
import com.yy.framework.extension.c;
import com.yy.hiyo.search.base.data.HomeSearchModuleData;
import com.yy.weight.extensions.k;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class DiscoverSearchView extends YYLinearLayout {

    @NotNull
    private final b0 a;

    @NotNull
    private final com.yy.base.event.kvo.helper.a b;

    @SourceDebugExtension
    public static final class a<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        /* JADX INFO: renamed from: com.hago.android.discover.modules.search.DiscoverSearchView$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C0406a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public C0406a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((b) r1);
            }
        }

        public a(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(com.yy.hiyo.search.base.a.class, new C0406a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    @JvmOverloads
    public DiscoverSearchView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public DiscoverSearchView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        b0 r8 = b0.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Vie…erSearchBinding::inflate)");
        this.a = r8;
        this.b = new com.yy.base.event.kvo.helper.a(this);
        z();
        return;
    L5:
        e = move-exception;
        c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = b0.b(r9, this);
        goto L7
    }

    public /* synthetic */ DiscoverSearchView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a r(DiscoverSearchView r0) {
        return r0.b;
    }

    public static final /* synthetic */ void s(DiscoverSearchView r0) {
        r0.u();
    }

    private final void u() {
        v.r().b(com.yy.appbase.a.F, 9);
        o.a.w();
    }

    private final void z() {
        setOrientation(0);
        setGravity(17);
        setBackgroundResource(R.drawable.bg_discover_search);
        k.k(this.a.getRoot(), 0, new DiscoverSearchView$setupView$1(this), 1, null);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ServiceManagerProxy.b(new a(new AnonymousClass1(this)));
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.a();
    }

    @KvoMethodAnnotation(name = "searchConfig", sourceClass = HomeSearchModuleData.class, thread = 1)
    public final void onSearchConfigUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        com.yy.hiyo.search.base.data.bean.c r3 = (com.yy.hiyo.search.base.data.bean.c) r2.o();
        if (r3 != null) goto L5;
        return;
    L5:
        this.a.b.setText(r3.b());
    }
}
