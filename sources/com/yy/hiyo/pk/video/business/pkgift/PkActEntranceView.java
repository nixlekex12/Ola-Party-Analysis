package com.yy.hiyo.pk.video.business.pkgift;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.bumptech.glide.load.DataSource;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.i0;
import com.yy.base.imageloader.k;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x1;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.show.api.pk.AnchorEntrance;
import net.ihago.show.api.pk.EntranceType;
import net.ihago.show.api.pk.GetAnchorEntranceRes;
import net.ihago.show.api.pk.PKAnchorEntranceNotify;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class PkActEntranceView extends YYConstraintLayout implements View.OnClickListener {
    private long d;

    @Nullable
    private AnchorEntrance f;

    @Nullable
    private AnchorEntrance g;

    @NotNull
    private String h;

    @NotNull
    private String i;

    @Nullable
    private d j;

    @NotNull
    private final Runnable k;

    @NotNull
    private final com.yy.hiyo.pk.databinding.f l;

    public static final class a implements com.yy.base.imageloader.g.d {
        final /* synthetic */ PkActEntranceView a;
        final /* synthetic */ AnchorEntrance b;

        a(PkActEntranceView r1, AnchorEntrance r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@Nullable Bitmap r4) {
            if (r4 == null) goto L5;
            PkActEntranceView r0 = this.a;
            String r1 = this.b.gray_icon;
            Intrinsics.checkNotNullExpressionValue(r1, "anchorEntrance.gray_icon");
            PkActEntranceView.u3(r0, r1);
            BitmapDrawable r2 = new BitmapDrawable(PkActEntranceView.s3(r0).f.getResources(), r4);
            PkActEntranceView.s3(r0).f.f(r2);
            PkActEntranceView.s3(r0).f.invalidate();
            return;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.b(this, r1, r2, r3);
        }
    }

    public static final class b implements com.yy.base.imageloader.g.d {
        final /* synthetic */ PkActEntranceView a;
        final /* synthetic */ AnchorEntrance b;

        b(PkActEntranceView r1, AnchorEntrance r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@Nullable Bitmap r4) {
            if (r4 == null) goto L5;
            PkActEntranceView r0 = this.a;
            String r1 = this.b.entry_icon;
            Intrinsics.checkNotNullExpressionValue(r1, "anchorEntrance.entry_icon");
            PkActEntranceView.t3(r0, r1);
            PkActEntranceView.s3(r0).f.g(r4);
            PkActEntranceView.s3(r0).f.invalidate();
            return;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.b(this, r1, r2, r3);
        }
    }

    public PkActEntranceView(@NotNull Context r4, @NotNull AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attributeSet");
        super(r4, r5);
        this.d = 1000;
        this.h = "";
        this.i = "";
        this.k = new g(this);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.pk.databinding.f r8 = com.yy.hiyo.pk.databinding.f.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…kActViewBinding::inflate)");
        this.l = r8;
        setOnClickListener(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.yy.hiyo.pk.databinding.f.b(r9, this);
        goto L7
    }

    private final void B3(List<AnchorEntrance> r5, long r6) {
        if (r6 > 0) goto L5;
        r6 = 3;
    L5:
        this.d = r6 * ((long) 1000);
        Iterator<T> r7 = r5.iterator();
    L7:
        if (r7.hasNext() == false) goto L20;
        AnchorEntrance r8 = (AnchorEntrance) r7.next();
        Long r9 = r8.type;
        long r0 = EntranceType.EntranceTxt.getValue();
        if (r9 != null) goto L12;
    L14:
        Long r10 = r8.type;
        long r1 = EntranceType.EntranceNum.getValue();
        if (r10 == null) goto L7;
        if (r10.longValue() != r1) goto L7;
        D3(r8);
        goto L7
    L12:
        if (r9.longValue() != r0) goto L14;
        H3(r8);
        goto L14
    L20:
        v3();
        u.Z(this.k);
        u.X(this.k, this.d);
    }

    private final void D3(AnchorEntrance r11) {
        String r0 = r11.gray_icon;
        AnchorEntrance r1 = this.f;
        String r2 = null;
        if (r1 == null) goto L5;
        String r3 = r1.gray_icon;
    L7:
        if (Intrinsics.c(r0, r3) == false) goto L34;
        String r4 = r11.entry_icon;
        AnchorEntrance r5 = this.f;
        if (r5 == null) goto L11;
        String r6 = r5.entry_icon;
    L13:
        if (Intrinsics.c(r4, r6) == false) goto L34;
        String r7 = r11.lang_txt;
        AnchorEntrance r8 = this.f;
        if (r8 == null) goto L17;
        String r9 = r8.lang_txt;
    L19:
        if (Intrinsics.c(r7, r9) == false) goto L34;
        Long r10 = r11.target;
        AnchorEntrance r12 = this.f;
        if (r12 == null) goto L23;
        Long r13 = r12.target;
    L25:
        if (Intrinsics.c(r10, r13) == false) goto L34;
        Long r14 = r11.complete;
        AnchorEntrance r15 = this.f;
        if (r15 == null) goto L29;
        Long r16 = r15.complete;
    L31:
        if (Intrinsics.c(r14, r16) == false) goto L34;
        m.l(com.yy.appbase.extensions.b.a(this), "updateStar return complete :" + r11.complete + " target :" + r11.target, new Object[0]);
        return;
    L29:
        r16 = null;
        goto L31
    L23:
        r13 = null;
        goto L25
    L17:
        r9 = null;
        goto L19
    L11:
        r6 = null;
    L34:
        this.f = r11;
        Long r17 = r11.target;
        if (r17 != null) goto L37;
        long r18 = 0;
    L38:
        AnchorEntrance r19 = this.f;
        if (r19 == null) goto L41;
        Long r20 = r19.complete;
    L42:
        if (r20 != null) goto L44;
        long r21 = 0;
    L45:
        YYTextView r22 = this.l.h;
        AnchorEntrance r23 = this.f;
        if (r23 == null) goto L48;
        r2 = r23.lang_txt;
    L48:
        r22.setText(r2);
        if (r18 > 0) goto L51;
        return;
    L51:
        com.yy.hiyo.pk.databinding.f r24 = this.l;
        if (r18 <= 6) goto L55;
        YYTextView r25 = r24.j;
        StringBuilder r26 = new StringBuilder();
        r26.append(r21);
        r26.append('/');
        r26.append(r18);
        r25.setText(r26.toString());
        this.l.i.setVisibility(0);
        this.l.j.setVisibility(0);
        this.l.f.setVisibility(8);
        com.yy.base.imageloader.g.Q(this.l.i, r11.entry_icon + x1.s(75));
        return;
    L55:
        if (r24.f.getVisibility() == 0) goto L58;
        this.l.f.setVisibility(0);
    L58:
        if (this.l.i.getVisibility() == 8) goto L60;
    L61:
        this.l.i.setVisibility(8);
        this.l.j.setVisibility(8);
    L62:
        setStarBitmap(r11);
        this.l.f.e((int) r18, r21);
        this.l.f.invalidate();
        m.l(com.yy.appbase.extensions.b.a(this), "updateStar, " + r21 + " target " + r18, new Object[0]);
        return;
    L60:
        if (this.l.j.getVisibility() == 8) goto L62;
    L44:
        r21 = r20.longValue();
        goto L45
    L41:
        r20 = null;
        goto L42
    L37:
        r18 = r17.longValue();
        goto L38
    L5:
        r3 = null;
        goto L7
    }

    private final void H3(AnchorEntrance r5) {
        this.g = r5;
        com.yy.base.imageloader.g.Q(this.l.d, r5.entry_icon + x1.t(75, true));
        this.l.c.setText(r5.lang_txt);
    }

    public static /* synthetic */ void r3(PkActEntranceView r0) {
        z3(r0);
    }

    public static final /* synthetic */ com.yy.hiyo.pk.databinding.f s3(PkActEntranceView r0) {
        return r0.l;
    }

    private final void setStarBitmap(AnchorEntrance r4) {
        if (Intrinsics.c(this.h, r4.gray_icon) == true) goto L6;
        com.yy.base.imageloader.g.H(getContext(), r4.gray_icon, new a(this, r4));
    L6:
        if (Intrinsics.c(this.i, r4.entry_icon) == true) goto L9;
        com.yy.base.imageloader.g.H(getContext(), r4.entry_icon, new b(this, r4));
        return;
    }

    public static final /* synthetic */ void t3(PkActEntranceView r0, String r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void u3(PkActEntranceView r0, String r1) {
        r0.h = r1;
    }

    private final void v3() {
        if (this.l.g.getVisibility() == 0) goto L5;
        this.l.g.setVisibility(0);
        this.l.b.setVisibility(8);
    L6:
        u.X(this.k, this.d);
        return;
    L5:
        this.l.g.setVisibility(8);
        this.l.b.setVisibility(0);
        goto L6
    }

    private final void w3(AnchorEntrance r3) {
        if (r3 == null) goto L10;
        String r4 = r3.entry_jump;
        if (r4 == null) goto L10;
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L10;
        i0 r1 = (i0) r0.U(i0.class);
        if (r1 == null) goto L10;
        r1.nO(r4);
    L10:
        d r5 = this.j;
        if (r5 == null) goto L14;
        r5.onPkEntranceClick();
        return;
    }

    private final void y3() {
        if (this.l.g.getVisibility() != 0) goto L6;
        w3(this.f);
    L6:
        if (this.l.b.getVisibility() != 0) goto L9;
        w3(this.g);
        return;
    }

    private static final void z3(PkActEntranceView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.v3();
    }

    public final void C3(@NotNull PKAnchorEntranceNotify r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        Boolean r0 = r4.is_open;
        Intrinsics.checkNotNullExpressionValue(r0, "data.is_open");
        if (r0.booleanValue() == false) goto L5;
        setVisibility(0);
        List<AnchorEntrance> r1 = r4.entrances;
        Intrinsics.checkNotNullExpressionValue(r1, "data.entrances");
        Long r5 = r4.round_time;
        Intrinsics.checkNotNullExpressionValue(r5, "data.round_time");
        B3(r1, r5.longValue());
        return;
    L5:
        setVisibility(8);
        u.Z(this.k);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r1) {
        y3();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u.Z(this.k);
    }

    public final void setCallback(@NotNull d r2) {
        Intrinsics.checkNotNullParameter(r2, "pkCallback");
        this.j = r2;
    }

    public final void setPkAnchor(@NotNull GetAnchorEntranceRes r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        Boolean r0 = r4.is_open;
        Intrinsics.checkNotNullExpressionValue(r0, "data.is_open");
        if (r0.booleanValue() == false) goto L5;
        setVisibility(0);
        List<AnchorEntrance> r1 = r4.entrances;
        Intrinsics.checkNotNullExpressionValue(r1, "data.entrances");
        Long r5 = r4.round_time;
        Intrinsics.checkNotNullExpressionValue(r5, "data.round_time");
        B3(r1, r5.longValue());
        return;
    L5:
        setVisibility(8);
        u.Z(this.k);
    }
}
