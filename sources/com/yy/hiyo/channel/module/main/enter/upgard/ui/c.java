package com.yy.hiyo.channel.module.main.enter.upgard.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.util.x;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends RecyclerView.Adapter<o> {

    @NotNull
    private final List<com.yy.hiyo.channel.module.main.enter.upgard.bean.a> i;

    @NotNull
    private final Set<String> j;

    @Nullable
    private a k;

    @Nullable
    private b l;

    public interface a {
        void a(@NotNull String r1);
    }

    public interface b {
        void g0(@NotNull List<String> r1);
    }

    public c() {
        this.i = new ArrayList();
        this.j = new HashSet();
    }

    public static /* synthetic */ void r(c r0, com.yy.hiyo.channel.module.main.enter.upgard.bean.a r1, View r2) {
        v(r0, r1, r2);
    }

    public static /* synthetic */ void s(o r0, c r1, com.yy.hiyo.channel.module.main.enter.upgard.bean.a r2, View r3) {
        u(r0, r1, r2, r3);
    }

    private static final void u(o r2, c r3, com.yy.hiyo.channel.module.main.enter.upgard.bean.a r4, View r5) {
        Intrinsics.checkNotNullParameter(r2, "$holder");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$data");
        RecycleImageView r6 = r2.t();
        if (r6 == null) goto L5;
        Object r7 = r6.getTag();
    L7:
        if (r7 != null) goto L17;
        RecycleImageView r8 = r2.t();
        if (r8 == null) goto L11;
        r8.setImageResource(R.drawable.bg_channel_setting);
    L11:
        RecycleImageView r9 = r2.t();
        if (r9 == null) goto L15;
        r9.setTag(Boolean.FALSE);
    L15:
        r3.j.remove(r4.a());
    L32:
        b r10 = r3.l;
        if (r10 == null) goto L36;
        r10.g0(r.X0(r3.j));
        return;
    L36:
        return;
    L17:
        if ((r7 instanceof Boolean) == false) goto L32;
        Boolean r11 = (Boolean) r7;
        if (r11.booleanValue() == true) goto L24;
        RecycleImageView r0 = r2.t();
        if (r0 == null) goto L23;
        r0.setImageResource(R.drawable.bbs_icon_tag_selected);
    L23:
        r3.j.add(r4.a());
    L28:
        RecycleImageView r12 = r2.t();
        if (r12 == null) goto L32;
        r12.setTag(Boolean.valueOf(!r11.booleanValue()));
        goto L32
    L24:
        RecycleImageView r1 = r2.t();
        if (r1 == null) goto L27;
        r1.setImageResource(R.drawable.bg_channel_setting);
    L27:
        r3.j.remove(r4.a());
        goto L28
    L5:
        r7 = null;
        goto L7
    }

    private static final void v(c r0, com.yy.hiyo.channel.module.main.enter.upgard.bean.a r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        a r3 = r0.k;
        if (r3 == null) goto L6;
        r3.a(r1.a());
        return;
    }

    @NotNull
    public final List<String> getData() {
        return r.X0(this.j);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
        t((o) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
        return w(r1, r2);
    }

    public final void setData(@NotNull List<com.yy.hiyo.channel.module.main.enter.upgard.bean.a> r3) {
        Intrinsics.checkNotNullParameter(r3, "mutableList");
        this.i.clear();
        this.i.addAll(r3);
        Iterator<com.yy.hiyo.channel.module.main.enter.upgard.bean.a> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        com.yy.hiyo.channel.module.main.enter.upgard.bean.a r0 = r4.next();
        this.j.add(r0.a());
        goto L4
    }

    public void t(@NotNull final o r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "holder");
        final com.yy.hiyo.channel.module.main.enter.upgard.bean.a r6 = this.i.get(r5);
        YYTextView r0 = r4.getTvTitle();
        if (r0 == null) goto L7;
        r0.setText(x.b(r6.b(), 15));
    L7:
        if (r6.d() == false) goto L11;
        RecycleImageView r1 = r4.s();
        if (r1 == null) goto L15;
        com.yy.weight.extensions.k.Y(r1);
    L15:
        if (r6.e() == false) goto L19;
        RecycleImageView r2 = r4.t();
        if (r2 == null) goto L23;
        int r3 = R.drawable.bbs_icon_tag_selected;
    L22:
        r2.setImageResource(r3);
    L23:
        RecycleImageView r7 = r4.t();
        if (r7 == null) goto L26;
        r7.setOnClickListener(new com.yy.hiyo.channel.module.main.enter.upgard.ui.a(r4, this, r6));
    L26:
        YYTextView r8 = r4.u();
        if (r8 == null) goto L30;
        r8.setTypeface(FontUtils.b(FontUtils.FontType.HagoNumber));
    L30:
        YYTextView r9 = r4.u();
        if (r9 == null) goto L33;
        r9.setOnClickListener(new com.yy.hiyo.channel.module.main.enter.upgard.ui.b(this, r6));
    L33:
        YYTextView r10 = r4.u();
        if (r10 == null) goto L37;
        r10.setText(String.valueOf(r6.c()));
    L37:
        com.yy.hiyo.channel.utils.g.a(r4.t(), w0.d(20.0f));
        return;
    L19:
        r2 = r4.t();
        if (r2 == null) goto L23;
        r3 = R.drawable.bg_channel_setting;
        goto L22
    L11:
        RecycleImageView r11 = r4.s();
        if (r11 == null) goto L15;
        com.yy.weight.extensions.k.E(r11);
        goto L15
    }

    @NotNull
    public o w(@NotNull ViewGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        View r5 = LayoutInflater.from(r3.getContext()).inflate(R.layout.item_upgard_layout, r3, false);
        Intrinsics.checkNotNullExpressionValue(r5, "view");
        return new o(r5);
    }

    public final void x(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.k = r2;
    }

    public final void y(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.l = r2;
    }
}
