package com.yy.hiyo.newchannellist.v5.listui.cover.svgaCover;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.framework.core.ui.svga.i;
import com.yy.hiyo.newchannellist.v5.listui.holder.PartyItemHolder;
import com.yy.hiyo.newchannellist.z;
import com.yy.weight.extensions.k;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class a implements com.yy.hiyo.newchannellist.v5.listui.cover.a {

    @Nullable
    private WeakReference<YYSvgaImageView> a;

    @Nullable
    private WeakReference<View> b;

    public a() {
    }

    private final Pair<Integer, z> d(int r7, int r8, List<? extends Object> r9) {
        LinkedHashSet r0 = new LinkedHashSet();
        if (r7 < 0) goto L10;
        if (r8 < 0) goto L10;
        if (r8 < r7) goto L10;
        if (r7 > r8) goto L10;
    L7:
        r0.add(Integer.valueOf(r7));
        if (r7 == r8) goto L10;
        r7 = r7 + 1;
    L10:
        ArrayList r10 = new ArrayList();
        Iterator r11 = r0.iterator();
    L11:
        z r1 = null;
        boolean r2 = true;
        if (r11.hasNext() == false) goto L36;
        Object r3 = r11.next();
        int r4 = ((Number) r3).intValue();
        if (r4 >= 0) goto L16;
    L18:
        boolean r5 = false;
    L19:
        if (r5 == false) goto L32;
        Object r6 = r9.get(r4);
        if ((r6 instanceof z) == false) goto L23;
        r1 = (z) r6;
    L23:
        if (r1 == null) goto L29;
        String r12 = r1.G();
        if (r12 == null) goto L29;
        if (r12.length() <= 0) goto L29;
        boolean r13 = true;
    L30:
        if (r13 == false) goto L32;
    L33:
        if (r2 == false) goto L11;
        r10.add(r3);
    L29:
        r13 = false;
    L32:
        r2 = false;
        goto L33
    L16:
        if (r4 >= r9.size()) goto L18;
        r5 = true;
        goto L19
    L36:
        if (r10.isEmpty() == false) goto L38;
        return null;
    L38:
        int r14 = Random.Default.nextInt(r10.size());
        if (r14 >= 0) goto L41;
    L43:
        boolean r15 = false;
    L44:
        if (r15 == false) goto L55;
        int r16 = r9.size();
        int r17 = ((Number) r10.get(r14)).intValue();
        if (r17 < 0) goto L49;
        if (r17 >= r16) goto L49;
    L50:
        if (r2 == false) goto L55;
        if ((r9.get(((Number) r10.get(r14)).intValue()) instanceof z) == false) goto L55;
        Object r18 = r10.get(r14);
        Object r19 = r9.get(((Number) r10.get(r14)).intValue());
        Intrinsics.f(r19, "null cannot be cast to non-null type com.yy.hiyo.newchannellist.PartyItem");
        return new Pair(r18, (z) r19);
    L49:
        r2 = false;
    L55:
        m.l("SvgaCoverFilter", "getRandomData return null", new Object[0]);
        return null;
    L41:
        if (r14 >= r10.size()) goto L43;
        r15 = true;
        goto L44
    }

    private final void e(z r3, YYSvgaImageView r4, View r5) {
        WeakReference<YYSvgaImageView> r0 = this.a;
        if (r0 == null) goto L5;
        YYSvgaImageView r1 = r0.get();
    L7:
        if (Intrinsics.c(r4, r1) == true) goto L34;
        WeakReference<YYSvgaImageView> r2 = this.a;
        if (r2 == null) goto L13;
        YYSvgaImageView r6 = r2.get();
        if (r6 == null) goto L13;
        r6.J(false);
    L13:
        WeakReference<YYSvgaImageView> r7 = this.a;
        if (r7 == null) goto L18;
        YYSvgaImageView r8 = r7.get();
        if (r8 == null) goto L18;
        k.E(r8);
    L18:
        WeakReference<View> r9 = this.b;
        if (r9 == null) goto L23;
        View r10 = r9.get();
        if (r10 == null) goto L23;
        k.E(r10);
    L23:
        this.a = new WeakReference(r4);
        this.b = new WeakReference(r5);
        WeakReference<YYSvgaImageView> r11 = this.a;
        if (r11 == null) goto L35;
        YYSvgaImageView r12 = r11.get();
        if (r12 == null) goto L36;
        k.Y(r12);
        WeakReference<View> r13 = this.b;
        if (r13 == null) goto L32;
        View r14 = r13.get();
        if (r14 == null) goto L32;
        Intrinsics.checkNotNullExpressionValue(r14, "get()");
        k.Y(r14);
    L32:
        i.m(r12, r3.G(), true);
        return;
    L36:
        return;
    L35:
        return;
    L34:
        return;
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.cover.a
    public void a() {
        WeakReference<YYSvgaImageView> r0 = this.a;
        if (r0 == null) goto L7;
        YYSvgaImageView r1 = r0.get();
        if (r1 == null) goto L7;
        r1.I();
    L7:
        WeakReference<YYSvgaImageView> r2 = this.a;
        if (r2 == null) goto L12;
        YYSvgaImageView r3 = r2.get();
        if (r3 == null) goto L12;
        k.E(r3);
    L12:
        WeakReference<View> r4 = this.b;
        if (r4 == null) goto L17;
        View r5 = r4.get();
        if (r5 == null) goto L17;
        k.E(r5);
    L17:
        this.a = null;
        this.b = null;
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.cover.a
    public void b() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.newchannellist.v5.listui.cover.a
    public void c(int r2, int r3, @NotNull f r4, @NotNull RecyclerView r5) {
        Intrinsics.checkNotNullParameter(r4, "adapter");
        Intrinsics.checkNotNullParameter(r5, "recyclerView");
        List<?> r6 = r4.s();
        Intrinsics.checkNotNullExpressionValue(r6, "adapter.items");
        Pair<Integer, z> r7 = d(r2, r3, r6);
        if (r7 == null) goto L13;
        RecyclerView.a0 r8 = r5.findViewHolderForAdapterPosition(r7.getFirst().intValue());
        if ((r8 instanceof PartyItemHolder) == true) goto L7;
        return;
    L7:
        PartyItemHolder r9 = (PartyItemHolder) r8;
        YYSvgaImageView r10 = (YYSvgaImageView) r9.itemView.findViewById(R.id.coverSvga);
        View r11 = r9.itemView.findViewById(R.id.multipleCoverContainer);
        if (r10 == null) goto L14;
        z r12 = r7.getSecond();
        if (r12 == null) goto L15;
        Intrinsics.checkNotNullExpressionValue(r11, "svgaContainer");
        e(r12, r10, r11);
        return;
    L15:
        return;
    L14:
        return;
    }
}
