package tv.athena.service.transport;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.o;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.klog.api.KLog;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public abstract class ATHCustomTransport implements g {
    public static final a d = null;

    @Nullable
    private ATHCustomTransportState a;

    @Nullable
    private String b;

    @NotNull
    private ConcurrentLinkedQueue<h> c;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
    }

    public ATHCustomTransport() {
        this.c = new ConcurrentLinkedQueue();
    }

    @Override // tv.athena.service.transport.g
    public void a(@NotNull c r3, @Nullable final Function2<? super Long, ? super d, Unit> r4, @Nullable final o<? super Long, ? super Integer, ? super String, ? super Throwable, Unit> r5) {
        Intrinsics.g(r3, "transportRequest");
        KLog.i("ATHCustomTransport", "sendRequest " + r3 + ' ' + this.b);
        if (TextUtils.isEmpty(this.b) == true) goto L5;
        r3.f(this.b + r3.c());
    L5:
        j(r3, new ATHCustomTransport$sendRequest$1(this, r4), new ATHCustomTransport$sendRequest$2(r5));
    }

    @Override // tv.athena.service.transport.g
    public void b(@NotNull h r3) {
        Intrinsics.g(r3, "transportReceiver");
        KLog.i("ATHCustomTransport", "removeTransportReceiver " + r3);
        this.c.remove(r3);
    }

    @Override // tv.athena.service.transport.g
    public void d(@NotNull Long[] r1, @NotNull Long[] r2, @Nullable Function2<? super Long, ? super e, Unit> r3, @Nullable o<? super Long, ? super Integer, ? super String, ? super Throwable, Unit> r4) {
        Intrinsics.g(r1, "groupTypes");
        Intrinsics.g(r2, "groupIds");
        KLog.i("ATHCustomTransport", "subscribe " + r1 + ' ' + r2 + ' ' + this.b);
    }

    @Override // tv.athena.service.transport.g
    public void e(@NotNull Long[] r1, @NotNull Long[] r2, @Nullable Function2<? super Long, ? super f, Unit> r3, @Nullable o<? super Long, ? super Integer, ? super String, ? super Throwable, Unit> r4) {
        Intrinsics.g(r1, "groupTypes");
        Intrinsics.g(r2, "groupIds");
        KLog.i("ATHCustomTransport", "unsubscribe " + r1 + ' ' + r2 + ' ' + this.b);
    }

    @Override // tv.athena.service.transport.g
    public void f(@NotNull h r3) {
        Intrinsics.g(r3, "transportReceiver");
        KLog.i("ATHCustomTransport", "addTransportReceiver " + r3 + ' ' + m());
        ATHCustomTransportState r0 = m();
        if (r0 == null) goto L5;
        r3.b(r0);
    L5:
        this.c.add(r3);
    }

    public final void h(@NotNull tv.athena.service.transport.a r6, @Nullable String r7) {
        Intrinsics.g(r6, "notice");
        KLog.i("ATHCustomTransport", "customReceivedNotice " + r6 + ' ' + r7);
        String r0 = r6.c();
        if (r0 == null) goto L9;
        String r1 = this.b;
        if (r1 == null) goto L9;
        if (kotlin.text.h.P(r0, r1, false, 2, null) == false) goto L9;
        String r2 = r0.substring(r1.length());
        Intrinsics.d(r2, "(this as java.lang.String).substring(startIndex)");
        r6.f(r2);
    L9:
        ConcurrentLinkedQueue<h> r3 = this.c;
        if (r3 == null) goto L15;
        Iterator<T> r4 = r3.iterator();
    L13:
        if (r4.hasNext() == false) goto L17;
        ((h) r4.next()).a(r6, r7);
        goto L13
    L17:
        return;
    }

    public abstract void i(@NotNull String r1, @NotNull Function2<? super tv.athena.service.transport.a, ? super String, Unit> r2);

    public abstract void j(@NotNull c r1, @Nullable Function2<? super Long, ? super d, Unit> r2, @Nullable o<? super Long, ? super Integer, ? super String, ? super Throwable, Unit> r3);

    public abstract void k(@NotNull String r1, @NotNull Function2<? super tv.athena.service.transport.a, ? super String, Unit> r2);

    @Nullable
    public final String l() {
        return this.b;
    }

    @Nullable
    public ATHCustomTransportState m() {
        return this.a;
    }

    public final void n(@NotNull String r4, @NotNull Function2<? super tv.athena.service.transport.a, ? super String, Unit> r5) {
        Intrinsics.g(r4, "serviceName");
        Intrinsics.g(r5, "onReceivedNotice");
        KLog.i("ATHCustomTransport", "registerServiceName " + r4 + ' ' + this.b + ' ' + r5);
        if (TextUtils.isEmpty(this.b) == true) goto L5;
        r4 = this.b + r4;
    L5:
        i(r4, r5);
    }

    public final void o(@Nullable String r1) {
        this.b = r1;
    }

    public void p(@Nullable ATHCustomTransportState r3) {
        KLog.i("ATHCustomTransport", "set ConnectStatus " + r3);
        this.a = r3;
        ATHCustomTransportState r4 = m();
        if (r4 == null) goto L10;
        ConcurrentLinkedQueue<h> r0 = this.c;
        if (r0 == null) goto L12;
        Iterator<T> r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L13;
        ((h) r1.next()).b(r4);
        goto L8
    L13:
        return;
    L12:
        return;
    }

    public final void q(@NotNull String r4, @NotNull Function2<? super tv.athena.service.transport.a, ? super String, Unit> r5) {
        Intrinsics.g(r4, "serviceName");
        Intrinsics.g(r5, "onReceivedNotice");
        KLog.i("ATHCustomTransport", "unregisterServiceName " + r4 + ' ' + this.b + ' ' + r5);
        if (TextUtils.isEmpty(this.b) == true) goto L5;
        r4 = this.b + r4;
    L5:
        k(r4, r5);
    }
}
