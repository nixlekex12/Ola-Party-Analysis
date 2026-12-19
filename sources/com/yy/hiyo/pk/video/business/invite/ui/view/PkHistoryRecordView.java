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
import com.yy.hiyo.pk.databinding.a0;
import com.yy.hiyo.pk.video.business.invite.vh.s;
import com.yy.hiyo.pk.video.business.invite.vh.t;
import com.yy.hiyo.pk.video.data.entity.i;
import com.yy.hiyo.pk.video.data.entity.j;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class PkHistoryRecordView extends YYConstraintLayout {

    @NotNull
    private final a0 d;

    @NotNull
    private final f f;

    @NotNull
    private final List<com.yy.hiyo.pk.video.data.entity.a> g;

    @Nullable
    private View.OnClickListener h;

    public static final class a extends RecyclerView.l {
        final /* synthetic */ PkHistoryRecordView a;

        a(PkHistoryRecordView r1) {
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
            if (r6 != (PkHistoryRecordView.s3(this.a).size() - 1)) goto L7;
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
    public PkHistoryRecordView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        super(r8, r9);
        Context r10 = getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "context");
        LayoutInflater r11 = LayoutInflater.from(r10);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");     // Catch: Exception -> L5
        a0 r12 = a0.b(r11, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r12, "bindingInflate(this, Vie…ryRecordBinding::inflate)");
        this.d = r12;
        f r13 = new f();
        this.f = r13;
        ArrayList r0 = new ArrayList();
        this.g = r0;
        setBackgroundColor(x0.b(R.color.color_272735));
        r13.w(i.class, s.c.a());
        r13.w(j.class, t.c.a());
        r13.y(r0);
        r12.d.addItemDecoration(new a(this));
        r12.d.setAdapter(r13);
        k.k(r12.b, 0, new AnonymousClass2(this), 1, null);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r10, e);
        LayoutInflater r14 = LayoutInflater.from(r10);
        Intrinsics.checkNotNullExpressionValue(r14, "from(context)");
        r12 = a0.b(r14, this);
        goto L7
    }

    public /* synthetic */ PkHistoryRecordView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static final /* synthetic */ View.OnClickListener r3(PkHistoryRecordView r0) {
        return r0.h;
    }

    public static final /* synthetic */ List s3(PkHistoryRecordView r0) {
        return r0.g;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setOnBackListener(@NotNull View.OnClickListener r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.h = r2;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void t3(@NotNull i r2, @NotNull List<j> r3) {
        Intrinsics.checkNotNullParameter(r2, "info");
        Intrinsics.checkNotNullParameter(r3, "list");
        this.g.clear();
        this.g.add(r2);
        this.g.addAll(r3);
        this.f.notifyDataSetChanged();
    }
}
