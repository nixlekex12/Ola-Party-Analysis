package com.yy.hiyo.screencapturelive.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ScreenCaptureAnchorContainer extends YYConstraintLayout {

    @NotNull
    public static final a p = null;

    @Nullable
    private com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> d;

    @Nullable
    private b f;

    @Nullable
    private RecycleImageView g;

    @Nullable
    private YYLinearLayout h;

    @Nullable
    private YYLinearLayout i;

    @Nullable
    private YYLinearLayout j;

    @Nullable
    private YYLinearLayout k;

    @Nullable
    private RecycleImageView l;

    @Nullable
    private YYTextView m;

    @Nullable
    private YYTextView n;

    @Nullable
    private Integer o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void a();

        void b();

        void c();

        void stopLive();
    }

    public static final class c implements h0 {
        final /* synthetic */ ScreenCaptureAnchorContainer a;

        c(ScreenCaptureAnchorContainer r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            com.yy.base.logger.m.l("ScreenCaptureAnchorContainer", "changeRoomGame dialog click cancel.", new Object[0]);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            if (ScreenCaptureAnchorContainer.u3(this.a) == null) goto L16;
            com.yy.hiyo.channel.cbase.context.c r0 = ScreenCaptureAnchorContainer.u3(this.a);
            boolean r1 = true;
            if (r0 != null) goto L7;
        L9:
            r1 = false;
        L10:
            if (r1 == true) goto L18;
            b r2 = this.a.getListener();
            if (r2 == null) goto L17;
            r2.stopLive();
            return;
        L17:
            return;
        L18:
            return;
        L7:
            if (r0.isDestroy() != true) goto L9;
        }
    }

    static {
        p = new a(null);
    }

    public ScreenCaptureAnchorContainer(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, null);
    }

    public ScreenCaptureAnchorContainer(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public ScreenCaptureAnchorContainer(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        v3();
    }

    private final void C3() {
        com.yy.base.logger.m.l("ScreenCaptureAnchorContainer", "showChangeGameDialog", new Object[0]);
        String r0 = x0.k(R.string.title_close_mode);
        f0 r1 = new f0.e().e(r0).c(true).g(true).h(x0.k(R.string.dialog_btn_no)).f(x0.k(R.string.dialog_btn_yes)).d(new c(this)).a();
        com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2 = this.d;
        if (r2 == null) goto L8;
        com.yy.framework.core.ui.dialog.frame.h r3 = r2.getDialogLinkManager();
        if (r3 == null) goto L9;
        r3.x(r1);
        return;
    L9:
        return;
    }

    public static /* synthetic */ void r3(ScreenCaptureAnchorContainer r0, View r1) {
        y3(r0, r1);
    }

    public static /* synthetic */ void s3(ScreenCaptureAnchorContainer r0, View r1) {
        z3(r0, r1);
    }

    public static /* synthetic */ void t3(ScreenCaptureAnchorContainer r0, View r1) {
        w3(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.cbase.context.c u3(ScreenCaptureAnchorContainer r0) {
        return r0.d;
    }

    private final void v3() {
        View.inflate(getContext(), R.layout.screen_capture_anchor_container, this);
        setBackground(x0.e(R.drawable.bg_screen_capture_container));
        this.j = (YYLinearLayout) findViewById(R.id.container_prepare);
        this.k = (YYLinearLayout) findViewById(R.id.container_living);
        this.g = (RecycleImageView) findViewById(R.id.iv_close);
        this.h = (YYLinearLayout) findViewById(R.id.ll_pause);
        this.i = (YYLinearLayout) findViewById(R.id.ll_start_live);
        this.l = (RecycleImageView) findViewById(R.id.iv_pause_start);
        this.m = (YYTextView) findViewById(R.id.tv_pause_start);
        this.n = (YYTextView) findViewById(R.id.tv_living_status);
        RecycleImageView r0 = this.g;
        if (r0 == null) goto L5;
        r0.setOnClickListener(new d(this));
    L5:
        YYLinearLayout r1 = this.j;
        if (r1 == null) goto L8;
        r1.setOnClickListener(new e(this));
    L8:
        YYLinearLayout r2 = this.h;
        if (r2 == null) goto L12;
        r2.setOnClickListener(new f(this));
        return;
    }

    private static final void w3(ScreenCaptureAnchorContainer r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.C3();
    }

    private static final void y3(ScreenCaptureAnchorContainer r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        b r2 = r0.f;
        if (r2 == null) goto L6;
        r2.a();
        return;
    }

    private static final void z3(ScreenCaptureAnchorContainer r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Integer r3 = r1.o;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3 != null) goto L8;
    L12:
        Integer r4 = r1.o;
        if (r4 != null) goto L16;
        return;
    L16:
        if (r4.intValue() != 2) goto L24;
        b r5 = r1.f;
        if (r5 == null) goto L25;
        r5.c();
        return;
    L25:
        return;
    L24:
        return;
    L8:
        if (r3.intValue() != 1) goto L12;
        b r6 = r1.f;
        if (r6 == null) goto L22;
        r6.b();
        return;
    }

    public final void B3(int r4) {
        com.yy.base.logger.m.l("ScreenCaptureAnchorContainer", "onLiveStatusChange status:" + r4, new Object[0]);
        this.o = Integer.valueOf(r4);
        if (r4 != 0) goto L5;
    L52:
        YYLinearLayout r5 = this.j;
        if (r5 == null) goto L55;
        com.yy.weight.extensions.k.Z(r5);
    L55:
        YYLinearLayout r6 = this.k;
        if (r6 == null) goto L63;
    L57:
        com.yy.weight.extensions.k.F(r6);
        return;
    L63:
        return;
    L5:
        if (r4 != 1) goto L7;
        YYTextView r7 = this.n;
        if (r7 == null) goto L38;
        r7.setText(x0.k(R.string.title_screen_living));
    L38:
        YYTextView r8 = this.m;
        if (r8 == null) goto L42;
        r8.setText(x0.k(R.string.title_pause_live));
    L42:
        RecycleImageView r9 = this.l;
        if (r9 == null) goto L46;
        r9.setBackground(x0.e(R.drawable.icon_pause));
    L46:
        YYLinearLayout r10 = this.j;
        if (r10 == null) goto L49;
        com.yy.weight.extensions.k.F(r10);
    L49:
        YYLinearLayout r11 = this.k;
        if (r11 == null) goto L61;
        com.yy.weight.extensions.k.Z(r11);
        return;
    L61:
        return;
    L7:
        if (r4 != 2) goto L9;
        YYTextView r12 = this.n;
        if (r12 == null) goto L20;
        r12.setText(x0.k(R.string.title_screen_pausing));
    L20:
        YYLinearLayout r13 = this.j;
        if (r13 == null) goto L23;
        com.yy.weight.extensions.k.F(r13);
    L23:
        YYLinearLayout r14 = this.k;
        if (r14 == null) goto L26;
        com.yy.weight.extensions.k.Z(r14);
    L26:
        YYTextView r15 = this.m;
        if (r15 == null) goto L30;
        r15.setText(x0.k(R.string.title_start_live));
    L30:
        RecycleImageView r16 = this.l;
        if (r16 == null) goto L64;
        r16.setBackground(x0.e(R.drawable.icon_start));
        return;
    L64:
        return;
    L9:
        if (r4 == 3) goto L52;
        YYLinearLayout r17 = this.j;
        if (r17 == null) goto L13;
        com.yy.weight.extensions.k.Z(r17);
    L13:
        r6 = this.k;
        if (r6 != null) goto L57;
    }

    @Nullable
    public final b getListener() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setListener(@Nullable b r1) {
        this.f = r1;
    }
}
