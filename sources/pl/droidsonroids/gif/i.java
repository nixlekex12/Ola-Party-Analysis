package pl.droidsonroids.gif;

import android.content.res.AssetManager;
import android.content.res.Resources;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.RawRes;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* JADX INFO: loaded from: classes12.dex */
public abstract class i {

    static /* synthetic */ class a {
    }

    public static final class b extends i {
        private final AssetManager a;
        private final String b;

        public b(@NonNull AssetManager r2, @NonNull String r3) {
            super(null);
            this.a = r2;
            this.b = r3;
        }

        @Override // pl.droidsonroids.gif.i
        GifInfoHandle c() throws IOException {
            return new GifInfoHandle(this.a.openFd(this.b));
        }
    }

    public static final class c extends i {
        private final ByteBuffer a;

        public c(@NonNull ByteBuffer r2) {
            super(null);
            this.a = r2;
        }

        @Override // pl.droidsonroids.gif.i
        GifInfoHandle c() throws GifIOException {
            return new GifInfoHandle(this.a);
        }
    }

    public static class d extends i {
        private final Resources a;
        private final int b;

        public d(@NonNull Resources r2, @DrawableRes @RawRes int r3) {
            super(null);
            this.a = r2;
            this.b = r3;
        }

        @Override // pl.droidsonroids.gif.i
        GifInfoHandle c() throws IOException {
            return new GifInfoHandle(this.a.openRawResourceFd(this.b));
        }
    }

    private i() {
    }

    /* synthetic */ i(a r1) {
        this();
    }

    final pl.droidsonroids.gif.c a(pl.droidsonroids.gif.c r2, ScheduledThreadPoolExecutor r3, boolean r4, f r5) throws IOException {
        return new pl.droidsonroids.gif.c(b(r5), r2, r3, r4);
    }

    final GifInfoHandle b(@NonNull f r3) throws IOException {
        GifInfoHandle r0 = c();
        r0.C(r3.a, r3.b);
        return r0;
    }

    abstract GifInfoHandle c() throws IOException;
}
