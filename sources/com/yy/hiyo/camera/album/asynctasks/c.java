package com.yy.hiyo.camera.album.asynctasks;

import android.content.Context;
import android.os.AsyncTask;
import com.yy.hiyo.camera.album.extensions.ContextKt;
import com.yy.hiyo.camera.album.helpers.h;
import com.yy.hiyo.camera.base.ablum.models.Medium;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class c extends AsyncTask<Void, Void, ArrayList<com.yy.hiyo.camera.base.ablum.models.b>> {

    @NotNull
    private final Context a;

    @NotNull
    private final String b;
    private final boolean c;
    private final boolean d;
    private final boolean e;

    @NotNull
    private final Function1<ArrayList<com.yy.hiyo.camera.base.ablum.models.b>, Unit> f;

    @NotNull
    private final h g;

    /* JADX WARN: Multi-variable type inference failed */
    public c(@NotNull Context r2, @NotNull String r3, boolean r4, boolean r5, boolean r6, @NotNull Function1<? super ArrayList<com.yy.hiyo.camera.base.ablum.models.b>, Unit> r7) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "mPath");
        Intrinsics.checkNotNullParameter(r7, "callback");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.g = new h(r2);
    }

    @NotNull
    protected ArrayList<com.yy.hiyo.camera.base.ablum.models.b> a(@NotNull Void... r19) {
        Intrinsics.checkNotNullParameter(r19, "params");
        if (this.e == false) goto L5;
        String r1 = "show_all";
    L7:
        if ((ContextKt.m(this.a).a0(r1) & 8) == 0) goto L9;
    L12:
        boolean r3 = true;
    L14:
        if ((ContextKt.m(this.a).a0(r1) & 4) == 0) goto L16;
        boolean r15 = true;
    L17:
        ArrayList<String> r16 = ContextKt.p(this.a);
        boolean r17 = ContextKt.m(this.a).s0();
        if (this.e == false) goto L37;
        ArrayList<String> r6 = this.g.i();
        ArrayList r7 = new ArrayList();
        Iterator<T> r8 = r6.iterator();
    L21:
        if (r8.hasNext() == false) goto L32;
        Object r9 = r8.next();
        String r10 = (String) r9;
        if (Intrinsics.c(r10, "recycle_bin") == false) goto L25;
    L29:
        boolean r11 = false;
    L30:
        if (r11 == false) goto L21;
        r7.add(r9);
        goto L21
    L25:
        if (Intrinsics.c(r10, "favorites") == true) goto L29;
        if (ContextKt.m(this.a).z(r10) == true) goto L29;
        r11 = true;
        goto L30
    L32:
        ArrayList<Medium> r4 = new ArrayList();
        Iterator r5 = r7.iterator();
    L34:
        if (r5.hasNext() == false) goto L36;
        String r12 = (String) r5.next();
        r4.addAll(this.g.e(r12, this.c, this.d, r3, r15, r16, r17, false));
        goto L34
    L36:
        this.g.q(r4, ContextKt.m(this.a).a0("show_all"));
    L39:
        return this.g.o(r4, r1);
    L37:
        r4 = h.f(this.g, this.b, this.c, this.d, r3, r15, r16, r17, false, TJ.FLAG_FORCESSE3, null);
        goto L39
    L16:
        r15 = false;
        goto L17
    L9:
        if ((ContextKt.m(this.a).c0(r1) & 4) != 0) goto L12;
        r3 = false;
        goto L14
    L5:
        r1 = this.b;
        goto L7
    }

    protected void b(@NotNull ArrayList<com.yy.hiyo.camera.base.ablum.models.b> r2) {
        Intrinsics.checkNotNullParameter(r2, "media");
        super.onPostExecute(r2);
        this.f.invoke(r2);
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ ArrayList<com.yy.hiyo.camera.base.ablum.models.b> doInBackground(Void[] r1) {
        return a(r1);
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ void onPostExecute(ArrayList<com.yy.hiyo.camera.base.ablum.models.b> r1) {
        b(r1);
    }
}
