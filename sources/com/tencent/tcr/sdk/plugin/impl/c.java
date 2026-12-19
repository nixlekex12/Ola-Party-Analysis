package com.tencent.tcr.sdk.plugin.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tencent.tcr.sdk.api.AsyncCallback;
import com.tencent.tcr.sdk.plugin.bean.AckRequest;
import com.tencent.tcr.sdk.plugin.bean.AckResponse;
import com.tencent.tcr.sdk.plugin.webrtc.t;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.twebrtc.DataChannel;

/* JADX INFO: loaded from: classes4.dex */
public class c {

    @NonNull
    public final HashMap<Integer, com.tencent.tcr.sdk.plugin.impl.b> a;
    public final g b;

    @NonNull
    public com.tencent.tcr.sdk.plugin.webrtc.l c;
    public final Map<String, Boolean> d;
    public boolean e;
    public final boolean f;

    @NonNull
    public final d g;

    public static /* synthetic */ class a {
    }

    public class b implements DataChannel.Observer {

        @NonNull
        public final String a;
        public final /* synthetic */ c b;

        public b(@NonNull c r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // org.twebrtc.DataChannel.Observer
        public void onBufferedAmountChange(long r1) {
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // org.twebrtc.DataChannel.Observer
        public void onMessage(DataChannel.Buffer r13) {
            String r14 = com.tencent.tcr.sdk.plugin.utils.f.a.decode(r13.data).toString();
            if (this.a.equals("ack") == false) goto L5;
        L8:
            boolean r1 = true;
            AckResponse r0 = (AckResponse) com.tencent.tcr.sdk.plugin.utils.b.a(r14, AckResponse.class, true);
            if (r0 != null) goto L12;
            com.tencent.component.utils.d.b("DataChannelMgr", "onMessage() not handle. AckResponse fromJson fail. label=" + this.a + " msg=" + r14);
            return;
        L12:
            c r4 = this.b;
            long r5 = r0.seq;
            com.google.gson.m r7 = r0.data;
            if (r7 != null) goto L15;
            String r8 = null;
        L16:
            f r6 = r4.b.a.remove(Long.valueOf(r5));
            if (r6 == null) goto L19;
            r6.d.cancel(false);
        L19:
            if (r6 != null) goto L21;
            r1 = false;
        L24:
            if (r1 == false) goto L27;
            com.tencent.component.utils.d.a("DataChannelMgr", "onMessage() handle. processSendCallback. label=" + this.a + " msg=" + r14);
            return;
        L27:
            com.google.gson.m r2 = r0.data;
            if (r2 != null) goto L31;
            com.tencent.component.utils.d.l("DataChannelMgr", "onMessage() not handle. ackResponse.data=null. label=" + this.a + " msg=" + r14);
            return;
        L31:
            ((m.f) this.b.g).a(this.a, r2);
            return;
        L21:
            int r9 = t.h;
            t.a.a.b.g = (System.currentTimeMillis() - r6.a) / 2;
            e<T> r10 = r6.c;
            if (r10 == 0) goto L24;
            r10.a(r6.b, r8);
            goto L24
        L15:
            r8 = r7.toString();
            goto L16
        L5:
            if (this.a.equals("cg_publisher") == true) goto L8;
            ((m.f) this.b.g).a(this.a, r14);
        }

        @Override // org.twebrtc.DataChannel.Observer
        public void onStateChange() {
            DataChannel.State r0 = this.b.c.a(this.a);
            com.tencent.component.utils.d.g("DataChannelMgr", "onStateChange() mLabel=" + this.a + " state=" + r0);
            c r1 = this.b;
            String r2 = this.a;
            boolean r4 = true;
            if (r0 != DataChannel.State.OPEN) goto L5;
            boolean r3 = true;
        L6:
            r1.d.put(r2, Boolean.valueOf(r3));
            Iterator<Boolean> r5 = r1.d.values().iterator();
        L8:
            if (r5.hasNext() == false) goto L13;
            if (r5.next().booleanValue() == true) goto L8;
            r4 = false;
        L13:
            if (r4 == r1.e) goto L19;
            r1.e = r4;
            m.f r6 = (m.f) r1.g;
            r6.getClass();
            com.tencent.component.utils.d.g("TcrSessionImpl", "onDataChannelStateChange() isOpen=" + r4);
            m.a(r6.a, r4);
            r6.a.e();
            return;
        L19:
            return;
        L5:
            r3 = false;
            goto L6
        }
    }

    /* JADX INFO: renamed from: com.tencent.tcr.sdk.plugin.impl.c$c, reason: collision with other inner class name */
    public static class C0623c implements e<Object> {
        public final String a;
        public final String b;
        public final AsyncCallback<String> c;

        public C0623c(String r1, String r2, AsyncCallback<String> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.tencent.tcr.sdk.plugin.impl.c.e
        public void a() {
            if (TextUtils.isEmpty(this.a) == true) goto L5;
            com.tencent.component.utils.d.l(this.a, this.b + " onTimeout()");
        L5:
            AsyncCallback<String> r0 = this.c;
            if (r0 == null) goto L9;
            r0.onFailure(100010, "timeout");
            return;
        }

        @Override // com.tencent.tcr.sdk.plugin.impl.c.e
        public void a(Object r3, String r4) {
            if (TextUtils.isEmpty(this.a) == true) goto L5;
            com.tencent.component.utils.d.g(this.a, this.b + " onResponse() " + r4);
        L5:
            AsyncCallback<String> r5 = this.c;
            if (r5 == null) goto L9;
            r5.onSuccess(r4);
            return;
        }
    }

    public interface d {
    }

    public interface e<T> {
        void a();

        void a(T r1, String r2);
    }

    public static class f<T, P> {
        public final long a;
        public final T b;
        public final e<T> c;
        public ScheduledFuture<?> d;

        public f(T r1, e<T> r2, ScheduledFuture<?> r3) {
            this.b = r1;
            this.c = r2;
            this.a = System.currentTimeMillis();
            this.d = r3;
        }
    }

    public static class g {
        public final Map<Long, f> a;

        public class a implements Runnable {
            public final /* synthetic */ long a;
            public final /* synthetic */ g b;

            public a(g r1, long r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                f r0 = this.b.a.remove(Long.valueOf(this.a));
                if (r0 == null) goto L6;
                r0.c.a();
                return;
            }
        }

        public g() {
            this.a = new HashMap();
        }

        public /* synthetic */ g(a r1) {
            this();
        }

        public <T, P> f<T, P> a(e<T> r6, long r7, T r9) {
            f<T, P> r1 = new f(r9, r6, com.tencent.tcr.sdk.hide.j.b.schedule(new a(this, r7), 5, TimeUnit.SECONDS));
            this.a.put(Long.valueOf(r7), r1);
            return r1;
        }
    }

    public c(@NonNull com.tencent.tcr.sdk.plugin.webrtc.l r3, boolean r4, @NonNull d r5) {
        this.a = new HashMap();
        this.b = new g(null);
        this.d = new HashMap();
        this.e = false;
        this.c = r3;
        this.f = r4;
        this.g = r5;
        a();
    }

    public final void a() {
        if (this.f == false) goto L5;
        String r0 = "cg_publisher";
    L6:
        a(r0);
        return;
    L5:
        a("hb");
        a("km");
        a("ack");
        a("cd");
        r0 = "svr";
        goto L6
    }

    public <T, P> void a(@NonNull T r5, @Nullable e<T> r6) {
        long r0 = com.tencent.tcr.sdk.plugin.utils.c.a.incrementAndGet();
        String r2 = com.tencent.tcr.sdk.plugin.utils.b.a.u(new AckRequest(r0, r5));
        if (com.tencent.tcr.sdk.plugin.debug.b.a != null) goto L5;
        com.tencent.tcr.sdk.plugin.debug.b.a r3 = null;
    L6:
        if (r3 == null) goto L8;
        com.tencent.tcr.sdk.plugin.debug.b.a.b(r3, r2);
    L8:
        if (r6 == null) goto L10;
        this.b.a(r6, r0, r5);
    L10:
        a("ack", r2);
        return;
    L5:
        r3 = com.tencent.tcr.sdk.plugin.debug.b.a.get();
        goto L6
    }

    public final void a(@NonNull String r3) {
        this.c.a(r3, new b(this, r3));
        this.d.put(r3, Boolean.FALSE);
    }

    public void a(@NonNull String r3, String r4) {
        if (r3.equals("hb") == true) goto L5;
        com.tencent.component.utils.d.a("DataChannelMgr", "send() label=" + r3 + " msg=" + r4);
    L5:
        this.c.a(r3, ByteBuffer.wrap(r4.getBytes(com.tencent.tcr.sdk.plugin.utils.f.a)));
    }

    public void a(ByteBuffer r8, e r9) {
        com.tencent.tcr.sdk.plugin.impl.e.a.a.a();
        if (r9 == null) goto L9;
        long r0 = com.tencent.tcr.sdk.plugin.utils.c.a.incrementAndGet();
        byte[] r2 = r8.array();
        int r3 = 1;
    L6:
        if (r0 <= 0) goto L8;
        r2[r3] = (byte) (255 & r0);
        r0 = r0 >> 8;
        r3 = r3 + 1;
        goto L6
    L8:
        this.b.a(r9, r0, r2);
    L9:
        this.c.a("cg_publisher", r8);
    }

    public void b(String r2) {
        com.tencent.tcr.sdk.plugin.impl.e.a.a.a();
        if (com.tencent.tcr.sdk.plugin.debug.b.a != null) goto L5;
        com.tencent.tcr.sdk.plugin.debug.b.a r0 = null;
    L6:
        if (r0 == null) goto L8;
        com.tencent.tcr.sdk.plugin.debug.b.a.b(r0, r2);
    L8:
        a("km", r2);
        return;
    L5:
        r0 = com.tencent.tcr.sdk.plugin.debug.b.a.get();
        goto L6
    }
}
