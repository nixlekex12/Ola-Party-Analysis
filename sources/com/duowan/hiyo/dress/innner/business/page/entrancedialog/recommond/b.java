package com.duowan.hiyo.dress.innner.business.page.entrancedialog.recommond;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.ui.dialog.frame.e;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.framework.core.ui.dialog.frame.g;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements f {

    @NotNull
    private final Context a;

    @NotNull
    private final List<c> b;
    private final boolean c;

    @Nullable
    private DressRecommendView d;

    @Nullable
    private Function1<? super Integer, Unit> f;

    public b(@NotNull Context r2, @NotNull List<c> r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public /* synthetic */ b(Context r1, List r2, boolean r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = true;
    L5:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void a(b r0, DialogInterface r1) {
        b(r0, r1);
    }

    private static final void b(b r1, DialogInterface r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Function1<? super Integer, Unit> r3 = r1.f;
        if (r3 == null) goto L5;
        r3.invoke(0);
    L5:
        DressRecommendView r4 = r1.d;
        if (r4 == null) goto L9;
        r4.setListener(null);
    L9:
        r1.f = null;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        e.a(this, r1);
    }

    public final void c(@Nullable Function1<? super Integer, Unit> r1) {
        this.f = r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return g.t1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r5) {
        DressRecommendView r0 = new DressRecommendView(this.a, null, 2, null);
        this.d = r0;
        Intrinsics.e(r0);
        r0.gc(this.b, this.c);
        DressRecommendView r1 = this.d;
        Intrinsics.e(r1);
        r1.setListener(this.f);
        if (r5 == null) goto L6;
        r5.setCancelable(true);
        r5.setCanceledOnTouchOutside(true);
        DressRecommendView r2 = this.d;
        Intrinsics.e(r2);
        r5.setContentView(r2, new ViewGroup.LayoutParams(-1, -1));
        r5.setOnDismissListener(new a(this));
        return;
    }
}
