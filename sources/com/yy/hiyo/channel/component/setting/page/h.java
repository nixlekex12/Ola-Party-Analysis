package com.yy.hiyo.channel.component.setting.page;

import android.content.Context;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class h extends YYRelativeLayout {

    @NotNull
    private final com.yy.hiyo.channel.component.setting.callback.n a;

    @NotNull
    private final String b;

    @NotNull
    private final com.yy.hiyo.channel.databinding.g2 c;
    private final float d;

    public static final class a implements GestureDetector.OnGestureListener {
        final /* synthetic */ h a;

        a(h r1) {
            this.a = r1;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onDown(@NotNull MotionEvent r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onFling(@Nullable MotionEvent r1, @NotNull MotionEvent r2, float r3, float r4) {
            Intrinsics.checkNotNullParameter(r2, "e2");
            if (r1 == null) goto L5;
            float r5 = r1.getY();
        L7:
            if (Math.abs(r2.getY() - r5) <= h.V(this.a)) goto L10;
            this.a.getCallback().onClose();
            return true;
        L10:
            return false;
        L5:
            r5 = 0.0f;
            goto L7
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onLongPress(@NotNull MotionEvent r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onScroll(@Nullable MotionEvent r1, @NotNull MotionEvent r2, float r3, float r4) {
            Intrinsics.checkNotNullParameter(r2, "e2");
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onShowPress(@NotNull MotionEvent r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(@NotNull MotionEvent r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
            return false;
        }
    }

    public h(@NotNull Context r4, @NotNull com.yy.hiyo.channel.component.setting.callback.n r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "callback");
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.CHANNEL_ID);
        super(r4);
        this.a = r5;
        this.b = r6;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.databinding.g2 r9 = com.yy.hiyo.channel.databinding.g2.b(r8, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(\n        …inding::inflate\n        )");
        this.c = r9;
        this.d = 100.0f;
        setBackground(com.yy.base.utils.x0.e(R.color.black));
        setPadding(0, 0, 0, com.yy.base.utils.a1.f().b(30));
        initView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = com.yy.hiyo.channel.databinding.g2.b(r10, this);
        goto L7
    }

    public static /* synthetic */ boolean S(GestureDetector r0, View r1, MotionEvent r2) {
        return Y(r0, r1, r2);
    }

    public static /* synthetic */ void T(h r0, View r1) {
        W(r0, r1);
    }

    public static /* synthetic */ void U(h r0, View r1) {
        X(r0, r1);
    }

    public static final /* synthetic */ float V(h r0) {
        return r0.d;
    }

    private static final void W(h r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.onClose();
    }

    private static final void X(h r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.a1(r0.b);
    }

    private static final boolean Y(GestureDetector r0, View r1, MotionEvent r2) {
        Intrinsics.checkNotNullParameter(r0, "$detector");
        return r0.onTouchEvent(r2);
    }

    private final void initView() {
        this.c.c.setOnClickListener(new e(this));
        this.c.d.setOnClickListener(new f(this));
        final GestureDetector r0 = new GestureDetector(getContext(), new a(this));
        this.c.b.setOnTouchListener(new g(r0));
    }

    public final void Z(@Nullable String r3) {
        if (r3 != null) goto L4;
    L7:
        boolean r0 = true;
    L9:
        if (r0 == false) goto L11;
        this.c.b.setImageResource(R.drawable.ico_default_channel_cover);
        return;
    L11:
        com.yy.base.imageloader.g.K(this.c.b, r3, R.drawable.ico_default_channel_cover);
        return;
    L4:
        if (r3.length() == 0) goto L7;
        r0 = false;
        goto L9
    }

    public final void b0(@Nullable Integer r3) {
        YYTextView r0 = this.c.d;
        if (r3 != null) goto L6;
    L8:
        int r4 = 4;
    L9:
        r0.setVisibility(r4);
        return;
    L6:
        if (r3.intValue() != 15) goto L8;
        r4 = 0;
        goto L9
    }

    @NotNull
    public final com.yy.hiyo.channel.component.setting.callback.n getCallback() {
        return this.a;
    }

    @NotNull
    public final String getChannelId() {
        return this.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
