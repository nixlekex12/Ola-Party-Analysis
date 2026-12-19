package com.yy.hiyo.channel.component.profile.profilecard.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.databinding.b4;
import com.yy.weight.extensions.k;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class DriveInfoView extends YYConstraintLayout {

    @NotNull
    private final b4 d;

    @Nullable
    private com.yy.appbase.component.a f;

    public static final class a implements com.yy.appbase.component.a.c {
        final /* synthetic */ DriveInfoView a;

        a(DriveInfoView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.component.a.c
        public void onCancel() {
        }

        @Override // com.yy.appbase.component.a.c
        public void onFinish() {
        }

        @Override // com.yy.appbase.component.a.c
        public void onTick(long r5) {
            DriveInfoView.r3(this.a).c.setText(x0.l(R.string.text_commodity_remain_time, new Object[]{s1.c(r5 / ((long) 1000)).toString()}));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public DriveInfoView(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        this(r3, null, 2, 0 == true ? 1 : 0);
    }

    @JvmOverloads
    public DriveInfoView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        b4 r7 = b4.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…riveInfoBinding::inflate)");
        this.d = r7;
        setBackgroundResource(R.drawable.bg_profile_drive_info);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = b4.b(r8, this);
        goto L7
    }

    public /* synthetic */ DriveInfoView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static final /* synthetic */ b4 r3(DriveInfoView r0) {
        return r0.d;
    }

    private final void t3(long r8) {
        com.yy.appbase.component.a r6 = new com.yy.appbase.component.a(r8, 1000, new a(this));
        this.f = r6;
        r6.e();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.appbase.component.a r0 = this.f;
        if (r0 == null) goto L6;
        r0.d();
        return;
    }

    public final void s3(@NotNull String r4, @NotNull String r5, long r6) {
        Intrinsics.checkNotNullParameter(r4, "title");
        Intrinsics.checkNotNullParameter(r5, "imgUrl");
        this.d.d.setText(r4);
        com.yy.base.imageloader.g.C(this.d.b, r5, 100, 50);
        if (r6 > 0) goto L6;
        YYTextView r7 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.tvSubTitle");
        k.E(r7);
        return;
    L6:
        if (r6 <= s1.a.a(1)) goto L8;
        this.d.c.setText(x0.l(R.string.text_commodity_remain_time_days, new Object[]{String.valueOf((int) Math.floor(r6 / s1.a.a(1)))}));
        return;
    L8:
        t3(r6);
    }
}
