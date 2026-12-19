package tv.athena.live.utils;

import android.content.Context;
import com.alibaba.sdk.android.oss.ClientConfiguration;
import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.OSSClient;
import com.alibaba.sdk.android.oss.common.auth.OSSStsTokenCredentialProvider;
import com.alibaba.sdk.android.oss.model.PutObjectRequest;
import com.yy.liveplatform.proto.nano.LpfConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.g0;
import org.jetbrains.annotations.NotNull;
import tv.athena.service.api.IMessageCallback;
import tv.athena.service.api.MessageResponse;
import tv.athena.service.api.ServiceFailResult;
import tv.athena.util.taskexecutor.CoroutinesTask;

/* JADX INFO: loaded from: classes12.dex */
public class x {
    private static final String b = "x";
    private ClientConfiguration a;

    class a implements Function1<g0, Boolean> {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ Context d;
        final /* synthetic */ String f;
        final /* synthetic */ String g;
        final /* synthetic */ String h;
        final /* synthetic */ String i;
        final /* synthetic */ x j;

        a(x r1, String r2, String r3, String r4, Context r5, String r6, String r7, String r8, String r9) {
            this.j = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
            this.g = r7;
            this.h = r8;
            this.i = r9;
        }

        public Boolean a(g0 r6) {
            OSSStsTokenCredentialProvider r0 = new OSSStsTokenCredentialProvider(this.a, this.b, this.c);
            new OSSClient(this.d, this.f, r0, x.a(this.j)).putObject(new PutObjectRequest(this.g, this.h, this.i));     // Catch: Exception -> L5 Throwable -> L8 ClientException -> L10
            tv.athena.live.utils.a.a(x.b(), "uploadSuccess");     // Catch: Exception -> L5 Throwable -> L8 ClientException -> L10
            return Boolean.TRUE;
        L8:
            e = move-exception;
            e.printStackTrace();
            tv.athena.live.utils.a.d(x.b(), "uploadfail", e);
            return Boolean.FALSE;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(g0 r1) {
            return a(r1);
        }
    }

    class b implements IMessageCallback<LpfConfig.GetOssStsResp> {
        final /* synthetic */ c a;
        final /* synthetic */ Context b;
        final /* synthetic */ String c;
        final /* synthetic */ x d;

        class a implements Function1<Boolean, Unit> {
            final /* synthetic */ LpfConfig.GetOssStsResp a;
            final /* synthetic */ b b;

            a(b r1, LpfConfig.GetOssStsResp r2) {
                this.b = r1;
                this.a = r2;
            }

            public Unit a(Boolean r3) {
                if (r3.booleanValue() == false) goto L5;
                this.b.a.onSuccess(this.a.ossSts.fileObjs[0].url);
                return null;
            L5:
                this.b.a.a();
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean r1) {
                return a(r1);
            }
        }

        b(x r1, c r2, Context r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @NotNull
        public LpfConfig.GetOssStsResp a() {
            return new LpfConfig.GetOssStsResp();
        }

        @Override // tv.athena.service.api.IMessageCallback
        @NotNull
        public /* bridge */ /* synthetic */ com.google.protobuf.nano.h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(ServiceFailResult r1, Exception r2) {
            this.a.a();
            tv.athena.live.utils.a.f(x.b(), r2.getMessage());
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<LpfConfig.GetOssStsResp> r12) {
            LpfConfig.GetOssStsResp r13 = (LpfConfig.GetOssStsResp) r12.getMessage();
            if (r13 == null) goto L11;
            LpfConfig.OssStsConfig r0 = r13.ossSts;
            if (r0 == null) goto L11;
            if (tv.athena.util.c.b(r0.fileObjs) == true) goto L11;
            x r1 = x.d();
            Context r2 = this.b;
            String r3 = this.c;
            LpfConfig.OssStsConfig r4 = r13.ossSts;
            x.c(r1, r2, r3, r4.accessKeyId, r4.accessKeySecret, r4.securityToken, r4.endpoint, r4.bucket, r4.fileObjs[0].fileName, new a(this, r13));
            return;
        L11:
            tv.athena.live.utils.a.a(x.b(), "reqStsInfo onMessageSuccess null");
            this.a.a();
        }
    }

    public interface c {
        void a();

        void onSuccess(String r1);
    }

    private static class d {
        private static final x a = null;

        static {
            a = new x(null);
        }

        static /* synthetic */ x a() {
            return a;
        }
    }

    static {
    }

    private x() {
        ClientConfiguration r0 = new ClientConfiguration();
        this.a = r0;
        r0.setConnectionTimeout(15000);
        this.a.setSocketTimeout(15000);
        this.a.setMaxConcurrentRequest(5);
        this.a.setMaxErrorRetry(2);
    }

    /* synthetic */ x(a r1) {
        this();
    }

    static /* synthetic */ ClientConfiguration a(x r0) {
        return r0.a;
    }

    static /* synthetic */ String b() {
        return b;
    }

    static /* synthetic */ void c(x r0, Context r1, String r2, String r3, String r4, String r5, String r6, String r7, String r8, Function1 r9) {
        r0.f(r1, r2, r3, r4, r5, r6, r7, r8, r9);
    }

    public static x d() {
        return d.a();
    }

    private void e(String r2, String r3, IMessageCallback<LpfConfig.GetOssStsResp> r4) {
        LpfConfig.GetOssStsReq r0 = new LpfConfig.GetOssStsReq();
        if (r2 == null) goto L6;
        if (r3 == null) goto L6;
        r0.path = r2;
        r0.fileName = r3;
    L6:
        l.e r5 = new l.e();
        r5.b = "getOssSts";
        r5.c = "lpfConfig";
        r5.a = "getStsInfo";
        r5.d = r0;
        l.b(r5, r4);
    }

    private void f(Context r13, String r14, String r15, String r16, String r17, String r18, String r19, String r20, Function1<Boolean, Unit> r21) {
        new CoroutinesTask(new a(this, r15, r16, r17, r13, r18, r19, r20, r14)).g(CoroutinesTask.g).j(CoroutinesTask.h).f(r21).h();
    }

    public void g(Context r2, String r3, String r4, String r5, c r6) {
        e(r4, r5, new b(this, r6, r2, r3));
    }

    public void h(Context r7, String r8, c r9) {
        g(r7, r8, null, null, r9);
    }
}
