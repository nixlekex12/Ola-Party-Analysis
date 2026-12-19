package okhttp3.logging;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import okhttp3.Call;
import okhttp3.Connection;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes10.dex */
public final class LoggingEventListener extends EventListener {
    private final HttpLoggingInterceptor.Logger logger;
    private long startNs;

    /* JADX INFO: renamed from: okhttp3.logging.LoggingEventListener$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class Factory implements EventListener.Factory {
        private final HttpLoggingInterceptor.Logger logger;

        public Factory() {
            this(HttpLoggingInterceptor.Logger.DEFAULT);
        }

        public Factory(HttpLoggingInterceptor.Logger r1) {
            this.logger = r1;
        }

        @Override // okhttp3.EventListener.Factory
        public EventListener create(Call r3) {
            return new LoggingEventListener(this.logger, null);
        }
    }

    private LoggingEventListener(HttpLoggingInterceptor.Logger r1) {
        this.logger = r1;
    }

    /* synthetic */ LoggingEventListener(HttpLoggingInterceptor.Logger r1, AnonymousClass1 r2) {
        this(r1);
    }

    private void logWithTime(String r6) {
        long r0 = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - this.startNs);
        this.logger.log("[" + r0 + " ms] " + r6);
    }

    @Override // okhttp3.EventListener
    public void callEnd(Call r1) {
        logWithTime("callEnd");
    }

    @Override // okhttp3.EventListener
    public void callFailed(Call r2, IOException r3) {
        logWithTime("callFailed: " + r3);
    }

    @Override // okhttp3.EventListener
    public void callStart(Call r3) {
        this.startNs = System.nanoTime();
        logWithTime("callStart: " + r3.request());
    }

    @Override // okhttp3.EventListener
    public void connectEnd(Call r1, InetSocketAddress r2, Proxy r3, @Nullable Protocol r4) {
        logWithTime("connectEnd: " + r4);
    }

    @Override // okhttp3.EventListener
    public void connectFailed(Call r1, InetSocketAddress r2, Proxy r3, @Nullable Protocol r4, IOException r5) {
        logWithTime("connectFailed: " + r4 + " " + r5);
    }

    @Override // okhttp3.EventListener
    public void connectStart(Call r2, InetSocketAddress r3, Proxy r4) {
        logWithTime("connectStart: " + r3 + " " + r4);
    }

    @Override // okhttp3.EventListener
    public void connectionAcquired(Call r2, Connection r3) {
        logWithTime("connectionAcquired: " + r3);
    }

    @Override // okhttp3.EventListener
    public void connectionReleased(Call r1, Connection r2) {
        logWithTime("connectionReleased");
    }

    @Override // okhttp3.EventListener
    public void dnsEnd(Call r1, String r2, List<InetAddress> r3) {
        logWithTime("dnsEnd: " + r3);
    }

    @Override // okhttp3.EventListener
    public void dnsStart(Call r2, String r3) {
        logWithTime("dnsStart: " + r3);
    }

    @Override // okhttp3.EventListener
    public void requestBodyEnd(Call r2, long r3) {
        logWithTime("requestBodyEnd: byteCount=" + r3);
    }

    @Override // okhttp3.EventListener
    public void requestBodyStart(Call r1) {
        logWithTime("requestBodyStart");
    }

    @Override // okhttp3.EventListener
    public void requestHeadersEnd(Call r1, Request r2) {
        logWithTime("requestHeadersEnd");
    }

    @Override // okhttp3.EventListener
    public void requestHeadersStart(Call r1) {
        logWithTime("requestHeadersStart");
    }

    @Override // okhttp3.EventListener
    public void responseBodyEnd(Call r2, long r3) {
        logWithTime("responseBodyEnd: byteCount=" + r3);
    }

    @Override // okhttp3.EventListener
    public void responseBodyStart(Call r1) {
        logWithTime("responseBodyStart");
    }

    @Override // okhttp3.EventListener
    public void responseHeadersEnd(Call r2, Response r3) {
        logWithTime("responseHeadersEnd: " + r3);
    }

    @Override // okhttp3.EventListener
    public void responseHeadersStart(Call r1) {
        logWithTime("responseHeadersStart");
    }

    @Override // okhttp3.EventListener
    public void secureConnectEnd(Call r1, @Nullable Handshake r2) {
        logWithTime("secureConnectEnd");
    }

    @Override // okhttp3.EventListener
    public void secureConnectStart(Call r1) {
        logWithTime("secureConnectStart");
    }
}
