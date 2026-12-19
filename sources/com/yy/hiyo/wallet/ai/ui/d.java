package com.yy.hiyo.wallet.ai.ui;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.w0;
import com.yy.hiyo.wallet.base.ai.data.AiCimModuleInfo;
import com.yy.hiyo.wallet.base.ai.data.AiCimNewUserItemInfo;
import com.yy.hiyo.wallet.base.ai.data.AiCimPackItemInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.aipack.FunctionReward;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class d extends YYConstraintLayout implements com.yy.hiyo.wallet.ai.c {

    @NotNull
    private final String d;
    private final long f;

    @NotNull
    private final Function0<Unit> g;

    @NotNull
    private final com.yy.hiyo.wallet.databinding.f h;

    @NotNull
    private final com.yy.base.event.kvo.helper.a i;

    @NotNull
    private final me.drakeet.multitype.f j;

    @SourceDebugExtension
    public static final class a extends RecyclerView.l {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            float r6 = 20;
            r2.set(w0.d(r6), w0.d(10), w0.d(r6), 0);
        }
    }

    @SourceDebugExtension
    public static final class b implements t {
        final /* synthetic */ d a;

        b(d r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r7) {
            Intrinsics.checkNotNullParameter(r7, "userInfo");
            if (r7.isEmpty() == false) goto L6;
            return;
        L6:
            if (r7.size() <= 1) goto L8;
            float r4 = 70;
            com.yy.base.imageloader.g.D(d.v3(this.a).h, r7.get(1).avatar, w0.d(r4), w0.d(r4), R.drawable.shape_bg_e2e5eb_circle);
        L8:
            float r2 = 70;
            com.yy.base.imageloader.g.D(d.v3(this.a).k, r7.get(0).avatar, w0.d(r2), w0.d(r2), R.drawable.shape_bg_e2e5eb_circle);
        }
    }

    public d(@NotNull Context r4, @NotNull String r5, long r6, @NotNull Function0<Unit> r8) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "source");
        Intrinsics.checkNotNullParameter(r8, "callback");
        super(r4);
        this.d = r5;
        this.f = r6;
        this.g = r8;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r9 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.wallet.databinding.f r10 = com.yy.hiyo.wallet.databinding.f.b(r9, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Lay…ckDialogBinding::inflate)");
        this.h = r10;
        com.yy.base.event.kvo.helper.a r11 = new com.yy.base.event.kvo.helper.a(this);
        this.i = r11;
        me.drakeet.multitype.f r12 = new me.drakeet.multitype.f();
        this.j = r12;
        r12.w(AiCimPackItemInfo.class, com.yy.hiyo.wallet.ai.ui.vh.c.i.a(this));
        r12.w(AiCimNewUserItemInfo.class, com.yy.hiyo.wallet.ai.ui.vh.a.j.a(this));
        r10.o.setLayoutManager(new LinearLayoutManager(r4));
        r10.o.setAdapter(r12);
        r10.o.addItemDecoration(new a());
        r11.d(((com.yy.hiyo.wallet.base.ai.a) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.ai.a.class)).getData());
        r10.m.setOnClickListener(new com.yy.hiyo.wallet.ai.ui.b(this));
        r10.j.setOnClickListener(new c(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r13 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");
        r10 = com.yy.hiyo.wallet.databinding.f.b(r13, this);
        goto L7
    }

    public static /* synthetic */ void r3(d r0, View r1) {
        t3(r0, r1);
    }

    public static /* synthetic */ void s3(d r0, View r1) {
        u3(r0, r1);
    }

    private static final void t3(d r6, View r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        r6.g.invoke();
        ((com.yy.hiyo.wallet.base.ai.a) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.ai.a.class)).KM();
        AiCimModuleInfo r8 = ((com.yy.hiyo.wallet.base.ai.a) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.ai.a.class)).getData();
        com.yy.hiyo.wallet.ai.a.a.a(String.valueOf(r8.getAiDetail().getAiStatus()), String.valueOf(r6.f), String.valueOf(r8.getChatStat().getRemain()), r6.d, String.valueOf(r8.getSelectId()));
    }

    private static final void u3(d r6, View r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        AiCimModuleInfo r0 = ((com.yy.hiyo.wallet.base.ai.a) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.ai.a.class)).getData();
        com.yy.hiyo.wallet.ai.a.a.b(String.valueOf(r0.getAiDetail().getAiStatus()), String.valueOf(r6.f), String.valueOf(r0.getChatStat().getRemain()), r6.d);
        ((com.yy.hiyo.wallet.base.ai.a) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.ai.a.class)).uE(r0, r6.f, r6.d);
    }

    public static final /* synthetic */ com.yy.hiyo.wallet.databinding.f v3(d r0) {
        return r0.h;
    }

    @Override // com.yy.hiyo.wallet.ai.c
    public void c2(@NotNull AiCimPackItemInfo r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        ((com.yy.hiyo.wallet.base.ai.a) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.ai.a.class)).P3((int) r4.getData().pack_id.longValue());
    }

    @NotNull
    public final Function0<Unit> getCallback() {
        return this.g;
    }

    @NotNull
    public final String getSource() {
        return this.d;
    }

    public final long getTargetUid() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "kvo_ai_cim_pack_list", sourceClass = AiCimModuleInfo.class)
    public final void updateList(@NotNull com.yy.base.event.kvo.b r10) {
        Intrinsics.checkNotNullParameter(r10, "eventIntent");
        List<?> r11 = (List) r10.o();
        if (r11 != null) goto L5;
        r11 = r.m();
    L5:
        this.j.y(r11);
        this.j.notifyDataSetChanged();
        AiCimPackItemInfo r12 = (AiCimPackItemInfo) r.j0(r11);
        if (r12 == null) goto L30;
        List<FunctionReward> r13 = r12.getData().func_rewards;
        Intrinsics.checkNotNullExpressionValue(r13, "it.data.func_rewards");
        ArrayList r0 = new ArrayList(r.w(r13, 10));
        Iterator<T> r14 = r13.iterator();
    L9:
        if (r14.hasNext() == false) goto L12;
        r0.add(((FunctionReward) r14.next()).func_data);
        goto L9
    L12:
        if ((!r0.isEmpty()) == false) goto L31;
        g0 r15 = (g0) ServiceManagerProxy.getService(g0.class);
        ArrayList r2 = new ArrayList();
        Iterator r1 = r0.iterator();
    L15:
        if (r1.hasNext() == false) goto L22;
        Object r3 = r1.next();
        Long r4 = (Long) r3;
        Intrinsics.checkNotNullExpressionValue(r4, "it");
        if (r4.longValue() <= 0) goto L19;
        boolean r5 = true;
    L20:
        if (r5 == false) goto L15;
        r2.add(r3);
        goto L15
    L19:
        r5 = false;
        goto L20
    L22:
        r15.O6(r2, new b(this));
        return;
    L31:
        return;
    }
}
