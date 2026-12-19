package com.yy.hiyo.channel.component.textgroup.gameplay.tabteamup;

import android.content.Context;
import android.view.LayoutInflater;
import androidx.recyclerview.widget.GridLayoutManager;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.framework.extension.c;
import com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.bean.a;
import com.yy.hiyo.channel.databinding.s4;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class TeamUpGamePanel extends YYConstraintLayout {

    @NotNull
    private final s4 d;

    @NotNull
    private final j f;

    @Nullable
    private Function1<? super a, Unit> g;

    public TeamUpGamePanel(@NotNull Context r4, @Nullable Function1<? super a, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        s4 r7 = s4.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…mUpPanelBinding::inflate)");
        this.d = r7;
        this.f = k.b(TeamUpGamePanel$adapter$2.INSTANCE);
        this.g = r5;
        GridLayoutManager r8 = new GridLayoutManager(getContext(), 4);
        r7.b.setLayoutManager(r8);
        r3();
        return;
    L5:
        e = move-exception;
        c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = s4.b(r9, this);
        goto L7
    }

    private final f getAdapter() {
        return (f) this.f.getValue();
    }

    private final void r3() {
        getAdapter().w(a.class, new TeamUpGamePanel$initAdapter$1(this));
        this.d.b.setAdapter(getAdapter());
    }

    @Nullable
    public final Function1<a, Unit> getPanelCallback() {
        return this.g;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void s3(@NotNull ArrayList<a> r2) {
        Intrinsics.checkNotNullParameter(r2, "infoList");
        getAdapter().y(r2);
        getAdapter().notifyDataSetChanged();
    }

    public final void setPanelCallback(@Nullable Function1<? super a, Unit> r1) {
        this.g = r1;
    }
}
