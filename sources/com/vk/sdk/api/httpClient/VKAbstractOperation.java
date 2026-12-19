package com.vk.sdk.api.httpClient;

import androidx.annotation.Nullable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public abstract class VKAbstractOperation {
    private d a;
    private VKOperationState b;
    private boolean c;

    @Nullable
    private ExecutorService d;

    public static final enum VKOperationState extends Enum<VKOperationState> {
        private static final /* synthetic */ VKOperationState[] $VALUES = null;
        public static final VKOperationState Canceled = null;
        public static final VKOperationState Created = null;
        public static final VKOperationState Executing = null;
        public static final VKOperationState Finished = null;
        public static final VKOperationState Paused = null;
        public static final VKOperationState Ready = null;

        static {
            VKOperationState r0 = new VKOperationState("Created", 0);
            Created = r0;
            VKOperationState r1 = new VKOperationState("Ready", 1);
            Ready = r1;
            VKOperationState r3 = new VKOperationState("Executing", 2);
            Executing = r3;
            VKOperationState r5 = new VKOperationState("Paused", 3);
            Paused = r5;
            VKOperationState r7 = new VKOperationState("Finished", 4);
            Finished = r7;
            VKOperationState r9 = new VKOperationState("Canceled", 5);
            Canceled = r9;
            $VALUES = new VKOperationState[]{r0, r1, r3, r5, r7, r9};
        }

        private VKOperationState(String r1, int r2) {
            super(r1, r2);
        }

        public static VKOperationState valueOf(String r1) {
            return (VKOperationState) Enum.valueOf(VKOperationState.class, r1);
        }

        public static VKOperationState[] values() {
            return (VKOperationState[]) $VALUES.clone();
        }
    }

    class a implements Runnable {
        final /* synthetic */ VKAbstractOperation a;

        a(VKAbstractOperation r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (VKAbstractOperation.a(this.a) == null) goto L6;
            VKAbstractOperation.a(this.a).onComplete();
            return;
        }
    }

    static /* synthetic */ class b {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[VKOperationState.values().length];
            a = r0;
            r0[VKOperationState.Paused.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L14:
            a[VKOperationState.Executing.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L18:
            a[VKOperationState.Canceled.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L22:
            a[VKOperationState.Finished.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L16:
            a[VKOperationState.Ready.ordinal()] = 5;     // Catch: NoSuchFieldError -> L13
            return;
        }
    }

    public static abstract class c<OperationType extends VKAbstractOperation, ResponseType> {
        public c() {
        }

        public abstract void a(OperationType r1, ResponseType r2);

        public abstract void b(OperationType r1, com.vk.sdk.api.c r2);
    }

    public interface d {
        void onComplete();
    }

    public VKAbstractOperation() {
        this.b = VKOperationState.Created;
        f(VKOperationState.Ready);
    }

    static /* synthetic */ d a(VKAbstractOperation r0) {
        return r0.a;
    }

    private boolean d(VKOperationState r8, VKOperationState r9, boolean r10) {
        int[] r0 = b.a;
        int r11 = r0[r8.ordinal()];
        if (r11 == 1) goto L28;
        if (r11 == 2) goto L21;
        if (r11 == 3) goto L20;
        if (r11 == 4) goto L20;
        if (r11 == 5) goto L11;
        return false;
    L11:
        int r12 = r0[r9.ordinal()];
        if (r12 == 1) goto L19;
        if (r12 == 2) goto L19;
        if (r12 == 3) goto L19;
        if (r12 == 4) goto L18;
        return true;
    L18:
        return !r10;
    L19:
        return false;
    L20:
        return true;
    L21:
        int r13 = r0[r9.ordinal()];
        if (r13 == 1) goto L26;
        if (r13 == 3) goto L26;
        if (r13 == 4) goto L26;
        return true;
    L26:
        return false;
    L28:
        if (r0[r9.ordinal()] != 3) goto L30;
        return false;
    L30:
        if (r9 == VKOperationState.Ready) goto L34;
        return true;
    L34:
        return false;
    }

    public void b() {
        this.c = true;
        f(VKOperationState.Canceled);
    }

    public void c() {
        a r0 = new a(this);
        ExecutorService r1 = this.d;
        if (r1 == null) goto L5;
        r1.submit(r0);
        return;
    L5:
        r0.run();
    }

    protected void e(d r1) {
        this.a = r1;
    }

    protected void f(VKOperationState r3) {
        if (d(this.b, r3, this.c) == false) goto L5;
        return;
    L5:
        this.b = r3;
        if (r3 != VKOperationState.Finished) goto L8;
    L9:
        c();
        return;
    L8:
        if (r3 == VKOperationState.Canceled) goto L9;
    }

    public void g(ExecutorService r1) {
        this.d = r1;
    }

    protected VKOperationState h() {
        return this.b;
    }
}
