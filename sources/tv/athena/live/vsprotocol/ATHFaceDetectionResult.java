package tv.athena.live.vsprotocol;

import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class ATHFaceDetectionResult {

    @NotNull
    private FaceType a;

    @Nullable
    private ArrayList<a> b;

    @Nullable
    private byte[] c;

    @Metadata
    public static final enum FaceDetection extends Enum<FaceDetection> {
        private static final /* synthetic */ FaceDetection[] $VALUES = null;
        public static final FaceDetection BLINK_LEFT_EYE = null;
        public static final FaceDetection BLINK_RIGHT_EYE = null;
        public static final FaceDetection NOD_HEAD = null;
        public static final FaceDetection NONE = null;
        public static final FaceDetection OPEN_MOUTH = null;
        public static final FaceDetection SHAKE_HEAD = null;

        static {
            FaceDetection r1 = new FaceDetection("NONE", 0);
            NONE = r1;
            FaceDetection r2 = new FaceDetection("BLINK_LEFT_EYE", 1);
            BLINK_LEFT_EYE = r2;
            FaceDetection r3 = new FaceDetection("BLINK_RIGHT_EYE", 2);
            BLINK_RIGHT_EYE = r3;
            FaceDetection r4 = new FaceDetection("OPEN_MOUTH", 3);
            OPEN_MOUTH = r4;
            FaceDetection r5 = new FaceDetection("SHAKE_HEAD", 4);
            SHAKE_HEAD = r5;
            FaceDetection r6 = new FaceDetection("NOD_HEAD", 5);
            NOD_HEAD = r6;
            $VALUES = new FaceDetection[]{r1, r2, r3, r4, r5, r6};
        }

        private FaceDetection(String r1, int r2) {
            super(r1, r2);
        }

        public static FaceDetection valueOf(String r1) {
            return (FaceDetection) Enum.valueOf(FaceDetection.class, r1);
        }

        public static FaceDetection[] values() {
            return (FaceDetection[]) $VALUES.clone();
        }
    }

    @Metadata
    public static final enum FaceType extends Enum<FaceType> {
        private static final /* synthetic */ FaceType[] $VALUES = null;
        public static final FaceType MULTI = null;
        public static final FaceType NONE = null;
        public static final FaceType SINGLE = null;

        static {
            FaceType r1 = new FaceType("NONE", 0);
            NONE = r1;
            FaceType r2 = new FaceType("SINGLE", 1);
            SINGLE = r2;
            FaceType r3 = new FaceType("MULTI", 2);
            MULTI = r3;
            $VALUES = new FaceType[]{r1, r2, r3};
        }

        private FaceType(String r1, int r2) {
            super(r1, r2);
        }

        public static FaceType valueOf(String r1) {
            return (FaceType) Enum.valueOf(FaceType.class, r1);
        }

        public static FaceType[] values() {
            return (FaceType[]) $VALUES.clone();
        }
    }

    @Metadata
    public static final class a {

        @NotNull
        private final FaceDetection a;

        @NotNull
        private final float[] b;

        public a(@NotNull FaceDetection r2, @NotNull float[] r3) {
            Intrinsics.g(r2, "faceDetection");
            Intrinsics.g(r3, "faceRect");
            this.a = r2;
            this.b = r3;
        }

        public boolean equals(@Nullable Object r3) {
            if (this != r3) goto L4;
            return true;
        L4:
            if ((r3 instanceof a) == false) goto L10;
            a r4 = (a) r3;
            if (Intrinsics.c(this.a, r4.a) == true) goto L8;
            return false;
        L8:
            if (Intrinsics.c(this.b, r4.b) == true) goto L16;
            return false;
        L16:
            return true;
        L10:
            return false;
        }

        public int hashCode() {
            FaceDetection r0 = this.a;
            int r1 = 0;
            if (r0 == null) goto L5;
            int r2 = r0.hashCode();
        L6:
            int r3 = r2 * 31;
            float[] r4 = this.b;
            if (r4 == null) goto L10;
            r1 = Arrays.hashCode(r4);
        L10:
            return r3 + r1;
        L5:
            r2 = 0;
            goto L6
        }

        @NotNull
        public String toString() {
            return "FaceData(faceDetection=" + this.a + ", faceRect=" + Arrays.toString(this.b) + ")";
        }
    }

    public ATHFaceDetectionResult() {
        this.a = FaceType.NONE;
    }

    @Nullable
    public final ArrayList<a> a() {
        return this.b;
    }

    @NotNull
    public final FaceType b() {
        return this.a;
    }

    @Nullable
    public final byte[] c() {
        return this.c;
    }

    public final void d(@Nullable ArrayList<a> r1) {
        this.b = r1;
    }

    public final void e(@NotNull FaceType r2) {
        Intrinsics.g(r2, "<set-?>");
        this.a = r2;
    }

    public final void f(@Nullable byte[] r1) {
        this.c = r1;
    }
}
