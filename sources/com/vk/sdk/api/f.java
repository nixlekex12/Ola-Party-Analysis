package com.vk.sdk.api;

import com.vk.sdk.api.httpClient.VKAbstractOperation;
import com.vk.sdk.api.httpClient.VKHttpClient;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class f extends VKRequest {

    static /* synthetic */ class a {
    }

    private class b extends VKAbstractOperation {
        protected VKAbstractOperation e;
        final /* synthetic */ f f;

        class a extends VKRequest.d {
            final /* synthetic */ VKRequest.d a;
            final /* synthetic */ b b;

            a(b r1, VKRequest.d r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.vk.sdk.api.VKRequest.d
            public void b(e r3) {
                b.i(this.b, VKAbstractOperation.VKOperationState.Finished);
                r3.a = this.b.f;
                VKRequest.d r0 = this.a;
                if (r0 == null) goto L6;
                r0.b(r3);
                return;
            }

            @Override // com.vk.sdk.api.VKRequest.d
            public void c(c r3) {
                b.j(this.b, VKAbstractOperation.VKOperationState.Finished);
                r3.c = this.b.f;
                VKRequest.d r0 = this.a;
                if (r0 == null) goto L6;
                r0.c(r3);
                return;
            }
        }

        /* JADX INFO: renamed from: com.vk.sdk.api.f$b$b, reason: collision with other inner class name */
        private class C0668b extends VKRequest.d {
            final /* synthetic */ b a;

            /* JADX INFO: renamed from: com.vk.sdk.api.f$b$b$a */
            class a extends com.vk.sdk.api.httpClient.c.a {
                final /* synthetic */ C0668b a;

                /* JADX INFO: renamed from: com.vk.sdk.api.f$b$b$a$a, reason: collision with other inner class name */
                class C0669a extends VKRequest.d {
                    final /* synthetic */ a a;

                    C0669a(a r1) {
                        this.a = r1;
                    }

                    @Override // com.vk.sdk.api.VKRequest.d
                    public void b(e r2) {
                        VKRequest.d r0 = this.a.a.a.f.n;
                        if (r0 == null) goto L5;
                        r0.b(r2);
                    L5:
                        b.k(this.a.a.a, VKAbstractOperation.VKOperationState.Finished);
                    }

                    @Override // com.vk.sdk.api.VKRequest.d
                    public void c(c r2) {
                        VKRequest.d r0 = this.a.a.a.f.n;
                        if (r0 == null) goto L6;
                        r0.c(r2);
                        return;
                    }
                }

                a(C0668b r1) {
                    this.a = r1;
                }

                @Override // com.vk.sdk.api.httpClient.VKAbstractOperation.c
                public /* bridge */ /* synthetic */ void a(VKAbstractOperation r1, JSONObject r2) {
                    c((com.vk.sdk.api.httpClient.c) r1, r2);
                }

                @Override // com.vk.sdk.api.httpClient.VKAbstractOperation.c
                public /* bridge */ /* synthetic */ void b(VKAbstractOperation r1, c r2) {
                    d((com.vk.sdk.api.httpClient.c) r1, r2);
                }

                public void c(com.vk.sdk.api.httpClient.c r1, JSONObject r2) {
                    VKRequest r3 = this.a.a.f.D(r2);
                    r3.A(new C0669a(this));
                    b r4 = this.a.a;
                    r4.e = r3.p();
                    VKHttpClient.c(this.a.a.e);
                }

                public void d(com.vk.sdk.api.httpClient.c r1, c r2) {
                    VKRequest.d r3 = this.a.a.f.n;
                    if (r3 == null) goto L6;
                    r3.c(r2);
                    return;
                }
            }

            private C0668b(b r1) {
                this.a = r1;
            }

            /* synthetic */ C0668b(b r1, a r2) {
                this(r1);
            }

            @Override // com.vk.sdk.api.VKRequest.d
            public void b(e r3) {
                String r4 = r3.b.getJSONObject("response").getString("upload_url");     // Catch: JSONException -> L4
                com.vk.sdk.api.httpClient.c r5 = this.a.f.F(r4);     // Catch: JSONException -> L4
                r5.o(new a(this));     // Catch: JSONException -> L4
                this.a.e = r5;     // Catch: JSONException -> L4
                VKHttpClient.c(r5);     // Catch: JSONException -> L4
                return;
            L4:
                e = move-exception;
                c r0 = new c(-104);
                r0.a = e;
                r0.f = e.getMessage();
                VKRequest.d r6 = this.a.f.n;
                if (r6 == null) goto L11;
                r6.c(r0);
                return;
            }

            @Override // com.vk.sdk.api.VKRequest.d
            public void c(c r2) {
                VKRequest.d r0 = this.a.f.n;
                if (r0 == null) goto L6;
                r0.c(r2);
                return;
            }
        }

        private b(f r1) {
            this.f = r1;
        }

        /* synthetic */ b(f r1, a r2) {
            this(r1);
        }

        static /* synthetic */ void i(b r0, VKAbstractOperation.VKOperationState r1) {
            r0.f(r1);
        }

        static /* synthetic */ void j(b r0, VKAbstractOperation.VKOperationState r1) {
            r0.f(r1);
        }

        static /* synthetic */ void k(b r0, VKAbstractOperation.VKOperationState r1) {
            r0.f(r1);
        }

        @Override // com.vk.sdk.api.httpClient.VKAbstractOperation
        public void b() {
            VKAbstractOperation r0 = this.e;
            if (r0 == null) goto L5;
            r0.b();
        L5:
            super.b();
        }

        @Override // com.vk.sdk.api.httpClient.VKAbstractOperation
        public void c() {
            super.c();
            this.e = null;
        }

        @Override // com.vk.sdk.api.httpClient.VKAbstractOperation
        public void g(ExecutorService r3) {
            super.g(r3);
            f r4 = this.f;
            r4.n = new a(this, r4.n);
            f(VKAbstractOperation.VKOperationState.Executing);
            VKRequest r5 = this.f.E();
            r5.A(new C0668b(this, null));
            VKAbstractOperation r6 = r5.p();
            this.e = r6;
            VKHttpClient.c(r6);
        }
    }

    public f() {
        super(null);
    }

    protected abstract VKRequest D(JSONObject r1);

    protected abstract VKRequest E();

    protected abstract com.vk.sdk.api.httpClient.c F(String r1);

    @Override // com.vk.sdk.api.VKRequest
    public VKAbstractOperation p() {
        return new b(this, null);
    }
}
