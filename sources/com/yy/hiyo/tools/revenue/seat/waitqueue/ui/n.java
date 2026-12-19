package com.yy.hiyo.tools.revenue.seat.waitqueue.ui;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.x0;
import com.yy.hiyo.tools.revenue.databinding.y;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class n extends BaseItemBinder.ViewHolder<com.yy.hiyo.channel.cbase.model.bean.c> {

    @NotNull
    public static final a d = null;

    @NotNull
    private final y b;

    @NotNull
    private final com.yy.hiyo.tools.revenue.seat.waitqueue.a c;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.tools.revenue.seat.waitqueue.ui.n$a$a, reason: collision with other inner class name */
        public static final class C2381a extends BaseItemBinder<com.yy.hiyo.channel.cbase.model.bean.c, n> {
            final /* synthetic */ com.yy.hiyo.tools.revenue.seat.waitqueue.a b;

            C2381a(com.yy.hiyo.tools.revenue.seat.waitqueue.a r1) {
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
            protected n q(@NotNull LayoutInflater r2, @NotNull ViewGroup r3) {
                Intrinsics.checkNotNullParameter(r2, "inflater");
                Intrinsics.checkNotNullParameter(r3, "parent");
                y r4 = y.c(r2, r3, false);
                Intrinsics.checkNotNullExpressionValue(r4, "inflate(inflater, parent, false)");
                return new n(r4, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.cbase.model.bean.c, n> a(@NotNull com.yy.hiyo.tools.revenue.seat.waitqueue.a r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            return new C2381a(r2);
        }
    }

    static {
        d = new a(null);
    }

    public n(@NotNull y r2, @NotNull com.yy.hiyo.tools.revenue.seat.waitqueue.a r3) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super(r2.b());
        this.b = r2;
        this.c = r3;
        r2.f.setOnClickListener(new j(this));
        r2.h.setOnClickListener(new k(this));
        r2.i.setOnLongClickListener(new l(this));
        r2.j.setOnClickListener(new m(this));
        YYTextView r4 = r2.m;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.sendGiftTotalValueTv");
        com.yy.weight.extensions.k.H(r4);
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
    private final void B(long r8) {
        SpannableStringBuilder r0 = new SpannableStringBuilder();
        r0.append(x0.k(R.string.queue_tips_jump_item_val));
        int r1 = r0.length();
        String r9 = String.valueOf(r8);
        r0.append(r9);
        r0.setSpan(new ForegroundColorSpan(Color.parseColor("#FF9A22")), r1, r9.length() + r1, 17);
        int r10 = r0.length();
        r0.append(" ");
        Drawable r11 = x0.e(R.drawable.icon_diamond_36);
        r11.setBounds(0, CommonExtensionsKt.d(1).intValue(), CommonExtensionsKt.d(11).intValue(), CommonExtensionsKt.d(11).intValue());
        r0.setSpan(new com.yy.weight.d(r11, 2, CommonExtensionsKt.d(1).floatValue(), CommonExtensionsKt.d(1).floatValue()), r10, r10 + 1, 17);
        this.b.m.setText(r0);
    }

    public static /* synthetic */ boolean s(n r0, View r1) {
        return y(r0, r1);
    }

    public static /* synthetic */ void t(n r0, View r1) {
        w(r0, r1);
    }

    public static /* synthetic */ void u(n r0, View r1) {
        z(r0, r1);
    }

    public static /* synthetic */ void v(n r0, View r1) {
        x(r0, r1);
    }

    private static final void w(n r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c.u9(r0.getData().b());
    }

    private static final void x(n r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.tools.revenue.seat.waitqueue.a r3 = r1.c;
        com.yy.hiyo.channel.cbase.model.bean.c r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r3.wc(r4);
    }

    private static final boolean y(n r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c.Ra(r0);
        return true;
    }

    private static final void z(n r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.tools.revenue.seat.waitqueue.a r3 = r1.c;
        com.yy.hiyo.channel.cbase.model.bean.c r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r3.Db(r4);
    }

    public void A(@NotNull com.yy.hiyo.channel.cbase.model.bean.c r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.setData(r7);
        com.yy.base.imageloader.g.Q(this.b.f, r7.b().avatar);
        this.b.l.setText(r7.b().nick);
        this.b.g.setText(String.valueOf(getAdapterPosition() + 1));
        Long r0 = r7.b().sex;
        if (r0 != null) goto L6;
    L8:
        this.b.d.setImageResource(R.drawable.icon_round_male);
        YYLinearLayout r1 = this.b.c;
        int r3 = R.drawable.bg_channel_online_age_and_sex_male;
    L9:
        r1.setBackgroundResource(r3);
        int r2 = com.yy.base.utils.m.e(r7.b().birthday);
        this.b.b.setText(String.valueOf(r2));
        if (r7.c() == false) goto L15;
        YYImageView r4 = this.b.h;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.iconDelIv");
        com.yy.weight.extensions.k.Y(r4);
        YYImageView r5 = this.b.i;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.iconMoveIv");
        com.yy.weight.extensions.k.Y(r5);
        if (getAdapterPosition() == 0) goto L16;
        YYImageView r6 = this.b.j;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.iconTopIv");
        com.yy.weight.extensions.k.Y(r6);
    L18:
        if (r7.a() <= 0) goto L20;
        YYTextView r8 = this.b.m;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.sendGiftTotalValueTv");
        com.yy.weight.extensions.k.Y(r8);
        B(r7.a());
        return;
    L20:
        YYTextView r9 = this.b.m;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.sendGiftTotalValueTv");
        com.yy.weight.extensions.k.E(r9);
        return;
    L16:
        YYImageView r10 = this.b.j;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.iconTopIv");
        com.yy.weight.extensions.k.E(r10);
        goto L18
    L15:
        YYImageView r11 = this.b.h;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.iconDelIv");
        com.yy.weight.extensions.k.E(r11);
        YYImageView r12 = this.b.i;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.iconMoveIv");
        com.yy.weight.extensions.k.E(r12);
        goto L16
    L6:
        if (r0.longValue() != 0) goto L8;
        this.b.d.setImageResource(R.drawable.icon_round_female);
        r1 = this.b.c;
        r3 = R.drawable.bg_channel_online_age_and_sex_female;
        goto L9
    }

    public final void C(boolean r2) {
        if (r2 == false) goto L5;
        YYView r3 = this.b.n;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.tvLine");
        com.yy.weight.extensions.k.E(r3);
        View r4 = this.itemView;
        int r0 = R.drawable.icon_pick_me_list_item_bg;
    L6:
        r4.setBackgroundResource(r0);
        return;
    L5:
        YYView r5 = this.b.n;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.tvLine");
        com.yy.weight.extensions.k.Y(r5);
        r4 = this.itemView;
        r0 = x0.b(R.color.transparent);
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.channel.cbase.model.bean.c r1) {
        A(r1);
    }
}
