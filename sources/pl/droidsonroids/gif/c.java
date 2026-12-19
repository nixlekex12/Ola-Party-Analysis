package pl.droidsonroids.gif;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.SystemClock;
import android.widget.MediaController;
import androidx.annotation.DrawableRes;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import java.io.IOException;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes12.dex */
public class c extends Drawable implements Animatable, MediaController.MediaPlayerControl {
    final ScheduledThreadPoolExecutor a;
    volatile boolean b;
    long c;
    private final Rect d;
    protected final Paint f;
    final Bitmap g;
    final GifInfoHandle h;
    final ConcurrentLinkedQueue<pl.droidsonroids.gif.a> i;
    private ColorStateList j;
    private PorterDuffColorFilter k;
    private PorterDuff.Mode l;
    final boolean m;
    final j n;
    private final m o;
    private final Rect p;
    ScheduledFuture<?> q;
    private int r;
    private int s;
    private pl.droidsonroids.gif.transforms.a t;

    class a extends n {
        final /* synthetic */ c b;

        a(c r1, c r2) {
            this.b = r1;
            super(r2);
        }

        @Override // pl.droidsonroids.gif.n
        public void a() {
            if (this.b.h.v() == false) goto L6;
            this.b.start();
            return;
        }
    }

    class b extends n {
        final /* synthetic */ int b;
        final /* synthetic */ c c;

        b(c r1, c r2, int r3) {
            this.c = r1;
            this.b = r3;
            super(r2);
        }

        @Override // pl.droidsonroids.gif.n
        public void a() {
            c r0 = this.c;
            r0.h.A(this.b, r0.g);
            this.a.n.sendEmptyMessageAtTime(-1, 0);
        }
    }

    public c(@Nullable ContentResolver r2, @NonNull Uri r3) throws IOException {
        this(GifInfoHandle.r(r2, r3), null, null, true);
    }

    public c(@NonNull AssetFileDescriptor r3) throws IOException {
        this(new GifInfoHandle(r3), null, null, true);
    }

    public c(@NonNull Resources r2, @DrawableRes @RawRes int r3) throws Resources.NotFoundException, IOException {
        this(r2.openRawResourceFd(r3));
        float r4 = h.b(r2, r3);
        this.s = (int) (this.h.g() * r4);
        this.r = (int) (this.h.n() * r4);
    }

    c(GifInfoHandle r6, c r7, ScheduledThreadPoolExecutor r8, boolean r9) {
        this.b = true;
        this.c = Long.MIN_VALUE;
        this.d = new Rect();
        this.f = new Paint(6);
        this.i = new ConcurrentLinkedQueue();
        m r1 = new m(this);
        this.o = r1;
        this.m = r9;
        if (r8 != null) goto L6;
        r8 = g.a();
    L6:
        this.a = r8;
        this.h = r6;
        Bitmap r10 = null;
        if (r7 == null) goto L22;
        GifInfoHandle r2 = r7.h;
        monitor-enter(r2);
    L19:
        th = move-exception;
        throw th;
    L11:
        if (r7.h.p() == false) goto L13;
    L17:
        monitor-exit(r2);     // Catch: Throwable -> L19
        goto L22
    L13:
        if (r7.h.g() < r6.g()) goto L17;
        if (r7.h.n() < r6.n()) goto L17;
        r7.n();     // Catch: Throwable -> L19
        Bitmap r11 = r7.g;     // Catch: Throwable -> L19
        r11.eraseColor(0);     // Catch: Throwable -> L19
        r10 = r11;
    L22:
        if (r10 != null) goto L24;
        this.g = Bitmap.createBitmap(r6.n(), r6.g(), Bitmap.Config.ARGB_8888);
    L25:
        this.g.setHasAlpha(!r6.o());
        this.p = new Rect(0, 0, r6.n(), r6.g());
        this.n = new j(this);
        r1.a();
        this.r = r6.n();
        this.s = r6.g();
        return;
    L24:
        this.g = r10;
        goto L25
    }

    private void a() {
        ScheduledFuture<?> r0 = this.q;
        if (r0 == null) goto L5;
        r0.cancel(false);
    L5:
        this.n.removeMessages(-1);
    }

    private void k() {
        if (this.m == true) goto L5;
        return;
    L5:
        if (this.b == false) goto L11;
        long r0 = this.c;
        if (r0 == Long.MIN_VALUE) goto L12;
        long r1 = Math.max(0, r0 - SystemClock.uptimeMillis());
        this.c = Long.MIN_VALUE;
        this.a.remove(this.o);
        this.q = this.a.schedule(this.o, r1, TimeUnit.MILLISECONDS);
        return;
    L12:
        return;
    }

    private void n() {
        this.b = false;
        this.n.removeMessages(-1);
        this.h.t();
    }

    private PorterDuffColorFilter p(ColorStateList r3, PorterDuff.Mode r4) {
        if (r3 == null) goto L7;
        if (r4 != null) goto L6;
        return null;
    L6:
        return new PorterDuffColorFilter(r3.getColorForState(getState(), 0), r4);
    L7:
        return null;
    }

    public long b() {
        return this.h.b() + ((long) this.g.getAllocationByteCount());
    }

    public Bitmap c() {
        Bitmap r0 = this.g;
        Bitmap r1 = r0.copy(r0.getConfig(), this.g.isMutable());
        r1.setHasAlpha(this.g.hasAlpha());
        return r1;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canPause() {
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekBackward() {
        if (g() > 1) goto L7;
        return false;
    L7:
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekForward() {
        if (g() > 1) goto L7;
        return false;
    L7:
        return true;
    }

    public int d() {
        return this.h.c();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas r6) {
        if (this.k != null) goto L5;
    L7:
        boolean r0 = false;
    L8:
        pl.droidsonroids.gif.transforms.a r1 = this.t;
        if (r1 != null) goto L11;
        r6.drawBitmap(this.g, this.p, this.d, this.f);
    L12:
        if (r0 == false) goto L15;
        this.f.setColorFilter(null);
        return;
    L15:
        return;
    L11:
        r1.a(r6, this.f, this.g);
        goto L12
    L5:
        if (this.f.getColorFilter() != null) goto L7;
        this.f.setColorFilter(this.k);
        r0 = true;
        goto L8
    }

    public int e() {
        int r0 = this.h.d();
        if (r0 != 0) goto L5;
        return r0;
    L5:
        if (r0 >= this.h.h()) goto L8;
        return r0;
    L8:
        return r0 - 1;
    }

    public int f() {
        return this.h.h();
    }

    public int g() {
        return this.h.l();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f.getAlpha();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getAudioSessionId() {
        return 0;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getBufferPercentage() {
        return 100;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f.getColorFilter();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getCurrentPosition() {
        return this.h.e();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getDuration() {
        return this.h.f();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.s;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.r;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        if (this.h.o() == true) goto L5;
        return -2;
    L5:
        if (this.f.getAlpha() < 255) goto L11;
        return -1;
    L11:
        return -2;
    }

    public boolean h() {
        return this.h.p();
    }

    public void i() {
        n();
        this.g.recycle();
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        super.invalidateSelf();
        k();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean isPlaying() {
        return this.b;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.b;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful() == true) goto L10;
        ColorStateList r0 = this.j;
        if (r0 != null) goto L7;
    L9:
        return false;
    L7:
        if (r0.isStateful() == false) goto L9;
    L10:
        return true;
    }

    public void j() {
        this.a.execute(new a(this, this));
    }

    public Bitmap l(@IntRange int r5) {
        if (r5 < 0) goto L13;
        GifInfoHandle r0 = this.h;
        monitor-enter(r0);
        this.h.z(r5, this.g);     // Catch: Throwable -> L9
        Bitmap r6 = c();     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        this.n.sendEmptyMessageAtTime(-1, 0);
        return r6;
    L9:
        th = move-exception;
        throw th;
    L13:
        throw new IndexOutOfBoundsException("Frame index is not positive");
    }

    public void m(@IntRange int r2) {
        this.h.B(r2);
    }

    void o(long r5) {
        if (this.m == false) goto L5;
        this.c = 0;
        this.n.sendEmptyMessageAtTime(-1, 0);
        return;
    L5:
        a();
        this.q = this.a.schedule(this.o, Math.max(r5, 0), TimeUnit.MILLISECONDS);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect r2) {
        this.d.set(r2);
        pl.droidsonroids.gif.transforms.a r0 = this.t;
        if (r0 == null) goto L6;
        r0.b(r2);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] r2) {
        ColorStateList r3 = this.j;
        if (r3 == null) goto L8;
        PorterDuff.Mode r0 = this.l;
        if (r0 == null) goto L10;
        this.k = p(r3, r0);
        return true;
    L10:
        return false;
    L8:
        return false;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void pause() {
        stop();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void seekTo(@IntRange int r3) {
        if (r3 < 0) goto L6;
        this.a.execute(new b(this, this, r3));
        return;
    L6:
        throw new IllegalArgumentException("Position is not positive");
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@IntRange int r2) {
        this.f.setAlpha(r2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter r2) {
        this.f.setColorFilter(r2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean r2) {
        this.f.setDither(r2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean r2) {
        this.f.setFilterBitmap(r2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList r2) {
        this.j = r2;
        this.k = p(r2, this.l);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(@Nullable PorterDuff.Mode r2) {
        this.l = r2;
        this.k = p(this.j, r2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean r3, boolean r4) {
        boolean r0 = super.setVisible(r3, r4);
        if (this.m == true) goto L11;
        if (r3 == false) goto L9;
        if (r4 == false) goto L7;
        j();
    L7:
        if (r0 == false) goto L11;
        start();
        goto L11
    L9:
        if (r0 == false) goto L11;
        stop();
    L11:
        return r0;
    }

    @Override // android.graphics.drawable.Animatable, android.widget.MediaController.MediaPlayerControl
    public void start() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.b == false) goto L7;
        monitor-exit(this);     // Catch: Throwable -> L11
        return;
    L7:
        this.b = true;     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        o(this.h.w());
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.b == true) goto L7;
        monitor-exit(this);     // Catch: Throwable -> L11
        return;
    L7:
        this.b = false;     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        a();
        this.h.y();
    }

    @NonNull
    public String toString() {
        return String.format(Locale.ENGLISH, "GIF: size: %dx%d, frames: %d, error: %d", new Object[]{Integer.valueOf(this.h.n()), Integer.valueOf(this.h.g()), Integer.valueOf(this.h.l()), Integer.valueOf(this.h.j())});
    }
}
