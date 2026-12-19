package com.yy.hiyo.channel.component.familyparty.panel.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.z;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.databinding.c0;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundImageView;
import java.util.Date;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.familyparty.Act;
import net.ihago.money.api.familyparty.FamilyPartyConfigRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class FamilyPartyActivityConfirmLayout extends YYConstraintLayout {

    @NotNull
    private final c0 d;

    @Nullable
    private a f;

    @Nullable
    private com.yy.hiyo.channel.component.familyparty.panel.a g;

    @Nullable
    private Act h;

    public interface a {
        void a();

        void b();

        void c(@NotNull com.yy.hiyo.channel.component.familyparty.panel.a r1);
    }

    public FamilyPartyActivityConfirmLayout(@Nullable Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        c0 r7 = c0.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(\n        …inding::inflate\n        )");
        this.d = r7;
        t3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = c0.b(r8, this);
        goto L7
    }

    public FamilyPartyActivityConfirmLayout(@Nullable Context r2, @Nullable AttributeSet r3, int r4) {
        super(r2, r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        c0 r7 = c0.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(\n        …inding::inflate\n        )");
        this.d = r7;
        t3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = c0.b(r8, this);
        goto L7
    }

    public static /* synthetic */ void r3(FamilyPartyActivityConfirmLayout r0, View r1) {
        u3(r0, r1);
    }

    public static /* synthetic */ void s3(FamilyPartyActivityConfirmLayout r0, View r1) {
        v3(r0, r1);
    }

    private final void t3() {
        this.d.j.setOnClickListener(new d(this));
        this.d.k.setOnClickListener(new e(this));
    }

    private static final void u3(FamilyPartyActivityConfirmLayout r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.f;
        if (r2 == null) goto L6;
        r2.a();
        return;
    }

    private static final void v3(FamilyPartyActivityConfirmLayout r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.component.familyparty.panel.a r2 = r0.g;
        if (r2 == null) goto L8;
        a r3 = r0.f;
        if (r3 == null) goto L13;
        Intrinsics.e(r2);
        r3.c(r2);
        return;
    L13:
        return;
    L8:
        if (r0.h == null) goto L15;
        a r4 = r0.f;
        if (r4 == null) goto L16;
        r4.b();
        return;
    L16:
        return;
    }

    private final String w3(long r9, long r11) {
        com.yy.base.utils.d r0 = com.yy.base.utils.d.a;
        String r10 = r0.b(new Date(r9), "yyyyMMdd HHmm");
        List r12 = kotlin.text.h.J0(r0.b(new Date(r11), "yyyyMMdd HHmm"), new String[]{" "}, false, 0, 6, null);
        if (r12.size() == 2) goto L7;
        return "";
    L7:
        return r10 + '~' + ((String) r12.get(1));
    }

    private final void y3(String r3, String r4, boolean r5, long r6, long r8, String r10, String r11) {
        this.d.i.setText(r3);
        this.d.h.setText(r4);
        if (r5 == false) goto L5;
        this.d.j.setText(R.string.family_party_activity_confirm_back);
        this.d.k.setText(R.string.family_party_activity_configure_initiate);
        YYTextView r7 = this.d.k;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.mTvBtnCreate");
        k.Y(r7);
    L6:
        this.d.l.setText(w3(r6, r8));
        com.yy.base.imageloader.g.Q(this.d.g, r10);
        this.d.m.setText(r11);
        com.yy.hiyo.channel.component.familyparty.panel.a r9 = this.g;
        if (r9 == null) goto L10;
        r9.o(r3);
    L10:
        com.yy.hiyo.channel.component.familyparty.panel.a r12 = this.g;
        if (r12 == null) goto L15;
        r12.j(r4);
        return;
    L15:
        return;
    L5:
        this.d.j.setText(R.string.family_party_activity_confirm_cancel);
        YYTextView r13 = this.d.k;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.mTvBtnCreate");
        k.E(r13);
        goto L6
    }

    public final void B3(@Nullable Act r11, @Nullable String r12, @Nullable String r13) {
        this.h = r11;
        k.Y(this);
        if (r11 == null) goto L6;
        String r1 = r11.name;
        Intrinsics.checkNotNullExpressionValue(r1, "act.name");
        String r2 = r11.desc;
        Intrinsics.checkNotNullExpressionValue(r2, "act.desc");
        long r6 = 1000;
        y3(r1, r2, false, r11.start_at.longValue() * r6, r6 * r11.end_at.longValue(), r12, r13);
        return;
    }

    @Nullable
    public final a getMConfirmListener() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void hide() {
        this.h = null;
    }

    public final void setFamilyChannel(@NotNull e0 r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        RoundImageView r0 = this.d.f;
        z r3 = r2.E3().y6();
        if (r3 == null) goto L5;
        String r4 = r3.a();
    L6:
        com.yy.base.imageloader.g.Q(r0, r4);
        return;
    L5:
        r4 = null;
        goto L6
    }

    public final void setMConfirmListener(@Nullable a r1) {
        this.f = r1;
    }

    public final void z3(@NotNull com.yy.hiyo.channel.component.familyparty.panel.a r14, boolean r15) {
        Intrinsics.checkNotNullParameter(r14, "info");
        this.g = r14;
        k.Y(this);
        boolean r3 = true;
        if (r14.g().length() != 0) goto L5;
        boolean r2 = true;
    L7:
        if (r2 == false) goto L14;
        FamilyPartyConfigRes r4 = r14.a();
        if (r4 == null) goto L11;
        String r5 = r4.random_name;
    L12:
        if (r5 != null) goto L15;
        String r7 = "";
    L17:
        if (r14.b().length() == 0) goto L20;
        r3 = false;
    L20:
        if (r3 == false) goto L27;
        FamilyPartyConfigRes r6 = r14.a();
        if (r6 == null) goto L24;
        String r8 = r6.random_desc;
    L25:
        if (r8 != null) goto L28;
        String r9 = "";
    L29:
        long r10 = r14.f();
        long r11 = r14.c();
        MyJoinChannelItem r12 = r14.e();
        if (r12 == null) goto L32;
        String r13 = r12.channelAvatar;
    L33:
        MyJoinChannelItem r0 = r14.e();
        if (r0 == null) goto L36;
        String r1 = r0.name;
    L37:
        y3(r7, r9, r15, r10, r11, r13, r1);
        return;
    L36:
        r1 = null;
        goto L37
    L32:
        r13 = null;
    L28:
        r9 = r8;
        goto L29
    L24:
        r8 = null;
        goto L25
    L27:
        r8 = r14.b();
    L15:
        r7 = r5;
        goto L17
    L11:
        r5 = null;
        goto L12
    L14:
        r5 = r14.g();
        goto L15
    L5:
        r2 = false;
        goto L7
    }
}
