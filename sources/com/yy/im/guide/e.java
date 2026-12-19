package com.yy.im.guide;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.appbase.thirdreport.h;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.network.g;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.Unit;
import net.ihago.room.srv.follow.EPath;

/* JADX INFO: loaded from: classes9.dex */
public class e {
    private b a;
    private ImMessageDBBean b;
    private long c;
    private String d;

    class a extends ClickableSpan {
        private long a;
        final /* synthetic */ long b;
        final /* synthetic */ e c;

        a(e r1, long r2) {
            this.c = r1;
            this.b = r2;
            this.a = r2;
        }

        public static /* synthetic */ Unit a(a r0, Long r1, String r2) {
            return r0.d(r1, r2);
        }

        public static /* synthetic */ Unit b(a r0, RelationInfo r1) {
            return r0.c(r1);
        }

        private /* synthetic */ Unit c(RelationInfo r2) {
            e.c(this.c, true);
            return Unit.a;
        }

        private /* synthetic */ Unit d(Long r1, String r2) {
            e.c(this.c, false);
            return Unit.a;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View r7) {
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "add_friend_guide_click").p("act_id", String.valueOf(this.a)));
            if (g.N(com.yy.base.g.b) == true) goto L6;
            ToastUtils.q(com.yy.base.g.b, x0.k(R.string.send_request_failed), 0);
            return;
        L6:
            ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.a.class)).Bd(this.a, EPath.PATH_OLD_FRIENDS.getValue(), new c(this), new d(this));
            e.a(this.c);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint r2) {
            super.updateDrawState(r2);
            e.b(this.c, r2);
        }
    }

    public interface b {
        void a(ImMessageDBBean r1);
    }

    public e() {
        this.d = "";
    }

    static /* synthetic */ void a(e r0) {
        r0.g();
    }

    static /* synthetic */ void b(e r0, TextPaint r1) {
        r0.h(r1);
    }

    static /* synthetic */ void c(e r0, boolean r1) {
        r0.f(r1);
    }

    private boolean d(ImMessageDBBean r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (r3.getMsgType() == 40) goto L6;
        return false;
    L6:
        if (TextUtils.isEmpty(r3.getContent()) == true) goto L13;
        return true;
    L13:
        return false;
    }

    private void f(boolean r5) {
        if (r5 == true) goto L4;
        return;
    L4:
        if (this.b != null) goto L6;
        return;
    L6:
        String r6 = x0.k(R.string.tips_friend_guide_added);
        String r0 = this.d + " " + r6;
        SpannableString r1 = new SpannableString(r0);
        int r2 = r0.indexOf(r6);
        ForegroundColorSpan r3 = new ForegroundColorSpan(Color.parseColor("#999999"));
        if (r2 <= (-1)) goto L9;
        r1.setSpan(r3, r2, r6.length() + r2, 33);
    L9:
        this.b.setSpannableString(r1);
        b r7 = this.a;
        if (r7 == null) goto L12;
        r7.a(this.b);
    L12:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023803").p("function_id", "1").p("ent_id", "18").p("act_uid", String.valueOf(this.c)));
    }

    private void g() {
        h.a.f(new ThirdTrackEvent().a("add_friend"));
    }

    private void h(TextPaint r2) {
        r2.setColor(Color.parseColor("#42a4ff"));
        r2.setUnderlineText(true);
    }

    public com.yy.im.model.a e(ImMessageDBBean r9, long r10) {
        this.c = r10;
        if (d(r9) == true) goto L7;
        m.l("FriendGuidePresenter", "createMessage invalid:%s", new Object[]{r9});
        return null;
    L7:
        if (r10 > 0) goto L11;
        m.l("FriendGuidePresenter", "createMessage uid null", new Object[0]);
        return null;
    L11:
        if (((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).zE(r9.getUid()).isFriend() == false) goto L14;
        m.l("FriendGuidePresenter", "createMessage is friend:%s", new Object[]{Long.valueOf(r9.getUid())});
        return null;
    L14:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "add_friend_guide_receive").p("act_id", String.valueOf(r10)));
        String r0 = r9.getContent();
        this.b = r9;
        this.d = r0;
        String r1 = x0.k(R.string.tips_friend_guide_add);
        a r3 = new a(this, r10);
        String r11 = r0 + " [image] " + r1;
        SpannableString r12 = new SpannableString(r11);
        int r2 = r11.indexOf("[image]");
        Drawable r5 = x0.e(R.drawable.icon_friend_guide_add);
        r5.setBounds(0, 0, w0.d(10.0f), w0.d(10.0f));
        r12.setSpan(new ImageSpan(r5, 1), r2, r2 + 7, 18);
        int r13 = r11.indexOf(r1);
        if (r13 <= (-1)) goto L17;
        r12.setSpan(r3, r13, r1.length() + r13, 33);
    L17:
        r9.setSpannableString(r12);
        com.yy.im.model.a r14 = new com.yy.im.model.a();
        r14.a = r9;
        return r14;
    }

    public void i(b r1) {
        this.a = r1;
    }
}
