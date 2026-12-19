package com.yy.hiyo.im.session.ui.window.chattab.view;

import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.LayoutRes;
import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.hiyo.im.session.base.data.BaseTab;
import com.yy.hiyo.im.session.base.data.RedPoint;
import com.yy.weight.extensions.k;
import com.yy.weight.image.NiceImageView;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public class TabView extends YYConstraintLayout {

    @NotNull
    private final com.yy.base.event.kvo.helper.a d;

    @Nullable
    private YYTextView f;

    @Nullable
    private YYView g;

    @Nullable
    private YYView h;

    @Nullable
    private NiceImageView i;

    @Nullable
    private YYTextView j;

    @Nullable
    private BaseTab k;

    @Nullable
    private Function1<? super View, Unit> l;

    @Nullable
    private Function1<? super BaseTab, Unit> m;

    @NotNull
    private final GestureDetector n;

    public static final class a extends GestureDetector.SimpleOnGestureListener {
        final /* synthetic */ TabView a;

        a(TabView r1) {
            this.a = r1;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(@NotNull MotionEvent r3) {
            Intrinsics.checkNotNullParameter(r3, "e");
            boolean r1 = true;
            if (r3.getAction() == 1) goto L6;
            r1 = false;
        L6:
            if (r1 == true) goto L8;
            return false;
        L8:
            return this.a.y3();
        }
    }

    @JvmOverloads
    public TabView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public TabView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.d = new com.yy.base.event.kvo.helper.a(this);
        View.inflate(r2, getLayoutId(), this);
        this.f = (YYTextView) findViewById(R.id.red_point_count);
        this.g = (YYView) findViewById(R.id.red_point);
        this.h = (YYView) findViewById(R.id.selected_bar);
        this.i = (NiceImageView) findViewById(R.id.icon);
        this.j = (YYTextView) findViewById(R.id.tv_text);
        setOnClickListener(new b(this));
        YYTextView r5 = this.f;
        if (r5 == null) goto L5;
        k.H(r5);
    L5:
        this.n = new GestureDetector(r2, new a(this));
    }

    public /* synthetic */ TabView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void r3(TabView r0, View r1) {
        s3(r0, r1);
    }

    private static final void s3(TabView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        BaseTab r2 = r0.k;
        if (r2 == null) goto L8;
        Function1<? super BaseTab, Unit> r3 = r0.m;
        if (r3 == null) goto L9;
        r3.invoke(r2);
        return;
    L9:
        return;
    }

    private final boolean u3(String r4) {
        if (r4 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L11;
    L12:
        return true;
    L11:
        if (Intrinsics.c(r4, "https://o-static.ihago.net/ikxd/22e01f3a0ae739ace0d43f4216037839/groupframe.png") == true) goto L12;
        return false;
    L5:
        if (r4.length() == 0) goto L8;
        r2 = false;
        goto L9
    }

    private final void z3() {
        BaseTab r0 = this.k;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getRedPoint().getType() != RedPoint.Type.COUNT) goto L25;
        YYView r1 = this.g;
        if (r1 == null) goto L10;
        k.E(r1);
    L10:
        if (r0.getRedPoint().getRedCount() <= 0) goto L22;
        YYTextView r2 = this.f;
        if (r2 == null) goto L14;
        k.Y(r2);
    L14:
        YYTextView r3 = this.f;
        if (r3 != null) goto L18;
        return;
    L18:
        if (r0.getRedPoint().getRedCount() <= 99) goto L20;
        String r4 = "99+";
    L21:
        r3.setText(r4);
        return;
    L20:
        r4 = String.valueOf(r0.getRedPoint().getRedCount());
        goto L21
    L22:
        View r5 = this.f;
        if (r5 == null) goto L39;
    L35:
        k.E(r5);
        return;
    L39:
        return;
    L25:
        YYTextView r6 = this.f;
        if (r6 == null) goto L29;
        k.E(r6);
    L29:
        if (r0.getRedPoint().getRedCount() <= 0) goto L33;
        YYView r7 = this.g;
        if (r7 == null) goto L40;
        k.Y(r7);
        return;
    L40:
        return;
    L33:
        r5 = this.g;
        if (r5 != null) goto L35;
    }

    @Nullable
    protected final BaseTab getData() {
        return this.k;
    }

    @NotNull
    public final View getIconView() {
        NiceImageView r0 = this.i;
        Intrinsics.e(r0);
        return r0;
    }

    @NotNull
    protected final com.yy.base.event.kvo.helper.a getKvoBinder() {
        return this.d;
    }

    @LayoutRes
    protected int getLayoutId() {
        return R.layout.layout_im_tab_item;
    }

    @Nullable
    public final Function1<BaseTab, Unit> getOnSelectListener() {
        return this.m;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @KvoMethodAnnotation(name = "kvo_red_point_count", sourceClass = RedPoint.class)
    public final void onRedPointCountChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        z3();
    }

    @KvoMethodAnnotation(name = "kvo_red_point_type", sourceClass = RedPoint.class)
    public final void onRedPointTypeChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        z3();
    }

    @KvoMethodAnnotation(name = "kvo_tab_is_select", sourceClass = BaseTab.class)
    public final void onSelectChangeInner(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        v3();
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NotNull MotionEvent r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        if (this.n.onTouchEvent(r2) == false) goto L7;
        return true;
    L7:
        return super.onTouchEvent(r2);
    }

    public final void setData(@Nullable BaseTab r3) {
        this.k = r3;
        if (r3 != null) goto L5;
        k.E(this);
    L6:
        this.d.a();
        this.d.d(r3);
        com.yy.base.event.kvo.helper.a r0 = this.d;
        if (r3 == null) goto L9;
        RedPoint r1 = r3.getRedPoint();
    L10:
        r0.d(r1);
        t3(r3);
        return;
    L9:
        r1 = null;
        goto L10
    L5:
        k.Y(this);
        goto L6
    }

    public final void setOnDoubleClickListener(@Nullable Function1<? super View, Unit> r1) {
        this.l = r1;
    }

    public final void setOnSelectListener(@Nullable Function1<? super BaseTab, Unit> r1) {
        this.m = r1;
    }

    protected void t3(@Nullable BaseTab r1) {
    }

    public void v3() {
        BaseTab r0 = this.k;
        if (r0 == null) goto L58;
        boolean r1 = r0.isSelect();
        YYView r2 = this.h;
        if (r2 == null) goto L11;
        if (r1 == false) goto L9;
        int r4 = 0;
    L10:
        r2.setVisibility(r4);
        goto L11
    L9:
        r4 = 8;
    L11:
        if (r1 == false) goto L13;
        int r3 = -1;
    L14:
        setBackgroundColor(r3);
        if (r0.getIconUrl() != null) goto L24;
        g.P(this.i, r0.getDefaultIconRes());
        YYTextView r5 = this.j;
        if (r5 == null) goto L19;
        k.E(r5);
    L19:
        NiceImageView r6 = this.i;
        if (r6 == null) goto L60;
        r6.setSelected(r0.isSelect());
        return;
    L60:
        return;
    L24:
        if (u3(r0.getIconUrl()) == true) goto L26;
    L50:
        g.Q(this.i, r0.getIconUrl() + x1.r());
        YYTextView r7 = this.j;
        if (r7 == null) goto L53;
        k.E(r7);
    L53:
        NiceImageView r8 = this.i;
        if (r8 == null) goto L62;
    L56:
        r8.setSelected(false);
        return;
    L62:
        return;
    L26:
        if (r0.getText().length() <= 0) goto L28;
        boolean r9 = true;
    L29:
        if (r9 == false) goto L50;
        String r10 = r0.getText();
        YYTextView r11 = this.j;
        if (r11 == null) goto L33;
        TextPaint r12 = r11.getPaint();
    L34:
        String r13 = TextUtils.ellipsize(r10, r12, w0.d(35.0f), TextUtils.TruncateAt.END).toString();
        if (h.y(r13, "…", false, 2, null) == false) goto L38;
        r13 = r13.subSequence(0, h.h0(r13, "…", 0, false, 6, null)).toString();
        m.l("TabView", "name ellipsize… = " + r13, new Object[0]);
    L40:
        m.l("TabView", "name ellipsize after = " + r13, new Object[0]);
        g.P(this.i, r0.getRandomIcon());
        YYTextView r14 = this.j;
        if (r14 == null) goto L44;
        r14.setText(r13);
    L44:
        YYTextView r15 = this.j;
        if (r15 == null) goto L47;
        k.Y(r15);
    L47:
        r8 = this.i;
        if (r8 != null) goto L56;
        return;
    L38:
        if (TextUtils.isEmpty(r13) == false) goto L40;
        m.l("TabView", "name ellipsized empty", new Object[0]);
        r13 = r0.getText();
        goto L40
    L33:
        r12 = null;
        goto L34
    L28:
        r9 = false;
        goto L29
    L13:
        r3 = 0;
        goto L14
    }

    public final void w3() {
        BaseTab r0 = this.k;
        if (r0 == null) goto L8;
        Function1<? super BaseTab, Unit> r1 = this.m;
        if (r1 == null) goto L9;
        r1.invoke(r0);
        return;
    L9:
        return;
    }

    public final boolean y3() {
        Function1<? super View, Unit> r0 = this.l;
        if (r0 != null) goto L6;
        return false;
    L6:
        r0.invoke(this);
        return true;
    }
}
