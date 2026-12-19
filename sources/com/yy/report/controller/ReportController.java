package com.yy.report.controller;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.provider.MediaStore;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.data.relation.BlacklistInfo;
import com.yy.appbase.http.CommonHttpHeader;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.appbase.service.y;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.s;
import com.yy.base.utils.w1;
import com.yy.base.utils.x0;
import com.yy.framework.core.d0;
import com.yy.framework.core.l;
import com.yy.hiyo.im.r;
import com.yy.hiyo.report.base.ReportOpenEvent;
import com.yy.report.msg.ReportTextImageParam;
import com.yy.report.ui.dialog.a0;
import com.yy.report.ui.dialog.m;
import com.yy.report.ui.dialog.u;
import com.yy.report.ui.dialog.z;
import java.io.File;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import net.ihago.inform.srv.mgr.ReportReq;

/* JADX INFO: loaded from: classes10.dex */
public class ReportController extends l implements com.yy.report.uicallback.a {
    private int a;
    private int b;
    private List<String> c;
    private int d;
    private m f;
    private u g;
    private int h;
    private ReportOpenEvent i;
    private String j;

    @Retention(RetentionPolicy.SOURCE)
    private @interface ReportType {
    }

    class a implements Runnable {
        final /* synthetic */ Bundle a;
        final /* synthetic */ int b;
        final /* synthetic */ Messenger c;
        final /* synthetic */ ReportController d;

        a(ReportController r1, Bundle r2, int r3, Messenger r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == null) goto L8;
            ReportTextImageParam r0 = new ReportTextImageParam();
            r0.targetUid = this.a.getLong("targetUid");
            r0.textList = this.a.getStringArrayList("textList");
            r0.imgList = this.a.getStringArrayList("imgList");
            r0.audioList = this.a.getStringArrayList("audioList");
            r0.uuids = this.a.getStringArrayList("uuids");
            if (r0.targetUid <= 0) goto L9;
            ReportController.wO(this.d, this.b, r0, this.c);
            return;
        L9:
            return;
        }
    }

    class b implements com.yy.appbase.service.oos.b {
        final /* synthetic */ ReportController a;

        b(ReportController r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(UploadObjectRequest r2, int r3, Exception r4) {
            com.yy.base.logger.m.d("ReportController", "uploadReportImg  onFailure %d %s", new Object[]{Integer.valueOf(r3), r4.getMessage()});
            ReportController.zO(this.a);
            if (ReportController.xO(this.a) != ReportController.DO(this.a)) goto L6;
            ReportController.EO(this.a);
            return;
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(UploadObjectRequest r4) {
            ReportController.zO(this.a);
            String r5 = r4.mUrl;
            com.yy.base.logger.m.l("ReportController", "uploadReportImg onSuccess %s", new Object[]{r5});
            ReportController.CO(this.a).add(r5);
            if (ReportController.xO(this.a) != ReportController.DO(this.a)) goto L6;
            ReportController.EO(this.a);
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ ReportController a;

        class a implements com.yy.report.request.a.b {
            final /* synthetic */ c a;

            /* JADX INFO: renamed from: com.yy.report.controller.ReportController$c$a$a, reason: collision with other inner class name */
            class RunnableC2683a implements Runnable {
                final /* synthetic */ com.yy.hiyo.report.base.j a;
                final /* synthetic */ a b;

                RunnableC2683a(a r1, com.yy.hiyo.report.base.j r2) {
                    this.b = r1;
                    this.a = r2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    ReportController r0 = this.b.a.a;
                    ReportController.HO(r0, this.a, null, ReportController.GO(r0) + 1);
                }
            }

            a(c r1) {
                this.a = r1;
            }

            @Override // com.yy.report.request.a.b
            public void a(int r1, Exception r2) {
                if (ReportController.FO(this.a.a) != null) goto L5;
                return;
            L5:
                if (ReportController.FO(this.a.a).deleteCaptureImgAfterReport == true) goto L7;
                return;
            L7:
                if (p1.G(ReportController.FO(this.a.a).captureImgPath) == false) goto L12;
                w1.C(new File(ReportController.FO(this.a.a).captureImgPath));
                return;
            }

            @Override // com.yy.report.request.a.b
            public void b(com.yy.hiyo.report.base.j r3) {
                if (ReportController.FO(this.a.a) != null) goto L5;
            L9:
                com.yy.base.taskexecutor.u.W(new RunnableC2683a(this, r3));
                return;
            L5:
                if (ReportController.FO(this.a.a).deleteCaptureImgAfterReport == false) goto L9;
                if (p1.G(ReportController.FO(this.a.a).captureImgPath) == false) goto L9;
                w1.C(new File(ReportController.FO(this.a.a).captureImgPath));
                goto L9
            }
        }

        c(ReportController r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(c r0, ArrayList r1) {
            r0.b(r1);
        }

        private /* synthetic */ void b(ArrayList r20) {
            com.yy.base.logger.m.l("ReportController", "sendReportReq", new Object[0]);
            if (com.yy.base.g.f == false) goto L9;
            Object[] r3 = new Object[1];
            if (r20 == null) goto L7;
            String r6 = r20.toString();
        L8:
            r3[0] = r6;
            com.yy.base.logger.m.l("ReportController", "sendReportReq:%s", r3);
            goto L9
        L7:
            r6 = "";
        L9:
            ArrayList r13 = new ArrayList();
            ArrayList r2 = new ArrayList();
            if (r20 != null) goto L12;
        L19:
            com.yy.report.request.a.a(ReportController.GO(this.a) + 1, ReportController.FO(this.a).targetUserInfo.uid, ReportController.FO(this.a).targetUserInfo.nick, ReportController.FO(this.a).targetUserInfo.avatar, ReportController.FO(this.a).myName, ReportController.CO(this.a), r13, null, com.yy.base.utils.network.g.w(com.yy.base.g.b), com.yy.base.utils.network.g.u(), r2, new a(this));
            return;
        L12:
            if (r20.size() <= 0) goto L19;
            int r4 = r20.size() - 1;
        L14:
            if (r4 < 0) goto L19;
            ImMessageDBBean r5 = (ImMessageDBBean) r20.get(r4);
            if (r5 == null) goto L18;
            r13.add(r5.getContent());
            r2.add(r5.getUuid());
        L18:
            r4 = r4 - 1;
            goto L14
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ReportController.FO(this.a) != null) goto L5;
            return;
        L5:
            if (ReportController.FO(this.a).targetUserInfo == null) goto L10;
            ((r) this.a.getServiceManager().U(r.class)).xn(20, ReportController.FO(this.a).targetUserInfo.uid, -1, new i(this));
            return;
        }
    }

    class d implements com.yy.report.request.a.b {
        final /* synthetic */ Messenger a;
        final /* synthetic */ ReportTextImageParam b;
        final /* synthetic */ ReportController c;

        class a implements Runnable {
            final /* synthetic */ d a;

            a(d r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                ToastUtils.m(ReportController.IO(this.a.c), R.string.network_error, 0);
            }
        }

        class b implements Runnable {
            final /* synthetic */ boolean a;
            final /* synthetic */ com.yy.hiyo.report.base.j b;
            final /* synthetic */ d c;

            b(d r1, boolean r2, com.yy.hiyo.report.base.j r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                d r0 = this.c;
                if (r0.a == null) goto L11;
                Message r1 = Message.obtain();
                r1.obj = Boolean.valueOf(this.a);
                this.c.a.send(r1);     // Catch: RemoteException -> L7
                return;
            L7:
                e = move-exception;
                throw new RuntimeException(e);
            L11:
                if (this.a == false) goto L16;
                ReportController.HO(r0.c, this.b, r0.b, -1);
                return;
            }
        }

        d(ReportController r1, Messenger r2, ReportTextImageParam r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        private void c(boolean r4, com.yy.hiyo.report.base.j r5) {
            com.yy.base.logger.m.l("ReportController", "reportTextImage onResponse %b", new Object[]{Boolean.valueOf(r4)});
            com.yy.base.taskexecutor.u.W(new b(this, r4, r5));
        }

        @Override // com.yy.report.request.a.b
        public void a(int r4, Exception r5) {
            com.yy.base.logger.m.c("ReportController", "reportTextImage onError", r5, new Object[0]);
            c(false, null);
            com.yy.base.taskexecutor.u.W(new a(this));
        }

        @Override // com.yy.report.request.a.b
        public void b(com.yy.hiyo.report.base.j r2) {
            c(true, r2);
        }
    }

    class e implements com.yy.report.ui.callback.b {
        final /* synthetic */ long a;
        final /* synthetic */ ReportController b;

        e(ReportController r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.report.ui.callback.b
        public void a() {
            ReportController.AO(this.b).a();
        }

        @Override // com.yy.report.ui.callback.b
        public void c() {
            ReportController.JO(this.b).a();
            ReportController.yO(this.b, this.a);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("act_uid", this.a + "").p("function_id", "reported_block"));
        }
    }

    class f implements com.yy.hiyo.report.base.b {
        final /* synthetic */ Messenger a;
        final /* synthetic */ ReportTextImageParam b;
        final /* synthetic */ ReportController c;

        f(ReportController r1, Messenger r2, ReportTextImageParam r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.report.base.b
        public void a(@Nullable String r4, int r5) {
            ReportController.BO(this.c, this.a, this.b, false, null);
        }

        @Override // com.yy.hiyo.report.base.b
        public void b(@Nullable com.yy.hiyo.report.base.j r5) {
            ReportController.BO(this.c, this.a, this.b, true, r5);
        }
    }

    class g implements Runnable {
        final /* synthetic */ Messenger a;
        final /* synthetic */ boolean b;
        final /* synthetic */ com.yy.hiyo.report.base.j c;
        final /* synthetic */ ReportTextImageParam d;
        final /* synthetic */ ReportController f;

        g(ReportController r1, Messenger r2, boolean r3, com.yy.hiyo.report.base.j r4, ReportTextImageParam r5) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == null) goto L11;
            Message r0 = Message.obtain();
            r0.obj = Boolean.valueOf(this.b);
            this.a.send(r0);     // Catch: RemoteException -> L7
            return;
        L7:
            e = move-exception;
            throw new RuntimeException(e);
        L11:
            if (this.b == false) goto L16;
            ReportController.HO(this.f, this.c, this.d, -1);
            return;
        }
    }

    public ReportController(com.yy.framework.core.m r1) {
        super(r1);
        this.c = new ArrayList();
        this.d = -1;
        this.h = -1;
        this.j = "";
        registerMessage(com.yy.hiyo.report.base.h.c);
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h AO(ReportController r0) {
        return r0.mDialogLinkManager;
    }

    static /* synthetic */ void BO(ReportController r0, Messenger r1, ReportTextImageParam r2, boolean r3, com.yy.hiyo.report.base.j r4) {
        r0.RO(r1, r2, r3, r4);
    }

    static /* synthetic */ List CO(ReportController r0) {
        return r0.c;
    }

    static /* synthetic */ int DO(ReportController r0) {
        return r0.a;
    }

    static /* synthetic */ void EO(ReportController r0) {
        r0.WO();
    }

    static /* synthetic */ ReportOpenEvent FO(ReportController r0) {
        return r0.i;
    }

    static /* synthetic */ int GO(ReportController r0) {
        return r0.h;
    }

    static /* synthetic */ void HO(ReportController r0, com.yy.hiyo.report.base.j r1, ReportTextImageParam r2, int r3) {
        r0.XO(r1, r2, r3);
    }

    static /* synthetic */ Context IO(ReportController r0) {
        return r0.mContext;
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h JO(ReportController r0) {
        return r0.mDialogLinkManager;
    }

    private void KO() {
        ReportOpenEvent r0 = this.i;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.deleteCaptureImgAfterReport == true) goto L7;
        return;
    L7:
        if (p1.G(r0.captureImgPath) == false) goto L12;
        w1.C(new File(this.i.captureImgPath));
        return;
    }

    private String LO(Uri r8) {
        if (r8 != null) goto L5;
        return "";
    L5:
        String[] r0 = {"_data"};
        Cursor r9 = getCurrentWindow().getContext().getContentResolver().query(r8, r0, null, null, null);
        r9.moveToFirst();
        String r1 = r9.getString(r9.getColumnIndex(r0[0]));
        r9.close();
        return r1;
    }

    private void MO(int r2, Bundle r3, Messenger r4) {
        com.yy.base.taskexecutor.u.q(new a(this, r3, r2, r4));
    }

    private /* synthetic */ Unit NO(BlacklistInfo r3) {
        ToastUtils.q(this.mContext, x0.k(R.string.toast_block_successful), 0);
        return Unit.a;
    }

    private /* synthetic */ Unit OO(Long r2, String r3) {
        ToastUtils.q(this.mContext, x0.k(R.string.check_network_and_retry), 0);
        return Unit.a;
    }

    private /* synthetic */ void PO(int r14, ArrayList r15) {
        com.yy.base.logger.m.l("ReportController", "sendReportReq", new Object[0]);
        if (com.yy.base.g.f == false) goto L9;
        Object[] r1 = new Object[1];
        if (r15 == null) goto L7;
        String r4 = r15.toString();
    L8:
        r1[0] = r4;
        com.yy.base.logger.m.l("ReportController", "sendReportReq:%s", r1);
        goto L9
    L7:
        r4 = "";
    L9:
        ArrayList r0 = new ArrayList();
        ArrayList r2 = new ArrayList();
        ArrayList r3 = new ArrayList();
        ArrayList r5 = new ArrayList();
        if (r15 != null) goto L12;
    L26:
        ReportTextImageParam r16 = new ReportTextImageParam();
        r16.targetUid = this.i.targetUserInfo.uid;
        r16.imgList = r5;
        r16.textList = r0;
        r16.audioList = r3;
        r16.pageSource = 1;
        r16.uuids = r2;
        SO(r14, r16, null);
        return;
    L12:
        if (r15.size() <= 0) goto L26;
        int r6 = r15.size() - 1;
    L14:
        if (r6 < 0) goto L26;
        ImMessageDBBean r7 = (ImMessageDBBean) r15.get(r6);
        com.yy.hiyo.report.base.i r8 = new com.yy.hiyo.report.base.i();
        r8.b(r7.getUuid());
        r8.a(r7.getContent());
        r8.c(r7.getSendTime() / 1000);
        if (r7.getUid() == com.yy.appbase.account.b.n()) goto L25;
        if (r7.getContentType() != 2) goto L20;
        r5.add(com.yy.base.utils.json.a.o(r8));
    L24:
        r2.add(r7.getUuid());
        goto L25
    L20:
        int r9 = r7.getMsgType();
        String r10 = com.yy.base.utils.json.a.o(r8);
        if (r9 != 41) goto L23;
        r3.add(r10);
        goto L24
    L23:
        r0.add(r10);
    L25:
        r6 = r6 - 1;
        goto L14
    }

    private void QO(String r4) {
        com.yy.base.logger.m.l("ReportController", "onGetPhotoPath %s", new Object[]{r4});
        m r0 = this.f;
        if (r0 == null) goto L6;
        r0.h(this.d, r4);
        return;
    }

    private void RO(Messenger r10, ReportTextImageParam r11, boolean r12, com.yy.hiyo.report.base.j r13) {
        com.yy.base.logger.m.l("ReportController", "sendAvatarAndAlbumReport replyReport:" + r12, new Object[0]);
        com.yy.base.taskexecutor.u.W(new g(this, r10, r12, r13, r11));
    }

    private void SO(int r17, ReportTextImageParam r18, Messenger r19) {
        com.yy.base.logger.m.l("ReportController", "reportTextImage type %s, param %s", new Object[]{Integer.valueOf(r17), r18});
        UserInfoKS r1 = ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(r18.targetUid, null);
        UserInfoKS r2 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        r18.type = r17;
        com.yy.report.request.a.a(r17, r18.targetUid, r1.nick, r1.avatar, r2.nick, r18.imgList, r18.textList, r18.audioList, com.yy.base.utils.network.g.w(com.yy.base.g.b), com.yy.base.utils.network.g.u(), r18.uuids, new d(this, r19, r18));
    }

    private void TO(long r4) {
        if (r4 > 0) goto L5;
        return;
    L5:
        ((com.yy.hiyo.relation.base.a) getServiceManager().U(com.yy.hiyo.relation.base.a.class)).l3(r4, new com.yy.report.controller.f(this), new com.yy.report.controller.g(this));
    }

    private void UO(int r6, ReportTextImageParam r7, Messenger r8) {
        com.yy.base.logger.m.l("ReportController", "sendAvatarAndAlbumReport", new Object[0]);
        ReportReq.Builder r0 = new ReportReq.Builder();
        r0.t_uid = r7.targetUid;
        r0.report_type = r6;
        r0.report_t = System.currentTimeMillis() / 1000;
        r7.type = r6;
        r0.token(CommonHttpHeader.getAuthToken());
        com.yy.hiyo.report.base.l.b(r0);
        ((com.yy.hiyo.report.base.d) ServiceManagerProxy.d().U(com.yy.hiyo.report.base.d.class)).U6(r0, new f(this, r8, r7));
    }

    private void VO(final int r8) {
        ReportOpenEvent r0 = this.i;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.targetUserInfo == null) goto L10;
        ((r) getServiceManager().U(r.class)).xn(29, this.i.targetUserInfo.uid, 1, new h(this, r8));
        return;
    }

    private void WO() {
        com.yy.base.taskexecutor.u.W(new c(this));
    }

    private void XO(com.yy.hiyo.report.base.j r10, ReportTextImageParam r11, int r12) {
        if (r11 == null) goto L4;
        long r0 = r11.targetUid;
    L10:
        long r4 = r0;
        z r13 = new z.a(this.mContext, r4, r10, 2, new e(this, r4)).p();
        this.mDialogLinkManager.y(r13);
        com.yy.yylite.commonbase.hiido.a r14 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
        if (r11 == null) goto L13;
        String r15 = String.valueOf(r11.type);
    L14:
        com.yy.yylite.commonbase.hiido.i.O(r14.p("report_type", r15).p("function_id", "reported_success"));
        return;
    L13:
        r15 = String.valueOf(r12);
        goto L14
    L4:
        ReportOpenEvent r1 = this.i;
        if (r1 == null) goto L9;
        UserInfoKS r2 = r1.targetUserInfo;
        if (r2 == null) goto L9;
        r0 = r2.uid;
    L9:
        r0 = 0;
        goto L10
    }

    private void YO(String r5) {
        ((y) getServiceManager().U(y.class)).bf(p1.p("report_img/%d/%d/%s", new Object[]{Long.valueOf(com.yy.appbase.account.b.n()), Long.valueOf(System.currentTimeMillis()), s.h(r5)}), r5, new b(this));
    }

    public static /* synthetic */ void tO(ReportController r0, int r1, ArrayList r2) {
        r0.PO(r1, r2);
    }

    public static /* synthetic */ Unit uO(ReportController r0, BlacklistInfo r1) {
        return r0.NO(r1);
    }

    public static /* synthetic */ Unit vO(ReportController r0, Long r1, String r2) {
        return r0.OO(r1, r2);
    }

    static /* synthetic */ void wO(ReportController r0, int r1, ReportTextImageParam r2, Messenger r3) {
        r0.SO(r1, r2, r3);
    }

    static /* synthetic */ int xO(ReportController r0) {
        return r0.b;
    }

    static /* synthetic */ void yO(ReportController r0, long r1) {
        r0.TO(r1);
    }

    static /* synthetic */ int zO(ReportController r2) {
        int r0 = r2.b;
        r2.b = r0 + 1;
        return r0;
    }

    @Override // com.yy.report.uicallback.a
    public void Tz(int r7) {
        this.h = r7;
        this.c.clear();
        ReportOpenEvent r0 = this.i;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.targetUserInfo != null) goto L8;
        return;
    L8:
        if (r7 != 5) goto L12;
        VO(r7);
        String r8 = "chatting";
    L10:
        this.j = r8;
    L27:
        com.yy.yylite.commonbase.hiido.a r9 = com.yy.yylite.commonbase.hiido.a.o().d("20028009").p("function_id", "report").p("act_uid", String.valueOf(this.i.targetUserInfo.uid)).p("report", this.j);
        Map<String, String> r1 = this.i.reportExtraMap;
        if (r1 == null) goto L30;
        r9.q(r1);
    L30:
        com.yy.yylite.commonbase.hiido.i.O(r9);
        this.g = null;
        return;
    L12:
        if (r7 != 6) goto L14;
    L23:
        ReportTextImageParam r3 = new ReportTextImageParam();
        r3.targetUid = this.i.targetUserInfo.uid;
        r3.pageSource = 1;
        SO(r7, r3, null);
        if (r7 != 6) goto L26;
        r8 = "profile";
        goto L10
    L26:
        r8 = "cheating";
        goto L10
    L14:
        if (r7 == 3) goto L23;
        if (r7 == 60002) goto L23;
        if (r7 != 83) goto L21;
    L22:
        ReportTextImageParam r2 = new ReportTextImageParam();
        r2.targetUid = this.i.targetUserInfo.uid;
        r2.pageSource = 1;
        UO(r7, r2, null);
        r8 = "album";
        goto L10
    L21:
        if (r7 != 84) goto L27;
        goto L22
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r7) {
        super.handleMessage(r7);
        int r0 = r7.what;
        if (r0 != com.yy.hiyo.report.base.h.a) goto L8;
        this.i = (ReportOpenEvent) r7.getData().getSerializable(RemoteMessageConst.DATA);
        m r8 = new m(this);
        this.f = r8;
        this.mDialogLinkManager.x(r8);
        if (p1.G(this.i.captureImgPath) == false) goto L34;
        this.f.h(0, this.i.captureImgPath);
        return;
    L34:
        return;
    L8:
        if (r0 != d0.a) goto L12;
        int r1 = 5;
        r7.arg1 = 5;
    L10:
        MO(r1, r7.getData(), r7.replyTo);
        return;
    L12:
        if (r0 != com.yy.hiyo.report.base.h.b) goto L15;
        this.i = (ReportOpenEvent) r7.getData().getSerializable(RemoteMessageConst.DATA);
        u r9 = new u(this);
        this.g = r9;
        this.mDialogLinkManager.x(r9);
        return;
    L15:
        if (r0 != d0.c) goto L17;
        r1 = r7.arg1;
        goto L10
    L17:
        int r3 = 6;
        if (r0 != d0.d) goto L25;
        ReportTextImageParam r2 = new ReportTextImageParam();
        r2.targetUid = ((Long) r7.obj).longValue();
        int r10 = r7.arg1;
        if (r10 == 0) goto L23;
        r3 = r10;
    L23:
        SO(r3, r2, null);
        return;
    L25:
        if (r0 != d0.e) goto L32;
        ReportTextImageParam r4 = new ReportTextImageParam();
        r4.targetUid = ((Long) r7.obj).longValue();
        int r11 = r7.arg1;
        if (r11 == 0) goto L30;
        r3 = r11;
    L30:
        UO(r3, r4, null);
        return;
    L32:
        if (r0 != d0.b) goto L40;
        r1 = 25;
        goto L10
    }

    @Override // com.yy.framework.core.b
    public Object handleMessageSync(Message r4) {
        if (r4.what != com.yy.hiyo.report.base.h.c) goto L12;
        Bundle r0 = r4.getData();
        if (r0.getInt("resultCode") != (-1)) goto L12;
        Intent r1 = (Intent) r0.getParcelable(RemoteMessageConst.DATA);
        if (r1 == null) goto L12;
        String r2 = LO(r1.getData());
        if (com.yy.base.utils.r.e(r2) == true) goto L12;
        QO(r2);
    L12:
        return super.handleMessageSync(r4);
    }

    @Override // com.yy.report.uicallback.a
    public void jB(int r3) {
        if (r3 >= 0) goto L4;
        return;
    L4:
        if (r3 > 3) goto L15;
        this.d = r3;
        Intent r4 = new Intent();
        r4.setAction("android.intent.action.PICK");
        r4.setData(MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        ((Activity) getCurrentWindow().getContext()).startActivityForResult(r4, 101);     // Catch: Exception -> L9
        return;
    L9:
        e = move-exception;
        com.yy.base.logger.m.c(this, "selectPhoto fail, %s", e, new Object[0]);
        return;
    }

    @Override // com.yy.report.uicallback.a
    public void kl(int r3, List<String> r4) {
        a0 r0 = new a0();
        this.mDialogLinkManager.x(r0);
        this.f = null;
        int r1 = 0;
        this.b = 0;
        this.c.clear();
        if (com.yy.base.utils.r.f(r4) == false) goto L5;
        int r2 = 0;
    L6:
        this.a = r2;
        this.h = r3;
        if (r2 != 0) goto L11;
        WO();
        return;
    L11:
        if (r1 >= this.a) goto L13;
        YO(r4.get(r1));
        r1 = r1 + 1;
        goto L11
    L13:
        return;
    L5:
        r2 = r4.size();
        goto L6
    }

    @Override // com.yy.report.uicallback.a
    public void onDialogCancel() {
        this.f = null;
        KO();
    }
}
