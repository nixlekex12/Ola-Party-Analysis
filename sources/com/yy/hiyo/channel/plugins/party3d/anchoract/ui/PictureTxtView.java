package com.yy.hiyo.channel.plugins.party3d.anchoract.ui;

import android.content.Context;
import android.view.LayoutInflater;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.plugins.party3d.databinding.s;
import kotlin.Pair;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.busitask.TaskInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class PictureTxtView extends YYConstraintLayout {

    @NotNull
    private final j d;

    @NotNull
    private final s f;

    public PictureTxtView(@NotNull Context r5) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5);
        this.d = k.b(new PictureTxtView$timer$2(this));
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r2 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        s r7 = s.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…TextViewBinding::inflate)");
        this.f = r7;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = s.c(r8, this, true);
        goto L7
    }

    private final com.yy.hiyo.channel.pk.b getTimer() {
        return (com.yy.hiyo.channel.pk.b) this.d.getValue();
    }

    public static final /* synthetic */ s r3(PictureTxtView r0) {
        return r0.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        YYTextView r0 = this.f.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.contentTv");
        com.yy.weight.extensions.k.J(r0);
        t3();
    }

    public final void s3(long r2) {
        getTimer().h(r2);
    }

    public final void setData(@NotNull Pair<Boolean, TaskInfo> r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        RecycleImageView r0 = this.f.c;
        if (r5.getFirst().booleanValue() == false) goto L5;
        String r1 = r5.getSecond().enter_icon;
    L6:
        float r2 = 20;
        com.yy.base.imageloader.g.C(r0, r1, w0.d(r2), w0.d(r2));
        this.f.b.setText(r5.getSecond().tips);
        return;
    L5:
        r1 = "";
        goto L6
    }

    public final void t3() {
        getTimer().i();
        this.f.d.setText("");
    }
}
