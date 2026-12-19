package com.yy.hiyo.user.profile.base.modulelist;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.e0;
import com.yy.hiyo.user.databinding.e;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public abstract class BaseModuleListView extends YYFrameLayout {

    @NotNull
    private final e a;

    @NotNull
    private final f b;
    private long c;

    public static final class a extends RecyclerView.l {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            int r6 = r4.getChildAdapterPosition(r3);
            if (e0.i() == true) goto L6;
            if (r6 == 0) goto L9;
            r2.left = CommonExtensionsKt.d(10).intValue();
            return;
        L9:
            return;
        L6:
            if (r6 == 0) goto L11;
            r2.right = CommonExtensionsKt.d(10).intValue();
            return;
        }
    }

    @JvmOverloads
    public BaseModuleListView(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        e r7 = e.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…enceViewBinding::inflate)");
        this.a = r7;
        this.b = new f();
        setBackgroundColor(-1);
        hc(r4);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = e.b(r8, this);
        goto L7
    }

    public static /* synthetic */ void gc(Function0 r0, View r1) {
        mc(r0, r1);
    }

    private final void hc(Context r4) {
        this.a.b.setLayoutManager(new LinearLayoutManager(r4, 0, false));
        this.a.b.setAdapter(this.b);
        this.b.w(com.yy.hiyo.user.profile.base.modulelist.a.class, c.f.a(new BaseModuleListView$initRecyclerView$1(this)));
        this.a.b.addItemDecoration(new a());
    }

    private static final void mc(Function0 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$callback");
        r0.invoke();
    }

    @NotNull
    protected final f getAdapter() {
        return this.b;
    }

    @NotNull
    protected final e getBinding() {
        return this.a;
    }

    public final long getUid() {
        return this.c;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    protected void jc(@NotNull com.yy.hiyo.user.profile.base.modulelist.a r2) {
        Intrinsics.checkNotNullParameter(r2, "bean");
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r2.b());
    }

    public abstract void lc();

    public void setData(@NotNull final List<com.yy.hiyo.user.profile.base.modulelist.a> r3) {
        Intrinsics.checkNotNullParameter(r3, "list");
        this.b.y(r3);
        this.b.notifyDataSetChanged();
        this.a.d.setText(String.valueOf(r3.size()));
        setTitleClickListener(new AnonymousClass1(r3));
    }

    public final void setTitle(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "title");
        this.a.f.setText(r2);
    }

    public final void setTitleClickListener(@NotNull final Function0<Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        this.a.c.setOnClickListener(new d(r3));
    }

    public final void setUid(long r4) {
        long r0 = this.c;
        this.c = r4;
        if (r0 == r4) goto L6;
        lc();
        return;
    }
}
