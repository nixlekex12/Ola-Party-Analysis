package com.yy.hiyo.channel.module.recommend.v3.ui.follow;

import android.view.View;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.hiyo.channel.module.recommend.base.bean.a0;
import com.yy.hiyo.channel.module.recommend.v2.common.q0;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class k extends YYLinearLayout implements com.yy.appbase.common.helper.c {

    @NotNull
    private final com.yy.appbase.common.event.c a;

    @NotNull
    private final List<com.yy.hiyo.channel.module.recommend.base.bean.i> b;

    @NotNull
    private final me.drakeet.multitype.f c;

    @NotNull
    private final com.yy.appbase.common.helper.f d;
    private boolean f;

    @NotNull
    private final kotlin.j g;

    private final NewFollowingModuleView$mAnimatingTask$2.a getMAnimatingTask() {
        return (NewFollowingModuleView$mAnimatingTask$2.a) this.g.getValue();
    }

    public static final /* synthetic */ void r(k r0) {
        r0.u();
    }

    public static final /* synthetic */ boolean s(k r0) {
        return r0.f;
    }

    private final void setFollowsWithAnim(List<com.yy.hiyo.channel.module.recommend.base.bean.i> r4) {
        androidx.recyclerview.widget.h.e r0 = androidx.recyclerview.widget.h.c(new i(this.b, r4), false);
        Intrinsics.checkNotNullExpressionValue(r0, "calculateDiff(\n         …ck(follows, list), false)");
        r0.c(this.c);
        this.c.notifyItemChanged(0);
        this.b.clear();
        this.b.addAll(r4);
    }

    private final void u() {
        throw null;
    }

    @Override // com.yy.appbase.common.helper.c
    public void E3(int r4, @NotNull com.yy.appbase.common.helper.i r5) {
        Intrinsics.checkNotNullParameter(r5, "info");
        boolean r6 = false;
        if (r4 >= 0) goto L5;
    L7:
        if (r6 == true) goto L9;
        return;
    L9:
        com.yy.hiyo.channel.module.recommend.base.bean.i r7 = this.b.get(r4);
        com.yy.appbase.common.event.b r0 = this.a.getEventHandler();
        if (r0 == null) goto L13;
        q0 r1 = new q0(r7);
        a0 r8 = new a0();
        r8.e(-1);
        r8.f(-1);
        r8.d(r4);
        r1.e(r8);
        com.yy.appbase.common.event.b.a.a(r0, r1, null, 2, null);
        return;
    L13:
        return;
    L5:
        if (r4 > r.o(this.b)) goto L7;
        r6 = true;
        goto L7
    }

    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void setFollows(@NotNull List<com.yy.hiyo.channel.module.recommend.base.bean.i> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.b.clear();
        this.b.addAll(r2);
        this.c.notifyDataSetChanged();
        this.d.r();
    }

    public void setVisible(boolean r1) {
        if (r1 == false) goto L4;
        int r2 = 0;
    L5:
        setVisibility(r2);
        return;
    L4:
        r2 = 8;
        goto L5
    }
}
