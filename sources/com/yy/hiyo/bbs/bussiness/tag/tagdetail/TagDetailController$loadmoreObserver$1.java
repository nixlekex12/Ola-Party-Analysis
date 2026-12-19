package com.yy.hiyo.bbs.bussiness.tag.tagdetail;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class TagDetailController$loadmoreObserver$1 extends Lambda implements Function0<androidx.lifecycle.u<com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0>>> {
    final /* synthetic */ TagDetailController this$0;

    TagDetailController$loadmoreObserver$1(TagDetailController r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(TagDetailController r0, com.yy.hiyo.bbs.bussiness.tag.bean.u r1) {
        invoke$lambda$2(r0, r1);
    }

    private static final void invoke$lambda$2(TagDetailController r1, com.yy.hiyo.bbs.bussiness.tag.bean.u r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 == null) goto L10;
        TagDetailWindow r3 = TagDetailController.GO(r1);
        if (r3 == null) goto L11;
        TagDetailPage r4 = r3.getPage();
        if (r4 == null) goto L12;
        r4.xd(r2.a(), r2.b().e());
        return;
    L12:
        return;
    L11:
        return;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final androidx.lifecycle.u<com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0>> invoke() {
        final TagDetailController r0 = this.this$0;
        return new j(r0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ androidx.lifecycle.u<com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0>> invoke() {
        return invoke();
    }
}
