package com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.j0;
import com.yy.appbase.service.t;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.appbase.user.UserBBSMedalInfo;
import com.yy.appbase.util.x;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.bbs.base.bean.m0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommentTextPostInfo;
import com.yy.hiyo.bbs.base.z;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.medal.srv.mgr.MedalInfo;

/* JADX INFO: loaded from: classes6.dex */
public class i extends BaseItemBinder.ViewHolder<CommentTextPostInfo> {
    private HeadFrameImageView b;
    private TextView c;
    private TextView d;
    private TextView f;
    private TextView g;
    private TextView h;
    private RecycleImageView i;
    private TextView j;
    private BasePostInfo k;
    private k l;
    private View m;
    private View n;
    private final RecycleImageView o;
    private com.yy.base.event.kvo.helper.a p;
    private UserBBSMedalInfo q;

    class a implements View.OnClickListener {
        final /* synthetic */ i a;

        a(i r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            com.yy.appbase.user.d.a(i.w(this.a));
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ CommentTextPostInfo a;
        final /* synthetic */ i b;

        b(i r1, CommentTextPostInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (i.t(this.b) == null) goto L6;
            i.t(this.b).e(this.a);
            return;
        }
    }

    class c extends ClickableSpan {
        final /* synthetic */ CommentTextPostInfo a;
        final /* synthetic */ int b;
        final /* synthetic */ i c;

        c(i r1, CommentTextPostInfo r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View r4) {
            ArrayList<Long> r5 = this.a.getTextSection().getMMentionedUidList();
            if (r5 != null) goto L5;
            return;
        L5:
            if (r5.size() > this.b) goto L7;
            return;
        L7:
            if (i.t(this.c) == null) goto L12;
            i.t(this.c).a(r5.get(this.b).longValue());
            return;
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint r2) {
            super.updateDrawState(r2);
            r2.setUnderlineText(false);
        }
    }

    class d implements j0 {
        final /* synthetic */ t a;
        final /* synthetic */ i b;

        d(i r1, t r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.service.j0
        public void n(List<Integer> r6) {
            CommentTextPostInfo r0 = this.b.getData();
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.getCreatorUid() != null) goto L7;
            return;
        L7:
            if (i.u(this.b).getUid() == r0.getCreatorUid().longValue()) goto L9;
            return;
        L9:
            if (com.yy.base.utils.r.f(r6) == true) goto L15;
            i.u(this.b).setHeadFrame(this.a.JD(r6.get(0).intValue()));
            return;
        }
    }

    class e implements View.OnClickListener {
        final /* synthetic */ CommentTextPostInfo a;
        final /* synthetic */ i b;

        e(i r1, CommentTextPostInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            if (i.t(this.b) == null) goto L6;
            i.t(this.b).a(this.a.getCreatorUid().longValue());
            return;
        }
    }

    class f implements View.OnClickListener {
        final /* synthetic */ CommentTextPostInfo a;
        final /* synthetic */ i b;

        f(i r1, CommentTextPostInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r5) {
            if (i.t(this.b) == null) goto L9;
            m0 r6 = new m0();
            if (i.v(this.b) == null) goto L7;
            r6.j(i.v(this.b).getToken());
            r6.g(this.a.getPostId());
            r6.h(i.v(this.b).getPostId());
        L7:
            r6.f(1);
            i.t(this.b).c(this.a.getPostId(), true ^ this.a.getLiked(), r6);
            return;
        }
    }

    class g implements View.OnClickListener {
        final /* synthetic */ CommentTextPostInfo a;
        final /* synthetic */ i b;

        g(i r1, CommentTextPostInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (i.t(this.b) == null) goto L6;
            i.t(this.b).b(this.a);
            return;
        }
    }

    class h implements View.OnClickListener {
        final /* synthetic */ CommentTextPostInfo a;
        final /* synthetic */ i b;

        h(i r1, CommentTextPostInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            if (i.t(this.b) == null) goto L6;
            i.t(this.b).d(this.a.getCreatorUid().longValue());
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.i$i, reason: collision with other inner class name */
    class ViewOnClickListenerC1107i implements View.OnClickListener {
        final /* synthetic */ CommentTextPostInfo a;
        final /* synthetic */ i b;

        ViewOnClickListenerC1107i(i r1, CommentTextPostInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (i.t(this.b) == null) goto L6;
            i.t(this.b).f(this.a.getRootId());
            return;
        }
    }

    class j implements com.yy.appbase.service.callback.d {
        final /* synthetic */ List a;
        final /* synthetic */ i b;

        j(i r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.service.callback.d
        public void a(boolean r2) {
            if (r2 == false) goto L4;
            i.w(this.b).setVisibility(0);
            return;
        L4:
            this.b.A(this.a);
        }

        @Override // com.yy.appbase.service.callback.d
        public void onFailed() {
            this.b.A(this.a);
        }
    }

    public interface k {
        void a(long r1);

        void b(BasePostInfo r1);

        void c(String r1, boolean r2, m0 r3);

        void d(long r1);

        void e(BasePostInfo r1);

        void f(String r1);

        void g(BasePostInfo r1);
    }

    public i(@NonNull View r2, BasePostInfo r3) {
        super(r2);
        this.p = new com.yy.base.event.kvo.helper.a(this);
        this.b = (HeadFrameImageView) r2.findViewById(R.id.rv_reply_header);
        this.c = (TextView) r2.findViewById(R.id.tv_reply_like);
        this.d = (TextView) r2.findViewById(R.id.tv_reply_name);
        this.f = (TextView) r2.findViewById(R.id.tv_reply_content);
        this.g = (TextView) r2.findViewById(R.id.tv_reply_time);
        this.h = (TextView) r2.findViewById(R.id.tv_reply_reply);
        this.j = (TextView) r2.findViewById(R.id.tv_reply_show_origin);
        this.i = (RecycleImageView) r2.findViewById(R.id.irc_bbs_logo);
        this.m = r2.findViewById(R.id.viewOnline);
        this.n = r2.findViewById(R.id.topDivider);
        this.o = (RecycleImageView) r2.findViewById(R.id.water_mark_iv);
        this.k = r3;
    }

    public static /* synthetic */ boolean s(i r0, CommentTextPostInfo r1, View r2) {
        return r0.x(r1, r2);
    }

    static /* synthetic */ k t(i r0) {
        return r0.l;
    }

    static /* synthetic */ HeadFrameImageView u(i r0) {
        return r0.b;
    }

    static /* synthetic */ BasePostInfo v(i r0) {
        return r0.k;
    }

    static /* synthetic */ RecycleImageView w(i r0) {
        return r0.i;
    }

    private /* synthetic */ boolean x(CommentTextPostInfo r1, View r2) {
        k r3 = this.l;
        if (r3 == null) goto L6;
        r3.g(r1);
        return true;
    L6:
        return false;
    }

    public void A(List<MedalInfo> r3) {
        if (r3.isEmpty() == false) goto L5;
        this.i.setVisibility(8);
        return;
    L5:
        this.i.setVisibility(0);
        com.yy.base.imageloader.g.Q(this.i, r3.get(0).url);
        this.i.setOnClickListener(new a(this));
    }

    public void B(long r3, List<MedalInfo> r5) {
        ((g0) ServiceManagerProxy.getService(g0.class)).Qt(r3, new j(this, r5));
    }

    @KvoMethodAnnotation(name = "medalInfoList", sourceClass = UserBBSMedalInfo.class, thread = 1)
    public void onUserBBSMedal(com.yy.base.event.kvo.b r3) {
        List<MedalInfo> r4 = (List) r3.n(new ArrayList());
        UserBBSMedalInfo r0 = this.q;
        if (r0 == null) goto L6;
        B(r0.uid, r4);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        UserBBSMedalInfo r0 = this.q;
        if (r0 == null) goto L6;
        this.p.d(r0);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        this.p.a();
        this.q = null;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(CommentTextPostInfo r1) {
        y(r1);
    }

    public void y(final CommentTextPostInfo r14) {
        super.setData(r14);
        this.itemView.setOnClickListener(new b(this, r14));
        this.itemView.setOnLongClickListener(new com.yy.hiyo.bbs.bussiness.post.postdetail.viewholder.postdetail.h(this, r14));
        if (r14.getExtUserData() != null) goto L5;
    L7:
        this.m.setVisibility(8);
    L8:
        z.a(r14.getLiked(), this.c);
        String r0 = com.yy.hiyo.bbs.base.f.a.a(r14.getLikeCnt());
        TextView r3 = this.c;
        if ("0".equals(r0) == false) goto L11;
        r0 = "";
    L11:
        r3.setText(r0);
        if (this.k != null) goto L14;
    L20:
        this.d.setText(x.b(r14.getCreatorNick(), 15));
    L21:
        SpannableStringBuilder r1 = new SpannableStringBuilder();
        EmojiManager r4 = EmojiManager.INSTANCE;
        r1.append(r4.getExpressionString(r14.getTextSection().getMTxt()));
        ArrayList<Integer> r6 = r14.getTextSection().getMMentionedIndexList();
        if (r6 == null) goto L34;
        Iterator<Integer> r5 = r6.iterator();
    L25:
        if (r5.hasNext() == false) goto L33;
        int r7 = r5.next().intValue();
        int r8 = r6.indexOf(Integer.valueOf(r7));
        c r9 = new c(this, r14, r8);
        if (r14.getTextSection().getMMentionedList() == null) goto L25;
        if (r14.getTextSection().getMMentionedList().size() <= r8) goto L25;
        String r10 = r14.getTextSection().getMMentionedList().get(r8);
        if ((("@" + r10).length() + r7) > r14.getTextSection().getMTxt().length()) goto L25;
        r1.setSpan(r9, r7, ("@" + r10).length() + r7, 18);
        r1.setSpan(new ForegroundColorSpan(com.yy.base.utils.i.e("#0091ff")), r7, ("@" + r10).length() + r7, 33);
        goto L25
    L33:
        this.f.setText(r1);
        this.f.setMovementMethod(com.yy.framework.core.ui.p.b());
    L35:
        this.f.setClickable(false);
        this.f.setLongClickable(false);
        this.g.setText(com.yy.hiyo.bbs.base.f.a.b(r14.getModifyTime()));
        com.yy.base.imageloader.g.R(this.b.getCircleImageView(), r14.getCreatorAvatar() + x1.r(), R.drawable.icon_avatar_default_female);
        this.b.setHeadFrame("");
        this.b.j = x0.b(R.color.color_eeeeee);
        this.b.k = w0.d(0.5f);
        this.b.getCircleImageView().setBorderWidth(this.b.k);
        this.b.getCircleImageView().setBorderColor(this.b.j);
        t r2 = (t) ServiceManagerProxy.getService(t.class);
        if (r2 != null) goto L38;
    L40:
        this.b.setOnClickListener(new e(this, r14));
        this.c.setOnClickListener(new f(this, r14));
        this.h.setOnClickListener(new g(this, r14));
        this.d.setOnClickListener(new h(this, r14));
        TextView r11 = this.j;
        if (r14.isShowOrigin == false) goto L43;
        int r12 = 0;
    L44:
        r11.setVisibility(r12);
        this.j.setOnClickListener(new ViewOnClickListenerC1107i(this, r14));
        com.yy.base.logger.m.l("ContentViewHolder", "item: " + r14.getPostId() + ", showHightLight: " + r14.showHightLight, new Object[0]);
        z.b(this.j, w0.d(10.0f));
        View r13 = this.itemView;
        if (r14.showHightLight == false) goto L47;
        String r15 = "#fff9e8";
    L48:
        r13.setBackgroundColor(com.yy.base.utils.i.e(r15));
        UserBBSMedalInfo r16 = UserBBSMedalInfo.info(r14.getCreatorUid().longValue());
        this.q = r16;
        this.p.d(r16);
        if (getAdapterPosition() != 0) goto L51;
        this.n.setVisibility(8);
    L53:
        if (r14.isQualityComment() == false) goto L55;
        this.o.setVisibility(0);
        com.yy.base.imageloader.g.P(this.o, R.drawable.icon_quality_comment_water_mark);
        return;
    L55:
        this.o.setVisibility(8);
        return;
    L51:
        this.n.setVisibility(0);
        goto L53
    L47:
        r15 = "#ffffff";
        goto L48
    L43:
        r12 = 8;
        goto L44
    L38:
        if (r14.getCreatorUid() == null) goto L40;
        this.b.setUid(r14.getCreatorUid().longValue());
        r2.at(r14.getCreatorUid().longValue(), new d(this, r2));
        goto L40
    L34:
        this.f.setText(r4.getExpressionString(r14.getTextSection().getMTxt()));
        goto L35
    L14:
        if (r14.getCreatorUid() == null) goto L20;
        if (this.k.getCreatorUid() == null) goto L20;
        if (r14.getCreatorUid().longValue() != this.k.getCreatorUid().longValue()) goto L20;
        SpannableString r17 = new SpannableString(x.b(r14.getCreatorNick(), 15) + " " + x0.k(R.string.short_tips_detail_author));
        r17.setSpan(new com.yy.hiyo.bbs.widget.n(com.yy.base.utils.i.e("#FFF9EB"), com.yy.base.utils.i.e("#FFB802")), (x.b(r14.getCreatorNick(), 15) + " ").length(), (x.b(r14.getCreatorNick(), 15) + " ").length() + x0.k(R.string.short_tips_detail_author).length(), 33);
        this.d.setText(r17);
        goto L21
    L5:
        if (r14.getExtUserData().a() == false) goto L7;
        this.m.setVisibility(0);
        goto L8
    }

    public void z(k r1) {
        this.l = r1;
    }
}
