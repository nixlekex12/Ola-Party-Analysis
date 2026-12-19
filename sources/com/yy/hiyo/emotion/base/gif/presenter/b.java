package com.yy.hiyo.emotion.base.gif.presenter;

import com.huawei.hms.actions.SearchIntents;
import com.yy.base.g;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.emotion.base.gif.bean.GifSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends com.yy.hiyo.emotion.base.gif.presenter.a<com.yy.hiyo.emotion.base.gif.widget.c<b>> {

    public static final class a implements com.yy.hiyo.emotion.base.gif.provider.b<List<? extends GifSet>> {
        final /* synthetic */ boolean a;
        final /* synthetic */ b b;
        final /* synthetic */ boolean c;

        a(boolean r1, b r2, boolean r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.emotion.base.gif.provider.b
        public /* bridge */ /* synthetic */ void a(List<? extends GifSet> r1, String r2) {
            b(r1, r2);
        }

        public void b(@Nullable List<GifSet> r3, @Nullable String r4) {
            if (this.a == false) goto L5;
            this.b.c().setLoadingIndicator(false);
        L5:
            if (r3 == null) goto L9;
            if (r3.isEmpty() == true) goto L9;
        L11:
            Intrinsics.e(r3);
            if (r3.isEmpty() == false) goto L14;
            this.b.c().U();
            return;
        L14:
            this.b.a().addAll(r3);
            if (r4 == null) goto L17;
            this.b.j(r4);
        L17:
            this.b.c().T(this.b.a(), this.c);
            return;
        L9:
            if (this.b.a().isEmpty() == false) goto L11;
            this.b.c().S(2);
        }

        @Override // com.yy.hiyo.emotion.base.gif.provider.b
        public void onFailed(int r2, @Nullable String r3) {
            if (this.a == false) goto L6;
            this.b.c().setLoadingIndicator(false);
        L6:
            if (g.f == false) goto L8;
            ToastUtils.q(g.b, r3, 1);
        L8:
            this.b.c().S(3);
        }
    }

    public b(@NotNull com.yy.hiyo.emotion.base.gif.provider.a r2, @NotNull com.yy.hiyo.emotion.base.gif.widget.c<b> r3) {
        Intrinsics.checkNotNullParameter(r2, "provider");
        Intrinsics.checkNotNullParameter(r3, "gifView");
        super(r2, r3);
    }

    private final void m(String r4, int r5, boolean r6, boolean r7) {
        if (com.yy.base.utils.network.g.N(g.b) == true) goto L6;
        c().S(1);
        return;
    L6:
        if (r7 == false) goto L8;
        c().setLoadingIndicator(true);
    L8:
        if (r6 == false) goto L10;
        g();
    L10:
        f().a(r5, e(), r4, new a(r7, this, r6));
    }

    public void l(@NotNull String r4, int r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r4, SearchIntents.EXTRA_QUERY);
        boolean r0 = true;
        if (r6 == false) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r6 == false) goto L11;
    L16:
        m(r4, r5, r2, r0);
        i(false);
        return;
    L11:
        if (b() == true) goto L16;
        if (a().isEmpty() == true) goto L16;
        r0 = false;
        goto L16
    L5:
        if (b() == true) goto L8;
        r2 = false;
        goto L9
    }

    public void n(@NotNull String r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, SearchIntents.EXTRA_QUERY);
        l(r2, d(), r3);
    }
}
