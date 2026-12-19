package com.yy.hiyo.channel.module.recommend.videoguide;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.abtest.i;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.recommend.bean.p;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.module.recommend.base.bean.y0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class e extends RecyclerView.q {

    @NotNull
    public static final a f = null;

    @Nullable
    private final b a;

    @Nullable
    private i b;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.v2.base.a c;
    private boolean d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public e(@Nullable b r2, @Nullable i r3, @NotNull com.yy.hiyo.channel.module.recommend.v2.base.a r4) {
        Intrinsics.checkNotNullParameter(r4, "tabPageCallback");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = true;
        com.yy.appbase.unifyconfig.config.a r5 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        if ((r5 instanceof q2) == false) goto L6;
        this.d = ((q2) r5).a().U1;
        return;
    }

    private final Pair<Integer, y0> d(int r9, int r10, List<? extends Object> r11) {
        LinkedHashMap r0 = new LinkedHashMap();
        ArrayList r1 = new ArrayList();
        Iterator<T> r12 = r11.iterator();
        boolean r2 = false;
        int r3 = 0;
    L3:
        boolean r5 = true;
        if (r12.hasNext() == false) goto L23;
        Object r4 = r12.next();
        int r6 = r3 + 1;
        if (r3 >= 0) goto L8;
        r.v();
    L8:
        if (r9 > r3) goto L11;
        if (r3 > r10) goto L11;
    L12:
        if (r5 == false) goto L22;
        if ((r4 instanceof y0) == false) goto L22;
        y0 r7 = (y0) r4;
        if (e(r7) == false) goto L22;
        if (r7.d() == true) goto L20;
        r0.put(Integer.valueOf(r3), r4);
        r1.add(Integer.valueOf(r3));
        goto L22
    L20:
        return new Pair(Integer.valueOf(r3 - r9), r4);
    L22:
        r3 = r6;
    L11:
        r5 = false;
        goto L12
    L23:
        int r13 = r1.size();
        double r8 = Math.random();
        if (r13 > 4) goto L26;
        int r14 = (int) (r8 * ((double) r13));
    L27:
        if (r14 < 0) goto L30;
        if (r14 >= r13) goto L30;
        r2 = true;
    L30:
        if (r2 == true) goto L32;
        return null;
    L32:
        return new Pair(Integer.valueOf(((Number) r1.get(r14)).intValue() - r9), r0.get(r1.get(r14)));
    L26:
        r14 = ((int) (r8 * ((double) (r13 - 4)))) + 2;
        goto L27
    }

    private final boolean e(y0 r3) {
        if (Intrinsics.c(com.yy.appbase.abtest.newab.a.f, this.b) == true) goto L7;
        if (Intrinsics.c(com.yy.appbase.abtest.newab.a.h, this.b) == true) goto L7;
    L16:
        if (Intrinsics.c(com.yy.appbase.abtest.newab.a.d, this.b) == true) goto L20;
        if (Intrinsics.c(com.yy.appbase.abtest.newab.a.g, this.b) == true) goto L20;
    L22:
        return false;
    L20:
        if (CommonExtensionsKt.k(r3.c()) == false) goto L22;
    L21:
        return true;
    L7:
        if (CommonExtensionsKt.k(r3.getMiddlewareInfo()) == false) goto L16;
        boolean r0 = this.d;
        if (r0 == true) goto L21;
        if (r0 == true) goto L16;
        if (r3.isVideoPkConnected() == true) goto L16;
        if (r3.isUserLinkMic() == false) goto L21;
        goto L21
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onScrollStateChanged(@NotNull RecyclerView r6, int r7) {
        Intrinsics.checkNotNullParameter(r6, "recyclerView");
        super.onScrollStateChanged(r6, r7);
        p r0 = this.c.getTab();
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L38;
        b r3 = this.a;
        if (r3 == null) goto L46;
        if (r7 == 0) goto L17;
        if (r7 != 1) goto L47;
        r3.b();
        return;
    L47:
        return;
    L17:
        if ((r6.getLayoutManager() instanceof LinearLayoutManager) == false) goto L40;
        RecyclerView.m r8 = r6.getLayoutManager();
        Intrinsics.f(r8, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        LinearLayoutManager r9 = (LinearLayoutManager) r8;
        int r4 = r9.findFirstVisibleItemPosition();
        int r5 = r9.findLastVisibleItemPosition();
        me.drakeet.multitype.f r10 = (me.drakeet.multitype.f) r6.getAdapter();
        if (r10 != null) goto L21;
        return;
    L21:
        if (com.yy.base.utils.r.f(r10.s()) == true) goto L42;
        List<?> r11 = r10.s();
        Intrinsics.checkNotNullExpressionValue(r11, "adapter.items");
        Pair<Integer, y0> r12 = d(r4, r5, r.U0(r11));
        if (r12 == null) goto L43;
        View r13 = r9.getChildAt(r12.getFirst().intValue());
        if (r13 == null) goto L27;
        GuideContainerView r14 = (GuideContainerView) r13.findViewById(R.id.videoGuide);
    L28:
        StringBuilder r15 = new StringBuilder();
        r15.append("onScrollStateChanged ");
        if (r14 == null) goto L32;
        r1 = false;
    L32:
        r15.append(r1);
        m.b("ScrollerListener", r15.toString(), new Object[0]);
        if (r14 == null) goto L44;
        y0 r16 = r12.getSecond();
        if (r16 == null) goto L45;
        this.a.c(r16, r14);
        return;
    L45:
        return;
    L44:
        return;
    L27:
        r14 = null;
        goto L28
    L43:
        return;
    L42:
        return;
    L40:
        return;
    L46:
        return;
    L38:
        return;
    L5:
        if (r0.f() != true) goto L7;
        r2 = true;
        goto L8
    }
}
