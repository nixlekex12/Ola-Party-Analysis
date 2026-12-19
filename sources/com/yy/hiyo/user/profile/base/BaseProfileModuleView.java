package com.yy.hiyo.user.profile.base;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.framework.extension.c;
import com.yy.hiyo.user.databinding.n;
import com.yy.weight.extensions.k;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public abstract class BaseProfileModuleView extends YYLinearLayout {

    @NotNull
    private final n a;
    private long b;

    @JvmOverloads
    public BaseProfileModuleView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        n r7 = n.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…duleViewBinding::inflate)");
        this.a = r7;
        setOrientation(1);
        setBackgroundColor(-1);
        return;
    L5:
        e = move-exception;
        c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = n.b(r8, this);
        goto L7
    }

    public final long getUid() {
        return this.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void r(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
        if (this.a.b.f() == false) goto L5;
        return;
    L5:
        this.a.b.c(r2);
    }

    public abstract void s();

    public final void setTitle(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "title");
        this.a.c.setTitle(r2);
    }

    public final void setTitleClickListener(@Nullable final View.OnClickListener r8) {
        k.k(this.a.c, 0, new AnonymousClass1(r8), 1, null);
    }

    public final void setUid(long r4) {
        long r0 = this.b;
        this.b = r4;
        if (r0 == r4) goto L6;
        s();
        return;
    }
}
