package com.yy.hiyo.relation.findfriend.v2.ui.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.hiyo.relation.findfriend.v2.data.g;
import com.yy.hiyo.relation.findfriend.v2.ui.widget.LeftIconAuthButton;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class GuideAuthorizeViewHolder extends com.yy.hiyo.relation.findfriend.v2.ui.viewholder.a<g> {

    @NotNull
    public static final a g = null;

    @NotNull
    private final FragmentActivity b;

    @NotNull
    private final LeftIconAuthButton c;

    @NotNull
    private final LeftIconAuthButton d;

    @NotNull
    private final LeftIconAuthButton f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.relation.findfriend.v2.ui.viewholder.GuideAuthorizeViewHolder$a$a, reason: collision with other inner class name */
        public static final class C2292a extends BaseItemBinder<g, GuideAuthorizeViewHolder> {
            final /* synthetic */ FragmentActivity b;

            C2292a(FragmentActivity r1) {
                this.b = r1;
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
            protected GuideAuthorizeViewHolder q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                FragmentActivity r1 = this.b;
                View r7 = r5.inflate(R.layout.item_find_firend_guide_authorize, r6, false);
                Intrinsics.checkNotNullExpressionValue(r7, "inflater.inflate(R.layou…authorize, parent, false)");
                return new GuideAuthorizeViewHolder(r1, r7);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<g, GuideAuthorizeViewHolder> a(@NotNull FragmentActivity r2) {
            Intrinsics.checkNotNullParameter(r2, "activity");
            return new C2292a(r2);
        }
    }

    static {
        g = new a(null);
    }

    public GuideAuthorizeViewHolder(@NotNull FragmentActivity r9, @NotNull View r10) {
        Intrinsics.checkNotNullParameter(r9, "activity");
        Intrinsics.checkNotNullParameter(r10, "itemView");
        super(r10);
        this.b = r9;
        View r11 = r10.findViewById(R.id.btn_contact);
        Intrinsics.checkNotNullExpressionValue(r11, "itemView.findViewById(R.id.btn_contact)");
        LeftIconAuthButton r1 = (LeftIconAuthButton) r11;
        this.c = r1;
        View r12 = r10.findViewById(R.id.btn_facebook);
        Intrinsics.checkNotNullExpressionValue(r12, "itemView.findViewById(R.id.btn_facebook)");
        LeftIconAuthButton r13 = (LeftIconAuthButton) r12;
        this.d = r13;
        View r14 = r10.findViewById(R.id.btn_zalo);
        Intrinsics.checkNotNullExpressionValue(r14, "itemView.findViewById(R.id.btn_zalo)");
        LeftIconAuthButton r15 = (LeftIconAuthButton) r14;
        this.f = r15;
        k.k(r1, 0, new AnonymousClass1(this), 1, null);
        k.k(r13, 0, new AnonymousClass2(this), 1, null);
        k.k(r15, 0, AnonymousClass3.INSTANCE, 1, null);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        v((g) r1);
    }

    @NotNull
    public final FragmentActivity u() {
        return this.b;
    }

    public void v(@NotNull g r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        LeftIconAuthButton r0 = this.d;
        int r2 = 0;
        if (r5.a() == false) goto L5;
        int r1 = 0;
    L6:
        r0.setVisibility(r1);
        LeftIconAuthButton r3 = this.f;
        if (r5.b() == true) goto L10;
        r2 = 8;
    L10:
        r3.setVisibility(r2);
        com.yy.hiyo.relation.findfriend.v2.a.a.g();
        return;
    L5:
        r1 = 8;
        goto L6
    }
}
