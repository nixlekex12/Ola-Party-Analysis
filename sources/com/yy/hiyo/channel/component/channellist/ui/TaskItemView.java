package com.yy.hiyo.channel.component.channellist.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.lifecycle.LiveData;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.pushsvc.BuildConfig;
import com.yy.weight.span.ChainSpan;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.starry.TaskType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class TaskItemView extends YYConstraintLayout {

    @NotNull
    private static final a g = null;

    @NotNull
    private final com.yy.hiyo.channel.subpage.databinding.c d;

    @Nullable
    private Runnable f;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new a(null);
    }

    @JvmOverloads
    public TaskItemView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public TaskItemView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.subpage.databinding.c r8 = com.yy.hiyo.channel.subpage.databinding.c.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …inding::inflate\n        )");
        this.d = r8;
        YYTextView r9 = r8.b;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.contentText");
        com.yy.weight.extensions.k.H(r9);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r10 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r8 = com.yy.hiyo.channel.subpage.databinding.c.c(r10, this, true);
        goto L7
    }

    public /* synthetic */ TaskItemView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private static final void B3(Function0 r7, int r8, Function1 r9, TaskItemView r10, long r11) {
        Intrinsics.checkNotNullParameter(r7, "$isEnd");
        Intrinsics.checkNotNullParameter(r9, "$action");
        Intrinsics.checkNotNullParameter(r10, "this$0");
        if (((Boolean) r7.invoke()).booleanValue() == false) goto L5;
        return;
    L5:
        int r3 = r8 + 1;
        r9.invoke(Integer.valueOf(r3));
        r10.y3(r7, r3, r11, r9);
    }

    private static final void D3(final TaskItemView r12, androidx.lifecycle.n r13, final l0 r14) {
        Intrinsics.checkNotNullParameter(r12, "this$0");
        Intrinsics.checkNotNullParameter(r13, "$owner");
        com.yy.base.logger.m.l("TaskItemView", "setData observer type " + r14.i(), new Object[0]);
        if (r14.b() == 0) goto L6;
        RecycleImageView r0 = r12.d.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.icon");
        com.yy.weight.extensions.k.r(r0, r14.b());
    L6:
        if (r14.h() == 0) goto L8;
        r12.d.i.setText(r14.h());
    L10:
        if (r14.i() != TaskType.TASK_LIVE_TIME.getValue()) goto L13;
        r12.J3(r13, r14.a());
    L21:
        if (r14.j() == false) goto L26;
        YYProgressBar r15 = r12.d.f;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.progress");
        com.yy.weight.extensions.k.Y(r15);
        YYTextView r16 = r12.d.h;
        Intrinsics.checkNotNullExpressionValue(r16, "binding.tipsText");
        com.yy.weight.extensions.k.Y(r16);
        ChainSpan.b.c(ChainSpan.h, null, 1, null).append(r14.g()).q(R.drawable.ic_channel_endpage_star, com.yy.weight.span.d.a(CommonExtensionsKt.d(10).intValue(), CommonExtensionsKt.d(10).intValue()), com.yy.weight.span.c.f().d(CommonExtensionsKt.d(2).intValue())).h(new TaskItemView$setData$1$1(r12));
        if (Build.VERSION.SDK_INT < 24) goto L25;
        r12.d.f.setProgress(r14.e(), true);
    L28:
        if (r14.i() != TaskType.TASK_FANS_CLUB_OPEN_NOBLE.getValue()) goto L31;
        YYTextView r17 = r12.d.c;
        Intrinsics.checkNotNullExpressionValue(r17, "binding.descText");
        com.yy.weight.extensions.k.Y(r17);
        ChainSpan.b.c(ChainSpan.h, null, 1, null).append(x0.l(R.string.nombel_task_desc, new Object[]{r14.d().getFirst(), r14.d().getSecond(), r14.f().getFirst(), r14.f().getSecond()})).q(R.drawable.ic_channel_endpage_star, com.yy.weight.span.d.a(CommonExtensionsKt.d(10).intValue(), CommonExtensionsKt.d(10).intValue()), com.yy.weight.span.c.f().d(CommonExtensionsKt.d(2).intValue())).h(new TaskItemView$setData$1$2(r12));
        RecycleImageView r18 = r12.d.g;
        Intrinsics.checkNotNullExpressionValue(r18, "binding.tipsIcon");
        com.yy.weight.extensions.k.Y(r18);
        r12.d.g.setOnClickListener(new n0(r14));
        YYTextView r19 = r12.d.h;
        Intrinsics.checkNotNullExpressionValue(r19, "binding.tipsText");
        com.yy.weight.extensions.k.E(r19);
        YYProgressBar r110 = r12.d.f;
        Intrinsics.checkNotNullExpressionValue(r110, "binding.progress");
        com.yy.weight.extensions.k.E(r110);
        return;
    L31:
        return;
    L25:
        r12.d.f.setProgress(r14.e());
        goto L28
    L26:
        YYTextView r111 = r12.d.h;
        Intrinsics.checkNotNullExpressionValue(r111, "binding.tipsText");
        com.yy.weight.extensions.k.E(r111);
        YYProgressBar r112 = r12.d.f;
        Intrinsics.checkNotNullExpressionValue(r112, "binding.progress");
        com.yy.weight.extensions.k.E(r112);
        goto L28
    L13:
        if (r14.i() != LiveDataLayoutV2VM.i.a()) goto L15;
    L18:
        YYTextView r113 = r12.d.b;
        StringBuilder r1 = new StringBuilder();
        r1.append("+ ");
        r1.append(p1.t(CommonExtensionsKt.p(Long.valueOf(r14.a())), 3));
    L19:
        r113.setText(r1.toString());
        goto L21
    L15:
        if (r14.i() == TaskType.TASK_RECEIVE_GIFT.getValue()) goto L18;
        r113 = r12.d.b;
        r1 = new StringBuilder();
        r1.append("+ ");
        r1.append(r14.a());
        goto L19
    L8:
        r12.d.i.setText("");
        goto L10
    }

    private static final void H3(l0 r1, View r2) {
        String r3 = r1.c();
        if (r3 == null) goto L6;
        ((com.yy.appbase.service.i0) ServiceManagerProxy.c().U(com.yy.appbase.service.i0.class)).nO(r3);
        return;
    }

    private final void J3(final androidx.lifecycle.n r11, final long r12) {
        com.yy.base.logger.m.l("TaskItemView", "updateLiveTime " + r12, new Object[0]);
        this.d.b.setText(w3((int) r12));
        z3(this, new TaskItemView$updateLiveTime$1(r11), 0, 1000, new TaskItemView$updateLiveTime$2(this, r12), 2, null);
    }

    public static /* synthetic */ void r3(l0 r0, View r1) {
        H3(r0, r1);
    }

    public static /* synthetic */ void s3(TaskItemView r0, androidx.lifecycle.n r1, l0 r2) {
        D3(r0, r1, r2);
    }

    public static /* synthetic */ void t3(Function0 r0, int r1, Function1 r2, TaskItemView r3, long r4) {
        B3(r0, r1, r2, r3, r4);
    }

    public static final /* synthetic */ String u3(TaskItemView r0, int r1) {
        return r0.w3(r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.subpage.databinding.c v3(TaskItemView r0) {
        return r0.d;
    }

    private final String w3(int r8) {
        int r0 = r8 / BuildConfig.VERSION_CODE;
        int r1 = (r8 - (r0 * BuildConfig.VERSION_CODE)) / 60;
        int r9 = r8 % 60;
        StringBuilder r2 = new StringBuilder();
        r2.append("");
        if (r0 >= 10) goto L5;
        StringBuilder r6 = new StringBuilder();
        r6.append('0');
    L6:
        r6.append(r0);
        r6.append(':');
        r2.append(r6.toString());
        String r3 = r2.toString();
        StringBuilder r4 = new StringBuilder();
        r4.append(r3);
        if (r1 >= 10) goto L9;
        StringBuilder r5 = new StringBuilder();
        r5.append('0');
    L10:
        r5.append(r1);
        r5.append(':');
        r4.append(r5.toString());
        String r7 = r4.toString();
        StringBuilder r10 = new StringBuilder();
        r10.append(r7);
        if (r9 >= 10) goto L13;
        StringBuilder r11 = new StringBuilder();
        r11.append('0');
        r11.append(r9);
        String r12 = r11.toString();
    L14:
        r10.append(r12);
        return r10.toString();
    L13:
        r12 = String.valueOf(r9);
        goto L14
    L9:
        r5 = new StringBuilder();
        goto L10
    L5:
        r6 = new StringBuilder();
        goto L6
    }

    private final void y3(final Function0<Boolean> r9, final int r10, final long r11, final Function1<? super Integer, Unit> r13) {
        com.yy.base.taskexecutor.u.Y(this.f);
        Runnable r0 = new o0(r9, r10, r13, this, r11);
        this.f = r0;
        com.yy.base.taskexecutor.u.X(r0, r11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void z3(TaskItemView r6, Function0 r7, int r8, long r9, Function1 r11, int r12, Object r13) {
        if ((r12 & 1) == 0) goto L5;
        r7 = TaskItemView$repeatInterval$1.INSTANCE;
    L5:
        Function0 r1 = r7;
        if ((r12 & 2) == 0) goto L8;
        int r2 = 0;
    L9:
        r6.y3(r1, r2, r9, r11);
        return;
    L8:
        r2 = r8;
        goto L9
    }

    @SuppressLint({"SetTextI18n"})
    public final void C3(@NotNull final androidx.lifecycle.n r2, @NotNull LiveData<l0> r3) {
        Intrinsics.checkNotNullParameter(r2, "owner");
        Intrinsics.checkNotNullParameter(r3, "info");
        r3.j(r2, new m0(this, r2));
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
