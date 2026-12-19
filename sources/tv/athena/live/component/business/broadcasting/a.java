package tv.athena.live.component.business.broadcasting;

import android.os.Environment;
import com.thunder.livesdk.ThunderVideoFrameConsumer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class a implements tv.athena.live.vsprotocol.c {
    public static final C2853a l = null;
    private ThunderVideoFrameConsumer a;
    private BroadcastComponentApiImpl.b b;
    private long c;
    private long d;
    private long e;
    private long f;
    private int g;
    private int h;
    private long i;
    private long j;
    private final String k;

    /* JADX INFO: renamed from: tv.athena.live.component.business.broadcasting.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C2853a {
        private C2853a() {
        }

        public /* synthetic */ C2853a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        l = new C2853a(null);
    }

    public a(@Nullable ThunderVideoFrameConsumer r1, @Nullable BroadcastComponentApiImpl.b r2, int r3) {
        this.a = r1;
        this.b = r2;
        this.c = System.currentTimeMillis();
        this.h = r3;
        this.k = Environment.getExternalStorageDirectory().toString() + "/previewdata/";
    }

    public final void a(int r3) {
        this.h = r3;
        this.g = 0;
        this.e = 0;
    }

    @Override // tv.athena.live.vsprotocol.c
    public void consumeByteArrayFrame(@Nullable byte[] r28, int r29, int r30, int r31, int r32, long r33) {
        BroadcastComponentApiImpl.b r1 = this.b;
        if (r1 != null) goto L5;
    L10:
        long r16 = 0;
    L11:
        ThunderVideoFrameConsumer r2 = this.a;
        if (r2 == null) goto L14;
        r2.consumeByteArrayFrame(r28, r29, r30, r31, r32, r33);
    L14:
        BroadcastComponentApiImpl.b r3 = this.b;
        if (r3 == null) goto L28;
        if (r3.isOpen() != true) goto L28;
        long r23 = System.currentTimeMillis() - r16;
        long r4 = (System.nanoTime() / 1000000) - r33;
        this.d = r4;
        if (r4 <= this.i) goto L21;
        this.i = r4;
        tv.athena.live.utils.a.f("ATHCustomVideoFrameConsumer", "consumeByteArrayFrame mMaxFrameTime=" + this.i);
    L21:
        this.e += this.d;
        this.g++;
        if ((System.currentTimeMillis() - this.j) <= 1000) goto L28;
        this.j = System.currentTimeMillis();
        BroadcastComponentApiImpl.b r5 = this.b;
        if (r5 == null) goto L26;
        double r6 = this.e * 1.0d;
        int r7 = this.g;
        r5.a(r6 / ((double) r7), this.f / ((long) r7), r23, this.i);
    L26:
        this.g = 0;
        this.f = 0;
        this.e = 0;
        this.i = 0;
    L28:
        if ((System.currentTimeMillis() - this.c) <= 3000) goto L31;
        this.c = System.currentTimeMillis();
        tv.athena.live.utils.a.f("ATHCustomVideoFrameConsumer", "consumeByteArrayFrame data = " + r28 + ",format = " + r29 + ",width = " + r30 + ",height = " + r31 + ",rotation = " + r32 + ",timestamp = " + r33);
        return;
    L31:
        return;
    L5:
        if (r1.isOpen() != true) goto L10;
        if (this.j != 0) goto L9;
        this.j = System.currentTimeMillis();
    L9:
        long r8 = (System.nanoTime() / 1000000) - r33;
        this.d = r8;
        this.f += r8;
        r16 = System.currentTimeMillis();
        goto L11
    }

    @Override // tv.athena.live.vsprotocol.c
    public void consumeTextureFrame(int r28, int r29, int r30, int r31, int r32, long r33, @Nullable float[] r35) {
        BroadcastComponentApiImpl.b r1 = this.b;
        if (r1 != null) goto L5;
    L13:
        long r16 = 0;
    L14:
        ThunderVideoFrameConsumer r2 = this.a;
        if (r2 == null) goto L17;
        r2.consumeTextureFrame(r28, r29, r30, r31, r32, r33, r35);
    L17:
        BroadcastComponentApiImpl.b r3 = this.b;
        if (r3 == null) goto L28;
        if (r3.isOpen() != true) goto L28;
        long r23 = System.currentTimeMillis() - r16;
        long r4 = (System.nanoTime() / 1000000) - r33;
        this.d = r4;
        this.e += r4;
        this.g++;
        if ((System.currentTimeMillis() - this.j) <= 1000) goto L28;
        this.j = System.currentTimeMillis();
        BroadcastComponentApiImpl.b r5 = this.b;
        if (r5 == null) goto L26;
        double r6 = this.e * 1.0d;
        int r7 = this.g;
        r5.a(r6 / ((double) r7), this.f / ((long) r7), r23, this.i);
    L26:
        this.g = 0;
        this.f = 0;
        this.e = 0;
        this.i = 0;
    L28:
        if ((System.currentTimeMillis() - this.c) <= 3000) goto L31;
        this.c = System.currentTimeMillis();
        tv.athena.live.utils.a.f("ATHCustomVideoFrameConsumer", "consumeByteArrayFrame textureID = " + r28 + ",textureFormat = " + r29 + ",width = " + r30 + ",height = " + r31 + ",rotation = " + r32 + ",timestamp = " + r33);
        return;
    L31:
        return;
    L5:
        if (r1.isOpen() != true) goto L13;
        if (this.j != 0) goto L9;
        this.j = System.currentTimeMillis();
    L9:
        long r8 = (System.nanoTime() / 1000000) - r33;
        this.d = r8;
        if (r8 <= this.i) goto L12;
        this.i = r8;
        tv.athena.live.utils.a.f("ATHCustomVideoFrameConsumer", "consumeByteArrayFrame mMaxFrameTime=" + this.i);
    L12:
        this.f += this.d;
        r16 = System.currentTimeMillis();
        goto L14
    }
}
