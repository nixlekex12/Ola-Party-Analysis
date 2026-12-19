package tv.athena.live.vsprotocol;

import android.view.ViewGroup;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public interface a {

    /* JADX INFO: renamed from: tv.athena.live.vsprotocol.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C2880a {
        private final int a;
        private final boolean b;
        private final boolean c;

        public C2880a(int r1, boolean r2, boolean r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public final int a() {
            return this.a;
        }

        public final boolean b() {
            return this.c;
        }

        public final boolean c() {
            return this.b;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L5;
        L23:
            return true;
        L5:
            if ((r5 instanceof C2880a) == false) goto L22;
            C2880a r6 = (C2880a) r5;
            if (this.a != r6.a) goto L9;
            boolean r1 = true;
        L10:
            if (r1 == false) goto L22;
            if (this.b != r6.b) goto L14;
            boolean r2 = true;
        L15:
            if (r2 == false) goto L22;
            if (this.c != r6.c) goto L19;
            boolean r7 = true;
        L20:
            if (r7 == false) goto L22;
        L19:
            r7 = false;
            goto L20
        L14:
            r2 = false;
            goto L15
        L9:
            r1 = false;
        L22:
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v2, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r2v0 */
        /* JADX WARN: Type inference failed for: r2v1, types: [int] */
        /* JADX WARN: Type inference failed for: r2v2 */
        public int hashCode() {
            int r0 = this.a * 31;
            boolean r1 = this.b;
            ?? r2 = 1;
            ?? r3 = r1;
            if (r1 == false) goto L5;
            r3 = 1;
        L5:
            int r4 = (r0 + r3) * 31;
            boolean r5 = this.c;
            if (r5 == true) goto L10;
            r2 = r5;
        L10:
            return r4 + r2;
        }

        @NotNull
        public String toString() {
            return "PreviewOptions(cameraMode=" + this.a + ", surfaceOnTop=" + this.b + ", surfaceMediaOverlay=" + this.c + ")";
        }
    }

    @Metadata
    public interface b {
        void a(int r1, @NotNull String r2);
    }

    void a(int r1);

    void b();

    void c(int r1, int r2);

    void d();

    @Deprecated
    @Nullable
    tv.athena.live.vsprotocol.b e(@Nullable ViewGroup r1, int r2, @Nullable d r3);

    void f(int r1);

    @Nullable
    tv.athena.live.vsprotocol.b g(@Nullable ViewGroup r1, @NotNull C2880a r2, @Nullable d r3);

    void h(@NotNull String r1, int r2, int r3, int r4, @NotNull b r5);

    void i(@Nullable c r1);

    void onDispose();

    int setLocalVideoMirrorMode(int r1);

    void stopPreview();
}
