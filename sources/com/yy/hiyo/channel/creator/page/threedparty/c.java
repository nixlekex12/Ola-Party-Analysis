package com.yy.hiyo.channel.creator.page.threedparty;

import androidx.recyclerview.widget.RecyclerView;
import com.duowan.hago.virtualscenelist.base.bean.VirtualSceneListViewItemInfo;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements com.yy.weight.utils.a.InterfaceC2729a {

    @NotNull
    private final YYRecyclerView a;

    @NotNull
    private final com.yy.weight.utils.a b;

    public c(@NotNull YYRecyclerView r6) {
        Intrinsics.checkNotNullParameter(r6, "recycleView");
        this.a = r6;
        com.yy.weight.utils.a r0 = new com.yy.weight.utils.a(0, 1, null);
        this.b = r0;
        r0.q(r6, this);
    }

    @Override // com.yy.weight.utils.a.InterfaceC2729a
    public void T0(int r3, boolean r4, long r5) {
        RecyclerView.Adapter r6 = this.a.getAdapter();
        Intrinsics.f(r6, "null cannot be cast to non-null type me.drakeet.multitype.MultiTypeAdapter");
        me.drakeet.multitype.f r7 = (me.drakeet.multitype.f) r6;
        if (r4 == false) goto L16;
        boolean r8 = false;
        if (r3 >= 0) goto L7;
    L9:
        if (r8 == true) goto L11;
        return;
    L11:
        if ((r7.s().get(r3) instanceof VirtualSceneListViewItemInfo) == false) goto L18;
        Object r9 = r7.s().get(r3);
        Intrinsics.f(r9, "null cannot be cast to non-null type com.duowan.hago.virtualscenelist.base.bean.VirtualSceneListViewItemInfo");
        VirtualSceneListViewItemInfo r10 = (VirtualSceneListViewItemInfo) r9;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "create_page_show").p("game_id ", r10.getItemInfo().getThemeInfo().getTheme_id()));
        if (r10.getItemInfo().isNewScene() == false) goto L19;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "new_label_show").p("label_source", "1"));
        return;
    L19:
        return;
    L18:
        return;
    L7:
        if (r3 >= r7.s().size()) goto L9;
        r8 = true;
        goto L9
    }
}
