package com.yy.hiyo.newchannellist.v5.listui.cover.mediaguide;

import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.hiyo.newchannellist.m;
import com.yy.hiyo.newchannellist.v5.listui.holder.o;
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

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class d implements com.yy.hiyo.newchannellist.v5.listui.cover.a {

    @NotNull
    private final LiveMediaHandler a;

    public d(@NotNull LiveMediaHandler r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.a = r2;
    }

    private final Pair<Integer, com.yy.hiyo.newchannellist.data.b> d(int r7, int r8, List<? extends Object> r9) {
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
        com.yy.hiyo.newchannellist.data.b r1 = null;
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
        if ((r6 instanceof com.yy.hiyo.newchannellist.data.b) == false) goto L23;
        r1 = (com.yy.hiyo.newchannellist.data.b) r6;
    L23:
        if (r1 == null) goto L29;
        String r12 = r1.d();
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
        if ((r9.get(((Number) r10.get(r14)).intValue()) instanceof m) == false) goto L55;
        Object r18 = r10.get(r14);
        Object r19 = r9.get(((Number) r10.get(r14)).intValue());
        Intrinsics.f(r19, "null cannot be cast to non-null type com.yy.hiyo.newchannellist.data.ILiveData");
        return new Pair(r18, (com.yy.hiyo.newchannellist.data.b) r19);
    L49:
        r2 = false;
    L55:
        com.yy.base.logger.m.l("MediaPreviewFilter", "getRandomData return null", new Object[0]);
        return null;
    L41:
        if (r14 >= r10.size()) goto L43;
        r15 = true;
        goto L44
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.cover.a
    public void a() {
        this.a.y();
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.cover.a
    public void b() {
        this.a.B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.newchannellist.v5.listui.cover.a
    public void c(int r2, int r3, @NotNull f r4, @NotNull RecyclerView r5) {
        Intrinsics.checkNotNullParameter(r4, "adapter");
        Intrinsics.checkNotNullParameter(r5, "recyclerView");
        List<?> r6 = r4.s();
        Intrinsics.checkNotNullExpressionValue(r6, "adapter.items");
        Pair<Integer, com.yy.hiyo.newchannellist.data.b> r7 = d(r2, r3, r6);
        if (r7 == null) goto L13;
        RecyclerView.a0 r8 = r5.findViewHolderForAdapterPosition(r7.getFirst().intValue());
        if ((r8 instanceof o) == true) goto L7;
        return;
    L7:
        VideoContainerView r9 = (VideoContainerView) ((o) r8).itemView.findViewById(R.id.mPlayerContainer);
        if (r9 == null) goto L14;
        com.yy.hiyo.newchannellist.data.b r10 = r7.getSecond();
        if (r10 == null) goto L15;
        this.a.D(r10, r9);
        return;
    L15:
        return;
    L14:
        return;
    }
}
