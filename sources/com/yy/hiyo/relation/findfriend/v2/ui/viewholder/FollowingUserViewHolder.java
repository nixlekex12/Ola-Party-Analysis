package com.yy.hiyo.relation.findfriend.v2.ui.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.user.official.HagoOfficialLabel;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class FollowingUserViewHolder extends BaseNormalUserViewHolder<com.yy.hiyo.relation.findfriend.v2.data.c.a> {

    @NotNull
    public static final a i = null;
    private final YYTextView g;
    private final HagoOfficialLabel h;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.relation.findfriend.v2.ui.viewholder.FollowingUserViewHolder$a$a, reason: collision with other inner class name */
        public static final class C2291a extends BaseItemBinder<com.yy.hiyo.relation.findfriend.v2.data.c.a, FollowingUserViewHolder> {
            C2291a() {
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
            protected FollowingUserViewHolder q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.item_find_friend_following_user, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(\n      …lse\n                    )");
                return new FollowingUserViewHolder(r6);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.relation.findfriend.v2.data.c.a, FollowingUserViewHolder> a() {
            return new C2291a();
        }
    }

    public static final class b implements com.yy.appbase.service.callback.d {
        final /* synthetic */ FollowingUserViewHolder a;

        b(FollowingUserViewHolder r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.d
        public void a(boolean r2) {
            HagoOfficialLabel r0 = FollowingUserViewHolder.v(this.a);
            if (r0 == null) goto L10;
            if (r2 == false) goto L7;
            int r3 = 0;
        L8:
            r0.setVisibility(r3);
            return;
        L7:
            r3 = 8;
            goto L8
        }

        @Override // com.yy.appbase.service.callback.d
        public void onFailed() {
            HagoOfficialLabel r0 = FollowingUserViewHolder.v(this.a);
            if (r0 == null) goto L7;
            r0.setVisibility(8);
            return;
        }
    }

    static {
        i = new a(null);
    }

    public FollowingUserViewHolder(@NotNull View r8) {
        Intrinsics.checkNotNullParameter(r8, "itemView");
        super(r8);
        YYTextView r1 = (YYTextView) r8.findViewById(R.id.tv_play);
        this.g = r1;
        this.h = (HagoOfficialLabel) r8.findViewById(R.id.hagoOfficialIv);
        k.k(r1, 0, new AnonymousClass1(this), 1, null);
    }

    public static final /* synthetic */ HagoOfficialLabel v(FollowingUserViewHolder r0) {
        return r0.h;
    }

    private final void x(long r3) {
        ((g0) ServiceManagerProxy.getService(g0.class)).Qt(r3, new b(this));
    }

    @Override // com.yy.hiyo.relation.findfriend.v2.ui.viewholder.BaseNormalUserViewHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        w((com.yy.hiyo.relation.findfriend.v2.data.c.a) r1);
    }

    @Override // com.yy.hiyo.relation.findfriend.v2.ui.viewholder.BaseNormalUserViewHolder
    public /* bridge */ /* synthetic */ void u(com.yy.hiyo.relation.findfriend.v2.data.c r1) {
        w((com.yy.hiyo.relation.findfriend.v2.data.c.a) r1);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void w(@NotNull com.yy.hiyo.relation.findfriend.v2.data.c.a r12) {
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.DATA);
        super.u(r12);
        com.yy.hiyo.relation.findfriend.v2.a.a.n(getAdapterPosition() + 1, r12.m(), r12.c(), r12.a(), r12.b(), r12.d(), true, r12.l() ? 1 : 0);
        x(r12.m());
    }
}
