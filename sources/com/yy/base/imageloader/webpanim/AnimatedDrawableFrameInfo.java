package com.yy.base.imageloader.webpanim;

/* JADX INFO: loaded from: classes5.dex */
public class AnimatedDrawableFrameInfo {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final BlendOperation f;
    public final DisposalMethod g;

    public static final enum BlendOperation extends Enum<BlendOperation> {
        private static final /* synthetic */ BlendOperation[] $VALUES = null;
        public static final BlendOperation BLEND_WITH_PREVIOUS = null;
        public static final BlendOperation NO_BLEND = null;

        static {
            BlendOperation r0 = new BlendOperation("BLEND_WITH_PREVIOUS", 0);
            BLEND_WITH_PREVIOUS = r0;
            BlendOperation r1 = new BlendOperation("NO_BLEND", 1);
            NO_BLEND = r1;
            $VALUES = new BlendOperation[]{r0, r1};
        }

        private BlendOperation(String r1, int r2) {
            super(r1, r2);
        }

        public static BlendOperation valueOf(String r1) {
            return (BlendOperation) Enum.valueOf(BlendOperation.class, r1);
        }

        public static BlendOperation[] values() {
            return (BlendOperation[]) $VALUES.clone();
        }
    }

    public static final enum DisposalMethod extends Enum<DisposalMethod> {
        private static final /* synthetic */ DisposalMethod[] $VALUES = null;
        public static final DisposalMethod DISPOSE_DO_NOT = null;
        public static final DisposalMethod DISPOSE_TO_BACKGROUND = null;
        public static final DisposalMethod DISPOSE_TO_PREVIOUS = null;

        static {
            DisposalMethod r0 = new DisposalMethod("DISPOSE_DO_NOT", 0);
            DISPOSE_DO_NOT = r0;
            DisposalMethod r1 = new DisposalMethod("DISPOSE_TO_BACKGROUND", 1);
            DISPOSE_TO_BACKGROUND = r1;
            DisposalMethod r3 = new DisposalMethod("DISPOSE_TO_PREVIOUS", 2);
            DISPOSE_TO_PREVIOUS = r3;
            $VALUES = new DisposalMethod[]{r0, r1, r3};
        }

        private DisposalMethod(String r1, int r2) {
            super(r1, r2);
        }

        public static DisposalMethod valueOf(String r1) {
            return (DisposalMethod) Enum.valueOf(DisposalMethod.class, r1);
        }

        public static DisposalMethod[] values() {
            return (DisposalMethod[]) $VALUES.clone();
        }
    }

    public AnimatedDrawableFrameInfo(int r1, int r2, int r3, int r4, int r5, BlendOperation r6, DisposalMethod r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
        this.f = r6;
        this.g = r7;
    }
}
