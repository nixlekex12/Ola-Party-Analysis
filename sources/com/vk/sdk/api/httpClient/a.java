package com.vk.sdk.api.httpClient;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public class a<ResponseType> extends VKAbstractOperation {
    private final VKHttpClient.c e;
    protected Exception f;

    @Nullable
    public VKHttpClient.e g;
    private String h;

    /* JADX INFO: renamed from: com.vk.sdk.api.httpClient.a$a, reason: collision with other inner class name */
    class C0670a implements VKAbstractOperation.d {
        final /* synthetic */ VKAbstractOperation.c a;
        final /* synthetic */ a b;

        C0670a(a r1, VKAbstractOperation.c r2) {
            this.b = r1;
            this.a = r2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.vk.sdk.api.httpClient.VKAbstractOperation.d
        public void onComplete() {
            if (this.b.h() != VKAbstractOperation.VKOperationState.Finished) goto L8;
            a r0 = this.b;
            if (r0.f != null) goto L8;
            this.a.a(r0, r0.l());
            return;
        L8:
            VKAbstractOperation.c r1 = this.a;
            a r2 = this.b;
            r1.b(r2, r2.i(r2.f));
        }
    }

    public a(VKHttpClient.c r1) {
        this.e = r1;
    }

    @Override // com.vk.sdk.api.httpClient.VKAbstractOperation
    public void b() {
        VKHttpClient.b(this);
        super.b();
    }

    @Override // com.vk.sdk.api.httpClient.VKAbstractOperation
    public void c() {
        n();
        super.c();
    }

    @Override // com.vk.sdk.api.httpClient.VKAbstractOperation
    public void g(ExecutorService r2) {
        super.g(r2);
        f(VKAbstractOperation.VKOperationState.Executing);
        VKHttpClient.c r3 = this.e;     // Catch: IOException -> L8
        if (r3.f == false) goto L6;
        return;
    L6:
        this.g = VKHttpClient.d(r3);     // Catch: IOException -> L8
    L10:
        f(VKAbstractOperation.VKOperationState.Finished);
        return;
    L8:
        e = move-exception;
        this.f = e;
        goto L10
    }

    protected com.vk.sdk.api.c i(Exception r3) {
        if (h() != VKAbstractOperation.VKOperationState.Canceled) goto L5;
        com.vk.sdk.api.c r0 = new com.vk.sdk.api.c(-102);
    L6:
        if (r3 == null) goto L11;
        String r1 = r3.getMessage();
        r0.f = r1;
        if (r1 != null) goto L10;
        r0.f = r3.toString();
    L10:
        r0.a = r3;
    L11:
        return r0;
    L5:
        r0 = new com.vk.sdk.api.c(-105);
        goto L6
    }

    public byte[] j() {
        VKHttpClient.e r0 = this.g;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.d;
    }

    public String k() {
        VKHttpClient.e r0 = this.g;
        if (r0 == null) goto L15;
        byte[] r1 = r0.d;
        if (r1 != null) goto L8;
        return null;
    L8:
        if (this.h != null) goto L14;
        this.h = new String(r1, "UTF-8");     // Catch: UnsupportedEncodingException -> L11
    L11:
        e = move-exception;
        this.f = e;
    L14:
        return this.h;
    L15:
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ResponseType l() {
        VKHttpClient.e r0 = this.g;
        if (r0 != null) goto L7;
        return null;
    L7:
        return (ResponseType) r0.d;
    }

    public VKHttpClient.c m() {
        return this.e;
    }

    protected boolean n() {
        return true;
    }

    public <OperationType extends a> void o(VKAbstractOperation.c<OperationType, ResponseType> r2) {
        e(new C0670a(this, r2));
    }
}
