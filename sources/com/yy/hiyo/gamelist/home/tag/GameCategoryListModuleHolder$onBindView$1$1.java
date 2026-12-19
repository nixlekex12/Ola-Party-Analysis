package com.yy.hiyo.gamelist.home.tag;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes8.dex */
final class GameCategoryListModuleHolder$onBindView$1$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ GameCategoryListModuleHolder this$0;

    GameCategoryListModuleHolder$onBindView$1$1(GameCategoryListModuleHolder r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(GameCategoryListModuleHolder r0) {
        invoke$lambda$0(r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void invoke$lambda$0(GameCategoryListModuleHolder r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        GameCategoryListModuleData r0 = (GameCategoryListModuleData) r1.w();
        if (r0 == null) goto L5;
        List<PageInfo> r2 = r0.getCategoryList();
    L6:
        GameCategoryListModuleHolder.S(r1, r2);
        GameCategoryListModuleData r3 = (GameCategoryListModuleData) r1.w();
        if (r3 == null) goto L10;
        r3.notifyItemDataChange();
        return;
    L10:
        return;
    L5:
        r2 = null;
        goto L6
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        final GameCategoryListModuleHolder r0 = this.this$0;
        r0.itemView.post(new j(r0));
    }
}
