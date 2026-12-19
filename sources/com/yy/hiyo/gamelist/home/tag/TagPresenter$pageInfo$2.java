package com.yy.hiyo.gamelist.home.tag;

import androidx.lifecycle.LiveData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
final class TagPresenter$pageInfo$2 extends Lambda implements Function0<LiveData<List<? extends PageInfo>>> {
    final /* synthetic */ TagPresenter this$0;

    TagPresenter$pageInfo$2(TagPresenter r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ List a(TagPresenter r0, List r1) {
        return invoke$lambda$1(r0, r1);
    }

    private static final List invoke$lambda$1(final TagPresenter r8, List r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        Intrinsics.checkNotNullExpressionValue(r9, "list");
        ArrayList r0 = new ArrayList(kotlin.collections.r.w(r9, 10));
        Iterator r10 = r9.iterator();
    L4:
        if (r10.hasNext() == false) goto L6;
        r0.add(new PageInfo((m) r10.next(), null, new TagPresenter$pageInfo$2$1$1$1(r8), 2, null));
        goto L4
    L6:
        return r0;
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final LiveData<List<? extends PageInfo>> invoke() {
        LiveData r0 = TagPresenter.cf(this.this$0);
        final TagPresenter r1 = this.this$0;
        return androidx.lifecycle.c0.a(r0, new k0(r1));
    }

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public /* bridge */ /* synthetic */ LiveData<List<? extends PageInfo>> invoke2() {
        return invoke();
    }
}
