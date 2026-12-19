package com.huawei.hms.aaid;

import android.content.Context;
import com.huawei.hmf.tasks.Task;
import com.huawei.hmf.tasks.TaskCompletionSource;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.aaid.entity.TokenReq;
import com.huawei.hms.aaid.entity.TokenResult;
import com.huawei.hms.aaid.plugin.ProxyCenter;
import com.huawei.hms.aaid.task.PushClientBuilder;
import com.huawei.hms.aaid.utils.PushPreferences;
import com.huawei.hms.api.Api;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.common.HuaweiApi;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.opendevice.l;
import com.huawei.hms.opendevice.o;
import com.huawei.hms.opendevice.q;
import com.huawei.hms.support.log.HMSLog;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class HmsInstanceIdEx {
    public static final String TAG = "HmsInstanceIdEx";
    public Context a;
    public PushPreferences b;
    public HuaweiApi<Api.ApiOptions.NoOptions> c;

    public HmsInstanceIdEx(Context r5) {
        this.b = null;
        this.a = r5;
        this.b = new PushPreferences(r5, "aaid");
        HuaweiApi<Api.ApiOptions.NoOptions> r2 = new HuaweiApi(r5, new Api(HuaweiApiAvailability.HMS_API_NAME_PUSH), null, new PushClientBuilder());
        this.c = r2;
        r2.setKitSdkVersion(60300305);
    }

    public static HmsInstanceIdEx getInstance(Context r1) {
        Preconditions.checkNotNull(r1);
        return new HmsInstanceIdEx(r1);
    }

    public final Task<TokenResult> a(Exception r2) {
        TaskCompletionSource r0 = new TaskCompletionSource();
        r0.setException(r2);
        return r0.getTask();
    }

    public final String a(String r3) {
        return "creationTime" + r3;
    }

    public void deleteAAID(String r2) throws ApiException {
        if (r2 == null) goto L12;
        if (this.b.containsKey(r2) == false) goto L15;
        this.b.removeKey(r2);     // Catch: Exception -> L7 RuntimeException -> L9
        this.b.removeKey(a(r2));     // Catch: Exception -> L7 RuntimeException -> L9
        return;
    L15:
        return;
    L10:
        throw ErrorEnum.ERROR_INTERNAL_ERROR.toApiException();
    L8:
        throw ErrorEnum.ERROR_INTERNAL_ERROR.toApiException();
    L12:
        throw ErrorEnum.ERROR_ARGUMENTS_INVALID.toApiException();
    }

    public String getAAId(String r5) throws ApiException {
        if (r5 == null) goto L14;
        if (this.b.containsKey(r5) == true) goto L16;
        String r0 = UUID.randomUUID().toString();     // Catch: Exception -> L9 RuntimeException -> L11
        this.b.saveString(r5, r0);     // Catch: Exception -> L9 RuntimeException -> L11
        this.b.saveLong(a(r5), Long.valueOf(System.currentTimeMillis()));     // Catch: Exception -> L9 RuntimeException -> L11
        return r0;
    L16:
        return this.b.getString(r5);
    L12:
        throw ErrorEnum.ERROR_INTERNAL_ERROR.toApiException();
    L10:
        throw ErrorEnum.ERROR_INTERNAL_ERROR.toApiException();
    L14:
        throw ErrorEnum.ERROR_ARGUMENTS_INVALID.toApiException();
    }

    public long getCreationTime(String r3) throws ApiException {
        if (r3 == null) goto L13;
        if (this.b.containsKey(a(r3)) == true) goto L6;
        getAAId(r3);     // Catch: Exception -> L8 RuntimeException -> L10
    L6:
        return this.b.getLong(a(r3));
    L11:
        throw ErrorEnum.ERROR_INTERNAL_ERROR.toApiException();
    L9:
        throw ErrorEnum.ERROR_INTERNAL_ERROR.toApiException();
    L13:
        throw ErrorEnum.ERROR_ARGUMENTS_INVALID.toApiException();
    }

    public Task<TokenResult> getToken() {
        /*  JADX ERROR: Simple mode code generation failed
            java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
            	at java.base/jdk.internal.util.Preconditions.outOfBounds(Unknown Source)
            	at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Unknown Source)
            	at java.base/jdk.internal.util.Preconditions.checkIndex(Unknown Source)
            	at java.base/java.util.Objects.checkIndex(Unknown Source)
            	at java.base/java.util.ArrayList.get(Unknown Source)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:354)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
            	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
            	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
            	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
            	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
            	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
            	at jadx.core.ProcessClass.process(ProcessClass.java:89)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
            */
        /*
            this = this;
            com.huawei.hms.aaid.plugin.PushProxy r0 = com.huawei.hms.aaid.plugin.ProxyCenter.getProxy()
            r1 = 0
            if (r0 == 0) goto L3a
            java.lang.String r0 = com.huawei.hms.aaid.HmsInstanceIdEx.TAG     // Catch: java.lang.Exception -> L29 com.huawei.hms.common.ApiException -> L34
            java.lang.String r2 = "use proxy get token, please check HmsMessageService.onNewToken receive result."
            com.huawei.hms.support.log.HMSLog.i(r0, r2)     // Catch: java.lang.Exception -> L29 com.huawei.hms.common.ApiException -> L34
            com.huawei.hms.aaid.plugin.PushProxy r0 = com.huawei.hms.aaid.plugin.ProxyCenter.getProxy()     // Catch: java.lang.Exception -> L29 com.huawei.hms.common.ApiException -> L34
            android.content.Context r2 = r6.a     // Catch: java.lang.Exception -> L29 com.huawei.hms.common.ApiException -> L34
            r0.getToken(r2, r1, r1)     // Catch: java.lang.Exception -> L29 com.huawei.hms.common.ApiException -> L34
            com.huawei.hmf.tasks.TaskCompletionSource r0 = new com.huawei.hmf.tasks.TaskCompletionSource     // Catch: java.lang.Exception -> L29 com.huawei.hms.common.ApiException -> L34
            r0.<init>()     // Catch: java.lang.Exception -> L29 com.huawei.hms.common.ApiException -> L34
            com.huawei.hms.aaid.entity.TokenResult r1 = new com.huawei.hms.aaid.entity.TokenResult     // Catch: java.lang.Exception -> L29 com.huawei.hms.common.ApiException -> L34
            r1.<init>()     // Catch: java.lang.Exception -> L29 com.huawei.hms.common.ApiException -> L34
            r0.setResult(r1)     // Catch: java.lang.Exception -> L29 com.huawei.hms.common.ApiException -> L34
            com.huawei.hmf.tasks.Task r0 = r0.getTask()     // Catch: java.lang.Exception -> L29 com.huawei.hms.common.ApiException -> L34
            return r0
        L29:
            com.huawei.hms.aaid.constant.ErrorEnum r0 = com.huawei.hms.aaid.constant.ErrorEnum.ERROR_INTERNAL_ERROR
            com.huawei.hms.common.ApiException r0 = r0.toApiException()
        L2f:
            com.huawei.hmf.tasks.Task r0 = r6.a(r0)
            return r0
        L34:
            r0 = move-exception
            com.huawei.hmf.tasks.Task r0 = r6.a(r0)
            return r0
        L3a:
            android.content.Context r0 = r6.a
            java.lang.String r2 = "push.gettoken"
            java.lang.String r0 = com.huawei.hms.opendevice.q.a(r0, r2)
            android.content.Context r3 = r6.a     // Catch: java.lang.Throwable -> L63
            com.huawei.hms.aaid.entity.TokenReq r1 = com.huawei.hms.opendevice.o.b(r3, r1, r1)     // Catch: java.lang.Throwable -> L63
            android.content.Context r3 = r6.a     // Catch: java.lang.Throwable -> L63
            com.huawei.hms.aaid.HmsInstanceId r3 = com.huawei.hms.aaid.HmsInstanceId.getInstance(r3)     // Catch: java.lang.Throwable -> L63
            java.lang.String r3 = r3.getId()     // Catch: java.lang.Throwable -> L63
            r1.setAaid(r3)     // Catch: java.lang.Throwable -> L63
            com.huawei.hms.common.HuaweiApi<com.huawei.hms.api.Api$ApiOptions$NoOptions> r3 = r6.c     // Catch: java.lang.Throwable -> L63
            com.huawei.hms.opendevice.l r4 = new com.huawei.hms.opendevice.l     // Catch: java.lang.Throwable -> L63
            android.content.Context r5 = r6.a     // Catch: java.lang.Throwable -> L63
            r4.<init>(r2, r1, r5, r0)     // Catch: java.lang.Throwable -> L63
            com.huawei.hmf.tasks.Task r0 = r3.doWrite(r4)     // Catch: java.lang.Throwable -> L63
            return r0
        L63:
            android.content.Context r1 = r6.a
            com.huawei.hms.aaid.constant.ErrorEnum r3 = com.huawei.hms.aaid.constant.ErrorEnum.ERROR_INTERNAL_ERROR
            com.huawei.hms.opendevice.q.a(r1, r2, r0, r3)
            com.huawei.hms.common.ApiException r0 = r3.toApiException()
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.aaid.HmsInstanceIdEx.getToken():com.huawei.hmf.tasks.Task");
    }
}
