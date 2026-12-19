package com.yy.hiyo.pk.video.business.invite.ui.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.x0;
import com.yy.hiyo.pk.databinding.z;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import net.ihago.money.api.pksys.Explain;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class PkHelpIntroView extends YYConstraintLayout {

    @Nullable
    private View.OnClickListener d;

    @NotNull
    private final z f;

    @NotNull
    private final f g;

    @NotNull
    private final List<Explain> h;

    public static final class a extends RecyclerView.l {
        final /* synthetic */ PkHelpIntroView a;

        a(PkHelpIntroView r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            int r6 = r4.getChildAdapterPosition(r3);
            r2.top = CommonExtensionsKt.d(10).intValue();
            if (r6 != 0) goto L5;
        L7:
            int r7 = 0;
        L8:
            r2.bottom = r7;
            return;
        L5:
            if (r6 != (PkHelpIntroView.s3(this.a).size() - 1)) goto L7;
            r7 = CommonExtensionsKt.d(20).intValue();
            goto L8
        }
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
    @JvmOverloads
    public PkHelpIntroView(@NotNull Context r9, @Nullable AttributeSet r10) {
        Intrinsics.checkNotNullParameter(r9, "context");
        super(r9, r10);
        Context r11 = getContext();
        Intrinsics.checkNotNullExpressionValue(r11, "context");
        LayoutInflater r12 = LayoutInflater.from(r11);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");     // Catch: Exception -> L5
        z r13 = z.b(r12, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r13, "bindingInflate(this, Vie…rContentBinding::inflate)");
        this.f = r13;
        f r14 = new f();
        this.g = r14;
        ArrayList r0 = new ArrayList();
        this.h = r0;
        setBackgroundColor(x0.b(R.color.color_272735));
        k.k(r13.c, 0, new AnonymousClass1(this), 1, null);
        r14.w(Explain.class, com.yy.hiyo.pk.video.business.invite.vh.e.f.a());
        r14.y(r0);
        r13.b.addItemDecoration(new a(this));
        r13.b.setAdapter(r14);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r11, e);
        LayoutInflater r15 = LayoutInflater.from(r11);
        Intrinsics.checkNotNullExpressionValue(r15, "from(context)");
        r13 = z.b(r15, this);
        goto L7
    }

    public /* synthetic */ PkHelpIntroView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static final /* synthetic */ View.OnClickListener r3(PkHelpIntroView r0) {
        return r0.d;
    }

    public static final /* synthetic */ List s3(PkHelpIntroView r0) {
        return r0.h;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void setListData(@NotNull List<Explain> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.h.clear();
        this.h.addAll(r2);
        this.g.notifyDataSetChanged();
    }

    public final void setOnBackListener(@NotNull View.OnClickListener r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.d = r2;
    }
}
