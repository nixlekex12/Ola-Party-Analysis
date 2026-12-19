package com.yy.hiyo.channel.component.invite.friendV2.channel;

import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
final class ChannelItemHolder$view$2 extends Lambda implements Function0<View> {
    final /* synthetic */ ChannelItemHolder this$0;

    ChannelItemHolder$view$2(ChannelItemHolder r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(ChannelItemHolder r0, int r1) {
        invoke$lambda$4$lambda$1$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$4$lambda$1$lambda$0(ChannelItemHolder r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 != 1) goto L8;
        d r3 = ChannelItemHolder.e(r1);
        if (r3 == null) goto L9;
        r3.load();
        return;
    L9:
        return;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final View invoke() {
        me.drakeet.multitype.f r2 = null;
        View r0 = LayoutInflater.from(ChannelItemHolder.b(this.this$0)).inflate(R.layout.share_to_channel, null, false);
        final ChannelItemHolder r1 = this.this$0;
        View r3 = r0.findViewById(R.id.status_layout);
        CommonStatusLayout r4 = (CommonStatusLayout) r3;
        r4.setRequestCallback(new a(r1));
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById<CommonStatu…          }\n            }");
        ChannelItemHolder.g(r1, r4);
        RecyclerView r5 = (RecyclerView) r0.findViewById(R.id.rv_list);
        r5.setItemAnimator(null);
        r5.setLayoutManager(new LinearLayoutManager(r5.getContext()));
        me.drakeet.multitype.f r6 = new me.drakeet.multitype.f();
        r6.w(e.class, c.f.a(new ChannelItemHolder$view$2$1$2$1$1(r1)));
        ChannelItemHolder.f(r1, r6);
        me.drakeet.multitype.f r7 = ChannelItemHolder.d(r1);
        if (r7 != null) goto L5;
        Intrinsics.x("listAdapter");
    L6:
        r5.setAdapter(r2);
        return r0;
    L5:
        r2 = r7;
        goto L6
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ View invoke() {
        return invoke();
    }
}
