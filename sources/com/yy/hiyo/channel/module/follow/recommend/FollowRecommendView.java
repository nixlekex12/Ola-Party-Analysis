package com.yy.hiyo.channel.module.follow.recommend;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.network.g;
import com.yy.hiyo.channel.databinding.k3;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class FollowRecommendView extends YYConstraintLayout {

    @NotNull
    private final k3 d;

    @NotNull
    private final f f;

    @Nullable
    private Function0<Unit> g;

    @Nullable
    private Function1<? super String, Unit> h;

    @Nullable
    private Function0<Unit> i;

    @JvmOverloads
    public FollowRecommendView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        k3 r7 = k3.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…endPanelBinding::inflate)");
        this.d = r7;
        this.f = new f();
        r7.getRoot().setFocusable(true);
        r7.getRoot().setClickable(true);
        YYTextView r8 = r7.g;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.tvTitle");
        k.I(r8);
        r7.getRoot().setBackgroundResource(R.drawable.shape_follow_rec_filter_panel_bg);
        w3();
        r7.c.setOnClickListener(new d(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r9 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = k3.b(r9, this);
        goto L7
    }

    public /* synthetic */ FollowRecommendView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ void r3(FollowRecommendView r0, List r1, View r2) {
        y3(r0, r1, r2);
    }

    public static /* synthetic */ void s3(FollowRecommendView r0, View r1) {
        t3(r0, r1);
    }

    private static final void t3(FollowRecommendView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Function0<Unit> r2 = r0.g;
        if (r2 == null) goto L6;
        r2.invoke();
        return;
    }

    public static final /* synthetic */ f u3(FollowRecommendView r0) {
        return r0.f;
    }

    public static final /* synthetic */ k3 v3(FollowRecommendView r0) {
        return r0.d;
    }

    private final void w3() {
        LinearLayoutManager r0 = new LinearLayoutManager(getContext());
        r0.setOrientation(1);
        this.d.d.setLayoutManager(r0);
        this.f.w(a.class, b.g.a(new FollowRecommendView$initRecycleView$1(this)));
        this.d.d.setAdapter(this.f);
    }

    private static final void y3(final FollowRecommendView r3, List r4, View r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$unFollowUsers");
        if (g.N(r3.getContext()) == true) goto L5;
        return;
    L5:
        r3.d.f.setBackgroundResource(R.drawable.bg_follow_recommend_followed);
        r3.d.f.setEnabled(false);
        com.yy.hiyo.relation.base.a r6 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
        ArrayList r0 = new ArrayList();
        Iterator r7 = r4.iterator();
    L7:
        if (r7.hasNext() == false) goto L9;
        r0.add(Long.valueOf(((a) r7.next()).a()));
        goto L7
    L9:
        r6.By(r0, new FollowRecommendView$setData$1$2(r3), new FollowRecommendView$setData$1$3(r3));
        Function0<Unit> r8 = r3.i;
        if (r8 == null) goto L14;
        r8.invoke();
        return;
    }

    @Nullable
    public final Function0<Unit> getDismissListener() {
        return this.g;
    }

    @Nullable
    public final Function0<Unit> getFollowAllClickListener() {
        return this.i;
    }

    @Nullable
    public final Function1<String, Unit> getFollowClickListener() {
        return this.h;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setData(@NotNull final List<a> r3) {
        Intrinsics.checkNotNullParameter(r3, "unFollowUsers");
        this.f.y(r3);
        this.f.notifyDataSetChanged();
        this.d.f.setOnClickListener(new c(this, r3));
    }

    public final void setDismissListener(@Nullable Function0<Unit> r1) {
        this.g = r1;
    }

    public final void setFollowAllClickListener(@Nullable Function0<Unit> r1) {
        this.i = r1;
    }

    public final void setFollowClickListener(@Nullable Function1<? super String, Unit> r1) {
        this.h = r1;
    }
}
