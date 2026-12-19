package com.yy.hiyo.channel.component.bottombar.v2.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.i;
import com.yy.base.logger.m;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b extends com.yy.appbase.ui.widget.banner.b<ActivityImageLayout> {

    @NotNull
    private final String b;

    @Nullable
    private List<? extends ActivityAction> c;

    @Nullable
    private ActivityImageLayout d;

    @Nullable
    private Function0<Unit> e;

    @NotNull
    private i<ActivityImageLayout> f;

    public b() {
        this.b = "ActivityImageBannerAdapter";
        this.f = new i();
    }

    @Override // com.yy.appbase.ui.widget.banner.b
    public /* bridge */ /* synthetic */ View b(Context r1, int r2) {
        return j(r1, r2);
    }

    @Override // com.yy.appbase.ui.widget.banner.b
    public int d() {
        List<? extends ActivityAction> r0 = this.c;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.size();
    }

    @Override // com.yy.appbase.ui.widget.banner.b
    public /* bridge */ /* synthetic */ void e(int r1, View r2) {
        n(r1, (ActivityImageLayout) r2);
    }

    @Nullable
    public ActivityImageLayout j(@NotNull Context r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        List<? extends ActivityAction> r0 = this.c;
        if (r0 != null) goto L6;
        return null;
    L6:
        ActivityAction r1 = r0.get(r5);
        ActivityImageLayout r2 = new ActivityImageLayout(r4);
        Function0<Unit> r6 = this.e;
        if (r6 == null) goto L9;
        r2.setMCountdownCompleteCallback(r6);
    L9:
        r2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        r2.setActivityAction(r1);
        this.f.l(r5, r2);
        return r2;
    }

    @Nullable
    public final ActivityImageLayout k() {
        return this.d;
    }

    @Nullable
    public final ActivityAction l(int r3) {
        if (r3 < 0) goto L13;
        List<? extends ActivityAction> r1 = this.c;
        if (r1 == null) goto L7;
        int r2 = r1.size();
    L8:
        if (r3 >= r2) goto L14;
        List<? extends ActivityAction> r4 = this.c;
        if (r4 != null) goto L12;
        return null;
    L12:
        return r4.get(r3);
    L14:
        return null;
    L7:
        r2 = 0;
        goto L8
    L13:
        return null;
    }

    @NotNull
    public final List<ActivityImageLayout> m() {
        ArrayList r0 = new ArrayList();
        int r1 = this.f.o();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        ActivityImageLayout r3 = this.f.p(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "mActivityViewList.valueAt(i)");
        r0.add(r3);
        r2 = r2 + 1;
        goto L3
    L5:
        return r0;
    }

    public void n(int r1, @NotNull ActivityImageLayout r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        r2.onPause();
    }

    public void o(int r1, @NotNull ActivityImageLayout r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        this.d = r2;
        r2.onResume();
    }

    public final void p(@Nullable List<? extends ActivityAction> r4, @NotNull Function0<Unit> r5) {
        Intrinsics.checkNotNullParameter(r5, "countdownCompleteCallback");
        String r0 = this.b;
        StringBuilder r1 = new StringBuilder();
        r1.append("updateData actionList: ");
        if (r4 == null) goto L5;
        Integer r2 = Integer.valueOf(r4.size());
    L6:
        r1.append(r2);
        m.b(r0, r1.toString(), new Object[0]);
        this.c = r4;
        this.e = r5;
        f();
        return;
    L5:
        r2 = null;
        goto L6
    }
}
