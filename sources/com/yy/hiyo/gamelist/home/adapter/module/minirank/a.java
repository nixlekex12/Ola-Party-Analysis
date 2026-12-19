package com.yy.hiyo.gamelist.home.adapter.module.minirank;

import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.ModuleContainer;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends com.yy.hiyo.gamelist.home.adapter.module.base.a<MiniRankModuleData> {

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.adapter.module.minirank.a$a, reason: collision with other inner class name */
    public static final class C1901a extends RecyclerView.q {
        C1901a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            if (r3 != 0) goto L6;
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "minirank_module_slide_show"));
            return;
        }
    }

    public a(@NotNull ModuleContainer r4) {
        Intrinsics.checkNotNullParameter(r4, "itemLayout");
        super(r4);
        int r5 = CommonExtensionsKt.d(15).intValue();
        int r0 = CommonExtensionsKt.d(10).intValue();
        P().addItemDecoration(new com.yy.hiyo.gamelist.home.adapter.decoration.b(r5, r0));
        P().addOnScrollListener(new C1901a());
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b, com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        S((MiniRankModuleData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b
    public /* bridge */ /* synthetic */ void L(AModuleData r1) {
        S((MiniRankModuleData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.base.a
    @NotNull
    public String R() {
        return "MiniRankModuleHolder";
    }

    protected void S(@NotNull MiniRankModuleData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.L(r2);
        N().setData(r2.itemList);
    }
}
