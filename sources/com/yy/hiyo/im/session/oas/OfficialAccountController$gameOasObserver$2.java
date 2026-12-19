package com.yy.hiyo.im.session.oas;

import androidx.lifecycle.u;
import com.yy.hiyo.im.session.model.ChatSession;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
final class OfficialAccountController$gameOasObserver$2 extends Lambda implements Function0<u<List<? extends ChatSession<?>>>> {
    final /* synthetic */ OfficialAccountController this$0;

    OfficialAccountController$gameOasObserver$2(OfficialAccountController r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(OfficialAccountController r0, List r1) {
        invoke$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$0(OfficialAccountController r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        OfficialAccountController.AO(r1, r2);
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final u<List<? extends ChatSession<?>>> invoke() {
        final OfficialAccountController r0 = this.this$0;
        return new m(r0);
    }

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public /* bridge */ /* synthetic */ u<List<? extends ChatSession<?>>> invoke2() {
        return invoke();
    }
}
