package com.yy.hiyo.channel.module.recommend.base.covermedia;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.GridLayoutManager;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.weight.recyclerview.MaxHeightRecyclerView;
import java.util.List;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class a extends PopupWindow {

    @NotNull
    public static final C1430a i = null;

    @NotNull
    private static String j;

    @NotNull
    private final String a;

    @NotNull
    private final f b;

    @NotNull
    private final MaxHeightRecyclerView c;
    private boolean d;

    @Nullable
    private List<com.yy.appbase.nation.a> e;

    @Nullable
    private List<com.yy.appbase.nation.a> f;
    private long g;

    @NotNull
    private final YYLinearLayout h;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.base.covermedia.a$a, reason: collision with other inner class name */
    public static final class C1430a {
        private C1430a() {
        }

        public /* synthetic */ C1430a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new C1430a(null);
        j = "";
    }

    public a(@NotNull Context r5, int r6, int r7, @Nullable d r8, int r9) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r6, r7);
        this.a = "GlobalNationListWindow";
        f r10 = new f();
        this.b = r10;
        this.d = true;
        YYLinearLayout r1 = new YYLinearLayout(r5);
        this.h = r1;
        r1.setOrientation(1);
        r10.w(com.yy.appbase.nation.a.class, c.g.a(r8, r9));
        MaxHeightRecyclerView r11 = new MaxHeightRecyclerView(r5, "GlobalNationListWindow");
        this.c = r11;
        r11.setBackgroundColor(-1);
        r11.setMaxHeight(CommonExtensionsKt.d(220).intValue());
        r11.setLayoutManager(new GridLayoutManager(r5, 4));
        r11.setAdapter(r10);
        r1.addView(r11, -1, -2);
        setContentView(r1);
        setBackgroundDrawable(new ColorDrawable(0));
        setOutsideTouchable(true);
        setFocusable(true);
    }

    private final List<com.yy.appbase.nation.a> d(List<com.yy.appbase.nation.a> r7, List<com.yy.appbase.nation.a> r8, boolean r9) {
        if (this.d == false) goto L11;
        if (r9 == true) goto L13;
        if (r8 == null) goto L7;
        Integer r10 = Integer.valueOf(r8.size());
    L9:
        if (CommonExtensionsKt.o(r10) <= 0) goto L13;
        r7.add(new com.yy.appbase.nation.a("more_btn", "", "", "", j0.h()));
        goto L13
    L7:
        r10 = null;
    L13:
        return r7;
    L11:
        if (r8 == null) goto L13;
        r7.addAll(r8);
        goto L13
    }

    public static /* synthetic */ void g(a r10, List r11, String r12, List r13, long r14, boolean r16, boolean r17, int r18, Object r19) {
        if ((r18 & 16) == 0) goto L5;
        boolean r8 = false;
    L7:
        if ((r18 & 32) == 0) goto L9;
        boolean r9 = false;
    L10:
        r10.f(r11, r12, r13, r14, r8, r9);
        return;
    L9:
        r9 = r17;
        goto L10
    L5:
        r8 = r16;
        goto L7
    }

    private final void h() {
        if (this.d == false) goto L5;
        MaxHeightRecyclerView r0 = this.c;
        int r1 = 220;
    L6:
        r0.setMaxHeight(CommonExtensionsKt.d(Integer.valueOf(r1)).intValue());
        return;
    L5:
        r0 = this.c;
        r1 = 297;
        goto L6
    }

    public final void a() {
        List<com.yy.appbase.nation.a> r1 = this.e;
        if (r1 == null) goto L6;
        g(this, r1, j, this.f, this.g, false, false, 48, null);
        return;
    }

    @NotNull
    public final f b() {
        return this.b;
    }

    @NotNull
    public final YYLinearLayout c() {
        return this.h;
    }

    @NotNull
    public final MaxHeightRecyclerView e() {
        return this.c;
    }

    public final void f(@NotNull List<com.yy.appbase.nation.a> r2, @NotNull String r3, @Nullable List<com.yy.appbase.nation.a> r4, long r5, boolean r7, boolean r8) {
        Intrinsics.checkNotNullParameter(r2, "countryCodes");
        Intrinsics.checkNotNullParameter(r3, "defaultGlobalFlag");
        this.d = r7;
        this.g = r5;
        j = r3;
        this.e = r2;
        this.f = r4;
        this.b.y(d(r.X0(r2), r4, r8));
        h();
        this.b.notifyDataSetChanged();
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(@Nullable View r1) {
        super.showAsDropDown(r1);
    }
}
