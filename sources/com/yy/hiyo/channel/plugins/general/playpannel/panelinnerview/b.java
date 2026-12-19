package com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.weight.extensions.k;
import com.yy.weight.extensions.l;
import com.yy.weight.image.RoundConerImageView;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class b extends YYConstraintLayout {

    @NotNull
    public static final a m = null;

    @Nullable
    private YYFrameLayout d;

    @Nullable
    private View f;

    @Nullable
    private YYLinearLayout g;

    @Nullable
    private RecycleImageView h;

    @Nullable
    private YYTextView i;

    @Nullable
    private YYTextView j;

    @Nullable
    private ProgressBar k;

    @Nullable
    private View.OnClickListener l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.b$b, reason: collision with other inner class name */
    private static final class C1584b extends YYFrameLayout {
        public C1584b(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            super(r2);
        }

        @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(@Nullable MotionEvent r5) {
            boolean r0 = true;
            if (r5 != null) goto L5;
        L7:
            boolean r2 = false;
        L8:
            if (r2 == false) goto L10;
            getParent().requestDisallowInterceptTouchEvent(true);
        L24:
            return super.dispatchTouchEvent(r5);
        L10:
            if (r5 != null) goto L12;
        L14:
            boolean r3 = false;
        L15:
            if (r3 == true) goto L22;
            if (r5 != null) goto L18;
        L20:
            r0 = false;
        L21:
            if (r0 == false) goto L24;
        L18:
            if (r5.getAction() != 3) goto L20;
        L22:
            getParent().requestDisallowInterceptTouchEvent(false);
            goto L24
        L12:
            if (r5.getAction() != 1) goto L14;
            r3 = true;
            goto L15
        L5:
            if (r5.getAction() != 0) goto L7;
            r2 = true;
            goto L8
        }
    }

    static {
        m = new a(null);
    }

    public b(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        t3();
    }

    public static /* synthetic */ void r3(b r0, View r1) {
        u3(r0, r1);
    }

    private final void s3(View r2) {
        if (r2 == null) goto L6;
        r2.setTag("DOWNLOAD_VIEW_TAG");
        return;
    }

    private final void t3() {
        int r1 = w0.d(10.0f);
        int r2 = a1.f().m() - (r1 * 2);
        YYLinearLayout r3 = new YYLinearLayout(getContext());
        this.g = r3;
        r3.setGravity(1);
        r3.setOrientation(1);
        r3.setBackgroundResource(R.drawable.bg_game_container);
        ConstraintLayout.LayoutParams r4 = new ConstraintLayout.LayoutParams(r2, r2);
        r4.h = 0;
        r4.d = 0;
        r4.q = 0;
        r4.g = 0;
        r4.s = 0;
        r4.setMarginStart(r1);
        r4.setMarginEnd(r1);
        RoundConerImageView r6 = new RoundConerImageView(getContext());
        r6.setRoundConerRadius(w0.d(10.0f));
        s3(r6);
        this.h = r6;
        LinearLayout.LayoutParams r7 = new LinearLayout.LayoutParams(w0.d(80.0f), w0.d(80.0f));
        r7.topMargin = w0.d(83.0f);
        r3.addView(this.h, r7);
        YYTextView r8 = new YYTextView(getContext());
        r8.setTextSize(16.0f);
        r8.setTextColor(x0.b(R.color.white));
        s3(r8);
        this.i = r8;
        LinearLayout.LayoutParams r9 = new LinearLayout.LayoutParams(-2, -2);
        r9.topMargin = w0.d(10.0f);
        r3.addView(this.i, r9);
        YYTextView r10 = new YYTextView(getContext());
        r10.setTextSize(16.0f);
        FontUtils.d(r10, FontUtils.b(FontUtils.FontType.HagoNumber));
        r10.setTextColor(x0.b(R.color.white));
        s3(r10);
        this.j = r10;
        LinearLayout.LayoutParams r11 = new LinearLayout.LayoutParams(-2, -2);
        r11.setMargins(0, w0.d(28.0f), 0, 0);
        r3.addView(this.j, r11);
        ProgressBar r12 = new ProgressBar(getContext(), null, android.R.style.Widget.ProgressBar.Horizontal);
        this.k = r12;
        r12.getScrollBarStyle();
        ProgressBar r13 = this.k;
        if (r13 == null) goto L6;
        r13.setProgressDrawable(x0.e(R.drawable.bg_download_game));
    L6:
        ProgressBar r14 = this.k;
        if (r14 == null) goto L10;
        r14.setMax(100);
    L10:
        s3(this.k);
        LinearLayout.LayoutParams r15 = new LinearLayout.LayoutParams(w0.d(90.0f), w0.d(6.0f));
        r15.topMargin = w0.d(10.0f);
        r3.addView(this.k, r15);
        addView(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        C1584b r0 = new C1584b(r5);
        this.d = r0;
        r0.setId(R.id.game_view_container);
        ConstraintLayout.LayoutParams r16 = new ConstraintLayout.LayoutParams(r2, r2);
        r16.setMarginStart(r1);
        r16.setMarginEnd(r1);
        r16.d = 0;
        r16.q = 0;
        r16.g = 0;
        r16.s = 0;
        r16.h = 0;
        addView(this.d, r16);
        this.f = LayoutInflater.from(getContext()).inflate(R.layout.item_invite_layout, this, false);
        ConstraintLayout.LayoutParams r17 = new ConstraintLayout.LayoutParams(r2, r2);
        r17.q = 0;
        r17.s = 0;
        r17.i = R.id.game_view_container;
        View r18 = this.f;
        if (r18 == null) goto L13;
        r18.setOnClickListener(new com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.a(this));
    L13:
        addView(this.f, r17);
    }

    private static final void u3(b r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        View.OnClickListener r3 = r1.l;
        if (r3 == null) goto L6;
        r3.onClick(r2);
        return;
    }

    @Nullable
    public final View getInviteView() {
        return this.f;
    }

    @Nullable
    public final YYFrameLayout getMGameViewContainer() {
        return this.d;
    }

    @Nullable
    public final View.OnClickListener getMListener() {
        return this.l;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setClickListener(@NotNull View.OnClickListener r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.l = r2;
    }

    public final void setInviteView(@Nullable View r1) {
        this.f = r1;
    }

    public final void setInviteViewStatus(boolean r2) {
        View r0 = this.f;
        if (r0 == null) goto L9;
        if (r2 == false) goto L6;
        int r3 = 0;
    L7:
        r0.setVisibility(r3);
        return;
    L6:
        r3 = 8;
        goto L7
    }

    public final void setMGameViewContainer(@Nullable YYFrameLayout r1) {
        this.d = r1;
    }

    public final void setMListener(@Nullable View.OnClickListener r1) {
        this.l = r1;
    }

    public final void v3(boolean r5) {
        YYLinearLayout r0 = this.g;
        if (r0 == null) goto L16;
        Sequence<View> r1 = l.b(r0);
        if (r1 == null) goto L25;
        Iterator<View> r2 = r1.iterator();
        if (r2 != null) goto L9;
        return;
    L9:
        if (r2.hasNext() == false) goto L27;
        View r3 = r2.next();
        if (Intrinsics.c(r3.getTag(), "DOWNLOAD_VIEW_TAG") == false) goto L9;
        if (r5 == true) goto L14;
        k.K(r3);
        goto L9
    L14:
        k.Z(r3);
        goto L9
    L27:
        return;
    L25:
        return;
    }

    public final void w3(@NotNull GameInfo r3) {
        Intrinsics.checkNotNullParameter(r3, "info");
        YYTextView r0 = this.i;
        if (r0 == null) goto L6;
        r0.setText(r3.getGname());
    L6:
        g.R(this.h, r3.getIconUrl(), R.drawable.icon_game_default);
    }

    public final void y3(int r4) {
        YYTextView r0 = this.j;
        if (r0 == null) goto L6;
        StringBuilder r1 = new StringBuilder();
        r1.append(r4);
        r1.append('%');
        r0.setText(r1.toString());
    L6:
        ProgressBar r2 = this.k;
        if (r2 == null) goto L11;
        r2.setProgress(r4);
        return;
    }
}
