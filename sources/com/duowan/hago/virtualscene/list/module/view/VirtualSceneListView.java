package com.duowan.hago.virtualscene.list.module.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.duowan.hago.virtualscenelist.base.bean.SceneType;
import com.duowan.hago.virtualscenelist.base.bean.ThemeInfo;
import com.duowan.hago.virtualscenelist.base.bean.VirtualSceneListItemInfo;
import com.duowan.hago.virtualscenelist.base.bean.VirtualSceneListViewItemInfo;
import com.duowan.hago.virtualscenelist.base.data.VirtualSceneListData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.e0;
import com.yy.appbase.ui.dialog.x;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.x0;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class VirtualSceneListView extends YYConstraintLayout implements com.duowan.hago.virtualscenelist.base.data.a, com.yy.weight.utils.a.InterfaceC2729a {

    @NotNull
    private final VirtualSceneListData d;
    private final int f;

    @NotNull
    private final com.duowan.hago.virtualscene.list.databinding.c g;

    @NotNull
    private final me.drakeet.multitype.f h;

    @NotNull
    private final com.yy.base.event.kvo.helper.a i;

    @Nullable
    private com.duowan.hago.virtualscenelist.base.data.a.InterfaceC0263a j;
    private boolean k;

    @Nullable
    private String l;

    @NotNull
    private SceneType m;
    private int n;

    @Nullable
    private i o;

    @NotNull
    private final com.yy.weight.utils.a p;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[SceneType.values().length];
            r0[SceneType.ONLY_MANAGE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[SceneType.ONLY_PAY_MANAGE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[SceneType.ALL.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    public static final class b implements x {
        final /* synthetic */ VirtualSceneListItemInfo a;
        final /* synthetic */ VirtualSceneListView b;
        final /* synthetic */ Function0<Unit> c;

        b(VirtualSceneListItemInfo r1, VirtualSceneListView r2, Function0<Unit> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void a() {
            com.yy.yylite.commonbase.hiido.i.O(com.duowan.hago.virtualscene.list.module.c.a.a("scene_expire_ues_click", this.a.getThemeInfo().getTheme_id(), Integer.valueOf(this.b.getMFromSource())));
            this.c.invoke();
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void cancel() {
            com.yy.yylite.commonbase.hiido.i.O(com.duowan.hago.virtualscene.list.module.c.a.a("scene_expire_cancel_click", this.a.getThemeInfo().getTheme_id(), Integer.valueOf(this.b.getMFromSource())));
            com.duowan.hago.virtualscenelist.base.data.a.InterfaceC0263a r0 = this.b.getMCallback();
            if (r0 == null) goto L8;
            com.yy.framework.core.ui.dialog.frame.h r1 = r0.W();
            if (r1 == null) goto L9;
            r1.a();
            return;
        L9:
            return;
        }
    }

    public static final class c implements x {
        final /* synthetic */ VirtualSceneListViewItemInfo a;
        final /* synthetic */ VirtualSceneListView b;
        final /* synthetic */ VirtualSceneListItemInfo c;
        final /* synthetic */ Function0<Unit> d;

        c(VirtualSceneListViewItemInfo r1, VirtualSceneListView r2, VirtualSceneListItemInfo r3, Function0<Unit> r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void a() {
            com.duowan.hago.virtualscene.list.module.c.a r0 = com.duowan.hago.virtualscene.list.module.c.a;
            VirtualSceneListViewItemInfo r1 = this.a;
            if (r1 == null) goto L10;
            VirtualSceneListItemInfo r2 = r1.getItemInfo();
            if (r2 == null) goto L10;
            ThemeInfo r3 = r2.getThemeInfo();
            if (r3 == null) goto L10;
            String r4 = r3.getTheme_id();
            if (r4 == null) goto L10;
        L11:
            com.yy.yylite.commonbase.hiido.i.O(r0.a("switch_scene_comfirm_show", r4, Integer.valueOf(this.b.getMFromSource())).p("new_game_id", this.c.getThemeInfo().getTheme_id()));
            this.d.invoke();
            return;
        L10:
            r4 = "";
            goto L11
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void cancel() {
            com.duowan.hago.virtualscene.list.module.c.a r0 = com.duowan.hago.virtualscene.list.module.c.a;
            VirtualSceneListViewItemInfo r1 = this.a;
            if (r1 == null) goto L10;
            VirtualSceneListItemInfo r2 = r1.getItemInfo();
            if (r2 == null) goto L10;
            ThemeInfo r3 = r2.getThemeInfo();
            if (r3 == null) goto L10;
            String r4 = r3.getTheme_id();
            if (r4 == null) goto L10;
        L11:
            com.yy.yylite.commonbase.hiido.i.O(r0.a("switch_scene_cancel_click", r4, Integer.valueOf(this.b.getMFromSource())).p("new_game_id", this.c.getThemeInfo().getTheme_id()));
            com.duowan.hago.virtualscenelist.base.data.a.InterfaceC0263a r5 = this.b.getMCallback();
            if (r5 == null) goto L17;
            com.yy.framework.core.ui.dialog.frame.h r6 = r5.W();
            if (r6 == null) goto L18;
            r6.a();
            return;
        L18:
            return;
        L17:
            return;
        L10:
            r4 = "";
            goto L11
        }
    }

    @SourceDebugExtension
    public static final class d<T> implements Comparator {
        public d() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T r3, T r4) {
            return kotlin.comparisons.a.d(Long.valueOf(((VirtualSceneListViewItemInfo) r3).getItemInfo().getThemeInfo().getAcquireTime()), Long.valueOf(((VirtualSceneListViewItemInfo) r4).getItemInfo().getThemeInfo().getAcquireTime()));
        }
    }

    @JvmOverloads
    public VirtualSceneListView(@NotNull Context r4, @Nullable AttributeSet r5, @NotNull VirtualSceneListData r6, int r7) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super(r4, r5);
        this.d = r6;
        this.f = r7;
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        com.duowan.hago.virtualscene.list.databinding.c r10 = com.duowan.hago.virtualscene.list.databinding.c.c(r9, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Lay…ceneListBinding::inflate)");
        this.g = r10;
        this.h = new me.drakeet.multitype.f(this.d.getPageList());
        this.i = new com.yy.base.event.kvo.helper.a(this);
        this.m = SceneType.ALL;
        this.p = new com.yy.weight.utils.a(0, 1, null);
        u3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r11 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r10 = com.duowan.hago.virtualscene.list.databinding.c.c(r11, this, true);
        goto L7
    }

    public /* synthetic */ VirtualSceneListView(Context r1, AttributeSet r2, VirtualSceneListData r3, int r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r5 & 8) == 0) goto L8;
        r4 = -1;
    L8:
        this(r1, r2, r3, r4);
    }

    public static final /* synthetic */ me.drakeet.multitype.f r3(VirtualSceneListView r0) {
        return r0.h;
    }

    public static final /* synthetic */ void s3(VirtualSceneListView r0, boolean r1, VirtualSceneListItemInfo r2, Function0 r3) {
        r0.y3(r1, r2, r3);
    }

    private final void u3() {
        LinearLayoutManager r0 = new LinearLayoutManager(getContext());
        this.g.b.setLayoutManager(r0);
        this.g.b.setRecycledViewPool(new RecyclerView.r());
        com.yy.weight.utils.a r1 = this.p;
        YYRecyclerView r2 = this.g.b;
        Intrinsics.checkNotNullExpressionValue(r2, "viewBinding.recyclerView");
        r1.q(r2, this);
        i r3 = new i(this.d.getPageList(), this.f);
        this.o = r3;
        YYRecyclerView r4 = this.g.b;
        Intrinsics.e(r3);
        r4.addItemDecoration(r3);
        this.g.b.addItemDecoration(new com.yy.appbase.ui.widget.recycler.c(0, CommonExtensionsKt.d(Double.valueOf(15.0d)).intValue(), CommonExtensionsKt.d(Double.valueOf(50.0d)).intValue(), 0));
        this.h.w(VirtualSceneListViewItemInfo.class, l.k.a(new VirtualSceneListView$initView$1(this), Integer.valueOf(this.n)));
        this.g.b.setAdapter(this.h);
        com.yy.yylite.commonbase.hiido.i.O(com.duowan.hago.virtualscene.list.module.c.a.a("scene_choose_page_show", "", Integer.valueOf(this.n)));
        this.h.notifyDataSetChanged();
    }

    private final void w3(VirtualSceneListItemInfo r7, Function0<Unit> r8) {
        com.yy.yylite.commonbase.hiido.i.O(com.duowan.hago.virtualscene.list.module.c.a.a("scene_expire_show", r7.getThemeInfo().getTheme_id(), Integer.valueOf(this.n)));
        long r0 = ((r7.getThemeInfo().getDeadline() - ((long) SystemUtils.b())) / ((long) 60)) + 1;
        e0 r2 = new e0();
        r2.p(false);
        String r4 = x0.k(R.string.deadline_title);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.deadline_title)");
        r2.w(r4);
        String r1 = x0.l(R.string.deadline_create_content, new Object[]{r7.getGameInfo().getGname(), Long.valueOf(r0)});
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.deadl….gameInfo.gname, diffMin)");
        r2.q(r1);
        String r3 = x0.k(R.string.continue_btn);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.continue_btn)");
        r2.s(r3);
        r2.n(new b(r7, this, r8));
        com.duowan.hago.virtualscenelist.base.data.a.InterfaceC0263a r9 = this.j;
        if (r9 == null) goto L8;
        com.yy.framework.core.ui.dialog.frame.h r10 = r9.W();
        if (r10 == null) goto L9;
        r10.x(r2);
        return;
    L9:
        return;
    }

    private final void y3(boolean r10, VirtualSceneListItemInfo r11, Function0<Unit> r12) {
        Iterator<T> r0 = ((com.duowan.hago.virtualscenelist.base.c) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.c.class)).a().getPageList().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Object r1 = r0.next();
        if (((VirtualSceneListViewItemInfo) r1).isSelected() == false) goto L4;
    L9:
        VirtualSceneListViewItemInfo r2 = (VirtualSceneListViewItemInfo) r1;
        com.yy.yylite.commonbase.hiido.i.O(com.duowan.hago.virtualscene.list.module.c.a.a("switch_scene_comfirm_show", r11.getThemeInfo().getTheme_id(), Integer.valueOf(this.n)));
        long r3 = r11.getThemeInfo().getDeadline() - ((long) SystemUtils.b());
        e0 r4 = new e0();
        r4.p(false);
        if (r10 == false) goto L14;
        String r13 = x0.k(R.string.switch_scene_title);
        Intrinsics.checkNotNullExpressionValue(r13, "getString(R.string.switch_scene_title)");
        r4.w(r13);
        String r14 = x0.k(R.string.has_in_game_switch_scene_content);
        String r5 = "getString(R.string.has_i…ame_switch_scene_content)";
    L12:
        Intrinsics.checkNotNullExpressionValue(r14, r5);
        r4.q(r14);
        String r15 = x0.k(R.string.continue_btn);
        Intrinsics.checkNotNullExpressionValue(r15, "getString(R.string.continue_btn)");
        r4.s(r15);
        r4.n(new c(r2, this, r11, r12));
        com.duowan.hago.virtualscenelist.base.data.a.InterfaceC0263a r16 = this.j;
        if (r16 == null) goto L28;
        com.yy.framework.core.ui.dialog.frame.h r17 = r16.W();
        if (r17 == null) goto L29;
        r17.x(r4);
        return;
    L29:
        return;
    L28:
        return;
    L14:
        if (r3 > 0) goto L16;
    L18:
        String r18 = x0.k(R.string.switch_scene_title);
        Intrinsics.checkNotNullExpressionValue(r18, "getString(R.string.switch_scene_title)");
        r4.w(r18);
        r14 = x0.k(R.string.switch_scene_content);
        r5 = "getString(R.string.switch_scene_content)";
        goto L12
    L16:
        if (r3 >= 1800) goto L18;
        String r19 = x0.k(R.string.switch_scene_title);
        Intrinsics.checkNotNullExpressionValue(r19, "getString(R.string.switch_scene_title)");
        r4.w(r19);
        r14 = x0.l(R.string.deadline_switch_scene_content, new Object[]{r11.getGameInfo().getGname()});
        r5 = "getString(R.string.deadl…ent, info.gameInfo.gname)";
        goto L12
    L8:
        r1 = null;
        goto L9
    }

    @Override // com.yy.weight.utils.a.InterfaceC2729a
    public void T0(int r8, boolean r9, long r10) {
        if (r9 == false) goto L28;
        boolean r11 = false;
        if (r8 >= 0) goto L6;
    L8:
        if (r11 == false) goto L29;
        Object r12 = this.h.s().get(r8);
        if ((r12 instanceof VirtualSceneListViewItemInfo) == false) goto L30;
        VirtualSceneListViewItemInfo r13 = (VirtualSceneListViewItemInfo) r12;
        com.yy.yylite.commonbase.hiido.a r14 = com.yy.yylite.commonbase.hiido.a.o().d("60131070").p("function_id", "scene_comfirm_show").p("game_id ", r13.getItemInfo().getThemeInfo().getTheme_id());
        if (r13.getItemInfo().isAvailable() == false) goto L14;
        String r0 = "1";
    L15:
        com.yy.yylite.commonbase.hiido.i.O(r14.p("scene_type", r0).p("source", String.valueOf(this.n)));
        if (r13.getItemInfo().getThemeInfo().getThresholdLevel() <= 0) goto L21;
        if (r13.getItemInfo().getThemeInfo().getAcquireTime() != 0) goto L21;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "scene_unlock_botton_show").p("game_id ", r13.getItemInfo().getThemeInfo().getTheme_id()).p("source", String.valueOf(this.n)));
    L21:
        if (r13.getItemInfo().isNewScene() == false) goto L31;
        com.yy.yylite.commonbase.hiido.a r15 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "new_label_show");
        if (this.n != 1) goto L25;
        String r16 = "2";
    L26:
        com.yy.yylite.commonbase.hiido.i.O(r15.p("label_source", r16));
        return;
    L25:
        r16 = "3";
        goto L26
    L31:
        return;
    L14:
        r0 = "0";
        goto L15
    L30:
        return;
    L29:
        return;
    L6:
        if (r8 >= this.h.s().size()) goto L8;
        r11 = true;
        goto L8
    }

    public final boolean getBSwitchCheck() {
        return this.k;
    }

    @Nullable
    public final String getChannelId() {
        return this.l;
    }

    @NotNull
    public final VirtualSceneListData getData() {
        return this.d;
    }

    @Nullable
    public final com.duowan.hago.virtualscenelist.base.data.a.InterfaceC0263a getMCallback() {
        return this.j;
    }

    public final int getMFromSource() {
        return this.n;
    }

    @NotNull
    public final SceneType getSceneType() {
        return this.m;
    }

    @Nullable
    public final i getSubTitleDecoration() {
        return this.o;
    }

    public final int getSubtitleColor() {
        return this.f;
    }

    @Override // com.duowan.hago.virtualscenelist.base.data.a
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.i.d(this.d);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Iterator<T> r0 = this.d.getListInfo().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((VirtualSceneListItemInfo) r0.next()).setExposed(true);
        goto L4
    L6:
        this.i.a();
    }

    @KvoMethodAnnotation(name = "kvo_itemPageList", sourceClass = VirtualSceneListData.class, thread = 1)
    public final void onDressListChanged(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        List r5 = (List) r4.o();
        String r0 = com.yy.appbase.extensions.b.a(this);
        StringBuilder r1 = new StringBuilder();
        r1.append("onDressListChanged ");
        if (r5 == null) goto L5;
        Integer r2 = Integer.valueOf(r5.size());
    L6:
        r1.append(r2);
        m.l(r0, r1.toString(), new Object[0]);
        if (r5 == null) goto L10;
        z3(this.m);
        return;
    L10:
        return;
    L5:
        r2 = null;
        goto L6
    }

    public final void setBSwitchCheck(boolean r1) {
        this.k = r1;
    }

    public final void setChannelId(@Nullable String r1) {
        this.l = r1;
    }

    public final void setMCallback(@Nullable com.duowan.hago.virtualscenelist.base.data.a.InterfaceC0263a r1) {
        this.j = r1;
    }

    public final void setMFromSource(int r1) {
        this.n = r1;
    }

    public final void setSceneType(@NotNull SceneType r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.m = r2;
    }

    public final void setSubTitleDecoration(@Nullable i r1) {
        this.o = r1;
    }

    public final void t3(@NotNull final VirtualSceneListItemInfo r6, @NotNull final Function0<Unit> r7) {
        Intrinsics.checkNotNullParameter(r6, "info");
        Intrinsics.checkNotNullParameter(r7, "onConfirm");
        if (this.k == false) goto L7;
        com.duowan.hago.virtualscenelist.base.data.a.InterfaceC0263a r0 = this.j;
        if (r0 == null) goto L14;
        r0.Y(new VirtualSceneListView$checkSwitch$1(this, r6, r7));
        return;
    L14:
        return;
    L7:
        long r1 = r6.getThemeInfo().getDeadline() - ((long) SystemUtils.b());
        if (r1 > 0) goto L10;
    L12:
        r7.invoke();
        return;
    L10:
        if (r1 >= 1800) goto L12;
        w3(r6, r7);
    }

    public final void v3(@NotNull VirtualSceneListItemInfo r6) {
        Intrinsics.checkNotNullParameter(r6, "itemInfo");
        Iterator<T> r0 = ((com.duowan.hago.virtualscenelist.base.c) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.c.class)).a().getPageList().iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L9;
        Object r2 = r0.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L8;
        r.v();
    L8:
        VirtualSceneListViewItemInfo r4 = (VirtualSceneListViewItemInfo) r2;
        r4.setValue("kvo_selected", Boolean.valueOf(Intrinsics.c(r4.getItemInfo().getThemeInfo().getTheme_id(), r6.getThemeInfo().getTheme_id())));
        r1 = r3;
        goto L4
    L9:
        com.duowan.hago.virtualscenelist.base.data.a.InterfaceC0263a r5 = this.j;
        if (r5 == null) goto L16;
        r5.X(r6.getThemeInfo().getTheme_id(), r6);
        return;
    }

    public final void z3(@NotNull SceneType r9) {
        Intrinsics.checkNotNullParameter(r9, "sceneType");
        this.m = r9;
        List<VirtualSceneListViewItemInfo> r0 = this.d.getPageList();
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        Object r3 = r2.next();
        if (((VirtualSceneListViewItemInfo) r3).getItemInfo().isAvailable() == false) goto L4;
        r1.add(r3);
        goto L4
    L8:
        List r4 = r.D0(r.J0(r1, new d()));
        List<VirtualSceneListViewItemInfo> r5 = this.d.getPageList();
        ArrayList r6 = new ArrayList();
        Iterator<T> r7 = r5.iterator();
    L10:
        if (r7.hasNext() == false) goto L14;
        Object r8 = r7.next();
        if ((true ^ ((VirtualSceneListViewItemInfo) r8).getItemInfo().isAvailable()) == false) goto L10;
        r6.add(r8);
        goto L10
    L14:
        List<VirtualSceneListViewItemInfo> r10 = r.A0(r4, r.D0(r.J0(r6, kotlin.comparisons.a.b(new Function1[]{VirtualSceneListView$updateViewType$invalidScenes$2.INSTANCE, VirtualSceneListView$updateViewType$invalidScenes$3.INSTANCE, VirtualSceneListView$updateViewType$invalidScenes$4.INSTANCE}))));
        Iterator r11 = r10.iterator();
    L16:
        if (r11.hasNext() == false) goto L20;
        Object r12 = r11.next();
        if (((VirtualSceneListViewItemInfo) r12).isSelected() == false) goto L16;
    L21:
        if (r12 != null) goto L26;
        VirtualSceneListViewItemInfo r13 = (VirtualSceneListViewItemInfo) r.j0(r10);
        if (r13 == null) goto L26;
        r13.setSelected(true);
    L26:
        int r14 = a.a[r9.ordinal()];
        if (r14 == 1) goto L49;
        if (r14 == 2) goto L35;
        if (r14 != 3) goto L59;
        this.h.y(r10);
        i r15 = this.o;
        if (r15 == null) goto L59;
        r15.b(r10);
    L59:
        this.h.notifyDataSetChanged();
        return;
    L35:
        ArrayList r16 = new ArrayList();
        Iterator r17 = r10.iterator();
    L37:
        if (r17.hasNext() == false) goto L46;
        Object r18 = r17.next();
        VirtualSceneListViewItemInfo r19 = (VirtualSceneListViewItemInfo) r18;
        if (r19.getItemInfo().isManager() == true) goto L41;
    L43:
        boolean r20 = false;
    L44:
        if (r20 == false) goto L37;
        r16.add(r18);
        goto L37
    L41:
        if (r19.getItemInfo().getThemeInfo().getValid() == false) goto L43;
        r20 = true;
        goto L44
    L46:
        this.h.y(r16);
        i r21 = this.o;
        if (r21 == null) goto L59;
    L58:
        r21.b(r16);
        goto L59
    L49:
        r16 = new ArrayList();
        Iterator r22 = r10.iterator();
    L51:
        if (r22.hasNext() == false) goto L55;
        Object r23 = r22.next();
        if (((VirtualSceneListViewItemInfo) r23).getItemInfo().isManager() == false) goto L51;
        r16.add(r23);
        goto L51
    L55:
        this.h.y(r16);
        r21 = this.o;
        if (r21 != null) goto L58;
    L20:
        r12 = null;
        goto L21
    }
}
