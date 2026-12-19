package okhttp3;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public interface CookieJar {

    @NotNull
    public static final Companion Companion = null;

    @JvmField
    @NotNull
    public static final CookieJar NO_COOKIES = null;

    @Metadata
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = null;

        @Metadata
        private static final class NoCookies implements CookieJar {
            public NoCookies() {
            }

            @Override // okhttp3.CookieJar
            @NotNull
            public List<Cookie> loadForRequest(@NotNull HttpUrl r2) {
                Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
                return r.m();
            }

            @Override // okhttp3.CookieJar
            public void saveFromResponse(@NotNull HttpUrl r2, @NotNull List<Cookie> r3) {
                Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
                Intrinsics.checkNotNullParameter(r3, "cookies");
            }
        }

        static {
            $$INSTANCE = new Companion();
        }

        private Companion() {
        }
    }

    static {
        Companion = Companion.$$INSTANCE;
        NO_COOKIES = new Companion.NoCookies();
    }

    @NotNull
    List<Cookie> loadForRequest(@NotNull HttpUrl r1);

    void saveFromResponse(@NotNull HttpUrl r1, @NotNull List<Cookie> r2);
}
