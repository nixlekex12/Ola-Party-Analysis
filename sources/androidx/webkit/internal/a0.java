package androidx.webkit.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.webkit.WebMessageCompat;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: loaded from: classes.dex */
public class a0 implements WebMessageBoundaryInterface {
    private static final String[] a = null;

    static {
        a = new String[]{"WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @NonNull
    private static androidx.webkit.b[] a(InvocationHandler[] r4) {
        androidx.webkit.b[] r0 = new androidx.webkit.b[r4.length];
        int r1 = 0;
    L4:
        if (r1 >= r4.length) goto L6;
        r0[r1] = new c0(r4[r1]);
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }

    @Nullable
    public static WebMessageCompat b(@NonNull WebMessageBoundaryInterface r3) {
        androidx.webkit.b[] r0 = a(r3.getPorts());
        if (d0.C.c() == false) goto L15;
        WebMessagePayloadBoundaryInterface r4 = (WebMessagePayloadBoundaryInterface) org.chromium.support_lib_boundary.util.a.a(WebMessagePayloadBoundaryInterface.class, r3.getMessagePayload());
        int r1 = r4.getType();
        if (r1 == 0) goto L13;
        if (r1 == 1) goto L11;
        return null;
    L11:
        return new WebMessageCompat(r4.getAsArrayBuffer(), r0);
    L13:
        return new WebMessageCompat(r4.getAsString(), r0);
    L15:
        return new WebMessageCompat(r3.getData(), r0);
    }
}
