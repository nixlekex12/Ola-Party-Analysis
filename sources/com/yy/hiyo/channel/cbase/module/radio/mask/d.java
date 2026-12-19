package com.yy.hiyo.channel.cbase.module.radio.mask;

import android.content.Context;
import android.content.SharedPreferences;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.videoeffect.orangefilter.view.MaskPanelView;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class d extends YYLinearLayout implements c {

    @Nullable
    private l a;

    @Nullable
    private MaskPanelView b;

    @Nullable
    private com.yy.hiyo.channel.cbase.module.radio.mask.b c;

    public static final class a implements MaskPanelView.a {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.videoeffect.orangefilter.view.MaskPanelView.a
        public void a(@NotNull com.yy.hiyo.videoeffect.orangefilter.data.b r2) {
            Intrinsics.checkNotNullParameter(r2, "item");
            com.yy.hiyo.channel.cbase.module.radio.mask.b r0 = d.r(this.a);
            if (r0 == null) goto L6;
            r0.a(r2);
            return;
        }

        @Override // com.yy.hiyo.videoeffect.orangefilter.view.MaskPanelView.a
        public void c() {
            com.yy.hiyo.channel.cbase.module.radio.mask.b r0 = d.r(this.a);
            if (r0 == null) goto L6;
            r0.b();
            return;
        }
    }

    public static final class b extends l.f {
        b() {
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void o9(@Nullable l r1) {
            super.o9(r1);
        }
    }

    public d(@Nullable Context r1) {
        super(r1);
        s();
    }

    private final SharedPreferences getRadioVideoSp() {
        return com.yy.hiyo.voice.base.channelvoice.c.a.b();
    }

    public static final /* synthetic */ com.yy.hiyo.channel.cbase.module.radio.mask.b r(d r0) {
        return r0.c;
    }

    private final void s() {
        if (this.b != null) goto L5;
        MaskPanelView r0 = new MaskPanelView(getContext());
        this.b = r0;
        Intrinsics.e(r0);
        r0.setMItemClickListener(new a(this));
    L5:
        LinearLayout.LayoutParams r1 = new LinearLayout.LayoutParams(-1, w0.d(210.0f));
        addView(this.b, r1);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.mask.c
    public void n4(@NotNull List<Object> r5) {
        Intrinsics.checkNotNullParameter(r5, "mutableList");
        int r0 = getRadioVideoSp().getInt("radio_mask_id", -1);
        if (r0 == (-1)) goto L12;
        Iterator<T> r1 = r5.iterator();
    L6:
        if (r1.hasNext() == false) goto L12;
        Object r2 = r1.next();
        if ((r2 instanceof com.yy.hiyo.videoeffect.orangefilter.data.b) == false) goto L6;
        com.yy.hiyo.videoeffect.orangefilter.data.b r3 = (com.yy.hiyo.videoeffect.orangefilter.data.b) r2;
        if (r3.c() != r0) goto L6;
        r3.n(true);
    L12:
        MaskPanelView r4 = this.b;
        if (r4 == null) goto L23;
        r4.setMaskList(r5);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.mask.c
    public void setPresenter(@NotNull e r2) {
        Intrinsics.checkNotNullParameter(r2, "maskPanelPresenter");
        this.c = r2;
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.mask.c
    public void u2(int r2) {
        MaskPanelView r0 = this.b;
        if (r0 == null) goto L6;
        r0.u2(r2);
        return;
    }

    public final void x(@Nullable DefaultWindow r4) {
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        r0.addRule(12);
        if (this.a != null) goto L5;
        l r1 = new l(getContext());
        this.a = r1;
        Intrinsics.e(r1);
        l r2 = this.a;
        Intrinsics.e(r2);
        r1.setShowAnim(r2.createBottomShowAnimation());
        l r3 = this.a;
        Intrinsics.e(r3);
        l r5 = this.a;
        Intrinsics.e(r5);
        r3.setHideAnim(r5.createBottomHideAnimation());
        l r6 = this.a;
        Intrinsics.e(r6);
        r6.setListener(new b());
    L5:
        l r7 = this.a;
        Intrinsics.e(r7);
        r7.setContent(this, r0);
        if (r4 == null) goto L11;
        e0 r8 = r4.getPanelLayer();
        if (r8 == null) goto L12;
        r8.xc(this.a, true);
        return;
    L12:
        return;
    }
}
