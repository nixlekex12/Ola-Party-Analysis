package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.Window;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.inmobi.adquality.models.AdQualityControl;
import com.inmobi.adquality.models.AdQualityResult;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.ByteArrayOutputStream;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class f0 {

    @NotNull
    public final AdConfig.AdQualityConfig a;

    @Nullable
    public final l5 b;

    @NotNull
    public final AtomicBoolean c;

    @NotNull
    public final AtomicBoolean d;

    @NotNull
    public final AtomicBoolean e;

    @NotNull
    public final CopyOnWriteArrayList<g0<?>> f;

    @Nullable
    public AdQualityControl g;

    @Nullable
    public AdQualityResult h;

    @NotNull
    public String i;

    @NotNull
    public JSONObject j;

    @NotNull
    public final AtomicBoolean k;

    public static final class a implements jb {
        public final /* synthetic */ f0 a;
        public final /* synthetic */ boolean b;

        public a(f0 r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.inmobi.media.jb
        public void a(@Nullable Exception r3) {
            this.a.a("error in pushing to queue", r3);
        }

        @Override // com.inmobi.media.jb
        public void a(Object r3) {
            ((Boolean) r3).booleanValue();
            l5 r4 = this.a.b;
            if (r4 == null) goto L7;
            r4.c("AdQualityManager", "result pushed to queue");
        L7:
            if (this.b == false) goto L10;
            this.a.a();
            return;
        }
    }

    public static final class b implements jb {
        public final /* synthetic */ f0 a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ zc c;
        public final /* synthetic */ String d;

        public b(f0 r1, boolean r2, zc r3, String r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.inmobi.media.jb
        public void a(@Nullable Exception r3) {
            this.a.a(r3, this.c);
        }

        @Override // com.inmobi.media.jb
        public void a(Object r9) {
            String r1 = (String) r9;
            Intrinsics.checkNotNullParameter(r1, "result");
            f0 r0 = this.a;
            String r2 = "file saved - " + r1 + " , isReporting - " + this.b;
            l5 r3 = r0.b;
            if (r3 == null) goto L6;
            r3.c("AdQualityManager", r2);
        L6:
            f0 r7 = this.a;
            zc r4 = this.c;
            String r5 = this.d;
            boolean r6 = this.b;
            r7.getClass();
            Intrinsics.checkNotNullParameter(r1, "result");
            Intrinsics.checkNotNullParameter(r4, "process");
            Intrinsics.checkNotNullParameter(r5, "beacon");
            Unit r10 = null;
            if (r6 == false) goto L9;
            r7.a(new AdQualityResult(r1, null, r5, r7.j.toString()), false);
            return;
        L9:
            r7.f.remove(r4);
            AdQualityResult r8 = r7.h;
            if (r8 == null) goto L13;
            r8.setImageLocation(r1);
            r10 = Unit.a;
        L13:
            if (r10 != null) goto L15;
            r7.h = new AdQualityResult(r1, null, r5, null, 8, null);
        L15:
            r7.a(Intrinsics.o("file is saved. result - ", r7.h));
            r7.a(true);
        }
    }

    public static final class c implements jb {
        public final /* synthetic */ f0 a;
        public final /* synthetic */ w1 b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ e0 d;

        public c(f0 r1, w1 r2, boolean r3, e0 r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.inmobi.media.jb
        public void a(@Nullable Exception r3) {
            this.a.a(r3, this.b);
        }

        @Override // com.inmobi.media.jb
        public void a(Object r7) {
            Bitmap r8 = (Bitmap) r7;
            f0 r0 = this.a;
            w1 r1 = this.b;
            boolean r2 = this.c;
            e0 r3 = this.d;
            r0.getClass();
            Intrinsics.checkNotNullParameter(r1, "process");
            r0.a(Intrinsics.o("Screen shot result received - isReporting - ", Boolean.valueOf(r2)));
            r0.f.remove(r1);
            ByteArrayOutputStream r4 = new ByteArrayOutputStream();
            if (r8 == null) goto L6;
            r8.compress(Bitmap.CompressFormat.JPEG, 100, r4);
        L6:
            byte[] r5 = r4.toByteArray();
            if (r8 == null) goto L13;
            if (r3 == null) goto L13;
            r3.c();
        L13:
            if (r2 == true) goto L21;
            AdQualityControl r6 = r0.g;
            if (r6 == null) goto L22;
            String r9 = r6.getBeacon();
            if (r9 == null) goto L22;
            r0.a(Intrinsics.o("saving to file - beacon - ", r9));
            Intrinsics.checkNotNullExpressionValue(r5, "imageBytes");
            r0.a(r9, r5, false);
        L22:
            r0.k.set(false);
            return;
        L21:
            String r10 = r0.i;
            Intrinsics.checkNotNullExpressionValue(r5, "imageBytes");
            r0.a(r10, r5, true);
            goto L22
        }
    }

    public f0(@NotNull AdConfig.AdQualityConfig r2, @Nullable l5 r3) {
        Intrinsics.checkNotNullParameter(r2, "adQualityConfig");
        this.a = r2;
        this.b = r3;
        this.c = new AtomicBoolean(false);
        this.d = new AtomicBoolean(false);
        this.e = new AtomicBoolean(false);
        this.f = new CopyOnWriteArrayList();
        this.i = "";
        this.j = new JSONObject();
        this.k = new AtomicBoolean(false);
    }

    public static final void a(f0 r7, Activity r8, long r9, boolean r11, e0 r12) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        Intrinsics.checkNotNullParameter(r8, "$activity");
        l5 r0 = r7.b;
        if (r0 == null) goto L6;
        r0.c("AdQualityManager", "activity is visible");
    L6:
        Window r10 = r8.getWindow();
        Intrinsics.checkNotNullExpressionValue(r10, "activity.window");
        Intrinsics.checkNotNullParameter(r10, "window");
        r7.a(new eb(r10, r7.a), r9, r11, r12);
        r7.k.set(!r11);
    }

    public static final void a(f0 r7, View r8, long r9, boolean r11, e0 r12) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        Intrinsics.checkNotNullParameter(r8, "$adView");
        h0.a("AdQualityManager", "starting capture - draw");
        r7.getClass();
        Intrinsics.checkNotNullParameter(r8, "adView");
        r7.a(new sc(r8, r7.a), r9, r11, r12);
        r7.k.set(!r11);
    }

    public final void a() {
        l5 r0 = this.b;
        if (r0 == null) goto L6;
        r0.c("AdQualityManager", "session end - cleanup");
    L6:
        this.g = null;
        this.f.clear();
        this.c.set(false);
        this.d.set(false);
    }

    @RequiresApi
    public final void a(final Activity r10, final long r11, final boolean r13, final e0 r14) {
        a("isCapture started - " + this.k.get() + ", isReporting - " + r13);
        if (this.k.get() == false) goto L7;
        if (r13 == true) goto L7;
        a("Screenshot process already in progress... skipping...", null);
        return;
    L7:
        r10.getWindow().getDecorView().post(new ig(this, r10, r11, r13, r14));
    }

    public final void a(final View r9, final long r10, final boolean r12, final e0 r13) {
        a("isCapture started - " + this.k.get() + ", isReporting - " + r12);
        if (this.k.get() == false) goto L7;
        if (r12 == true) goto L7;
        a("Screenshot process already in progress... skipping...", null);
        return;
    L7:
        r9.post(new jg(this, r9, r10, r12, r13));
    }

    @WorkerThread
    public final void a(AdQualityResult r5, boolean r6) {
        if (r5.getBeaconUrl().length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L12;
        l5 r7 = this.b;
        if (r7 == null) goto L14;
        r7.c("AdQualityManager", "beacon is empty");
        return;
    L14:
        return;
    L12:
        mb r1 = new mb(r5);
        a r8 = new a(this, r6);
        Intrinsics.checkNotNullParameter(r1, "process");
        c0.a.a(0, new com.inmobi.media.c(r1, r8));
        return;
    L5:
        r0 = false;
        goto L6
    }

    public final void a(w1 r2, long r3, boolean r5, e0 r6) {
        if (r5 == true) goto L4;
        this.f.add(r2);
    L4:
        c r0 = new c(this, r2, r5, r6);
        Long r4 = Long.valueOf(r3);
        Intrinsics.checkNotNullParameter(r2, "process");
        c0 r7 = c0.a;
        if (r4 != null) goto L7;
        long r8 = 0;
    L8:
        r7.a(r8, new com.inmobi.media.c(r2, r0));
        return;
    L7:
        r8 = r4.longValue();
        goto L8
    }

    @VisibleForTesting
    public final void a(@Nullable Exception r3, @NotNull g0<?> r4) {
        Intrinsics.checkNotNullParameter(r4, "process");
        a(Intrinsics.o("error in running process - ", r4.getClass().getSimpleName()), r3);
        this.f.remove(r4);
        a(true);
    }

    public final void a(String r3) {
        l5 r0 = this.b;
        if (r0 == null) goto L7;
        r0.c("AdQualityManager", r3);
        return;
    }

    public final void a(String r3, Exception r4) {
        if (r4 == null) goto L7;
        l5 r1 = this.b;
        if (r1 == null) goto L7;
        r1.a("AdQualityManager", r3, r4);
        Unit r5 = Unit.a;
    L9:
        if (r5 != null) goto L15;
        l5 r6 = this.b;
        if (r6 == null) goto L16;
        r6.b("AdQualityManager", Intrinsics.o("Error with null exception : ", r3));
        return;
    L16:
        return;
    L15:
        return;
    L7:
        r5 = null;
        goto L9
    }

    public final void a(String r3, byte[] r4, boolean r5) {
        Context r0 = vc.d();
        if (r0 == null) goto L10;
        zc r1 = new zc(r4, Intrinsics.o(r0.getFilesDir().getAbsolutePath(), "/adQuality/screenshots"));
        if (r5 == true) goto L8;
        this.f.add(r1);
    L8:
        b r6 = new b(this, r5, r1, r3);
        Intrinsics.checkNotNullParameter(r1, "process");
        c0.a.a(0, new com.inmobi.media.c(r1, r6));
        return;
    }

    public final void a(boolean r11) {
        h0.a("AdQualityManager", "checking for trigger");
        AdQualityControl r1 = this.g;
        if (r1 == null) goto L42;
        String r5 = r1.getBeacon();
        if (r5 != null) goto L9;
        return;
    L9:
        if (this.f.isEmpty() == false) goto L24;
        if (this.d.get() == false) goto L24;
        if (this.e.get() == true) goto L24;
        this.e.set(true);
        l5 r12 = this.b;
        if (r12 == null) goto L18;
        r12.c("AdQualityManager", "session end - queuing result");
    L18:
        AdQualityResult r13 = this.h;
        if (r13 != null) goto L21;
        r13 = new AdQualityResult("null", null, r5, null, 8, null);
    L21:
        a(r13, true);
        return;
    L24:
        if (this.d.get() == false) goto L40;
        if (r11 == true) goto L40;
        if (this.e.get() == true) goto L40;
        this.e.set(true);
        l5 r14 = this.b;
        if (r14 == null) goto L32;
        r14.c("AdQualityManager", "session stop - queuing result");
    L32:
        c0 r15 = c0.a;
        ScheduledExecutorService r0 = c0.b;
        if (r0 == null) goto L35;
        r15.a(r0);
    L35:
        AdQualityResult r16 = this.h;
        if (r16 != null) goto L38;
        r16 = new AdQualityResult("null", null, r5, null, 8, null);
    L38:
        a(r16, true);
        return;
    L40:
        h0.a("AdQualityManager", "list size - " + this.f.size() + " session end triggered - " + this.d.get() + " queue triggered - " + this.e + " waiting");
        return;
    }

    public final boolean a(String r4, JSONObject r5, e0 r6) {
        if (r2.a(r5) == true) goto L5;
    L10:
        r6.a();
        return false;
    L5:
        if (r4.length() <= 0) goto L7;
        boolean r0 = true;
    L8:
        if (r0 == false) goto L10;
        this.i = r4;
        this.j = r5;
        return true;
    L7:
        r0 = false;
        goto L8
    }

    public final void b() {
        if (this.d.get() == false) goto L10;
        l5 r0 = this.b;
        if (r0 == null) goto L25;
        r0.c("AdQualityManager", "session end is already triggered");
        return;
    L25:
        return;
    L10:
        if (this.a.getEnabled() == true) goto L17;
        l5 r1 = this.b;
        if (r1 == null) goto L26;
        r1.c("AdQualityManager", "config kill switch - false. ad quality will skip");
        return;
    L26:
        return;
    L17:
        if (this.g != null) goto L23;
        l5 r2 = this.b;
        if (r2 == null) goto L27;
        r2.c("AdQualityManager", "setup not done. ignore trigger");
        return;
    L27:
        return;
    L23:
        this.d.set(true);
        a(false);
    }

    public final boolean c() {
        if (this.c.get() == false) goto L10;
        l5 r0 = this.b;
        if (r0 == null) goto L8;
        r0.c("AdQualityManager", "ad quality session is already in progress. skipping...");
    L8:
        return false;
    L10:
        if (this.a.getEnabled() == true) goto L17;
        l5 r1 = this.b;
        if (r1 == null) goto L15;
        r1.c("AdQualityManager", "config kill switch - false. ad quality will skip");
    L15:
        return false;
    L17:
        if (this.g != null) goto L23;
        l5 r2 = this.b;
        if (r2 == null) goto L22;
        r2.c("AdQualityManager", "setup not done. skipping");
    L22:
        return false;
    L23:
        return true;
    }
}
