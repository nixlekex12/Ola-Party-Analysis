package com.yy.hiyo.newchannellist.v5.listui.holder;

import android.view.View;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.nation.GlobalNationManager;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public class m<T> extends BaseItemBinder.ViewHolder<T> {

    @NotNull
    private final com.yy.hiyo.newchannellist.v5.listui.n b;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ m a;
        final /* synthetic */ g0 b;
        final /* synthetic */ RecycleImageView c;

        public a(m r1, g0 r2, RecycleImageView r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            m r0 = this.a;
            Intrinsics.checkNotNullExpressionValue(this.b, "user");
            m.v(r0, this.b, this.c);
        }
    }

    public m(@NotNull View r2, @NotNull com.yy.hiyo.newchannellist.v5.listui.n r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super(r2);
        this.b = r3;
        com.yy.weight.press.d.b r4 = new com.yy.weight.press.d.b();
        r4.a = com.yy.hiyo.channel.module.recommend.base.a.a.a();
        r4.c = 0.95f;
        Unit r0 = Unit.a;
        com.yy.weight.press.d.e(r2, true, r4);
    }

    private static final void B(final m r3, final RecycleImageView r4, final g0 r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$view");
        if (((com.yy.appbase.service.o) ServiceManagerProxy.getService(com.yy.appbase.service.o.class)) != null) goto L5;
        c0 r1 = ServiceManagerProxy.d();
        Intrinsics.e(r1);
        r1.d(com.yy.appbase.service.o.class, new l(r3, r5, r4));
        return;
    L5:
        Intrinsics.checkNotNullExpressionValue(r5, "user");
        r3.y(r5, r4);
    }

    private static final void C(m r0, g0 r1, RecycleImageView r2, com.yy.appbase.service.o r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$view");
        com.yy.base.taskexecutor.u.X(new a(r0, r1, r2), 100);
    }

    public static /* synthetic */ void s(m r0, RecycleImageView r1, g0 r2) {
        B(r0, r1, r2);
    }

    public static /* synthetic */ void t(m r0, g0 r1, RecycleImageView r2, com.yy.appbase.service.o r3) {
        C(r0, r1, r2, r3);
    }

    public static /* synthetic */ void u(m r0, Object r1, View r2) {
        z(r0, r1, r2);
    }

    public static final /* synthetic */ void v(m r0, g0 r1, RecycleImageView r2) {
        r0.y(r1, r2);
    }

    private final void y(g0 r4, RecycleImageView r5) {
        String r6 = r4.u3(com.yy.appbase.account.b.n()).country;
        String r0 = "";
        if (r6 != null) goto L5;
        r6 = "";
    L5:
        Object r1 = r5.getTag(R.id.channel_list_country_flag_id);
        if ((r1 instanceof String) == false) goto L8;
        String r2 = (String) r1;
    L9:
        if (r2 == null) goto L13;
        r0 = r2;
    L13:
        if (com.yy.appbase.util.r.a(r6, r0) == false) goto L17;
        String r7 = GlobalNationManager.a.f(r0);
        if (CommonExtensionsKt.k(r7) == false) goto L17;
        r5.setVisibility(0);
        int r3 = com.yy.appbase.f.c;
        com.yy.base.imageloader.g.C(r5, r7, r3, r3);
        return;
    L17:
        r5.setVisibility(8);
        return;
    L8:
        r2 = null;
        goto L9
    }

    private static final void z(m r0, Object r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.x(r1, r0.getAdapterPosition());
    }

    public final void A(@NotNull final RecycleImageView r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "view");
        Intrinsics.checkNotNullParameter(r4, "country");
        r3.setTag(R.id.channel_list_country_flag_id, r4);
        ServiceManagerProxy.c().d(g0.class, new k(this, r3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void setData(final T r3) {
        super.setData(r3);
        if ((r3 instanceof com.yy.hiyo.newchannellist.l) == false) goto L5;
        com.yy.hiyo.newchannellist.l r0 = (com.yy.hiyo.newchannellist.l) r3;
    L6:
        if (r0 == null) goto L9;
        this.itemView.setOnClickListener(new j(this, r3));
        return;
    L9:
        return;
    L5:
        r0 = null;
        goto L6
    }

    @NotNull
    public final com.yy.hiyo.newchannellist.v5.listui.n w() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void x(T r7, int r8) {
        com.yy.hiyo.newchannellist.v5.listui.n r0 = this.b;
        Intrinsics.f(r7, "null cannot be cast to non-null type com.yy.hiyo.newchannellist.ListItem");
        com.yy.hiyo.newchannellist.v5.listui.n.a.a(r0, (com.yy.hiyo.newchannellist.l) r7, r8, null, 4, null);
    }
}
