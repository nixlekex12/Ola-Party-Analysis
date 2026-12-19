package com.yy.hiyo.channel.component.contributionnew;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.databinding.p2;
import com.yy.weight.extensions.k;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.partylive.EntranceBgType;
import net.ihago.money.api.partylive.EntranceInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class NewContributionView2 extends YYFrameLayout implements com.yy.hiyo.channel.component.contributionnew.a {

    @NotNull
    private static final a c = null;

    @NotNull
    private final p2 a;

    @Nullable
    private EntranceInfo b;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
    }

    @JvmOverloads
    public NewContributionView2(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        p2 r7 = p2.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…tionNew2Binding::inflate)");
        this.a = r7;
        YYTextView r8 = r7.d;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.leftTv");
        k.D(r8, FontUtils.FontType.HagoTitle);
        YYTextView r9 = r7.f;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.msgTv");
        k.D(r9, FontUtils.FontType.HagoNumber);
        setOnClickListener(new c(this));
        setContentVisible(false);
        r7.b();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r10 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r7 = p2.c(r10, this, true);
        goto L7
    }

    public /* synthetic */ NewContributionView2(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ void gc(NewContributionView2 r0, View r1) {
        hc(r0, r1);
    }

    private static final void hc(NewContributionView2 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.cbase.channelhiido.a.a.R2();
        i0 r2 = (i0) ServiceManagerProxy.getService(i0.class);
        EntranceInfo r3 = r0.b;
        if (r3 == null) goto L5;
        String r4 = r3.jump_url;
    L6:
        r2.nO(r4);
        return;
    L5:
        r4 = null;
        goto L6
    }

    private final void setContentVisible(boolean r2) {
        YYConstraintLayout r0 = this.a.b;
        if (r2 == false) goto L5;
        int r3 = 0;
    L6:
        r0.setVisibility(r3);
        return;
    L5:
        r3 = 8;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.contributionnew.a
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.channel.component.contributionnew.a
    public void setData(@Nullable EntranceInfo r6) {
        this.b = r6;
        if (r6 != null) goto L5;
    L36:
        StringBuilder r2 = new StringBuilder();
        r2.append("return setData is_open ");
        if (r6 == null) goto L39;
        Boolean r7 = r6.is_open;
    L40:
        r2.append(r7);
        m.l("NewContributionView", r2.toString(), new Object[0]);
        setContentVisible(false);
        return;
    L39:
        r7 = null;
        goto L40
    L5:
        if (r6.is_open.booleanValue() == false) goto L36;
        if (this.a.b.getVisibility() == 0) goto L10;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.S2();
    L10:
        setContentVisible(true);
        m.l("NewContributionView", "setData is_open " + r6.is_open + ", " + r6.icon_msg + ", " + r6.msg, new Object[0]);
        this.a.d.setText(r6.icon_msg);
        this.a.f.setText(r6.msg);
        float r3 = (float) 19;
        g.C(this.a.c, r6.icon, w0.d(r3), w0.d(r3));
        Integer r8 = r6.bg_type;
        int r0 = EntranceBgType.kUriBgTypeFirst.getValue();
        if (r8 != null) goto L14;
    L17:
        int r1 = EntranceBgType.kUriBgTypeSecond.getValue();
        if (r8 != null) goto L21;
    L23:
        int r4 = EntranceBgType.kUriBgTypeThird.getValue();
        if (r8 != null) goto L27;
    L29:
        int r5 = EntranceBgType.kUriBgTypeFourth.getValue();
        if (r8 != null) goto L33;
        return;
    L33:
        if (r8.intValue() != r5) goto L42;
        RecycleImageView r9 = this.a.g;
        int r10 = R.drawable.bg_contribution_4_new;
    L16:
        r9.setBackgroundResource(r10);
        return;
    L42:
        return;
    L27:
        if (r8.intValue() != r4) goto L29;
        r9 = this.a.g;
        r10 = R.drawable.bg_contribution_3_new;
        goto L16
    L21:
        if (r8.intValue() != r1) goto L23;
        r9 = this.a.g;
        r10 = R.drawable.bg_contribution_2_new;
        goto L16
    L14:
        if (r8.intValue() != r0) goto L17;
        r9 = this.a.g;
        r10 = R.drawable.bg_contribution_1_new;
        goto L16
    }
}
