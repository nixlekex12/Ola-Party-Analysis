package com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge;

import android.content.Context;
import android.view.LayoutInflater;
import androidx.recyclerview.widget.GridLayoutManager;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.databinding.m1;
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
public final class ChallengeGamePanel extends YYConstraintLayout {

    @NotNull
    private final m1 d;

    @NotNull
    private final j f;

    @Nullable
    private Function1<? super com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.bean.a, Unit> g;

    @NotNull
    private String h;

    public ChallengeGamePanel(@NotNull Context r4, @Nullable Function1<? super com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.bean.a, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        m1 r7 = m1.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…ngePanelBinding::inflate)");
        this.d = r7;
        this.f = k.b(ChallengeGamePanel$adapter$2.INSTANCE);
        this.g = r5;
        this.h = "";
        GridLayoutManager r8 = new GridLayoutManager(getContext(), 4);
        r7.b.setLayoutManager(r8);
        r3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = m1.b(r9, this);
        goto L7
    }

    private final f getAdapter() {
        return (f) this.f.getValue();
    }

    private final void r3() {
        getAdapter().w(com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.bean.a.class, new ChallengeGamePanel$initAdapter$1(this));
        this.d.b.setAdapter(getAdapter());
    }

    @Nullable
    public final Function1<com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.bean.a, Unit> getPanelCallback() {
        return this.g;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void s3(@NotNull ArrayList<com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.bean.a> r12) {
        Intrinsics.checkNotNullParameter(r12, "infoList");
        String r6 = x0.k(R.string.btn_come_soon);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.btn_come_soon)");
        r12.add(new com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.bean.a(0, "", R.drawable.icon_game_default, "", r6, null, null, 96, null));
        getAdapter().y(r12);
        getAdapter().notifyDataSetChanged();
    }

    public final void setPanelCallback(@Nullable Function1<? super com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.bean.a, Unit> r1) {
        this.g = r1;
    }
}
