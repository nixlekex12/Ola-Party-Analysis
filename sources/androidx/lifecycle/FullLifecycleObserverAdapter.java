package androidx.lifecycle;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
class FullLifecycleObserverAdapter implements l {
    private final g a;
    private final l b;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[Lifecycle.Event.values().length];
            a = r0;
            r0[Lifecycle.Event.ON_CREATE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            a[Lifecycle.Event.ON_START.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            a[Lifecycle.Event.ON_RESUME.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            a[Lifecycle.Event.ON_PAUSE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            a[Lifecycle.Event.ON_STOP.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            a[Lifecycle.Event.ON_DESTROY.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            a[Lifecycle.Event.ON_ANY.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    FullLifecycleObserverAdapter(g r1, l r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // androidx.lifecycle.l
    public void onStateChanged(@NonNull n r3, @NonNull Lifecycle.Event r4) {
        switch(a.a[r4.ordinal()]) {
            case 1: goto L12;
            case 2: goto L11;
            case 3: goto L10;
            case 4: goto L9;
            case 5: goto L8;
            case 6: goto L7;
            case 7: goto L6;
            default: goto L13;
        };
    L7:
        this.a.L6(r3);
        goto L13
    L8:
        this.a.jd(r3);
        goto L13
    L9:
        this.a.t5(r3);
        goto L13
    L10:
        this.a.Z4(r3);
        goto L13
    L11:
        this.a.f7(r3);
        goto L13
    L12:
        this.a.y8(r3);
    L13:
        l r0 = this.b;
        if (r0 == null) goto L17;
        r0.onStateChanged(r3, r4);
        return;
    L17:
        return;
    L6:
        throw new IllegalArgumentException("ON_ANY must not been send by anybody");
    }
}
