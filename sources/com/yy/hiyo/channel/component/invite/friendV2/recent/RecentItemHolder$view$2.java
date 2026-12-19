package com.yy.hiyo.channel.component.invite.friendV2.recent;

import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.i;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
final class RecentItemHolder$view$2 extends Lambda implements Function0<View> {
    final /* synthetic */ c this$0;

    RecentItemHolder$view$2(c r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(c r0, i r1) {
        invoke$lambda$6$lambda$3$lambda$2(r0, r1);
    }

    public static /* synthetic */ void b(c r0, int r1) {
        invoke$lambda$6$lambda$1$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$6$lambda$1$lambda$0(c r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 != 1) goto L8;
        a r3 = c.f(r1);
        if (r3 == null) goto L9;
        String r4 = c.a(r1).e();
        Intrinsics.checkNotNullExpressionValue(r4, "channel.channelId");
        r3.refresh(r4);
        return;
    L9:
        return;
    }

    private static final void invoke$lambda$6$lambda$3$lambda$2(c r1, i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        a r3 = c.f(r1);
        if (r3 == null) goto L6;
        r3.loadMore();
        return;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final View invoke() {
        me.drakeet.multitype.f r2 = null;
        View r0 = LayoutInflater.from(c.b(this.this$0)).inflate(R.layout.share_to_recent_player, null, false);
        final c r1 = this.this$0;
        View r4 = r0.findViewById(R.id.status_layout);
        CommonStatusLayout r5 = (CommonStatusLayout) r4;
        r5.setRequestCallback(new d(r1));
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById<CommonStatu…          }\n            }");
        c.i(r1, r5);
        View r6 = r0.findViewById(R.id.refresh_layout);
        SmartRefreshLayout r7 = (SmartRefreshLayout) r6;
        r7.L(false);
        r7.R(new e(r1));
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById<SmartRefres…          }\n            }");
        c.h(r1, r7);
        RecyclerView r3 = (RecyclerView) r0.findViewById(R.id.rv_list);
        r3.setItemAnimator(null);
        r3.setLayoutManager(new LinearLayoutManager(r3.getContext()));
        me.drakeet.multitype.f r8 = new me.drakeet.multitype.f();
        r8.w(b.class, h.h.a(new RecentItemHolder$view$2$1$3$1$1(r1), new RecentItemHolder$view$2$1$3$1$2(r1)));
        c.g(r1, r8);
        me.drakeet.multitype.f r9 = c.e(r1);
        if (r9 != null) goto L5;
        Intrinsics.x("listAdapter");
    L6:
        r3.setAdapter(r2);
        return r0;
    L5:
        r2 = r9;
        goto L6
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ View invoke() {
        return invoke();
    }
}
