package com.yy.hiyo.channel.component.familygroup;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.channel.base.bean.f1;
import com.yy.hiyo.channel.databinding.a0;
import com.yy.hiyo.channel.plugins.general.party.main.q;
import com.yy.hiyo.channel.plugins.general.party.main.r;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class LivingFamilyChannelWindow extends DefaultWindow {

    @NotNull
    private final g0 a;

    @NotNull
    private final a0 b;

    @NotNull
    private final List<f1> c;

    @NotNull
    private final q d;

    public static final class a implements q.k {
        final /* synthetic */ LivingFamilyChannelWindow a;

        a(LivingFamilyChannelWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.general.party.main.q.k
        public void K() {
        }

        @Override // com.yy.hiyo.channel.plugins.general.party.main.q.k
        public void a(@NotNull f1 r2) {
            Intrinsics.checkNotNullParameter(r2, "bean");
        }

        @Override // com.yy.hiyo.channel.plugins.general.party.main.q.k
        public void b(@NotNull f1 r3) {
            Intrinsics.checkNotNullParameter(r3, "bean");
            g0 r0 = this.a.getUicallback();
            if ((r0 instanceof k) == false) goto L5;
            k r1 = (k) r0;
        L6:
            if (r1 == null) goto L9;
            r1.s4(r3);
            return;
        L9:
            return;
        L5:
            r1 = null;
            goto L6
        }
    }

    public LivingFamilyChannelWindow(@NotNull Context r7, @NotNull g0 r8) {
        Intrinsics.checkNotNullParameter(r7, "ctx");
        Intrinsics.checkNotNullParameter(r8, "uicallback");
        super(r7, r8, "LivingFamilyChannelWindow");
        this.a = r8;
        ViewGroup r9 = getBaseLayer();
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        boolean r2 = true;
        LayoutInflater r4 = LayoutInflater.from(r1);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r4, "from(context)");     // Catch: Exception -> L9
        if (r9 == null) goto L6;
        boolean r5 = true;
    L7:
        a0 r10 = a0.c(r4, r9, r5);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(baseLayer…erLivingBinding::inflate)");
        this.b = r10;
        ArrayList r0 = new ArrayList();
        this.c = r0;
        q r3 = new q(r7, r0);
        this.d = r3;
        r10.b.setOnClickListener(new l(this));
        r10.c.setLayoutManager(new LinearLayoutManager(r7));
        r10.c.addItemDecoration(new r());
        r10.c.setAdapter(r3);
        r3.L(new a(this));
        return;
    L6:
        r5 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r1, e);
        LayoutInflater r6 = LayoutInflater.from(r1);
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");
        if (r9 != null) goto L14;
        r2 = false;
    L14:
        r10 = a0.c(r6, r9, r2);
        goto L15
    }

    public static /* synthetic */ void uc(LivingFamilyChannelWindow r0, View r1) {
        wc(r0, r1);
    }

    private static final void wc(LivingFamilyChannelWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        g0 r2 = r0.a;
        if ((r2 instanceof k) == false) goto L5;
        k r3 = (k) r2;
    L6:
        if (r3 == null) goto L9;
        r3.onBack();
        return;
    L9:
        return;
    L5:
        r3 = null;
        goto L6
    }

    @NotNull
    public final g0 getUicallback() {
        return this.a;
    }

    public final void xc(@NotNull List<f1> r2) {
        Intrinsics.checkNotNullParameter(r2, "mDatas");
        this.c.clear();
        this.c.addAll(r2);
        this.d.notifyDataSetChanged();
    }
}
