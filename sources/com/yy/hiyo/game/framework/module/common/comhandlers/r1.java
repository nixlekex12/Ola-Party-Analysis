package com.yy.hiyo.game.framework.module.common.comhandlers;

import android.util.Base64;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class r1 implements IGameCallAppHandler {

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ Object a;
        final /* synthetic */ IComGameCallAppCallBack b;
        final /* synthetic */ r1 c;

        public a(Object r1, IComGameCallAppCallBack r2, r1 r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.base.logger.m.l("UploadDataHandler", "callApp", new Object[0]);
            Object r1 = this.a;
            if ((r1 instanceof String) == true) goto L5;
            this.b.callGame(com.yy.base.utils.json.a.o(UploadDataRes.a.c.a));
            return;
        L5:
            UploadDataReq r2 = (UploadDataReq) com.yy.base.utils.json.a.j((String) r1, UploadDataReq.class);
            if (r2 != null) goto L10;
            IComGameCallAppCallBack r0 = this.b;
            Object r3 = UploadDataRes.a.d.a;
        L8:
            String r4 = com.yy.base.utils.json.a.o(r3);
        L9:
            r0.callGame(r4);
            return;
        L10:
            com.yy.appbase.service.y r5 = (com.yy.appbase.service.y) ServiceManagerProxy.getService(com.yy.appbase.service.y.class);
            if (r5 != null) goto L13;
            r0 = this.b;
            r3 = UploadDataRes.a.e.a;
            goto L8
        L13:
            String r6 = r2.getEncode();
            int r7 = r6.hashCode();
            if (r7 == (-1396204209)) goto L28;
            if (r7 == 3600241) goto L24;
            if (r7 == 93106001) goto L21;
        L29:
            r0 = this.b;
            r4 = com.yy.base.utils.json.a.o(new UploadDataRes.a.C1836a(r2.getName()));
            goto L9
        L21:
            if (r6.equals("ascii") == false) goto L29;
        L26:
            byte[] r8 = r2.getData().getBytes(kotlin.text.b.b);
            Intrinsics.checkNotNullExpressionValue(r8, "this as java.lang.String).getBytes(charset)");
        L37:
            String r9 = com.yy.base.utils.n0.j(r8);
            if (r9 != null) goto L40;
            r9 = "";
        L41:
            String r10 = "game/upload/" + r9 + '_' + System.currentTimeMillis() + '_' + r2.getName();
            com.yy.base.logger.m.l("UploadDataHandler", "upload object. key: " + r10, new Object[0]);
            r5.Ed(r10, r8, new b(this.b));
            return;
        L40:
            Intrinsics.checkNotNullExpressionValue(r9, "MD5Utils.getMd5StringNew(uploadData) ?: \"\"");
            goto L41
        L24:
            if (r6.equals("utf8") == true) goto L26;
        L28:
            if (r6.equals("base64") == false) goto L29;
            Result.a r11 = Result.Companion;     // Catch: Throwable -> L32
            byte[] r12 = r2.getData().getBytes(kotlin.text.b.f);     // Catch: Throwable -> L32
            Intrinsics.checkNotNullExpressionValue(r12, "this as java.lang.String).getBytes(charset)");     // Catch: Throwable -> L32
            Object r13 = Result.m826constructorimpl(Base64.decode(r12, 0));     // Catch: Throwable -> L32
        L35:
            if (Result.m829exceptionOrNullimpl(r13) != null) goto L42;
            r8 = (byte[]) r13;
            goto L37
        L42:
            r0 = this.b;
            r3 = UploadDataRes.a.f.a;
        L32:
            th = move-exception;
            Result.a r14 = Result.Companion;
            r13 = Result.m826constructorimpl(kotlin.n.a(th));
            goto L35
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.appbase.service.oos.b {
        final /* synthetic */ IComGameCallAppCallBack a;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ Exception b;
            final /* synthetic */ IComGameCallAppCallBack c;

            public a(int r1, Exception r2, IComGameCallAppCallBack r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder r0 = new StringBuilder();
                r0.append("upload object failed with error \"");
                r0.append(this.a);
                r0.append(", ");
                Exception r1 = this.b;
                if (r1 == null) goto L5;
                String r2 = r1.getMessage();
            L6:
                r0.append(r2);
                r0.append('\"');
                com.yy.base.logger.m.l("UploadDataHandler", r0.toString(), new Object[0]);
                IComGameCallAppCallBack r3 = this.c;
                int r4 = this.a;
                Exception r5 = this.b;
                if (r5 == null) goto L11;
                String r6 = r5.getMessage();
                if (r6 == null) goto L11;
            L12:
                r3.callGame(com.yy.base.utils.json.a.o(new UploadDataRes.a.b(r4, r6)));
                return;
            L11:
                r6 = "";
                goto L12
            L5:
                r2 = null;
                goto L6
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.game.framework.module.common.comhandlers.r1$b$b, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC1840b implements Runnable {
            final /* synthetic */ UploadObjectRequest a;
            final /* synthetic */ b b;
            final /* synthetic */ IComGameCallAppCallBack c;

            public RunnableC1840b(UploadObjectRequest r1, b r2, IComGameCallAppCallBack r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                UploadObjectRequest r0 = this.a;
                if (r0 == null) goto L7;
                String r1 = r0.mUrl;
                if (r1 == null) goto L7;
                com.yy.base.logger.m.l("UploadDataHandler", "upload object success. ", new Object[0]);
                this.c.callGame(com.yy.base.utils.json.a.o(new UploadDataRes.b(r1)));
                return;
            L7:
                com.yy.base.logger.m.l("UploadDataHandler", "upload object failed with null respond.", new Object[0]);
                this.c.callGame(com.yy.base.utils.json.a.o(new UploadDataRes.a.b(-1, "respond is null")));
            }
        }

        b(IComGameCallAppCallBack r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(@Nullable UploadObjectRequest r3, int r4, @Nullable Exception r5) {
            IComGameCallAppCallBack r6 = this.a;
            com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
            com.yy.base.taskexecutor.u.T(new a(r4, r5, r6), 0, r0.a());
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(@Nullable UploadObjectRequest r4) {
            IComGameCallAppCallBack r0 = this.a;
            com.yy.weight.extensions.a.C2724a r1 = com.yy.weight.extensions.a.C2724a.b;
            com.yy.base.taskexecutor.u.T(new RunnableC1840b(r4, this, r0), 0, r1.a());
        }
    }

    public r1() {
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r5, @NotNull IComGameCallAppCallBack r6) {
        Intrinsics.checkNotNullParameter(r6, "callback");
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        com.yy.base.taskexecutor.u.T(new a(r5, r6, this), 0, r0.a());
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEvent() {
        return null;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEventCallback() {
        return null;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public int getPriority() {
        return IGameCallAppHandler.DefaultImpls.getPriority(this);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.uploadData";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getTypeCallback() {
        return "hg.uploadData.callback";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return true;
    }
}
