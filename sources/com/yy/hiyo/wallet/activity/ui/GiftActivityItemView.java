package com.yy.hiyo.wallet.activity.ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.s1;
import com.yy.framework.core.ui.svga.i;
import com.yy.framework.extension.c;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.databinding.t;
import com.yy.pushsvc.BuildConfig;
import java.util.Arrays;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class GiftActivityItemView extends YYConstraintLayout {

    @NotNull
    public static final a i = null;

    @NotNull
    private final ActivityAction d;

    @NotNull
    private final t f;
    private int g;

    @NotNull
    private final j h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[ActivityAction.PictureType.values().length];
            r0[ActivityAction.PictureType.SVGA.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[ActivityAction.PictureType.IMAGE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    static {
        i = new a(null);
    }

    public GiftActivityItemView(@NotNull Context r6, @NotNull ActivityAction r7) {
        Intrinsics.checkNotNullParameter(r6, "context");
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super(r6);
        this.d = r7;
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        t r10 = t.b(r9, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Lay…vityItemBinding::inflate)");
        this.f = r10;
        this.h = k.b(new GiftActivityItemView$countdownTask$2(this));
        r10.d.setText(this.d.title);
        ActivityAction.PictureType r11 = this.d.pictureType;
        if (r11 != null) goto L10;
        int r12 = -1;
    L12:
        if (r12 == 1) goto L16;
        if (r12 != 2) goto L18;
        g.C(r10.b, this.d.backgroundUrl, 130, 38);
    L18:
        if (this.d.countdownRemainSeconds > 0) goto L23;
        YYTextView r13 = r10.f;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.countdown");
        com.yy.weight.extensions.k.E(r13);
        if (this.d.title.length() <= 24) goto L22;
        r10.d.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        r10.d.setSelected(true);
        r10.d.setMaxLines(1);
        return;
    L22:
        r10.d.setMaxLines(2);
        r10.d.setEllipsize(TextUtils.TruncateAt.END);
        return;
    L23:
        YYTextView r14 = r10.f;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.countdown");
        com.yy.weight.extensions.k.Y(r14);
        r10.d.setMaxLines(1);
        r10.d.setSingleLine(true);
        r10.d.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        r10.d.setSelected(true);
        return;
    L16:
        i.m(r10.b, this.d.backgroundUrl, true);
        goto L18
    L10:
        r12 = b.a[r11.ordinal()];
    L5:
        e = move-exception;
        c.b.a(r8, e);
        LayoutInflater r15 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r15, "from(context)");
        r10 = t.b(r15, this);
        goto L7
    }

    private final GiftActivityItemView$countdownTask$2.a getCountdownTask() {
        return (GiftActivityItemView$countdownTask$2.a) this.h.getValue();
    }

    private final int getCurTime() {
        if (s1.k() != 0) goto L5;
        long r0 = System.currentTimeMillis();
    L7:
        return (int) (r0 / ((long) 1000));
    L5:
        r0 = s1.k();
        goto L7
    }

    public static final /* synthetic */ String r3(GiftActivityItemView r0, int r1) {
        return r0.y3(r1);
    }

    public static final /* synthetic */ t s3(GiftActivityItemView r0) {
        return r0.f;
    }

    public static final /* synthetic */ int t3(GiftActivityItemView r0) {
        return r0.getCurTime();
    }

    public static final /* synthetic */ ActivityAction u3(GiftActivityItemView r0) {
        return r0.d;
    }

    public static final /* synthetic */ int v3(GiftActivityItemView r0) {
        return r0.g;
    }

    public static final /* synthetic */ void w3(GiftActivityItemView r0, int r1) {
        r0.g = r1;
    }

    private final String y3(int r9) {
        if (r9 <= 3600) goto L5;
        int r5 = r9 / BuildConfig.VERSION_CODE;
        StringBuilder r6 = new StringBuilder();
        d0 r7 = d0.a;
        String r8 = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(r5)}, 1));
        Intrinsics.checkNotNullExpressionValue(r8, "format(format, *args)");
        r6.append(r8);
        r6.append(':');
        String r10 = r6.toString();
    L6:
        int r11 = (r9 % BuildConfig.VERSION_CODE) / 60;
        StringBuilder r12 = new StringBuilder();
        r12.append(r10);
        d0 r13 = d0.a;
        String r14 = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(r11)}, 1));
        Intrinsics.checkNotNullExpressionValue(r14, "format(format, *args)");
        r12.append(r14);
        r12.append(':');
        String r15 = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(r9 % 60)}, 1));
        Intrinsics.checkNotNullExpressionValue(r15, "format(format, *args)");
        r12.append(r15);
        return r12.toString();
    L5:
        r10 = "";
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void onHide() {
        this.f.d.setSelected(false);
        this.f.b.I();
        this.f.f.removeCallbacks(getCountdownTask());
    }

    public final void onShow() {
        this.f.d.setSelected(true);
        this.f.b.A();
        if (this.d.countdownRemainSeconds <= 0) goto L6;
        this.g = getCurTime();
        this.f.f.post(getCountdownTask());
        return;
    }
}
