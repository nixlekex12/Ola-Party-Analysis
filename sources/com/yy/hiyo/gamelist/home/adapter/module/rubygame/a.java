package com.yy.hiyo.gamelist.home.adapter.module.rubygame;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.utils.e0;
import com.yy.base.utils.x0;
import com.yy.hiyo.gamelist.databinding.n;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.ModuleContainer;
import com.yy.hiyo.gamelist.home.adapter.module.e;
import com.yy.hiyo.gamelist.home.ui.widget.flipper.CustomViewFlipper;
import com.yy.weight.extensions.k;
import com.yy.weight.recyclerview.FocusTouchRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.rec.srv.home.GetRedGemStoneHorseRacesRes;
import net.ihago.rec.srv.home.RedGemStoneGettingInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class a extends com.yy.hiyo.gamelist.home.adapter.module.b<RubyGameModuleData> implements e {

    @NotNull
    private static final C1904a m = null;

    @NotNull
    private final com.yy.hiyo.gamelist.home.adapter.module.rubygame.b g;

    @NotNull
    private final com.yy.hiyo.gamelist.home.adapter.module.rubygame.c h;

    @NotNull
    private final com.yy.hiyo.gamelist.home.adapter.b i;

    @NotNull
    private final n j;

    @NotNull
    private final View k;

    @NotNull
    private final b l;

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.adapter.module.rubygame.a$a, reason: collision with other inner class name */
    private static final class C1904a {
        private C1904a() {
        }

        public /* synthetic */ C1904a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends RecyclerView.l {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r5, @NotNull View r6, @NotNull RecyclerView r7, @NotNull RecyclerView.x r8) {
            Intrinsics.checkNotNullParameter(r5, "outRect");
            Intrinsics.checkNotNullParameter(r6, "view");
            Intrinsics.checkNotNullParameter(r7, "parent");
            Intrinsics.checkNotNullParameter(r8, "state");
            super.getItemOffsets(r5, r6, r7, r8);
            int r9 = r7.getChildAdapterPosition(r6);
            RecyclerView.Adapter r10 = r7.getAdapter();
            if (r10 == null) goto L5;
            int r11 = r10.getItemCount();
        L7:
            if (r11 <= 3) goto L9;
            int r1 = 10;
        L10:
            int r2 = CommonExtensionsKt.d(Integer.valueOf(r1)).intValue();
            if (r9 != 0) goto L14;
            r5.left = CommonExtensionsKt.d(14).intValue();
            r5.right = r2;
        L22:
            if (e0.i() == false) goto L25;
            int r12 = r5.left;
            r5.left = r5.right;
            r5.right = r12;
            return;
        L25:
            return;
        L14:
            if (r9 != (r11 - 1)) goto L19;
            if (r11 <= 3) goto L17;
            int r13 = CommonExtensionsKt.d(14).intValue();
        L18:
            r5.right = r13;
        L20:
            r5.left = 0;
            goto L22
        L17:
            r13 = 0;
            goto L18
        L19:
            r5.right = r2;
            goto L20
        L9:
            r1 = 16;
            goto L10
        L5:
            r11 = 0;
            goto L7
        }
    }

    public static final class c implements Function1<GetRedGemStoneHorseRacesRes, Unit> {
        final /* synthetic */ a a;

        c(a r1) {
            this.a = r1;
        }

        public void a(@NotNull GetRedGemStoneHorseRacesRes r3) {
            Intrinsics.checkNotNullParameter(r3, "p1");
            ArrayList<d> r4 = a.N(this.a, r3);
            if (r4.size() <= 0) goto L6;
            CustomViewFlipper r0 = a.O(this.a).f;
            Intrinsics.checkNotNullExpressionValue(r0, "binding.mTitleFlipper");
            k.Y(r0);
            a.P(this.a).b(r4);
            return;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(GetRedGemStoneHorseRacesRes r1) {
            a(r1);
            return Unit.a;
        }
    }

    static {
        m = new C1904a(null);
    }

    public a(@NotNull com.yy.hiyo.gamelist.home.adapter.module.rubygame.b r6, @NotNull ModuleContainer r7) {
        Intrinsics.checkNotNullParameter(r6, "presenter");
        Intrinsics.checkNotNullParameter(r7, "itemLayout");
        super(r7);
        this.g = r6;
        this.h = new com.yy.hiyo.gamelist.home.adapter.module.rubygame.c();
        Context r8 = r7.getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "itemLayout.context");
        LayoutInflater r2 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        n r9 = n.c(r2, r7, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(itemLayou…ntLayoutBinding::inflate)");
        this.j = r9;
        YYRelativeLayout r0 = r9.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        this.k = r0;
        b r3 = new b();
        this.l = r3;
        r9.f.setAdapter(this.h);
        r9.f.setFlipInterval(4000);
        r9.f.setRandOffset(1000);
        com.yy.hiyo.gamelist.home.adapter.b r4 = new com.yy.hiyo.gamelist.home.adapter.b(r9.d);
        this.i = r4;
        r9.d.setNestedScrollingEnabled(false);
        r7.setModuleContentView(r0);
        r9.d.setAdapter(r4);
        LinearLayoutManager r10 = new LinearLayoutManager(this.itemView.getContext(), 0, false);
        r9.d.setLayoutManager(r10);
        r9.d.addItemDecoration(r3);
        r9.d.addOnScrollListener(new com.yy.hiyo.gamelist.statistics.a(true));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r11 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r9 = n.c(r11, r7, false);
        goto L7
    }

    public static final /* synthetic */ ArrayList N(a r0, GetRedGemStoneHorseRacesRes r1) {
        return r0.Q(r1);
    }

    public static final /* synthetic */ n O(a r0) {
        return r0.j;
    }

    public static final /* synthetic */ com.yy.hiyo.gamelist.home.adapter.module.rubygame.c P(a r0) {
        return r0.h;
    }

    private final ArrayList<d> Q(GetRedGemStoneHorseRacesRes r9) {
        ArrayList<d> r0 = new ArrayList();
        List<RedGemStoneGettingInfo> r10 = r9.horseRaceInfos;
        Intrinsics.checkNotNullExpressionValue(r10, "res.horseRaceInfos");
        Iterator<T> r11 = r10.iterator();
    L4:
        if (r11.hasNext() == false) goto L6;
        RedGemStoneGettingInfo r1 = (RedGemStoneGettingInfo) r11.next();
        String r3 = r1.nick;
        Intrinsics.checkNotNullExpressionValue(r3, "info.nick");
        String r2 = x0.l(R.string.home_ruby_game_title_content, new Object[]{r1.gameName, r1.gettingAmount});
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.home_…Name, info.gettingAmount)");
        r0.add(new d(r3, r2));
        goto L4
    L6:
        return r0;
    }

    private final void R(RubyGameModuleData r2) {
        ViewGroup.LayoutParams r0 = this.j.c.getLayoutParams();
        r0.height = r2.getListBgHeight();
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b, com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        S((RubyGameModuleData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void F() {
        super.F();
        this.i.e(this.j.d);
        CustomViewFlipper r0 = this.j.f;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mTitleFlipper");
        if (r0.getVisibility() != 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L9;
        this.j.f.s();
        return;
    L9:
        return;
    L5:
        r1 = false;
        goto L6
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void G(int r3) {
        super.G(r3);
        this.i.l(this.j.d, r3);
        CustomViewFlipper r4 = this.j.f;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.mTitleFlipper");
        if (r4.getVisibility() != 0) goto L5;
        boolean r5 = true;
    L6:
        if (r5 == false) goto L9;
        this.j.f.l();
        return;
    L9:
        return;
    L5:
        r5 = false;
        goto L6
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b
    public /* bridge */ /* synthetic */ void L(AModuleData r1) {
        S((RubyGameModuleData) r1);
    }

    protected void S(@NotNull RubyGameModuleData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.L(r2);
        R(r2);
        this.i.setData(r2.itemList);
        if (this.h.getCount() > 0) goto L6;
        this.g.h(new c(this));
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.e
    public /* synthetic */ boolean b1(int r1) {
        return com.yy.hiyo.gamelist.home.adapter.module.d.a(this, r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.e
    @NotNull
    public RecyclerView getRecyclerView() {
        FocusTouchRecyclerView r0 = this.j.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mRv");
        return r0;
    }
}
