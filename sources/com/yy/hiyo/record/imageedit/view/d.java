package com.yy.hiyo.record.imageedit.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.viewpager.widget.PagerAdapter;
import com.bumptech.glide.load.DataSource;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.o0;
import com.yy.appbase.unifyconfig.config.p0;
import com.yy.base.imageloader.k;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.w1;
import com.yy.hiyo.record.data.h;
import com.yy.hiyo.record.imageedit.presenter.ImageExportPresenter;
import com.yy.hiyo.videorecord.v;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class d extends PagerAdapter implements com.yy.appbase.common.e<Bitmap> {

    @NotNull
    public static final a x = null;
    private static int y;
    private static int z;

    @Nullable
    private List<com.yy.hiyo.record.imageedit.model.b> h;
    public Context i;
    public ImageExportPresenter j;
    public c k;
    private int l;
    private int m;
    private double n;
    private double o;

    @NotNull
    private Map<Integer, RecycleImageView> p;

    @NotNull
    private Map<Integer, Integer> q;
    private int r;
    private int s;

    @Nullable
    private HandlerThread t;

    @Nullable
    private Handler u;
    private int v;

    @NotNull
    private Handler.Callback w;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final int a() {
            return d.g();
        }

        public final int b() {
            return d.h();
        }

        public final void c() {
            UnifyConfig r0 = UnifyConfig.INSTANCE;
            BssCode r1 = BssCode.BBS_POST_CONFIG;
            com.yy.appbase.unifyconfig.config.a r2 = r0.getConfigData(r1);
            o0 r4 = null;
            if ((r2 instanceof o0) == false) goto L5;
            o0 r3 = (o0) r2;
        L6:
            if (r3 == null) goto L10;
            p0 r5 = r3.a();
            if (r5 == null) goto L10;
            float r6 = r5.b();
        L11:
            com.yy.appbase.unifyconfig.config.a r7 = r0.getConfigData(r1);
            if ((r7 instanceof o0) == false) goto L14;
            r4 = (o0) r7;
        L14:
            if (r4 == null) goto L18;
            p0 r8 = r4.a();
            if (r8 == null) goto L18;
            float r9 = r8.a();
        L19:
            e((int) (w0.i() * r6));
            d((int) (w0.i() * r9));
            m.l("ImageViewAdapter", "INITMAXWH== " + b() + "  " + a(), new Object[0]);
            return;
        L18:
            r9 = 1.5f;
        L10:
            r6 = 1.0f;
            goto L11
        L5:
            r3 = null;
            goto L6
        }

        public final void d(int r1) {
            d.j(r1);
        }

        public final void e(int r1) {
            d.k(r1);
        }
    }

    public static final class b {

        @NotNull
        private final String a;
        private final float b;
        private final int c;

        public b(@NotNull String r2, float r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "path");
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        public final float a() {
            return this.b;
        }

        @NotNull
        public final String b() {
            return this.a;
        }

        public final int c() {
            return this.c;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof b) == true) goto L8;
            return false;
        L8:
            b r6 = (b) r5;
            if (Intrinsics.c(this.a, r6.a) == true) goto L12;
            return false;
        L12:
            if (Float.compare(this.b, r6.b) == 0) goto L15;
            return false;
        L15:
            if (this.c == r6.c) goto L17;
            return false;
        L17:
            return true;
        }

        public int hashCode() {
            return (((this.a.hashCode() * 31) + Float.floatToIntBits(this.b)) * 31) + this.c;
        }

        @NotNull
        public String toString() {
            return "FilterData(path=" + this.a + ", intensity=" + this.b + ", position=" + this.c + ')';
        }
    }

    public interface c {
        void a(int r1, @NotNull com.yy.hiyo.record.imageedit.model.b r2);
    }

    /* JADX INFO: renamed from: com.yy.hiyo.record.imageedit.view.d$d, reason: collision with other inner class name */
    public static final class C2271d implements com.yy.base.imageloader.g.d {
        final /* synthetic */ int a;
        final /* synthetic */ d b;
        final /* synthetic */ String c;
        final /* synthetic */ boolean d;

        C2271d(int r1, d r2, String r3, boolean r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        public static /* synthetic */ void a(d r0, String r1, Bitmap r2, int r3, boolean r4) {
            b(r0, r1, r2, r3, r4);
        }

        private static final void b(d r5, String r6, Bitmap r7, int r8, boolean r9) {
            Intrinsics.checkNotNullParameter(r5, "this$0");
            File r10 = d.i(r5, r6);     // Catch: Exception -> L12
            if (r10.exists() == true) goto L6;
        L8:
            w1.C0(r7, r10.getAbsolutePath());     // Catch: Exception -> L12
            List<com.yy.hiyo.record.imageedit.model.b> r11 = r5.x();     // Catch: Exception -> L12
            Intrinsics.e(r11);     // Catch: Exception -> L12
            r11.get(r8).q(r10.getAbsolutePath());     // Catch: Exception -> L12
            m.l("ImageViewAdapter", "SAVE THE " + r8 + "  ", new Object[0]);     // Catch: Exception -> L12
            if (r9 == false) goto L17;
            r5.n(r8);     // Catch: Exception -> L12
            return;
        L17:
            return;
        L6:
            if (r10.length() <= 0) goto L8;
            return;
        L12:
            e = move-exception;
            e.printStackTrace();
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@Nullable final Bitmap r8) {
            if (r8 == null) goto L12;
            final int r4 = this.a;
            final d r1 = this.b;
            final String r2 = this.c;
            final boolean r5 = this.d;
            m.l("ImageViewAdapter", "size = " + r8.getWidth() + ' ' + r8.getHeight() + ' ' + r4 + ' ' + d.e(r1), new Object[0]);
            if (d.e(r1) == r4) goto L6;
        L10:
            u.q(new e(r1, r2, r8, r4, r5));
            return;
        L6:
            if (r8.isRecycled() == true) goto L10;
            RecycleImageView r0 = d.f(r1, r4);
            if (r0 == null) goto L10;
            r0.setImageBitmap(r8);
            r0.setTag(R.id.yy_bitmap_type, 100);
            goto L10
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

    static {
        x = new a(null);
        y = w0.i();
        z = (int) (w0.i() * 1.5f);
    }

    public d() {
        this.n = 1.25d;
        this.o = 1.25d;
        this.p = new LinkedHashMap();
        this.q = new LinkedHashMap();
        this.r = -1;
        this.v = -1;
        this.w = new com.yy.hiyo.record.imageedit.view.b(this);
    }

    private final File A(String r2) {
        return v.a.c(r2);
    }

    private static final void C(d r2, int r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (com.yy.base.utils.xml.a.e(500) == false) goto L5;
        return;
    L5:
        c r5 = r2.w();
        List<com.yy.hiyo.record.imageedit.model.b> r6 = r2.h;
        Intrinsics.e(r6);
        r5.a(r3, r6.get(r3));
    }

    private final void D(int r14, boolean r15) {
        RecycleImageView r0 = s(r14);
        m.l("ImageViewAdapter", "loadOriginLocalImage ==== " + r14 + ' ' + r15, new Object[0]);
        if (r0 == null) goto L33;
        List<com.yy.hiyo.record.imageedit.model.b> r1 = this.h;
        Intrinsics.e(r1);
        com.yy.hiyo.record.imageedit.model.b.C2270b r2 = r1.get(r14).b();
        String r3 = null;
        if (r2 == null) goto L7;
        String r4 = r2.b;
    L9:
        if (r4 == null) goto L15;
        List<com.yy.hiyo.record.imageedit.model.b> r16 = this.h;
        Intrinsics.e(r16);
        com.yy.hiyo.record.imageedit.model.b.C2270b r17 = r16.get(r14).b();
        if (r17 == null) goto L13;
        r3 = r17.b;
    L13:
        com.yy.base.imageloader.g.Q(r0, r3);
        r0.setTag(R.id.yy_bitmap_type, 100);
        return;
    L15:
        List<com.yy.hiyo.record.imageedit.model.b> r5 = this.h;
        Intrinsics.e(r5);
        if (r5.get(r14).i() == null) goto L19;
        List<com.yy.hiyo.record.imageedit.model.b> r18 = this.h;
        Intrinsics.e(r18);
        com.yy.base.imageloader.g.Q(r0, r18.get(r14).i());
        r0.setTag(R.id.yy_bitmap_type, 100);
        return;
    L19:
        List<com.yy.hiyo.record.imageedit.model.b> r6 = this.h;
        Intrinsics.e(r6);
        com.yy.base.image.compress.a r7 = r6.get(r14).f();
        if (r7 == null) goto L22;
        r3 = r7.b;
    L22:
        String r8 = r3;
        if (r.e(r8) == false) goto L25;
        return;
    L25:
        File r9 = A(r8);
        if (r9.isFile() == true) goto L28;
    L31:
        m.l("ImageViewAdapter", "loadOriginLocalImage ==== begin to loadbitmap", new Object[0]);
        com.yy.base.imageloader.g.J(v(), r8, new C2271d(r14, this, r8, r15), y, z, false);
        return;
    L28:
        if (r9.exists() == false) goto L31;
        com.yy.base.imageloader.g.Q(r0, r9.getAbsolutePath());
        r0.setTag(R.id.yy_bitmap_type, 100);
        List<com.yy.hiyo.record.imageedit.model.b> r19 = this.h;
        Intrinsics.e(r19);
        r19.get(r14).q(r9.getAbsolutePath());
        return;
    L7:
        r4 = null;
        goto L9
    }

    static /* synthetic */ void E(d r0, int r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        r0.D(r1, r2);
    }

    private static final boolean F(d r4, Message r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "it");
        m.l("ImageViewAdapter", "what===== " + r5.what, new Object[0]);
        if (r5.what != 4096) goto L5;
        r4.m((b) r5.obj);
    L5:
        return false;
    }

    private static final void H(d r3, Bitmap r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        RecycleImageView r0 = r3.p.get(Integer.valueOf(r3.s));
        if (r0 == null) goto L10;
        Bitmap r5 = r3.u(r3.s);
        r0.setImageBitmap(r4);
        r0.setTag(R.id.yy_bitmap_type, Integer.valueOf(CrashConfig.DEFAULT_MAX_NO_OF_LINES));
        if (r5 != null) goto L7;
        return;
    L7:
        if (Intrinsics.c(r4, r5) == true) goto L12;
        r5.isRecycled();
        return;
    L12:
        return;
    }

    public static /* synthetic */ boolean b(d r0, Message r1) {
        return F(r0, r1);
    }

    public static /* synthetic */ void c(d r0, int r1, View r2) {
        C(r0, r1, r2);
    }

    public static /* synthetic */ void d(d r0, Bitmap r1) {
        H(r0, r1);
    }

    public static final /* synthetic */ int e(d r0) {
        return r0.s;
    }

    public static final /* synthetic */ RecycleImageView f(d r0, int r1) {
        return r0.s(r1);
    }

    public static final /* synthetic */ int g() {
        return z;
    }

    public static final /* synthetic */ int h() {
        return y;
    }

    public static final /* synthetic */ File i(d r0, String r1) {
        return r0.A(r1);
    }

    public static final /* synthetic */ void j(int r0) {
        z = r0;
    }

    public static final /* synthetic */ void k(int r0) {
        y = r0;
    }

    private final boolean o(int r3) {
        List<com.yy.hiyo.record.imageedit.model.b> r0 = this.h;
        Intrinsics.e(r0);
        com.yy.hiyo.record.imageedit.model.b.C2270b r1 = r0.get(r3).b();
        if (r1 == null) goto L5;
        String r2 = r1.b;
    L7:
        if (r2 == null) goto L9;
        return true;
    L9:
        List<com.yy.hiyo.record.imageedit.model.b> r4 = this.h;
        Intrinsics.e(r4);
        if (r4.get(r3).i() == null) goto L12;
        return true;
    L12:
        return false;
    L5:
        r2 = null;
        goto L7
    }

    private final String r(int r4) {
        StringBuilder r0 = new StringBuilder();
        r0.append("SET getCurrentImageUrl ");
        r0.append(r4);
        r0.append(' ');
        List<com.yy.hiyo.record.imageedit.model.b> r1 = this.h;
        Intrinsics.e(r1);
        r0.append(r1.get(r4).i());
        m.l("ImageViewAdapter", r0.toString(), new Object[0]);
        List<com.yy.hiyo.record.imageedit.model.b> r2 = this.h;
        Intrinsics.e(r2);
        com.yy.hiyo.record.imageedit.model.b.C2270b r3 = r2.get(r4).b();
        String r5 = null;
        if (r3 == null) goto L5;
        String r6 = r3.b;
    L6:
        if (r6 == null) goto L11;
        List<com.yy.hiyo.record.imageedit.model.b> r7 = this.h;
        Intrinsics.e(r7);
        com.yy.hiyo.record.imageedit.model.b.C2270b r8 = r7.get(r4).b();
        if (r8 != null) goto L10;
        return null;
    L10:
        return r8.b;
    L11:
        List<com.yy.hiyo.record.imageedit.model.b> r9 = this.h;
        Intrinsics.e(r9);
        if (r9.get(r4).i() == null) goto L15;
        List<com.yy.hiyo.record.imageedit.model.b> r10 = this.h;
        Intrinsics.e(r10);
        return r10.get(r4).i();
    L15:
        List<com.yy.hiyo.record.imageedit.model.b> r11 = this.h;
        Intrinsics.e(r11);
        com.yy.base.image.compress.a r12 = r11.get(r4).f();
        if (r12 == null) goto L18;
        r5 = r12.b;
    L18:
        File r13 = A(r5);
        if (r13.isFile() == true) goto L21;
    L24:
        return r5;
    L21:
        if (r13.exists() == false) goto L24;
        List<com.yy.hiyo.record.imageedit.model.b> r14 = this.h;
        Intrinsics.e(r14);
        r14.get(r4).q(r13.getAbsolutePath());
        return r13.getAbsolutePath();
    L5:
        r6 = null;
        goto L6
    }

    private final RecycleImageView s(int r2) {
        return this.p.get(Integer.valueOf(r2));
    }

    private final Bitmap u(int r3) {
        RecycleImageView r4 = this.p.get(Integer.valueOf(r3));
        if (r4 == null) goto L5;
        Drawable r5 = r4.getDrawable();
    L7:
        if ((r5 instanceof BitmapDrawable) == true) goto L9;
        return null;
    L9:
        return ((BitmapDrawable) r5).getBitmap();
    L5:
        r5 = null;
        goto L7
    }

    public final void B(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        com.yy.base.taskexecutor.hook.b r5 = new com.yy.base.taskexecutor.hook.b("filterThread", "\u200bcom.yy.hiyo.record.imageedit.view.ImageViewAdapter", "com.yy.hiyo.record.imageedit.view.ImageViewAdapter#initFilterEnv");
        this.t = r5;
        com.yy.base.taskexecutor.hook.f.h(r5, "\u200bcom.yy.hiyo.record.imageedit.view.ImageViewAdapter").start();
        HandlerThread r0 = this.t;
        Intrinsics.e(r0);
        this.u = new Handler(r0.getLooper(), this.w);
        x.c();
    }

    public void G(@Nullable final Bitmap r4) {
        if (r4 == null) goto L5;
        m.l("ImageViewAdapter", "onResult= " + r4.getWidth() + ", " + r4.getHeight() + ' ' + this.s + ' ', new Object[0]);
        u.W(new com.yy.hiyo.record.imageedit.view.a(this, r4));
        return;
    }

    public final void I(int r4) {
        RecycleImageView r0 = s(r4);
        if (r0 == null) goto L6;
        r0.yb();
        E(this, r4, false, 2, null);
        return;
    }

    public final void J(@NotNull h r5, float r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "filterDat");
        if (s(r7) != null) goto L5;
        return;
    L5:
        if ((r5 instanceof com.yy.hiyo.record.data.b) == false) goto L8;
        m.l("ImageViewAdapter", "resumeFilterEffect===== removefiler", new Object[0]);
        I(r7);
        return;
    L8:
        if ((r5 instanceof com.yy.hiyo.record.data.f) == true) goto L10;
        return;
    L10:
        if (this.q.containsKey(Integer.valueOf(r7)) == false) goto L15;
        Integer r0 = this.q.get(Integer.valueOf(r7));
        Intrinsics.e(r0);
        if (r0.intValue() < 0) goto L15;
        m.l("ImageViewAdapter", "filterEffect is exist and not need resume", new Object[0]);
        return;
    L15:
        if (o(r7) == false) goto L17;
        l(((com.yy.hiyo.record.data.f) r5).c(), r6, r7);
        m.l("ImageViewAdapter", "resume filterEffect", new Object[0]);
        return;
    L17:
        D(r7, true);
        m.l("ImageViewAdapter", "first load source img and add filter", new Object[0]);
    }

    public final void K(@NotNull List<com.yy.hiyo.record.imageedit.model.b> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.h = r2;
    }

    public final void L(int r1) {
        this.r = r1;
    }

    public final void M(@NotNull ImageExportPresenter r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.j = r2;
    }

    public final void N(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }

    public final void O(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.k = r2;
    }

    public final void P(double r1) {
        this.n = r1;
    }

    public final void Q(int r1) {
        this.m = r1;
    }

    public final void R(int r1) {
        this.l = r1;
    }

    public final void S(double r1) {
        this.o = r1;
    }

    public final void T(@NotNull String r4, float r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "path");
        Handler r0 = this.u;
        if (r0 == null) goto L5;
        r0.removeMessages(4096);
    L5:
        Handler r1 = this.u;
        if (r1 == null) goto L9;
        Message r2 = new Message();
        r2.what = 4096;
        r2.obj = new b(r4, r5, r6);
        r1.sendMessageDelayed(r2, 100);
        return;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NotNull ViewGroup r2, int r3, @NotNull Object r4) {
        Intrinsics.checkNotNullParameter(r2, "container");
        Intrinsics.checkNotNullParameter(r4, "object");
        r2.removeView((View) r4);
        this.p.remove(Integer.valueOf(r3));
        this.q.remove(Integer.valueOf(r3));
        m.l("ImageViewAdapter", "destroyItem==  " + r3, new Object[0]);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        List<com.yy.hiyo.record.imageedit.model.b> r0 = this.h;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(@NotNull Object r4) {
        Intrinsics.checkNotNullParameter(r4, "itemView");
        m.l("ImageViewAdapter", "getItemPosition=== " + r4, new Object[0]);
        if ((r4 instanceof View) == false) goto L11;
        if (this.r < 0) goto L11;
        if (Intrinsics.c(((View) r4).getTag(), Integer.valueOf(this.r)) == false) goto L11;
        return -2;
    L11:
        return super.getItemPosition(r4);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup r11, final int r12) {
        Intrinsics.checkNotNullParameter(r11, "container");
        m.l("ImageViewAdapter", "instantiateItem==  " + r12, new Object[0]);
        View r0 = LayoutInflater.from(v()).inflate(R.layout.item_record_editimg, null);
        r11.addView(r0);
        r0.setTag(Integer.valueOf(r12));
        int r13 = this.r;
        if (r13 < 0) goto L6;
        if (r13 != r12) goto L6;
        this.r = -1;
    L6:
        List<com.yy.hiyo.record.imageedit.model.b> r14 = this.h;
        Intrinsics.e(r14);
        com.yy.base.image.compress.a r15 = r14.get(r12).b();
        if (r15 != null) goto L10;
        List<com.yy.hiyo.record.imageedit.model.b> r16 = this.h;
        Intrinsics.e(r16);
        r15 = r16.get(r12).f();
    L10:
        if (r15 == null) goto L12;
        int r2 = r15.c;
    L13:
        if (r15 == null) goto L15;
        int r17 = r15.d;
    L16:
        RecycleImageView r5 = (RecycleImageView) r0.findViewById(R.id.img);
        ((YYTextView) r0.findViewById(R.id.icon_corpimg)).setOnClickListener(new com.yy.hiyo.record.imageedit.view.c(this, r12));
        if (r2 <= 0) goto L38;
        if (r17 <= 0) goto L38;
        if (r17 <= r2) goto L26;
        double r6 = l.e(((double) r17) / ((double) r2), this.n);
        if (r2 != 0) goto L24;
    L39:
        r5.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.p.put(Integer.valueOf(r12), r5);
        if (this.s != r12) goto L46;
        E(this, r12, false, 2, null);
        List<com.yy.hiyo.record.imageedit.model.b> r18 = this.h;
        Intrinsics.e(r18);
        h r19 = r18.get(r12).e();
        if (r19 == null) goto L46;
        if ((r19 instanceof com.yy.hiyo.record.data.f) == false) goto L46;
        List<com.yy.hiyo.record.imageedit.model.b> r1 = this.h;
        Intrinsics.e(r1);
        J(r19, r1.get(r12).h() / 100.0f, r12);
    L46:
        Intrinsics.checkNotNullExpressionValue(r0, "rootView");
        return r0;
    L24:
        if (this.o >= r6) goto L39;
        ViewGroup.LayoutParams r110 = r5.getLayoutParams();
        r110.width = kotlin.math.a.a(((double) this.m) * (1.0d / r6));
    L37:
        r5.setLayoutParams(r110);
        goto L39
    L26:
        if (r17 >= r2) goto L36;
        ViewGroup.LayoutParams r3 = r5.getLayoutParams();
        float r4 = r2 / r17;
        float r111 = 2.0f;
        if (r4 < 2.0f) goto L31;
    L29:
        int r112 = kotlin.math.a.b(this.l / r111);
    L30:
        r3.height = r112;
        r5.setLayoutParams(r3);
        goto L39
    L31:
        r111 = 1.7777778f;
        if (r4 >= 1.7777778f) goto L29;
        r112 = kotlin.math.a.b(this.l * 0.75f);
        goto L30
    L36:
        r110 = r5.getLayoutParams();
        int r7 = Math.min(this.l, this.m);
        r110.width = r7;
        r110.height = r7;
    L38:
        m.w("ImageViewAdapter", " IMAGE INFO WH INFO IS NULL//", new Object[0]);
        goto L39
    L15:
        r17 = 0;
        goto L16
    L12:
        r2 = 0;
        goto L13
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        Intrinsics.checkNotNullParameter(r3, "test");
        return Intrinsics.c(r2, r3);
    }

    public final void l(@NotNull String r4, float r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "path");
        if (r6 == this.s) goto L6;
        m.l("ImageViewAdapter", "addFilter currentSelect is not pick ", new Object[0]);
        return;
    L6:
        Handler r0 = this.u;
        if (r0 == null) goto L9;
        r0.removeMessages(4096);
    L9:
        Handler r1 = this.u;
        if (r1 == null) goto L13;
        Message r2 = new Message();
        r2.what = 4096;
        r2.obj = new b(r4, r5, r6);
        r1.sendMessageDelayed(r2, 200);
        return;
    }

    public final void m(@Nullable b r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        String r0 = r6.b();
        float r1 = r6.a();
        int r7 = r6.c();
        RecycleImageView r2 = s(r7);
        g r3 = g.d.a();
        if (r3 == null) goto L7;
        r3.h(v(), this);
    L7:
        if (r3 == null) goto L11;
        com.ycloud.api.common.a r4 = r3.g();
        if (r4 == null) goto L11;
        com.ycloud.gpuimagefilter.filter.m r5 = r4.a();
    L12:
        if (r2 == null) goto L26;
        if (r5 == null) goto L27;
        int r8 = this.v;
        if (r8 < 0) goto L17;
        r5.c(r8);
    L17:
        int r9 = t().cf(r0, r1, r5);
        if (r9 < 0) goto L28;
        this.v = r9;
        this.q.put(Integer.valueOf(r7), Integer.valueOf(r9));
        m.l("ImageViewAdapter", "newFilter posion=" + r7 + ", filter=" + r9, new Object[0]);
        com.ycloud.api.common.a r10 = r3.g();
        if (r10 == null) goto L22;
        r10.c(r(r7));
    L22:
        com.ycloud.api.common.a r11 = r3.g();
        if (r11 == null) goto L29;
        r11.e();
        return;
    L29:
        return;
    L28:
        return;
    L27:
        return;
    L26:
        return;
    L11:
        r5 = null;
        goto L12
    }

    public final void n(int r4) {
        if (r4 == this.s) goto L7;
        m.l("ImageViewAdapter", "IS NOT SHOW", new Object[0]);
        return;
    L7:
        if (getCount() <= r4) goto L25;
        List<com.yy.hiyo.record.imageedit.model.b> r0 = this.h;
        if (r0 == null) goto L13;
        com.yy.hiyo.record.imageedit.model.b r1 = r0.get(r4);
        if (r1 == null) goto L13;
        h r2 = r1.e();
    L14:
        if (r2 != null) goto L16;
        return;
    L16:
        if ((r2 instanceof com.yy.hiyo.record.data.f) == false) goto L27;
        String r3 = ((com.yy.hiyo.record.data.f) r2).c();
        List<com.yy.hiyo.record.imageedit.model.b> r5 = this.h;
        if (r5 == null) goto L22;
        com.yy.hiyo.record.imageedit.model.b r6 = r5.get(r4);
        if (r6 == null) goto L22;
        int r7 = r6.h();
    L23:
        l(r3, r7 / 100.0f, r4);
        return;
    L22:
        r7 = 100;
        goto L23
    L27:
        return;
    L13:
        r2 = null;
        goto L14
    }

    @Override // com.yy.appbase.common.e
    public /* bridge */ /* synthetic */ void onResult(Bitmap r1) {
        G(r1);
    }

    public final void p() {
        HandlerThread r0 = this.t;
        if (r0 == null) goto L5;
        r0.quitSafely();
    L5:
        this.t = null;
    }

    public final void q(int r1) {
        this.s = r1;
    }

    @NotNull
    public final ImageExportPresenter t() {
        ImageExportPresenter r0 = this.j;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("imagePresenter");
        return null;
    }

    @NotNull
    public final Context v() {
        Context r0 = this.i;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("mContext");
        return null;
    }

    @NotNull
    public final c w() {
        c r0 = this.k;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("mOnItemSelectListen");
        return null;
    }

    @Nullable
    public final List<com.yy.hiyo.record.imageedit.model.b> x() {
        return this.h;
    }

    public final int y() {
        return this.m;
    }

    public final int z() {
        return this.l;
    }
}
