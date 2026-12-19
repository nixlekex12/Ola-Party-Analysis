package com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.prop;

import android.text.TextUtils;
import com.duowan.hiyo.virtualscene.core.VirtualSceneMvpContext;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.resource.file.ResPersistUtils;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.wallet.base.GiftChannel;
import com.yy.weight.extensions.k;
import java.io.File;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.io.g;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class PropResourceHandler extends com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a {

    @NotNull
    private final VirtualSceneMvpContext b;

    @NotNull
    private final j c;

    @NotNull
    private final j d;

    public final class a {

        @SerializedName(RemoteMessageConst.Notification.URL)
        @NotNull
        private String a;

        @SerializedName("filePath")
        @NotNull
        private String b;
        final /* synthetic */ PropResourceHandler c;

        public a(@NotNull PropResourceHandler r2, @NotNull String r3, String r4) {
            Intrinsics.checkNotNullParameter(r3, "val1");
            Intrinsics.checkNotNullParameter(r4, "val2");
            this.c = r2;
            this.a = r3;
            this.b = r4;
        }
    }

    public final class b {

        @SerializedName("propsId")
        private int a;

        @SerializedName(RemoteMessageConst.Notification.URL)
        @NotNull
        private String b;

        @SerializedName("currencyType")
        private int c;

        @SerializedName("giftChannel")
        private int d;

        public final int a() {
            return this.c;
        }

        public final int b() {
            return this.d;
        }

        @NotNull
        public final String c() {
            return this.b;
        }

        public final void d(int r1) {
            this.c = r1;
        }

        public final void e(int r1) {
            this.d = r1;
        }
    }

    public final class c {

        @SerializedName("code")
        private int a;

        @SerializedName(RemoteMessageConst.MessageBody.MSG)
        @NotNull
        private String b;

        @SerializedName(RemoteMessageConst.DATA)
        @Nullable
        private a c;
        final /* synthetic */ PropResourceHandler d;

        public c(PropResourceHandler r1) {
            this.d = r1;
            this.b = "";
        }

        public final void a(int r1) {
            this.a = r1;
        }

        public final void b(@Nullable a r1) {
            this.c = r1;
        }

        public final void c(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.b = r2;
        }
    }

    public static final class d implements com.yy.appbase.resource.file.a {
        final /* synthetic */ PropResourceHandler a;
        final /* synthetic */ Ref$ObjectRef<String> b;
        final /* synthetic */ String c;
        final /* synthetic */ IComGameCallAppCallBack d;

        d(PropResourceHandler r1, Ref$ObjectRef<String> r2, String r3, IComGameCallAppCallBack r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.appbase.resource.file.a
        public void a(@Nullable String r6) {
            if (this.a.i().isDestroy() == false) goto L7;
            m.d("PropResourceHandler", "fetchFile error isDestroy", new Object[0]);
            return;
        L7:
            if (CommonExtensionsKt.k(r6) == true) goto L9;
            PropResourceHandler.b(this.a, -5, "fetchFile onFail", this.d);
            m.d("PropResourceHandler", "fetchFile onFail", new Object[0]);
            return;
        L9:
            if (p1.k(".zip", this.b.element) == false) goto L11;
            PropResourceHandler r0 = this.a;
            String r1 = this.c;
            Intrinsics.e(r6);
            PropResourceHandler.d(r0, r1, r6, this.d);
            return;
        L11:
            PropResourceHandler r2 = this.a;
            String r3 = this.c;
            Intrinsics.e(r6);
            PropResourceHandler.c(r2, r3, r6, this.d);
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ File a;
        final /* synthetic */ File b;
        final /* synthetic */ PropResourceHandler c;
        final /* synthetic */ String d;
        final /* synthetic */ IComGameCallAppCallBack f;

        public e(File r1, File r2, PropResourceHandler r3, String r4, IComGameCallAppCallBack r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
        }

        @Override // java.lang.Runnable
        public final void run() {
            w1.L0(this.a.getAbsolutePath(), this.b.getAbsolutePath(), "");     // Catch: Exception -> L4
            PropResourceHandler r0 = this.c;     // Catch: Exception -> L4
            k.w(r0, new PropResourceHandler$unzipFile$1$1(r0, this.d, this.b, this.f));     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            m.d("PropResourceHandler", "unzipFile onFail: %s", new Object[]{e.toString()});
            this.b.delete();
            PropResourceHandler r1 = this.c;
            k.w(r1, new PropResourceHandler$unzipFile$1$2(r1, this.f));
        }
    }

    public PropResourceHandler(@NotNull VirtualSceneMvpContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super(r2);
        this.b = r2;
        this.c = kotlin.k.a(LazyThreadSafetyMode.NONE, PropResourceHandler$giftService$2.INSTANCE);
        this.d = kotlin.k.b(PropResourceHandler$cacheDir$2.INSTANCE);
    }

    public static final /* synthetic */ void b(PropResourceHandler r0, int r1, String r2, IComGameCallAppCallBack r3) {
        r0.e(r1, r2, r3);
    }

    public static final /* synthetic */ void c(PropResourceHandler r0, String r1, String r2, IComGameCallAppCallBack r3) {
        r0.f(r1, r2, r3);
    }

    public static final /* synthetic */ void d(PropResourceHandler r0, String r1, String r2, IComGameCallAppCallBack r3) {
        r0.j(r1, r2, r3);
    }

    private final void e(int r2, String r3, IComGameCallAppCallBack r4) {
        c r0 = new c(this);
        r0.a(r2);
        if (r3 != null) goto L5;
        r3 = "";
    L5:
        r0.c(r3);
        r4.callGame(com.yy.base.utils.json.a.o(r0));
    }

    private final void f(String r3, String r4, IComGameCallAppCallBack r5) {
        c r0 = new c(this);
        r0.a(0);
        r0.b(new a(this, r3, r4));
        r5.callGame(com.yy.base.utils.json.a.o(r0));
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [T, java.lang.Object, java.lang.String] */
    private final void g(String r6, IComGameCallAppCallBack r7) {
        Ref$ObjectRef r0 = new Ref$ObjectRef();
        r0.element = "";
        if (h.y(r6, ".zip", false, 2, null) == false) goto L5;
        ?? r1 = ResPersistUtils.g(r6);
        Intrinsics.checkNotNullExpressionValue(r1, "getFileSuffix(url)");
        r0.element = r1;
    L5:
        ResPersistUtils.e(ResPersistUtils.Dir.PROPS_3D_Url, r6, true, new d(this, r0, r6, r7));
    }

    private final String h() {
        return (String) this.d.getValue();
    }

    private final void j(String r7, String r8, IComGameCallAppCallBack r9) {
        File r1 = new File(r8);
        File r2 = new File(h() + File.separator + "zip", g.y(r1));
        if (r2.exists() == false) goto L18;
        if (r2.isDirectory() == false) goto L18;
        File[] r10 = r2.listFiles();
        if (r10 != null) goto L9;
        Boolean r11 = null;
    L15:
        if (com.yy.appbase.extension.a.a(r11) == false) goto L18;
        String r12 = r2.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r12, "unzipDir.absolutePath");
        f(r7, r12, r9);
        return;
    L9:
        if (r10.length != 0) goto L11;
        boolean r13 = true;
    L12:
        r11 = Boolean.valueOf(!r13);
        goto L15
    L11:
        r13 = false;
    L18:
        if (u.O() == false) goto L25;
        u.S(new e(r1, r2, this, r7, r9));
        return;
    L25:
        w1.L0(r1.getAbsolutePath(), r2.getAbsolutePath(), "");     // Catch: Exception -> L22
        k.w(this, new PropResourceHandler$unzipFile$1$1(this, r7, r2, r9));     // Catch: Exception -> L22
        return;
    L22:
        e = move-exception;
        m.d("PropResourceHandler", "unzipFile onFail: %s", new Object[]{e.toString()});
        r2.delete();
        k.w(this, new PropResourceHandler$unzipFile$1$2(this, r9));
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a
    public void a(@NotNull String r6, @NotNull IComGameCallAppCallBack r7) {
        Intrinsics.checkNotNullParameter(r6, "reqJson");
        Intrinsics.checkNotNullParameter(r7, "callback");
        if (this.b.isDestroy() == false) goto L7;
        m.d("PropResourceHandler", "download resource isDestroy", new Object[0]);
        return;
    L7:
        if (TextUtils.isEmpty(r6) == false) goto L11;
        e(-1, "paramJson is empty", r7);
        return;
    L11:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L29;
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.check_network_and_retry), 0);
        e(-2, "network unavailable", r7);
        return;
    L29:
        b r8 = (b) com.yy.base.utils.json.a.j(r6, b.class);     // Catch: Exception -> L26
        String r0 = r8.c();     // Catch: Exception -> L26
        if (r8.b() > 0) goto L18;
        r8.e(GiftChannel.PARTY_3D_CHANNEL.getChannel());     // Catch: Exception -> L26
    L18:
        if (r8.a() > 0) goto L21;
        r8.d(1826);     // Catch: Exception -> L26
    L21:
        if (TextUtils.isEmpty(r0) == false) goto L24;
        e(-1, "url is empty", r7);     // Catch: Exception -> L26
        return;
    L24:
        g(r0, r7);     // Catch: Exception -> L26
        return;
    L26:
        e = move-exception;
        StringBuilder r1 = new StringBuilder();
        r1.append("e: ");
        e.printStackTrace();
        r1.append(Unit.a);
        m.d("PropResourceHandler", r1.toString(), new Object[0]);
        e(-3, "unknow error", r7);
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
    @NotNull
    public String getType() {
        return "hg.downloadPropResource";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.downloadPropResource.callback";
    }

    @NotNull
    public final VirtualSceneMvpContext i() {
        return this.b;
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a, com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return true;
    }
}
