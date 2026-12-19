package com.yy.hiyo.pk.video.business.invite.vh;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.base.alphaplayer.CommonEffectsPlayer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.pksys.StageLv;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends BaseItemBinder.ViewHolder<com.yy.hiyo.pk.video.data.entity.k> {

    @NotNull
    public static final b g = null;

    @NotNull
    private final com.yy.hiyo.pk.databinding.n b;

    @NotNull
    private final com.yy.hiyo.pk.video.business.invite.vh.a c;

    @NotNull
    private final me.drakeet.multitype.f d;

    @NotNull
    private final List<com.yy.hiyo.pk.video.data.entity.l> f;

    @SourceDebugExtension
    public static final class a extends RecyclerView.l {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            List r6 = c.s(this.a);
            if (r6 != null) goto L5;
        L8:
            boolean r7 = true;
        L9:
            if (r7 == false) goto L12;
            return;
        L12:
            if (r4.getChildAdapterPosition(r3) != 0) goto L14;
            r2.left = 0;
            float r8 = 5;
        L15:
            r2.right = w0.d(r8);
            return;
        L14:
            r8 = 5;
            r2.left = w0.d(r8);
            goto L15
        L5:
            if (r6.isEmpty() == true) goto L8;
            r7 = false;
            goto L9
        }
    }

    public static final class b {

        public static final class a extends BaseItemBinder<com.yy.hiyo.pk.video.data.entity.k, c> {
            final /* synthetic */ com.yy.hiyo.pk.video.business.invite.vh.a b;
            final /* synthetic */ List<WeakReference<CommonEffectsPlayer>> c;

            a(com.yy.hiyo.pk.video.business.invite.vh.a r1, List<WeakReference<CommonEffectsPlayer>> r2) {
                this.b = r1;
                this.c = r2;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @NotNull
            protected c q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                com.yy.hiyo.pk.databinding.n r5 = com.yy.hiyo.pk.databinding.n.c(r3, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "inflate(inflater, parent, false)");
                return new c(r5, this.b, this.c);
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.pk.video.data.entity.k, c> a(@NotNull com.yy.hiyo.pk.video.business.invite.vh.a r2, @NotNull List<WeakReference<CommonEffectsPlayer>> r3) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            Intrinsics.checkNotNullParameter(r3, "cacheViews");
            return new a(r2, r3);
        }
    }

    static {
        g = new b(null);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public c(@NotNull com.yy.hiyo.pk.databinding.n r4, @NotNull com.yy.hiyo.pk.video.business.invite.vh.a r5, @NotNull List<WeakReference<CommonEffectsPlayer>> r6) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        Intrinsics.checkNotNullParameter(r5, "listener");
        Intrinsics.checkNotNullParameter(r6, "cacheViews");
        super(r4.b());
        this.b = r4;
        this.c = r5;
        me.drakeet.multitype.f r7 = new me.drakeet.multitype.f();
        this.d = r7;
        ArrayList r0 = new ArrayList();
        this.f = r0;
        r7.w(com.yy.hiyo.pk.video.data.entity.l.class, d.c.a(r6));
        r7.y(r0);
        r4.c.addItemDecoration(new a(this));
        r4.c.setAdapter(r7);
    }

    public static final /* synthetic */ List s(c r0) {
        return r0.f;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.pk.video.data.entity.k r1) {
        t(r1);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public void t(@NotNull com.yy.hiyo.pk.video.data.entity.k r11) {
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.DATA);
        super.setData(r11);
        this.b.i.setText(com.yy.hiyo.pk.video.business.e.a.c(r11.e(), r11.c()));
        StageLv r0 = this.c.a();
        Long r1 = null;
        if (r0 == null) goto L5;
        Long r2 = r0.stage;
    L6:
        long r3 = 0;
        if (r2 != null) goto L9;
        long r4 = 0;
    L10:
        StageLv r5 = this.c.a();
        if (r5 == null) goto L13;
        Long r6 = r5.lv;
    L14:
        if (r6 == null) goto L17;
        r3 = r6.longValue();
    L17:
        StageLv r7 = this.c.a();
        if (r7 == null) goto L20;
        r1 = r7.power;
    L20:
        if (r1 == null) goto L24;
        r1.longValue();
    L24:
        if (r4 <= r11.e()) goto L26;
    L31:
        RecycleImageView r8 = this.b.f;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.pkAwardItemLogoIv");
        com.yy.weight.extensions.k.q(r8, r11.b(), 36, 36);
        com.yy.base.imageloader.g.P(this.b.j, R.drawable.icon_pk_level_progress_reach);
        int r9 = 0;
    L32:
        YYProgressBar r10 = this.b.k;
        r10.setMax(100);
        r10.setProgress(r9);
        this.f.clear();
        this.f.addAll(r11.d());
        this.d.notifyDataSetChanged();
        return;
    L26:
        if (r4 == r11.e()) goto L28;
    L30:
        RecycleImageView r12 = this.b.f;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.pkAwardItemLogoIv");
        com.yy.weight.extensions.k.q(r12, r11.a(), 36, 36);
        com.yy.base.imageloader.g.P(this.b.j, R.drawable.icon_pk_level_progress_unreach);
        r9 = 100;
        goto L32
    L28:
        if (r3 < r11.c()) goto L30;
    L13:
        r6 = null;
        goto L14
    L9:
        r4 = r2.longValue();
        goto L10
    L5:
        r2 = null;
        goto L6
    }
}
