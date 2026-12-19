package com.yy.hiyo.channel.plugins.multivideo.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.voice.base.bean.MicStatusBean;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class c extends RecyclerView.Adapter<d> {

    @NotNull
    public static final a m = null;

    @NotNull
    private androidx.recyclerview.widget.d<com.yy.hiyo.channel.plugins.multivideo.d> i;

    @Nullable
    private q j;

    @NotNull
    private final b k;

    @Nullable
    private List<com.yy.hiyo.channel.plugins.multivideo.d> l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends androidx.recyclerview.widget.h.f<com.yy.hiyo.channel.plugins.multivideo.d> {
        b() {
        }

        public boolean a(@NotNull com.yy.hiyo.channel.plugins.multivideo.d r3, @NotNull com.yy.hiyo.channel.plugins.multivideo.d r4) {
            Intrinsics.checkNotNullParameter(r3, "oldItem");
            Intrinsics.checkNotNullParameter(r4, "newItem");
            if (r3.d() == r4.d()) goto L5;
        L7:
            return false;
        L5:
            if (r4.c() != r3.c()) goto L7;
            return true;
        }

        @Override // androidx.recyclerview.widget.h.f
        public /* bridge */ /* synthetic */ boolean areContentsTheSame(com.yy.hiyo.channel.plugins.multivideo.d r1, com.yy.hiyo.channel.plugins.multivideo.d r2) {
            return a(r1, r2);
        }

        @Override // androidx.recyclerview.widget.h.f
        public /* bridge */ /* synthetic */ boolean areItemsTheSame(com.yy.hiyo.channel.plugins.multivideo.d r1, com.yy.hiyo.channel.plugins.multivideo.d r2) {
            return b(r1, r2);
        }

        public boolean b(@NotNull com.yy.hiyo.channel.plugins.multivideo.d r4, @NotNull com.yy.hiyo.channel.plugins.multivideo.d r5) {
            Intrinsics.checkNotNullParameter(r4, "oldItem");
            Intrinsics.checkNotNullParameter(r5, "newItem");
            if (r4.e() != r5.e()) goto L5;
            return true;
        L5:
            return false;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.multivideo.view.c$c, reason: collision with other inner class name */
    public static final class C1605c implements com.yy.appbase.service.callback.t {
        final /* synthetic */ d a;

        C1605c(d r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r6) {
            Intrinsics.checkNotNullParameter(r6, "userInfo");
            com.yy.base.logger.m.l("AudioSeatAdapter", "onUISuccess", new Object[0]);
            d r1 = this.a;
            com.yy.base.logger.m.l("RoundMicView", "userInfo " + r6.get(0).avatar, new Object[0]);
            com.yy.base.imageloader.g.Q(r1.s().d, r6.get(0).avatar + x1.s(75));
        }
    }

    static {
        m = new a(null);
    }

    public c() {
        b r0 = new b();
        this.k = r0;
        this.i = new androidx.recyclerview.widget.d(this, r0);
    }

    public static /* synthetic */ void r(c r0, com.yy.hiyo.channel.plugins.multivideo.d r1, View r2) {
        u(r0, r1, r2);
    }

    private final com.yy.hiyo.channel.plugins.multivideo.d s(int r2) {
        com.yy.hiyo.channel.plugins.multivideo.d r3 = this.i.b().get(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "mDiffer.currentList[position]");
        return r3;
    }

    private static final void u(c r0, com.yy.hiyo.channel.plugins.multivideo.d r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$it");
        q r3 = r0.j;
        if (r3 == null) goto L6;
        r3.a(r1.e());
        return;
    }

    @NotNull
    public final List<com.yy.hiyo.channel.plugins.multivideo.d> getData() {
        List<com.yy.hiyo.channel.plugins.multivideo.d> r0 = this.i.b();
        Intrinsics.checkNotNullExpressionValue(r0, "mDiffer.currentList");
        return r0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.b().size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
        t((d) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
        return v(r1, r2);
    }

    public final void setData(@NotNull List<com.yy.hiyo.channel.plugins.multivideo.d> r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        StringBuilder r0 = new StringBuilder();
        r0.append("setData [");
        r0.append(r4.hashCode());
        r0.append("] ");
        r0.append(r4);
        r0.append(' ');
        if (this.i.b() != r4) goto L5;
        boolean r1 = true;
    L6:
        r0.append(r1);
        com.yy.base.logger.m.l("AudioSeatAdapter", r0.toString(), new Object[0]);
        this.i.e(r4);
        this.l = r4;
        return;
    L5:
        r1 = false;
        goto L6
    }

    public void t(@NotNull d r9, int r10) {
        Intrinsics.checkNotNullParameter(r9, "holder");
        final com.yy.hiyo.channel.plugins.multivideo.d r11 = s(r10);
        r9.itemView.setOnClickListener(new com.yy.hiyo.channel.plugins.multivideo.view.b(this, r11));
        UserInfoKS r1 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(r11.e());
        Intrinsics.checkNotNullExpressionValue(r1, "getService(IUserInfoServ…     .getUserInfo(it.uid)");
        if (r1 != null) goto L5;
    L7:
        ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).EB(r11.e(), new C1605c(r9));
    L9:
        if (com.yy.hiyo.channel.base.e0.e(r11.c()) == false) goto L15;
        r9.s().f.setVisibility(0);
        RecycleImageView r12 = r9.s().f;
        int r0 = R.drawable.icon_seat_mute_mic;
    L11:
        com.yy.base.imageloader.g.P(r12, r0);
        RoundImageView r13 = r9.s().g;
    L12:
        Drawable r14 = x0.e(R.drawable.bg_round_mic);
    L13:
        r13.setBackground(r14);
        return;
    L15:
        if (com.yy.hiyo.channel.base.e0.d(r11.c()) == false) goto L17;
        r9.s().f.setVisibility(0);
        r12 = r9.s().f;
        r0 = R.drawable.icon_seat_close_mic;
        goto L11
    L17:
        r9.s().f.setVisibility(4);
        r13 = r9.s().g;
        if (r11.d() == false) goto L12;
        r14 = x0.e(R.drawable.bg_round_mic_specking);
        goto L13
    L5:
        if (r1.ver <= 0) goto L7;
        com.yy.base.logger.m.l("AudioSeatAdapter", "userInfo " + r1.avatar, new Object[0]);
        com.yy.base.imageloader.g.Q(r9.s().d, r1.avatar + x1.s(75));
        goto L9
    }

    @NotNull
    public d v(@NotNull ViewGroup r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "parent");
        Context r0 = r5.getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "parent.context");
        LayoutInflater r2 = LayoutInflater.from(r0);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.multivideo.databinding.i r7 = com.yy.hiyo.channel.plugins.multivideo.databinding.i.c(r2, r5, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(parent.co…dMicViewBinding::inflate)");
        return new d(r7);
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r0, e);
        LayoutInflater r1 = LayoutInflater.from(r0);
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");
        r7 = com.yy.hiyo.channel.plugins.multivideo.databinding.i.c(r1, r5, false);
        goto L7
    }

    public final void w(@NotNull q r2) {
        Intrinsics.checkNotNullParameter(r2, "handler");
        this.j = r2;
    }

    public final void x(@NotNull List<? extends MicStatusBean> r18) {
        Intrinsics.checkNotNullParameter(r18, "micStatus");
        if (this.l != null) goto L5;
        return;
    L5:
        ArrayList r1 = new ArrayList();
        List<com.yy.hiyo.channel.plugins.multivideo.d> r3 = this.l;
        Intrinsics.e(r3);
        r1.addAll(r3);
        Iterator<T> r2 = r18.iterator();
        boolean r4 = false;
    L7:
        if (r2.hasNext() == false) goto L26;
        MicStatusBean r5 = (MicStatusBean) r2.next();
        Iterator r6 = r1.iterator();
        int r7 = 0;
    L10:
        if (r6.hasNext() == false) goto L21;
        long r10 = ((com.yy.hiyo.channel.plugins.multivideo.d) r6.next()).e();
        Long r8 = r5.getUid();
        if (r8 != null) goto L15;
    L17:
        boolean r9 = false;
    L18:
        if (r9 == true) goto L22;
        r7 = r7 + 1;
    L22:
        if (r7 < 0) goto L7;
        if (((com.yy.hiyo.channel.plugins.multivideo.d) r1.get(r7)).c() == r5.getStatus()) goto L7;
        r1.set(r7, com.yy.hiyo.channel.plugins.multivideo.d.b((com.yy.hiyo.channel.plugins.multivideo.d) r1.get(r7), 0, r5.getStatus(), false, 5, null));
        r4 = true;
        goto L7
    L15:
        if (r10 != r8.longValue()) goto L17;
        r9 = true;
        goto L18
    L21:
        r7 = -1;
        goto L22
    L26:
        if (r4 == false) goto L38;
        this.i.e(r1);
        this.l = r1;
        return;
    }

    public final void y(@NotNull Map<Long, Integer> r18) {
        Intrinsics.checkNotNullParameter(r18, "volumeData");
        if (this.l != null) goto L5;
        return;
    L5:
        ArrayList r1 = new ArrayList();
        List<com.yy.hiyo.channel.plugins.multivideo.d> r3 = this.l;
        Intrinsics.e(r3);
        r1.addAll(r3);
        Iterator<Map.Entry<Long, Integer>> r2 = r18.entrySet().iterator();
        boolean r4 = false;
    L7:
        if (r2.hasNext() == false) goto L27;
        Map.Entry<Long, Integer> r5 = r2.next();
        Iterator r6 = r1.iterator();
        int r7 = 0;
    L10:
        if (r6.hasNext() == false) goto L18;
        if (((com.yy.hiyo.channel.plugins.multivideo.d) r6.next()).e() != r5.getKey().longValue()) goto L14;
        boolean r8 = true;
    L15:
        if (r8 == true) goto L19;
        r7 = r7 + 1;
    L19:
        if (r7 < 0) goto L7;
        if (r5.getValue().intValue() != 1) goto L23;
        boolean r14 = true;
    L25:
        if (((com.yy.hiyo.channel.plugins.multivideo.d) r1.get(r7)).d() == r14) goto L7;
        r1.set(r7, com.yy.hiyo.channel.plugins.multivideo.d.b((com.yy.hiyo.channel.plugins.multivideo.d) r1.get(r7), 0, 0, r14, 3, null));
        r4 = true;
        goto L7
    L23:
        r14 = false;
        goto L25
    L14:
        r8 = false;
        goto L15
    L18:
        r7 = -1;
        goto L19
    L27:
        if (r4 == false) goto L39;
        this.i.e(r1);
        this.l = r1;
        return;
    }
}
