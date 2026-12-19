package com.yy.hiyo.relation.findfriend.v2.ui.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.srv.follow.EPath;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class UnfollowUserViewHolder extends BaseNormalUserViewHolder<com.yy.hiyo.relation.findfriend.v2.data.c.b> {

    @NotNull
    public static final a i = null;
    private final YYTextView g;

    @NotNull
    private final com.yy.base.event.kvo.helper.a h;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.relation.findfriend.v2.ui.viewholder.UnfollowUserViewHolder$a$a, reason: collision with other inner class name */
        public static final class C2300a extends BaseItemBinder<com.yy.hiyo.relation.findfriend.v2.data.c.b, UnfollowUserViewHolder> {
            C2300a() {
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
            protected UnfollowUserViewHolder q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.item_find_friend_unfollow_user, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…llow_user, parent, false)");
                return new UnfollowUserViewHolder(r6);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.relation.findfriend.v2.data.c.b, UnfollowUserViewHolder> a() {
            return new C2300a();
        }
    }

    static {
        i = new a(null);
    }

    public UnfollowUserViewHolder(@NotNull View r7) {
        Intrinsics.checkNotNullParameter(r7, "itemView");
        super(r7);
        YYTextView r0 = (YYTextView) r7.findViewById(R.id.tv_follow);
        this.g = r0;
        this.h = new com.yy.base.event.kvo.helper.a(this);
        k.k(r0, 0, new AnonymousClass1(this), 1, null);
    }

    public static final /* synthetic */ void v(UnfollowUserViewHolder r0) {
        r0.w();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void w() {
        com.yy.hiyo.relation.base.a r1 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
        if (r1 == null) goto L15;
        RelationInfo r2 = r1.zE(((com.yy.hiyo.relation.findfriend.v2.data.c.b) getData()).m());
        if (r2 != null) goto L8;
        return;
    L8:
        if (r2.isFollow() == false) goto L10;
        s(((com.yy.hiyo.relation.findfriend.v2.data.c.b) getData()).m());
        com.yy.hiyo.relation.findfriend.v2.a.a.j(((com.yy.hiyo.relation.findfriend.v2.data.c.b) getData()).m(), ((com.yy.hiyo.relation.findfriend.v2.data.c.b) getData()).l(), false);
        return;
    L10:
        com.yy.hiyo.relation.base.a r3 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
        if (r3 == null) goto L13;
        com.yy.hiyo.relation.base.a.C2277a.b(r3, r2.getUid(), EPath.PATH_FROM_PLAY_WITH_FRIENDS.getValue(), null, null, 12, null);
    L13:
        com.yy.hiyo.relation.findfriend.v2.a.a.f(((com.yy.hiyo.relation.findfriend.v2.data.c.b) getData()).m());
        return;
    }

    @KvoMethodAnnotation(name = "relation", sourceClass = RelationInfo.class, thread = 1)
    public final void onFollowStatusChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        com.yy.base.event.kvo.e r3 = r2.t();
        Intrinsics.checkNotNullExpressionValue(r3, "event.source<RelationInfo>()");
        YYTextView r0 = this.g;
        if (((RelationInfo) r3).isFollow() == false) goto L5;
        int r4 = R.string.btn_find_friend_play;
    L6:
        r0.setText(x0.k(r4));
        return;
    L5:
        r4 = R.string.string_follow;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        this.h.a();
    }

    @Override // com.yy.hiyo.relation.findfriend.v2.ui.viewholder.BaseNormalUserViewHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        x((com.yy.hiyo.relation.findfriend.v2.data.c.b) r1);
    }

    @Override // com.yy.hiyo.relation.findfriend.v2.ui.viewholder.BaseNormalUserViewHolder
    public /* bridge */ /* synthetic */ void u(com.yy.hiyo.relation.findfriend.v2.data.c r1) {
        x((com.yy.hiyo.relation.findfriend.v2.data.c.b) r1);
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
    public void x(@NotNull com.yy.hiyo.relation.findfriend.v2.data.c.b r13) {
        Intrinsics.checkNotNullParameter(r13, RemoteMessageConst.DATA);
        super.u(r13);
        com.yy.hiyo.relation.base.a r0 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
        if (r0 == null) goto L9;
        RelationInfo r1 = r0.zE(r13.m());
        if (r1 == null) goto L10;
        this.h.d(r1);
        com.yy.hiyo.relation.findfriend.v2.a.a.n(getAdapterPosition() + 1, r13.m(), r13.c(), r13.a(), r13.b(), r13.d(), r1.isFollow(), r13.l() ? 1 : 0);
        return;
    L10:
        return;
    }
}
