package com.yy.hiyo.relation.findfriend.v2.ui.viewholder;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.utils.w0;
import com.yy.hiyo.relation.findfriend.v2.data.n;
import com.yy.hiyo.relation.findfriend.v2.ui.widget.CenterIconAuthButton;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class SlidableAuthViewHolder extends com.yy.hiyo.relation.findfriend.v2.ui.viewholder.a<n> {

    @NotNull
    public static final a h = null;
    private final int b;
    private final int c;
    private final CenterIconAuthButton d;
    private final CenterIconAuthButton f;
    private final CenterIconAuthButton g;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.relation.findfriend.v2.ui.viewholder.SlidableAuthViewHolder$a$a, reason: collision with other inner class name */
        public static final class C2297a extends BaseItemBinder<n, SlidableAuthViewHolder> {
            final /* synthetic */ Activity b;

            C2297a(Activity r1) {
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
            protected SlidableAuthViewHolder q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Activity r1 = this.b;
                View r7 = r5.inflate(R.layout.item_slidable_auth, r6, false);
                Intrinsics.checkNotNullExpressionValue(r7, "inflater.inflate(R.layou…able_auth, parent, false)");
                return new SlidableAuthViewHolder(r1, r7);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<n, SlidableAuthViewHolder> a(@NotNull Activity r2) {
            Intrinsics.checkNotNullParameter(r2, "activity");
            return new C2297a(r2);
        }
    }

    static {
        h = new a(null);
    }

    public SlidableAuthViewHolder(@NotNull final Activity r9, @NotNull View r10) {
        Intrinsics.checkNotNullParameter(r9, "activity");
        Intrinsics.checkNotNullParameter(r10, "itemView");
        super(r10);
        this.b = (int) (w0.i() - CommonExtensionsKt.d(30).floatValue());
        this.c = (int) CommonExtensionsKt.d(180).floatValue();
        CenterIconAuthButton r1 = (CenterIconAuthButton) r10.findViewById(R.id.btn_contact);
        this.d = r1;
        CenterIconAuthButton r0 = (CenterIconAuthButton) r10.findViewById(R.id.btn_facebook);
        this.f = r0;
        CenterIconAuthButton r11 = (CenterIconAuthButton) r10.findViewById(R.id.btn_zalo);
        this.g = r11;
        k.k(r1, 0, new AnonymousClass1(r9, this), 1, null);
        k.k(r0, 0, new AnonymousClass2(r9, this), 1, null);
        k.k(r11, 0, new AnonymousClass3(this), 1, null);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        u((n) r1);
    }

    public void u(@NotNull n r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.setData(r7);
        CenterIconAuthButton r0 = this.d;
        boolean r2 = true;
        int r3 = 8;
        if (r7.a() == false) goto L12;
        com.yy.hiyo.relation.findfriend.v2.a r1 = com.yy.hiyo.relation.findfriend.v2.a.a;
        if (r7.b() == true) goto L7;
    L10:
        boolean r5 = true;
    L11:
        r1.b(r5);
        int r4 = 0;
    L13:
        r0.setVisibility(r4);
        CenterIconAuthButton r6 = this.f;
        if (r7.b() == false) goto L23;
        com.yy.hiyo.relation.findfriend.v2.a r8 = com.yy.hiyo.relation.findfriend.v2.a.a;
        if (r7.a() == true) goto L18;
    L21:
        boolean r9 = true;
    L22:
        r8.d(r9);
        int r10 = 0;
    L24:
        r6.setVisibility(r10);
        CenterIconAuthButton r11 = this.g;
        if (r7.c() == false) goto L33;
        com.yy.hiyo.relation.findfriend.v2.a r12 = com.yy.hiyo.relation.findfriend.v2.a.a;
        if (r7.a() == true) goto L29;
    L32:
        r12.p(r2);
        r3 = 0;
        goto L33
    L29:
        if (r7.b() == false) goto L32;
        r2 = false;
    L33:
        r11.setVisibility(r3);
        if (this.d.getVisibility() != 0) goto L42;
        if (this.f.getVisibility() == 0) goto L42;
        if (this.g.getVisibility() == 0) goto L42;
        CenterIconAuthButton r13 = this.d;
    L40:
        ViewGroup.LayoutParams r14 = r13.getLayoutParams();
        int r15 = this.b;
    L56:
        r14.width = r15;
        return;
    L42:
        if (this.d.getVisibility() == 0) goto L49;
        if (this.f.getVisibility() != 0) goto L49;
        if (this.g.getVisibility() == 0) goto L49;
        r13 = this.f;
    L49:
        if (this.d.getVisibility() != 0) goto L51;
    L55:
        ViewGroup.LayoutParams r16 = this.d.getLayoutParams();
        r16.width = this.c;
        ViewGroup.LayoutParams r17 = this.f.getLayoutParams();
        r17.width = this.c;
        r14 = this.g.getLayoutParams();
        r15 = this.c;
        goto L56
    L51:
        if (this.f.getVisibility() == 0) goto L55;
        if (this.g.getVisibility() != 0) goto L55;
        r13 = this.g;
        goto L40
    L18:
        if (r7.c() == false) goto L21;
        r9 = false;
        goto L22
    L23:
        r10 = 8;
        goto L24
    L7:
        if (r7.c() == false) goto L10;
        r5 = false;
        goto L11
    L12:
        r4 = 8;
        goto L13
    }
}
