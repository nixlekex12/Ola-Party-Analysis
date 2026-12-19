package com.yy.hiyo.channel.module.recommend;

import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import biz.SourceEntry;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.deeplink.InnerDLSource;
import com.yy.appbase.deeplink.data.DeepLinkChannelParam;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.ui.dialog.n0;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ReportAppealBean;
import com.yy.framework.core.a0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.ChannelLabelBox;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.MyChannelControlConfig;
import com.yy.hiyo.channel.module.recommend.base.bean.c1;
import com.yy.hiyo.channel.module.recommend.v3.ui.follow.OldFollowFloatView;
import com.yy.hiyo.channel.module.recommend.v5.PartyPageDelegate;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.mvp.base.r;
import com.yy.webservice.WebEnvSettings;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
@SourceDebugExtension
public final class ChannelListController extends r {

    @NotNull
    private final Map<Integer, com.yy.hiyo.channel.module.recommend.base.g> b;

    @SourceDebugExtension
    public static final class a<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.ChannelListController$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1429a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public C1429a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public a(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(com.yy.hiyo.newhome.v5.d.class, new C1429a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    @SourceDebugExtension
    public static final class b<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public b(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(com.yy.hiyo.newhome.v5.d.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    @SourceDebugExtension
    public static final class c<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public c(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(com.yy.hiyo.newhome.v5.d.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    @SourceDebugExtension
    public static final class d<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public d(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(com.yy.hiyo.newhome.v5.d.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    @SourceDebugExtension
    public static final class e<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public e(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(com.yy.hiyo.newhome.v5.d.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    public static final class f implements h0 {
        final /* synthetic */ ChannelListController a;
        final /* synthetic */ ReportAppealBean b;
        final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h c;

        f(ChannelListController r1, ReportAppealBean r2, com.yy.framework.core.ui.dialog.frame.h r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            com.yy.appbase.ui.dialog.d r0 = new com.yy.appbase.ui.dialog.d(this.a.getContext());
            r0.v(this.b.mRoomId);
            this.c.x(r0);
        }
    }

    public static final class g implements com.yy.hiyo.channel.base.l.e {
        g() {
        }

        @Override // com.yy.hiyo.channel.base.l.e
        public void a(int r1, @NotNull String r2, @NotNull Exception r3) {
            Intrinsics.checkNotNullParameter(r2, "errorTips");
            Intrinsics.checkNotNullParameter(r3, "e");
        }

        @Override // com.yy.hiyo.channel.base.l.e
        public void b(@NotNull MyChannelControlConfig r2) {
            Intrinsics.checkNotNullParameter(r2, "controlConfig");
        }
    }

    public ChannelListController(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.b = new LinkedHashMap();
        z.i().p(a0.t0, this);
        ChannelLabelBox.a.l();
    }

    private final com.yy.hiyo.channel.module.recommend.base.h AO(com.yy.hiyo.mvp.base.h r4) {
        PartyPageDelegate r0 = new PartyPageDelegate(r4);
        Object r5 = r4.yr().get("tab_type");
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Int");
        final int r6 = ((Integer) r5).intValue();
        this.b.put(Integer.valueOf(r6), r0);
        r0.h(new ChannelListController$newChannelListTabDelegate$1(this, r6));
        com.yy.base.logger.m.l("FTVoiceRoomChannelListController", "newChannelListTabDelegate %s", new Object[]{r0});
        return r0;
    }

    private final void BO() {
        ((com.yy.hiyo.channel.base.l) getServiceManager().U(com.yy.hiyo.channel.base.l.class)).SJ(new g());
    }

    private final void CO(Message r19) {
        Object r1 = r19.obj;
        if ((r1 instanceof GameInfo) == false) goto L72;
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.game.base.bean.GameInfo");
        GameInfo r2 = (GameInfo) r1;
        if (r2.downloadInfo.getState() != GameDownloadInfo.DownloadState.download_finish) goto L7;
    L9:
        BO();
        int r5 = 0;
        int r3 = r19.getData().getInt("activity_type", 0);
        String r4 = r19.getData().getString("source");
        String r6 = r19.getData().getString("ddl_source");
        String r7 = r19.getData().getString("in_ddl_source");
        String r10 = "-1";
        String r13 = r19.getData().getString("dl_param_1", "-1");
        r19.getData().getString("dl_param_2", "-1");
        EntryInfo r8 = (EntryInfo) r19.getData().getParcelable("entry_info");
        Uri r0 = (Uri) r19.getData().getParcelable("uri");
        String r9 = null;
        if (r0 == null) goto L12;
        Boolean r11 = Boolean.valueOf(r0.getBooleanQueryParameter("fromH5", false));
    L13:
        if (r0 == null) goto L15;
        Boolean r12 = Boolean.valueOf(r0.getBooleanQueryParameter("fromPush", false));
    L16:
        if (r0 == null) goto L18;
        Boolean r14 = Boolean.valueOf(r0.getBooleanQueryParameter("fromBuy", false));
    L20:
        if (r8 != null) goto L60;
        if (kotlin.text.h.z(InnerDLSource.BOTTOM_FROM_DIALOG.getValue(), r7, true) == false) goto L25;
        r8 = new EntryInfo(FirstEntType.SUB_WINDOW, "2", "1");
        goto L60
    L25:
        if (kotlin.text.h.z(InnerDLSource.TODAY_TAB.getValue(), r7, true) == false) goto L28;
        r8 = new EntryInfo(FirstEntType.TODAY_TAB, r13, null, 4, null);
        goto L60
    L28:
        if (kotlin.text.h.z(InnerDLSource.GAME_TAB.getValue(), r7, true) == false) goto L32;
        EntryInfo r15 = new EntryInfo(FirstEntType.GAME_TAB, r13, null, 4, null);
    L30:
        r8 = r15;
        goto L60
    L32:
        if (kotlin.text.h.z(InnerDLSource.GAME.getValue(), r7, true) == false) goto L34;
        r15 = new EntryInfo(FirstEntType.GAME, r13, null, 4, null);
        goto L30
    L34:
        Boolean r16 = Boolean.TRUE;
        if (Intrinsics.c(r11, r16) == false) goto L38;
        r15 = new EntryInfo(FirstEntType.H5, "-1", r0.toString());
        goto L30
    L38:
        if (Intrinsics.c(r12, r16) == false) goto L41;
        r15 = new EntryInfo(FirstEntType.PUSH, "-1", r0.toString());
        goto L30
    L41:
        if (Intrinsics.c(r14, r16) == false) goto L44;
        r15 = new EntryInfo(FirstEntType.BUY, "-1", r0.toString());
        goto L30
    L44:
        if (TextUtils.isEmpty(String.valueOf(r0)) == false) goto L47;
        r15 = new EntryInfo(FirstEntType.UNKNOWN, null, null, 6, null);
        goto L30
    L47:
        if (kotlin.text.h.z(InnerDLSource.DDL.getValue(), r7, true) == true) goto L52;
        if (r3 == 1) goto L52;
        if (r3 == 2) goto L52;
        r15 = new EntryInfo(FirstEntType.UNKNOWN, null, null, 6, null);
    L52:
        FirstEntType r17 = FirstEntType.DDL;
        if (r0 == null) goto L58;
        String r18 = r0.toString();
        if (r18 == null) goto L58;
        r10 = r18;
    L58:
        r8 = new EntryInfo(r17, r6, r10);
    L60:
        if (r0 == null) goto L62;
        r9 = r0.getQueryParameter("backToModule");
    L62:
        EnterParam.b r20 = EnterParam.of(r2.gid, r2.getRoomTemplate(), r2.getModulerVer());
        if (r3 == 0) goto L69;
        if (r3 == 1) goto L68;
        if (r3 != 2) goto L70;
        r5 = SourceEntry.SE_PARTY_GAME.getValue();
    L70:
        ((com.yy.hiyo.channel.base.t) getServiceManager().U(com.yy.hiyo.channel.base.t.class)).zd(r20.Z(r5).o0("deep_link_source", r4).o0("back_to_module", r9).a0(r8).V());
        return;
    L68:
        r5 = 70;
        goto L70
    L69:
        r5 = 71;
        goto L70
    L18:
        r14 = null;
        goto L20
    L15:
        r12 = null;
        goto L16
    L12:
        r11 = null;
        goto L13
    L7:
        if (Intrinsics.c(r2.gid, "MLBB") == true) goto L9;
        ToastUtils.q(getContext(), r2.getGname() + ' ' + x0.k(R.string.short_summary_downloading), 1);
        goto L9
    }

    public static final /* synthetic */ Map xO(ChannelListController r0) {
        return r0.b;
    }

    private final void yO(int r27, int r28, DeepLinkChannelParam r29, String r30) {
        com.yy.hiyo.channel.module.recommend.base.g r2 = this.b.get(Integer.valueOf(r27));
        if (r2 == null) goto L14;
        if (r29 != null) goto L6;
        DeepLinkChannelParam r3 = new DeepLinkChannelParam(false, null, null, 0, 0, false, 0, false, 0, 0, false, 0, 0, null, null, false, 0, 0, 262143, null);
    L7:
        r3.setTargetChannelTab(r28);
        r3.setTargetChannelTopBar(r27);
        r2.b(r28, r3);
        if (CommonExtensionsKt.k(r30) == false) goto L15;
        if (r30 != null) goto L11;
        String r0 = "";
    L12:
        r2.c(r0);
        return;
    L11:
        r0 = r30;
        goto L12
    L15:
        return;
    L6:
        r3 = r29;
        goto L7
    }

    static /* synthetic */ void zO(ChannelListController r1, int r2, int r3, DeepLinkChannelParam r4, String r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r3 = -1;
    L6:
        if ((r6 & 4) == 0) goto L9;
        r4 = null;
    L9:
        if ((r6 & 8) == 0) goto L11;
        r5 = null;
    L11:
        r1.yO(r2, r3, r4, r5);
    }

    /* JADX WARN: Type inference failed for: r10v3, types: [T, com.yy.appbase.deeplink.data.DeepLinkChannelParam] */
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
    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r34) {
        Intrinsics.checkNotNullParameter(r34, RemoteMessageConst.MessageBody.MSG);
        int r2 = r34.what;
        if (r2 != com.yy.hiyo.channel.module.recommend.common.b.a) goto L6;
        com.yy.base.callback.a r1 = new a(AnonymousClass1.INSTANCE);
    L5:
        ServiceManagerProxy.b(r1);
        return;
    L6:
        Long r9 = null;
        String r10 = null;
        String r11 = null;
        c1 r12 = null;
        r12 = null;
        if (r2 != com.yy.hiyo.channel.module.recommend.common.b.b) goto L33;
        final Ref$ObjectRef r3 = new Ref$ObjectRef();
        Uri r4 = (Uri) r34.getData().getParcelable("uri");
        if (r4 == null) goto L11;
        String r5 = r4.getQueryParameter("top_type");
    L12:
        if (r5 != null) goto L14;
    L17:
        boolean r13 = true;
    L18:
        if (r13 == true) goto L20;
        ?? r14 = new DeepLinkChannelParam(false, null, null, 0, 0, false, 0, false, 0, 0, false, 0, 0, null, null, false, 0, 0, 262143, null);
        r3.element = r14;
        DeepLinkChannelParam r15 = (DeepLinkChannelParam) r14;
        r14.setTargetChannelTopBar(p1.O(r5, 0));
    L20:
        if (r4 == null) goto L22;
        String r6 = r4.getQueryParameter("focus_tab");
    L23:
        if (r4 == null) goto L25;
        r10 = r4.getQueryParameter("persist");
    L25:
        com.yy.appbase.recommend.bean.p.a r7 = com.yy.appbase.recommend.bean.p.r;
        String r8 = p1.I(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "notNull(tab)");
        final int r16 = r7.a(r8, 1);
        r34.getData().getInt("home_page_from", 0);
        if (Intrinsics.c(r10, "1") == false) goto L29;
        d1.w("key_default_channel_list_tab", r16);
    L31:
        r1 = new b(new AnonymousClass2(r16, r3));
        goto L5
    L29:
        if (Intrinsics.c(r10, "0") == false) goto L31;
        d1.t("key_default_channel_list_tab");
        goto L31
    L22:
        r6 = null;
        goto L23
    L14:
        if (r5.length() == 0) goto L17;
        r13 = false;
        goto L18
    L11:
        r5 = null;
        goto L12
    L33:
        if (r2 != com.yy.hiyo.channel.module.recommend.base.u.a) goto L36;
        r1 = new c(AnonymousClass3.INSTANCE);
        goto L5
    L36:
        if (r2 != com.yy.hiyo.channel.module.recommend.base.u.b) goto L39;
        r1 = new d(AnonymousClass4.INSTANCE);
        goto L5
    L39:
        if (r2 != com.yy.hiyo.channel.module.recommend.common.b.e) goto L47;
        Bundle r17 = r34.getData();
        if (r17 == null) goto L44;
        r11 = r17.getString("skip_tab", "0");
    L44:
        if (Intrinsics.c(r11, "1") == true) goto L48;
        ServiceManagerProxy.b(new e(AnonymousClass5.INSTANCE));
    L48:
        CO(r34);
        return;
    L47:
        if (r2 == com.yy.appbase.a.g.n) goto L48;
        if (r2 != com.yy.hiyo.channel.module.recommend.common.b.c) goto L52;
        return;
    L52:
        if (r2 != com.yy.hiyo.channel.module.recommend.common.b.d) goto L57;
        Object r0 = r34.obj;
        if ((r0 instanceof ReportAppealBean) == false) goto L120;
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.framework.core.ReportAppealBean");
        ReportAppealBean r18 = (ReportAppealBean) r0;
        com.yy.framework.core.ui.dialog.frame.h r19 = new com.yy.framework.core.ui.dialog.frame.h(getContext());
        r19.x(new n0(R.drawable.img_im_reported, r18.describe, new f(this, r18, r19)));
        return;
    L120:
        return;
    L57:
        if (r2 != com.yy.hiyo.channel.module.recommend.common.b.f) goto L68;
        Object r20 = r34.obj;
        if ((r20 instanceof Long) == false) goto L122;
        Intrinsics.f(r20, "null cannot be cast to non-null type kotlin.Long");
        long r21 = ((Long) r20).longValue();
        com.yy.hiyo.channel.module.recommend.base.i r22 = (com.yy.hiyo.channel.module.recommend.base.i) ServiceManagerProxy.getService(com.yy.hiyo.channel.module.recommend.base.i.class);
        if (r22 == null) goto L123;
        LiveData<c1> r23 = r22.sG();
        if (r23 == null) goto L124;
        c1 r24 = r23.f();
        if (r24 == null) goto L125;
        com.yy.hiyo.channel.module.recommend.v2.common.b.a.f(r24, r21);
        return;
    L125:
        return;
    L124:
        return;
    L123:
        return;
    L122:
        return;
    L68:
        if (r2 != com.yy.hiyo.channel.module.recommend.common.b.h) goto L84;
        int r25 = r34.arg1;
        Object r26 = r34.obj;
        if ((r26 instanceof DeepLinkChannelParam) == false) goto L72;
        DeepLinkChannelParam r27 = (DeepLinkChannelParam) r26;
    L73:
        if (r27 == null) goto L79;
        if (r27.getTargetChannelTopBar() == (-1)) goto L79;
        int r28 = r27.getTargetChannelTopBar();
    L82:
        com.yy.base.logger.m.l("FTVoiceRoomChannelListController", "lyy FOCUS_TAB_BY_TYPE test: topType " + r28 + ", subType " + r25, new Object[0]);
        String r29 = null;
        int r30 = 8;
    L86:
        zO(this, r28, r25, r27, r29, r30, null);
        return;
    L79:
        if (r25 != 5) goto L81;
        r28 = 1;
        goto L82
    L81:
        r28 = 0;
        goto L82
    L72:
        r27 = null;
        goto L73
    L84:
        if (r2 != com.yy.hiyo.channel.module.recommend.common.b.i) goto L88;
        r28 = r34.arg1;
        r25 = r34.arg2;
        r27 = null;
        r29 = null;
        r30 = 12;
        goto L86
    L88:
        if (r2 != com.yy.hiyo.channel.module.recommend.base.u.c) goto L95;
        Object r31 = r34.obj;
        com.yy.base.logger.m.l("FTVoiceRoomChannelListController", "FOCUS_TAB_BY_GID gid:" + r31, new Object[0]);
        r28 = 0;
        r25 = 0;
        r27 = null;
        if ((r31 instanceof String) == false) goto L92;
        r29 = (String) r31;
    L93:
        r30 = 6;
        goto L86
    L92:
        r29 = null;
        goto L93
    L95:
        if (r2 != com.yy.hiyo.channel.b.b) goto L103;
        com.yy.hiyo.channel.module.recommend.v2.common.b r32 = com.yy.hiyo.channel.module.recommend.v2.common.b.a;
        com.yy.hiyo.channel.module.recommend.base.i r33 = (com.yy.hiyo.channel.module.recommend.base.i) ServiceManagerProxy.getService(com.yy.hiyo.channel.module.recommend.base.i.class);
        if (r33 == null) goto L101;
        LiveData<c1> r35 = r33.sG();
        if (r35 == null) goto L101;
        r12 = r35.f();
    L101:
        r32.e(r12);
        return;
    L103:
        if (r2 != com.yy.hiyo.channel.module.recommend.common.b.k) goto L114;
        Object r36 = r34.obj;
        if ((r36 instanceof Long) == false) goto L107;
        r9 = (Long) r36;
    L107:
        if (r9 == null) goto L109;
        long r37 = r9.longValue();
    L110:
        Iterator<T> r38 = this.b.values().iterator();
    L112:
        if (r38.hasNext() == false) goto L129;
        ((com.yy.hiyo.channel.module.recommend.base.g) r38.next()).a(r37);
        goto L112
    L129:
        return;
    L109:
        r37 = 0;
        goto L110
    L114:
        super.handleMessage(r34);
    }

    @Override // com.yy.framework.core.b
    @Nullable
    public Object handleMessageSync(@NotNull Message r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        int r0 = r5.what;
        if (r0 != com.yy.hiyo.channel.module.recommend.common.b.g) goto L10;
        Object r6 = r5.obj;
        if ((r6 instanceof com.yy.hiyo.mvp.base.h) == false) goto L8;
        Intrinsics.f(r6, "null cannot be cast to non-null type com.yy.hiyo.mvp.base.IMvpContext");
        return AO((com.yy.hiyo.mvp.base.h) r6);
    L8:
        return null;
    L10:
        if (r0 != com.yy.hiyo.channel.b.c) goto L24;
        Object r7 = r5.obj;
        if ((r7 instanceof com.yy.hiyo.mvp.base.h) == false) goto L22;
        Intrinsics.f(r7, "null cannot be cast to non-null type com.yy.hiyo.mvp.base.IMvpContext");
        Object r8 = ((com.yy.hiyo.mvp.base.h) r7).yr().get("tab_type");
        if ((r8 instanceof Integer) == false) goto L16;
        Integer r9 = (Integer) r8;
    L17:
        if (r9 == null) goto L22;
        r9.intValue();
        com.yy.hiyo.channel.module.recommend.base.g r1 = this.b.get(r9);
        if (r1 == null) goto L21;
        r1.destroy();
    L21:
        com.yy.hiyo.channel.module.recommend.base.g r10 = this.b.remove(r9);
        goto L22
    L16:
        r9 = null;
    L22:
        return null;
    L24:
        if (r0 != com.yy.appbase.a.g.o) goto L28;
        FragmentActivity r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        return new OldFollowFloatView(r2);
    L28:
        return super.handleMessageSync(r5);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@NotNull y r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.NOTIFICATION);
        super.notify(r6);
        int r0 = r6.a;
        if (r0 != com.yy.framework.core.e.i) goto L8;
        if (d1.n("key_party_start_day", 0) != 0) goto L18;
        d1.x("key_party_start_day", System.currentTimeMillis());
        return;
    L18:
        return;
    L8:
        if (r0 != a0.t0) goto L20;
        Object r7 = r6.b;
        if ((r7 instanceof WebEnvSettings) == false) goto L21;
        Intrinsics.f(r7, "null cannot be cast to non-null type com.yy.webservice.WebEnvSettings");
        WebEnvSettings r8 = (WebEnvSettings) r7;
        if (r8.isBackTeamUp == false) goto L15;
        com.yy.framework.core.v.r().a(com.yy.appbase.a.r.a);
    L15:
        if (r8.isBackTeamUpNoAb == false) goto L22;
        com.yy.framework.core.v.r().a(com.yy.appbase.a.r.a);
        return;
    L22:
        return;
    L21:
        return;
    }
}
