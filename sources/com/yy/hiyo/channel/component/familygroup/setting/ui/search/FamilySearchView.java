package com.yy.hiyo.channel.component.familygroup.setting.ui.search;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.databinding.e3;
import com.yy.hiyo.channel.family.FamilyModuleData;
import com.yy.hiyo.channel.family.MemberPageData;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import net.ihago.money.api.family.ChannelRoleType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class FamilySearchView extends YYConstraintLayout {

    @NotNull
    private final e3 d;

    @NotNull
    private final com.yy.hiyo.channel.family.b f;

    @Nullable
    private com.yy.hiyo.channel.component.familygroup.setting.callback.b g;
    private int h;

    @NotNull
    private final com.yy.base.event.kvo.helper.a i;
    private int j;

    @NotNull
    private String k;

    @NotNull
    private final Runnable l;

    public static final class a implements TextWatcher {
        final /* synthetic */ FamilySearchView a;

        a(FamilySearchView r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@NotNull Editable r2) {
            Intrinsics.checkNotNullParameter(r2, "s");
            this.a.setQuery(h.f1(r2.toString()).toString());
            if (this.a.getQuery().length() <= 0) goto L5;
            boolean r3 = true;
        L6:
            if (r3 == false) goto L8;
            FamilySearchView.H3(this.a).f.c.setVisibility(0);
            this.a.R();
        L11:
            FamilySearchView.J3(this.a);
            return;
        L8:
            FamilySearchView.H3(this.a).f.c.setVisibility(8);
            this.a.f0();
            com.yy.hiyo.channel.component.familygroup.setting.callback.b r4 = this.a.getCallback();
            if (r4 == null) goto L11;
            r4.j();
            goto L11
        L5:
            r3 = false;
            goto L6
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@NotNull CharSequence r1, int r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r1, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@NotNull CharSequence r1, int r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r1, "s");
        }
    }

    public FamilySearchView(@NotNull final Context r5, @NotNull AttributeSet r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "attributeSet");
        super(r5, r6);
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        e3 r8 = e3.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…earchBarBinding::inflate)");
        this.d = r8;
        com.yy.hiyo.channel.family.b r0 = (com.yy.hiyo.channel.family.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.family.b.class);
        this.f = r0;
        com.yy.base.event.kvo.helper.a r1 = new com.yy.base.event.kvo.helper.a(this);
        this.i = r1;
        this.k = "";
        r8.b.setOnClickListener(new com.yy.hiyo.channel.component.familygroup.setting.ui.search.a(this));
        r8.h.setOnClickListener(new b(this));
        r8.f.b.addTextChangedListener(new a(this));
        r8.g.setOnClickListener(new c(this));
        r8.i.setOnClickListener(new d(this, r5));
        r8.f.c.setOnClickListener(new e(this));
        r8.c.setVisibility(0);
        YYTextView r9 = r8.h;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.rightTv");
        k.E(r9);
        r1.d(r0.getData());
        this.l = new f(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r8 = e3.c(r10, this, true);
        goto L7
    }

    private static final void B3(FamilySearchView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.component.familygroup.setting.callback.b r2 = r0.g;
        if (r2 == null) goto L6;
        r2.Z();
        return;
    }

    private static final void C3(FamilySearchView r0, Context r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$context");
        r0.L3(1);
        r0.d.f.b.requestFocus();
        a0.d(r1, r0.d.f.b);
    }

    private static final void D3(FamilySearchView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.P3();
    }

    public static final /* synthetic */ e3 H3(FamilySearchView r0) {
        return r0.d;
    }

    public static final /* synthetic */ void J3(FamilySearchView r0) {
        r0.Q3();
    }

    private final void K3() {
        int r0 = this.f.getData().getRole();
        if (this.j == 0) goto L6;
        return;
    L6:
        if (r0 == ChannelRoleType.CRT_OWNER.getValue()) goto L10;
        if (r0 == ChannelRoleType.CRT_MASTER.getValue()) goto L10;
    L13:
        YYImageView r1 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.managerImg");
        k.E(r1);
        int r2 = this.h;
        if (r2 != 1) goto L16;
        YYTextView r3 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.rightTv");
        k.Y(r3);
        YYTextView r4 = this.d.h;
        String r5 = x0.l(R.string.tips_family_add_manager_num, new Object[]{Integer.valueOf(this.f.getData().getAddList().size())});
    L20:
        r4.setText(r5);
        return;
    L16:
        if (r2 == 2) goto L18;
        YYTextView r6 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.rightTv");
        k.E(r6);
        return;
    L18:
        YYTextView r7 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.rightTv");
        k.Y(r7);
        r4 = this.d.h;
        r5 = x0.l(R.string.tips_family_remove_num, new Object[]{Integer.valueOf(this.f.getData().getDelList().size())});
    L10:
        if (this.h != 0) goto L13;
        YYImageView r8 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.managerImg");
        k.Y(r8);
    }

    private final void M3() {
        if (this.j != 0) goto L7;
        com.yy.hiyo.channel.component.familygroup.setting.callback.b r0 = this.g;
        if (r0 == null) goto L9;
        r0.onBack();
        return;
    L9:
        return;
    L7:
        L3(0);
    }

    private final void N3() {
        this.d.f.b().setVisibility(8);
        this.d.c.setVisibility(0);
        this.d.f.c.setVisibility(8);
        this.d.k.setVisibility(0);
        this.d.i.setVisibility(0);
        K3();
        this.d.f.b.setText("");
        R();
        this.k = "";
        a0.b(getContext(), this.d.f.b);
    }

    private final void O3() {
        this.d.f.b().setVisibility(0);
        this.d.c.setVisibility(8);
        this.d.k.setVisibility(8);
        this.d.h.setVisibility(8);
        this.d.g.setVisibility(8);
        this.d.i.setVisibility(8);
        f0();
    }

    private final void P3() {
        this.d.f.b.setText("");
    }

    private final void Q3() {
        u.Y(this.l);
        u.X(this.l, 500);
    }

    private static final void R3(FamilySearchView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.channel.component.familygroup.setting.callback.b r0 = r1.g;
        if (r0 == null) goto L6;
        r0.search(r1.k);
        return;
    }

    private final void o2(int r2) {
        if (r2 != 0) goto L4;
        N3();
        return;
    L4:
        if (r2 != 1) goto L10;
        O3();
        return;
    }

    public static /* synthetic */ void r3(FamilySearchView r0, View r1) {
        y3(r0, r1);
    }

    public static /* synthetic */ void s3(FamilySearchView r0) {
        R3(r0);
    }

    public static /* synthetic */ void t3(FamilySearchView r0, View r1) {
        z3(r0, r1);
    }

    public static /* synthetic */ void u3(FamilySearchView r0, View r1) {
        D3(r0, r1);
    }

    public static /* synthetic */ void v3(FamilySearchView r0, View r1) {
        B3(r0, r1);
    }

    public static /* synthetic */ void w3(FamilySearchView r0, Context r1, View r2) {
        C3(r0, r1, r2);
    }

    private static final void y3(FamilySearchView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.M3();
    }

    private static final void z3(FamilySearchView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.component.familygroup.setting.callback.b r2 = r0.g;
        if (r2 == null) goto L6;
        r2.r0(r0.h);
        return;
    }

    public final void L3(int r2) {
        if (this.j == r2) goto L8;
        this.j = r2;
        o2(r2);
        com.yy.hiyo.channel.component.familygroup.setting.callback.b r3 = this.g;
        if (r3 == null) goto L9;
        r3.o2(this.j);
        return;
    L9:
        return;
    }

    public final void R() {
        com.yy.hiyo.channel.component.familygroup.setting.callback.b r0 = this.g;
        if (r0 == null) goto L6;
        r0.R();
        return;
    }

    public final void S3(int r1) {
        this.h = r1;
        K3();
    }

    @KvoMethodAnnotation(name = "kvo_add_size", sourceClass = FamilyModuleData.class)
    public final void addSizeChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        K3();
    }

    @KvoMethodAnnotation(name = "kvo_del_size", sourceClass = FamilyModuleData.class)
    public final void delSizeChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        K3();
    }

    public final void f0() {
        com.yy.hiyo.channel.component.familygroup.setting.callback.b r0 = this.g;
        if (r0 == null) goto L6;
        r0.f0();
        return;
    }

    @Nullable
    public final com.yy.hiyo.channel.component.familygroup.setting.callback.b getCallback() {
        return this.g;
    }

    public final int getMode() {
        return this.j;
    }

    @NotNull
    public final String getQuery() {
        return this.k;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "kvo_role_family", sourceClass = FamilyModuleData.class)
    public final void roleChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        K3();
    }

    public final void setCallback(@Nullable com.yy.hiyo.channel.component.familygroup.setting.callback.b r1) {
        this.g = r1;
    }

    public final void setData(@NotNull MemberPageData r2) {
        Intrinsics.checkNotNullParameter(r2, "memberPageData");
        this.i.d(r2);
    }

    public final void setLeftTitle(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "title");
        this.d.k.setText(r2);
    }

    public final void setMode(int r1) {
        this.j = r1;
    }

    public final void setQuery(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.k = r2;
    }

    public final void setRightBtn(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
        this.d.h.setText(r2);
    }
}
