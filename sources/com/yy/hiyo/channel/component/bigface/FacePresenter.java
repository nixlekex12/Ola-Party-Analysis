package com.yy.hiyo.channel.component.bigface;

import android.graphics.Bitmap;
import android.text.TextUtils;
import biz.SimpleCardInfo;
import biz.UserMark;
import com.yy.appbase.data.FaceDbBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x1;
import com.yy.hiyo.bigface.base.data.BigFaceModuleData;
import com.yy.hiyo.bigface.base.data.bean.BigFaceTabInfoBean;
import com.yy.hiyo.channel.base.bean.u1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.module.radio.IVideoLinkMicPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.msg.BigFaceMsg;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.dragbar.PublicScreenDragBarPresenter;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.ihago.room.api.bigemoji.BCInfo;
import net.ihago.room.api.bigemoji.BCRandomVal;
import net.ihago.room.api.bigemoji.EmojiPush;
import net.ihago.room.api.bigemoji.Uri;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class FacePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {
    private v h;
    private com.yy.hiyo.channel.component.bigface.g i;
    private com.yy.hiyo.channel.component.bigface.c j;
    private com.yy.base.event.kvo.helper.a k;

    class a implements com.yy.hiyo.mvp.base.j.a<EmojiPush> {
        final /* synthetic */ FacePresenter a;

        a(FacePresenter r1) {
            this.a = r1;
        }

        public void a(EmojiPush r2) {
            FacePresenter.kf(this.a, r2);
        }

        @Override // com.yy.hiyo.mvp.base.j.a
        public /* bridge */ /* synthetic */ void h0(EmojiPush r1) {
            a(r1);
        }
    }

    class b implements q<List<FaceDbBean>> {
        final /* synthetic */ FacePresenter a;

        b(FacePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.bigface.q
        public void a() {
            if (FacePresenter.lf(this.a) == null) goto L6;
            FacePresenter.lf(this.a).hideLoading();
            return;
        }

        public void b(List<FaceDbBean> r2) {
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            if (FacePresenter.lf(this.a) == null) goto L7;
            FacePresenter.lf(this.a).setData(r2);
        L7:
            ((IPublicScreenModulePresenter) this.a.getPresenter(IPublicScreenModulePresenter.class)).sf();
        }

        @Override // com.yy.hiyo.channel.component.bigface.q
        public /* bridge */ /* synthetic */ void onSuccess(List<FaceDbBean> r1) {
            b(r1);
        }
    }

    class c implements com.yy.base.callback.a<com.yy.hiyo.bigface.b> {
        final /* synthetic */ FacePresenter a;

        c(FacePresenter r1) {
            this.a = r1;
        }

        public void a(com.yy.hiyo.bigface.b r2) {
            r2.Hl(this.a.getChannel().e());
            FacePresenter.mf(this.a).d(r2.a());
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(com.yy.hiyo.bigface.b r1) {
            a(r1);
        }
    }

    class d implements q<BCInfo> {
        final /* synthetic */ FacePresenter a;

        d(FacePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.bigface.q
        public void a() {
        }

        public void b(BCInfo r3) {
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            FacePresenter.nf(this.a, r3, true);
        }

        @Override // com.yy.hiyo.channel.component.bigface.q
        public /* bridge */ /* synthetic */ void onSuccess(BCInfo r1) {
            b(r1);
        }
    }

    class e implements Runnable {
        final /* synthetic */ FaceDbBean a;
        final /* synthetic */ FacePresenter b;

        e(FacePresenter r1, FaceDbBean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            FacePresenter.pf(this.b, this.a);
        }
    }

    class f implements Runnable {
        final /* synthetic */ BCInfo a;
        final /* synthetic */ FacePresenter b;

        f(FacePresenter r1, BCInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            FacePresenter.nf(this.b, this.a, false);
        }
    }

    class g implements com.yy.hiyo.channel.base.callback.bigface.b {
        final /* synthetic */ ArrayList a;
        final /* synthetic */ Map b;
        final /* synthetic */ BCInfo c;
        final /* synthetic */ FaceDbBean d;
        final /* synthetic */ FacePresenter e;

        class a implements Runnable {
            final /* synthetic */ HashMap a;
            final /* synthetic */ Map b;
            final /* synthetic */ g c;

            /* JADX INFO: renamed from: com.yy.hiyo.channel.component.bigface.FacePresenter$g$a$a, reason: collision with other inner class name */
            class RunnableC1253a implements Runnable {
                final /* synthetic */ File a;
                final /* synthetic */ a b;

                /* JADX INFO: renamed from: com.yy.hiyo.channel.component.bigface.FacePresenter$g$a$a$a, reason: collision with other inner class name */
                class C1254a implements FaceGamePresenter.d {
                    final /* synthetic */ RunnableC1253a a;

                    C1254a(RunnableC1253a r1) {
                        this.a = r1;
                    }

                    @Override // com.yy.hiyo.channel.component.bigface.FaceGamePresenter.d
                    public void a() {
                        g r0 = this.a.b.c;
                        FacePresenter.rf(r0.e, r0.d, r0.a, r0.c, null, null);
                    }

                    @Override // com.yy.hiyo.channel.component.bigface.FaceGamePresenter.d
                    public void b() {
                        if (this.a.b.c.c.from_uid.longValue() != com.yy.appbase.account.b.n()) goto L6;
                        FacePresenter.sf(this.a.b.c.e, true);
                        return;
                    }

                    @Override // com.yy.hiyo.channel.component.bigface.FaceGamePresenter.d
                    public void c(Bitmap r9) {
                        a r0 = this.a.b;
                        g r1 = r0.c;
                        FacePresenter.rf(r1.e, r1.d, r1.a, r1.c, r9, r0.a);
                    }
                }

                RunnableC1253a(a r1, File r2) {
                    this.b = r1;
                    this.a = r2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (this.b.b.size() <= 0) goto L8;
                    if (this.a == null) goto L8;
                    com.yy.base.logger.m.l("BFace", "广播 获取到sd卡上的文件", new Object[0]);
                    ((FaceGamePresenter) this.b.c.e.getPresenter(FaceGamePresenter.class)).lf(this.b.c.c.from_uid.longValue(), false, this.b.b, this.a, new C1254a(this));
                    return;
                L8:
                    if (this.b.b.size() != 0) goto L11;
                    com.yy.base.logger.m.l("BFace", "广播 svgaMap.size()==0", new Object[0]);
                    return;
                L11:
                    if (this.a != null) goto L16;
                    com.yy.base.logger.m.l("BFace", "广播 file == null", new Object[0]);
                    return;
                }
            }

            a(g r1, HashMap r2, Map r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                File r1 = null;
                int r2 = 0;
            L4:
                if (r2 >= this.c.a.size()) goto L15;
                String r3 = (String) this.c.a.get(r2);
                String r4 = (String) this.a.get(r3);
                if (r3.endsWith(".svga") == true) goto L12;
                Bitmap r5 = x1.d(r4);
                g r6 = this.c;
                List r7 = (List) FacePresenter.qf(r6.e, r6.b, r3);
                int r8 = 0;
            L9:
                if (r8 >= r7.size()) goto L14;
                String r9 = (String) r7.get(r8);
                this.b.put(r9, r5);
                r8 = r8 + 1;
            L14:
                r2 = r2 + 1;
                goto L4
            L12:
                if (p1.G(r4) == false) goto L14;
                r1 = new File(r4);
                goto L14
            L15:
                com.yy.base.taskexecutor.u.W(new RunnableC1253a(this, r1));
            }
        }

        g(FacePresenter r1, ArrayList r2, Map r3, BCInfo r4, FaceDbBean r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.hiyo.channel.base.callback.bigface.b
        public void b(HashMap<String, String> r3) {
            if (this.e.isDestroyed() == false) goto L5;
            return;
        L5:
            com.yy.base.taskexecutor.u.q(new a(this, r3, new HashMap()));
        }

        @Override // com.yy.hiyo.channel.base.callback.bigface.b
        public void onError(int r2, String r3) {
            com.yy.base.logger.m.d("BFace", "handleFaceRandom getResPath error, " + r3, new Object[0]);
        }
    }

    class h implements com.yy.hiyo.channel.base.callback.bigface.b {
        final /* synthetic */ BCInfo a;
        final /* synthetic */ FaceDbBean b;
        final /* synthetic */ FacePresenter c;

        class a implements FaceGamePresenter.d {
            final /* synthetic */ h a;

            a(h r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.component.bigface.FaceGamePresenter.d
            public void a() {
                h r0 = this.a;
                FacePresenter.tf(r0.c, r0.b, r0.a, null);
            }

            @Override // com.yy.hiyo.channel.component.bigface.FaceGamePresenter.d
            public void b() {
                if (this.a.a.from_uid.longValue() != com.yy.appbase.account.b.n()) goto L6;
                FacePresenter.sf(this.a.c, true);
                return;
            }

            @Override // com.yy.hiyo.channel.component.bigface.FaceGamePresenter.d
            public void c(Bitmap r4) {
                h r0 = this.a;
                FacePresenter.tf(r0.c, r0.b, r0.a, r4);
            }
        }

        h(FacePresenter r1, BCInfo r2, FaceDbBean r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.callback.bigface.b
        public void b(HashMap<String, String> r11) {
            if (this.c.isDestroyed() == false) goto L6;
            return;
        L6:
            if (com.yy.base.logger.m.o() == true) goto L8;
            com.yy.base.logger.m.l("BFace", "大表情的处理广播流程 获取到sd卡上的文件", new Object[0]);
        L8:
            ((FaceGamePresenter) this.c.getPresenter(FaceGamePresenter.class)).lf(this.a.from_uid.longValue(), false, null, new File(r11.get(this.a.id + ".svga")), new a(this));
        }

        @Override // com.yy.hiyo.channel.base.callback.bigface.b
        public void onError(int r2, String r3) {
            com.yy.base.logger.m.d("BFace", "handleFaceFixed getResPath error, " + r3, new Object[0]);
        }
    }

    public FacePresenter() {
        this.k = new com.yy.base.event.kvo.helper.a(this);
    }

    private void Af(EmojiPush r9) {
        if ((r9 instanceof EmojiPush) == false) goto L31;
        Uri r0 = r9.uri;
        BCInfo r10 = r9.bcinfo;
        int r2 = 0;
        if (r0 == null) goto L19;
        if (r10 == null) goto L19;
        if (r0 != Uri.UriBCInfo) goto L19;
        if (r10.from_uid.longValue() == com.yy.appbase.account.b.n()) goto L19;
        com.yy.base.logger.m.l("BFace", "处理大表情广播 " + r10.id, new Object[0]);
        if (com.yy.base.utils.g.e() == true) goto L14;
    L18:
        Cf(r10, false);
        return;
    L14:
        if (d1.l("env_svga_gift_ani_test", -1) != 2) goto L18;
    L16:
        if (r2 >= 100) goto L37;
        com.yy.base.taskexecutor.u.X(new f(this, r10), r2 * 500);
        r2 = r2 + 1;
        goto L16
    L37:
        return;
    L19:
        if (r0 != null) goto L21;
        com.yy.base.logger.m.l("BFace", "大表情广播的 faceUri 是 null", new Object[0]);
        return;
    L21:
        if (r10 != null) goto L24;
        com.yy.base.logger.m.l("BFace", "大表情广播的 bcInfo 是 null", new Object[0]);
        return;
    L24:
        if (r0 == Uri.UriBCInfo) goto L27;
        com.yy.base.logger.m.l("BFace", "大表情广播的 faceUri 是 错误的", new Object[0]);
        return;
    L27:
        if (r10.from_uid.longValue() != com.yy.appbase.account.b.n()) goto L36;
        com.yy.base.logger.m.l("BFace", "大表情广播的 表情是自己发出的", new Object[0]);
        return;
    L36:
        return;
    }

    private void Bf(BCInfo r10, FaceDbBean r11) {
        int r1 = 0;
        com.yy.base.logger.m.l("BFace", "handleFaceRandom  " + r11.getFaceId(), new Object[0]);
        List<BCRandomVal> r0 = r10.random_vals;
        ArrayList<String> r8 = new ArrayList();
        HashMap r5 = new HashMap();
    L4:
        if (r1 >= r10.random_vals.size()) goto L6;
        BCRandomVal r2 = r0.get(r1);
        r8.add(r2.rand_val);
        r5.put(r2.key, r2.rand_val);
        r1 = r1 + 1;
        goto L4
    L6:
        r8.add(r10.id + ".svga");
        o.l().o(r11, r8, new g(this, r8, r5, r10, r11));
        vf(r11, r10);
    }

    private void Cf(BCInfo r3, boolean r4) {
        FaceDbBean r0 = ((com.yy.hiyo.bigface.b) ServiceManagerProxy.d().U(com.yy.hiyo.bigface.b.class)).Su(r3.id);
        if (r0 == null) goto L13;
        if (r4 == false) goto L9;
        if (r0.isCold() == false) goto L9;
        Kf(false);
    L9:
        if (r3.random_vals.size() <= 0) goto L11;
        Bf(r3, r0);
        return;
    L11:
        zf(r3, r0);
        return;
    }

    private void Df(BaseImMsg r11, UserMark r12) {
        com.yy.base.logger.m.l("BFace", "insertUserMark %s, %s", new Object[]{r11, r12});
        if (r12 != null) goto L5;
        return;
    L5:
        ArrayList r1 = new ArrayList(r12.medal_id);
        r11.setHonerIds(r1);
        r11.setIsNewComer(r12.new_comer.booleanValue());
        r11.setUpgradeLabelId(r12.ncg_label_id.longValue());
        if (ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.l.class) == null) goto L9;
        ((com.yy.hiyo.channel.base.service.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.l.class)).uH(r1);
    L9:
        if (r12.cards == null) goto L17;
        ArrayList r2 = new ArrayList(r12.cards.size());
        Iterator<SimpleCardInfo> r13 = r12.cards.iterator();
    L12:
        if (r13.hasNext() == false) goto L14;
        SimpleCardInfo r3 = r13.next();
        r2.add(new u1(r3.card_type.intValue(), r3.level.intValue(), r3.name, r3.fid, r3.sub_type));
        goto L12
    L14:
        r11.updateUserCards(r2);
        ((com.yy.hiyo.channel.base.service.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.l.class)).xy(r2);
        return;
    }

    private boolean Ef() {
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Eb(IVideoLinkMicPresenter.class) == true) goto L5;
    L7:
        return false;
    L5:
        if (((IVideoLinkMicPresenter) getPresenter(IVideoLinkMicPresenter.class)).mf() == false) goto L7;
        return true;
    }

    private static /* synthetic */ void Ff(List r2, List r3) {
        Iterator r4 = r2.iterator();
    L4:
        if (r4.hasNext() == false) goto L9;
        BigFaceTabInfoBean r0 = (BigFaceTabInfoBean) r4.next();
        if (r0.getEmojiList().size() <= 0) goto L4;
        r3.addAll(r0.getEmojiList());
        goto L4
    L9:
        if (r3.size() <= 0) goto L17;
        o.l().u(r3);
        return;
    }

    private void Gf(FaceDbBean r1, ArrayList<String> r2, BCInfo r3, Bitmap r4, HashMap<String, String> r5) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        com.yy.base.logger.m.o();
        if (r3.from_uid.longValue() != com.yy.appbase.account.b.n()) goto L9;
        Kf(true);
        return;
    }

    private void Jf(FaceDbBean r11) {
        if (isDestroyed() == false) goto L6;
        return;
    L6:
        if (((PublicScreenDragBarPresenter) getPresenter(PublicScreenDragBarPresenter.class)).zf() == true) goto L8;
    L10:
        com.yy.hiyo.channel.cbase.publicscreen.callback.g r1 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8();
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r0 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r1 == null) goto L16;
        if (r0 == null) goto L17;
        r0.w6(r1.b0(e(), com.yy.appbase.account.b.n(), getChannel().t3().d4(), r11, true, null, ""));
        return;
    L17:
        return;
    L16:
        return;
    L8:
        if (Ef() == true) goto L10;
        this.j.f(r11, getChannel().e(), new d(this));
    }

    private void Kf(boolean r2) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        ((BottomPresenter) getPresenter(BottomPresenter.class)).Vh(r2);
    }

    public static /* synthetic */ void jf(List r0, List r1) {
        Ff(r0, r1);
    }

    static /* synthetic */ void kf(FacePresenter r0, EmojiPush r1) {
        r0.Af(r1);
    }

    static /* synthetic */ v lf(FacePresenter r0) {
        return r0.h;
    }

    static /* synthetic */ com.yy.base.event.kvo.helper.a mf(FacePresenter r0) {
        return r0.k;
    }

    static /* synthetic */ void nf(FacePresenter r0, BCInfo r1, boolean r2) {
        r0.Cf(r1, r2);
    }

    static /* synthetic */ void pf(FacePresenter r0, FaceDbBean r1) {
        r0.Jf(r1);
    }

    static /* synthetic */ Object qf(FacePresenter r0, Map r1, Object r2) {
        return r0.yf(r1, r2);
    }

    static /* synthetic */ void rf(FacePresenter r0, FaceDbBean r1, ArrayList r2, BCInfo r3, Bitmap r4, HashMap r5) {
        r0.Gf(r1, r2, r3, r4, r5);
    }

    static /* synthetic */ void sf(FacePresenter r0, boolean r1) {
        r0.Kf(r1);
    }

    static /* synthetic */ void tf(FacePresenter r0, FaceDbBean r1, BCInfo r2, Bitmap r3) {
        r0.wf(r1, r2, r3);
    }

    private void uf(FaceDbBean r12, BCInfo r13) {
        if (isDestroyed() == false) goto L6;
        return;
    L6:
        if (r12.isSettle() == false) goto L12;
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r1 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        com.yy.hiyo.channel.cbase.publicscreen.c r4 = (com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class);
        if (r1 == null) goto L11;
        if (r4 == null) goto L11;
        com.yy.base.logger.m.l("BFace", "大表情的处理广播流程 发送公屏" + r12.getFaceId(), new Object[0]);
        BigFaceMsg r14 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().b0(getChannel().e(), r13.from_uid.longValue(), getChannel().t3().H1(r13.from_uid.longValue()), r12, true, null, r12.getThumbnail());
        r14.setMsgState(1);
        Df(r14, r13.from_umark);
        r1.b8(r14);
        return;
    L11:
        com.yy.base.logger.m.l("BFace", "大表情的处理广播流程 publicScreenService is null", new Object[0]);
        return;
    L12:
        com.yy.base.logger.m.l("BFace", "大表情的处理广播流程 表情不能沉淀" + r12.getFaceId(), new Object[0]);
    }

    private void vf(FaceDbBean r18, BCInfo r19) {
        if (r18.isSettle() == false) goto L35;
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r3 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        com.yy.hiyo.channel.cbase.publicscreen.c r0 = (com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class);
        if (r3 == null) goto L24;
        if (r0 == null) goto L24;
        com.yy.base.logger.m.l("BFace", "大表情的处理广播流程 发送公屏" + r18.getFaceId(), new Object[0]);
        BigFaceMsg r6 = r0.i8().b0(getChannel().e(), r19.from_uid.longValue(), getChannel().t3().H1(r19.from_uid.longValue()), r18, false, null, null);
        r6.setMsgState(1);
        List<BCRandomVal> r8 = r19.random_vals;
        ArrayList r9 = new ArrayList();
        int r10 = 0;
    L9:
        if (r10 >= r8.size()) goto L23;
        BCRandomVal r1 = r8.get(r10);
        if (TextUtils.isEmpty(r1.rand_val) == true) goto L22;
        if (TextUtils.isEmpty(r1.key) == true) goto L22;
        String r11 = r1.key;
        String r2 = r1.rand_val;
        FaceDbBean.b r12 = new FaceDbBean.b();
        r12.a = r11;
        int r13 = r2.indexOf("_");
        int r14 = r2.indexOf(".");
        int r15 = r13 + 1;
        if (r15 >= r14) goto L22;
        String r16 = r2.substring(r15, r14);
        if (TextUtils.isEmpty(r16) == true) goto L22;
        r12.b = Integer.valueOf(r16).intValue();     // Catch: Exception -> L20
        r9.add(r12);     // Catch: Exception -> L20
    L20:
        e = move-exception;
        com.yy.base.logger.m.l("BFace", "大表情的处理广播流程 publicScreenService is error " + r16 + ":" + e.toString(), new Object[0]);
    L22:
        BigFaceMsg.addResult(r6, r9);
        r10 = r10 + 1;
        goto L9
    L23:
        Df(r6, r19.from_umark);
        r3.b8(r6);
        return;
    L24:
        com.yy.base.logger.m.l("BFace", "大表情的处理广播流程 publicScreenService is null", new Object[0]);
        return;
    }

    private void wf(FaceDbBean r3, BCInfo r4, Bitmap r5) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l("BFace", "大表情的处理广播流程 svga播放完毕 返回bitmap", new Object[0]);
        if (r4.from_uid.longValue() != com.yy.appbase.account.b.n()) goto L9;
        Kf(true);
        return;
    }

    private Object yf(Map r5, Object r6) {
        ArrayList r0 = new ArrayList();
        Iterator r1 = r5.keySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        Object r2 = r1.next();
        if (r5.get(r2).equals(r6) == false) goto L4;
        r0.add(r2);
        goto L4
    L8:
        return r0;
    }

    private void zf(BCInfo r4, FaceDbBean r5) {
        if (com.yy.base.logger.m.o() == true) goto L5;
        com.yy.base.logger.m.l("BFace", "大表情的处理广播流程 handleFaceFixed  " + r5.getFaceId(), new Object[0]);
    L5:
        o.l().n(r5, r4.id + ".svga", new h(this, r4, r5));
        uf(r5, r4);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r1, boolean r2) {
        super.Fc(r1, r2);
        if (r2 == true) goto L6;
        getViewModel(FaceMsgViewModel.class);
        getViewModel(FaceRedDotViewModel.class);
        return;
    }

    public void Hf() {
        this.j.b(getChannel().e(), new b(this));
        ServiceManagerProxy.c().d(com.yy.hiyo.bigface.b.class, new c(this));
    }

    public void If(FaceDbBean r5) {
        if (com.yy.base.utils.g.e() == true) goto L5;
    L10:
        Jf(r5);
        return;
    L5:
        if (d1.l("env_svga_gift_ani_test", -1) != 2) goto L10;
        int r0 = 0;
    L8:
        if (r0 >= 100) goto L13;
        com.yy.base.taskexecutor.u.X(new e(this, r5), r0 * 500);
        r0 = r0 + 1;
        goto L8
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        super.mo751if(r2);
        com.yy.hiyo.channel.component.bigface.g r3 = new com.yy.hiyo.channel.component.bigface.g();
        this.i = r3;
        r3.k(getChannel().e());
        this.j = new com.yy.hiyo.channel.component.bigface.c();
        this.i.a(new a(this));
        com.yy.hiyo.proto.r.o().B(this.i);
        Hf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.k.a();
        com.yy.hiyo.proto.r.o().S(this.i);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @KvoMethodAnnotation(name = "bigface_tab_list", sourceClass = BigFaceModuleData.class)
    public void onListChange(com.yy.base.event.kvo.b r3) {
        List r4 = (List) r3.o();
        if (r4 == null) goto L6;
        final ArrayList r0 = new ArrayList(r4);
        final ArrayList r5 = new ArrayList();
        com.yy.base.taskexecutor.u.q(new i(r0, r5));
        return;
    }

    public FaceDbBean xf(String r2) {
        com.yy.hiyo.channel.component.bigface.c r0 = this.j;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.d(r2);
    }
}
