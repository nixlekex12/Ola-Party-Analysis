package com.yy.im.ui.widget;

import com.live.party.R;
import com.yy.appbase.data.relation.BlacklistInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.f;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
final class ImSoloShowSettingPanel$getDialog$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function1<f, Unit> $callback;
    final /* synthetic */ List<com.yy.framework.core.ui.dialog.popmenu.a> $list;
    final /* synthetic */ ImSoloShowSettingPanel this$0;

    /* JADX WARN: Multi-variable type inference failed */
    ImSoloShowSettingPanel$getDialog$1(ImSoloShowSettingPanel r1, List<com.yy.framework.core.ui.dialog.popmenu.a> r2, Function1<? super f, Unit> r3) {
        this.this$0 = r1;
        this.$list = r2;
        this.$callback = r3;
        super(0);
    }

    public static /* synthetic */ void a(BlacklistInfo r0, ImSoloShowSettingPanel r1) {
        invoke$lambda$1(r0, r1);
    }

    public static /* synthetic */ void b(ImSoloShowSettingPanel r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(ImSoloShowSettingPanel r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ImSoloShowSettingPanel.d(r1);
    }

    private static final void invoke$lambda$1(BlacklistInfo r1, ImSoloShowSettingPanel r2) {
        Intrinsics.checkNotNullParameter(r1, "$relation");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r1.getBlacked() == false) goto L5;
        ImSoloShowSettingPanel.c(r2);
    L6:
        r2.i().r().cf(r1.getBlacked());
        return;
    L5:
        ImSoloShowSettingPanel.b(r2);
        goto L6
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        String r1 = x0.k(R.string.report_user);
        final ImSoloShowSettingPanel r2 = this.this$0;
        com.yy.framework.core.ui.dialog.popmenu.a r0 = new com.yy.framework.core.ui.dialog.popmenu.a(r1, 4, new b(r2));
        final BlacklistInfo r3 = ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).Wk(this.this$0.j().uid);
        if (r3.getBlacked() == false) goto L5;
        int r4 = R.string.remove_from_black_list;
    L6:
        String r5 = x0.k(r4);
        final ImSoloShowSettingPanel r6 = this.this$0;
        com.yy.framework.core.ui.dialog.popmenu.a r7 = new com.yy.framework.core.ui.dialog.popmenu.a(r5, 4, new c(r3, r6));
        this.$list.add(r7);
        this.$list.add(r0);
        this.$callback.invoke(new com.yy.appbase.widget.c(this.$list));
        return;
    L5:
        r4 = R.string.add_to_black_list;
        goto L6
    }
}
