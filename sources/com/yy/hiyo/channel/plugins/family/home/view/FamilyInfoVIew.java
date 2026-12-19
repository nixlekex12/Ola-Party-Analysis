package com.yy.hiyo.channel.plugins.family.home.view;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import biz.CCuteInfo;
import biz.CInfo;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.q1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.plugins.family.base.n;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.family.FamilyLevel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class FamilyInfoVIew extends YYFrameLayout {

    @NotNull
    private final com.yy.hiyo.channel.plugins.family.databinding.g a;

    public static final class a implements d1.f {
        a() {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void onSuccess(@Nullable String r1, int r2) {
            com.yy.hiyo.channel.plugins.family.base.g.a.v(String.valueOf(r2));
        }
    }

    public static final class b implements d1.f {
        b() {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void onSuccess(@Nullable String r1, int r2) {
            com.yy.hiyo.channel.plugins.family.base.g.a.B(String.valueOf(r2));
        }
    }

    public static final class c implements com.yy.appbase.callback.b<String> {
        final /* synthetic */ FamilyInfoVIew a;

        c(FamilyInfoVIew r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(String r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            FamilyInfoVIew.lc(this.a).m.setText(r2);
            YYTextView r4 = FamilyInfoVIew.lc(this.a).m;
            Intrinsics.checkNotNullExpressionValue(r4, "binding.tvCategory");
            com.yy.weight.extensions.k.Y(r4);
            View r5 = FamilyInfoVIew.lc(this.a).b;
            Intrinsics.checkNotNullExpressionValue(r5, "binding.divider");
            com.yy.weight.extensions.k.Y(r5);
        }
    }

    @JvmOverloads
    public FamilyInfoVIew(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.family.databinding.g r7 = com.yy.hiyo.channel.plugins.family.databinding.g.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…duleViewBinding::inflate)");
        this.a = r7;
        YYTextView r8 = r7.p;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.tvMember");
        com.yy.weight.extensions.k.H(r8);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = com.yy.hiyo.channel.plugins.family.databinding.g.c(r9, this, true);
        goto L7
    }

    public static /* synthetic */ void gc(com.yy.hiyo.channel.plugins.family.base.c r0, FamilyInfoVIew r1, View r2) {
        uc(r0, r1, r2);
    }

    public static /* synthetic */ void hc(FamilyInfoVIew r0, com.yy.hiyo.channel.plugins.family.base.c r1, View r2) {
        qc(r0, r1, r2);
    }

    public static /* synthetic */ void jc(com.yy.hiyo.channel.plugins.family.base.c r0, FamilyInfoVIew r1, View r2) {
        wc(r0, r1, r2);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.family.databinding.g lc(FamilyInfoVIew r0) {
        return r0.a;
    }

    private final void mc(com.yy.hiyo.channel.plugins.family.base.c r2) {
        ((l) ServiceManagerProxy.getService(l.class)).tm(r2.b()).t3().wd(new a());
    }

    private final void pc(com.yy.hiyo.channel.plugins.family.base.c r2) {
        ((l) ServiceManagerProxy.getService(l.class)).tm(r2.b()).t3().wd(new b());
    }

    private static final void qc(FamilyInfoVIew r1, com.yy.hiyo.channel.plugins.family.base.c r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$info");
        ClipboardManager r4 = q1.g(r1.getContext());
        CInfo r5 = r2.a();
        if (r5 == null) goto L7;
        CCuteInfo r6 = r5.ccute_info;
        if (r6 == null) goto L7;
        String r7 = r6.vcid;
    L9:
        if (r7 != null) goto L11;
        r7 = "";
    L11:
        r4.setPrimaryClip(ClipData.newPlainText("", r7));
        ToastUtils.l(r1.getContext(), R.string.channel_setting_copy_id);
        return;
    L7:
        r7 = null;
        goto L9
    }

    private final void setId(final com.yy.hiyo.channel.plugins.family.base.c r4) {
        YYTextView r0 = this.a.n;
        StringBuilder r1 = new StringBuilder();
        r1.append("ID:");
        CInfo r2 = r4.a();
        if (r2 == null) goto L7;
        CCuteInfo r3 = r2.ccute_info;
        if (r3 == null) goto L7;
        String r5 = r3.vcid;
    L8:
        r1.append(r5);
        r0.setText(r1.toString());
        this.a.n.setOnClickListener(new com.yy.hiyo.channel.plugins.family.home.view.c(this, r4));
        return;
    L7:
        r5 = null;
        goto L8
    }

    private final void setLevel(com.yy.hiyo.channel.plugins.family.base.c r4) {
        int r5 = (int) r4.e();
        if (r5 != FamilyLevel.FAMILY_LEVEL_BRONZE.getValue()) goto L7;
    L4:
        this.a.b().setBackgroundResource(R.drawable.family_bg_info_lv1);
        YYProgressBar r6 = this.a.j;
        Drawable r0 = x0.e(R.drawable.bg_family_level_progress_1);
    L5:
        r6.setProgressDrawable(r0);
        return;
    L7:
        if (r5 != FamilyLevel.FAMILY_LEVEL_SILVER.getValue()) goto L11;
        this.a.b().setBackgroundResource(R.drawable.family_bg_info_lv2);
        r6 = this.a.j;
        int r1 = R.drawable.bg_family_level_progress_2;
    L9:
        r0 = x0.e(r1);
        goto L5
    L11:
        if (r5 != FamilyLevel.FAMILY_LEVEL_GOLD.getValue()) goto L14;
        this.a.b().setBackgroundResource(R.drawable.family_bg_info_lv3);
        r6 = this.a.j;
        r1 = R.drawable.bg_family_level_progress_3;
        goto L9
    L14:
        if (r5 != FamilyLevel.FAMILY_LEVEL_PLATINUM.getValue()) goto L4;
        this.a.b().setBackgroundResource(R.drawable.family_bg_info_lv4);
        r6 = this.a.j;
        r1 = R.drawable.bg_family_level_progress_4;
        goto L9
    }

    private final void setProgress(com.yy.hiyo.channel.plugins.family.base.c r4) {
        this.a.j.setMax((int) r4.n());
        this.a.j.setProgress((int) r4.q());
    }

    private final void setRank(final com.yy.hiyo.channel.plugins.family.base.c r6) {
        long r0 = r6.o();
        if (r0 > 0) goto L5;
    L8:
        this.a.r.setText("NO.99+");
    L9:
        this.a.l.setOnClickListener(new d(r6, this));
        return;
    L5:
        if (r0 > 99) goto L8;
        this.a.r.setText("NO." + r0);
        goto L9
    }

    private final void setTheme(com.yy.hiyo.channel.plugins.family.base.c r5) {
        n r0 = (n) ServiceManagerProxy.getService(n.class);
        CInfo r1 = r5.a();
        Integer r2 = null;
        if (r1 == null) goto L5;
        Integer r3 = r1.first_type;
    L6:
        int r4 = 0;
        if (r3 != null) goto L9;
        int r6 = 0;
    L10:
        CInfo r7 = r5.a();
        if (r7 == null) goto L13;
        r2 = r7.second_type;
    L13:
        if (r2 == null) goto L16;
        r4 = r2.intValue();
    L16:
        r0.i6(r6, r4, new c(this));
        return;
    L9:
        r6 = r3.intValue();
        goto L10
    L5:
        r3 = null;
        goto L6
    }

    private static final void uc(com.yy.hiyo.channel.plugins.family.base.c r1, FamilyInfoVIew r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "$info");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r1.i());
        r2.mc(r1);
    }

    private static final void wc(com.yy.hiyo.channel.plugins.family.base.c r1, FamilyInfoVIew r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "$info");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r1.p());
        r2.pc(r1);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setInfo(@NotNull final com.yy.hiyo.channel.plugins.family.base.c r7) {
        Intrinsics.checkNotNullParameter(r7, "info");
        RoundImageView r0 = this.a.d;
        CInfo r1 = r7.a();
        String r2 = null;
        if (r1 == null) goto L5;
        String r3 = r1.avatar;
    L6:
        com.yy.base.imageloader.g.C(r0, r3, 66, 66);
        YYTextView r4 = this.a.q;
        CInfo r5 = r7.a();
        if (r5 == null) goto L9;
        r2 = r5.name;
    L9:
        r4.setText(r2);
        setId(r7);
        YYTextView r6 = this.a.p;
        StringBuilder r8 = new StringBuilder();
        r8.append(r7.k());
        r8.append('/');
        r8.append(r7.g());
        r6.setText(r8.toString());
        setTheme(r7);
        com.yy.base.imageloader.g.C(this.a.c, r7.h(), 35, 35);
        YYImageView r9 = this.a.c;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.ivBadge");
        int r10 = 0;
        YYProgressBar r11 = this.a.j;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.lvProgress");
        YYTextView r12 = this.a.o;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.tvLvName");
        YYView r13 = this.a.i;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.levelFeatureGuide");
        View[] r14 = {r9, r11, r12, r13};
    L10:
        if (r10 >= 4) goto L12;
        r14[r10].setOnClickListener(new e(r7, this));
        r10 = r10 + 1;
        goto L10
    L12:
        this.a.o.setText(r7.f());
        setRank(r7);
        setProgress(r7);
        setLevel(r7);
        return;
    L5:
        r3 = null;
        goto L6
    }
}
