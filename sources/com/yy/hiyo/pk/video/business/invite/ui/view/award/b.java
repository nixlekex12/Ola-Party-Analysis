package com.yy.hiyo.pk.video.business.invite.ui.view.award;

import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.pk.video.business.e;
import com.yy.hiyo.pk.video.data.entity.n;
import com.yy.weight.tablayout.AdaptiveSlidingTabLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class b implements AdaptiveSlidingTabLayout.a {

    @NotNull
    private final Function1<Integer, Unit> a;

    @Nullable
    private List<n> b;

    @NotNull
    private final Map<Integer, YYTextView> c;
    private int d;

    /* JADX WARN: Multi-variable type inference failed */
    public b(@NotNull Function1<? super Integer, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "onTabChangeListener");
        this.a = r2;
        this.c = new LinkedHashMap();
    }

    @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.a
    public void a(int r2, int r3) {
        this.a.invoke(Integer.valueOf(r2));
        int r4 = this.d;
        if (r4 < 0) goto L7;
        YYTextView r5 = this.c.get(Integer.valueOf(r4));
        if (r5 == null) goto L7;
        r5.setTextColor(x0.b(R.color.color_white_50));
        r5.setTypeface(Typeface.DEFAULT);
    L7:
        YYTextView r6 = this.c.get(Integer.valueOf(r2));
        if (r6 == null) goto L10;
        r6.setTextColor(x0.b(R.color.color_white));
        r6.setTypeface(Typeface.DEFAULT_BOLD);
    L10:
        this.d = r2;
    }

    @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.a
    public void b(int r1) {
        AdaptiveSlidingTabLayout.a.C2728a.a(this, r1);
    }

    @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.a
    @NotNull
    public View c(@NotNull ViewGroup r10, int r11) {
        Intrinsics.checkNotNullParameter(r10, "parent");
        List<n> r0 = this.b;
        if (r0 == null) goto L5;
        n r1 = (n) r.k0(r0, r11);
    L6:
        Map<Integer, YYTextView> r2 = this.c;
        Integer r3 = Integer.valueOf(r11);
        YYTextView r4 = r2.get(r3);
        if (r4 != null) goto L22;
        r4 = new YYTextView(r10.getContext());
        LinearLayout.LayoutParams r12 = new LinearLayout.LayoutParams(-2, -2);
        if (r11 != 0) goto L11;
        float r7 = 10;
    L12:
        int r8 = w0.d(r7);
        if (r11 == 0) goto L20;
        List<n> r9 = this.b;
        if (r9 == null) goto L17;
        int r13 = r9.size();
    L18:
        if (r11 != r13) goto L20;
        float r5 = 10;
    L21:
        r12.setMargins(r8, 0, w0.d(r5), 0);
        r12.gravity = 16;
        r4.setLayoutParams(r12);
        this.c.put(Integer.valueOf(r11), r4);
        r2.put(r3, r4);
        goto L22
    L17:
        r13 = -1;
    L20:
        r5 = (float) 12.5d;
        goto L21
    L11:
        r7 = (float) 12.5d;
    L22:
        YYTextView r6 = r4;
        r6.setTextSize(14.0f);
        r6.setTextColor(x0.b(R.color.color_white_50));
        if (r1 == null) goto L25;
        r6.setText(e.a.b((int) r1.b()));
    L25:
        return r6;
    L5:
        r1 = null;
        goto L6
    }

    public final void d(@NotNull List<n> r2) {
        Intrinsics.checkNotNullParameter(r2, "tabs");
        this.b = r2;
    }

    @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.a
    public void s0(@NotNull String r1) {
        AdaptiveSlidingTabLayout.a.C2728a.c(this, r1);
    }
}
