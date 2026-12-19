package com.yy.hiyo.user.profile.medal;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.Window;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.h;
import com.opensource.svgaplayer.z;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.widget.d;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.k;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.dialog.frame.e;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.framework.core.ui.svga.i;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.growth.srv.influence.UpLevelInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class c implements f {

    @Nullable
    private final UpLevelInfo a;

    @NotNull
    private d b;

    public static final class a implements d.b {
        final /* synthetic */ com.yy.hiyo.user.databinding.a a;
        final /* synthetic */ Dialog b;

        a(com.yy.hiyo.user.databinding.a r1, Dialog r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.widget.d.b
        public void a() {
            this.a.i.J(true);
            this.a.i.i();
            this.b.dismiss();
        }

        @Override // com.yy.appbase.widget.d.b
        public void b(int r4) {
            this.a.d.setText(x0.l(R.string.tips_got_btn, new Object[]{Integer.valueOf(r4)}));
        }
    }

    public static final class b implements g.d {
        final /* synthetic */ SVGADynamicEntity a;
        final /* synthetic */ String b;

        b(SVGADynamicEntity r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@NotNull Bitmap r3) {
            Intrinsics.checkNotNullParameter(r3, "bitmap");
            this.a.n(r3, this.b);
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

    /* JADX INFO: renamed from: com.yy.hiyo.user.profile.medal.c$c, reason: collision with other inner class name */
    public static final class C2414c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ c a;
        final /* synthetic */ UpLevelInfo b;
        final /* synthetic */ Context c;
        final /* synthetic */ com.yy.hiyo.user.databinding.a d;

        C2414c(c r1, UpLevelInfo r2, Context r3, com.yy.hiyo.user.databinding.a r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r7) {
            if (r7 != null) goto L4;
            return;
        L4:
            SVGADynamicEntity r0 = new SVGADynamicEntity();
            String r1 = x1.r();
            c.b(this.a, this.b.old_level_icon + r1, "touxiang", r0, this.c);
            c.b(this.a, this.b.new_level_icon + r1, "touxiang2", r0, this.c);
            this.d.i.setImageDrawable(new h(r7, r0));
            this.d.i.A();
        }
    }

    public c(@Nullable UpLevelInfo r2) {
        this.a = r2;
        this.b = new d(5);
    }

    public static /* synthetic */ void a(com.yy.hiyo.user.databinding.a r0, Dialog r1, c r2, View r3) {
        c(r0, r1, r2, r3);
    }

    public static final /* synthetic */ void b(c r0, String r1, String r2, SVGADynamicEntity r3, Context r4) {
        r0.e(r1, r2, r3, r4);
    }

    private static final void c(com.yy.hiyo.user.databinding.a r1, Dialog r2, c r3, View r4) {
        Intrinsics.checkNotNullParameter(r1, "$binding");
        Intrinsics.checkNotNullParameter(r2, "$this_apply");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r1.i.J(true);
        r1.i.i();
        r2.dismiss();
        r3.b.a();
    }

    private final void d(UpLevelInfo r4, com.yy.hiyo.user.databinding.a r5, Context r6) {
        if (r4 == null) goto L12;
        f(r5, r4, r4, r6);
        if (CommonExtensionsKt.k(r4.name) == false) goto L6;
        r5.h.setVisibility(0);
        r5.h.setText(r4.name);
    L8:
        if (CommonExtensionsKt.k(r4.upgrade_instruction) == false) goto L10;
        r5.g.setVisibility(0);
        r5.f.setVisibility(0);
        r5.f.setText(r4.upgrade_instruction);
        return;
    L10:
        r5.g.setVisibility(8);
        r5.f.setVisibility(8);
        return;
    L6:
        r5.h.setVisibility(8);
        goto L8
    }

    private final void e(String r2, String r3, SVGADynamicEntity r4, Context r5) {
        g.H(r5, r2, new b(r4, r3));
    }

    private final void f(com.yy.hiyo.user.databinding.a r3, UpLevelInfo r4, UpLevelInfo r5, Context r6) {
        i.l(r3.i, r4.svga_url, new C2414c(this, r5, r6, r3));
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.h1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r5) {
        if (r5 == null) goto L8;
        final com.yy.hiyo.user.databinding.a r0 = com.yy.hiyo.user.databinding.a.c(r5.getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(r0, "inflate(layoutInflater)");
        r5.setContentView(r0.b());
        Window r1 = r5.getWindow();
        if (r1 == null) goto L6;
        r1.setLayout(-1, -1);
    L6:
        UpLevelInfo r2 = this.a;
        Context r3 = r5.getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "dialog.context");
        d(r2, r0, r3);
        r0.d.setOnClickListener(new com.yy.hiyo.user.profile.medal.b(r0, r5, this));
        this.b.d(new a(r0, r5));
        this.b.e();
        return;
    }
}
