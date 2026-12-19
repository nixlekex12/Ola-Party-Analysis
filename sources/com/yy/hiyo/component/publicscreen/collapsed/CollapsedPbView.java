package com.yy.hiyo.component.publicscreen.collapsed;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.framework.extension.c;
import com.yy.hiyo.channel.module.main.game.NoTouchMaxHeightRecyclerView;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.databinding.f;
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

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class CollapsedPbView extends YYFrameLayout {

    @NotNull
    private final f a;
    private com.yy.hiyo.component.publicscreen.adapter.a b;

    @Nullable
    private Function0<Unit> c;

    @JvmOverloads
    public CollapsedPbView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public CollapsedPbView(@NotNull Context r4, @Nullable AttributeSet r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5, r6);
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r1 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        f r8 = f.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…edPbViewBinding::inflate)");
        this.a = r8;
        r8.d.setLayoutManager(new LinearLayoutManager(r4));
        r8.b().setOnClickListener(new a(this));
        r8.c.setOnClickListener(new b(this));
        return;
    L5:
        e = move-exception;
        c.b.a(r7, e);
        LayoutInflater r9 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = f.c(r9, this, true);
        goto L7
    }

    public /* synthetic */ CollapsedPbView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void gc(CollapsedPbView r0, View r1) {
        jc(r0, r1);
    }

    public static /* synthetic */ void hc(CollapsedPbView r0, View r1) {
        lc(r0, r1);
    }

    private static final void jc(CollapsedPbView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Function0<Unit> r2 = r0.c;
        if (r2 == null) goto L6;
        r2.invoke();
        return;
    }

    private static final void lc(CollapsedPbView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Function0<Unit> r2 = r0.c;
        if (r2 == null) goto L6;
        r2.invoke();
        return;
    }

    @Nullable
    public final Function0<Unit> getExpandCallback() {
        return this.c;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void mc(@NotNull List<BaseImMsg> r3, @Nullable com.yy.hiyo.component.publicscreen.callback.f r4) {
        Intrinsics.checkNotNullParameter(r3, "datas");
        com.yy.hiyo.component.publicscreen.adapter.a r0 = new com.yy.hiyo.component.publicscreen.adapter.a(r3, r4);
        this.b = r0;
        com.yy.hiyo.component.publicscreen.adapter.a r5 = null;
        if (r4 == null) goto L5;
        com.yy.hiyo.component.publicscreen.theme.c r1 = r4.V5(false);
    L6:
        r0.L(r1);
        com.yy.hiyo.component.publicscreen.adapter.a r2 = this.b;
        if (r2 != null) goto L9;
        Intrinsics.x("adapter");
        r2 = null;
    L9:
        if (r4 == null) goto L11;
        Map<String, Object> r6 = r4.getExtendInfo();
    L12:
        r2.K(r6);
        NoTouchMaxHeightRecyclerView r7 = this.a.d;
        com.yy.hiyo.component.publicscreen.adapter.a r8 = this.b;
        if (r8 != null) goto L15;
        Intrinsics.x("adapter");
    L16:
        r7.setAdapter(r5);
        return;
    L15:
        r5 = r8;
        goto L16
    L11:
        r6 = null;
        goto L12
    L5:
        r1 = null;
        goto L6
    }

    public final void pc(@NotNull BaseImMsg r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        com.yy.hiyo.component.publicscreen.adapter.a r0 = this.b;
        com.yy.hiyo.component.publicscreen.adapter.a r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("adapter");
        r0 = null;
    L5:
        List<BaseImMsg> r2 = r0.v();
        if (r2.isEmpty() == false) goto L12;
        com.yy.hiyo.component.publicscreen.adapter.a r3 = this.b;
        if (r3 != null) goto L10;
        Intrinsics.x("adapter");
    L11:
        r1.r(r5, true);
        return;
    L10:
        r1 = r3;
        goto L11
    L12:
        r2.set(0, r5);
        com.yy.hiyo.component.publicscreen.adapter.a r6 = this.b;
        if (r6 != null) goto L15;
        Intrinsics.x("adapter");
    L16:
        r1.notifyItemChanged(0);
        return;
    L15:
        r1 = r6;
        goto L16
    }

    public final void setExpandCallback(@Nullable Function0<Unit> r1) {
        this.c = r1;
    }
}
