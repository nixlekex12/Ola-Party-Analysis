package com.yy.hiyo.channel.plugins.audiopk.pk.contribution;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.plugins.audiopk.widget.theme.ThemeImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public abstract class BasePkContributionBottomView extends YYRelativeLayout implements com.yy.hiyo.channel.plugins.audiopk.pk.contribution.a {

    @NotNull
    private final me.drakeet.multitype.f a;

    @NotNull
    private final me.drakeet.multitype.f b;

    @NotNull
    private final YYRecyclerView c;

    @NotNull
    private final YYRecyclerView d;

    @NotNull
    private final ThemeImageView f;

    @NotNull
    private final ThemeImageView g;
    private boolean h;
    private boolean i;

    @NotNull
    private final List<com.yy.hiyo.pk.base.audio.bean.a> j;

    @NotNull
    private final List<com.yy.hiyo.pk.base.audio.bean.a> k;
    private Function2<? super com.yy.hiyo.pk.base.audio.bean.a, ? super Boolean, Unit> l;

    @NotNull
    private final a m;

    public static final class a extends RecyclerView.l {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            r2.set(w0.d(1.0f), 0, w0.d(1.0f), 0);
        }
    }

    public BasePkContributionBottomView(@NotNull Context r9, @NotNull AttributeSet r10) {
        Intrinsics.checkNotNullParameter(r9, "context");
        Intrinsics.checkNotNullParameter(r10, "attributeSet");
        super(r9, r10);
        me.drakeet.multitype.f r11 = new me.drakeet.multitype.f();
        this.a = r11;
        me.drakeet.multitype.f r1 = new me.drakeet.multitype.f();
        this.b = r1;
        ArrayList r2 = new ArrayList();
        this.j = r2;
        ArrayList r3 = new ArrayList();
        this.k = r3;
        View.inflate(r9, getLayoutId(), this);
        View r12 = findViewById(R.id.pk_contribution_owner_ry);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById(R.id.pk_contribution_owner_ry)");
        YYRecyclerView r13 = (YYRecyclerView) r12;
        this.c = r13;
        View r4 = findViewById(R.id.pk_contribution_other_ry);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.pk_contribution_other_ry)");
        YYRecyclerView r5 = (YYRecyclerView) r4;
        this.d = r5;
        View r6 = findViewById(R.id.pk_contribution_owner_bg);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.pk_contribution_owner_bg)");
        this.f = (ThemeImageView) r6;
        View r7 = findViewById(R.id.pk_contribution_other_bg);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.pk_contribution_other_bg)");
        this.g = (ThemeImageView) r7;
        PkRankingListItem.a r8 = PkRankingListItem.f;
        r11.w(com.yy.hiyo.pk.base.audio.bean.a.class, r8.a(true, new AnonymousClass1(this)));
        r11.y(r2);
        r1.w(com.yy.hiyo.pk.base.audio.bean.a.class, r8.a(false, new AnonymousClass2(this)));
        r1.y(r3);
        r13.setLayoutManager(new LinearLayoutManager(r13.getContext(), 0, false));
        r13.setAdapter(r11);
        r5.setLayoutManager(new LinearLayoutManager(r5.getContext(), 0, true));
        r5.setAdapter(r1);
        this.m = new a();
    }

    public static final /* synthetic */ Function2 S(BasePkContributionBottomView r0) {
        return r0.l;
    }

    private final boolean T(List<com.yy.hiyo.pk.base.audio.bean.a> r8, List<com.yy.hiyo.pk.base.audio.bean.a> r9) {
        if (r9.size() == r8.size()) goto L5;
        return false;
    L5:
        Iterator<T> r10 = r9.iterator();
        int r0 = 0;
    L7:
        if (r10.hasNext() == false) goto L18;
        Object r1 = r10.next();
        int r3 = r0 + 1;
        if (r0 >= 0) goto L11;
        r.v();
    L11:
        com.yy.hiyo.pk.base.audio.bean.a r2 = (com.yy.hiyo.pk.base.audio.bean.a) r1;
        if (Intrinsics.c(r2.a(), r8.get(r0).a()) == false) goto L17;
        if (r2.e() != r8.get(r0).e()) goto L17;
        r0 = r3;
    L17:
        return false;
    L18:
        return true;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.contribution.a
    public void B(boolean r1, boolean r2, int r3) {
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.contribution.a
    public void G() {
        this.k.clear();
        this.b.notifyDataSetChanged();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.contribution.a
    public void e(@NotNull com.yy.hiyo.channel.plugins.audiopk.widget.theme.e r2, @NotNull com.yy.hiyo.channel.plugins.audiopk.widget.theme.e r3) {
        Intrinsics.checkNotNullParameter(r2, "ownThemeBuilder");
        Intrinsics.checkNotNullParameter(r3, "otherThemeBuilder");
        this.f.setThemeBuilder(r2);
        this.g.setThemeBuilder(r3);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.contribution.a
    public void f(@NotNull com.yy.hiyo.channel.plugins.audiopk.widget.theme.e r2, @NotNull com.yy.hiyo.channel.plugins.audiopk.widget.theme.e r3) {
        Intrinsics.checkNotNullParameter(r2, "ownThemeBuilder");
        Intrinsics.checkNotNullParameter(r3, "otherThemeBuilder");
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.contribution.a
    @Nullable
    public abstract /* synthetic */ YYTextView getJoinButtonTV();

    public abstract int getLayoutId();

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.contribution.a
    public void m() {
        this.j.clear();
        this.a.notifyDataSetChanged();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.contribution.a
    public void s(@NotNull List<com.yy.hiyo.pk.base.audio.bean.a> r2) {
        Intrinsics.checkNotNullParameter(r2, "ownerRankingData");
        if (T(r2, this.j) == false) goto L5;
        return;
    L5:
        this.j.clear();
        this.j.addAll(r2);
        this.a.notifyDataSetChanged();
        if (this.h == true) goto L9;
        this.h = true;
        this.c.addItemDecoration(this.m);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.contribution.a
    public void setOnItemListener(@NotNull Function2<? super com.yy.hiyo.pk.base.audio.bean.a, ? super Boolean, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.l = r2;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.contribution.a
    public void setOtherJoinScore(long r1) {
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.contribution.a
    public void setOwnJoinScore(long r1) {
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.contribution.a
    public void w(int r1) {
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.contribution.a
    public void z(@NotNull List<com.yy.hiyo.pk.base.audio.bean.a> r2) {
        Intrinsics.checkNotNullParameter(r2, "otherRankingData");
        if (T(r2, this.k) == false) goto L5;
        return;
    L5:
        this.k.clear();
        this.k.addAll(r2);
        this.b.notifyDataSetChanged();
        if (this.i == true) goto L9;
        this.i = true;
        this.d.addItemDecoration(this.m);
        return;
    }
}
