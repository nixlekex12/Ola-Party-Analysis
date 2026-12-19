package com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder;

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.j0;
import com.yy.appbase.service.t;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.appbase.user.UserBBSMedalInfo;
import com.yy.appbase.util.x;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.k;
import com.yy.base.logger.m;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommentTextPostInfo;
import com.yy.hiyo.bbs.widget.n;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.medal.srv.mgr.MedalInfo;

/* JADX INFO: loaded from: classes6.dex */
public class b extends BaseItemBinder.ViewHolder<CommentTextPostInfo> {
    private HeadFrameImageView b;
    private TextView c;
    private BasePostInfo d;
    private g f;
    private View g;
    private CommentTextPostInfo h;
    private com.yy.base.event.kvo.helper.a i;
    private UserBBSMedalInfo j;

    class a implements View.OnClickListener {
        final /* synthetic */ CommentTextPostInfo a;
        final /* synthetic */ b b;

        a(b r1, CommentTextPostInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (b.s(this.b) == null) goto L6;
            b.s(this.b).e(this.a);
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.post.postdetail.v2.holder.b$b, reason: collision with other inner class name */
    class C1101b implements j0 {
        final /* synthetic */ t a;
        final /* synthetic */ b b;

        C1101b(b r1, t r2) {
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
            if (b.t(this.b).getUid() == r0.getCreatorUid().longValue()) goto L9;
            return;
        L9:
            if (r.f(r6) == true) goto L15;
            b.t(this.b).setHeadFrame(this.a.JD(r6.get(0).intValue()));
            return;
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ CommentTextPostInfo a;
        final /* synthetic */ b b;

        c(b r1, CommentTextPostInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            if (b.s(this.b) == null) goto L6;
            b.s(this.b).a(this.a.getCreatorUid().longValue());
            return;
        }
    }

    class d extends ClickableSpan {
        final /* synthetic */ CommentTextPostInfo a;
        final /* synthetic */ b b;

        d(b r1, CommentTextPostInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View r3) {
            if (b.s(this.b) == null) goto L6;
            b.s(this.b).d(this.a.getCreatorUid().longValue());
            return;
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint r2) {
            super.updateDrawState(r2);
            r2.setUnderlineText(false);
            r2.setColor(com.yy.base.utils.i.e("#0b0505"));
            r2.setTypeface(Typeface.DEFAULT_BOLD);
        }
    }

    class e extends ClickableSpan {
        final /* synthetic */ CommentTextPostInfo a;
        final /* synthetic */ int b;
        final /* synthetic */ b c;

        e(b r1, CommentTextPostInfo r2, int r3) {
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
            if (b.s(this.c) == null) goto L12;
            b.s(this.c).d(r5.get(this.b).longValue());
            return;
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint r2) {
            super.updateDrawState(r2);
            r2.setUnderlineText(false);
        }
    }

    class f implements com.yy.base.imageloader.g.d {
        final /* synthetic */ List a;
        final /* synthetic */ b b;

        f(b r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r4) {
            m.c("ExplicitContentViewHolder", "onLoadFailed", r4, new Object[0]);
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(Bitmap r6) {
            if (b.u(this.b) == null) goto L6;
            b r0 = this.b;
            b.w(r0, b.u(r0), b.v(this.b), new BitmapDrawable(b.v(this.b).getResources(), r6));
            return;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.b(this, r1, r2, r3);
        }
    }

    public interface g {
        void a(long r1);

        void d(long r1);

        void e(BasePostInfo r1);
    }

    public b(@NonNull View r2, BasePostInfo r3) {
        super(r2);
        this.i = new com.yy.base.event.kvo.helper.a(this);
        this.j = null;
        this.b = (HeadFrameImageView) r2.findViewById(R.id.rv_reply_header);
        this.c = (TextView) r2.findViewById(R.id.tv_reply_content);
        this.g = r2.findViewById(R.id.viewOnline);
        this.d = r3;
    }

    private void B() {
        if (this.j == null) goto L6;
        this.i.a();
        this.j = null;
        return;
    }

    static /* synthetic */ g s(b r0) {
        return r0.f;
    }

    static /* synthetic */ HeadFrameImageView t(b r0) {
        return r0.b;
    }

    static /* synthetic */ CommentTextPostInfo u(b r0) {
        return r0.h;
    }

    static /* synthetic */ TextView v(b r0) {
        return r0.c;
    }

    static /* synthetic */ void w(b r0, CommentTextPostInfo r1, TextView r2, Drawable r3) {
        r0.y(r1, r2, r3);
    }

    private void x() {
        UserBBSMedalInfo r0 = this.j;
        if (r0 == null) goto L6;
        this.i.d(r0);
        return;
    }

    private void y(CommentTextPostInfo r19, TextView r20, Drawable r21) {
        if (r21 == null) goto L5;
        String r4 = " [image]";
    L6:
        String r5 = x.b(r19.getCreatorNick(), 15);
        int r6 = (r5 + r4 + "：").length();
        StringBuilder r8 = new StringBuilder();
        r8.append(r5);
        r8.append(r4);
        r8.append("：");
        EmojiManager r9 = EmojiManager.INSTANCE;
        r8.append(r9.getExpressionString(r19.getTextSection().getMTxt()));
        String r10 = r8.toString();
        if (this.d != null) goto L9;
    L15:
        d r7 = new d(this, r19);
        SpannableStringBuilder r11 = new SpannableStringBuilder();
        r11.append(r10);
        r11.setSpan(r7, 0, r5.length(), 33);
        if (this.d != null) goto L18;
    L24:
        int r12 = r10.indexOf("[image]");
        if (r12 == (-1)) goto L27;
        r21.setBounds(0, 0, w0.d(15.0f), w0.d(15.0f));
        r11.setSpan(new ImageSpan(r21, 2), r12, r12 + 7, 33);
    L27:
        ArrayList<Integer> r3 = r19.getTextSection().getMMentionedIndexList();
        if (r3 == null) goto L42;
        Iterator<Integer> r13 = r3.iterator();
    L31:
        if (r13.hasNext() == false) goto L42;
        int r14 = r13.next().intValue();
        int r15 = r3.indexOf(Integer.valueOf(r14));
        if (r15 == (-1)) goto L31;
        e r16 = new e(this, r19, r15);
        if (r19.getTextSection().getMMentionedList() == null) goto L31;
        if (r19.getTextSection().getMMentionedList().size() <= r15) goto L31;
        String r17 = r19.getTextSection().getMMentionedList().get(r15);
        int r18 = r14 + r6;
        if ((("@" + r17).length() + r18) > r10.length()) goto L31;
        r11.setSpan(r16, r18, ("@" + r17).length() + r18, 33);
        r11.setSpan(new ForegroundColorSpan(com.yy.base.utils.i.e("#0091ff")), r18, ("@" + r17).length() + r18, 33);
    L42:
        r20.setText(r11);
        r20.setMovementMethod(LinkMovementMethod.getInstance());
        return;
    L18:
        if (r19.getCreatorUid() == null) goto L24;
        if (this.d.getCreatorUid() == null) goto L24;
        if (r19.getCreatorUid().longValue() != this.d.getCreatorUid().longValue()) goto L24;
        r11.setSpan(new n(com.yy.base.utils.i.e("#FFF9EB"), com.yy.base.utils.i.e("#FFB802")), (r5 + " ").length(), (r5 + " ").length() + x0.k(R.string.short_tips_detail_author).length(), 33);
        goto L24
    L9:
        if (r19.getCreatorUid() == null) goto L15;
        if (this.d.getCreatorUid() == null) goto L15;
        if (r19.getCreatorUid().longValue() != this.d.getCreatorUid().longValue()) goto L15;
        r10 = r5 + " " + x0.k(R.string.short_tips_detail_author) + r4 + "：" + r9.getExpressionString(r19.getTextSection().getMTxt());
        r6 = (r5 + " " + x0.k(R.string.short_tips_detail_author) + r4 + "：").length();
        goto L15
    L5:
        r4 = "";
        goto L6
    }

    public void A(g r1) {
        this.f = r1;
    }

    @KvoMethodAnnotation(name = "medalInfoList", sourceClass = UserBBSMedalInfo.class, thread = 1)
    public void onUserBBSMedal(com.yy.base.event.kvo.b r4) {
        List r5 = (List) r4.n(new ArrayList());
        if (r5.isEmpty() == false) goto L5;
        return;
    L5:
        com.yy.base.imageloader.g.H(this.c.getContext(), ((MedalInfo) r5.get(0)).url, new f(this, r5));
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        x();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        B();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(CommentTextPostInfo r1) {
        z(r1);
    }

    public void z(CommentTextPostInfo r5) {
        super.setData(r5);
        this.j = UserBBSMedalInfo.info(r5.getCreatorUid().longValue());
        this.h = r5;
        this.itemView.setOnClickListener(new a(this, r5));
        if (r5.getExtUserData() != null) goto L5;
    L7:
        View r0 = this.g;
        int r1 = 8;
    L8:
        r0.setVisibility(r1);
        y(r5, this.c, null);
        com.yy.base.imageloader.g.R(this.b.getCircleImageView(), r5.getCreatorAvatar(), R.drawable.icon_avatar_default_female);
        this.b.setHeadFrame("");
        t r2 = (t) ServiceManagerProxy.getService(t.class);
        if (r2 != null) goto L11;
    L13:
        this.b.setOnClickListener(new c(this, r5));
        return;
    L11:
        if (r5.getCreatorUid() == null) goto L13;
        this.b.setUid(r5.getCreatorUid().longValue());
        r2.at(r5.getCreatorUid().longValue(), new C1101b(this, r2));
        goto L13
    L5:
        if (r5.getExtUserData().a() == false) goto L7;
        r0 = this.g;
        r1 = 0;
        goto L8
    }
}
