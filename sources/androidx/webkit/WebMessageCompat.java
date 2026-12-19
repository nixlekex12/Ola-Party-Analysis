package androidx.webkit;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.yy.appbase.unifyconfig.config.ChangedBindAccount;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class WebMessageCompat {

    @Nullable
    private final b[] a;

    @Nullable
    private final String b;

    @Nullable
    private final byte[] c;
    private final int d;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface Type {
    }

    public WebMessageCompat(@Nullable String r1, @Nullable b[] r2) {
        this.b = r1;
        this.a = r2;
    }

    public WebMessageCompat(@NonNull byte[] r1, @Nullable b[] r2) {
        Objects.requireNonNull(r1);
        this.c = r1;
        this.b = null;
        this.a = r2;
        this.d = 1;
    }

    private void a(int r4) {
        if (r4 != this.d) goto L6;
        return;
    L6:
        throw new IllegalStateException("Wrong data accessor type detected. " + c(this.d) + " expected, but got " + c(r4));
    }

    @NonNull
    private String c(int r2) {
        if (r2 != 0) goto L4;
        return "String";
    L4:
        if (r2 == 1) goto L7;
        return ChangedBindAccount.PayPlatform.UNKNOWN;
    L7:
        return "ArrayBuffer";
    }

    @Nullable
    public String b() {
        a(0);
        return this.b;
    }
}
