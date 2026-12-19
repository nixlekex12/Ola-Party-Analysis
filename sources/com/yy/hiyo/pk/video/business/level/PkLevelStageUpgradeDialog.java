package com.yy.hiyo.pk.video.business.level;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.framework.core.ui.dialog.frame.g;
import com.yy.hiyo.channel.base.alphaplayer.CommonEffectsPlayer;
import com.yy.hiyo.pk.video.business.e;
import com.yy.hiyo.pk.video.data.entity.l;
import com.yy.weight.extensions.k;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class PkLevelStageUpgradeDialog extends com.yy.framework.core.ui.dialog.frame.b<com.yy.hiyo.pk.databinding.b> {
    private long n;
    private long o;

    @NotNull
    private String p;

    @Nullable
    private List<l> q;

    @NotNull
    private final f r;

    @Nullable
    private View.OnClickListener s;

    @NotNull
    private final List<WeakReference<CommonEffectsPlayer>> t;

    public static final class a extends com.yy.framework.core.ui.dialog.frame.b.a<PkLevelStageUpgradeDialog, com.yy.hiyo.pk.databinding.b> {

        @NotNull
        private final Context l;
        private long m;
        private long n;

        @NotNull
        private String o;

        @Nullable
        private List<l> p;

        @Nullable
        private View.OnClickListener q;

        public a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            super(r2);
            this.l = r2;
            this.o = "";
        }

        @Override // com.yy.framework.core.ui.dialog.frame.b.a
        public /* bridge */ /* synthetic */ PkLevelStageUpgradeDialog a() {
            return l();
        }

        @NotNull
        public PkLevelStageUpgradeDialog l() {
            PkLevelStageUpgradeDialog r0 = new PkLevelStageUpgradeDialog();
            f(CommonExtensionsKt.d(280).intValue());
            j(R.style.normal_yydialog);
            d(17);
            com.yy.hiyo.pk.databinding.b r1 = com.yy.hiyo.pk.databinding.b.c(LayoutInflater.from(this.l), null, false);
            Intrinsics.checkNotNullExpressionValue(r1, "inflate(LayoutInflater.from(context), null, false)");
            m(r0, r1);
            return r0;
        }

        protected void m(@NotNull PkLevelStageUpgradeDialog r9, @NotNull com.yy.hiyo.pk.databinding.b r10) {
            Intrinsics.checkNotNullParameter(r9, "dialog");
            Intrinsics.checkNotNullParameter(r10, "layout");
            super.b(r9, r10);
            List<l> r7 = this.p;
            if (r7 == null) goto L5;
            r9.z(this.o, this.m, this.n, r7);
        L5:
            PkLevelStageUpgradeDialog.y(r9, this.q);
        }

        @NotNull
        public final a n(@NotNull String r2, long r3, long r5, @NotNull List<l> r7) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.ICON);
            Intrinsics.checkNotNullParameter(r7, "rewards");
            this.m = r3;
            this.n = r5;
            this.p = r7;
            this.o = r2;
            return this;
        }

        @NotNull
        public final a o(@NotNull View.OnClickListener r2) {
            Intrinsics.checkNotNullParameter(r2, "moreListener");
            this.q = r2;
            return this;
        }
    }

    public static final class b extends RecyclerView.l {
        final /* synthetic */ PkLevelStageUpgradeDialog a;

        b(PkLevelStageUpgradeDialog r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            List r6 = PkLevelStageUpgradeDialog.x(this.a);
            if (r6 != null) goto L5;
        L8:
            boolean r7 = true;
        L9:
            if (r7 == false) goto L11;
            return;
        L11:
            r2.left = CommonExtensionsKt.d(Double.valueOf(7.5d)).intValue();
            r2.right = CommonExtensionsKt.d(Double.valueOf(7.5d)).intValue();
            return;
        L5:
            if (r6.isEmpty() == true) goto L8;
            r7 = false;
            goto L9
        }
    }

    public PkLevelStageUpgradeDialog() {
        super(g.d2);
        this.p = "";
        this.r = new f();
        this.t = new ArrayList();
    }

    private final void A(View.OnClickListener r1) {
        this.s = r1;
    }

    private final void B(long r5, long r7, List<l> r9) {
        com.yy.hiyo.pk.databinding.b r0 = h();
        if (r0 == null) goto L10;
        RecycleImageView r1 = r0.g;
        Intrinsics.checkNotNullExpressionValue(r1, "pkLevelUpgradeIconIv");
        k.q(r1, this.p, 130, 130);
        r0.h.setText(e.a.c(r5, r7));
        if (r9.size() <= 3) goto L7;
        RecycleImageView r6 = r0.c;
        Intrinsics.checkNotNullExpressionValue(r6, "pkLevelUpgradeBgIv");
        k.q(r6, com.yy.hiyo.pk.a.f.f(), 280, 440);
        YYConstraintLayout r8 = r0.i;
        Intrinsics.checkNotNullExpressionValue(r8, "pkLevelUpgradeMoreBtn");
        k.Y(r8);
    L8:
        this.r.y(r9);
        r0.b.setAdapter(this.r);
        return;
    L7:
        RecycleImageView r10 = r0.c;
        Intrinsics.checkNotNullExpressionValue(r10, "pkLevelUpgradeBgIv");
        k.q(r10, com.yy.hiyo.pk.a.g.f(), 280, 385);
        YYConstraintLayout r11 = r0.i;
        Intrinsics.checkNotNullExpressionValue(r11, "pkLevelUpgradeMoreBtn");
        k.E(r11);
        goto L8
    }

    public static final /* synthetic */ View.OnClickListener w(PkLevelStageUpgradeDialog r0) {
        return r0.s;
    }

    public static final /* synthetic */ List x(PkLevelStageUpgradeDialog r0) {
        return r0.q;
    }

    public static final /* synthetic */ void y(PkLevelStageUpgradeDialog r0, View.OnClickListener r1) {
        r0.A(r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b, com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r15) {
        super.init(r15);
        this.r.w(l.class, com.yy.hiyo.pk.video.business.invite.vh.b.c.a(this.t));
        com.yy.hiyo.pk.databinding.b r16 = h();
        if (r16 == null) goto L5;
        r16.b.addItemDecoration(new b(this));
        k.k(r16.i, 0, new PkLevelStageUpgradeDialog$init$1$2(this), 1, null);
        k.k(r16.f, 0, new PkLevelStageUpgradeDialog$init$1$3(this), 1, null);
    L5:
        List<l> r5 = this.q;
        if (r5 == null) goto L9;
        B(this.n, this.o, r5);
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b
    public void l() {
        Iterator<T> r0 = this.t.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        CommonEffectsPlayer r1 = (CommonEffectsPlayer) ((WeakReference) r0.next()).get();
        if (r1 == null) goto L4;
        r1.destroy();
        goto L4
    L8:
        this.t.clear();
    }

    public final void z(@NotNull String r7, long r8, long r10, @NotNull List<l> r12) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.Notification.ICON);
        Intrinsics.checkNotNullParameter(r12, "rewards");
        this.p = r7;
        this.n = r8;
        this.o = r10;
        this.q = r12;
        B(r8, r10, r12);
    }
}
