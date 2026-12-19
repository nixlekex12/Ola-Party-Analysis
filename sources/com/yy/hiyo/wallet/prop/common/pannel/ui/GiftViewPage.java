package com.yy.hiyo.wallet.prop.common.pannel.ui;

import android.content.Context;
import android.util.AttributeSet;
import androidx.viewpager.widget.ViewPager;
import com.yy.appbase.data.o;
import com.yy.weight.viewpager.YYViewPager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class GiftViewPage extends YYViewPager {

    @Nullable
    private com.yy.appbase.ui.adapter.c k;
    private int l;

    @Nullable
    private ArrayList<a> m;

    public interface a {
        void a(@NotNull o r1, int r2);
    }

    @SourceDebugExtension
    public static final class b extends ViewPager.SimpleOnPageChangeListener {
        final /* synthetic */ GiftViewPage a;

        b(GiftViewPage r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r4) {
            com.yy.appbase.ui.adapter.c r0 = GiftViewPage.r(this.a);
            Intrinsics.e(r0);
            o r1 = r0.c().get(r4);
            com.yy.hiyo.wallet.prop.gift.statis.a.L(r1.a());
            ArrayList r2 = GiftViewPage.q(this.a);
            if (r2 == null) goto L8;
            Iterator r3 = r2.iterator();
        L6:
            if (r3.hasNext() == false) goto L8;
            ((a) r3.next()).a(r1, r4);
        L8:
            GiftViewPage.s(this.a, r4);
        }
    }

    public GiftViewPage(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attributeSet");
        super(r2, r3);
        setOpenPageVisibilityOpt(false);
    }

    public static final /* synthetic */ ArrayList q(GiftViewPage r0) {
        return r0.m;
    }

    public static final /* synthetic */ com.yy.appbase.ui.adapter.c r(GiftViewPage r0) {
        return r0.k;
    }

    public static final /* synthetic */ void s(GiftViewPage r0, int r1) {
        r0.l = r1;
    }

    @Override // com.yy.weight.viewpager.YYViewPager, com.yy.weight.viewpager.ViewPagerFixed, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setAdapter(@NotNull com.yy.appbase.ui.adapter.c r2) {
        Intrinsics.checkNotNullParameter(r2, "adapter");
        super.setAdapter(r2);
        this.k = r2;
        addOnPageChangeListener(new b(this));
    }

    public final void t(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        if (this.m != null) goto L5;
        this.m = new ArrayList();
    L5:
        ArrayList<a> r0 = this.m;
        if (r0 == null) goto L9;
        r0.add(r2);
        return;
    }

    public final void u(int r4) {
        com.yy.appbase.ui.adapter.c r0 = this.k;
        if (r0 == null) goto L19;
        if (r0 == null) goto L8;
        List<o> r1 = r0.c();
        if (r1 == null) goto L8;
        int r2 = r1.size();
    L9:
        if (r2 <= r4) goto L23;
        com.yy.appbase.ui.adapter.c r3 = this.k;
        Intrinsics.e(r3);
        if ((!r3.c().isEmpty()) == false) goto L21;
        ArrayList<a> r5 = this.m;
        if (r5 == null) goto L22;
        Iterator<T> r6 = r5.iterator();
    L17:
        if (r6.hasNext() == false) goto L24;
        a r7 = (a) r6.next();
        com.yy.appbase.ui.adapter.c r8 = this.k;
        Intrinsics.e(r8);
        r7.a(r8.c().get(r4), r4);
        goto L17
    L24:
        return;
    L22:
        return;
    L21:
        return;
    L23:
        return;
    L8:
        r2 = 0;
        goto L9
    }
}
