package android.support.customtabs.trusted;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public interface a extends IInterface {
    public static final String U7 = null;

    /* JADX INFO: renamed from: android.support.customtabs.trusted.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0005a extends Binder implements a {

        /* JADX INFO: renamed from: android.support.customtabs.trusted.a$a$a, reason: collision with other inner class name */
        private static class C0006a implements a {
            private IBinder a;

            C0006a(IBinder r1) {
                this.a = r1;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }
        }

        public static a Z(IBinder r2) {
            if (r2 != null) goto L5;
            return null;
        L5:
            IInterface r0 = r2.queryLocalInterface(a.U7);
            if (r0 == null) goto L12;
            if ((r0 instanceof a) == false) goto L12;
            return (a) r0;
        L12:
            return new C0006a(r2);
        }
    }

    static {
        U7 = "android$support$customtabs$trusted$ITrustedWebActivityCallback".replace('$', '.');
    }
}
