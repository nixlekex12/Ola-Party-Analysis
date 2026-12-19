package com.yy.hiyo.channel.plugins.pickme.ui.dialog.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.pickme.databinding.d;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import net.ihago.room.srv.makefriend.CPDiamond;
import net.ihago.room.srv.makefriend.CPShowConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class CPLevelIntroView extends YYLinearLayout {

    @NotNull
    private final d a;

    @NotNull
    private final f b;

    @NotNull
    private final List<CPShowConfig> c;

    @NotNull
    private final b d;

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
    public CPLevelIntroView(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        d r8 = d.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Vie…velIntroBinding::inflate)");
        this.a = r8;
        f r9 = new f();
        this.b = r9;
        ArrayList r0 = new ArrayList();
        this.c = r0;
        setOrientation(1);
        CommonExtensionsKt.s(r9, CPShowConfig.class, CPLevelIntroView$1$1.INSTANCE);
        r9.y(r0);
        r8.d.setAdapter(r9);
        b r10 = new b();
        this.d = r10;
        r8.d.addItemDecoration(r10);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r11 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r8 = d.b(r11, this);
        goto L7
    }

    public /* synthetic */ CPLevelIntroView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final boolean r() {
        YYTextView r0 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.cpLevelCurrentValueTv");
        if (r0.getVisibility() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final void s(boolean r2) {
        if (r2 == false) goto L5;
        YYTextView r3 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.cpLevelCurrentValueTv");
        k.Y(r3);
        return;
    L5:
        YYTextView r4 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.cpLevelCurrentValueTv");
        k.E(r4);
    }

    public final void setBottomPadding(int r2) {
        this.d.b(r2);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void setLevelList(@NotNull List<CPShowConfig> r3) {
        Intrinsics.checkNotNullParameter(r3, "list");
        this.d.d(r3.size());
        this.c.clear();
        this.c.addAll(r3);
        this.b.notifyDataSetChanged();
    }

    public final void setRuleConfig(@NotNull CPDiamond r5) {
        Intrinsics.checkNotNullParameter(r5, "config");
        YYTextView r0 = this.a.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.cpLevelRuleTips");
        k.Y(r0);
        this.a.c.setText(x0.l(R.string.pickme_cp_level_info_desc2, new Object[]{r5.cp_gift, r5.common_gift}));
    }

    public final void u(long r3) {
        this.a.b.setText(x0.l(R.string.pickme_cp_level_info_desc3, new Object[]{Long.valueOf(r3)}));
    }
}
