package com.android.volley;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.CallSuper;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class Request<T> implements Comparable<Request<T>> {

    @Nullable
    private com.android.volley.a.C0104a mCacheEntry;

    @GuardedBy
    private boolean mCanceled;
    private final int mDefaultTrafficStatsTag;

    @Nullable
    @GuardedBy
    private i.a mErrorListener;
    private final l.a mEventLog;
    private final Object mLock;
    private final int mMethod;

    @GuardedBy
    private b mRequestCompleteListener;
    private RequestQueue mRequestQueue;

    @GuardedBy
    private boolean mResponseDelivered;
    private k mRetryPolicy;
    private Integer mSequence;
    private boolean mShouldCache;
    private boolean mShouldRetryConnectionErrors;
    private boolean mShouldRetryServerErrors;
    private Object mTag;
    private final String mUrl;

    public static final enum Priority extends Enum<Priority> {
        private static final /* synthetic */ Priority[] $VALUES = null;
        public static final Priority HIGH = null;
        public static final Priority IMMEDIATE = null;
        public static final Priority LOW = null;
        public static final Priority NORMAL = null;

        static {
            Priority r0 = new Priority("LOW", 0);
            LOW = r0;
            Priority r1 = new Priority("NORMAL", 1);
            NORMAL = r1;
            Priority r3 = new Priority("HIGH", 2);
            HIGH = r3;
            Priority r5 = new Priority("IMMEDIATE", 3);
            IMMEDIATE = r5;
            $VALUES = new Priority[]{r0, r1, r3, r5};
        }

        private Priority(String r1, int r2) {
            super(r1, r2);
        }

        public static Priority valueOf(String r1) {
            return (Priority) Enum.valueOf(Priority.class, r1);
        }

        public static Priority[] values() {
            return (Priority[]) $VALUES.clone();
        }
    }

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ long b;
        final /* synthetic */ Request c;

        a(Request r1, String r2, long r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            Request.access$000(this.c).a(this.a, this.b);
            Request.access$000(this.c).b(this.c.toString());
        }
    }

    interface b {
        void a(Request<?> r1);

        void b(Request<?> r1, i<?> r2);
    }

    public Request(int r3, String r4, @Nullable i.a r5) {
        if (l.a.c == false) goto L5;
        l.a r0 = new l.a();
    L6:
        this.mEventLog = r0;
        this.mLock = new Object();
        this.mShouldCache = true;
        this.mCanceled = false;
        this.mResponseDelivered = false;
        this.mShouldRetryServerErrors = false;
        this.mShouldRetryConnectionErrors = false;
        this.mCacheEntry = null;
        this.mMethod = r3;
        this.mUrl = r4;
        this.mErrorListener = r5;
        setRetryPolicy(new c());
        this.mDefaultTrafficStatsTag = findDefaultTrafficStatsTag(r4);
        return;
    L5:
        r0 = null;
        goto L6
    }

    @Deprecated
    public Request(String r2, i.a r3) {
        this(-1, r2, r3);
    }

    static /* synthetic */ l.a access$000(Request r0) {
        return r0.mEventLog;
    }

    private byte[] encodeParameters(Map<String, String> r6, String r7) {
        StringBuilder r0 = new StringBuilder();
        Iterator<Map.Entry<String, String>> r8 = r6.entrySet().iterator();     // Catch: UnsupportedEncodingException -> L15
    L5:
        if (r8.hasNext() == false) goto L14;
        Map.Entry<String, String> r1 = r8.next();     // Catch: UnsupportedEncodingException -> L15
        if (r1.getKey() == null) goto L12;
        if (r1.getValue() == null) goto L12;
        r0.append(URLEncoder.encode(r1.getKey(), r7));     // Catch: UnsupportedEncodingException -> L15
        r0.append('=');     // Catch: UnsupportedEncodingException -> L15
        r0.append(URLEncoder.encode(r1.getValue(), r7));     // Catch: UnsupportedEncodingException -> L15
        r0.append('&');     // Catch: UnsupportedEncodingException -> L15
    L12:
        throw new IllegalArgumentException(String.format("Request#getParams() or Request#getPostParams() returned a map containing a null key or value: (%s, %s). All keys and values must be non-null.", new Object[]{r1.getKey(), r1.getValue()}));     // Catch: UnsupportedEncodingException -> L15
    L14:
        return r0.toString().getBytes(r7);
    L15:
        e = move-exception;
        throw new RuntimeException("Encoding not supported: " + r7, e);
    }

    private static int findDefaultTrafficStatsTag(String r1) {
        if (TextUtils.isEmpty(r1) == true) goto L10;
        Uri r2 = Uri.parse(r1);
        if (r2 == null) goto L12;
        String r3 = r2.getHost();
        if (r3 != null) goto L9;
        return 0;
    L9:
        return r3.hashCode();
    L12:
        return 0;
    L10:
        return 0;
    }

    public void addMarker(String r4) {
        if (l.a.c == false) goto L6;
        this.mEventLog.a(r4, Thread.currentThread().getId());
        return;
    }

    @CallSuper
    public void cancel() {
        Object r0 = this.mLock;
        monitor-enter(r0);
        this.mCanceled = true;     // Catch: Throwable -> L8
        this.mErrorListener = null;     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public int compareTo(Request<T> r3) {
        Priority r0 = getPriority();
        Priority r1 = r3.getPriority();
        if (r0 != r1) goto L6;
        return this.mSequence.intValue() - r3.mSequence.intValue();
    L6:
        return r1.ordinal() - r0.ordinal();
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object r1) {
        return compareTo((Request) r1);
    }

    public void deliverError(VolleyError r3) {
        Object r0 = this.mLock;
        monitor-enter(r0);
        i.a r1 = this.mErrorListener;     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        if (r1 == null) goto L14;
        r1.onErrorResponse(r3);
        return;
    L14:
        return;
    L9:
        th = move-exception;
        throw th;
    }

    protected abstract void deliverResponse(T r1);

    void finish(String r5) {
        RequestQueue r0 = this.mRequestQueue;
        if (r0 == null) goto L6;
        r0.c(this);
    L6:
        if (l.a.c == false) goto L13;
        long r1 = Thread.currentThread().getId();
        if (Looper.myLooper() == Looper.getMainLooper()) goto L11;
        new Handler(Looper.getMainLooper()).post(new a(this, r5, r1));
        return;
    L11:
        this.mEventLog.a(r5, r1);
        this.mEventLog.b(toString());
        return;
    }

    public byte[] getBody() throws AuthFailureError {
        Map<String, String> r0 = getParams();
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r0.size() > 0) goto L7;
        return null;
    L7:
        return encodeParameters(r0, getParamsEncoding());
    }

    public String getBodyContentType() {
        return "application/x-www-form-urlencoded; charset=" + getParamsEncoding();
    }

    @Nullable
    public com.android.volley.a.C0104a getCacheEntry() {
        return this.mCacheEntry;
    }

    public String getCacheKey() {
        String r0 = getUrl();
        int r1 = getMethod();
        if (r1 != 0) goto L5;
        return r0;
    L5:
        if (r1 != (-1)) goto L8;
        return r0;
    L8:
        return Integer.toString(r1) + '-' + r0;
    }

    @Nullable
    public i.a getErrorListener() {
        Object r0 = this.mLock;
        monitor-enter(r0);
        i.a r1 = this.mErrorListener;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public Map<String, String> getHeaders() throws AuthFailureError {
        return Collections.emptyMap();
    }

    public int getMethod() {
        return this.mMethod;
    }

    @Nullable
    protected Map<String, String> getParams() throws AuthFailureError {
        return null;
    }

    protected String getParamsEncoding() {
        return "UTF-8";
    }

    @Deprecated
    public byte[] getPostBody() throws AuthFailureError {
        Map<String, String> r0 = getPostParams();
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r0.size() > 0) goto L7;
        return null;
    L7:
        return encodeParameters(r0, getPostParamsEncoding());
    }

    @Deprecated
    public String getPostBodyContentType() {
        return getBodyContentType();
    }

    @Nullable
    @Deprecated
    protected Map<String, String> getPostParams() throws AuthFailureError {
        return getParams();
    }

    @Deprecated
    protected String getPostParamsEncoding() {
        return getParamsEncoding();
    }

    public Priority getPriority() {
        return Priority.NORMAL;
    }

    public k getRetryPolicy() {
        return this.mRetryPolicy;
    }

    public final int getSequence() {
        Integer r0 = this.mSequence;
        if (r0 == null) goto L7;
        return r0.intValue();
    L7:
        throw new IllegalStateException("getSequence called before setSequence");
    }

    public Object getTag() {
        return this.mTag;
    }

    public final int getTimeoutMs() {
        return getRetryPolicy().b();
    }

    public int getTrafficStatsTag() {
        return this.mDefaultTrafficStatsTag;
    }

    public String getUrl() {
        return this.mUrl;
    }

    public boolean hasHadResponseDelivered() {
        Object r0 = this.mLock;
        monitor-enter(r0);
        boolean r1 = this.mResponseDelivered;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public boolean isCanceled() {
        Object r0 = this.mLock;
        monitor-enter(r0);
        boolean r1 = this.mCanceled;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public void markDelivered() {
        Object r0 = this.mLock;
        monitor-enter(r0);
        this.mResponseDelivered = true;     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    void notifyListenerResponseNotUsable() {
        Object r0 = this.mLock;
        monitor-enter(r0);
        b r1 = this.mRequestCompleteListener;     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        if (r1 == null) goto L14;
        r1.a(this);
        return;
    L14:
        return;
    L9:
        th = move-exception;
        throw th;
    }

    void notifyListenerResponseReceived(i<?> r3) {
        Object r0 = this.mLock;
        monitor-enter(r0);
        b r1 = this.mRequestCompleteListener;     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        if (r1 == null) goto L14;
        r1.b(this, r3);
        return;
    L14:
        return;
    L9:
        th = move-exception;
        throw th;
    }

    protected VolleyError parseNetworkError(VolleyError r1) {
        return r1;
    }

    protected abstract i<T> parseNetworkResponse(h r1);

    void sendEvent(int r2) {
        RequestQueue r0 = this.mRequestQueue;
        if (r0 == null) goto L6;
        r0.e(this, r2);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Request<?> setCacheEntry(com.android.volley.a.C0104a r1) {
        this.mCacheEntry = r1;
        return this;
    }

    void setNetworkRequestCompleteListener(b r2) {
        Object r0 = this.mLock;
        monitor-enter(r0);
        this.mRequestCompleteListener = r2;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Request<?> setRequestQueue(RequestQueue r1) {
        this.mRequestQueue = r1;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Request<?> setRetryPolicy(k r1) {
        this.mRetryPolicy = r1;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Request<?> setSequence(int r1) {
        this.mSequence = Integer.valueOf(r1);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Request<?> setShouldCache(boolean r1) {
        this.mShouldCache = r1;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Request<?> setShouldRetryConnectionErrors(boolean r1) {
        this.mShouldRetryConnectionErrors = r1;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Request<?> setShouldRetryServerErrors(boolean r1) {
        this.mShouldRetryServerErrors = r1;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Request<?> setTag(Object r1) {
        this.mTag = r1;
        return this;
    }

    public final boolean shouldCache() {
        return this.mShouldCache;
    }

    public final boolean shouldRetryConnectionErrors() {
        return this.mShouldRetryConnectionErrors;
    }

    public final boolean shouldRetryServerErrors() {
        return this.mShouldRetryServerErrors;
    }

    public String toString() {
        String r0 = "0x" + Integer.toHexString(getTrafficStatsTag());
        StringBuilder r1 = new StringBuilder();
        if (isCanceled() == false) goto L5;
        String r2 = "[X] ";
    L6:
        r1.append(r2);
        r1.append(getUrl());
        r1.append(" ");
        r1.append(r0);
        r1.append(" ");
        r1.append(getPriority());
        r1.append(" ");
        r1.append(this.mSequence);
        return r1.toString();
    L5:
        r2 = "[ ] ";
        goto L6
    }
}
