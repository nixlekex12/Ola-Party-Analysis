package com.yy.hiyo.gamelist.home.adapter.item.gamecategory;

import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.utils.w0;
import com.yy.framework.core.v;
import com.yy.hiyo.gamelist.base.bean.f;
import com.yy.hiyo.gamelist.home.adapter.item.b;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.ui.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class GameCategoryPresenter extends com.yy.hiyo.gamelist.home.adapter.item.a<com.yy.hiyo.gamelist.home.adapter.item.gamecategory.a> {

    @NotNull
    private static final a a = null;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new a(null);
    }

    public GameCategoryPresenter() {
    }

    public static final /* synthetic */ void h(GameCategoryPresenter r0, GameCategoryItemData r1) {
        r0.j(r1);
    }

    private final void j(GameCategoryItemData r12) {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.m.a;
        String r3 = (String) CommonExtensionsKt.y(Intrinsics.c("more", r12.getTagId()), "", r12.getTagId());
        String r4 = r12.itemId;
        Intrinsics.checkNotNullExpressionValue(r4, "itemData.itemId");
        AModuleData r13 = r12.moduleData;
        if (r13 == null) goto L5;
        long r5 = r13.tabId;
    L6:
        r0.obj = new f(r3, r4, null, null, r5, 12, null);
        v.r().v(r0);
        return;
    L5:
        r5 = 0;
        goto L6
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.a
    public /* bridge */ /* synthetic */ b g(ViewGroup r1, int r2) {
        return i(r1, r2);
    }

    @NotNull
    public com.yy.hiyo.gamelist.home.adapter.item.gamecategory.a i(@NotNull ViewGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        View r5 = f(r3, R.layout.home_item_category);
        int r6 = (k.d() - CommonExtensionsKt.d(50).intValue()) / 3;
        ViewGroup.MarginLayoutParams r1 = new ViewGroup.MarginLayoutParams(r6, (r6 * 80) / 103);
        r1.bottomMargin = w0.d(8);
        r5.setLayoutParams(r1);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView");
        return new com.yy.hiyo.gamelist.home.adapter.item.gamecategory.a(r5, new GameCategoryPresenter$onCreateViewHolder$2(this));
    }
}
