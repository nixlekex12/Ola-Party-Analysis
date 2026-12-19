package com.yy.hiyo.game.framework.module.common.comhandlers;

import android.app.Activity;
import android.os.Bundle;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class k implements IGameCallAppHandler {

    @Nullable
    private final com.yy.hiyo.game.framework.core.player.u a;

    public static final class a implements com.yy.hiyo.wallet.base.feedback.a {
        final /* synthetic */ k a;
        final /* synthetic */ Ref$ObjectRef<com.yy.hiyo.game.framework.wight.feedback.m> b;

        a(k r1, Ref$ObjectRef<com.yy.hiyo.game.framework.wight.feedback.m> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.wallet.base.feedback.a
        public void onError(int r1, @Nullable String r2) {
        }

        @Override // com.yy.hiyo.wallet.base.feedback.a
        public void onSuccess() {
            com.yy.hiyo.game.framework.core.player.u r0 = k.b(this.a);
            if (r0 == null) goto L5;
            Activity r1 = r0.getContext();
        L6:
            com.yy.base.utils.j1.e(r1, com.yy.base.utils.x0.k(R.string.short_tips_feedback_success));
            com.yy.hiyo.game.framework.core.player.u r2 = k.b(this.a);
            if (r2 == null) goto L12;
            com.yy.framework.core.ui.e0 r3 = r2.PL();
            if (r3 == null) goto L13;
            r3.jc(this.b.element, false);
            return;
        L13:
            return;
        L12:
            return;
        L5:
            r1 = null;
            goto L6
        }
    }

    public static final class b implements com.yy.hiyo.game.framework.wight.feedback.m.b {
        final /* synthetic */ a a;
        final /* synthetic */ k b;

        b(a r1, k r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.game.framework.wight.feedback.m.b
        public void a(@NotNull String r3, @NotNull String r4, @NotNull String r5, @NotNull String r6, int r7) {
            Intrinsics.checkNotNullParameter(r3, "typeString");
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CONTENT);
            Intrinsics.checkNotNullParameter(r5, "contact");
            Intrinsics.checkNotNullParameter(r6, "imgPath");
            Message r0 = new Message();
            r0.obj = this.a;
            String r8 = k.a(this.b, r3, r4);
            Bundle r9 = new Bundle();
            r9.putString("feedback_content", r8);
            r9.putString("feedback_image_path", r6);
            r9.putString("feedback_contact", r5);
            r9.putBoolean("feedback_silent", false);
            r9.putInt("feedback_from_type", 15);
            r9.putInt("feedback_type", 2);
            r0.what = com.yy.framework.core.d.REPORT_FEEDBACK;
            r0.setData(r9);
            com.yy.yylite.commonbase.hiido.a r10 = com.yy.yylite.commonbase.hiido.a.o().d("20045845").p("function_id", "game_feedback_pop_click");
            com.yy.hiyo.game.framework.core.player.u r11 = k.b(this.b);
            if (r11 == null) goto L7;
            GameInfo r12 = r11.yG();
            if (r12 == null) goto L7;
            String r13 = r12.gid;
        L8:
            com.yy.yylite.commonbase.hiido.i.O(r10.p("gid", r13).p("feedback_type", String.valueOf(r7)));
            com.yy.framework.core.v.r().v(r0);
            return;
        L7:
            r13 = null;
            goto L8
        }
    }

    public k(@Nullable com.yy.hiyo.game.framework.core.player.u r1) {
        this.a = r1;
    }

    public static final /* synthetic */ String a(k r0, String r1, String r2) {
        return r0.c(r1, r2);
    }

    public static final /* synthetic */ com.yy.hiyo.game.framework.core.player.u b(k r0) {
        return r0.a;
    }

    private final String c(String r4, String r5) {
        StringBuilder r0 = new StringBuilder();
        r0.append(com.yy.base.utils.x0.k(R.string.short_summary_game_related));
        r0.append("--");
        com.yy.hiyo.game.framework.core.player.u r2 = this.a;
        if (r2 == null) goto L7;
        GameInfo r3 = r2.yG();
        if (r3 == null) goto L7;
        String r6 = r3.gid;
    L8:
        r0.append(r6);
        r0.append("--");
        r0.append(r4);
        r0.append("--");
        r0.append(r5);
        return r0.toString();
    L7:
        r6 = null;
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [T, com.yy.hiyo.game.framework.wight.feedback.m] */
    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r4, @NotNull IComGameCallAppCallBack r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        Ref$ObjectRef r6 = new Ref$ObjectRef();
        b r0 = new b(new a(this, r6), this);
        com.yy.hiyo.game.framework.core.player.u r1 = this.a;
        String r2 = null;
        if (r1 == null) goto L5;
        Activity r3 = r1.getContext();
    L6:
        r6.element = new com.yy.hiyo.game.framework.wight.feedback.m(r0, r3);
        com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("20045845").p("function_id", "game_feedback_pop_show");
        com.yy.hiyo.game.framework.core.player.u r8 = this.a;
        if (r8 == null) goto L11;
        GameInfo r9 = r8.yG();
        if (r9 == null) goto L11;
        r2 = r9.gid;
    L11:
        com.yy.yylite.commonbase.hiido.i.O(r7.p("gid", r2));
        com.yy.hiyo.game.framework.core.player.u r10 = this.a;
        if (r10 == null) goto L17;
        com.yy.framework.core.ui.e0 r11 = r10.PL();
        if (r11 == null) goto L18;
        r11.xc((com.yy.framework.core.ui.l) r6.element, false);
        return;
    L18:
        return;
    L17:
        return;
    L5:
        r3 = null;
        goto L6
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
        return "hg.showGameFeedbackDialog";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return null;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
