package com.yy.hiyo.channel.module.main.enter;

import android.content.Context;
import android.content.DialogInterface;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.h5;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public class f {
    private static com.yy.hiyo.channel.module.main.enter.agreement.g a;

    class a implements com.yy.hiyo.channel.module.main.enter.agreement.g.a {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.module.main.enter.agreement.g.a
        public void a() {
            com.yy.base.logger.m.l("ChannelJoinGuideUtils", "协议弹窗点击agree", new Object[0]);
            d1.u("key_voice_room_agreement_showed", true);
            c r0 = this.a;
            if (r0 == null) goto L6;
            r0.a();
            return;
        }

        @Override // com.yy.hiyo.channel.module.main.enter.agreement.g.a
        public void onCancel() {
            c r0 = this.a;
            if (r0 == null) goto L6;
            r0.onCancel();
            return;
        }
    }

    class b implements DialogInterface.OnDismissListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface r1) {
            f.a(null);
        }
    }

    public interface c {
        void a();

        void onCancel();
    }

    static /* synthetic */ com.yy.hiyo.channel.module.main.enter.agreement.g a(com.yy.hiyo.channel.module.main.enter.agreement.g r0) {
        a = r0;
        return r0;
    }

    public static void b(Context r1, String r2, final Runnable r3) {
        if (c() == false) goto L5;
        return;
    L5:
        Objects.requireNonNull(r3);
        if (d(r1, r2, new e(r3)) == true) goto L9;
        r3.run();
        return;
    }

    public static boolean c() {
        if (com.yy.appbase.account.b.r() == false) goto L21;
        String r0 = d1.o("key_deep_link");
        String r2 = d1.o("key_dp_media_source");
        if (p1.G(r0) == true) goto L7;
    L19:
        com.yy.hiyo.login.base.utils.a.e(6);
        return true;
    L7:
        if (p1.G(r2) == false) goto L19;
        if (p1.k(r2, "googleadwords_int") == true) goto L19;
        com.yy.appbase.unifyconfig.config.a r3 = UnifyConfig.INSTANCE.getConfigData(BssCode.GROWTH_BUSINESS);
        if ((r3 instanceof h5) == false) goto L13;
        boolean r4 = ((h5) r3).a().g().a();
    L15:
        if (r4 == false) goto L18;
        com.yy.base.logger.m.l("ChannelJoinGuideUtils", "guest can enter room, deeplink: %s, mediaSource: %s", new Object[]{r0, r2});
        return false;
    L18:
        com.yy.base.logger.m.l("ChannelJoinGuideUtils", "guest enter room show guide, switch or ab is not allow", new Object[0]);
        goto L19
    L13:
        r4 = false;
        goto L15
    L21:
        return false;
    }

    public static boolean d(Context r8, String r9, c r10) {
        if (c() == false) goto L5;
        return true;
    L5:
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GROWTH_BUSINESS);
        if ((r0 instanceof h5) == false) goto L8;
        boolean r1 = ((h5) r0).a().h();
    L9:
        boolean r2 = com.yy.appbase.unifyconfig.config.k.b.a();
        Object[] r5 = new Object[0];
        if (r2 == true) goto L12;
        com.yy.base.logger.m.l("ChannelJoinGuideUtils", "Hago用户协议开关关闭", r5);
    L13:
        boolean r6 = d1.g("key_voice_room_agreement_showed", false);
        com.yy.base.logger.m.l("ChannelJoinGuideUtils", "Hago用户协议开关开启 enableAgreementDialog：" + r2 + " agreementShowed:" + r6 + " isIBossSwitchOn:" + r1, new Object[0]);
        if (r6 == true) goto L22;
        if (r1 == true) goto L22;
        if (r2 == false) goto L22;
        if (a == null) goto L20;
        com.yy.base.logger.m.l("ChannelJoinGuideUtils", "Hago用户协议开关开启 防止弹两个", new Object[0]);
        a.z();
    L20:
        com.yy.base.logger.m.l("ChannelJoinGuideUtils", "弹协议弹窗", new Object[0]);
        com.yy.hiyo.channel.module.main.enter.agreement.g r3 = new com.yy.hiyo.channel.module.main.enter.agreement.g(r8, r9);
        a = r3;
        r3.K((h0) ServiceManagerProxy.d().U(h0.class));
        a.I(new a(r10));
        a.show();
        a.setOnDismissListener(new b());
        return true;
    L22:
        return false;
    L12:
        com.yy.base.logger.m.l("ChannelJoinGuideUtils", "Hago用户协议开关开启", r5);
        goto L13
    L8:
        r1 = false;
        goto L9
    }
}
