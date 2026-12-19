package com.joyy.hiyo.setting.security.password.ui.setpassword;

import android.app.Dialog;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.joyy.hiyo.setting.security.password.ISecurityPasswordService;
import com.joyy.hiyo.setting.security.password.Question;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class QuestionListPanel extends YYFrameLayout {

    @NotNull
    private final com.joyy.hido.setting.databinding.t a;

    @NotNull
    private Function0<Unit> b;

    @NotNull
    private final com.yy.framework.core.ui.dialog.frame.h c;

    public static final class a implements com.yy.framework.core.ui.dialog.frame.f {
        final /* synthetic */ QuestionListPanel a;

        a(QuestionListPanel r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.dialog.frame.f
        public /* synthetic */ void beforeShow(Dialog r1) {
            com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
        }

        @Override // com.yy.framework.core.ui.dialog.frame.f
        public int getId() {
            return 0;
        }

        @Override // com.yy.framework.core.ui.dialog.frame.f
        public void init(@NotNull Dialog r4) {
            Intrinsics.checkNotNullParameter(r4, "dialog");
            r4.setCanceledOnTouchOutside(true);
            Window r0 = r4.getWindow();
            if (r0 == null) goto L5;
            WindowManager.LayoutParams r1 = r0.getAttributes();
        L7:
            if (r1 == null) goto L9;
            r1.gravity = 80;
            r1.width = -1;
            r1.height = -1;
            Window r2 = r4.getWindow();
            Intrinsics.e(r2);
            r2.setAttributes(r1);
        L9:
            r4.setContentView(this.a, new ViewGroup.LayoutParams(-1, -1));
            return;
        L5:
            r1 = null;
            goto L7
        }
    }

    @JvmOverloads
    public QuestionListPanel(@NotNull Context r5, @Nullable AttributeSet r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5, r6);
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        com.joyy.hido.setting.databinding.t r8 = com.joyy.hido.setting.databinding.t.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Acc…iontListBinding::inflate)");
        this.a = r8;
        this.b = QuestionListPanel$onDismiss$1.INSTANCE;
        this.c = new com.yy.framework.core.ui.dialog.frame.h(r5);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r9 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.joyy.hido.setting.databinding.t.c(r9, this, true);
        goto L7
    }

    public /* synthetic */ QuestionListPanel(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ void gc(QuestionListPanel r0, View r1) {
        qc(r0, r1);
    }

    public static /* synthetic */ void hc(QuestionListPanel r0, View r1) {
        uc(r0, r1);
    }

    public static final /* synthetic */ void jc(QuestionListPanel r0) {
        r0.mc();
    }

    public static final /* synthetic */ com.joyy.hido.setting.databinding.t lc(QuestionListPanel r0) {
        return r0.a;
    }

    private final void mc() {
        this.c.g();
        this.b.invoke();
    }

    private static final void qc(QuestionListPanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.mc();
    }

    private static final void uc(QuestionListPanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.mc();
    }

    @NotNull
    public final Function0<Unit> getOnDismiss() {
        return this.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void pc(@NotNull final Question r4, @NotNull final List<Question> r5, @NotNull final Function1<? super Question, Unit> r6) {
        Intrinsics.checkNotNullParameter(r4, "selected");
        Intrinsics.checkNotNullParameter(r5, "excludeQuestion");
        Intrinsics.checkNotNullParameter(r6, "onItemClick");
        com.yy.base.logger.m.l("QuestionListPanel", "setData: " + r4, new Object[0]);
        ((ISecurityPasswordService) ServiceManagerProxy.getService(ISecurityPasswordService.class)).AI(new QuestionListPanel$setData$1(r4, r5, this, r6));
    }

    public final void setOnDismiss(@NotNull Function0<Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void show() {
        a r0 = new a(this);
        this.c.x(r0);
        this.a.b.setOnClickListener(new q(this));
        setOnClickListener(new r(this));
    }
}
