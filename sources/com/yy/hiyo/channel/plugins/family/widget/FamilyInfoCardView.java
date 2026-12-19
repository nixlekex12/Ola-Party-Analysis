package com.yy.hiyo.channel.plugins.family.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.plugins.family.base.component.FamilyBadgeView;
import com.yy.hiyo.channel.plugins.family.base.n;
import com.yy.hiyo.channel.plugins.family.base.q;
import com.yy.hiyo.channel.plugins.family.databinding.e;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundImageView;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class FamilyInfoCardView extends YYFrameLayout {

    @NotNull
    private final e a;

    @Nullable
    private Function2<? super Boolean, ? super String, Unit> b;
    private long c;

    public static final class a implements com.yy.appbase.callback.b<String> {
        final /* synthetic */ FamilyInfoCardView a;

        a(FamilyInfoCardView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(String r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            m.d("FamilyInfoCardView", "fetchFamilyTheme errCode: " + r2 + ", msg: " + r3, new Object[0]);
        }

        public void a(@Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            if (r2 == null) goto L6;
            FamilyInfoCardView.lc(this.a, r2);
            return;
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ FamilyInfoCardView a;

        public b(FamilyInfoCardView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Function2 r0 = FamilyInfoCardView.gc(this.a);
            if (r0 == null) goto L6;
            r0.invoke(Boolean.FALSE, "");
            return;
        }
    }

    public static final class c implements com.yy.appbase.callback.b<q> {
        final /* synthetic */ FamilyInfoCardView a;

        c(FamilyInfoCardView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(q r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            m.d("FamilyInfoCardView", "requestData errCode: " + r2 + ", msg: " + r3, new Object[0]);
            FamilyInfoCardView.hc(this.a);
        }

        public void a(@Nullable q r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            if (r3 == null) goto L7;
            com.yy.hiyo.channel.plugins.family.base.c r5 = r3.a();
            if (r5 == null) goto L7;
            FamilyInfoCardView.jc(this.a, r5);
            Unit r6 = Unit.a;
        L8:
            if (r6 != null) goto L11;
            FamilyInfoCardView r7 = this.a;
            m.d("FamilyInfoCardView", "requestData family info is null", new Object[0]);
            FamilyInfoCardView.hc(r7);
            return;
        L11:
            return;
        L7:
            r6 = null;
            goto L8
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ FamilyInfoCardView a;
        final /* synthetic */ String b;

        public d(FamilyInfoCardView r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Function2 r0 = FamilyInfoCardView.gc(this.a);
            if (r0 == null) goto L6;
            r0.invoke(Boolean.TRUE, this.b);
            return;
        }
    }

    @JvmOverloads
    public FamilyInfoCardView(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        e r7 = e.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…CardViewBinding::inflate)");
        this.a = r7;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = e.c(r8, this, true);
        goto L7
    }

    public /* synthetic */ FamilyInfoCardView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static final /* synthetic */ Function2 gc(FamilyInfoCardView r0) {
        return r0.b;
    }

    public static final /* synthetic */ void hc(FamilyInfoCardView r0) {
        r0.hide();
    }

    private final void hide() {
        u.X(new b(this), 0);
    }

    public static final /* synthetic */ void jc(FamilyInfoCardView r0, com.yy.hiyo.channel.plugins.family.base.c r1) {
        r0.uc(r1);
    }

    public static final /* synthetic */ void lc(FamilyInfoCardView r0, String r1) {
        r0.wc(r1);
    }

    private final void mc(com.yy.hiyo.channel.plugins.family.base.c r4) {
        n r0 = (n) ServiceManagerProxy.getService(n.class);
        Integer r1 = r4.a().first_type;
        Intrinsics.checkNotNullExpressionValue(r1, "familyInfo.cInfo.first_type");
        int r2 = r1.intValue();
        Integer r5 = r4.a().second_type;
        Intrinsics.checkNotNullExpressionValue(r5, "familyInfo.cInfo.second_type");
        r0.i6(r2, r5.intValue(), new a(this));
    }

    private final void pc() {
        if (this.c > 0) goto L6;
        hide();
        return;
    L6:
        ((n) ServiceManagerProxy.getService(n.class)).Kj(this.c, new c(this));
    }

    private final void qc(String r4) {
        u.X(new d(this, r4), 0);
    }

    private final void uc(com.yy.hiyo.channel.plugins.family.base.c r6) {
        Boolean r0 = r6.a().is_private;
        Intrinsics.checkNotNullExpressionValue(r0, "familyInfo.cInfo.is_private");
        if (r0.booleanValue() == false) goto L5;
        m.l("FamilyInfoCardView", "showFamilyModuleView private and hide", new Object[0]);
        hide();
        return;
    L5:
        String r1 = r6.a().cid;
        Intrinsics.checkNotNullExpressionValue(r1, "familyInfo.cInfo.cid");
        qc(r1);
        RoundImageView r2 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r2, "contentBinding.familyIcon");
        float r3 = 50;
        k.q(r2, r6.c(), w0.d(r3), w0.d(r3));
        this.a.d.setText(r6.l());
        this.a.c.setSource("6");
        FamilyBadgeView r4 = this.a.c;
        Intrinsics.checkNotNullExpressionValue(r4, "contentBinding.familyMedal");
        FamilyBadgeView.k(r4, r6, false, 2, null);
        this.a.h.setText(xc(r6));
        mc(r6);
    }

    private final void wc(String r2) {
        this.a.f.setText(r2);
    }

    private final String xc(com.yy.hiyo.channel.plugins.family.base.c r4) {
        StringBuilder r0 = new StringBuilder();
        r0.append(r4.k());
        r0.append('/');
        r0.append(r4.g());
        return r0.toString();
    }

    public final long getUid() {
        return this.c;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setUid(long r4) {
        long r0 = this.c;
        this.c = r4;
        if (r0 == r4) goto L6;
        pc();
        return;
    }

    public final void setVisibleListener(@Nullable Function2<? super Boolean, ? super String, Unit> r1) {
        this.b = r1;
    }
}
