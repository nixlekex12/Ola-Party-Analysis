package com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares;

import androidx.lifecycle.LiveData;
import com.yy.hiyo.bbs.base.bean.FromType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class TagSquarePresenter$isCreateTagVisible$2 extends Lambda implements Function0<LiveData<Boolean>> {
    final /* synthetic */ TagSquarePresenter this$0;

    TagSquarePresenter$isCreateTagVisible$2(TagSquarePresenter r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ Boolean a(TagSquarePresenter r0, Boolean r1) {
        return invoke$lambda$0(r0, r1);
    }

    private static final Boolean invoke$lambda$0(TagSquarePresenter r4, Boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullExpressionValue(r5, "it");
        boolean r0 = true;
        if (r5.booleanValue() == true) goto L5;
    L7:
        r0 = false;
    L9:
        return Boolean.valueOf(r0);
    L5:
        if (kotlin.collections.j.B(new FromType[]{FromType.CHANNEL_SETTING, FromType.POST_EDITOR, FromType.CREATE_CHANNEL}, r4.x().c()) == true) goto L7;
        goto L7
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final LiveData<Boolean> invoke() {
        LiveData<Boolean> r0 = this.this$0.w3();
        final TagSquarePresenter r1 = this.this$0;
        return androidx.lifecycle.c0.a(r0, new y(r1));
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ LiveData<Boolean> invoke() {
        return invoke();
    }
}
