package com.yy.hiyo.channel.plugins.family.home.view;

import android.view.View;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.family.ChannelRoleType;
import net.ihago.money.api.family.GetCoffersRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
final class TreasuryView$requestData$1 extends Lambda implements Function1<GetCoffersRes, Unit> {
    final /* synthetic */ String $cid;
    final /* synthetic */ TreasuryView this$0;

    TreasuryView$requestData$1(TreasuryView r1, String r2) {
        this.this$0 = r1;
        this.$cid = r2;
        super(1);
    }

    public static /* synthetic */ void a(String r0, View r1) {
        invoke$lambda$1(r0, r1);
    }

    private static final void invoke$lambda$1(String r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "$cid");
        String r3 = UriProvider.D0(r1, "2");
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r3);
        com.yy.hiyo.channel.plugins.family.base.g.a.J(r1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(GetCoffersRes r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull GetCoffersRes r5) {
        Intrinsics.checkNotNullParameter(r5, "res");
        TreasuryView r0 = this.this$0;
        Boolean r1 = r5.show_entrance;
        Intrinsics.checkNotNullExpressionValue(r1, "res.show_entrance");
        if (r1.booleanValue() == false) goto L5;
        int r2 = 0;
    L6:
        r0.setVisibility(r2);
        Boolean r3 = r5.show_entrance;
        Intrinsics.checkNotNullExpressionValue(r3, "res.show_entrance");
        if (r3.booleanValue() == false) goto L12;
        YYTextView r4 = TreasuryView.gc(this.this$0).d;
        TreasuryView r6 = this.this$0;
        Long r7 = r5.balance;
        Intrinsics.checkNotNullExpressionValue(r7, "res.balance");
        r4.setText(TreasuryView.hc(r6, r7.longValue()));
        Integer r8 = r5.member_role;
        Intrinsics.checkNotNullExpressionValue(r8, "res.member_role");
        if (r8.intValue() <= ChannelRoleType.CRT_GUEST.getValue()) goto L13;
        YYConstraintLayout r9 = TreasuryView.gc(this.this$0).b;
        final String r10 = this.$cid;
        r9.setOnClickListener(new k(r10));
        return;
    L13:
        return;
    L12:
        return;
    L5:
        r2 = 8;
        goto L6
    }
}
