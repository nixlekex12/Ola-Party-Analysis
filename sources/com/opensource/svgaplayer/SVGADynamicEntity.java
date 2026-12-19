package com.opensource.svgaplayer;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Handler;
import android.text.BoringLayout;
import android.text.StaticLayout;
import android.text.TextPaint;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.net.URL;
import java.util.HashMap;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class SVGADynamicEntity {

    @NotNull
    private HashMap<String, Boolean> a;

    @NotNull
    private HashMap<String, Bitmap> b;

    @NotNull
    private HashMap<String, String> c;

    @NotNull
    private HashMap<String, TextPaint> d;

    @NotNull
    private HashMap<String, StaticLayout> e;

    @NotNull
    private HashMap<String, BoringLayout> f;

    @NotNull
    private HashMap<String, Function2<Canvas, Integer, Boolean>> g;

    @NotNull
    private HashMap<String, int[]> h;

    @NotNull
    private HashMap<String, b> i;

    @NotNull
    private HashMap<String, kotlin.jvm.functions.o<Canvas, Integer, Integer, Integer, Boolean>> j;
    private boolean k;

    public SVGADynamicEntity() {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = new HashMap();
        this.f = new HashMap();
        this.g = new HashMap();
        this.h = new HashMap();
        this.i = new HashMap();
        this.j = new HashMap();
    }

    public static /* synthetic */ void a(String r0, Handler r1, SVGADynamicEntity r2, String r3) {
        p(r0, r1, r2, r3);
    }

    private static final void p(String r2, Handler r3, SVGADynamicEntity r4, String r5) {
        Intrinsics.checkNotNullParameter(r2, "$url");
        Intrinsics.checkNotNullParameter(r3, "$handler");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "$forKey");
        SVGAParser.f.c().A().b(new URL(r2), new SVGADynamicEntity$setDynamicImage$1$1(r3, r4, r5), SVGADynamicEntity$setDynamicImage$1$2.INSTANCE);
    }

    public final void b() {
        this.k = true;
        this.a.clear();
        this.b.clear();
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.g.clear();
        this.i.clear();
        this.h.clear();
        this.j.clear();
    }

    @NotNull
    public final HashMap<String, BoringLayout> c() {
        return this.f;
    }

    @NotNull
    public final HashMap<String, Function2<Canvas, Integer, Boolean>> d() {
        return this.g;
    }

    @NotNull
    public final HashMap<String, kotlin.jvm.functions.o<Canvas, Integer, Integer, Integer, Boolean>> e() {
        return this.j;
    }

    @NotNull
    public final HashMap<String, Boolean> f() {
        return this.a;
    }

    @NotNull
    public final HashMap<String, b> g() {
        return this.i;
    }

    @NotNull
    public final HashMap<String, Bitmap> h() {
        return this.b;
    }

    @NotNull
    public final HashMap<String, StaticLayout> i() {
        return this.e;
    }

    @NotNull
    public final HashMap<String, String> j() {
        return this.c;
    }

    @NotNull
    public final HashMap<String, TextPaint> k() {
        return this.d;
    }

    @NotNull
    public final HashMap<String, int[]> l() {
        return this.h;
    }

    public final boolean m() {
        return this.k;
    }

    public final void n(@NotNull Bitmap r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "bitmap");
        Intrinsics.checkNotNullParameter(r3, "forKey");
        this.b.put(r3, r2);
    }

    public final void o(@NotNull final String r4, @NotNull final String r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r5, "forKey");
        final Handler r0 = new Handler();
        SVGAParser.f.d().execute(new i(r4, r0, this, r5));
    }

    public final void q(@NotNull StaticLayout r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "layoutText");
        Intrinsics.checkNotNullParameter(r3, "forKey");
        this.k = true;
        this.e.put(r3, r2);
    }

    public final void r(@NotNull String r2, @NotNull TextPaint r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "text");
        Intrinsics.checkNotNullParameter(r3, "textPaint");
        Intrinsics.checkNotNullParameter(r4, "forKey");
        this.k = true;
        this.c.put(r4, r2);
        this.d.put(r4, r3);
    }

    public final void s(boolean r1) {
        this.k = r1;
    }
}
