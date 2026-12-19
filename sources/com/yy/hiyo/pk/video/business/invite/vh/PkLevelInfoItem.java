package com.yy.hiyo.pk.video.business.invite.vh;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.alphaplayer.CommonEffectsPlayer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class PkLevelInfoItem extends BaseItemBinder.ViewHolder<com.yy.hiyo.pk.video.data.entity.d> {

    @NotNull
    public static final b h = null;

    @NotNull
    private final com.yy.hiyo.pk.databinding.l b;

    @NotNull
    private final com.yy.hiyo.pk.video.business.invite.ui.b c;

    @NotNull
    private final com.yy.hiyo.channel.pk.b d;

    @NotNull
    private final me.drakeet.multitype.f f;

    @NotNull
    private final List<com.yy.hiyo.pk.video.data.entity.l> g;

    public static final class a extends RecyclerView.l {
        final /* synthetic */ PkLevelInfoItem a;

        a(PkLevelInfoItem r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            List r6 = PkLevelInfoItem.u(this.a);
            if (r6 != null) goto L5;
        L8:
            boolean r7 = true;
        L9:
            if (r7 == false) goto L12;
            return;
        L12:
            if (r4.getChildAdapterPosition(r3) != 0) goto L14;
            r2.left = 0;
        L15:
            r2.right = CommonExtensionsKt.d(Double.valueOf(2.5d)).intValue();
            return;
        L14:
            r2.left = CommonExtensionsKt.d(Double.valueOf(2.5d)).intValue();
            goto L15
        L5:
            if (r6.isEmpty() == true) goto L8;
            r7 = false;
            goto L9
        }
    }

    public static final class b {

        public static final class a extends BaseItemBinder<com.yy.hiyo.pk.video.data.entity.d, PkLevelInfoItem> {
            final /* synthetic */ com.yy.hiyo.pk.video.business.invite.ui.b b;
            final /* synthetic */ List<WeakReference<CommonEffectsPlayer>> c;

            a(com.yy.hiyo.pk.video.business.invite.ui.b r1, List<WeakReference<CommonEffectsPlayer>> r2) {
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
            protected PkLevelInfoItem q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                com.yy.hiyo.pk.databinding.l r5 = com.yy.hiyo.pk.databinding.l.c(r3, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "inflate(inflater, parent, false)");
                return new PkLevelInfoItem(r5, this.b, this.c);
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.pk.video.data.entity.d, PkLevelInfoItem> a(@NotNull com.yy.hiyo.pk.video.business.invite.ui.b r2, @NotNull List<WeakReference<CommonEffectsPlayer>> r3) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            Intrinsics.checkNotNullParameter(r3, "cacheViews");
            return new a(r2, r3);
        }
    }

    public static final class c implements com.yy.hiyo.channel.pk.e {
        final /* synthetic */ PkLevelInfoItem a;

        c(PkLevelInfoItem r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.pk.e
        public void a(long r6) {
            if (r6 < 0) goto L6;
            PkLevelInfoItem.s(this.a).h.setText(x0.l(R.string.videopk_level_next_countdown_tips, new Object[]{com.yy.hiyo.pk.video.business.e.a.a(r6)}));
            return;
        }
    }

    static {
        h = new b(null);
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
    public PkLevelInfoItem(@NotNull com.yy.hiyo.pk.databinding.l r20, @NotNull com.yy.hiyo.pk.video.business.invite.ui.b r21, @NotNull List<WeakReference<CommonEffectsPlayer>> r22) {
        Intrinsics.checkNotNullParameter(r20, "binding");
        Intrinsics.checkNotNullParameter(r21, "listener");
        Intrinsics.checkNotNullParameter(r22, "cacheViews");
        super(r20.b());
        this.b = r20;
        this.c = r21;
        this.d = new com.yy.hiyo.channel.pk.b(new c(this));
        me.drakeet.multitype.f r2 = new me.drakeet.multitype.f();
        this.f = r2;
        ArrayList r4 = new ArrayList();
        this.g = r4;
        YYTextView r5 = r20.f;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.levelAwardNoTv");
        com.yy.weight.extensions.k.H(r5);
        com.yy.weight.extensions.k.k(r20.m, 0, new AnonymousClass1(this), 1, null);
        com.yy.weight.extensions.k.k(r20.k, 0, new AnonymousClass2(this), 1, null);
        com.yy.weight.extensions.k.k(r20.g, 0, new AnonymousClass3(this), 1, null);
        com.yy.weight.extensions.k.k(r20.d, 0, new AnonymousClass4(this), 1, null);
        r20.c.addItemDecoration(new a(this));
        r2.w(com.yy.hiyo.pk.video.data.entity.l.class, r.c.a(r22));
        r2.y(r4);
        r20.c.setAdapter(r2);
    }

    public static final /* synthetic */ com.yy.hiyo.pk.databinding.l s(PkLevelInfoItem r0) {
        return r0.b;
    }

    public static final /* synthetic */ com.yy.hiyo.pk.video.business.invite.ui.b t(PkLevelInfoItem r0) {
        return r0.c;
    }

    public static final /* synthetic */ List u(PkLevelInfoItem r0) {
        return r0.g;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        if (this.d.b() <= 0) goto L6;
        this.d.f();
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        this.d.e();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.pk.video.data.entity.d r1) {
        v(r1);
    }

    @SuppressLint({"SetTextI18n", "NotifyDataSetChanged"})
    public void v(@NotNull com.yy.hiyo.pk.video.data.entity.d r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.setData(r6);
        this.b.n.r3(r6.a(), r6.b(), r6.e(), r6.k());
        long r0 = r6.f();
        YYTextView r1 = this.b.f;
        if (r0 <= 0) goto L5;
        String r2 = "No." + r6.f();
    L6:
        r1.setText(r2);
        if ((r6.g() - SystemClock.elapsedRealtime()) <= 1000) goto L9;
        this.d.h(r6.g());
    L10:
        this.g.clear();
        this.g.addAll(r6.d());
        this.f.notifyDataSetChanged();
        return;
    L9:
        this.b.h.setText(x0.k(R.string.videopk_level_season_stop));
        goto L10
    L5:
        r2 = "--";
        goto L6
    }
}
