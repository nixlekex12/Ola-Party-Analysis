package com.yy.hiyo.match_game.vh;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.FlexboxLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.hiyo.match_game.widget.FilterItemView;
import com.yy.hiyo.teamup.list.bean.FilterCategoryBean;
import com.yy.hiyo.teamup.list.bean.FilterContentBean;
import com.yy.weight.extensions.l;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class f extends BaseVH<FilterCategoryBean> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final com.yy.hiyo.match_game.databinding.c d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.match_game.vh.f$a$a, reason: collision with other inner class name */
        public static final class C2078a extends BaseItemBinder<FilterCategoryBean, f> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C2078a(com.yy.appbase.common.event.c r1) {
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
            protected f q(@NotNull LayoutInflater r2, @NotNull ViewGroup r3) {
                Intrinsics.checkNotNullParameter(r2, "inflater");
                Intrinsics.checkNotNullParameter(r3, "parent");
                com.yy.hiyo.match_game.databinding.c r4 = com.yy.hiyo.match_game.databinding.c.c(r2, r3, false);
                Intrinsics.checkNotNullExpressionValue(r4, "inflate(inflater, parent, false)");
                f r5 = new f(r4);
                r5.v(this.b);
                return r5;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<FilterCategoryBean, f> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C2078a(r2);
        }
    }

    static {
        f = new a(null);
    }

    public f(@NotNull com.yy.hiyo.match_game.databinding.c r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYLinearLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
    }

    public static /* synthetic */ void w(FilterCategoryBean r0, f r1, View r2) {
        y(r0, r1, r2);
    }

    private static final void y(FilterCategoryBean r5, f r6, View r7) {
        Intrinsics.checkNotNullParameter(r5, "$data");
        Intrinsics.checkNotNullParameter(r6, "this$0");
        if (Intrinsics.c(r5.getFieldType(), "selector") == false) goto L12;
        FlexboxLayout r8 = r6.d.b;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.flexboxLayout");
        Iterator<View> r9 = l.b(r8).iterator();
    L6:
        if (r9.hasNext() == false) goto L88;
        View r10 = r9.next();
        if ((r10 instanceof FilterItemView) == false) goto L6;
        FilterContentBean r0 = ((FilterItemView) r10).getData();
        if (r0 == null) goto L6;
        r0.select(Intrinsics.c(r10, r7));
        goto L6
    L88:
        return;
    L12:
        boolean r11 = r7 instanceof FilterItemView;
        View r1 = null;
        if (r11 == false) goto L15;
        FilterItemView r2 = (FilterItemView) r7;
    L16:
        if (r2 == null) goto L83;
        FilterContentBean r3 = r2.getData();
        if (r3 != null) goto L20;
        return;
    L20:
        if (r3.isSelect() == false) goto L22;
        r3.select(!r3.isSelect());
        return;
    L22:
        if (r11 == false) goto L24;
        FilterItemView r12 = (FilterItemView) r7;
    L26:
        if (r12 == null) goto L32;
        FilterContentBean r13 = r12.getData();
        if (r13 == null) goto L32;
        if (r13.getLimitless() != true) goto L32;
        boolean r14 = true;
    L33:
        if (r14 == false) goto L42;
        FlexboxLayout r15 = r6.d.b;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.flexboxLayout");
        Iterator<View> r16 = l.b(r15).iterator();
    L36:
        if (r16.hasNext() == false) goto L89;
        View r17 = r16.next();
        if ((r17 instanceof FilterItemView) == false) goto L36;
        FilterContentBean r4 = ((FilterItemView) r17).getData();
        if (r4 == null) goto L36;
        r4.select(Intrinsics.c(r17, r7));
        goto L36
    L89:
        return;
    L42:
        r3.select(!r3.isSelect());
        FlexboxLayout r18 = r6.d.b;
        Intrinsics.checkNotNullExpressionValue(r18, "binding.flexboxLayout");
        Iterator<View> r19 = l.b(r18).iterator();
    L44:
        if (r19.hasNext() == false) goto L58;
        View r20 = r19.next();
        View r21 = r20;
        if ((r21 instanceof FilterItemView) == false) goto L55;
        FilterContentBean r22 = ((FilterItemView) r21).getData();
        if (r22 != null) goto L50;
    L52:
        boolean r23 = false;
    L53:
        if (r23 == false) goto L55;
        boolean r24 = true;
    L56:
        if (r24 == false) goto L44;
        r1 = r20;
        goto L58
    L50:
        if (r22.getLimitless() != true) goto L52;
        r23 = true;
    L55:
        r24 = false;
    L58:
        View r25 = r1;
        if (r25 == null) goto L86;
        FilterContentBean r26 = ((FilterItemView) r25).getData();
        if (r26 == null) goto L87;
        r26.select(false);
        return;
    L87:
        return;
    L86:
        return;
    L32:
        r14 = false;
        goto L33
    L24:
        r12 = null;
        goto L26
    L83:
        return;
    L15:
        r2 = null;
        goto L16
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        x((FilterCategoryBean) r1);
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
    public void x(@NotNull final FilterCategoryBean r10) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
        super.setData(r10);
        this.d.c.setText(r10.getText());
        this.d.b.removeAllViews();
        Iterator<FilterContentBean> r0 = r10.getContentList().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        FilterContentBean r1 = r0.next();
        Context r3 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "itemView.context");
        FilterItemView r8 = new FilterItemView(r3, null, 0, 6, null);
        ViewGroup.MarginLayoutParams r2 = new ViewGroup.MarginLayoutParams(-2, CommonExtensionsKt.d(34).intValue());
        r2.setMarginEnd(CommonExtensionsKt.d(8).intValue());
        r2.bottomMargin = CommonExtensionsKt.d(15).intValue();
        r8.setLayoutParams(r2);
        Intrinsics.checkNotNullExpressionValue(r1, "filterBean");
        r8.setData(r1);
        this.d.b.addView(r8);
        r8.setOnClickListener(new e(r10, this));
        goto L4
    }
}
