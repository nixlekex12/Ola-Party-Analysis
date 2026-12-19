package com.yy.hiyo.channel.component.setting.page;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.channel.component.setting.adapter.GroupItemListAdapter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class s2 extends YYFrameLayout implements com.yy.hiyo.channel.component.setting.callback.r {

    @NotNull
    private final com.yy.hiyo.channel.component.setting.callback.c a;

    @NotNull
    private final RecyclerView b;

    @NotNull
    private final GroupItemListAdapter<com.yy.hiyo.channel.component.setting.data.k> c;

    @NotNull
    private final SimpleTitleBar d;

    @NotNull
    private final CommonStatusLayout f;

    public s2(@NotNull Context r2, @NotNull com.yy.hiyo.channel.component.setting.callback.c r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "uiCallback");
        super(r2);
        this.a = r3;
        LayoutInflater.from(r2).inflate(getLayout(), this);
        View r4 = findViewById(R.id.background_container);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.background_container)");
        RecyclerView r5 = (RecyclerView) r4;
        this.b = r5;
        View r6 = findViewById(R.id.title_bar);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.title_bar)");
        this.d = (SimpleTitleBar) r6;
        View r7 = findViewById(R.id.loading_status);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.loading_status)");
        this.f = (CommonStatusLayout) r7;
        r5.setLayoutManager(getLayoutManager());
        GroupItemListAdapter<com.yy.hiyo.channel.component.setting.data.k> r8 = new GroupItemListAdapter(this);
        this.c = r8;
        r5.setAdapter(r8);
        jc();
    }

    public static /* synthetic */ void gc(s2 r0, View r1) {
        mc(r0, r1);
    }

    public static /* synthetic */ void hc(s2 r0, View r1) {
        lc(r0, r1);
    }

    private static final void lc(s2 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.getUiCallback().onBack();
    }

    private static final void mc(s2 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.component.setting.callback.c r2 = r0.getUiCallback();
        if (r2 == null) goto L6;
        r2.Y2();
        return;
    }

    private final void pc(int r7) {
        List<T> r0 = this.c.r();
        int r1 = r0.size();
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L9;
        com.yy.hiyo.channel.component.setting.data.k r4 = (com.yy.hiyo.channel.component.setting.data.k) r0.get(r3);
        if (r3 != r7) goto L7;
        boolean r5 = true;
    L8:
        r4.d(r5);
        r3 = r3 + 1;
        goto L3
    L7:
        r5 = false;
        goto L8
    L9:
        this.c.notifyDataSetChanged();
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public void C5(int r1) {
        com.yy.hiyo.channel.component.setting.callback.r.a.g(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public boolean J() {
        return com.yy.hiyo.channel.component.setting.callback.r.a.d(this);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public void K3(int r2, int r3) {
        com.yy.hiyo.channel.component.setting.callback.r.a.i(this, r2, r3);
        if (r2 >= 0) goto L5;
        return;
    L5:
        if (r2 >= this.c.getItemCount()) goto L9;
        getUiCallback().Tn(r2, ((com.yy.hiyo.channel.component.setting.data.k) this.c.r().get(r2)).b());
        pc(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public void Z2(int r1, int r2, boolean r3, @Nullable com.yy.hiyo.channel.component.setting.data.i r4) {
        com.yy.hiyo.channel.component.setting.callback.r.a.h(this, r1, r2, r3, r4);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public void Za(int r1) {
        com.yy.hiyo.channel.component.setting.callback.r.a.f(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public boolean d1(@Nullable Long r1) {
        return com.yy.hiyo.channel.component.setting.callback.r.a.e(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public void ea(int r1, @NotNull View r2) {
        com.yy.hiyo.channel.component.setting.callback.r.a.j(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    @NotNull
    public String getCurrentSearchKey() {
        return com.yy.hiyo.channel.component.setting.callback.r.a.a(this);
    }

    @NotNull
    public final List<com.yy.hiyo.channel.component.setting.data.k> getDataList() {
        return this.c.r();
    }

    public int getLayout() {
        return R.layout.layout_channel_background;
    }

    @NotNull
    public GridLayoutManager getLayoutManager() {
        return new GridLayoutManager(getContext(), 3);
    }

    @NotNull
    public final GroupItemListAdapter<com.yy.hiyo.channel.component.setting.data.k> getMAdapter() {
        return this.c;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public int getMyRole() {
        return com.yy.hiyo.channel.component.setting.callback.r.a.b(this);
    }

    @NotNull
    public SimpleTitleBar getTitleBar() {
        return this.d;
    }

    @NotNull
    public com.yy.hiyo.channel.component.setting.callback.c getUiCallback() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void hideLoading() {
        this.f.hideAllStatus();
    }

    public void jc() {
        SimpleTitleBar r0 = getTitleBar();
        r0.setLeftTitle(com.yy.base.utils.x0.k(R.string.short_tips_party_bg));
        r0.C3(R.drawable.icon_nav_back, new q2(this));
        r0.setRightBtnColor(com.yy.base.utils.x0.b(R.color.color_ffc102));
        r0.H3(com.yy.base.utils.x0.k(R.string.btn_ok), new r2(this));
        ViewGroup.LayoutParams r1 = r0.getRightView().getLayoutParams();
        if ((r1 instanceof RelativeLayout.LayoutParams) == false) goto L5;
        RelativeLayout.LayoutParams r2 = (RelativeLayout.LayoutParams) r1;
        r2.rightMargin = com.yy.base.utils.w0.d(15.0f);
        r2.setMarginEnd(com.yy.base.utils.w0.d(15.0f));
    L5:
        r0.getRightView().setLayoutParams(r1);
    }

    public void setData(@NotNull List<com.yy.hiyo.channel.component.setting.data.k> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.c.setData(r2);
    }

    public final void showError() {
        this.f.showError(R.drawable.default_error_status, com.yy.base.utils.x0.k(R.string.str_network_not_capable));
    }

    public final void showLoading() {
        this.f.showLoading();
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public boolean v3() {
        return com.yy.hiyo.channel.component.setting.callback.r.a.c(this);
    }
}
