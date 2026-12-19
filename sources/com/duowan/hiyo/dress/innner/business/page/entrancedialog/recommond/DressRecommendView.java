package com.duowan.hiyo.dress.innner.business.page.entrancedialog.recommond;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.duowan.hiyo.dress.databinding.m1;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.weight.extensions.k;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressRecommendView extends YYFrameLayout {

    @NotNull
    private final m1 a;

    @Nullable
    private Function1<? super Integer, Unit> b;

    @JvmOverloads
    public DressRecommendView(@NotNull Context r14, @Nullable AttributeSet r15) {
        Intrinsics.checkNotNullParameter(r14, "context");
        super(r14, r15);
        Context r16 = getContext();
        Intrinsics.checkNotNullExpressionValue(r16, "context");
        LayoutInflater r2 = LayoutInflater.from(r16);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        m1 r17 = m1.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r17, "bindingInflate(this, Lay…ndDialogBinding::inflate)");
        this.a = r17;
        k.k(r17.b, 0, new AnonymousClass1(this), 1, null);
        k.k(r17.d, 0, new AnonymousClass2(this), 1, null);
        k.k(r17.c, 0, new AnonymousClass3(this), 1, null);
        r17.g.setLayoutManager(new LinearLayoutManager(r14, 0, false));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r16, e);
        LayoutInflater r18 = LayoutInflater.from(r16);
        Intrinsics.checkNotNullExpressionValue(r18, "from(context)");
        r17 = m1.c(r18, this, true);
        goto L7
    }

    public /* synthetic */ DressRecommendView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public final void gc(@NotNull List<c> r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        YYTextView r0 = this.a.c;
        Intrinsics.checkNotNullExpressionValue(r0, "vb.btnNoTips");
        if (r5 == false) goto L8;
        if (r0.getVisibility() == 0) goto L10;
        r0.setVisibility(0);
    L10:
        f r6 = new f(r4);
        CommonExtensionsKt.t(r6, c.class, DressRecommendView$setData$1.INSTANCE);
        YYRecyclerView r1 = this.a.g;
        Intrinsics.checkNotNullExpressionValue(r1, "vb.recyclerView");
        ViewGroup.LayoutParams r2 = r1.getLayoutParams();
        if (r2 == null) goto L19;
        if (r4.size() >= 3) goto L15;
        int r7 = -2;
    L16:
        r2.width = r7;
        r1.setLayoutParams(r2);
        this.a.g.setAdapter(r6);
        return;
    L15:
        r7 = -1;
        goto L16
    L19:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    L8:
        if (r0.getVisibility() == 8) goto L10;
        r0.setVisibility(8);
        goto L10
    }

    @Nullable
    public final Function1<Integer, Unit> getListener() {
        return this.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setListener(@Nullable Function1<? super Integer, Unit> r1) {
        this.b = r1;
    }
}
