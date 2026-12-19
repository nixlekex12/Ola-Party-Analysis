package com.yy.hiyo.component.publicscreen.holder;

import android.graphics.Color;
import android.os.Message;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.cbase.publicscreen.msg.EnterRoomMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public class u extends d<EnterRoomMsg> {
    private YYTextView r;
    private List<String> s;

    public u(@NonNull View r2) {
        super(r2, false);
        this.r = (YYTextView) r2.findViewById(R.id.tv_c_text);
        com.yy.appbase.unifyconfig.config.a r3 = UnifyConfig.INSTANCE.getConfigData(BssCode.BASIC_GROUP_ENTER_CONFIG);
        if ((r3 instanceof com.yy.appbase.unifyconfig.config.n0) == false) goto L6;
        this.s = ((com.yy.appbase.unifyconfig.config.n0) r3).a();
        return;
    }

    public static /* synthetic */ Unit e0(u r0, Spannable r1) {
        return r0.j0(r1);
    }

    public static /* synthetic */ void f0(u r0) {
        r0.i0();
    }

    public static /* synthetic */ Unit g0(u r0, Spannable r1) {
        return r0.k0(r1);
    }

    private void i0() {
        if (this.d == null) goto L6;
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.channel.base.bean.a.k;
        r0.obj = Long.valueOf(E().getUid());
        this.d.b(r0);
        return;
    }

    private /* synthetic */ Unit j0(Spannable r2) {
        this.r.setText(r2);
        return null;
    }

    private /* synthetic */ Unit k0(Spannable r2) {
        this.r.setText(r2);
        return null;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        h0((EnterRoomMsg) r1, r2);
    }

    public void h0(EnterRoomMsg r6, int r7) {
        super.A(r6, r7);
        String r8 = com.yy.base.utils.x0.k(R.string.basic_group_enter_room_default_tips);
        this.r.setMovementMethod(LinkMovementMethod.getInstance());
        List<String> r0 = this.s;
        if (r0 != null) goto L5;
    L7:
        IChainSpan r9 = ChainSpan.L().e().append(String.format(r8, new Object[]{r6.getNick()})).k(new r(this)).g();
        Function1<? super Spannable, Unit> r10 = new t(this);
    L8:
        r9.a(r10).build();
        return;
    L5:
        if (r0.size() <= 0) goto L7;
        String r11 = this.s.get(new Random().nextInt(this.s.size()));
        com.yy.base.logger.m.l("BasicGroupEnterRoomMsgHolder", "bindView arrays = " + Arrays.toString(this.s.toArray()), new Object[0]);
        r9 = ChainSpan.L().e().w(r6.getNick(), new Object[]{com.yy.weight.span.f.d().c(Color.parseColor("#EA7F07")).b()}).k(new r(this)).g().d().append(r11);
        r10 = new s(this);
        goto L8
    }
}
