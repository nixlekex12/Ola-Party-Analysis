package com.yy.hiyo.channel.component.profile.profilecard.widget;

import android.widget.ImageView;
import androidx.lifecycle.t;
import com.live.party.R;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.bean.z;
import com.yy.hiyo.channel.plugins.family.base.component.FamilyBadgeView;
import com.yy.hiyo.mvp.base.x;
import com.yy.weight.extensions.k;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.family.FamilyLvConf;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class ProfileFamilyView$setBadge$1 extends com.yy.appbase.callback.a<com.yy.hiyo.channel.plugins.family.base.c> {
    final /* synthetic */ ProfileFamilyView a;
    final /* synthetic */ z b;

    ProfileFamilyView$setBadge$1(ProfileFamilyView r1, z r2) {
        this.a = r1;
        this.b = r2;
    }

    public static /* synthetic */ void a(WeakReference r0, FamilyLvConf r1) {
        c(r0, r1);
    }

    private static final void c(WeakReference r1, FamilyLvConf r2) {
        Intrinsics.checkNotNullParameter(r1, "$iconView");
        ImageView r3 = (ImageView) r1.get();
        if (r3 == null) goto L10;
        StringBuilder r0 = new StringBuilder();
        if (r2 == null) goto L7;
        String r4 = r2.icon;
    L8:
        r0.append(r4);
        r0.append(x1.s(75));
        com.yy.base.imageloader.g.Q(r3, r0.toString());
        return;
    L7:
        r4 = null;
        goto L8
    }

    @Override // com.yy.appbase.callback.a, com.yy.appbase.callback.b
    public /* bridge */ /* synthetic */ void O1(Object r1, Object[] r2) {
        b((com.yy.hiyo.channel.plugins.family.base.c) r1, r2);
    }

    public void b(@NotNull com.yy.hiyo.channel.plugins.family.base.c r4, @NotNull Object... r5) {
        Intrinsics.checkNotNullParameter(r4, "info");
        Intrinsics.checkNotNullParameter(r5, "ext");
        Integer r0 = null;
        if (r4.m() == false) goto L5;
        FamilyBadgeView r6 = ProfileFamilyView.u(this.a).c;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.lvIv");
        FamilyBadgeView.k(r6, r4, false, 2, null);
        FamilyBadgeView r7 = ProfileFamilyView.u(this.a).c;
        final ProfileFamilyView r1 = this.a;
        r7.setOnJumpListener(new ProfileFamilyView$setBadge$1$onSuccess$1(r1));
        return;
    L5:
        FamilyBadgeView r8 = ProfileFamilyView.u(this.a).c;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.lvIv");
        k.Y(r8);
        z r9 = this.b;
        if (r9 == null) goto L9;
        r0 = Integer.valueOf(r9.e());
    L9:
        if (r0 != null) goto L12;
    L15:
        if (r0 == null) goto L21;
        if (r0.intValue() != 2) goto L21;
        FamilyBadgeView r10 = ProfileFamilyView.u(this.a).c;
        int r11 = R.drawable.im_family_baiyin;
    L14:
        com.yy.base.imageloader.g.P(r10, r11);
    L26:
        final WeakReference r12 = new WeakReference(ProfileFamilyView.u(this.a).c);
        z r13 = this.b;
        if (r13 == null) goto L33;
        t<FamilyLvConf> r14 = r13.b();
        if (r14 == null) goto L34;
        r14.j(x.c.a(this.a), new e(r12));
        return;
    L34:
        return;
    L33:
        return;
    L21:
        if (r0 == null) goto L26;
        if (r0.intValue() != 3) goto L26;
        r10 = ProfileFamilyView.u(this.a).c;
        r11 = R.drawable.im_family_huangjin;
        goto L14
    L12:
        if (r0.intValue() != 1) goto L15;
        r10 = ProfileFamilyView.u(this.a).c;
        r11 = R.drawable.im_family_qingtong;
        goto L14
    }
}
