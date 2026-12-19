package com.yy.hiyo.channel.plugins.radio.debug;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class g extends ConstraintLayout {

    @NotNull
    private final Context a;

    @NotNull
    private final b b;

    @Nullable
    private l c;

    @Nullable
    private AbsChannelWindow d;

    @NotNull
    private List<com.yy.hiyo.channel.plugins.radio.debug.a> f;
    private RecyclerView g;
    private DebugInfoAdapter h;

    public static final class a extends l.f {
        final /* synthetic */ g a;

        a(g r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void N8(@Nullable l r1, boolean r2) {
            super.N8(r1, r2);
            this.a.getListener().j();
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void Yd(@Nullable l r1, boolean r2) {
            super.Yd(r1, r2);
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void o9(@Nullable l r1) {
            super.o9(r1);
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void t3(@Nullable l r1) {
            super.t3(r1);
        }
    }

    public g(@NotNull Context r2, @NotNull List<com.yy.hiyo.channel.plugins.radio.debug.a> r3, @NotNull b r4) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        Intrinsics.checkNotNullParameter(r3, "datas");
        Intrinsics.checkNotNullParameter(r4, "listener");
        super(r2);
        this.a = r2;
        this.b = r4;
        this.f = new ArrayList();
        View.inflate(getContext(), R.layout.layout_video_debug_info_dialog, this);
        r3(r3);
    }

    public static /* synthetic */ void p3(g r0) {
        t3(r0);
    }

    private final void r3(List<com.yy.hiyo.channel.plugins.radio.debug.a> r7) {
        this.f.clear();
        Iterator<T> r8 = r7.iterator();
    L4:
        if (r8.hasNext() == false) goto L6;
        this.f.add((com.yy.hiyo.channel.plugins.radio.debug.a) r8.next());
        goto L4
    L6:
        View r9 = findViewById(R.id.rcList);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.rcList)");
        RecyclerView r10 = (RecyclerView) r9;
        this.g = r10;
        DebugInfoAdapter r1 = null;
        if (r10 != null) goto L9;
        Intrinsics.x("mRecyclerView");
        r10 = null;
    L9:
        r10.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        this.h = new DebugInfoAdapter(this.f);
        RecyclerView r11 = this.g;
        if (r11 != null) goto L12;
        Intrinsics.x("mRecyclerView");
        r11 = null;
    L12:
        DebugInfoAdapter r0 = this.h;
        if (r0 != null) goto L15;
        Intrinsics.x("mAdapter");
        r0 = null;
    L15:
        r11.setAdapter(r0);
        DebugInfoAdapter r12 = this.h;
        if (r12 != null) goto L18;
        Intrinsics.x("mAdapter");
    L19:
        r1.notifyDataSetChanged();
        return;
    L18:
        r1 = r12;
        goto L19
    }

    private static final void t3(g r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        DebugInfoAdapter r2 = r1.h;
        if (r2 != null) goto L5;
        Intrinsics.x("mAdapter");
        r2 = null;
    L5:
        r2.notifyDataSetChanged();
    }

    public final void a0(@Nullable AbsChannelWindow r4) {
        this.d = r4;
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        r0.addRule(12);
        r0.bottomMargin = com.yy.appbase.f.f;
        if (this.c != null) goto L5;
        l r1 = new l(getContext());
        this.c = r1;
        Intrinsics.e(r1);
        l r2 = this.c;
        Intrinsics.e(r2);
        r1.setShowAnim(r2.createBottomShowAnimation());
        l r3 = this.c;
        Intrinsics.e(r3);
        l r5 = this.c;
        Intrinsics.e(r5);
        r3.setHideAnim(r5.createBottomHideAnimation());
        l r6 = this.c;
        Intrinsics.e(r6);
        r6.setListener(new a(this));
    L5:
        l r7 = this.c;
        Intrinsics.e(r7);
        r7.setContent(this, r0);
        if (r4 == null) goto L10;
        e0 r8 = r4.getPanelLayer();
        if (r8 == null) goto L10;
        r8.xc(this.c, true);
    L10:
        DebugInfoAdapter r9 = this.h;
        if (r9 != null) goto L13;
        Intrinsics.x("mAdapter");
        r9 = null;
    L13:
        r9.notifyDataSetChanged();
    }

    @NotNull
    public final b getListener() {
        return this.b;
    }

    @NotNull
    public final Context getMContext() {
        return this.a;
    }

    public final void s3(@NotNull List<com.yy.hiyo.channel.plugins.radio.debug.a> r3) {
        Intrinsics.checkNotNullParameter(r3, "datas");
        this.f.clear();
        Iterator<T> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        com.yy.hiyo.channel.plugins.radio.debug.a r0 = (com.yy.hiyo.channel.plugins.radio.debug.a) r4.next();
        this.f.add(r0);
        goto L4
    L6:
        u.W(new f(this));
    }
}
