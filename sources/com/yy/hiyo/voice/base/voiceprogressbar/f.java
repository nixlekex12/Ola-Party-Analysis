package com.yy.hiyo.voice.base.voiceprogressbar;

import android.content.Context;
import android.view.View;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.framework.core.t;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.weight.YYPlaceHolderView;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class f implements b, t, a {

    @NotNull
    private final String a;
    private boolean b;

    @NotNull
    private HashMap<Integer, View> c;

    @Nullable
    private i d;

    public f() {
        this.a = "KtvProgressBarService";
        this.c = new HashMap();
        z.i().p(com.yy.framework.core.e.p, this);
    }

    public static /* synthetic */ void d(f r0) {
        n(r0);
    }

    public static /* synthetic */ void e(f r0) {
        l(r0);
    }

    public static /* synthetic */ void f(f r0) {
        h(r0);
    }

    private static final void h(f r6) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        r6.b = false;
        Set<Integer> r1 = r6.c.keySet();
        Intrinsics.checkNotNullExpressionValue(r1, "viewMap.keys");
        Iterator<T> r2 = r1.iterator();
    L4:
        if (r2.hasNext() == false) goto L14;
        Integer r3 = (Integer) r2.next();
        m.l(r6.a, "close, source:%s", new Object[]{r3});
        View r4 = r6.c.get(r3);
        if (r4 == null) goto L9;
        r4.setVisibility(8);
    L9:
        View r5 = r6.c.get(r3);
        if (r5 == null) goto L4;
        YYSvgaImageView r7 = (YYSvgaImageView) r5.findViewById(R.id.playSvga);
        if (r7 == null) goto L4;
        r7.I();
        goto L4
    }

    private final void i(YYPlaceHolderView r2, View r3) {
        if (r2.getParent() != null) goto L5;
        return;
    L5:
        r2.c(r3);
        if (this.b == false) goto L8;
        int r4 = 0;
    L9:
        r3.setVisibility(r4);
        p((YYTextView) r3.findViewById(R.id.musicInfoName));
        return;
    L8:
        r4 = 8;
        goto L9
    }

    private static final void l(f r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Set<Integer> r0 = r3.c.keySet();
        Intrinsics.checkNotNullExpressionValue(r0, "viewMap.keys");
        Iterator<T> r1 = r0.iterator();
    L4:
        if (r1.hasNext() == false) goto L10;
        Integer r2 = (Integer) r1.next();
        View r4 = r3.c.get(r2);
        if (r4 == null) goto L4;
        YYSvgaImageView r5 = (YYSvgaImageView) r4.findViewById(R.id.playSvga);
        if (r5 == null) goto L4;
        r5.v();
        goto L4
    }

    private static final void n(f r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.b = true;
        r1.q();
    }

    private final void p(YYTextView r8) {
        if (this.d == null) goto L15;
        if (r8 == null) goto L16;
        boolean r0 = com.yy.base.utils.network.g.N(com.yy.base.g.b);
        String r1 = this.a;
        Object[] r3 = new Object[2];
        i r4 = this.d;
        if (r4 == null) goto L8;
        String r5 = r4.e();
    L9:
        r3[0] = r5;
        r3[1] = Boolean.valueOf(r0);
        m.l(r1, "showSongInfo:%s, currentNet:%s", r3);
        if (r0 == false) goto L12;
        i r2 = this.d;
        Intrinsics.e(r2);
        i r6 = this.d;
        Intrinsics.e(r6);
        String r7 = x0.l(R.string.short_tips_progress_info, new Object[]{r2.e(), r6.b()});
    L13:
        r8.setText(r7);
        return;
    L12:
        i r9 = this.d;
        Intrinsics.e(r9);
        i r10 = this.d;
        Intrinsics.e(r10);
        r7 = x0.l(R.string.short_tips_progress_info_neterror, new Object[]{r9.e(), r10.b()});
        goto L13
    L8:
        r5 = null;
        goto L9
    L16:
        return;
    }

    private final void q() {
        Set<Integer> r0 = this.c.keySet();
        Intrinsics.checkNotNullExpressionValue(r0, "viewMap.keys");
        Iterator<T> r1 = r0.iterator();
    L4:
        if (r1.hasNext() == false) goto L18;
        Integer r2 = (Integer) r1.next();
        m.l(this.a, "showView, source:%s", new Object[]{r2});
        View r3 = this.c.get(r2);
        if (r3 == null) goto L9;
        r3.setVisibility(0);
    L9:
        View r4 = this.c.get(r2);
        if (r4 == null) goto L12;
        YYTextView r5 = (YYTextView) r4.findViewById(R.id.musicInfoName);
    L13:
        p(r5);
        View r6 = this.c.get(r2);
        if (r6 == null) goto L4;
        YYSvgaImageView r7 = (YYSvgaImageView) r6.findViewById(R.id.playSvga);
        if (r7 == null) goto L4;
        r7.A();
        goto L4
    L12:
        r5 = null;
        goto L13
    }

    @Override // com.yy.hiyo.voice.base.voiceprogressbar.b
    public void BC(@NotNull i r2) {
        Intrinsics.checkNotNullParameter(r2, "songInfo");
        this.d = r2;
    }

    @Override // com.yy.hiyo.voice.base.voiceprogressbar.b
    public void Ip(int r4) {
        if (this.c.containsKey(Integer.valueOf(r4)) == false) goto L9;
        View r0 = this.c.get(Integer.valueOf(r4));
        if (r0 == null) goto L7;
        r0.setTag(R.id.yy_recycled, Boolean.TRUE);
    L7:
        this.c.remove(Integer.valueOf(r4));
        return;
    }

    @Override // com.yy.hiyo.voice.base.voiceprogressbar.b
    @Nullable
    public i Rp() {
        return this.d;
    }

    @Override // com.yy.hiyo.voice.base.voiceprogressbar.a
    public void b(@Nullable h r3, int r4) {
        if (Intrinsics.c(r3, this.c.get(Integer.valueOf(r4))) == false) goto L6;
        this.c.remove(Integer.valueOf(r4));
        return;
    }

    @Override // com.yy.hiyo.voice.base.voiceprogressbar.a
    public void c(@Nullable h r3, int r4) {
        if (this.c.get(Integer.valueOf(r4)) != null) goto L13;
        if (r3 == null) goto L14;
        Object r0 = r3.getTag(R.id.yy_recycled);
        if ((r0 instanceof Boolean) == true) goto L9;
    L11:
        Integer r5 = Integer.valueOf(r4);
        this.c.put(r5, r3);
        return;
    L9:
        if (((Boolean) r0).booleanValue() == false) goto L11;
        return;
    L14:
        return;
    }

    @Override // com.yy.hiyo.voice.base.voiceprogressbar.b
    public void close() {
        u.W(new e(this));
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r3) {
        boolean r0 = false;
        if (r3 != null) goto L5;
    L7:
        if (r0 == true) goto L9;
        return;
    L9:
        if (this.b == true) goto L11;
        return;
    L11:
        q();
        return;
    L5:
        if (r3.a != com.yy.framework.core.e.p) goto L7;
        r0 = true;
        goto L7
    }

    @Override // com.yy.hiyo.voice.base.voiceprogressbar.b
    public void pause() {
        u.W(new c(this));
    }

    @Override // com.yy.hiyo.voice.base.voiceprogressbar.b
    public void qJ(int r3, @NotNull YYPlaceHolderView r4, boolean r5, @Nullable View.OnClickListener r6) {
        Intrinsics.checkNotNullParameter(r4, "placeView");
        if (r5 == true) goto L5;
        Context r1 = r4.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "placeView.context");
        h r7 = new h(r1, this, r3, r6);
        i(r4, r7);
        r7.setCallback(this);
        return;
    L5:
        if (this.c.containsKey(Integer.valueOf(r3)) == false) goto L9;
        View r8 = this.c.get(Integer.valueOf(r3));
        if (r8 == null) goto L12;
        i(r4, r8);
        return;
    L12:
        return;
    L9:
        Context r2 = r4.getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "placeView.context");
        h r9 = new h(r2, this, r3, r6);
        i(r4, r9);
        r9.setCallback(this);
        Integer r10 = Integer.valueOf(r3);
        this.c.put(r10, r9);
    }

    @Override // com.yy.hiyo.voice.base.voiceprogressbar.b
    public void show() {
        u.W(new d(this));
    }
}
